package com.moat.analytics.mobile.iro;

import android.content.Context;
import android.content.Intent;
import android.support.v4.content.LocalBroadcastManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final h f320 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ScheduledFuture<?> f321;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ScheduledFuture<?> f324;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final ScheduledExecutorService f322 = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Map<f, String> f323 = new WeakHashMap();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final Map<c, String> f325 = new WeakHashMap();

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/h;-><clinit>()V");
            safedk_h_clinit_495e10099365a0eac752167128a6e9a1();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_495e10099365a0eac752167128a6e9a1() {
        f320 = new h();
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static h m287() {
        return f320;
    }

    private h() {
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m292(final Context context, f fVar) {
        if (fVar != null) {
            this.f323.put(fVar, "");
            if (this.f321 != null && !this.f321.isDone()) {
                return;
            }
            b.m225(3, "JSUpdateLooper", this, "Starting metadata reporting loop");
            this.f321 = this.f322.scheduleWithFixedDelay(new Runnable() { // from class: com.moat.analytics.mobile.iro.h.1
                public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
                    if (p1 == null) {
                        return false;
                    }
                    return p0.sendBroadcast(p1);
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager.getInstance(context.getApplicationContext()), new Intent("UPDATE_METADATA"));
                        if (h.this.f323.isEmpty()) {
                            h.this.f321.cancel(true);
                        }
                    } catch (Exception e) {
                        o.m337(e);
                    }
                }
            }, 0L, 50L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m293(f fVar) {
        if (fVar != null) {
            b.m225(3, "JSUpdateLooper", this, "removeSetupNeededBridge" + fVar.hashCode());
            this.f323.remove(fVar);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m291(final Context context, c cVar) {
        if (cVar != null) {
            b.m225(3, "JSUpdateLooper", this, "addActiveTracker" + cVar.hashCode());
            if (!this.f325.containsKey(cVar)) {
                this.f325.put(cVar, "");
                if (this.f324 != null && !this.f324.isDone()) {
                    return;
                }
                b.m225(3, "JSUpdateLooper", this, "Starting view update loop");
                this.f324 = this.f322.scheduleWithFixedDelay(new Runnable() { // from class: com.moat.analytics.mobile.iro.h.4
                    public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
                        if (p1 == null) {
                            return false;
                        }
                        return p0.sendBroadcast(p1);
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager.getInstance(context.getApplicationContext()), new Intent("UPDATE_VIEW_INFO"));
                            if (h.this.f325.isEmpty()) {
                                b.m225(3, "JSUpdateLooper", h.this, "No more active trackers");
                                h.this.f324.cancel(true);
                            }
                        } catch (Exception e) {
                            o.m337(e);
                        }
                    }
                }, 0L, t.m366().f409, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m294(c cVar) {
        if (cVar != null) {
            b.m225(3, "JSUpdateLooper", this, "removeActiveTracker" + cVar.hashCode());
            this.f325.remove(cVar);
        }
    }
}
