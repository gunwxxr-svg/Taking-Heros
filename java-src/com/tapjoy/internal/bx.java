package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class bx {
    public static final bx a = null;
    public static final bx b = null;
    public static final bx c = null;
    public static final bx d = null;
    public static final bx e = null;
    public static final bx f = null;
    public static final bx g = null;
    public static final bx h = null;
    public static final bx i = null;
    public static final bx j = null;
    private static final /* synthetic */ bx[] k = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bx;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bx;-><clinit>()V");
        safedk_bx_clinit_09b5e5cddbaf0b39d726f820fb8166d6();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/bx;-><clinit>()V");
    }

    private bx(String str, int i2) {
        super(str, i2);
    }

    public static bx valueOf(String name) {
        return (bx) Enum.valueOf(bx.class, name);
    }

    public static bx[] values() {
        return (bx[]) k.clone();
    }

    static void safedk_bx_clinit_09b5e5cddbaf0b39d726f820fb8166d6() {
        a = new bx("BEGIN_ARRAY", 0);
        b = new bx("END_ARRAY", 1);
        c = new bx("BEGIN_OBJECT", 2);
        d = new bx("END_OBJECT", 3);
        e = new bx("NAME", 4);
        f = new bx("STRING", 5);
        g = new bx("NUMBER", 6);
        h = new bx("BOOLEAN", 7);
        i = new bx("NULL", 8);
        j = new bx("END_DOCUMENT", 9);
        k = new bx[]{a, b, c, d, e, f, g, h, i, j};
    }
}
