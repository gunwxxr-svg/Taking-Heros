package com.moat.analytics.mobile.sup;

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

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final h f539 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ScheduledFuture<?> f540;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private ScheduledFuture<?> f544;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final ScheduledExecutorService f541 = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final Map<g, String> f543 = new WeakHashMap();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final Map<e, String> f542 = new WeakHashMap();

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/h;-><clinit>()V");
            safedk_h_clinit_1551609185d4ac2abdf723aaf96643a0();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_1551609185d4ac2abdf723aaf96643a0() {
        f539 = new h();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static h m473() {
        return f539;
    }

    private h() {
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m478(final Context context, g gVar) {
        this.f543.put(gVar, "");
        if (this.f540 != null && !this.f540.isDone()) {
            return;
        }
        a.AnonymousClass5.m408(3, "JSUpdateLooper", this, "Starting metadata reporting loop");
        this.f540 = this.f541.scheduleWithFixedDelay(new Runnable() { // from class: com.moat.analytics.mobile.sup.h.1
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
                    if (h.this.f543.isEmpty()) {
                        h.this.f540.cancel(true);
                    }
                } catch (Exception e) {
                    l.m495(e);
                }
            }
        }, 0L, 50L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m476(g gVar) {
        a.AnonymousClass5.m408(3, "JSUpdateLooper", this, new StringBuilder("removeSetupNeededBridge").append(gVar.hashCode()).toString());
        this.f543.remove(gVar);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m475(final Context context, e eVar) {
        if (eVar != null) {
            a.AnonymousClass5.m408(3, "JSUpdateLooper", this, new StringBuilder("addActiveTracker").append(eVar.hashCode()).toString());
            if (!this.f542.containsKey(eVar)) {
                this.f542.put(eVar, "");
                if (this.f544 != null && !this.f544.isDone()) {
                    return;
                }
                a.AnonymousClass5.m408(3, "JSUpdateLooper", this, "Starting view update loop");
                this.f544 = this.f541.scheduleWithFixedDelay(new Runnable() { // from class: com.moat.analytics.mobile.sup.h.3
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
                            if (h.this.f542.isEmpty()) {
                                a.AnonymousClass5.m408(3, "JSUpdateLooper", h.this, "No more active trackers");
                                h.this.f544.cancel(true);
                            }
                        } catch (Exception e) {
                            l.m495(e);
                        }
                    }
                }, 0L, p.m522().f600, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m477(e eVar) {
        if (eVar != null) {
            a.AnonymousClass5.m408(3, "JSUpdateLooper", this, new StringBuilder("removeActiveTracker").append(eVar.hashCode()).toString());
            this.f542.remove(eVar);
        }
    }
}
