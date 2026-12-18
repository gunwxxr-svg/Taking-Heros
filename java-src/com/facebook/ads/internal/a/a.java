package com.facebook.ads.internal.a;

import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final a a = null;
    public static final a b = null;
    private static final /* synthetic */ a[] c = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/a;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/a;-><clinit>()V");
        safedk_a_clinit_afd498d6b787de550aa36e1f5ecd4f2a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/a;-><clinit>()V");
    }

    private a(String str, int i) {
        super(str, i);
    }

    public static boolean a(@Nullable a aVar) {
        return a.equals(aVar) || b.equals(aVar);
    }

    static void safedk_a_clinit_afd498d6b787de550aa36e1f5ecd4f2a() {
        a = new a("CANNOT_OPEN", 0);
        b = new a("CANNOT_TRACK", 1);
        c = new a[]{a, b};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) c.clone();
    }
}
