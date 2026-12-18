package com.facebook.ads.internal.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private final com.facebook.ads.internal.s.c a;

    @Nullable
    private Application b;

    @Nullable
    private a c;
    private long d = 0;

    @Nullable
    private String e = null;

    @Nullable
    private com.facebook.ads.internal.a.a f = null;

    @TargetApi(14)
    private static class a implements Application.ActivityLifecycleCallbacks {
        private final WeakReference<Activity> a;

        @Nullable
        private m b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Activity activity, m mVar) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;-><init>(Landroid/app/Activity;Lcom/facebook/ads/internal/a/m;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(activity, mVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;-><init>(Landroid/app/Activity;Lcom/facebook/ads/internal/a/m;)V");
        }

        private a(Activity p1, m p2, StartTimeStats p3) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;-><init>(Landroid/app/Activity;Lcom/facebook/ads/internal/a/m;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/a/m$a;-><init>(Landroid/app/Activity;Lcom/facebook/ads/internal/a/m;)V")) {
                this.a = new WeakReference<>(p1);
                this.b = p2;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_m$a_onActivityCreated_c06a36dea6e48ff17eec4ba1ad6419cf(activity, bundle);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_m$a_onActivityDestroyed_b37bdc7b901dadae385f220c4cb2bbab(activity);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_m$a_onActivityPaused_4d370c59e3c541519f8d01a1719f0d28(activity);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_m$a_onActivityResumed_4f3b3791ea36c4199be523ab22b8b37d(activity);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_m$a_onActivitySaveInstanceState_29f0ecdea50cabdb4cecd406cda94beb(activity, bundle);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_m$a_onActivityStarted_39e5cfe1e924b878013495638598ee09(activity);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/m$a;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/m$a;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_m$a_onActivityStopped_af850d266be35e8682dcc072871722bf(activity);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/m$a;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        public void safedk_m$a_onActivityCreated_c06a36dea6e48ff17eec4ba1ad6419cf(Activity p0, Bundle p1) {
        }

        public void safedk_m$a_onActivityDestroyed_b37bdc7b901dadae385f220c4cb2bbab(Activity p0) {
        }

        public void safedk_m$a_onActivityPaused_4d370c59e3c541519f8d01a1719f0d28(Activity p0) {
        }

        public void safedk_m$a_onActivityResumed_4f3b3791ea36c4199be523ab22b8b37d(Activity p0) {
            if (this.b == null) {
                return;
            }
            Activity activity = this.a.get();
            if (activity == null || (activity != null && p0.equals(activity))) {
                this.b.a();
                this.b = null;
            }
        }

        public void safedk_m$a_onActivitySaveInstanceState_29f0ecdea50cabdb4cecd406cda94beb(Activity p0, Bundle p1) {
        }

        public void safedk_m$a_onActivityStarted_39e5cfe1e924b878013495638598ee09(Activity p0) {
        }

        public void safedk_m$a_onActivityStopped_af850d266be35e8682dcc072871722bf(Activity p0) {
        }
    }

    private m(com.facebook.ads.internal.s.c cVar, Activity activity, int i) {
        this.a = cVar;
        this.b = activity.getApplication();
        this.c = new a(activity, this);
    }

    public static m a(com.facebook.ads.internal.s.c cVar, Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (activity == null || i < 14) {
            return null;
        }
        return new m(cVar, activity, i);
    }

    private void a(String str, long j, long j2, @Nullable com.facebook.ads.internal.a.a aVar) {
        HashMap map = new HashMap();
        map.put("leave_time", Long.toString(j));
        map.put("back_time", Long.toString(j2));
        if (aVar != null) {
            map.put("outcome", aVar.name());
        }
        this.a.m(str, map);
    }

    @TargetApi(14)
    public void a() {
        a(this.e, this.d, System.currentTimeMillis(), this.f);
        if (this.b == null || this.c == null) {
            return;
        }
        this.b.unregisterActivityLifecycleCallbacks(this.c);
        this.c = null;
        this.b = null;
    }

    public void a(@Nullable com.facebook.ads.internal.a.a aVar) {
        this.f = aVar;
    }

    @TargetApi(14)
    public void a(String str) {
        this.e = str;
        if (this.c == null || this.b == null) {
            a(str, -1L, -1L, com.facebook.ads.internal.a.a.b);
            return;
        }
        this.d = System.currentTimeMillis();
        Application application = this.b;
        a aVar = this.c;
        if (aVar != null) {
            application.registerActivityLifecycleCallbacks(aVar);
        }
    }
}
