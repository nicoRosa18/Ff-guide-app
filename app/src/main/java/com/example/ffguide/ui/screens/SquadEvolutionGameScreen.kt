package com.example.ffguide.ui.screens

import android.app.Activity
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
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
import kotlin.random.Random
import com.example.ffguide.data.GameState
import com.example.ffguide.data.Gate
import com.example.ffguide.data.GateType
import com.example.ffguide.data.Obstacle
import com.example.ffguide.data.SquadMember
import com.example.ffguide.data.Point3D
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.example.ffguide.R
import androidx.compose.ui.graphics.drawscope.translate
import kotlin.math.sin

// --- ViewModel ---

// --- ViewModel ---

@HiltViewModel
class SquadEvolutionViewModel @Inject constructor(
    private val pointsManager: PointsManager,
    private val dailyLimitManager: DailyLimitManager,
    private val adMobManager: AdMobManager
) : ViewModel() {

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _dailyLimitState = MutableStateFlow(dailyLimitManager.getLimitState("squad_evolution"))
    val dailyLimitState: StateFlow<DailyLimitManager.LimitState> = _dailyLimitState.asStateFlow()

    private var gameJob: Job? = null
    
    // 3D World Constants
    private val spawnZ = 50.0f // How far away objects spawn
    private val playerZ = 5.0f // Player position
    private val cameraZ = 0.0f // Camera position
    private val roadWidth = 4.0f

    fun startGame() {
        if (!dailyLimitManager.canPlay("squad_evolution")) return

        dailyLimitManager.decrementPlay("squad_evolution")
        _dailyLimitState.value = dailyLimitManager.getLimitState("squad_evolution")

        _gameState.value = GameState(
            isPlaying = true,
            squadSize = 1,
            squadPosition = Point3D(0f, 0f, playerZ),
            gates = generateInitialGates(),
            obstacles = emptyList(),
            speed = 0.2f,
            roadWidth = roadWidth
        )
        
        gameJob?.cancel()
        gameJob = viewModelScope.launch {
            while (_gameState.value.isPlaying) {
                updateGameLogic()
                delay(16) // ~60 FPS
            }
        }
    }

    fun watchAdForExtraPlay(activity: Activity) {
        adMobManager.showRewardedAd(activity) {
            dailyLimitManager.addExtraPlay("squad_evolution")
            _dailyLimitState.value = dailyLimitManager.getLimitState("squad_evolution")
            startGame()
        }
    }

    fun moveSquad(deltaX: Float) {
        if (!_gameState.value.isPlaying) return
        val currentX = _gameState.value.squadPosition.x
        // Map delta (screen ratio) to world units
        val worldDelta = deltaX * roadWidth * 2 
        val newX = (currentX + worldDelta).coerceIn(-roadWidth / 2 + 0.5f, roadWidth / 2 - 0.5f)
        
        _gameState.value = _gameState.value.copy(
            squadPosition = _gameState.value.squadPosition.copy(x = newX)
        )
    }

    private fun updateGameLogic() {
        val state = _gameState.value
        if (!state.isPlaying || state.isGameOver) return

        // Move entities towards player (decrease Z)
        // Actually, we keep player fixed and move world towards camera
        // Or better: Objects have Z, they decrease Z. Player is at fixed Z.
        
        val newGates = state.gates.map { 
            it.copy(position = it.position.copy(z = it.position.z - state.speed)) 
        }.filter { it.position.z > cameraZ + 1.0f } // Remove if behind camera

        val newObstacles = state.obstacles.map { 
            it.copy(position = it.position.copy(z = it.position.z - state.speed)) 
        }.filter { it.position.z > cameraZ + 1.0f }

        // Spawn new entities
        val lastGateZ = state.gates.maxOfOrNull { it.position.z } ?: 0f
        val spawnedGates = if (lastGateZ < spawnZ - 15.0f) {
             generateGates(spawnZ)
        } else emptyList()

        // Collision Detection
        var currentSquadSize = state.squadSize
        val playerRadius = 0.5f // World units

        // Check Gates
        val remainingGates = (newGates + spawnedGates).toMutableList()
        val itGates = remainingGates.iterator()
        while (itGates.hasNext()) {
            val gate = itGates.next()
            // Check Z overlap (depth)
            if (abs(gate.position.z - playerZ) < 0.5f) {
                // Check X overlap (width)
                // Gate width is in world units
                val gateLeft = gate.position.x - gate.width / 2
                val gateRight = gate.position.x + gate.width / 2
                
                if (state.squadPosition.x > gateLeft && state.squadPosition.x < gateRight) {
                     currentSquadSize = applyGateEffect(currentSquadSize, gate)
                     itGates.remove() // Consume gate
                }
            }
        }

        // Check Game Over
        if (currentSquadSize <= 0) {
            endGame(state.score)
            return
        }

        // Update State
        // Animate squad members (bobbing effect)
        val time = System.currentTimeMillis() / 100f
        // We don't store individual animation state in VM to keep it simple, 
        // but we could. For now, we'll let the UI handle the visual bobbing based on time
        // or update it here if we want strict state.
        // Let's just update speed and score here.
        
        _gameState.value = state.copy(
            squadSize = currentSquadSize,
            gates = remainingGates,
            obstacles = newObstacles,
            score = state.score + 1,
            speed = (state.speed + 0.0001f).coerceAtMost(0.8f)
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
        for (i in 1..3) {
            gates.addAll(generateGates(playerZ + i * 15.0f))
        }
        return gates
    }

    private fun generateGates(z: Float): List<Gate> {
        val type = GateType.values().random()
        val value = when (type) {
            GateType.MULTIPLY -> Random.nextInt(2, 4)
            GateType.ADD -> Random.nextInt(5, 20)
            GateType.SUBTRACT -> Random.nextInt(5, 15)
            GateType.DIVIDE -> Random.nextInt(2, 3)
        }
        
        val color = when (type) {
            GateType.MULTIPLY, GateType.ADD -> Color(0xFF4CAF50) // Green
            GateType.SUBTRACT, GateType.DIVIDE -> Color(0xFFF44336) // Red
        }

        // Left Gate
        val gate1 = Gate(
            id = Random.nextLong(),
            position = Point3D(-roadWidth / 4, 0f, z),
            width = roadWidth / 2 - 0.2f,
            height = 2.0f,
            type = type,
            value = value,
            color = color
        )
        
        val type2 = GateType.values().random()
        val value2 = Random.nextInt(2, 10)
        val color2 = if (type2 == GateType.MULTIPLY || type2 == GateType.ADD) Color(0xFF4CAF50) else Color(0xFFF44336)

        // Right Gate
        val gate2 = Gate(
            id = Random.nextLong(),
            position = Point3D(roadWidth / 4, 0f, z),
            width = roadWidth / 2 - 0.2f,
            height = 2.0f,
            type = type2,
            value = value2,
            color = color2
        )

        return listOf(gate1, gate2)
    }

    private fun endGame(finalScore: Int) {
        _gameState.value = _gameState.value.copy(
            isPlaying = false,
            isGameOver = true
        )
        pointsManager.earnPoints(finalScore / 10)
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
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp

    Box(modifier = Modifier.fillMaxSize()) {
        if (gameState.isPlaying) {
            GameCanvas(
                gameState = gameState,
                onMove = { delta -> viewModel.moveSquad(delta) }
            )
            
            // Score Display
            Text(
                text = "Score: ${gameState.score}",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 48.dp)
            )
        } else {
            // Menu / Game Over Overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.8f)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = if (gameState.isGameOver) "GAME OVER" else "SQUAD EVOLUTION",
                        style = MaterialTheme.typography.displayMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    
                    if (gameState.isGameOver) {
                        Text(
                            text = "Final Score: ${gameState.score}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.Yellow
                        )
                    }

                    if (dailyLimitState.remainingPlays > 0) {
                        Button(
                            onClick = { viewModel.startGame() },
                            modifier = Modifier.width(200.dp)
                        ) {
                            Text(if (gameState.isGameOver) "Play Again" else "Start Game")
                        }
                        Text(
                            text = "Plays remaining: ${dailyLimitState.remainingPlays}",
                            color = Color.Gray
                        )
                    } else {
                        Text(
                            text = "No plays remaining today!",
                            color = Color.Red
                        )
                        Button(
                            onClick = {
                                if (context is Activity) {
                                    viewModel.watchAdForExtraPlay(context)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                        ) {
                            Text("Watch Ad for Extra Play")
                        }
                    }
                    
                    Button(
                        onClick = onNavigateBack,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                    ) {
                        Text("Exit")
                    }
                }
            }
        }
        
        // Banner Ad
        AndroidView(
            factory = { context ->
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    adUnitId = "ca-app-pub-3940256099942544/6300978111" // Test Banner
                    loadAd(AdRequest.Builder().build())
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        )
    }
}

@Composable
fun GameCanvas(
    gameState: GameState,
    onMove: (Float) -> Unit
) {
    val runnerPainter = rememberVectorPainter(image = ImageVector.vectorResource(id = R.drawable.ic_runner))
    
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    // Convert drag pixels to screen ratio (0.0 - 1.0)
                    val deltaRatio = dragAmount.x / size.width
                    onMove(deltaRatio)
                }
            }
    ) {
        val width = size.width
        val height = size.height
        val centerX = width / 2
        val centerY = height / 2
        
        // 3D Projection Constants
        val focalLength = 300f
        val cameraY = 100f // Camera height
        val cameraZ = 0f
        val maxViewDistance = 100f // Fog distance
        
        fun project(point: Point3D): Offset {
            val scale = focalLength / (point.z + focalLength / 10) // Simple perspective
            val x = centerX + point.x * scale * 50 // Scale world units to pixels
            val y = centerY + (point.y + cameraY) * scale // Adjust for camera height
            
            // Revised Projection for Road (Horizon at top)
            val horizonY = height * 0.3f
            val groundY = height
            
            val zFactor = 1f / (point.z * 0.1f + 1f) // 1.0 at Z=0, approaches 0 at Z=inf
            
            val screenY = groundY - (groundY - horizonY) * (1 - zFactor)
            val screenX = centerX + point.x * width * 0.5f * zFactor
            
            return Offset(screenX, screenY)
        }
        
        fun scaleAtZ(z: Float): Float {
             return 1f / (z * 0.1f + 1f)
        }
        
        fun getFogAlpha(z: Float): Float {
            return (1f - (z / maxViewDistance)).coerceIn(0f, 1f)
        }

        // Draw Sky
        drawRect(
            color = Color(0xFF1A1A2E), // Dark Blue
            topLeft = Offset(0f, 0f),
            size = Size(width, height)
        )
        
        // Draw Horizon Grid (Retro Style)
        val horizonY = height * 0.3f
        
        // Draw Ground
        val groundPath = Path().apply {
            moveTo(0f, height)
            lineTo(width, height)
            lineTo(width, horizonY)
            lineTo(0f, horizonY)
            close()
        }
        drawPath(groundPath, Color(0xFF16213E)) // Darker Blue Ground
        
        // Draw Moving Grid Lines (Floor)
        val gridSpeed = (System.currentTimeMillis() % 1000) / 1000f
        for (i in 0..15) {
            val z = i * 5f - gridSpeed * 5f
            if (z < 0) continue
            
            val p1 = project(Point3D(-10f, 0f, z))
            val p2 = project(Point3D(10f, 0f, z))
            val alpha = 0.3f * getFogAlpha(z)
            
            drawLine(
                color = Color(0xFFE94560).copy(alpha = alpha), // Neon Red
                start = p1,
                end = p2,
                strokeWidth = 2f * scaleAtZ(z)
            )
        }
        
        // Draw Vertical Grid Lines
        for (i in -2..2) {
            val x = i * 2f
            val pStart = project(Point3D(x, 0f, 0f))
            val pEnd = project(Point3D(x, 0f, maxViewDistance))
            drawLine(
                color = Color(0xFFE94560).copy(alpha = 0.3f),
                start = pStart,
                end = pEnd,
                strokeWidth = 2f
            )
        }

        // Draw Entities (Sorted by Z - Painter's Algorithm)
        // We want to draw farthest first
        
        // Sort gates by Z descending
        gameState.gates.sortedByDescending { it.position.z }.forEach { gate ->
            val gatePos = gate.position
            val scale = scaleAtZ(gatePos.z)
            val alpha = getFogAlpha(gatePos.z)
            
            if (alpha > 0) {
                val pCenter = project(gatePos)
                val gateW = gate.width * width * 0.5f * scale
                val gateH = gate.height * height * 0.1f * scale // Arbitrary height scale
                
                val topLeft = Offset(pCenter.x - gateW / 2, pCenter.y - gateH)
                
                // Draw Gate Frame
                drawRect(
                    color = gate.color.copy(alpha = 0.8f * alpha),
                    topLeft = topLeft,
                    size = Size(gateW, gateH)
                )
                
                // Draw Gate Text/Symbol (Simplified)
                drawCircle(
                    color = Color.White.copy(alpha = alpha),
                    radius = 10f * scale,
                    center = Offset(pCenter.x, pCenter.y - gateH / 2)
                )
            }
        }
        
        // Draw Squad (Player)
        val squadPos = gameState.squadPosition
        val squadScale = scaleAtZ(squadPos.z)
        val squadCenter = project(squadPos)
        
        // Animation Cycle
        val time = System.currentTimeMillis() / 100f
        
        // Draw Squad Members
        val memberSize = 24.dp.toPx() * squadScale
        val maxVisible = 30
        val countToDraw = gameState.squadSize.coerceAtMost(maxVisible)
        
        // Draw a cluster based on count
        for (i in 0 until countToDraw) {
            // Deterministic random position based on index to keep them stable
            val r = Random(i)
            val offsetX = (r.nextFloat() - 0.5f) * 100f * squadScale
            val offsetY = (r.nextFloat() - 0.5f) * 50f * squadScale
            
            // Bobbing Animation
            val bounce = sin(time + i) * 5f * squadScale
            
            val drawPos = Offset(
                squadCenter.x + offsetX - memberSize/2,
                squadCenter.y + offsetY - memberSize + bounce
            )
            
            // Shadow
            drawOval(
                color = Color.Black.copy(alpha = 0.5f),
                topLeft = Offset(squadCenter.x + offsetX - memberSize/2, squadCenter.y + offsetY),
                size = Size(memberSize, memberSize / 3)
            )
            
            // Runner Sprite
            translate(left = drawPos.x, top = drawPos.y) {
                with(runnerPainter) {
                    draw(
                        size = Size(memberSize, memberSize),
                        alpha = 1.0f
                    )
                }
            }
        }
    }
    
    // Overlay Text for Squad Size
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "${gameState.squadSize}",
            style = MaterialTheme.typography.displaySmall,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 120.dp)
        )
    }
}
