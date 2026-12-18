package com.moat.analytics.mobile.tjy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class e implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ c a;

    /* JADX WARN: Illegal instructions before constructor call */
    private e(c cVar) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ e(c cVar, d dVar) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;Lcom/moat/analytics/mobile/tjy/d;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(cVar, dVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;Lcom/moat/analytics/mobile/tjy/d;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private e(c p1, d p2, StartTimeStats p3) {
        this(p1);
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;Lcom/moat/analytics/mobile/tjy/d;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;Lcom/moat/analytics/mobile/tjy/d;)V")) {
            this(p1);
        }
    }

    private e(c p1, StartTimeStats p2) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/tjy/e;-><init>(Lcom/moat/analytics/mobile/tjy/c;)V")) {
            this.a = p1;
        } else {
            this.a = p1;
        }
    }

    private boolean a(Activity activity) {
        Activity activity2 = (Activity) this.a.b.get();
        return activity2 != null && activity2.equals(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_e_onActivityCreated_6133c6f8d2839135c413abf6d6f0e3e8(activity, bundle);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_e_onActivityDestroyed_edbad62acfd8b089d2a8368682949775(activity);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_e_onActivityPaused_fe32fd4e6176d54d59db3c2a1abf4ece(activity);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_e_onActivityResumed_88cce430febd18745ce2ca62ebdab59e(activity);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_e_onActivitySaveInstanceState_cd62680124d7c8ca1fc3cc4a9cd0d8d1(activity, bundle);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_e_onActivityStarted_d4bfe8f13f6b560a0cb497b7a0507151(activity);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/e;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/e;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_e_onActivityStopped_ce12d54a61e19d991641e4e60f1a9e18(activity);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/e;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    public void safedk_e_onActivityCreated_6133c6f8d2839135c413abf6d6f0e3e8(Activity p0, Bundle p1) {
    }

    public void safedk_e_onActivityDestroyed_edbad62acfd8b089d2a8368682949775(Activity p0) {
        try {
            if (this.a.d.b()) {
                Log.d("MoatActivityState", "Activity destroyed: " + p0.getClass() + "@" + p0.hashCode());
            }
            if (a(p0)) {
                this.a.e = false;
                ((Application) this.a.a.get()).unregisterActivityLifecycleCallbacks(this);
            }
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }

    public void safedk_e_onActivityPaused_fe32fd4e6176d54d59db3c2a1abf4ece(Activity p0) {
        if (this.a.d.b()) {
            Log.d("MoatActivityState", "Activity paused: " + p0.getClass() + "@" + p0.hashCode());
        }
        if (a(p0)) {
            this.a.e = true;
        }
    }

    public void safedk_e_onActivityResumed_88cce430febd18745ce2ca62ebdab59e(Activity p0) {
        if (this.a.d.b()) {
            Log.d("MoatActivityState", "Activity resumed: " + p0.getClass() + "@" + p0.hashCode());
        }
        if (a(p0)) {
            this.a.e = false;
        }
    }

    public void safedk_e_onActivitySaveInstanceState_cd62680124d7c8ca1fc3cc4a9cd0d8d1(Activity p0, Bundle p1) {
    }

    public void safedk_e_onActivityStarted_d4bfe8f13f6b560a0cb497b7a0507151(Activity p0) {
        if (this.a.d.b()) {
            Log.d("MoatActivityState", "Activity started: " + p0.getClass() + "@" + p0.hashCode());
        }
        if (a(p0)) {
            this.a.e = false;
        }
    }

    public void safedk_e_onActivityStopped_ce12d54a61e19d991641e4e60f1a9e18(Activity p0) {
        if (this.a.d.b()) {
            Log.d("MoatActivityState", "Activity stopped: " + p0.getClass() + "@" + p0.hashCode());
        }
        if (a(p0)) {
            this.a.e = true;
        }
    }
}
