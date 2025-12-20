package com.example.ffguide.ui.screens

import android.app.Activity
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ffguide.data.AdMobManager
import com.example.ffguide.data.DailyLimitManager
import com.example.ffguide.data.PointsManager
import com.example.ffguide.R
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.sin
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.random.Random
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.graphics.drawscope.clipPath

// --- Data Models ---

// Removed GamePhase. Only RUNNING exists now.

data class Point3D(val x: Float, val y: Float, val z: Float)

enum class GateType { MULTIPLY, ADD, SUBTRACT, DIVIDE }

data class Gate(
    val id: Long,
    val position: Point3D,
    val width: Float,
    val height: Float,
    val type: GateType,
    val value: Int,
    val rowId: Long
)

data class Obstacle(
    val id: Long,
    val position: Point3D,
    val radius: Float
)

// Removed Boss class

data class SquadGameState(
    val isPlaying: Boolean = false,
    val isGameOver: Boolean = false,
    val isWon: Boolean = false, // Technically Endless, but maybe high score victory? Let's treat it as endless.
    val score: Int = 0,
    val squadSize: Int = 5,
    val squadPosition: Point3D = Point3D(0f, 0f, 0f),
    val speed: Float = 0.2f,
    val roadWidth: Float = 6.0f,
    val gates: List<Gate> = emptyList(),
    val obstacles: List<Obstacle> = emptyList(),
    val shakeIntensity: Float = 0f,
    val flashColor: Color = Color.Transparent,
    val flashAlpha: Float = 0f
)

// --- ViewModel ---

