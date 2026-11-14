package com.emulador.gameunlocker.data

import android.app.Activity
import android.content.Context
import android.util.Log
import android.widget.Toast
import com.emulador.gameunlocker.R
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AdMobManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var rewardedAd: RewardedAd? = null
    private var interstitialAd: InterstitialAd? = null
    private var lastInterstitialTime = 0L

    companion object {
        private const val TAG = "AdMobDebug"
    }

    fun initialize() {
        Log.d(TAG, "initialize() called — loading interstitial and rewarded")
        loadInterstitialAd()
        loadRewardedAd()
    }

    fun loadRewardedAd() {
        Log.d(TAG, "loadRewardedAd() — unit: ${AdConfig.REWARDED_AD_UNIT_ID}")
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(context, AdConfig.REWARDED_AD_UNIT_ID, adRequest, object : RewardedAdLoadCallback() {
            override fun onAdFailedToLoad(adError: LoadAdError) {
                Log.e(TAG, "Rewarded FAILED to load — code:${adError.code} msg:${adError.message} domain:${adError.domain}")
                rewardedAd = null
            }

            override fun onAdLoaded(ad: RewardedAd) {
                Log.d(TAG, "Rewarded LOADED successfully")
                rewardedAd = ad
            }
        })
    }

    fun loadInterstitialAd() {
        Log.d(TAG, "loadInterstitialAd() — unit: ${AdConfig.INTERSTITIAL_AD_UNIT_ID}")
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(context, AdConfig.INTERSTITIAL_AD_UNIT_ID, adRequest, object : InterstitialAdLoadCallback() {
            override fun onAdFailedToLoad(adError: LoadAdError) {
                Log.e(TAG, "Interstitial FAILED to load — code:${adError.code} msg:${adError.message} domain:${adError.domain}")
                interstitialAd = null
            }

            override fun onAdLoaded(ad: InterstitialAd) {
                Log.d(TAG, "Interstitial LOADED successfully")
                interstitialAd = ad
            }
        })
    }

    fun showRewardedAd(activity: Activity, onUserEarnedReward: () -> Unit) {
        Log.d(TAG, "showRewardedAd() — rewardedAd loaded: ${rewardedAd != null}")
        rewardedAd?.let { ad ->
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdShowedFullScreenContent() {
                    Log.d(TAG, "Rewarded SHOWING full screen")
                    FullScreenAdTracker.onShown()
                }
                override fun onAdDismissedFullScreenContent() {
                    Log.d(TAG, "Rewarded DISMISSED")
                    FullScreenAdTracker.onDismissed()
                    rewardedAd = null
                    loadRewardedAd()
                }
                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    Log.e(TAG, "Rewarded FAILED to show — code:${adError.code} msg:${adError.message}")
                    FullScreenAdTracker.onDismissed()
                    rewardedAd = null
                    loadRewardedAd()
                }
            }
            ad.show(activity) { _ ->
                Log.d(TAG, "Rewarded EARNED by user")
                onUserEarnedReward()
            }
        } ?: run {
            Log.w(TAG, "showRewardedAd() — ad not ready, loading...")
            Toast.makeText(activity, R.string.rewarded_not_ready, Toast.LENGTH_SHORT).show()
            loadRewardedAd()
        }
    }

    fun showInterstitialAd(activity: Activity, onAdDismissed: () -> Unit) {
        val currentTime = System.currentTimeMillis()
        val elapsed = currentTime - lastInterstitialTime
        Log.d(TAG, "showInterstitialAd() — interstitialAd loaded: ${interstitialAd != null}, elapsed since last: ${elapsed}ms")

        if (AdConfig.SCREENSHOT_MODE || elapsed < AdConfig.INTERSTITIAL_MIN_INTERVAL_MS || FullScreenAdTracker.inCooldown(currentTime)) {
            Log.w(TAG, "Interstitial skipped — frequency cap (${elapsed}ms < ${AdConfig.INTERSTITIAL_MIN_INTERVAL_MS}ms)")
            onAdDismissed()
            return
        }

        interstitialAd?.let { ad ->
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdShowedFullScreenContent() {
                    Log.d(TAG, "Interstitial SHOWING full screen")
                    FullScreenAdTracker.onShown()
                }
                override fun onAdDismissedFullScreenContent() {
                    Log.d(TAG, "Interstitial DISMISSED")
                    FullScreenAdTracker.onDismissed()
                    interstitialAd = null
                    lastInterstitialTime = System.currentTimeMillis()
                    loadInterstitialAd()
                    onAdDismissed()
                }
                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    Log.e(TAG, "Interstitial FAILED to show — code:${adError.code} msg:${adError.message}")
                    FullScreenAdTracker.onDismissed()
                    interstitialAd = null
                    loadInterstitialAd()
                    onAdDismissed()
                }
            }
            ad.show(activity)
        } ?: run {
            Log.w(TAG, "showInterstitialAd() — ad not ready, loading...")
            loadInterstitialAd()
            onAdDismissed()
        }
    }
}
