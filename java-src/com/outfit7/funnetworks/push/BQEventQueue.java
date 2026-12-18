package com.outfit7.funnetworks.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BQEventQueue {
    private static final String PREF_BQ_EVENT_QUEUE = "bqEventQueue";

    public static void logEvent(Context c, BigQueryEvent bqEvent) {
        c.getSharedPreferences(PREF_BQ_EVENT_QUEUE, 0).edit().putString(PREF_BQ_EVENT_QUEUE + System.currentTimeMillis(), bqEvent.data).apply();
    }

    public static void logEventsFromQueue(Context c, BigQueryTracker bqTracker) {
        SharedPreferences prefs = c.getSharedPreferences(PREF_BQ_EVENT_QUEUE, 0);
        Map<String, ?> map = prefs.getAll();
        if (map != null && map.size() != 0) {
            SharedPreferences.Editor editor = prefs.edit();
            boolean forceActive = false;
            for (String key : map.keySet()) {
                String data = prefs.getString(key, null);
                if (data != null) {
                    try {
                        JSONObject jsonPayload = new JSONObject(data);
                        String stringData = jsonPayload.getString("data");
                        JSONObject jsonData = new JSONObject(stringData);
                        forceActive = Boolean.parseBoolean(jsonData.getString("fE"));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    BigQueryEvent event = new BigQueryEvent(data);
                    bqTracker.addEvent(event, forceActive);
                    if (forceActive) {
                        bqTracker.sendEventsToBackend(true);
                    }
                }
                editor.remove(key);
            }
            editor.apply();
            bqTracker.sendEventsToBackend();
        }
    }
}
