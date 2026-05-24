package com.emulador.gameunlocker.ui.sensitivity

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.emulador.gameunlocker.ui.components.CoachAdSlot
import com.emulador.gameunlocker.ui.components.CoachGuideCard
import com.emulador.gameunlocker.ui.components.CoachPremiumPanel
import com.emulador.gameunlocker.ui.components.CoachPrimaryToolCard
import com.emulador.gameunlocker.ui.components.CoachScaffold
import com.emulador.gameunlocker.ui.components.CoachSectionHeader

private const val AdvancedSensitivityId = "pro_sens"

@Composable
fun SensiLabScreen(
    points: Int,
    advancedUnlocked: Boolean,
    onUnlockAdvanced: () -> Unit
) {
    var mode by remember { mutableStateOf(SensiMode.ENTRY) }
    var quickPreset by remember { mutableStateOf<SensiRecommendation?>(null) }

    when (mode) {
        SensiMode.ENTRY -> SensiEntry(
            points = points,
            onWizard = { mode = SensiMode.WIZARD },
            onPreset = {
                quickPreset = SensiRecommendationEngine().recommend(quickPresetProfile())
                mode = SensiMode.PRESET
            }
        )
        SensiMode.WIZARD -> SensiWizard(
            points = points,
            advancedUnlocked = advancedUnlocked,
            onUnlockAdvanced = onUnlockAdvanced,
            onExit = { mode = SensiMode.ENTRY }
        )
        SensiMode.PRESET -> SensiResult(
            points = points,
            title = "Preset rapido",
            recommendation = requireNotNull(quickPreset),
            advancedUnlocked = advancedUnlocked,
            onUnlockAdvanced = onUnlockAdvanced,
            onBack = { mode = SensiMode.ENTRY }
        )
    }
}

@Composable
private fun SensiEntry(points: Int, onWizard: () -> Unit, onPreset: () -> Unit) {
    CoachScaffold(
        title = "Sensi Lab",
        subtitle = "Sensibilidad",
        points = points,
        adSlot = { CoachAdSlot() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = padding.calculateTopPadding(),
                end = 20.dp,
                bottom = 18.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                CoachPrimaryToolCard(
                    eyebrow = "Diagnostico guiado",
                    title = "Encuentra tu config",
                    description = "Responde sobre pantalla, dedos, rol y problema de mira para empezar con una base util.",
                    primaryAction = "Iniciar",
                    onPrimaryAction = onWizard,
                    secondaryAction = "Preset rapido",
                    onSecondaryAction = onPreset
                )
            }
            item {
                CoachSectionHeader(title = "Que recibes gratis")
            }
            item {
                CoachGuideCard(
                    title = "Valores base",
                    description = "General, punto rojo, 2x, 4x, sniper y free look para probar hoy.",
                    metadata = "Resultado inicial",
                    onClick = onWizard
                )
            }
            item {
                CoachGuideCard(
                    title = "Prueba de calibracion",
                    description = "Una instruccion corta para saber si debes subir o bajar sensibilidad.",
                    metadata = "Practica",
                    onClick = onWizard
                )
            }
        }
    }
}

@Composable
private fun SensiWizard(
    points: Int,
    advancedUnlocked: Boolean,
    onUnlockAdvanced: () -> Unit,
    onExit: () -> Unit
) {
    val steps = remember { sensiSteps() }
    var stepIndex by remember { mutableIntStateOf(0) }
    var answers by remember { mutableStateOf(defaultAnswers()) }
    val profile = answers.toProfile()

    if (stepIndex == steps.lastIndex + 1) {
        SensiResult(
            points = points,
            title = "Tu sensibilidad",
            recommendation = SensiRecommendationEngine().recommend(profile),
            advancedUnlocked = advancedUnlocked,
            onUnlockAdvanced = onUnlockAdvanced,
            onBack = { stepIndex = steps.lastIndex },
            onExit = onExit
        )
        return
    }

    val step = steps[stepIndex]

    CoachScaffold(
        title = "Sensi Lab",
        subtitle = "Pregunta ${stepIndex + 1} de ${steps.size}",
        points = points
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
                .padding(top = padding.calculateTopPadding(), bottom = 18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LinearProgressIndicator(
                progress = (stepIndex + 1).toFloat() / steps.size,
                modifier = Modifier.fillMaxWidth()
            )
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(text = step.question, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        text = step.helper,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    step.choices.forEach { choice ->
                        SensiChoiceTile(
                            choice = choice,
                            selected = step.selected(answers) == choice.key,
                            onClick = { answers = step.update(answers, choice.key) }
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = {
                        if (stepIndex == 0) onExit() else stepIndex -= 1
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (stepIndex == 0) "Salir" else "Atras")
                }
                Button(
                    onClick = { stepIndex += 1 },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (stepIndex == steps.lastIndex) "Ver resultado" else "Siguiente")
                }
            }
        }
    }
}

