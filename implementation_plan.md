# Implementation Plan - AdMob Integration (Interstitial & Rewarded)

## Goal Description
Complete the AdMob integration by implementing **Interstitial Ads** (for screen transitions) and **Rewarded Ads** (for unlocking content). This builds upon the existing Banner and App Open Ad infrastructure.

## User Review Required
> [!IMPORTANT]
> **Ad Frequency**: We must ensure Interstitial ads don't annoy users. I will implement a cooldown mechanism (defined in `AdConfig`).
> **Testing**: We will continue using Test IDs. Real IDs must be swapped before release.

## Proposed Changes

### [NEW] Ad Management Infrastructure
We will create dedicated managers for each ad format to keep the code clean and reusable.

#### [NEW] `app/src/main/java/com/example/ffguide/data/InterstitialAdManager.kt`
-   **Responsibility**: Load and show Interstitial Ads.
-   **Features**:
    -   `loadAd(context)`: Pre-loads an ad.
    -   `showAd(activity)`: Shows the ad if available and respects the cooldown timer.
    -   `AdCallback`: Optional callback to know when ad triggers/dismisses (useful for navigation).

#### [NEW] `app/src/main/java/com/example/ffguide/data/RewardedAdManager.kt`
-   **Responsibility**: Load and show Rewarded Ads.
-   **Features**:
    -   `loadAd(context)`: Pre-loads an ad.
    -   `showAd(activity, onUserEarnedReward: () -> Unit)`: Shows ad and executes callback if user watches successfully.

### [MODIFY] Dependency Injection
Ensure these managers are available via Hilt. They are already `@Singleton` with `@Inject` constructors, so they should be automatically providing themselves, but we'll verify if `AppModule` needs any explicit bindings (likely not).

### [MODIFY] `app/src/main/java/com/example/ffguide/ui/screens/SettingsScreen.kt` (or similar)
-   Add temporary "Test Ad" buttons or integration points to verify they work if no natural trigger exists yet.
-   *Actually, I will integrate Interstitial Ad into the `MainActivity` or `AppNavigation` later in the Verification phase or subsequent task.*

## Verification Plan

### Manual Verification
1.  **Interstitial Ad**:
    -   Trigger an action (e.g., navigating back from a Detail screen).
    -   Verify the full-screen ad appears.
    -   Verify "Test Ad" label.
    -   Verify closing it resumes the app.
2.  **Rewarded Ad**:
    -   Trigger a "Unlock" action.
    -   Verify the ad plays.
    -   Verify the "Reward Granted" callback fires (logs or UI update).
