package com.moat.analytics.mobile.cha;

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

/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final h f76 = null;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private ScheduledFuture<?> f77;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private ScheduledFuture<?> f79;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final ScheduledExecutorService f80 = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Map<j, String> f78 = new WeakHashMap();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final Map<d, String> f81 = new WeakHashMap();

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/h;-><clinit>()V");
            safedk_h_clinit_2bb376d1fe6cb63d14ddcc5f78b4f59a();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_2bb376d1fe6cb63d14ddcc5f78b4f59a() {
        f76 = new h();
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static h m83() {
        return f76;
    }

    private h() {
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m89(final Context context, j jVar) {
        if (jVar != null) {
            this.f78.put(jVar, "");
            if (this.f77 != null && !this.f77.isDone()) {
                return;
            }
            a.m33(3, "JSUpdateLooper", this, "Starting metadata reporting loop");
            this.f77 = this.f80.scheduleWithFixedDelay(new Runnable() { // from class: com.moat.analytics.mobile.cha.h.1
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
                        if (h.this.f78.isEmpty()) {
                            h.this.f77.cancel(true);
                        }
                    } catch (Exception e) {
                        o.m153(e);
                    }
                }
            }, 0L, 50L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m88(j jVar) {
        if (jVar != null) {
            a.m33(3, "JSUpdateLooper", this, "removeSetupNeededBridge" + jVar.hashCode());
            this.f78.remove(jVar);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m90(final Context context, d dVar) {
        if (dVar != null) {
            a.m33(3, "JSUpdateLooper", this, "addActiveTracker" + dVar.hashCode());
            if (!this.f81.containsKey(dVar)) {
                this.f81.put(dVar, "");
                if (this.f79 != null && !this.f79.isDone()) {
                    return;
                }
                a.m33(3, "JSUpdateLooper", this, "Starting view update loop");
                this.f79 = this.f80.scheduleWithFixedDelay(new Runnable() { // from class: com.moat.analytics.mobile.cha.h.2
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
                            if (h.this.f81.isEmpty()) {
                                a.m33(3, "JSUpdateLooper", h.this, "No more active trackers");
                                h.this.f79.cancel(true);
                            }
                        } catch (Exception e) {
                            o.m153(e);
                        }
                    }
                }, 0L, t.m187().f181, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m91(d dVar) {
        if (dVar != null) {
            a.m33(3, "JSUpdateLooper", this, "removeActiveTracker" + dVar.hashCode());
            this.f81.remove(dVar);
        }
    }
}