@Composable
private fun SensiChoiceTile(choice: SensiChoice, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(11.dp),
        color = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = choice.label,
                color = if (selected) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = choice.detail,
                color = if (selected) MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.75f) else MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun SensiResult(
    points: Int,
    title: String,
    recommendation: SensiRecommendation,
    advancedUnlocked: Boolean,
    onUnlockAdvanced: () -> Unit,
    onBack: () -> Unit,
    onExit: (() -> Unit)? = null
) {
    CoachScaffold(
        title = title,
        subtitle = recommendation.title,
        points = points,
        adSlot = { CoachAdSlot() }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = padding.calculateTopPadding(),
                end = 20.dp,
                bottom = 18.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                CoachGuideCard(
                    title = recommendation.explanation,
                    description = recommendation.quickTestInstruction,
                    metadata = "Resultado inicial",
                    onClick = {}
                )
            }
            item {
                CoachSectionHeader(title = "Valores base")
            }
            item {
                SensiValuesCard(recommendation.baseValues)
            }
            item {
                CalibrationPlanCard(recommendation.calibrationPlan)
            }
            item {
                if (advancedUnlocked) {
                    AdvancedVariants(recommendation.advancedVariants)
                } else {
                    CoachPremiumPanel(
                        title = "Ajuste avanzado",
                        description = "Variantes por rango, HUD y plan de calibracion. Desbloquea con puntos.",
                        action = "500 pts",
                        onAction = onUnlockAdvanced
                    )
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) {
                        Text("Ajustar")
                    }
                    if (onExit != null) {
                        Button(onClick = onExit, modifier = Modifier.weight(1f)) {
                            Text("Inicio Sensi")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalibrationPlanCard(steps: List<SensiCalibrationStep>) {
    CoachGuideCard(
        title = "Despues de probar",
        description = steps.joinToString(separator = "\n") { step ->
            "${step.whenThisHappens} ${step.adjustment}"
        },
        metadata = "Calibracion",
        onClick = {}
    )
}

@Composable
private fun SensiValuesCard(values: SensitivityValues) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            SensiValue("General", values.general)
            SensiValue("Punto rojo", values.redDot)
            SensiValue("Mira 2x", values.twoXScope)
            SensiValue("Mira 4x", values.fourXScope)
            SensiValue("Sniper", values.sniperScope)
            SensiValue("Free look", values.freeLook)
        }
    }
}

@Composable
private fun SensiValue(label: String, value: Int) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value.toString(), fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AdvancedVariants(variants: List<SensiVariant>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        CoachSectionHeader(title = "Variantes avanzadas")
        variants.forEach { variant ->
            CoachGuideCard(
                title = variant.title,
                description = "General ${variant.values.general} · Punto rojo ${variant.values.redDot}",
                metadata = variant.focus,
                onClick = {}
            )
        }
    }
}

private enum class SensiMode { ENTRY, WIZARD, PRESET }

private data class SensiChoice(val key: String, val label: String, val detail: String)

private data class SensiAnswers(
    val devicePerformance: DevicePerformance,
    val screenSize: ScreenSize,
    val controlStyle: ControlStyle,
    val hudPreference: HudPreference,
    val playStyle: PlayStyle,
    val combatRange: CombatRange,
    val aimingProblem: AimingProblem
) {
    fun toProfile() = SensiProfile(
        devicePerformance = devicePerformance,
        screenSize = screenSize,
        controlStyle = controlStyle,
        hudPreference = hudPreference,
        playStyle = playStyle,
        combatRange = combatRange,
        aimingProblem = aimingProblem,
        playerLevel = null
    )
}

private data class SensiStep(
    val question: String,
    val helper: String,
    val choices: List<SensiChoice>,
    val selected: (SensiAnswers) -> String,
    val update: (SensiAnswers, String) -> SensiAnswers
)

private fun defaultAnswers() = SensiAnswers(
    devicePerformance = DevicePerformance.STABLE,
    screenSize = ScreenSize.MEDIUM,
    controlStyle = ControlStyle.THREE_FINGERS,
    hudPreference = HudPreference.BALANCED,
    playStyle = PlayStyle.RUSHER,
    combatRange = CombatRange.BALANCED,
    aimingProblem = AimingProblem.NONE
)

