package com.x.talkingheros.ads;

/**
 * Central Google AdMob configuration for Talking Heros (com.x.talkingheros.punjabi).
 * Configured with live production AdMob App Open, Banner, Interstitial, and Rewarded IDs.
 */
public final class AdConfig {

    private AdConfig() {}

    public static final String APP_OPEN_UNIT_ID = "ca-app-pub-8638743912680638/3539743889";
    public static final String BANNER_UNIT_ID = "ca-app-pub-8638743912680638/2533783975";
    public static final String INTERSTITIAL_UNIT_ID = "ca-app-pub-8638743912680638/3295512949";
    public static final String REWARDED_UNIT_ID = "ca-app-pub-8638743912680638/4098467888";

    // Rewarded food economy
    public static final int REWARD_FOOD_PER_AD = 10;
    public static final int DAILY_FREE_FOOD = 5;

    // Interstitial triggers: every 5 AI replies OR every 5 minutes of active talk/play
    public static final int AI_REPLIES_PER_INTERSTITIAL = 5;
    public static final long TALK_INTERSTITIAL_INTERVAL_MS = 5 * 60_000L;
    public static final long INTERSTITIAL_COOLDOWN_MS = 90_000L;

    // App Open ad cadence & Google SDK 4-hour cache expiration
    public static final long APP_OPEN_COOLDOWN_MS = 60_000L;
    public static final long APP_OPEN_EXPIRY_MS = 4 * 60 * 60_000L;

    // Minimum gap between any two full-screen ads (App Open <-> Interstitial <-> Rewarded)
    public static final long FULLSCREEN_GLOBAL_GAP_MS = 45_000L;
}