@HiltViewModel
class SquadEvolutionViewModel @Inject constructor(
    private val pointsManager: PointsManager,
    private val dailyLimitManager: DailyLimitManager,
    private val adMobManager: AdMobManager
) : ViewModel() {

    private val _gameState = MutableStateFlow(SquadGameState())
    val gameState: StateFlow<SquadGameState> = _gameState.asStateFlow()

    private val _dailyLimitState = MutableStateFlow(dailyLimitManager.getLimitState("squad_evolution"))
    val dailyLimitState: StateFlow<DailyLimitManager.LimitState> = _dailyLimitState.asStateFlow()

    private var gameJob: Job? = null
    
    // 3D World Constants
    private val spawnZ = 80.0f
    private val playerZ = 10.0f 
    private val cameraZ = 0.0f
    private val roadWidth = 6.0f

    fun startGame() {
        if (!dailyLimitManager.canPlay("squad_evolution")) return

        dailyLimitManager.decrementPlay("squad_evolution")
        _dailyLimitState.value = dailyLimitManager.getLimitState("squad_evolution")

        _gameState.value = SquadGameState(
            isPlaying = true,
            squadSize = 5, // Start with 5 units
            squadPosition = Point3D(0f, 0f, playerZ),
            gates = generateInitialGates(),
            obstacles = emptyList(),
            speed = 0.3f, 
            roadWidth = roadWidth
        )
        
        gameJob?.cancel()
        gameJob = viewModelScope.launch {
            while (_gameState.value.isPlaying && !_gameState.value.isGameOver) {
                updateGameLogic()
                delay(16)
            }
        }
    }

    fun watchAdForExtraPlay(activity: Activity) {
        adMobManager.showRewardedAd(activity) {
            dailyLimitManager.addExtraPlay("squad_evolution")
            _dailyLimitState.value = dailyLimitManager.getLimitState("squad_evolution")
        }
    }

    fun showInterstitial(activity: Activity) {
        adMobManager.showInterstitialAd(activity) {}
    }

    fun moveSquad(deltaX: Float) {
        if (!_gameState.value.isPlaying) return
        val currentX = _gameState.value.squadPosition.x
        val worldDelta = deltaX * roadWidth * 3.0f 
        val newX = (currentX + worldDelta).coerceIn(-roadWidth / 2 + 0.5f, roadWidth / 2 - 0.5f)
        
        _gameState.value = _gameState.value.copy(
            squadPosition = _gameState.value.squadPosition.copy(x = newX)
        )
    }

    private fun updateGameLogic() {
        val state = _gameState.value
        
        val nextState = state.copy(
            shakeIntensity = (state.shakeIntensity * 0.9f).coerceAtLeast(0f),
            flashAlpha = (state.flashAlpha * 0.9f).coerceAtLeast(0f)
        )

        // Endless Logic: Just keep running
        updateRunningPhase(nextState)
    }

    private fun updateRunningPhase(state: SquadGameState) {
        // Move World
        val newGates = state.gates.map { 
            it.copy(position = it.position.copy(z = it.position.z - state.speed)) 
        }.filter { it.position.z > cameraZ - 5.0f }

        val newObstacles = state.obstacles.map { 
            it.copy(position = it.position.copy(z = it.position.z - state.speed)) 
        }.filter { it.position.z > cameraZ - 5.0f }

        val lastGateZ = state.gates.maxOfOrNull { it.position.z } ?: 0f
        val lastObstacleZ = state.obstacles.maxOfOrNull { it.position.z } ?: 0f
        val lastEntityZ = maxOf(lastGateZ, lastObstacleZ)
        
        var spawnedGates = emptyList<Gate>()
        var spawnedObstacles = emptyList<Obstacle>()

        // Endless Spawning
        // As score increases, speed increases slightly
        
        if (lastEntityZ < spawnZ - 35.0f) {
             spawnedGates = generateGates(spawnZ)
        }
        
        if (lastEntityZ < spawnZ - 15.0f && Random.nextFloat() < 0.3f && spawnedGates.isEmpty()) {
            if (lastEntityZ < spawnZ - 20.0f) { 
                spawnedObstacles = listOf(
                    Obstacle(
                        id = Random.nextLong(),
                        position = Point3D((Random.nextFloat() - 0.5f) * roadWidth * 0.8f, 0f, spawnZ),
                        radius = 0.8f
                    )
                )
            }
        }

        var currentSquadSize = state.squadSize
        val remainingGates = (newGates + spawnedGates).toMutableList()
        val itGates = remainingGates.iterator()
        
        var flashColor = state.flashColor
        var flashAlpha = state.flashAlpha
        var shake = state.shakeIntensity
        
        while (itGates.hasNext()) {
            val gate = itGates.next()
            if (abs(gate.position.z - playerZ) < 0.8f) { // Hit zone
                if (state.squadPosition.x > gate.position.x - gate.width/2 && state.squadPosition.x < gate.position.x + gate.width/2) {
                     val newSize = applyGateEffect(currentSquadSize, gate)
                     if (newSize > currentSquadSize) {
                         flashColor = Color.Green
                         flashAlpha = 0.2f
                         shake = 5f
                     } else {
                         flashColor = Color.Red
                         flashAlpha = 0.2f
                         shake = 5f
                     }
                     currentSquadSize = newSize
                     itGates.remove()
                     remainingGates.removeAll { it.rowId == gate.rowId }
                     break 
                }
            }
        }
        
        val remainingObstacles = (newObstacles + spawnedObstacles).toMutableList()
        val itObstacles = remainingObstacles.iterator()
        while (itObstacles.hasNext()) {
            val obs = itObstacles.next()
             if (abs(obs.position.z - playerZ) < 1.0f) {
                if (abs(state.squadPosition.x - obs.position.x) < obs.radius + 1.0f) {
                    currentSquadSize = (currentSquadSize - 3).coerceAtLeast(0)
                    flashColor = Color.Red
                    flashAlpha = 0.5f
                    shake = 15f
                    itObstacles.remove()
                }
            }
        }

        if (currentSquadSize <= 0) {
            endGame(state.score, false)
            return
        }

        // Cap speed to avoid unplayable speeds
        val nextSpeed = (state.speed + 0.0003f).coerceAtMost(1.2f) // Increased acceleration and cap

        _gameState.value = state.copy(
            squadSize = currentSquadSize,
            gates = remainingGates,
            obstacles = remainingObstacles,
            score = state.score + 1, 
            speed = nextSpeed,
            flashColor = flashColor,
            flashAlpha = flashAlpha,
            shakeIntensity = shake
        )
    }

    private fun applyGateEffect(size: Int, gate: Gate): Int {
        return when (gate.type) {
            GateType.MULTIPLY -> size * gate.value
            GateType.ADD -> size + gate.value
            GateType.SUBTRACT -> (size - gate.value).coerceAtLeast(0)
            GateType.DIVIDE -> (size / gate.value).coerceAtLeast(0)
        }
    }

    private fun generateInitialGates(): List<Gate> {
        val gates = mutableListOf<Gate>()
        for (i in 1..2) {
            gates.addAll(generateGates(playerZ + i * 25.0f))
        }
        return gates
    }

    private fun generateGates(z: Float): List<Gate> {
        val rowId = Random.nextLong()
        val type1 = GateType.values().random()
        val val1 = if(type1 == GateType.MULTIPLY) Random.nextInt(2,3) else Random.nextInt(5, 20)
        
        val type2 = if (type1 == GateType.SUBTRACT || type1 == GateType.DIVIDE) GateType.ADD else GateType.values().random()
        val val2 = if(type2 == GateType.MULTIPLY) Random.nextInt(2,4) else Random.nextInt(5, 30)

        val gate1 = Gate(Random.nextLong(), Point3D(-roadWidth / 4, 0f, z), roadWidth / 2 - 0.2f, 5.0f, type1, val1, rowId)
        val gate2 = Gate(Random.nextLong(), Point3D(roadWidth / 4, 0f, z), roadWidth / 2 - 0.2f, 5.0f, type2, val2, rowId)

        return listOf(gate1, gate2)
    }

    private fun endGame(finalScore: Int, won: Boolean) {
        _gameState.value = _gameState.value.copy(isPlaying = false, isGameOver = true, isWon = won)
        pointsManager.earnPoints(finalScore / 5)
        gameJob?.cancel()
    }
}

