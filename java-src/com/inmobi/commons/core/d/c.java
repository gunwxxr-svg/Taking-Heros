package com.inmobi.commons.core.d;

import android.content.Context;
import android.content.SharedPreferences;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: KeyValueStore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private static HashMap<String, c> b;
    private static final Object c = null;
    public SharedPreferences a;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/d/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/d/c;-><clinit>()V");
            safedk_c_clinit_4aa26b94c1c792b9b42a181084a9a443();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/d/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_4aa26b94c1c792b9b42a181084a9a443() {
        b = new HashMap<>();
        c = new Object();
    }

    private c(Context context, String str) {
        this.a = context.getSharedPreferences(str, 0);
    }

    public static String a(String str) {
        return "com.im.keyValueStore." + str;
    }

    public static c a(Context context, String str) {
        String strA = a(str);
        c cVar = b.get(strA);
        if (cVar == null) {
            synchronized (c) {
                cVar = b.get(strA);
                if (cVar == null) {
                    cVar = new c(context, strA);
                    b.put(strA, cVar);
                }
            }
        }
        return cVar;
    }

    public static c b(String str) {
        return a(com.inmobi.commons.a.a.b(), str);
    }

    public final void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final String c(String str) {
        return this.a.getString(str, null);
    }

    public final void a(String str, int i) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public final int d(String str) {
        return this.a.getInt(str, Integer.MIN_VALUE);
    }

    public final void a(String str, long j) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public final long b(String str, long j) {
        return this.a.getLong(str, j);
    }

    public final void a(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public final boolean b(String str, boolean z) {
        return this.a.getBoolean(str, z);
    }
}
