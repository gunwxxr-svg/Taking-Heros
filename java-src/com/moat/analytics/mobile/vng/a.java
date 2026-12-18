package com.moat.analytics.mobile.vng;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class a {
    static WeakReference<Activity> a;
    private static boolean b;
    private static Application c;
    private static int d;
    private static boolean e;

    /* JADX INFO: renamed from: com.moat.analytics.mobile.vng.a$a, reason: collision with other inner class name */
    private static class C0140a implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        C0140a() {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;-><init>()V");
        }

        private C0140a(StartTimeStats p1) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/vng/a$a;-><init>()V")) {
            }
        }

        private static void a(boolean z) {
            if (z) {
                p.a(3, "ActivityState", (Object) null, "App became visible");
                if (w.a().a != w.d.b || ((k) MoatAnalytics.getInstance()).c) {
                    return;
                }
                o.a().c();
                return;
            }
            p.a(3, "ActivityState", (Object) null, "App became invisible");
            if (w.a().a != w.d.b || ((k) MoatAnalytics.getInstance()).c) {
                return;
            }
            o.a().d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$a_onActivityCreated_57a455930e5dbecd0e5e9f9698f1f4f0(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_a$a_onActivityDestroyed_533aba74f0758dcdce5d3208306bcbd1(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_a$a_onActivityPaused_76860a3e9440ae1c3ce572c27a80146f(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_a$a_onActivityResumed_77ea4bca737ba25f2e239d518cc9e8d4(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$a_onActivitySaveInstanceState_fb2d300f293caa3d1c5a550d129d4667(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_a$a_onActivityStarted_1c3d8d550a598f4fe5b9272bf3ac835a(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a$a;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a$a;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_a$a_onActivityStopped_6d203f2e44e58f110947499403b6206d(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a$a;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        public void safedk_a$a_onActivityCreated_57a455930e5dbecd0e5e9f9698f1f4f0(Activity p0, Bundle p1) {
            int unused = a.d = 1;
        }

        public void safedk_a$a_onActivityDestroyed_533aba74f0758dcdce5d3208306bcbd1(Activity p0) {
            try {
                if (a.d != 3 && a.d != 5) {
                    if (a.e) {
                        a(false);
                    }
                    boolean unused = a.e = false;
                }
                int unused2 = a.d = 6;
                p.a(3, "ActivityState", this, "Activity destroyed: " + p0.getClass() + "@" + p0.hashCode());
                if (a.b(p0)) {
                    a.a = new WeakReference<>(null);
                }
            } catch (Exception e) {
                m.a(e);
            }
        }

        public void safedk_a$a_onActivityPaused_76860a3e9440ae1c3ce572c27a80146f(Activity p0) {
            try {
                int unused = a.d = 4;
                if (a.b(p0)) {
                    a.a = new WeakReference<>(null);
                }
                p.a(3, "ActivityState", this, "Activity paused: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                m.a(e);
            }
        }

        public void safedk_a$a_onActivityResumed_77ea4bca737ba25f2e239d518cc9e8d4(Activity p0) {
            try {
                a.a = new WeakReference<>(p0);
                int unused = a.d = 3;
                w.a().b();
                p.a(3, "ActivityState", this, "Activity resumed: " + p0.getClass() + "@" + p0.hashCode());
                if (((k) MoatAnalytics.getInstance()).b) {
                    f.a(p0);
                }
            } catch (Exception e) {
                m.a(e);
            }
        }

        public void safedk_a$a_onActivitySaveInstanceState_fb2d300f293caa3d1c5a550d129d4667(Activity p0, Bundle p1) {
        }

        public void safedk_a$a_onActivityStarted_1c3d8d550a598f4fe5b9272bf3ac835a(Activity p0) {
            try {
                a.a = new WeakReference<>(p0);
                int unused = a.d = 2;
                if (!a.e) {
                    a(true);
                }
                boolean unused2 = a.e = true;
                p.a(3, "ActivityState", this, "Activity started: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                m.a(e);
            }
        }

        public void safedk_a$a_onActivityStopped_6d203f2e44e58f110947499403b6206d(Activity p0) {
            try {
                if (a.d != 3) {
                    boolean unused = a.e = false;
                    a(false);
                }
                int unused2 = a.d = 5;
                if (a.b(p0)) {
                    a.a = new WeakReference<>(null);
                }
                p.a(3, "ActivityState", this, "Activity stopped: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                m.a(e);
            }
        }
    }

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/a;-><clinit>()V");
            safedk_a_clinit_bfe5ada6fd91cbfb71a3a84aaae1d8db();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/a;-><clinit>()V");
        }
    }

    a() {
    }

    static Application a() {
        return c;
    }

    static void a(Application application) {
        c = application;
        if (b) {
            return;
        }
        b = true;
        Application application2 = c;
        C0140a c0140a = new C0140a();
        if (c0140a != null) {
            application2.registerActivityLifecycleCallbacks(c0140a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Activity activity) {
        return a != null && a.get() == activity;
    }

    static void safedk_a_clinit_bfe5ada6fd91cbfb71a3a84aaae1d8db() {
        b = false;
        d = 0;
        e = false;
    }
}
