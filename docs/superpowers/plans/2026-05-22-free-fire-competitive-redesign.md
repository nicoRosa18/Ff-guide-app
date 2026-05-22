# Free Fire Competitive Redesign Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Turn the current rewards-first Free Fire app into a modern `Utility Clean` competitive companion with a `Coach Hub` home and a flagship `Sensi Lab` flow while preserving the existing points, unlocks, ads, rewards, and legacy destinations.

**Architecture:** Introduce a small Compose design system and new product-area modules beside the current screen package, then migrate navigation and high-value screens into those modules in slices. Keep recommendation and guide data in pure Kotlin models/repositories that can be unit-tested without Compose, and keep existing monetization managers as integration points instead of rewriting them during the redesign.

**Tech Stack:** Kotlin, Jetpack Compose Material 3, Compose Navigation, Hilt, StateFlow, JUnit 4, Android Compose previews and emulator screenshot verification.

---

## Context and Constraints

- Approved design spec: `docs/superpowers/specs/2026-05-22-free-fire-competitive-redesign-design.md`
- Current implementation uses `app/src/main/java/com/emulador/gameunlocker`.
- The working tree already has a large package rename and many staged asset/code changes. Every implementation task must inspect `git status --short` first and avoid reverting unrelated changes.
- The app currently has no unit or instrumentation test source files under `app/src/test` or `app/src/androidTest`. Add focused unit tests for pure Kotlin logic first; use emulator verification for Compose layout and navigation slices.
- Use JDK 17 for Gradle commands in this repo. The current Gradle/Kotlin setup fails under Java 25.
- Do not remove points, rewarded ads, unlocks, daily rewards, ranking, banner ads, or legacy routes during the first redesign.
- Keep the first release local-content based. Patch-sensitive data should have `reviewedAt` metadata and content boundaries that can later move to remote or asset-backed storage.

## Target File Structure

### Design System and Shared UI

- Modify `app/src/main/java/com/emulador/gameunlocker/ui/theme/Color.kt`
  - Replace neon-first colors with reusable Utility Clean color tokens while retaining compatibility aliases until migrated screens move off legacy tokens.
- Modify `app/src/main/java/com/emulador/gameunlocker/ui/theme/Theme.kt`
  - Expose the new Material 3 scheme and system bar behavior.
- Modify `app/src/main/java/com/emulador/gameunlocker/ui/theme/Type.kt`
  - Move body and compact UI text to readable typography; reserve decorative FF styling only where intentionally used.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/components/CoachScaffold.kt`
  - App scaffold, top bar, navigation shell, content padding, and banner-safe slots.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/components/CoachCards.kt`
  - Primary CTA, section headers, tool cards, guide cards, points badge, chips, and premium panels.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/components/CoachAdSlot.kt`
  - Predictable banner container that wraps existing banner rendering.

### Product Models and Content

- Create `app/src/main/java/com/emulador/gameunlocker/data/content/GuideModels.kt`
  - Levels, goals, guide summaries, training routine summaries, reviewed-date metadata.
- Create `app/src/main/java/com/emulador/gameunlocker/data/content/CompetitiveGuideRepository.kt`
  - Initial local guide/training summaries for home and guide hubs.
- Create `app/src/test/java/com/emulador/gameunlocker/data/content/CompetitiveGuideRepositoryTest.kt`
  - Verify level filters, IDs, reviewed metadata rules, and expected home modules.

### Home and Navigation

- Create `app/src/main/java/com/emulador/gameunlocker/ui/home/CoachHomeModels.kt`
  - Home section models and shortcut definitions.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/home/CoachHomeScreen.kt`
  - New Coach Hub home.
- Modify `app/src/main/java/com/emulador/gameunlocker/ui/screens/HomeScreen.kt`
  - Reduce to a compatibility wrapper or leave old implementation reachable only while migration is in progress.
- Modify `app/src/main/java/com/emulador/gameunlocker/navigation/Screen.kt`
  - Add `GuidesHub`, `TrainingHub`, `RewardsHub`, `ExtrasHub`, `SensiLab`, `SensiWizard`, and `SensiResult` routes.
- Modify `app/src/main/java/com/emulador/gameunlocker/navigation/AppNavigation.kt`
  - Route the new home and hubs while preserving legacy destinations and ad/interstitial integration.

