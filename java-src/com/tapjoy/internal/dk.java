package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class dk {
    public static final dk a = null;
    public static final dk b = null;
    public static final dk c = null;
    public static final dk d = null;
    private static final /* synthetic */ dk[] f = null;
    final int e;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dk;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dk;-><clinit>()V");
        safedk_dk_clinit_3f599c45c1fb62774fd3b8648968ddd8();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/dk;-><clinit>()V");
    }

    public static dk valueOf(String name) {
        return (dk) Enum.valueOf(dk.class, name);
    }

    public static dk[] values() {
        return (dk[]) f.clone();
    }

    static void safedk_dk_clinit_3f599c45c1fb62774fd3b8648968ddd8() {
        a = new dk("VARINT", 0, 0);
        b = new dk("FIXED64", 1, 1);
        c = new dk("LENGTH_DELIMITED", 2, 2);
        d = new dk("FIXED32", 3, 5);
        f = new dk[]{a, b, c, d};
    }

    private dk(String str, int i, int i2) {
        super(str, i);
        this.e = i2;
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.dk$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dk$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dk$1;-><clinit>()V");
                safedk_dk$1_clinit_d0c94d14b9d6a14ab847e3e4959772c0();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/dk$1;-><clinit>()V");
            }
        }

        static void safedk_dk$1_clinit_d0c94d14b9d6a14ab847e3e4959772c0() {
            a = new int[dk.values().length];
            try {
                a[dk.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[dk.d.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[dk.b.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[dk.c.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public final dn a() {
        switch (AnonymousClass1.a[ordinal()]) {
            case 1:
                return dn.j;
            case 2:
                return dn.g;
            case 3:
                return dn.l;
            case 4:
                return dn.q;
            default:
                throw new AssertionError();
        }
    }
}