private fun quickPresetProfile() = defaultAnswers().toProfile()

private fun sensiSteps(): List<SensiStep> = listOf(
    SensiStep(
        question = "Como corre tu dispositivo?",
        helper = "La respuesta cambia cuanta velocidad conviene usar.",
        choices = listOf(
            choice("LIMITED", "Limitado", "FPS variable o telefono basico"),
            choice("STABLE", "Estable", "Juegas fluido la mayor parte del tiempo"),
            choice("HIGH", "Alto rendimiento", "FPS alto y respuesta rapida")
        ),
        selected = { it.devicePerformance.name },
        update = { answers, key -> answers.copy(devicePerformance = DevicePerformance.valueOf(key)) }
    ),
    SensiStep(
        question = "Que pantalla usas?",
        helper = "El recorrido del dedo cambia con el tamano del panel.",
        choices = listOf(
            choice("SMALL", "Compacta", "Telefono pequeno"),
            choice("MEDIUM", "Media", "La mayoria de telefonos"),
            choice("LARGE", "Grande", "Panel amplio o tablet")
        ),
        selected = { it.screenSize.name },
        update = { answers, key -> answers.copy(screenSize = ScreenSize.valueOf(key)) }
    ),
    SensiStep(
        question = "Cuantos dedos controlan tu HUD?",
        helper = "Esto ayuda a equilibrar rapidez y estabilidad.",
        choices = listOf(
            choice("TWO_FINGERS", "2 dedos", "Simple y directo"),
            choice("THREE_FINGERS", "3 dedos", "Mas acciones sin perder control"),
            choice("FOUR_PLUS_FINGERS", "4 o mas", "HUD avanzado")
        ),
        selected = { it.controlStyle.name },
        update = { answers, key -> answers.copy(controlStyle = ControlStyle.valueOf(key)) }
    ),
    SensiStep(
        question = "Que priorizas en tu HUD?",
        helper = "Elegimos una base para drag, balance o miras.",
        choices = listOf(
            choice("BALANCED", "Balance", "Control general para ranked"),
            choice("DRAG_HEADSHOT", "Drag headshot", "Subir mira rapido"),
            choice("PRECISE_SCOPE", "Precision", "Miras y larga distancia")
        ),
        selected = { it.hudPreference.name },
        update = { answers, key -> answers.copy(hudPreference = HudPreference.valueOf(key)) }
    ),
    SensiStep(
        question = "Cual es tu rol mas comun?",
        helper = "El estilo de pelea orienta la recomendacion.",
        choices = listOf(
            choice("RUSHER", "Rusher", "Entro y presiono"),
            choice("SUPPORT", "Soporte", "Cubrir y cerrar peleas"),
            choice("ANCHOR", "Anchor", "Controlar distancia y zona")
        ),
        selected = { it.playStyle.name },
        update = { answers, key -> answers.copy(playStyle = PlayStyle.valueOf(key)) }
    ),
    SensiStep(
        question = "Donde peleas mejor?",
        helper = "La distancia manda sobre la velocidad de la base.",
        choices = listOf(
            choice("CLOSE", "Cerca", "Close range y paredes"),
            choice("BALANCED", "Mixto", "Ranked completo"),
            choice("LONG", "Lejos", "Miras y control")
        ),
        selected = { it.combatRange.name },
        update = { answers, key -> answers.copy(combatRange = CombatRange.valueOf(key)) }
    ),
    SensiStep(
        question = "Que falla hoy en tu mira?",
        helper = "Hacemos un ajuste inicial sobre la base.",
        choices = listOf(
            choice("NONE", "Aun no se", "Dame un punto equilibrado"),
            choice("AIM_STAYS_LOW", "No sube", "El drag queda al pecho"),
            choice("OVERSHOOTS_HEAD", "Se pasa", "Sube mas de la cabeza"),
            choice("DRAG_SHAKES", "Tiembla", "Pierdo estabilidad al arrastrar"),
            choice("TRACKING_BREAKS", "Pierdo tracking", "No sigo al objetivo")
        ),
        selected = { it.aimingProblem.name },
        update = { answers, key -> answers.copy(aimingProblem = AimingProblem.valueOf(key)) }
    )
)

private fun choice(key: String, label: String, detail: String) = SensiChoice(key, label, detail)
