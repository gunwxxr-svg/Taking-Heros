package com.facebook.ads.internal.protocol;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final c a = null;
    public static final c b = null;
    public static final c c = null;
    public static final c d = null;
    public static final c e = null;
    private static final /* synthetic */ c[] f = null;

    /* JADX INFO: renamed from: com.facebook.ads.internal.protocol.c$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/c$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/c$1;-><clinit>()V");
                safedk_c$1_clinit_2d5a23dd1ff2e62e4720400551668a0b();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/c$1;-><clinit>()V");
            }
        }

        static void safedk_c$1_clinit_2d5a23dd1ff2e62e4720400551668a0b() {
            b = new int[c.values().length];
            try {
                b[c.c.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                b[c.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                b[c.d.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                b[c.e.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            a = new int[e.values().length];
            try {
                a[e.j.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[e.c.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[e.d.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[e.b.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[e.e.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[e.g.ordinal()] = 6;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[e.h.ordinal()] = 7;
            } catch (NoSuchFieldError e11) {
            }
            try {
                a[e.i.ordinal()] = 8;
            } catch (NoSuchFieldError e12) {
            }
            try {
                a[e.f.ordinal()] = 9;
            } catch (NoSuchFieldError e13) {
            }
            try {
                a[e.m.ordinal()] = 10;
            } catch (NoSuchFieldError e14) {
            }
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/c;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/c;-><clinit>()V");
        safedk_c_clinit_e3b80b96d73ae145859c416233400098();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/c;-><clinit>()V");
    }

    private c(String str, int i) {
        super(str, i);
    }

    public static c a(e eVar) {
        switch (AnonymousClass1.a[eVar.ordinal()]) {
            case 1:
                return d;
            case 2:
            case 3:
            case 4:
            case 5:
                return b;
            case 6:
            case 7:
            case 8:
            case 9:
                return c;
            case 10:
                return e;
            default:
                return a;
        }
    }

    static void safedk_c_clinit_e3b80b96d73ae145859c416233400098() {
        a = new c("UNKNOWN", 0);
        b = new c("BANNER", 1);
        c = new c("INTERSTITIAL", 2);
        d = new c("NATIVE", 3);
        e = new c("REWARDED_VIDEO", 4);
        f = new c[]{a, b, c, d, e};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f.clone();
    }

    public AdPlacementType a() {
        switch (AnonymousClass1.b[ordinal()]) {
            case 1:
                return AdPlacementType.INTERSTITIAL;
            case 2:
                return AdPlacementType.BANNER;
            case 3:
                return AdPlacementType.NATIVE;
            case 4:
                return AdPlacementType.REWARDED_VIDEO;
            default:
                return AdPlacementType.UNKNOWN;
        }
    }
}
