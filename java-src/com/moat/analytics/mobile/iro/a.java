package com.moat.analytics.mobile.iro;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static WeakReference<Activity> f241;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean f242;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean f243;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Application f244;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f245;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a;-><clinit>()V");
            safedk_a_clinit_232505ee7f045f944bb6e10474938648();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a;-><clinit>()V");
        }
    }

    a() {
    }

    static void safedk_a_clinit_232505ee7f045f944bb6e10474938648() {
        f242 = false;
        f245 = 0;
        f243 = false;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m214(Application application) {
        f244 = application;
        if (!f242) {
            f242 = true;
            Application application2 = f244;
            c cVar = new c();
            if (cVar != null) {
                application2.registerActivityLifecycleCallbacks(cVar);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static Application m216() {
        return f244;
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class c implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        c() {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;-><init>()V");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$c_onActivityCreated_912f07a9e8217b45b25101ecc43fa47b(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_a$c_onActivityDestroyed_87128b658c77ddc4bd0df0fea66a6d65(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_a$c_onActivityPaused_7fbdb3bd9b619c8c92ab73439cd30a46(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_a$c_onActivityResumed_a82bc50faf04e2d4c38f47497666d6d5(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_a$c_onActivitySaveInstanceState_33f5c2bed19550452dc9a61a3c66c7d9(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_a$c_onActivityStarted_938b72a08a77cdb1c5adbd300e398fce(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/a$c;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_a$c_onActivityStopped_d00763cb42ab9475e2a6c2402b941cf2(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/a$c;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        private c(StartTimeStats p1) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/a$c;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/iro/a$c;-><init>()V")) {
            }
        }

        public void safedk_a$c_onActivityCreated_912f07a9e8217b45b25101ecc43fa47b(Activity p0, Bundle p1) {
            int unused = a.f245 = 1;
        }

        public void safedk_a$c_onActivityStarted_938b72a08a77cdb1c5adbd300e398fce(Activity p0) {
            try {
                a.f241 = new WeakReference<>(p0);
                int unused = a.f245 = 2;
                if (!a.f243) {
                    m220(true);
                }
                boolean unused2 = a.f243 = true;
                b.m225(3, "ActivityState", this, "Activity started: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                o.m337(e);
            }
        }

        public void safedk_a$c_onActivityResumed_a82bc50faf04e2d4c38f47497666d6d5(Activity p0) {
            try {
                a.f241 = new WeakReference<>(p0);
                int unused = a.f245 = 3;
                t.m366().m375();
                b.m225(3, "ActivityState", this, "Activity resumed: " + p0.getClass() + "@" + p0.hashCode());
                if (((j) MoatAnalytics.getInstance()).f343) {
                    e.m251(p0);
                }
            } catch (Exception e) {
                o.m337(e);
            }
        }

        public void safedk_a$c_onActivityPaused_7fbdb3bd9b619c8c92ab73439cd30a46(Activity p0) {
            try {
                int unused = a.f245 = 4;
                if (a.m217(p0)) {
                    a.f241 = new WeakReference<>(null);
                }
                b.m225(3, "ActivityState", this, "Activity paused: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                o.m337(e);
            }
        }

        public void safedk_a$c_onActivityStopped_d00763cb42ab9475e2a6c2402b941cf2(Activity p0) {
            try {
                if (a.f245 != 3) {
                    boolean unused = a.f243 = false;
                    m220(false);
                }
                int unused2 = a.f245 = 5;
                if (a.m217(p0)) {
                    a.f241 = new WeakReference<>(null);
                }
                b.m225(3, "ActivityState", this, "Activity stopped: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                o.m337(e);
            }
        }

        public void safedk_a$c_onActivitySaveInstanceState_33f5c2bed19550452dc9a61a3c66c7d9(Activity p0, Bundle p1) {
        }

        public void safedk_a$c_onActivityDestroyed_87128b658c77ddc4bd0df0fea66a6d65(Activity p0) {
            try {
                if (a.f245 != 3 && a.f245 != 5) {
                    if (a.f243) {
                        m220(false);
                    }
                    boolean unused = a.f243 = false;
                }
                int unused2 = a.f245 = 6;
                b.m225(3, "ActivityState", this, "Activity destroyed: " + p0.getClass() + "@" + p0.hashCode());
                if (a.m217(p0)) {
                    a.f241 = new WeakReference<>(null);
                }
            } catch (Exception e) {
                o.m337(e);
            }
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static void m220(boolean z) {
            if (z) {
                b.m225(3, "ActivityState", null, "App became visible");
                if (t.m366().f404 == t.c.f421 && !((j) MoatAnalytics.getInstance()).f344) {
                    k.m318().m326();
                    return;
                }
                return;
            }
            b.m225(3, "ActivityState", null, "App became invisible");
            if (t.m366().f404 == t.c.f421 && !((j) MoatAnalytics.getInstance()).f344) {
                k.m318().m325();
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m217(Activity activity) {
        return f241 != null && f241.get() == activity;
    }
}
