package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class bv {
    public static final bv a = null;
    public static final bv b = null;
    public static final bv c = null;
    public static final bv d = null;
    public static final bv e = null;
    public static final bv f = null;
    public static final bv g = null;
    public static final bv h = null;
    private static final /* synthetic */ bv[] i = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bv;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bv;-><clinit>()V");
        safedk_bv_clinit_39f1c39073fb6a56f4b4f077b6c9432a();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/bv;-><clinit>()V");
    }

    private bv(String str, int i2) {
        super(str, i2);
    }

    public static bv valueOf(String name) {
        return (bv) Enum.valueOf(bv.class, name);
    }

    public static bv[] values() {
        return (bv[]) i.clone();
    }

    static void safedk_bv_clinit_39f1c39073fb6a56f4b4f077b6c9432a() {
        a = new bv("EMPTY_ARRAY", 0);
        b = new bv("NONEMPTY_ARRAY", 1);
        c = new bv("EMPTY_OBJECT", 2);
        d = new bv("DANGLING_NAME", 3);
        e = new bv("NONEMPTY_OBJECT", 4);
        f = new bv("EMPTY_DOCUMENT", 5);
        g = new bv("NONEMPTY_DOCUMENT", 6);
        h = new bv("CLOSED", 7);
        i = new bv[]{a, b, c, d, e, f, g, h};
    }
}