### Sensi Lab

- Create `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiModels.kt`
  - Wizard answers, question types, presets, result values, advanced content flags.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiRecommendationEngine.kt`
  - Pure recommendation logic.
- Create `app/src/test/java/com/emulador/gameunlocker/ui/sensitivity/SensiRecommendationEngineTest.kt`
  - Recommendation coverage for supported answer combinations and edge cases.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiLabViewModel.kt`
  - Wizard state, points/unlock bridge, result state.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiLabScreen.kt`
  - Preset/wizard entry screen.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiWizardScreen.kt`
  - Multi-step question UI and visible progress.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiResultScreen.kt`
  - Free result plus advanced unlock panel.
- Modify `app/src/main/java/com/emulador/gameunlocker/ui/screens/SensitivityScreen.kt`
  - Reuse or redirect existing sensitivity entry into Sensi Lab.

### Guide and Training Hubs

- Create `app/src/main/java/com/emulador/gameunlocker/ui/guides/GuidesHubScreen.kt`
  - Guide filters by level and goal, links into existing weapon/map/character routes.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/training/TrainingHubScreen.kt`
  - Routine cards, checkpoints, and links to useful existing practice experiences.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/rewards/RewardsHubScreen.kt`
  - Secondary rewards landing page that keeps daily rewards, daily codes, points, and ranking visible without dominating home.
- Create `app/src/main/java/com/emulador/gameunlocker/ui/extras/ExtrasHubScreen.kt`
  - Lower-priority legacy content such as accounts, diamonds, macros, collaboration content, skins, and policy/settings links.

## Task 1: Establish Build and Verification Baseline

**Files:**
- Inspect: `app/build.gradle.kts`
- Inspect: `gradle/libs.versions.toml`
- Inspect: `app/src/main/java/com/emulador/gameunlocker/navigation/AppNavigation.kt`
- Inspect: `app/src/main/java/com/emulador/gameunlocker/ui/screens/HomeScreen.kt`

- [ ] **Step 1: Inspect repository state before touching implementation**

Run:

```bash
git status --short
```

Expected: Existing staged and unstaged package/assets changes are visible; do not reset or unstage them.

- [ ] **Step 2: Verify the app still builds on the supported JDK**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew assembleDebug
```

Expected: `BUILD SUCCESSFUL`. If it fails, capture the root cause before starting the redesign.

- [ ] **Step 3: Record current route and screen hot spots**

Read:

```bash
rg -n "HomeScreen|SensitivityScreen|composable\\(|points|unlock|BannerAd" app/src/main/java/com/emulador/gameunlocker
```

Expected: Confirm the home, sensitivity, navigation, points, unlock, and ad integration files listed above.

- [ ] **Step 4: Commit only if the baseline required code changes**

No commit is needed when this task only verifies the starting point.

## Task 2: Add Utility Clean Theme Foundations

**Files:**
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/theme/Color.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/theme/Theme.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/theme/Type.kt`

- [ ] **Step 1: Add a failing review checklist before editing**

Create a temporary checklist in the task notes for the visual assertions to verify after the edit:

```text
- Home surfaces are readable without image backgrounds.
- Body typography is readable in compact cards.
- Status bar text has enough contrast.
- Legacy screens compiling against old FF/Neon tokens still build.
```

Expected: The checklist defines the exact visual/build assertions for the slice.

- [ ] **Step 2: Implement the new theme tokens**

Update `Color.kt` with neutral background/surface/border/text/accent tokens such as:

```kotlin
val CoachBackground = Color(0xFFF4F5F7)
val CoachSurface = Color(0xFFFFFFFF)
val CoachSurfaceMuted = Color(0xFFEEF1F5)
val CoachBorder = Color(0xFFDCE2EA)
val CoachTextPrimary = Color(0xFF11151B)
val CoachTextSecondary = Color(0xFF536174)
val CoachAccent = Color(0xFF1B5CFF)
```

Keep legacy color values or aliases needed by unmigrated screens until later refresh tasks remove those dependencies.

- [ ] **Step 3: Implement Material 3 scheme and typography changes**

Update `Theme.kt` to use Utility Clean colors and correct light status-bar appearance. Update `Type.kt` so body/title/card typography is readable with zero letter spacing in new surfaces and decorative FF font is not forced onto every paragraph.

- [ ] **Step 4: Build after the theme edit**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew assembleDebug
```

