package com.moat.analytics.mobile.sma;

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

    /* JADX INFO: renamed from: com.moat.analytics.mobile.sma.a$a, reason: collision with other inner class name */
    private static class C0137a implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        C0137a() {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;-><init>()V");
        }

        private C0137a(StartTimeStats p1) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/sma/a$a;-><init>()V")) {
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
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$a_onActivityCreated_eaf23c117dcb0c74a04141c4e48cdb38(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_a$a_onActivityDestroyed_1b37532485df94e1645078706f5caea3(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_a$a_onActivityPaused_4525deb61f5790652ab99a566e8e7168(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_a$a_onActivityResumed_d5137782723db8cd4b37b9419d413324(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$a_onActivitySaveInstanceState_f7d9d259b0c9d463392224020370af72(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_a$a_onActivityStarted_a35e8825390bedb20a7c2d27db6a3f6f(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a$a;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a$a;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_a$a_onActivityStopped_6355cc5c87d2c72c1f0579e223df35bd(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a$a;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        public void safedk_a$a_onActivityCreated_eaf23c117dcb0c74a04141c4e48cdb38(Activity p0, Bundle p1) {
            int unused = a.d = 1;
        }

        public void safedk_a$a_onActivityDestroyed_1b37532485df94e1645078706f5caea3(Activity p0) {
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

        public void safedk_a$a_onActivityPaused_4525deb61f5790652ab99a566e8e7168(Activity p0) {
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

        public void safedk_a$a_onActivityResumed_d5137782723db8cd4b37b9419d413324(Activity p0) {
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

        public void safedk_a$a_onActivitySaveInstanceState_f7d9d259b0c9d463392224020370af72(Activity p0, Bundle p1) {
        }

        public void safedk_a$a_onActivityStarted_a35e8825390bedb20a7c2d27db6a3f6f(Activity p0) {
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

        public void safedk_a$a_onActivityStopped_6355cc5c87d2c72c1f0579e223df35bd(Activity p0) {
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
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/a;-><clinit>()V");
            safedk_a_clinit_b8a9c7759bb5a97113f0c73f29217458();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/a;-><clinit>()V");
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
        C0137a c0137a = new C0137a();
        if (c0137a != null) {
            application2.registerActivityLifecycleCallbacks(c0137a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Activity activity) {
        return a != null && a.get() == activity;
    }

    static void safedk_a_clinit_b8a9c7759bb5a97113f0c73f29217458() {
        b = false;
        d = 0;
        e = false;
    }
}
