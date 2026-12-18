package com.facebook.ads.internal.t;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final k a = null;
    public static final k b = null;
    public static final k c = null;
    public static final k d = null;
    public static final k e = null;
    private static final /* synthetic */ k[] i = null;
    private final int f;
    private final int g;
    private final int h;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/k;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/k;-><clinit>()V");
        safedk_k_clinit_27aa7294c33c4ff7e0aef093740a4322();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/k;-><clinit>()V");
    }

    private k(String str, int i2, int i3, int i4, int i5) {
        super(str, i2);
        this.f = i3;
        this.g = i4;
        this.h = i5;
    }

    static void safedk_k_clinit_27aa7294c33c4ff7e0aef093740a4322() {
        a = new k("HEIGHT_100", 0, -1, 100, 1);
        b = new k("HEIGHT_120", 1, -1, 120, 2);
        c = new k("HEIGHT_300", 2, -1, com.safedk.android.internal.c.a, 3);
        d = new k("HEIGHT_400", 3, -1, 400, 4);
        e = new k("HEIGHT_50", 4, -1, 50, 5);
        i = new k[]{a, b, c, d, e};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) i.clone();
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }
}
