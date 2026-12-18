package com.moat.analytics.mobile.inm;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
class a {
    static WeakReference<Activity> a;
    private static boolean b;
    private static Application c;
    private static int d;
    private static boolean e;

    /* JADX INFO: renamed from: com.moat.analytics.mobile.inm.a$a, reason: collision with other inner class name */
    private static class C0134a implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        C0134a() {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;-><init>()V");
        }

        private C0134a(StartTimeStats p1) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/inm/a$a;-><init>()V")) {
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
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$a_onActivityCreated_33dec8c5d28aa54e303c339e6b182898(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_a$a_onActivityDestroyed_943a4aef33d390787204b5ba570f214c(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_a$a_onActivityPaused_0ae8d1270fb12ce7cc67e2f8cb5ffab7(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_a$a_onActivityResumed_3d6ee8d7485b9fd16b1840e760637c62(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$a_onActivitySaveInstanceState_29efaa273822be1d7cd94e2bda9e1eac(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_a$a_onActivityStarted_3d1287279a246e1159da8a354b60b459(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a$a;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a$a;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_a$a_onActivityStopped_e13e80198f5807a4b72fa862dd8ebe0b(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a$a;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        public void safedk_a$a_onActivityCreated_33dec8c5d28aa54e303c339e6b182898(Activity p0, Bundle p1) {
            int unused = a.d = 1;
        }

        public void safedk_a$a_onActivityDestroyed_943a4aef33d390787204b5ba570f214c(Activity p0) {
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

        public void safedk_a$a_onActivityPaused_0ae8d1270fb12ce7cc67e2f8cb5ffab7(Activity p0) {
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

        public void safedk_a$a_onActivityResumed_3d6ee8d7485b9fd16b1840e760637c62(Activity p0) {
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

        public void safedk_a$a_onActivitySaveInstanceState_29efaa273822be1d7cd94e2bda9e1eac(Activity p0, Bundle p1) {
        }

        public void safedk_a$a_onActivityStarted_3d1287279a246e1159da8a354b60b459(Activity p0) {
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

        public void safedk_a$a_onActivityStopped_e13e80198f5807a4b72fa862dd8ebe0b(Activity p0) {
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
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/a;-><clinit>()V");
            safedk_a_clinit_11150dec5fe5df0d2512146b2d24f0bd();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/a;-><clinit>()V");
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
        C0134a c0134a = new C0134a();
        if (c0134a != null) {
            application2.registerActivityLifecycleCallbacks(c0134a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Activity activity) {
        return a != null && a.get() == activity;
    }

    static void safedk_a_clinit_11150dec5fe5df0d2512146b2d24f0bd() {
        b = false;
        d = 0;
        e = false;
    }
}
