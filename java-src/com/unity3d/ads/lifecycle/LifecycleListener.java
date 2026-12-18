package com.unity3d.ads.lifecycle;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(14)
public class LifecycleListener implements Application.ActivityLifecycleCallbacks {
    private ArrayList<String> _events;

    /* JADX WARN: Illegal instructions before constructor call */
    public LifecycleListener(ArrayList<String> arrayList) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;-><init>(Ljava/util/ArrayList;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(arrayList, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;-><init>(Ljava/util/ArrayList;)V");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_LifecycleListener_onActivityCreated_57bb10d5aaa0d0370fd56143abc180c5(activity, bundle);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_LifecycleListener_onActivityDestroyed_f7b44f4d7a3be3e21ac4f0f6d852fd6d(activity);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_LifecycleListener_onActivityPaused_a0952469c9d007355f3f77aabeed846d(activity);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_LifecycleListener_onActivityResumed_5ef85ee556a5e85167afc931c209f4a0(activity);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_LifecycleListener_onActivitySaveInstanceState_af99754ee3f100988fb709eae624ff93(activity, bundle);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_LifecycleListener_onActivityStarted_5a79fc6e2683432d26834734e1d6f7fb(activity);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_LifecycleListener_onActivityStopped_768dbf4bd5dfcf4a41c1bcd89c595cec(activity);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/lifecycle/LifecycleListener;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    private LifecycleListener(ArrayList p1, StartTimeStats p2) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/lifecycle/LifecycleListener;-><init>(Ljava/util/ArrayList;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/lifecycle/LifecycleListener;-><init>(Ljava/util/ArrayList;)V")) {
            this._events = p1;
        }
    }

    public void safedk_LifecycleListener_onActivityCreated_57bb10d5aaa0d0370fd56143abc180c5(Activity p0, Bundle p1) {
        if (this._events.contains("onActivityCreated") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.CREATED, p0.getClass().getName());
        }
    }

    public void safedk_LifecycleListener_onActivityStarted_5a79fc6e2683432d26834734e1d6f7fb(Activity p0) {
        if (this._events.contains("onActivityStarted") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.STARTED, p0.getClass().getName());
        }
    }

    public void safedk_LifecycleListener_onActivityResumed_5ef85ee556a5e85167afc931c209f4a0(Activity p0) {
        if (this._events.contains("onActivityResumed") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.RESUMED, p0.getClass().getName());
        }
    }

    public void safedk_LifecycleListener_onActivityPaused_a0952469c9d007355f3f77aabeed846d(Activity p0) {
        if (this._events.contains("onActivityPaused") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.PAUSED, p0.getClass().getName());
        }
    }

    public void safedk_LifecycleListener_onActivityStopped_768dbf4bd5dfcf4a41c1bcd89c595cec(Activity p0) {
        if (this._events.contains("onActivityStopped") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.STOPPED, p0.getClass().getName());
        }
    }

    public void safedk_LifecycleListener_onActivitySaveInstanceState_af99754ee3f100988fb709eae624ff93(Activity p0, Bundle p1) {
        if (this._events.contains("onActivitySaveInstanceState") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.SAVE_INSTANCE_STATE, p0.getClass().getName());
        }
    }

    public void safedk_LifecycleListener_onActivityDestroyed_f7b44f4d7a3be3e21ac4f0f6d852fd6d(Activity p0) {
        if (this._events.contains("onActivityDestroyed") && WebViewApp.getCurrentApp() != null) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.LIFECYCLE, LifecycleEvent.DESTROYED, p0.getClass().getName());
        }
    }
}
