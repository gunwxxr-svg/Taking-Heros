package com.tapjoy.internal;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class ft {
    public static final bf a = null;
    private static Activity b;
    private static final cd c = null;
    private static final cd d = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ft;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ft;-><clinit>()V");
            safedk_ft_clinit_2cab309d149d04cb70dc4e678811bc4d();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ft;-><clinit>()V");
        }
    }

    static void safedk_ft_clinit_2cab309d149d04cb70dc4e678811bc4d() {
        c = new cd();
        d = new cd();
        a = new bf() { // from class: com.tapjoy.internal.ft.1
            @Override // com.tapjoy.internal.bf
            public final boolean a(Runnable runnable) {
                GLSurfaceView gLSurfaceView = (GLSurfaceView) ft.c.a();
                if (gLSurfaceView == null) {
                    return false;
                }
                gLSurfaceView.queueEvent(runnable);
                return true;
            }
        };
    }

    static void a(GLSurfaceView gLSurfaceView) {
        new Object[1][0] = gLSurfaceView;
        c.a(gLSurfaceView);
        gLSurfaceView.queueEvent(new Runnable() { // from class: com.tapjoy.internal.ft.2
            @Override // java.lang.Runnable
            public final void run() {
                Thread threadCurrentThread = Thread.currentThread();
                new Object[1][0] = threadCurrentThread;
                ft.d.a(threadCurrentThread);
            }
        });
    }

    public static Activity a() {
        Activity activity = b;
        if (activity == null) {
            return d.a();
        }
        return activity;
    }

    public static Thread b() {
        return (Thread) d.a();
    }
}
