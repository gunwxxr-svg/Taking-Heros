package com.facebook.ads.internal.w.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    private static Context a;
    private static WeakReference<Activity> b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;-><clinit>()V");
            safedk_b_clinit_664e62255cb10f973533b5e7741088fd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;-><init>()V");
    }

    private b(StartTimeStats p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/w/a/b;-><init>()V")) {
        }
    }

    @Nullable
    public static synchronized Activity a() {
        Activity activity;
        activity = b.get();
        boolean z = activity == null || Build.VERSION.SDK_INT < 28;
        Activity activityA = z ? a.a() : null;
        if (a != null && z && activity != activityA) {
            com.facebook.ads.internal.w.h.a.b(a, "act_util", com.facebook.ads.internal.w.h.b.Z, new Exception("Activity discrepancies res: " + activity + ", ref: " + activityA));
        }
        if (activity == null) {
            activity = activityA;
        }
        return activity;
    }

    public static synchronized void a(Context context) {
        a = context;
        if (a instanceof Application) {
            b bVar = new b();
            Application application = (Application) a;
            if (bVar != null) {
                application.registerActivityLifecycleCallbacks(bVar);
            }
        } else {
            com.facebook.ads.internal.w.h.a.b(a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.o, new Exception("AppContext is not Application."));
        }
    }

    static void safedk_b_clinit_664e62255cb10f973533b5e7741088fd() {
        b = new WeakReference<>(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_b_onActivityCreated_08676ef22815e343da1bfa5bbef32888(activity, bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_b_onActivityDestroyed_392a02fc07b0ffb61779299a38123873(activity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_b_onActivityPaused_3a604aaef2999ab9383897d9b6c9eb67(activity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_b_onActivityResumed_b4eb94ae3f9f87e2e40aeb11848dc8c0(activity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_b_onActivitySaveInstanceState_9deecf61b22d175042d214ddb022287b(activity, bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_b_onActivityStarted_3fd7914fc9cd8dd0fb28f647c5422ff7(activity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/a/b;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/a/b;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_b_onActivityStopped_bae2f3c91eb5edc1e555cd187e5d2602(activity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/a/b;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    public void safedk_b_onActivityCreated_08676ef22815e343da1bfa5bbef32888(Activity p0, Bundle p1) {
    }

    public void safedk_b_onActivityDestroyed_392a02fc07b0ffb61779299a38123873(Activity p0) {
    }

    public void safedk_b_onActivityPaused_3a604aaef2999ab9383897d9b6c9eb67(Activity p0) {
        b = new WeakReference<>(null);
    }

    public void safedk_b_onActivityResumed_b4eb94ae3f9f87e2e40aeb11848dc8c0(Activity p0) {
        b = new WeakReference<>(p0);
    }

    public void safedk_b_onActivitySaveInstanceState_9deecf61b22d175042d214ddb022287b(Activity p0, Bundle p1) {
    }

    public void safedk_b_onActivityStarted_3fd7914fc9cd8dd0fb28f647c5422ff7(Activity p0) {
    }

    public void safedk_b_onActivityStopped_bae2f3c91eb5edc1e555cd187e5d2602(Activity p0) {
    }
}