// --- UI ---

@Composable
fun SquadEvolutionGameScreen(
    viewModel: SquadEvolutionViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val gameState by viewModel.gameState.collectAsState()
    val dailyLimitState by viewModel.dailyLimitState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(gameState.isGameOver) {
        if (gameState.isGameOver || gameState.isWon) {
            if (context is Activity) {
                delay(1000)
                viewModel.showInterstitial(context)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (gameState.isPlaying || gameState.isGameOver) {
            GameCanvas(
                gameState = gameState,
                onMove = { delta -> viewModel.moveSquad(delta) }
            )
            
            if (gameState.flashAlpha > 0.05f) {
                Box(modifier = Modifier.fillMaxSize().background(gameState.flashColor.copy(alpha = gameState.flashAlpha)))
            }
            
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${gameState.squadSize}",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "SCORE: ${gameState.score}",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Yellow,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (!gameState.isPlaying || gameState.isGameOver || gameState.isWon) {
             Box(
                modifier = Modifier.fillMaxSize().background(Color(0xFF102040).copy(alpha = 0.9f)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(if(gameState.isWon) "VICTORY" else "GAME OVER", color = if(gameState.isWon) Color.Yellow else Color.Red, fontSize = 40.sp, fontWeight = FontWeight.Bold)
                    
                    if (dailyLimitState.remainingPlays > 0) {
                        Button(onClick = { viewModel.startGame() }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E676))) {
                            Text("START GAME", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(onClick = { if (context is Activity) viewModel.watchAdForExtraPlay(context) }) {
                            Text("WATCH AD TO PLAY")
                        }
                    }
                    Button(onClick = onNavigateBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) { Text("EXIT") }
                }
            }
        }
        
        AndroidView(
            factory = { context -> AdView(context).apply { setAdSize(AdSize.BANNER); adUnitId = com.example.ffguide.data.AdConfig.BANNER_AD_UNIT_ID; loadAd(AdRequest.Builder().build()) } },
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
        )
    }
}

@Composable
fun GameCanvas(
    gameState: SquadGameState,
    onMove: (Float) -> Unit
) {
    val textMeasurer = rememberTextMeasurer()
    val spikes = ImageBitmap.imageResource(id = R.drawable.obstacle_spikes)

    Canvas(
        modifier = Modifier.fillMaxSize().pointerInput(Unit) {
            detectDragGestures { change, dragAmount ->
                change.consume()
                onMove(dragAmount.x / size.width)
            }
        }
    ) {
        val w = size.width
        val h = size.height
        
        val shakeX = (if(gameState.shakeIntensity > 0) Random.nextFloat()-0.5f else 0f) * gameState.shakeIntensity
        val shakeY = (if(gameState.shakeIntensity > 0) Random.nextFloat()-0.5f else 0f) * gameState.shakeIntensity
        
        translate(shakeX, shakeY) {
            drawRect(color = Color(0xFF2196F3), size = size)
            
            val roadW = w * 0.6f
            val roadLeft = (w - roadW) / 2f
            
            drawRect(color = Color(0xFF9E9E9E), topLeft = Offset(roadLeft, 0f), size = Size(roadW, h))
            val lineOffset = (System.currentTimeMillis() / 10) % 100
            for (y in -100 until h.toInt() step 100) {
                drawRect(Color.White.copy(0.5f), topLeft = Offset(w/2 - 5f, y.toFloat() + lineOffset), size = Size(10f, 60f))
            }
            
            fun worldToScreen(p: Point3D): Offset {
                val screenX = w/2 + (p.x / gameState.roadWidth) * roadW
                val relativeZ = p.z - gameState.squadPosition.z + 15
                val screenY = h - (relativeZ * 20f)
                return Offset(screenX, screenY)
            }
            
            fun scaleAt(z: Float): Float {
                val dist = (z - gameState.squadPosition.z + 20).coerceAtLeast(1f)
                return (250f / (dist + 50f)).coerceIn(0.5f, 2.0f)
            }

            val entities = mutableListOf<Any>()
            entities.addAll(gameState.gates)
            entities.addAll(gameState.obstacles)
            
            entities.sortedByDescending { 
                when(it) {
                    is Gate -> it.position.z
                    is Obstacle -> it.position.z
                    else -> 0f
                }
            }.forEach { entity ->
                try {
                    when(entity) {
                        is Gate -> {
                            val center = worldToScreen(entity.position)
                            val scale = scaleAt(entity.position.z)
                            if (center.y > -200 && center.y < h + 200) {
                                val gw = entity.width / gameState.roadWidth * roadW 
                                val gh = 150f * scale
                                val color = if (entity.type == GateType.MULTIPLY || entity.type == GateType.ADD) 
                                            Color(0xFF00E676).copy(0.4f) else Color(0xFFFF1744).copy(0.4f)
                                
                                drawRect(color, topLeft = Offset(center.x - gw/2, center.y - gh), size = Size(gw, gh))
                                drawRect(color.copy(1f), topLeft = Offset(center.x - gw/2, center.y - gh), size = Size(gw, gh), style = androidx.compose.ui.graphics.drawscope.Stroke(width = 5f))
                                
                                val txt = "${if(entity.type==GateType.MULTIPLY) "x" else if(entity.type==GateType.ADD) "+" else if(entity.type == GateType.SUBTRACT) "-" else "÷"}${entity.value}"
                                drawText(textMeasurer, txt, topLeft = Offset(center.x - 30 * scale, center.y - gh/2 - 20 * scale), style = TextStyle(color = Color.White, fontSize = (30 * scale).sp, fontWeight = FontWeight.Bold))
                            }
                        }
                        is Obstacle -> {
                             val center = worldToScreen(entity.position)
                             val scale = scaleAt(entity.position.z)
                             val r = entity.radius * 40f * scale
                             if (center.y > -100 && center.y < h + 100) {
                                 drawImage(spikes, dstOffset = IntOffset((center.x - r).toInt(), (center.y - r).toInt()), dstSize = androidx.compose.ui.unit.IntSize((r*2).toInt(), (r*2).toInt()))
                             }
                        }
                    }
                } catch (e: Exception) { /* Safe */ }
            }
            
            val squadPos = worldToScreen(gameState.squadPosition)
            val squadScale = scaleAt(gameState.squadPosition.z)
            val memberSize = 40f * squadScale
            val time = System.currentTimeMillis()
            
            for (i in 0 until gameState.squadSize.coerceAtMost(100)) {
                val r = Random(i)
                val offX = (r.nextFloat() - 0.5f) * 100f * squadScale
                val offY = (r.nextFloat() - 0.5f) * 60f * squadScale
                val bounce = abs(sin(time / 100f + i)) * 10f * squadScale
                
                try {
                    drawCircle(Color(0xFF2979FF), radius = memberSize/3, center = Offset(squadPos.x + offX, squadPos.y + offY - bounce))
                    drawCircle(Color(0xFFBBDEFB), radius = memberSize/3 * 0.4f, center = Offset(squadPos.x + offX, squadPos.y + offY - bounce - memberSize/3))
                } catch (e: Exception) {}
            }
        }
    }
}
