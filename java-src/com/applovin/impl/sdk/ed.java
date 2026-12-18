package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class ed implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ ec a;

    /* JADX WARN: Illegal instructions before constructor call */
    ed(ec ecVar) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;-><init>(Lcom/applovin/impl/sdk/ec;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(ecVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;-><init>(Lcom/applovin/impl/sdk/ec;)V");
    }

    private ed(ec p1, StartTimeStats p2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;-><init>(Lcom/applovin/impl/sdk/ec;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/sdk/ed;-><init>(Lcom/applovin/impl/sdk/ec;)V")) {
            this.a = p1;
        } else {
            this.a = p1;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_ed_onActivityCreated_a9496f492425d369b379dead10f3d030(activity, bundle);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_ed_onActivityDestroyed_cda551d77ad043e00db71a88e97a6c71(activity);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_ed_onActivityPaused_0523c7658be611f46fcb10ad04bc989f(activity);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_ed_onActivityResumed_d8604d9d82f68dcba5bb2c08adf8a858(activity);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_ed_onActivitySaveInstanceState_bab6ce2078bef4664acaa6180cab18ed(activity, bundle);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_ed_onActivityStarted_8eb9fb983b7979e421f7667de40f68d8(activity);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ed;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ed;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_ed_onActivityStopped_bc410489b9a94e8670b6b94fffb0ffd4(activity);
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ed;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    public void safedk_ed_onActivityCreated_a9496f492425d369b379dead10f3d030(Activity p0, Bundle p1) {
        this.a.j();
    }

    public void safedk_ed_onActivityDestroyed_cda551d77ad043e00db71a88e97a6c71(Activity p0) {
        this.a.j();
    }

    public void safedk_ed_onActivityPaused_0523c7658be611f46fcb10ad04bc989f(Activity p0) {
        this.a.e();
    }

    public void safedk_ed_onActivityResumed_d8604d9d82f68dcba5bb2c08adf8a858(Activity p0) {
        this.a.i();
    }

    public void safedk_ed_onActivitySaveInstanceState_bab6ce2078bef4664acaa6180cab18ed(Activity p0, Bundle p1) {
        this.a.f();
    }

    public void safedk_ed_onActivityStarted_8eb9fb983b7979e421f7667de40f68d8(Activity p0) {
        this.a.h();
    }

    public void safedk_ed_onActivityStopped_bc410489b9a94e8670b6b94fffb0ffd4(Activity p0) {
        this.a.g();
    }
}
