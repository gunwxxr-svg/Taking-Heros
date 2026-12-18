package com.outfit7.promo.news;

import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class NewsHelper {
    public static final String NEWS_SESSION_END_KEY = "NewsHelper.Session.End";
    public static final String NEWS_SESSION_ID_KEY = "NewsHelper.Session.Id";
    public static final String NEWS_SESSION_PREF_KEY = "NewsHelper.Session";
    public static final String NEWS_SESSION_START_KEY = "NewsHelper.Session.Start";
    private Context context;

    public NewsHelper(Context context) {
        this.context = context;
    }

    public boolean startSession() {
        boolean res = false;
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(NEWS_SESSION_PREF_KEY, 0);
        try {
            sharedPreferences.getLong(NEWS_SESSION_START_KEY, -1L);
        } catch (ClassCastException e) {
            sharedPreferences.edit().remove(NEWS_SESSION_START_KEY).apply();
        }
        try {
            sharedPreferences.getLong(NEWS_SESSION_END_KEY, -1L);
        } catch (ClassCastException e2) {
            sharedPreferences.edit().remove(NEWS_SESSION_END_KEY).apply();
        }
        long startTimestamp = sharedPreferences.getLong(NEWS_SESSION_START_KEY, -1L);
        long endTimestamp = sharedPreferences.getLong(NEWS_SESSION_END_KEY, -1L);
        long currentTimestamp = System.currentTimeMillis();
        if (startTimestamp != -1 && endTimestamp != -1 && currentTimestamp > 180000 + endTimestamp && endTimestamp > startTimestamp) {
            int sessionId = sharedPreferences.getInt(NEWS_SESSION_ID_KEY, 0);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putLong(NEWS_SESSION_START_KEY, currentTimestamp);
            editor.putInt(NEWS_SESSION_ID_KEY, sessionId + 1);
            editor.apply();
            Logger.debug("NewsHelper", "New session");
            res = true;
        }
        if (startTimestamp == -1) {
            SharedPreferences.Editor editor2 = sharedPreferences.edit();
            editor2.putLong(NEWS_SESSION_START_KEY, currentTimestamp);
            editor2.apply();
        }
        return res;
    }

    public void endSession() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(NEWS_SESSION_PREF_KEY, 0);
        sharedPreferences.edit().putLong(NEWS_SESSION_END_KEY, System.currentTimeMillis()).apply();
    }
}
