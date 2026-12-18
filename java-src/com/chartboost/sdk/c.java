package com.chartboost.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Libraries.j;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.impl.ai;
import com.chartboost.sdk.impl.aq;
import com.chartboost.sdk.impl.bc;
import com.chartboost.sdk.impl.s;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostCameraBridge;
import com.safedk.android.utils.Logger;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    final h a;
    final Handler b;
    public final d c;
    j d;
    Runnable g;
    final Application.ActivityLifecycleCallbacks h;
    private final ai i;
    private final com.chartboost.sdk.Tracking.a j;
    private j m;
    CBImpressionActivity e = null;
    com.chartboost.sdk.Model.c f = null;
    private boolean k = false;
    private final HashSet<Integer> l = new HashSet<>();

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.a);
        ChartboostCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public c(Activity activity, ai aiVar, h hVar, com.chartboost.sdk.Tracking.a aVar, Handler handler, d dVar) {
        AnonymousClass1 anonymousClass1 = null;
        this.i = aiVar;
        this.a = hVar;
        this.j = aVar;
        this.b = handler;
        this.c = dVar;
        this.d = a(activity);
        aq.a("CBUIManager.assignHostActivityRef", this.d);
        this.g = new b();
        if (s.a().a(14)) {
            this.h = new a(this, anonymousClass1);
        } else {
            this.h = null;
        }
    }

    j a(Activity activity) {
        if (this.m == null || this.m.a != activity.hashCode()) {
            this.m = new j(activity);
        }
        return this.m;
    }

    public Activity a() {
        if (this.d != null) {
            return (Activity) this.d.get();
        }
        return null;
    }

    public Activity b() {
        return this.e;
    }

    public d c() {
        if (b() == null) {
            return null;
        }
        return this.c;
    }

    com.chartboost.sdk.Model.c d() {
        d dVarC = c();
        bc bcVarA = dVarC == null ? null : dVarC.a();
        if (bcVarA == null || !bcVarA.f()) {
            return null;
        }
        return bcVarA.e();
    }

    public boolean e() {
        return d() != null;
    }

    void a(CBImpressionActivity cBImpressionActivity) {
        aq.a("CBUIManager.setImpressionActivity", cBImpressionActivity);
        if (this.e == null) {
            i.m = cBImpressionActivity.getApplicationContext();
            this.e = cBImpressionActivity;
        }
        this.b.removeCallbacks(this.g);
    }

    void f() {
        aq.a("CBUIManager.clearImpressionActivity");
        this.e = null;
    }

    private void a(int i, boolean z) {
        if (z) {
            this.l.add(Integer.valueOf(i));
        } else {
            this.l.remove(Integer.valueOf(i));
        }
    }

    void a(j jVar, boolean z) {
        if (jVar != null) {
            a(jVar.a, z);
        }
    }

    void a(Activity activity, boolean z) {
        if (activity != null) {
            a(activity.hashCode(), z);
        }
    }

    boolean a(j jVar) {
        if (jVar == null) {
            return false;
        }
        return this.l.contains(Integer.valueOf(jVar.a));
    }

    boolean g() {
        return a(this.d);
    }

    private void b(j jVar, boolean z) {
    }

    private boolean l(Activity activity) {
        return this.e == activity;
    }

    private boolean c(j jVar) {
        if (jVar == null) {
            return this.e == null;
        }
        return jVar.a(this.e);
    }

    public void a(com.chartboost.sdk.Model.c cVar) {
        aq.a("CBUIManager.queueDisplayView", cVar);
        if (e()) {
            cVar.a(CBError.CBImpressionError.IMPRESSION_ALREADY_VISIBLE);
            return;
        }
        if (this.e != null) {
            this.c.a(cVar);
            return;
        }
        if (!g()) {
            cVar.a(CBError.CBImpressionError.NO_HOST_ACTIVITY);
            return;
        }
        Activity activityA = a();
        if (activityA == null) {
            CBLogging.b("CBUIManager", "Failed to display impression as the host activity reference has been lost!");
            cVar.a(CBError.CBImpressionError.NO_HOST_ACTIVITY);
            return;
        }
        if (this.f != null && this.f != cVar) {
            cVar.a(CBError.CBImpressionError.IMPRESSION_ALREADY_VISIBLE);
            return;
        }
        this.f = cVar;
        if (i.c != null) {
            if (cVar.n == 1 || cVar.n == 2) {
                i.c.willDisplayVideo(cVar.m);
            } else if (cVar.n == 0) {
                i.c.willDisplayInterstitial(cVar.m);
            }
        }
        if (i.d != null) {
            RunnableC0036c runnableC0036c = new RunnableC0036c(9);
            runnableC0036c.b = activityA;
            runnableC0036c.d = cVar;
            this.b.postDelayed(runnableC0036c, 1);
            return;
        }
        a(activityA, cVar);
    }

    public void a(Activity activity, com.chartboost.sdk.Model.c cVar) {
        boolean z = false;
        Intent intent = new Intent(activity, (Class<?>) CBImpressionActivity.class);
        boolean z2 = (activity.getWindow().getAttributes().flags & 1024) != 0;
        boolean z3 = (activity.getWindow().getAttributes().flags & 2048) != 0;
        if (z2 && !z3) {
            z = true;
        }
        safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "paramFullscreen", z);
        safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "isChartboost", true);
        try {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
            this.k = true;
        } catch (ActivityNotFoundException e) {
            CBLogging.b("CBUIManager", "Please add CBImpressionActivity in AndroidManifest.xml following README.md instructions.");
            this.f = null;
            cVar.a(CBError.CBImpressionError.ACTIVITY_MISSING_IN_MANIFEST);
        }
    }

    void b(j jVar) {
        aq.a("CBUIManager.onStop", jVar);
        if (!(jVar.get() instanceof CBImpressionActivity)) {
            a(jVar, false);
        }
        this.a.c();
    }

    void b(Activity activity) {
        aq.a("CBUIManager.onCreateCallback", activity);
        if (com.chartboost.sdk.b.b() && com.chartboost.sdk.b.a(activity)) {
            RunnableC0036c runnableC0036c = new RunnableC0036c(0);
            runnableC0036c.b = activity;
            h.b(runnableC0036c);
        }
    }

    void c(Activity activity) {
        aq.a("CBUIManager.onCreateImpl", activity);
        if (this.d != null && !this.d.a(activity) && g()) {
            b(this.d);
            a(this.d, false);
        }
        this.b.removeCallbacks(this.g);
        this.d = a(activity);
        aq.a("CBUIManager.assignHostActivityRef", this.d);
    }

    void d(Activity activity) {
        aq.a("CBUIManager.onStartCallback", activity);
        if (com.chartboost.sdk.b.b() && com.chartboost.sdk.b.a(activity)) {
            RunnableC0036c runnableC0036c = new RunnableC0036c(1);
            runnableC0036c.b = activity;
            h.b(runnableC0036c);
        }
    }

    void e(Activity activity) {
        aq.a("CBUIManager.onStartImpl", activity);
        i.m = activity.getApplicationContext();
        if (!(activity instanceof CBImpressionActivity)) {
            this.d = a(activity);
            aq.a("CBUIManager.assignHostActivityRef", this.d);
            a(this.d, true);
        } else {
            a((CBImpressionActivity) activity);
        }
        this.b.removeCallbacks(this.g);
        boolean z = i.d != null && i.d.doesWrapperUseCustomBackgroundingBehavior();
        if (activity != null) {
            if (z || l(activity)) {
                b(a(activity), true);
                if (activity instanceof CBImpressionActivity) {
                    this.k = false;
                }
                if (b(activity, this.f)) {
                    this.f = null;
                }
                com.chartboost.sdk.Model.c cVarD = d();
                if (cVarD != null) {
                    cVarD.s();
                }
            }
        }
    }

    void f(Activity activity) {
        aq.a("CBUIManager.onResumeCallback", activity);
        if (com.chartboost.sdk.b.b() && com.chartboost.sdk.b.a(activity)) {
            this.a.e();
            RunnableC0036c runnableC0036c = new RunnableC0036c(2);
            runnableC0036c.b = activity;
            h.b(runnableC0036c);
        }
    }

    void h() {
        aq.a("CBUIManager.onResumeImpl", (String) null);
        this.i.b(i.m);
        com.chartboost.sdk.Model.c cVarD = d();
        if (CBUtility.a(Chartboost.CBFramework.CBFrameworkUnity)) {
            this.a.b();
        }
        if (cVarD != null) {
            cVarD.r();
        }
    }

    void g(Activity activity) {
        aq.a("CBUIManager.onPauseCallback", activity);
        if (com.chartboost.sdk.b.b() && com.chartboost.sdk.b.a(activity)) {
            RunnableC0036c runnableC0036c = new RunnableC0036c(3);
            runnableC0036c.b = activity;
            h.b(runnableC0036c);
        }
    }

    void i() {
        aq.a("CBUIManager.onPauseImpl", (String) null);
        com.chartboost.sdk.Model.c cVarD = d();
        if (cVarD != null) {
            cVarD.t();
        }
        this.i.c(i.m);
    }

    void h(Activity activity) {
        aq.a("CBUIManager.onStopCallback", activity);
        if (com.chartboost.sdk.b.b() && com.chartboost.sdk.b.a(activity)) {
            RunnableC0036c runnableC0036c = new RunnableC0036c(4);
            runnableC0036c.b = activity;
            h.b(runnableC0036c);
        }
    }

    void i(Activity activity) {
        j jVarA = a(activity);
        aq.a("CBUIManager.onStopImpl", jVarA);
        com.chartboost.sdk.Model.c cVarD = d();
        if (cVarD != null && cVarD.p.b == 0) {
            d dVarC = c();
            if (c(jVarA) && dVarC != null) {
                dVarC.c(cVarD);
                this.f = cVarD;
                b(jVarA, false);
            }
            if (!(jVarA.get() instanceof CBImpressionActivity)) {
                a(jVarA, false);
            }
        }
    }

    boolean j() {
        aq.a("CBUIManager.onBackPressedCallback");
        if (!com.chartboost.sdk.b.b()) {
            return false;
        }
        if (this.d == null) {
            CBLogging.b("CBUIManager", "The Chartboost methods onCreate(), onStart(), onStop(), and onDestroy() must be called in the corresponding methods of your activity in order for Chartboost to function properly.");
            return false;
        }
        if (!this.k) {
            return false;
        }
        this.k = false;
        k();
        return true;
    }

    boolean k() {
        aq.a("CBUIManager.onBackPressedImpl");
        return m();
    }

    private boolean m() {
        aq.a("CBUIManager.closeImpressionImpl");
        com.chartboost.sdk.Model.c cVarD = d();
        if (cVarD != null && cVarD.l == 2) {
            if (cVarD.q()) {
                return true;
            }
            h.b(new RunnableC0036c(7));
            return true;
        }
        return false;
    }

    void j(Activity activity) {
        aq.a("CBUIManager.onDestroyCallback", activity);
        if (com.chartboost.sdk.b.b() && com.chartboost.sdk.b.a(activity)) {
            RunnableC0036c runnableC0036c = new RunnableC0036c(5);
            runnableC0036c.b = activity;
            h.b(runnableC0036c);
        }
    }

    void k(Activity activity) {
        aq.a("CBUIManager.onDestroyImpl", activity);
        b(a(activity), false);
        com.chartboost.sdk.Model.c cVarD = d();
        if (cVarD == null && activity == this.e && this.f != null) {
            cVarD = this.f;
        }
        d dVarC = c();
        if (dVarC != null && cVarD != null) {
            dVarC.d(cVarD);
        }
        this.f = null;
    }

    public void b(com.chartboost.sdk.Model.c cVar) {
        d dVarC;
        if (cVar.l == 2) {
            d dVarC2 = c();
            if (dVarC2 != null) {
                dVarC2.b(cVar);
            }
        } else if (cVar.p.b == 1 && cVar.l == 1 && (dVarC = c()) != null) {
            dVarC.d(cVar);
        }
        if (cVar.v()) {
            this.j.d(cVar.a.a(cVar.p.b), cVar.m, cVar.o());
        } else {
            this.j.e(cVar.a.a(cVar.p.b), cVar.m, cVar.o());
        }
    }

    boolean l() {
        com.chartboost.sdk.Model.c cVarD = d();
        if (cVarD == null) {
            return false;
        }
        cVarD.z = true;
        b(cVarD);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    boolean b(Activity activity, com.chartboost.sdk.Model.c cVar) {
        if (cVar != null) {
            switch (cVar.l) {
                case 1:
                case 3:
                    a(cVar);
                    break;
                case 2:
                    if (!cVar.g()) {
                        if (i.d != null && i.d.doesWrapperUseCustomBackgroundingBehavior() && !(activity instanceof CBImpressionActivity)) {
                            return false;
                        }
                        d dVarC = c();
                        if (dVarC != null) {
                            CBLogging.b("CBUIManager", "Error onActivityStart " + cVar.l);
                            dVarC.d(cVar);
                        }
                    }
                    break;
            }
        }
        return true;
    }

    /* JADX INFO: loaded from: classes4.dex */
    class b implements Runnable {
        private final int b;
        private final int c;
        private final int d;

        private com.chartboost.sdk.a a() {
            return i.c;
        }

        b() {
            com.chartboost.sdk.a aVarA = a();
            this.b = c.this.e == null ? -1 : c.this.e.hashCode();
            this.c = c.this.d == null ? -1 : c.this.d.hashCode();
            this.d = aVarA != null ? aVarA.hashCode() : -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            aq.a("ClearMemoryRunnable.run");
            com.chartboost.sdk.a aVarA = a();
            if (c.this.d != null && c.this.d.hashCode() == this.c) {
                c.this.d = null;
                aq.a("CBUIManager.clearHostActivityRef");
            }
            if (aVarA != null && aVarA.hashCode() == this.d) {
                i.c = null;
                aq.a("SdkSettings.clearDelegate");
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @TargetApi(14)
    private class a implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ c a;

        /* JADX WARN: Illegal instructions before constructor call */
        private a(c cVar) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(cVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* synthetic */ a(c cVar, AnonymousClass1 anonymousClass1) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;Lcom/chartboost/sdk/c$1;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(cVar, anonymousClass1, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;Lcom/chartboost/sdk/c$1;)V");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_c$a_onActivityCreated_201586b7343e4ee8f450000a0ab175e5(activity, savedInstanceState);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_c$a_onActivityDestroyed_9e92a3bd38b38216f59c307ceea026d0(activity);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_c$a_onActivityPaused_93378479a98c45526ff428f572309d8a(activity);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_c$a_onActivityResumed_49803466f80d375a61f082aaaa9335b8(activity);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_c$a_onActivitySaveInstanceState_397711b6b189c52fddb670df79b7e115(activity, outState);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_c$a_onActivityStarted_3b124d81991bb38a8c6004a64fa665be(activity);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/c$a;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_c$a_onActivityStopped_cd63735099be2f82ded8da9812fefc78(activity);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/c$a;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private a(c p1, AnonymousClass1 p2, StartTimeStats p3) {
            this(p1);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;Lcom/chartboost/sdk/c$1;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;Lcom/chartboost/sdk/c$1;)V")) {
                this(p1);
            }
        }

        private a(c p1, StartTimeStats p2) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/c$a;-><init>(Lcom/chartboost/sdk/c;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        public void safedk_c$a_onActivityCreated_201586b7343e4ee8f450000a0ab175e5(Activity p0, Bundle p1) {
            aq.a("CBUIManager.ActivityCallbackListener.onActivityCreated", p0);
            CBLogging.a("CBUIManager", "######## onActivityCreated callback called");
            if (!(p0 instanceof CBImpressionActivity)) {
                this.a.b(p0);
            }
        }

        public void safedk_c$a_onActivityStarted_3b124d81991bb38a8c6004a64fa665be(Activity p0) {
            aq.a("CBUIManager.ActivityCallbackListener.onActivityStarted", p0);
            if (!(p0 instanceof CBImpressionActivity)) {
                CBLogging.a("CBUIManager", "######## onActivityStarted callback called from developer side");
                this.a.d(p0);
            } else {
                CBLogging.a("CBUIManager", "######## onActivityStarted callback called from CBImpressionactivity");
                this.a.e(p0);
            }
        }

        public void safedk_c$a_onActivityResumed_49803466f80d375a61f082aaaa9335b8(Activity p0) {
            aq.a("CBUIManager.ActivityCallbackListener.onActivityResumed", p0);
            if (!(p0 instanceof CBImpressionActivity)) {
                CBLogging.a("CBUIManager", "######## onActivityResumed callback called from developer side");
                this.a.f(p0);
            } else {
                CBLogging.a("CBUIManager", "######## onActivityResumed callback called from CBImpressionactivity");
                this.a.a(p0);
                this.a.h();
            }
        }

        public void safedk_c$a_onActivityPaused_93378479a98c45526ff428f572309d8a(Activity p0) {
            aq.a("CBUIManager.ActivityCallbackListener.onActivityPaused", p0);
            if (!(p0 instanceof CBImpressionActivity)) {
                CBLogging.a("CBUIManager", "######## onActivityPaused callback called from developer side");
                this.a.g(p0);
            } else {
                CBLogging.a("CBUIManager", "######## onActivityPaused callback called from CBImpressionactivity");
                this.a.a(p0);
                this.a.i();
            }
        }

        public void safedk_c$a_onActivityStopped_cd63735099be2f82ded8da9812fefc78(Activity p0) {
            aq.a("CBUIManager.ActivityCallbackListener.onActivityStopped", p0);
            if (!(p0 instanceof CBImpressionActivity)) {
                CBLogging.a("CBUIManager", "######## onActivityStopped callback called from developer side");
                this.a.h(p0);
            } else {
                CBLogging.a("CBUIManager", "######## onActivityStopped callback called from CBImpressionactivity");
                this.a.i(p0);
            }
        }

        public void safedk_c$a_onActivitySaveInstanceState_397711b6b189c52fddb670df79b7e115(Activity p0, Bundle p1) {
        }

        public void safedk_c$a_onActivityDestroyed_9e92a3bd38b38216f59c307ceea026d0(Activity p0) {
            aq.a("CBUIManager.ActivityCallbackListener.onActivityDestroyed", p0);
            if (!(p0 instanceof CBImpressionActivity)) {
                CBLogging.a("CBUIManager", "######## onActivityDestroyed callback called from developer side");
                this.a.j(p0);
            } else {
                CBLogging.a("CBUIManager", "######## onActivityDestroyed callback called from CBImpressionactivity");
                this.a.k(p0);
            }
        }
    }

    /* JADX INFO: renamed from: com.chartboost.sdk.c$c, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes4.dex */
    public class RunnableC0036c implements Runnable {
        public final int a;
        Activity b = null;
        boolean c = false;
        public com.chartboost.sdk.Model.c d = null;

        public RunnableC0036c(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                switch (this.a) {
                    case 0:
                        c.this.c(this.b);
                        break;
                    case 1:
                        c.this.b.removeCallbacks(c.this.g);
                        if (c.this.d != null && !c.this.d.a(this.b) && c.this.g()) {
                            c.this.b(c.this.d);
                            c.this.a(c.this.d, false);
                        }
                        c.this.a(this.b, true);
                        c.this.d = c.this.a(this.b);
                        c.this.a.b();
                        c.this.a.a(this.b);
                        c.this.e(this.b);
                        break;
                    case 2:
                        if (c.this.a(c.this.a(this.b))) {
                            c.this.h();
                        } else if (CBUtility.a(Chartboost.CBFramework.CBFrameworkUnity)) {
                            c.this.a.b();
                        }
                        break;
                    case 3:
                        if (c.this.a(c.this.a(this.b))) {
                            c.this.i();
                        }
                        break;
                    case 4:
                        j jVarA = c.this.a(this.b);
                        if (c.this.a(jVarA)) {
                            c.this.b(jVarA);
                        }
                        break;
                    case 5:
                        if (c.this.d == null || c.this.d.a(this.b)) {
                            c.this.g = c.this.new b();
                            c.this.g.run();
                        }
                        c.this.k(this.b);
                        break;
                    case 6:
                        if (c.this.e != null) {
                            if (this.c) {
                                c.this.e.forwardTouchEvents(c.this.a());
                            } else {
                                c.this.e.forwardTouchEvents(null);
                            }
                        }
                        break;
                    case 7:
                        c.this.l();
                        break;
                    case 9:
                        c.this.a(this.b, this.d);
                        break;
                    case 10:
                        if (this.d.a()) {
                            this.d.u().b();
                        }
                        break;
                    case 11:
                        d dVarC = c.this.c();
                        if (this.d.l == 2 && dVarC != null) {
                            dVarC.b(this.d);
                            break;
                        }
                        break;
                    case 12:
                        this.d.n();
                        break;
                    case 13:
                        c.this.c.a(this.d, this.b);
                        break;
                    case 14:
                        c.this.c.d(this.d);
                        break;
                }
            } catch (Exception e) {
                com.chartboost.sdk.Tracking.a.a(RunnableC0036c.class, "run (" + this.a + ")", e);
            }
        }
    }
}
