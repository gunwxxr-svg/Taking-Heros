package com.facebook.ads.internal.j;

import android.content.ContentValues;
import android.database.Cursor;
import android.support.annotation.WorkerThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends g {
    public static final b a = null;
    public static final b b = null;
    public static final b c = null;
    public static final b d = null;
    public static final b e = null;
    public static final b f = null;
    public static final b g = null;
    public static final b h = null;
    public static final b i = null;
    public static final b[] j = null;
    private static final String l = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/j/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/j/c;-><clinit>()V");
            safedk_c_clinit_09bce3baafcef31e86321ae3f26a7190();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/j/c;-><clinit>()V");
        }
    }

    public c(d dVar) {
        super(dVar);
    }

    static void safedk_c_clinit_09bce3baafcef31e86321ae3f26a7190() {
        a = new b(0, "event_id", "TEXT PRIMARY KEY");
        b = new b(1, "token_id", "TEXT REFERENCES tokens ON UPDATE CASCADE ON DELETE RESTRICT");
        c = new b(2, "priority", "INTEGER");
        d = new b(3, "type", "TEXT");
        e = new b(4, "time", "REAL");
        f = new b(5, "session_time", "REAL");
        g = new b(6, "session_id", "TEXT");
        h = new b(7, "data", "TEXT");
        i = new b(8, "attempt", "INTEGER");
        j = new b[]{a, b, c, d, e, f, g, h, i};
        l = a("events", j);
    }

    @Override // com.facebook.ads.internal.j.g
    public String a() {
        return "events";
    }

    @WorkerThread
    String a(String str, int i2, String str2, double d2, double d3, String str3, Map<String, String> map) {
        String string = UUID.randomUUID().toString();
        ContentValues contentValues = new ContentValues(9);
        contentValues.put(a.b, string);
        contentValues.put(b.b, str);
        contentValues.put(c.b, Integer.valueOf(i2));
        contentValues.put(d.b, str2);
        contentValues.put(e.b, Double.valueOf(d2));
        contentValues.put(f.b, Double.valueOf(d3));
        contentValues.put(g.b, str3);
        contentValues.put(h.b, map != null ? new JSONObject(map).toString() : null);
        contentValues.put(i.b, (Integer) 0);
        f().insertOrThrow("events", null, contentValues);
        return string;
    }

    boolean a(String str) {
        return f().delete("events", new StringBuilder().append(a.b).append(" = ?").toString(), new String[]{str}) > 0;
    }

    @Override // com.facebook.ads.internal.j.g
    public b[] b() {
        return j;
    }

    @WorkerThread
    Cursor c() {
        return f().rawQuery("SELECT count(*) FROM events", null);
    }

    @WorkerThread
    Cursor d() {
        return f().rawQuery(l, null);
    }
}
