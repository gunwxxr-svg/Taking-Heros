package com.facebook.ads.internal.w.c;

import android.graphics.Bitmap;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    static final int a = 0;
    static final ExecutorService b = null;
    private static volatile boolean c;
    private final Bitmap d;
    private Bitmap e;
    private final a f = new d();

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/c/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/c/f;-><clinit>()V");
            safedk_f_clinit_a8ae8bdc207a1bb9b3cfbe03749cf817();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/c/f;-><clinit>()V");
        }
    }

    public f(Bitmap bitmap) {
        this.d = bitmap;
    }

    static void safedk_f_clinit_a8ae8bdc207a1bb9b3cfbe03749cf817() {
        a = Runtime.getRuntime().availableProcessors();
        b = Executors.newFixedThreadPool(a);
        c = true;
    }

    public Bitmap a() {
        return this.e;
    }

    public Bitmap a(int i) {
        this.e = this.f.a(this.d, i);
        return this.e;
    }
}
