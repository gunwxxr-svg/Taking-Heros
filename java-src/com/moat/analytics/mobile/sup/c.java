package com.moat.analytics.mobile.sup;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f476;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static WeakReference<Activity> f477;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Application f478;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static boolean f479;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean f480;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c;-><clinit>()V");
            safedk_c_clinit_3174741477a33a4c8f2e06627f8ca511();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c;-><clinit>()V");
        }
    }

    c() {
    }

    static void safedk_c_clinit_3174741477a33a4c8f2e06627f8ca511() {
        f480 = false;
        f476 = 0;
        f479 = false;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static void m413(Application application) {
        f478 = application;
        if (!f480) {
            f480 = true;
            Application application2 = f478;
            C0139c c0139c = new C0139c();
            if (c0139c != null) {
                application2.registerActivityLifecycleCallbacks(c0139c);
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Application m417() {
        return f478;
    }

    /* JADX INFO: renamed from: com.moat.analytics.mobile.sup.c$c, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    static class C0139c implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        C0139c() {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;-><init>()V");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_c$c_onActivityCreated_5dc00b7f82aa7f0019a5754f9a287776(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_c$c_onActivityDestroyed_43a4040d6fac97e6260b04661182946b(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_c$c_onActivityPaused_d487873050ea745158a04d1a8d426d13(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_c$c_onActivityResumed_1531f24ed3c3433065c75a483e59c262(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_c$c_onActivitySaveInstanceState_a9d8b10e58944443804a5e6b70b3078e(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_c$c_onActivityStarted_3c8066269115d526594cbbf506b2cb7d(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/c$c;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_c$c_onActivityStopped_d889fc60d8aa57942ed62c435d0f42f4(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/c$c;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        private C0139c(StartTimeStats p1) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/c$c;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/sup/c$c;-><init>()V")) {
            }
        }

        public void safedk_c$c_onActivityCreated_5dc00b7f82aa7f0019a5754f9a287776(Activity p0, Bundle p1) {
            int unused = c.f476 = 1;
        }

        public void safedk_c$c_onActivityStarted_3c8066269115d526594cbbf506b2cb7d(Activity p0) {
            try {
                c.f477 = new WeakReference<>(p0);
                int unused = c.f476 = 2;
                if (!c.f479) {
                    m419(true);
                }
                boolean unused2 = c.f479 = true;
                a.AnonymousClass5.m408(3, "ActivityState", this, new StringBuilder("Activity started: ").append(p0.getClass()).append("@").append(p0.hashCode()).toString());
            } catch (Exception e) {
                l.m495(e);
            }
        }

        public void safedk_c$c_onActivityResumed_1531f24ed3c3433065c75a483e59c262(Activity p0) {
            try {
                c.f477 = new WeakReference<>(p0);
                int unused = c.f476 = 3;
                p.m522().m530();
                a.AnonymousClass5.m408(3, "ActivityState", this, new StringBuilder("Activity resumed: ").append(p0.getClass()).append("@").append(p0.hashCode()).toString());
                if (((i) MoatAnalytics.getInstance()).f550) {
                    b.m411(p0);
                }
            } catch (Exception e) {
                l.m495(e);
            }
        }

        public void safedk_c$c_onActivityPaused_d487873050ea745158a04d1a8d426d13(Activity p0) {
            try {
                int unused = c.f476 = 4;
                if (c.m414(p0)) {
                    c.f477 = new WeakReference<>(null);
                }
                a.AnonymousClass5.m408(3, "ActivityState", this, new StringBuilder("Activity paused: ").append(p0.getClass()).append("@").append(p0.hashCode()).toString());
            } catch (Exception e) {
                l.m495(e);
            }
        }

        public void safedk_c$c_onActivityStopped_d889fc60d8aa57942ed62c435d0f42f4(Activity p0) {
            try {
                if (c.f476 != 3) {
                    boolean unused = c.f479 = false;
                    m419(false);
                }
                int unused2 = c.f476 = 5;
                if (c.m414(p0)) {
                    c.f477 = new WeakReference<>(null);
                }
                a.AnonymousClass5.m408(3, "ActivityState", this, new StringBuilder("Activity stopped: ").append(p0.getClass()).append("@").append(p0.hashCode()).toString());
            } catch (Exception e) {
                l.m495(e);
            }
        }

        public void safedk_c$c_onActivitySaveInstanceState_a9d8b10e58944443804a5e6b70b3078e(Activity p0, Bundle p1) {
        }

        public void safedk_c$c_onActivityDestroyed_43a4040d6fac97e6260b04661182946b(Activity p0) {
            try {
                if (c.f476 != 3 && c.f476 != 5) {
                    if (c.f479) {
                        m419(false);
                    }
                    boolean unused = c.f479 = false;
                }
                int unused2 = c.f476 = 6;
                a.AnonymousClass5.m408(3, "ActivityState", this, new StringBuilder("Activity destroyed: ").append(p0.getClass()).append("@").append(p0.hashCode()).toString());
                if (c.m414(p0)) {
                    c.f477 = new WeakReference<>(null);
                }
            } catch (Exception e) {
                l.m495(e);
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static void m419(boolean z) {
            if (z) {
                a.AnonymousClass5.m408(3, "ActivityState", null, "App became visible");
                if (p.m522().f599 == p.a.f611 && !((i) MoatAnalytics.getInstance()).f552) {
                    m.m503().m513();
                    return;
                }
                return;
            }
            a.AnonymousClass5.m408(3, "ActivityState", null, "App became invisible");
            if (p.m522().f599 == p.a.f611 && !((i) MoatAnalytics.getInstance()).f552) {
                m.m503().m514();
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m414(Activity activity) {
        return f477 != null && f477.get() == activity;
    }
}
