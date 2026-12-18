package com.bee7.sdk.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.bee7.sdk.common.NonObfuscatable;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class SharedPreferencesRewardsHelper implements NonObfuscatable {
    private static final String PREF_REWARD_CONF = "pref_reward_conf";
    private static final String REWARD_KEY_POSTFIX = "_rewards_number";
    private static final int TIME_INTERVAL = 86400;
    private int maxDailyRewardCap;
    private SharedPreferences sharedPreferences;

    public SharedPreferencesRewardsHelper(Context context, int maxDailyRewardCap) {
        this.sharedPreferences = context.getSharedPreferences(PREF_REWARD_CONF, 0);
        this.maxDailyRewardCap = maxDailyRewardCap;
        Map<String, ?> all = this.sharedPreferences.getAll();
        if (all != null && all.size() > 0) {
            SharedPreferences.Editor editor = this.sharedPreferences.edit();
            for (String key : all.keySet()) {
                if (!key.endsWith(REWARD_KEY_POSTFIX) && !isRewardInPeriod(key)) {
                    editor.remove(key);
                    editor.remove(key + REWARD_KEY_POSTFIX);
                }
            }
            editor.commit();
        }
    }

    public boolean hasBeenRewardAlreadyGiven(String appOfferId, long campaignId) {
        String rewardKey = generateRewardKey(appOfferId, campaignId);
        return isRewardInPeriod(rewardKey) && getNumberOfRewardsGenerated(rewardKey) >= this.maxDailyRewardCap;
    }

    public void saveGivenRewardKey(String appOfferId, long campaignId) {
        String rewardKey = generateRewardKey(appOfferId, campaignId);
        if (this.sharedPreferences.getLong(rewardKey, 0L) == 0) {
            SharedPreferences.Editor editor = this.sharedPreferences.edit();
            editor.putLong(rewardKey, TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
            editor.commit();
        }
        increaseNumberOfRewardsGenerated(rewardKey);
    }

    private boolean isRewardInPeriod(String rewardKey) {
        long rewardTimestamp = this.sharedPreferences.getLong(rewardKey, 0L);
        if (rewardTimestamp == 0) {
            return true;
        }
        long timePassed = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - rewardTimestamp;
        return timePassed <= 86400;
    }

    private void increaseNumberOfRewardsGenerated(String rewardKey) {
        int number = getNumberOfRewardsGenerated(rewardKey);
        this.sharedPreferences.edit().putInt(rewardKey + REWARD_KEY_POSTFIX, number + 1).commit();
    }

    private int getNumberOfRewardsGenerated(String rewardKey) {
        return this.sharedPreferences.getInt(rewardKey + REWARD_KEY_POSTFIX, 0);
    }

    private String generateRewardKey(String appOfferId, long campaignId) {
        return appOfferId + "_" + campaignId;
    }
}