Expected: `BUILD SUCCESSFUL` and no removed legacy token failures.

- [ ] **Step 5: Commit the theme slice**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/theme
git commit -m "feat: add utility clean theme foundations"
```

## Task 3: Build Shared Coach UI Components

**Files:**
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/components/CoachScaffold.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/components/CoachCards.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/components/CoachAdSlot.kt`
- Reuse: `app/src/main/java/com/emulador/gameunlocker/ui/components/BannerAdView.kt`

- [ ] **Step 1: Create the minimal scaffold components**

Implement `CoachScaffold` with stable top/content/bottom slots:

```kotlin
@Composable
fun CoachScaffold(
    title: String,
    points: Int?,
    onPointsClick: (() -> Unit)?,
    bottomBar: @Composable () -> Unit = {},
    adSlot: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
)
```

- [ ] **Step 2: Create reusable card primitives**

Implement focused primitives for the first migrated screens:

```kotlin
@Composable fun CoachPrimaryToolCard(...)
@Composable fun CoachShortcutCard(...)
@Composable fun CoachSectionHeader(...)
@Composable fun CoachGuideCard(...)
@Composable fun CoachPremiumPanel(...)
@Composable fun PointsBadge(...)
```

Expected: New home and Sensi Lab can render without duplicating layout/token logic.

- [ ] **Step 3: Wrap banner placement**

Implement `CoachAdSlot` around `BannerAdView()` with predictable height/padding and no overlap with scroll content or bottom navigation.

- [ ] **Step 4: Add previews for card states**

Add Compose previews covering:

```text
- Primary tool card
- Locked premium panel
- Points badge with a multi-digit count
```

- [ ] **Step 5: Build the component slice**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew assembleDebug
```

Expected: `BUILD SUCCESSFUL`.

- [ ] **Step 6: Commit**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/components
git commit -m "feat: add coach ui components"
```

## Task 4: Introduce Structured Competitive Content Models

**Files:**
- Create: `app/src/main/java/com/emulador/gameunlocker/data/content/GuideModels.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/data/content/CompetitiveGuideRepository.kt`
- Create: `app/src/test/java/com/emulador/gameunlocker/data/content/CompetitiveGuideRepositoryTest.kt`

- [ ] **Step 1: Write failing repository tests**

Add tests like:

```kotlin
@Test
fun filtersGuideSummariesByPlayerLevel() {
    val guides = CompetitiveGuideRepository().guidesFor(PlayerLevel.BEGINNER)
    assertTrue(guides.all { PlayerLevel.BEGINNER in it.levels })
}

@Test
fun patchSensitiveGuidesExposeReviewedDate() {
    val patchSensitive = CompetitiveGuideRepository().allGuides()
        .filter { it.patchSensitive }
    assertTrue(patchSensitive.all { it.reviewedAt != null })
}
```

- [ ] **Step 2: Run tests to verify they fail**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew testDebugUnitTest --tests '*CompetitiveGuideRepositoryTest'
```

Expected: FAIL because repository/models do not exist yet.

- [ ] **Step 3: Add minimal content models**

Implement enums and summaries:

```kotlin
enum class PlayerLevel { BEGINNER, INTERMEDIATE, COMPETITIVE }
enum class ImprovementGoal { AIM, HUD, LOADOUTS, MAPS, ROLES, RANKED, TRAINING }

data class GuideSummary(
    val id: String,
    val title: String,
    val description: String,
    val levels: Set<PlayerLevel>,
    val goals: Set<ImprovementGoal>,
    val patchSensitive: Boolean,
    val reviewedAt: LocalDate?
)
```

Use `java.time.LocalDate` because `minSdk = 24` with core library desugaring must be confirmed before implementation; if desugaring is unavailable, use an ISO date string and document the choice in the code.

- [ ] **Step 4: Add initial local content summaries**

Add enough seeded content to populate:

```text
- Sensitivity/HUD fundamentals
- Beginner ranked mistakes
- Weapon/loadout guide teaser
- Map rotation guide teaser
- Character/role synergy teaser
- 5-minute and 10-minute training routine teasers
```

- [ ] **Step 5: Run focused tests**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew testDebugUnitTest --tests '*CompetitiveGuideRepositoryTest'
```

Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add app/src/main/java/com/emulador/gameunlocker/data/content app/src/test/java/com/emulador/gameunlocker/data/content
git commit -m "feat: add competitive guide content models"
```

## Task 5: Replace Home With Coach Hub

**Files:**
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/home/CoachHomeModels.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/home/CoachHomeScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/HomeScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/navigation/AppNavigation.kt`

