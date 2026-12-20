package com.x.talkingheros.ads;

/**
 * Central Google AdMob configuration for Talking Heros (com.x.talkingheros).
 *
 * Currently configured with Google's official AdMob Test IDs so every banner,
 * interstitial, and rewarded food video flow can be tested cleanly on any device.
 *
 * Before publishing a Play Store production build:
 * 1) Replace `@string/admob_app_id` in res/values/strings.xml with your real AdMob App ID.
 * 2) Replace BANNER_UNIT_ID, INTERSTITIAL_UNIT_ID, and REWARDED_UNIT_ID below with
 *    your real AdMob Ad Unit IDs from the AdMob Console.
 */
public final class AdConfig {

    private AdConfig() {}

    // Official Google AdMob Test Unit IDs (safe for development & QA testing)
    public static final String BANNER_UNIT_ID = "ca-app-pub-3940256099942544/6300978111";
    public static final String INTERSTITIAL_UNIT_ID = "ca-app-pub-3940256099942544/1033173712";
    public static final String REWARDED_UNIT_ID = "ca-app-pub-3940256099942544/5224354917";

    // Classic Talking game rewarded food amounts & cooldowns
    public static final int REWARD_FOOD_PER_AD = 10;
    public static final int DAILY_FREE_FOOD = 5;
    public static final long INTERSTITIAL_COOLDOWN_MS = 90_000L;
}
