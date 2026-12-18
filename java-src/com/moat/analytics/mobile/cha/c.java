package com.moat.analytics.mobile.cha;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean f39;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Application f40;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean f41;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static WeakReference<Activity> f42;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f43;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c;-><clinit>()V");
            safedk_c_clinit_2f07ed4e51e37eb9270901e14bab0cd0();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c;-><clinit>()V");
        }
    }

    c() {
    }

    static void safedk_c_clinit_2f07ed4e51e37eb9270901e14bab0cd0() {
        f41 = false;
        f43 = 0;
        f39 = false;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static void m56(Application application) {
        f40 = application;
        if (!f41) {
            f41 = true;
            Application application2 = f40;
            a aVar = new a();
            if (aVar != null) {
                application2.registerActivityLifecycleCallbacks(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Application m54() {
        return f40;
    }

    /* JADX INFO: loaded from: classes.dex */
    static class a implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        a() {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;-><init>()V");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_c$a_onActivityCreated_a91dbf3543b445dccb016398a3520606(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_c$a_onActivityDestroyed_4170867c374739d852501d6e31495fa9(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_c$a_onActivityPaused_4ab6fb3f23d233544d8cb6771fc4b8f4(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_c$a_onActivityResumed_3761746f7b1539f790ba473e709b3921(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_c$a_onActivitySaveInstanceState_68b57ca6d223a547bb4d20c603d59032(activity, bundle);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_c$a_onActivityStarted_9e612ec999b02d9ff449e9bcb0b21909(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/c$a;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_c$a_onActivityStopped_223dd6fd738d9b4c625bda083444f80c(activity);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/c$a;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        private a(StartTimeStats p1) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/c$a;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/cha/c$a;-><init>()V")) {
            }
        }

        public void safedk_c$a_onActivityCreated_a91dbf3543b445dccb016398a3520606(Activity p0, Bundle p1) {
            int unused = c.f43 = 1;
        }

        public void safedk_c$a_onActivityStarted_9e612ec999b02d9ff449e9bcb0b21909(Activity p0) {
            try {
                c.f42 = new WeakReference<>(p0);
                int unused = c.f43 = 2;
                if (!c.f39) {
                    m58(true);
                }
                boolean unused2 = c.f39 = true;
                com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", this, "Activity started: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                o.m153(e);
            }
        }

        public void safedk_c$a_onActivityResumed_3761746f7b1539f790ba473e709b3921(Activity p0) {
            try {
                c.f42 = new WeakReference<>(p0);
                int unused = c.f43 = 3;
                t.m187().m193();
                com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", this, "Activity resumed: " + p0.getClass() + "@" + p0.hashCode());
                if (((f) MoatAnalytics.getInstance()).f63) {
                    e.m68(p0);
                }
            } catch (Exception e) {
                o.m153(e);
            }
        }

        public void safedk_c$a_onActivityPaused_4ab6fb3f23d233544d8cb6771fc4b8f4(Activity p0) {
            try {
                int unused = c.f43 = 4;
                if (c.m52(p0)) {
                    c.f42 = new WeakReference<>(null);
                }
                com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", this, "Activity paused: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                o.m153(e);
            }
        }

        public void safedk_c$a_onActivityStopped_223dd6fd738d9b4c625bda083444f80c(Activity p0) {
            try {
                if (c.f43 != 3) {
                    boolean unused = c.f39 = false;
                    m58(false);
                }
                int unused2 = c.f43 = 5;
                if (c.m52(p0)) {
                    c.f42 = new WeakReference<>(null);
                }
                com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", this, "Activity stopped: " + p0.getClass() + "@" + p0.hashCode());
            } catch (Exception e) {
                o.m153(e);
            }
        }

        public void safedk_c$a_onActivitySaveInstanceState_68b57ca6d223a547bb4d20c603d59032(Activity p0, Bundle p1) {
        }

        public void safedk_c$a_onActivityDestroyed_4170867c374739d852501d6e31495fa9(Activity p0) {
            try {
                if (c.f43 != 3 && c.f43 != 5) {
                    if (c.f39) {
                        m58(false);
                    }
                    boolean unused = c.f39 = false;
                }
                int unused2 = c.f43 = 6;
                com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", this, "Activity destroyed: " + p0.getClass() + "@" + p0.hashCode());
                if (c.m52(p0)) {
                    c.f42 = new WeakReference<>(null);
                }
            } catch (Exception e) {
                o.m153(e);
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static void m58(boolean z) {
            if (z) {
                com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", null, "App became visible");
                if (t.m187().f185 == t.a.f196 && !((f) MoatAnalytics.getInstance()).f61) {
                    n.m135().m145();
                    return;
                }
                return;
            }
            com.moat.analytics.mobile.cha.a.m33(3, "ActivityState", null, "App became invisible");
            if (t.m187().f185 == t.a.f196 && !((f) MoatAnalytics.getInstance()).f61) {
                n.m135().m146();
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m52(Activity activity) {
        return f42 != null && f42.get() == activity;
    }
}
