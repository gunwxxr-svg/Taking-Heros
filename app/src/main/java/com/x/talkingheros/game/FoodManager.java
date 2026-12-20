package com.x.talkingheros.game;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Port of original FoodManager + FoodPack + StartState food consumption loop.
 * New installs start with 6 free foods, decrement 1 per feed, claim +5 daily bonus,
 * and earn +10 free foods via watching rewarded video ads.
 */
public final class FoodManager {

    private static final String PREFS = "talking_heros_food_prefs";
    private static final String KEY_FOOD_COUNT = "food_count";
    private static final String KEY_INITIALIZED = "food_initialized";
    private static final String KEY_LAST_DAILY_MS = "last_daily_bonus_ms";
    private static final String KEY_NUM_STARTS = "num_starts";

    public static final int INITIAL_FOOD_COUNT = 6;
    private static final int HUNGRY_SESSION_THRESHOLD = 5;
    private static final long DAILY_COOLDOWN_MS = 24L * 60L * 60L * 1000L;

    public interface Listener {
        void onFoodCountChanged(int newCount);
    }

    private final SharedPreferences prefs;
    private Listener listener;
    private int sessionEatenCount = 0;

    public FoodManager(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (!prefs.getBoolean(KEY_INITIALIZED, false)) {
            prefs.edit()
                    .putBoolean(KEY_INITIALIZED, true)
                    .putInt(KEY_FOOD_COUNT, INITIAL_FOOD_COUNT)
                    .apply();
        }
        int starts = prefs.getInt(KEY_NUM_STARTS, 0) + 1;
        prefs.edit().putInt(KEY_NUM_STARTS, starts).apply();
    }

    public void setListener(Listener listener) {
        this.listener = listener;
    }

    public int getFoodCount() {
        return Math.max(0, prefs.getInt(KEY_FOOD_COUNT, 0));
    }

    public boolean hasFood() {
        return getFoodCount() > 0;
    }

    public int getAppStartCount() {
        return prefs.getInt(KEY_NUM_STARTS, 1);
    }

    public boolean consumeOne() {
        int current = getFoodCount();
        if (current <= 0) return false;
        int next = current - 1;
        prefs.edit().putInt(KEY_FOOD_COUNT, next).apply();
        sessionEatenCount++;
        notifyChanged(next);
        return true;
    }

    public void addFood(int amount) {
        if (amount <= 0) return;
        int next = Math.min(9999, getFoodCount() + amount);
        prefs.edit().putInt(KEY_FOOD_COUNT, next).apply();
        notifyChanged(next);
    }

    public boolean canClaimDailyBonus() {
        long last = prefs.getLong(KEY_LAST_DAILY_MS, 0L);
        return System.currentTimeMillis() - last >= DAILY_COOLDOWN_MS;
    }

    public int claimDailyBonus(int amount) {
        if (!canClaimDailyBonus() || amount <= 0) return 0;
        prefs.edit().putLong(KEY_LAST_DAILY_MS, System.currentTimeMillis()).apply();
        addFood(amount);
        return amount;
    }

    /** Matches StartState.foodAnimationExit(): trigger HUNGRY if out of food and < 5 eaten in session. */
    public boolean shouldTriggerHungryOnFoodExit() {
        return getFoodCount() == 0 && sessionEatenCount < HUNGRY_SESSION_THRESHOLD;
    }

    private void notifyChanged(int count) {
        if (listener != null) {
            listener.onFoodCountChanged(count);
        }
    }
}
