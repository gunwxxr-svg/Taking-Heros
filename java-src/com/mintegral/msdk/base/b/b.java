package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.out.Campaign;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CDIDtimeDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a<Campaign> {
    private static final String b = null;
    private static b c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/b;-><clinit>()V");
            safedk_b_clinit_095a54fe8418e451e2cd6aec4ab07888();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_095a54fe8418e451e2cd6aec4ab07888() {
        b = b.class.getName();
    }

    private b(h hVar) {
        super(hVar);
    }

    public static b a(h hVar) {
        if (c == null) {
            c = new b(hVar);
        }
        return c;
    }

    public final synchronized void c() {
        try {
            String str = "d_time<" + (System.currentTimeMillis() - GridManager.GRID_CHECK_INTERVAL_MILLIS);
            if (b() != null) {
                b().delete("c_did_time", str, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final synchronized long a(String str, long j) {
        long jInsert = -1;
        synchronized (this) {
            try {
                if (b() != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(FunNetworks.URI_PARAM_DID, str);
                    contentValues.put("d_time", Long.valueOf(j));
                    if (b(str)) {
                        jInsert = b().update("c_did_time", contentValues, "did = '" + str + "'", null);
                    } else {
                        jInsert = b().insert("c_did_time", null, contentValues);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jInsert;
    }

    private synchronized boolean b(String str) {
        boolean z;
        Cursor cursorRawQuery = a().rawQuery("SELECT d_time FROM c_did_time WHERE did='" + str + "'", null);
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            cursorRawQuery.close();
            z = true;
        } else {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            z = false;
        }
        return z;
    }

    public final synchronized boolean a(String str) {
        Cursor cursorRawQuery = null;
        boolean z = true;
        synchronized (this) {
            try {
                try {
                    cursorRawQuery = a().rawQuery("SELECT * FROM c_did_time where did = '" + str + "' AND d_time > " + (System.currentTimeMillis() - GridManager.GRID_CHECK_INTERVAL_MILLIS), null);
                    z = cursorRawQuery != null && cursorRawQuery.getCount() > 0;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        return z;
    }
}
