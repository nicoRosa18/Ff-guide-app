# Implementation Plan - Free Fire Guide App

## Goal Description
Create a comprehensive Android application serving as a guide for "Free Fire". The app will provide sensitivity settings, controls, weapon guides, and skin information.
**Key Objective**: Maximize revenue via AdMob (Banners, Interstitials, Rewarded Ads) and increase retention through mini-games required to unlock premium configurations.
**Collaboration**: The project is structured for collaboration between two developers (User + Colleague + AI).

## User Review Required
> [!IMPORTANT]
> **Google Play Policies**: We must be very careful not to violate "Invalid Traffic" or "Disruptive Ads" policies. Rewarded ads for unlocking content are generally safe, but forcing ads too aggressively can lead to bans.
> **Copyright**: We must ensure we don't use protected assets from Garena Free Fire in a way that violates their IP rights (e.g., claiming to be the official app). The app should be clearly marked as a "Guide" or "Fan App".

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Navigation**: Jetpack Navigation Compose
- **Dependency Injection**: Hilt (Standard for Android)
- **Ads**: Google Mobile Ads SDK (AdMob)
- **Local Storage**: DataStore (for unlocking status)

## Proposed Changes

### Project Structure (Skeleton)
We will create the standard Android project structure.

#### [NEW] Root Project Files
- `build.gradle.kts` (Project level)
- `settings.gradle.kts`
- `gradle.properties`
- `.gitignore`

#### [NEW] App Module
- `app/build.gradle.kts`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/ffguide/MainActivity.kt`
- `app/src/main/java/com/example/ffguide/ui/theme/...` (Theme files)
- `app/src/main/java/com/example/ffguide/navigation/AppNavigation.kt`
- `app/src/main/java/com/example/ffguide/ui/screens/LanguageSelectionScreen.kt`
- `app/src/main/res/values/strings.xml` (English)
- `app/src/main/res/values-es/strings.xml` (Spanish)
- `app/src/main/res/values-hi/strings.xml` (Hindi)

### Internationalization
- **Languages**: English (en), Spanish (es), Hindi (hi).
- **Selection**: A dedicated screen on first launch to select the preferred language.
- **Implementation**: Use `AppCompatDelegate.setApplicationLocales` for modern per-app language preferences.

### Monetization Strategy
1.  **Banner Ads**: Bottom of the screen in main menu and guide details.
2.  **Interstitial Ads**: Shown between major navigation transitions (e.g., exiting a guide).
3.  **Rewarded Ads**: Required to unlock "Pro Sensitivity" or "Secret Tricks".
4.  **Mini-games**: Simple reflex or memory games. Winning unlocks content (alternative to watching ads, or combined).

### [NEW] Interactive Unlock System (Free Fire Theme)
**Objective**: Create an engaging "Unlock" mechanic where users watch ads to unlock specific Free Fire items (Skins, Bundles, Emotes).
**Aesthetics**: 
- **Theme**: Dark, battle-royale inspired. Colors: Black, Gold, Neon Yellow.
- **Fonts**: Bold, aggressive typography.

#### Components
1.  **Sections**: Split content into "Bundles", "Gun Skins", "Emotes".
2.  **Item State**:
    -   `LOCKED`: Initial state.
    -   `UNLOCKING`: Progress bar (e.g., "15/20 Ads Watched").
    -   `UNLOCKED`: Item fully visible/usable.
3.  **Persistence**: Save progress in `DataStore`.

#### [MODIFY] app/src/main/java/com/example/ffguide/ui/theme/Theme.kt
- Updates colors to match Free Fire style (Dark background, Gold accents).

#### [MODIFY] app/src/main/java/com/example/ffguide/ui/screens/SkinsScreen.kt
-   Reimplement as `UnlockableContentScreen`.
-   Add Tabs/Sections.
-   Add logic for "Watch Ad" -> Decrement counter.

#### [NEW] app/src/main/java/com/example/ffguide/data/UnlockRepository.kt
-   Manage the state of unlockable items.

## Verification Plan
### Automated Tests
- Test that unlocking progress persists.

### Manual Verification
- Verify the "Watch Ad" button decrements the counter.
- Verify items show "Unlocked" when counter reaches 0.