- [ ] **Step 1: Extract home contract before redesigning**

Create `CoachHomeModels.kt` with shortcut IDs and route intents for:

```text
- Sensibilidad
- Meta/loadouts
- Mapas
- Entrena
- Personajes
- Recompensas
- Extras
```

Expected: Home rendering does not reconstruct a 15-card rewards catalog inside the composable.

- [ ] **Step 2: Implement first-view Coach Hub**

Implement `CoachHomeScreen` using shared components:

```text
- App identity/value statement
- Points badge
- Sensi Lab primary CTA
- Four improvement shortcuts
- Recommended guide section
- Training routine section
- Rewards teaser
```

- [ ] **Step 3: Preserve existing monetization bridges**

Wire points from the current `HomeViewModel` or a renamed home view model. Keep Earn Points, Rewards, Ranking, daily reward, and existing legacy routes reachable through new secondary entries.

- [ ] **Step 4: Move low-priority home content out of first viewport**

Do not place accounts, diamonds, macros, Jujutsu Kaisen, privacy policy, or large promo image cards in the new primary home list. Keep them reachable later through `ExtrasHub`.

- [ ] **Step 5: Route the new home**

Use `AppNavigation.kt` to make `Screen.Home` render `CoachHomeScreen`. Keep a compatibility wrapper in `HomeScreen.kt` if existing preview/view-model code is still used while migrating.

- [ ] **Step 6: Build and emulator-check home**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew installDebug
adb shell am start -n com.ByNicos.zengood/com.emulador.gameunlocker.MainActivity
```

Expected: App opens, Coach Hub is visible after language selection, banner and scroll content do not overlap on the emulator.

- [ ] **Step 7: Commit**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/home app/src/main/java/com/emulador/gameunlocker/ui/screens/HomeScreen.kt app/src/main/java/com/emulador/gameunlocker/navigation/AppNavigation.kt
git commit -m "feat: add coach hub home"
```

## Task 6: Build Pure Sensi Lab Recommendation Logic

**Files:**
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiModels.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiRecommendationEngine.kt`
- Create: `app/src/test/java/com/emulador/gameunlocker/ui/sensitivity/SensiRecommendationEngineTest.kt`

- [ ] **Step 1: Write failing recommendation tests**

Cover complete and partial inputs:

```kotlin
@Test
fun closeRangeThreeFingerProfileReturnsUsefulFreeResult() {
    val result = engine.recommend(profile)
    assertEquals("close_range_balanced", result.presetId)
    assertTrue(result.values.general > 0)
    assertTrue(result.quickTestInstruction.isNotBlank())
}

@Test
fun missingOptionalExperienceStillReturnsResult() {
    assertNotNull(engine.recommend(profile.copy(level = null)))
}
```

- [ ] **Step 2: Run tests to verify they fail**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew testDebugUnitTest --tests '*SensiRecommendationEngineTest'
```

Expected: FAIL because models and engine are not implemented yet.

- [ ] **Step 3: Add wizard and result models**

Model:

```text
- Device class/performance
- Screen category
- Control finger count
- HUD/control preference
- Role/play style
- Combat range
- Aiming problem
- Optional player level
- Sensitivity values/result/explanation/advanced variants
```

- [ ] **Step 4: Implement the first recommendation engine**

Keep the first engine transparent and deterministic:

```text
- Pick a base preset from range and control style.
- Adjust values for screen/performance category.
- Add explanation/test instruction based on aiming problem.
- Attach advanced variants without exposing them as free unlocked content.
```

- [ ] **Step 5: Run focused tests**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew testDebugUnitTest --tests '*SensiRecommendationEngineTest'
```

Expected: PASS.

- [ ] **Step 6: Commit**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/sensitivity app/src/test/java/com/emulador/gameunlocker/ui/sensitivity
git commit -m "feat: add sensi recommendation engine"
```

