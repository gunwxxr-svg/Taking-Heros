package com.bee7.sdk.common.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SharedPreferencesHistoryHelper implements NonObfuscatable {
    private static final String PREF_HISTORY_CONF = "pref_history_conf";

    public static long getLastPlayedTimestamp(Context context, String appOfferId) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_HISTORY_CONF, 0);
        if (!sharedPreferences.contains(appOfferId)) {
            updateLastPlayedTimestamp(context, appOfferId);
        }
        return sharedPreferences.getLong(appOfferId, System.currentTimeMillis());
    }

    @SuppressLint({"CommitPrefEdits"})
    public static void updateLastPlayedTimestamp(Context context, String appOfferId) {
        SharedPreferences.Editor editor = context.getSharedPreferences(PREF_HISTORY_CONF, 0).edit();
        editor.putLong(appOfferId, System.currentTimeMillis()).commit();
    }

    @SuppressLint({"CommitPrefEdits"})
    public static void clearHistory(Context context, List<AppOffer> appsConnected) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_HISTORY_CONF, 0);
        Map<String, ?> historyMap = sharedPreferences.getAll();
        for (AppOffer appOffer : appsConnected) {
            if (historyMap.containsKey(appOffer.getId())) {
                historyMap.remove(appOffer.getId());
            }
        }
        if (historyMap.keySet().size() > 0) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            for (String key : historyMap.keySet()) {
                editor.remove(key);
            }
            editor.commit();
        }
    }
}
