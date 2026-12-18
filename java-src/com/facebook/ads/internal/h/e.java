package com.facebook.ads.internal.h;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.Log;
import com.facebook.ads.internal.v.b.f;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    private static final String a = null;
    private static e b;
    private final Future<f> c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/h/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/h/e;-><clinit>()V");
            safedk_e_clinit_edd4731279a0b58e374d80a955618da2();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/h/e;-><clinit>()V");
        }
    }

    private e(final Context context) {
        this.c = Executors.newSingleThreadExecutor().submit(new Callable<f>() { // from class: com.facebook.ads.internal.h.e.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f call() {
                return new f(context);
            }
        });
    }

    public static e a(Context context) {
        if (b == null) {
            Context applicationContext = context.getApplicationContext();
            synchronized (e.class) {
                if (b == null) {
                    b = new e(applicationContext);
                }
            }
        }
        return b;
    }

    @Nullable
    private f a() {
        try {
            return this.c.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            Log.e(a, "Timed out waiting for cache server.", e);
            return null;
        }
    }

    static void safedk_e_clinit_edd4731279a0b58e374d80a955618da2() {
        a = e.class.getSimpleName();
    }

    public boolean a(String str) {
        f fVarA = a();
        return fVarA != null && fVarA.a(str);
    }

    @Nullable
    public String b(String str) {
        f fVarA = a();
        if (fVarA == null) {
            return null;
        }
        return fVarA.b(str);
    }
}
