package com.facebook.ads.internal.view.i.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final a a = null;
    public static final a b = null;
    public static final a c = null;
    private static final /* synthetic */ a[] d = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/a;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a/a;-><clinit>()V");
        safedk_a_clinit_abd88c0a9916d5efd666aea56d13dcfd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/a;-><clinit>()V");
    }

    private a(String str, int i) {
        super(str, i);
    }

    static void safedk_a_clinit_abd88c0a9916d5efd666aea56d13dcfd() {
        a = new a("NOT_STARTED", 0);
        b = new a("USER_STARTED", 1);
        c = new a("AUTO_STARTED", 2);
        d = new a[]{a, b, c};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) d.clone();
    }
}
