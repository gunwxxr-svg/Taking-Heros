package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.support.annotation.Nullable;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.adapters.p;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/d;-><clinit>()V");
            safedk_d_clinit_e48e37aabe6f262da95f236d4c852d86();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/d;-><clinit>()V");
        }
    }

    public static p.b a(@Nullable NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return p.b.c;
        }
        int width = nativeAdLayout.getWidth();
        int height = nativeAdLayout.getHeight();
        return (width < a || height < a) && (width < b || height < c) ? p.b.b : p.b.a;
    }

    @Nullable
    public static c a(Context context, com.facebook.ads.internal.s.c cVar, String str, @Nullable NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return null;
        }
        int width = nativeAdLayout.getWidth();
        int height = nativeAdLayout.getHeight();
        if (width >= a && height >= a) {
            return new k(context, cVar, str, width, height);
        }
        if (width < b || height < c) {
            return null;
        }
        return new h(context, cVar, str, width, height);
    }

    public static c a(Context context, com.facebook.ads.internal.s.c cVar, String str, com.facebook.ads.internal.view.a aVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        return new g(context, cVar, str, aVar, interfaceC0055a);
    }

    static void safedk_d_clinit_e48e37aabe6f262da95f236d4c852d86() {
        a = (int) (x.b * 200.0f);
        b = (int) (x.b * 200.0f);
        c = (int) (50.0f * x.b);
    }
}
