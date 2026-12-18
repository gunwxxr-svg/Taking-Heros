package com.facebook.ads.internal.j;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.UUID;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes4.dex */
public class h extends g {
    public static final b a = null;
    public static final b b = null;
    public static final b[] c = null;
    private static final String d = null;
    private static final String e = null;
    private static final String f = null;
    private static final String g = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/j/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/j/h;-><clinit>()V");
            safedk_h_clinit_f174dc0d736cce4640b844c3ea49c946();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/j/h;-><clinit>()V");
        }
    }

    public h(d dVar) {
        super(dVar);
    }

    static void safedk_h_clinit_f174dc0d736cce4640b844c3ea49c946() {
        a = new b(0, "token_id", "TEXT PRIMARY KEY");
        b = new b(1, SchemaSymbols.ATTVAL_TOKEN, "TEXT");
        c = new b[]{a, b};
        d = h.class.getSimpleName();
        e = a("tokens", c);
        f = g.a("tokens", c) + " WHERE " + b.b + " = ?";
        g = new StringBuilder().append("DELETE FROM tokens WHERE NOT EXISTS (SELECT 1 FROM events WHERE tokens.").append(a.b).append(" = ").append("events").append(".").append(c.b.b).append(")").toString();
    }

    @Override // com.facebook.ads.internal.j.g
    public String a() {
        return "tokens";
    }

    @WorkerThread
    String a(String str) throws Throwable {
        Cursor cursorRawQuery;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Invalid token.");
        }
        try {
            cursorRawQuery = f().rawQuery(f, new String[]{str});
            try {
                String string = cursorRawQuery.moveToNext() ? cursorRawQuery.getString(a.a) : null;
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                    ContentValues contentValues = new ContentValues(2);
                    contentValues.put(a.b, string);
                    contentValues.put(b.b, str);
                    f().insertOrThrow("tokens", null, contentValues);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return string;
            } catch (Throwable th) {
                th = th;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
    }

    @Override // com.facebook.ads.internal.j.g
    public b[] b() {
        return c;
    }

    @WorkerThread
    Cursor c() {
        return f().rawQuery(e, null);
    }

    @WorkerThread
    public void d() {
        try {
            f().execSQL(g);
        } catch (SQLException e2) {
        }
    }
}