## Task 7: Implement Sensi Lab Entry, Wizard, and Result Screens

**Files:**
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiLabViewModel.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiLabScreen.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiWizardScreen.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/sensitivity/SensiResultScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/SensitivityScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/navigation/Screen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/navigation/AppNavigation.kt`

- [ ] **Step 1: Add Sensi Lab routes**

Add explicit routes for:

```kotlin
object SensiLab : Screen("sensi_lab")
object SensiWizard : Screen("sensi_wizard")
object SensiResult : Screen("sensi_result")
```

- [ ] **Step 2: Implement entry screen**

Show:

```text
- Presets rapidos
- Encontrar mi sensibilidad
- What the free result includes
- Points state and advanced unlock explanation
```

- [ ] **Step 3: Implement wizard state and questions**

Use a view model/state holder so back/next changes the selected answers predictably. The screen should show:

```text
- Progress indicator
- One question at a time
- Choice tiles
- Back/next controls
- Skip behavior only for optional level question
```

- [ ] **Step 4: Implement result and premium panel**

Render:

```text
- Free preset label
- Base values
- Short explanation
- Quick testing instruction
- Premium advanced panel
- Points/rewarded-ad unlock CTA hooked into existing unlock/points behavior
```

- [ ] **Step 5: Keep old sensitivity route useful**

Update `SensitivityScreen.kt` to route or compose into `SensiLabScreen` instead of leaving the old five-row sensitivity list as the primary product entry.

- [ ] **Step 6: Verify navigation and unlock behavior**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew installDebug
adb shell am start -n com.ByNicos.zengood/com.emulador.gameunlocker.MainActivity
```

Manual emulator path:

```text
Language selection -> Coach Hub -> Sensi Lab -> Wizard -> Result -> advanced unlock CTA
```

Expected: Wizard reaches a free result; advanced content remains visibly gated without blocking the result.

- [ ] **Step 7: Commit**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/sensitivity app/src/main/java/com/emulador/gameunlocker/ui/screens/SensitivityScreen.kt app/src/main/java/com/emulador/gameunlocker/navigation
git commit -m "feat: add sensi lab flow"
```

## Task 8: Add Guides, Training, Rewards, and Extras Hubs

**Files:**
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/guides/GuidesHubScreen.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/training/TrainingHubScreen.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/rewards/RewardsHubScreen.kt`
- Create: `app/src/main/java/com/emulador/gameunlocker/ui/extras/ExtrasHubScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/navigation/Screen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/navigation/AppNavigation.kt`

- [ ] **Step 1: Add hub routes and CTA contracts**

Add routes for hubs without deleting legacy screen routes.

- [ ] **Step 2: Build Guides Hub**

Use `CompetitiveGuideRepository` summaries and chips to filter by:

```text
- Principiante
- Intermedio
- Competitivo
- Aim/HUD
- Loadouts
- Maps
- Roles
- Ranked
```

Link high-value summary cards to existing weapon, map, character, and tips screens when a detailed replacement does not exist yet.

- [ ] **Step 3: Build Training Hub**

Show:

```text
- 5-minute warm-up
- 10-minute aim routine
- Match review checklist teaser
- Links to useful existing practice modes when they fit
```

- [ ] **Step 4: Build Rewards Hub**

Keep monetization discoverable:

```text
- Earn points
- Daily reward
- Daily codes
- Ranking
- Locked advanced guides teaser
```

- [ ] **Step 5: Build Extras Hub**

Relocate low-priority legacy entries:

```text
- Accounts
- Diamonds
- Macros
- Collaboration content
- Skins
- Privacy policy
```

- [ ] **Step 6: Verify all routes remain reachable**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew assembleDebug
```

Manual emulator path:

```text
Home -> Guides -> legacy detail route
Home -> Training -> practice route
Home -> Rewards -> daily reward and earn points
Home -> Extras -> legacy content route
```

Expected: The new hierarchy exists and no legacy route is stranded.

- [ ] **Step 7: Commit**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/guides app/src/main/java/com/emulador/gameunlocker/ui/training app/src/main/java/com/emulador/gameunlocker/ui/rewards app/src/main/java/com/emulador/gameunlocker/ui/extras app/src/main/java/com/emulador/gameunlocker/navigation
git commit -m "feat: add competitive app hubs"
```

## Task 9: Refresh the Highest-Value Legacy Guides

**Files:**
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/WeaponsMenuScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/WeaponCategoryScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/WeaponDetailScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/MapsMenuScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/MapDetailScreens.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/CharactersMenuScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/CharacterDetailScreen.kt`
- Modify: `app/src/main/java/com/emulador/gameunlocker/ui/screens/TipsScreen.kt`

- [ ] **Step 1: Migrate weapon screens to guide style**

Use Coach components and structured labels:

```text
- Range
- Role
- Strength
- Mistake to avoid
- Related preset or routine
```

- [ ] **Step 2: Migrate maps to rotation guide style**

Keep current route structure but make detail screens read like:

```text
- Drop plan
- Loot priority
- Rotation
- Risk areas
```

- [ ] **Step 3: Migrate characters and tips**

Present characters as role/synergy guidance and rewrite generic tips into actionable guide blocks with level labels.

- [ ] **Step 4: Build after each family**

Run after weapons, maps, and characters/tips:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew assembleDebug
```

Expected: Each family compiles before the next family begins.

- [ ] **Step 5: Commit each family separately**

```bash
git add app/src/main/java/com/emulador/gameunlocker/ui/screens/WeaponsMenuScreen.kt app/src/main/java/com/emulador/gameunlocker/ui/screens/WeaponCategoryScreen.kt app/src/main/java/com/emulador/gameunlocker/ui/screens/WeaponDetailScreen.kt
git commit -m "feat: refresh weapon guides"

git add app/src/main/java/com/emulador/gameunlocker/ui/screens/MapsMenuScreen.kt app/src/main/java/com/emulador/gameunlocker/ui/screens/MapDetailScreens.kt
git commit -m "feat: refresh map guides"

git add app/src/main/java/com/emulador/gameunlocker/ui/screens/CharactersMenuScreen.kt app/src/main/java/com/emulador/gameunlocker/ui/screens/CharacterDetailScreen.kt app/src/main/java/com/emulador/gameunlocker/ui/screens/TipsScreen.kt
git commit -m "feat: refresh player improvement guides"
```

## Task 10: Final QA and Launch Readiness Pass

**Files:**
- Modify only if issues are found in prior redesign files.
- Verify: `docs/superpowers/specs/2026-05-22-free-fire-competitive-redesign-design.md`

- [ ] **Step 1: Run unit tests**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew testDebugUnitTest
```

Expected: All new repository and Sensi engine tests pass.

- [ ] **Step 2: Build/install the app**

Run:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home ./gradlew installDebug
```

Expected: `BUILD SUCCESSFUL` and install on the emulator succeeds.

- [ ] **Step 3: Verify core flows on emulator**

Check:

```text
- Language selection -> Home
- Home -> Sensi Lab -> Wizard -> Free Result
- Result advanced unlock state
- Home -> Guides -> weapon/map/character destinations
- Home -> Training
- Home -> Rewards -> existing point/reward destinations
- Home -> Extras -> legacy low-priority destinations
- Banner placement does not cover content
```

- [ ] **Step 4: Capture layout screenshots**

Capture screenshots on at least:

```text
- Small phone viewport/emulator
- Existing Pixel 9 Pro XL emulator
```

Review for text overflow, card overcrowding, bottom/ad overlap, and accidental return of promo-heavy imagery in first viewport.

- [ ] **Step 5: Check color and typography discipline**

Review changed theme/UI files:

```bash
rg -n "Neon|FFFontFamily|letterSpacing|Brush\\.|Color\\(0x" app/src/main/java/com/emulador/gameunlocker/ui
```

Expected: Remaining neon/decorative usages are intentional legacy leftovers or narrow accent cases, not the foundation of redesigned screens.

- [ ] **Step 6: Commit final QA fixes only if needed**

```bash
git add <qa-fix-files>
git commit -m "fix: polish competitive redesign flows"
```

## Future Follow-Ups After This Plan

- Add saved sensitivity profiles and comparisons.
- Add content authoring/data migration out of screen files for all weapon/map/character details.
- Add last-reviewed/update notes sourced from Free Fire patch changes.
- Decide whether to support both Utility Clean light and dark modes.
- Evaluate third-party icon/illustration/UI assets with licensing review after the new information architecture proves itself.
