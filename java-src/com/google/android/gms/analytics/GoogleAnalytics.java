package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.RequiresPermission;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzaw;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzco;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzdh;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class GoogleAnalytics extends com.google.android.gms.analytics.zza {
    private static List<Runnable> zzrl;
    private boolean zzrm;
    private Set<zza> zzrn;
    private boolean zzro;
    private boolean zzrp;
    private volatile boolean zzrq;
    private boolean zzrr;

    /* JADX INFO: loaded from: classes2.dex */
    interface zza {
        void zzc(Activity activity);

        void zzd(Activity activity);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @TargetApi(14)
    class zzb implements Application.ActivityLifecycleCallbacks {
        private final /* synthetic */ GoogleAnalytics zzrs;

        /* JADX WARN: Illegal instructions before constructor call */
        zzb(GoogleAnalytics googleAnalytics) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;-><init>(Lcom/google/android/gms/analytics/GoogleAnalytics;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(googleAnalytics, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;-><init>(Lcom/google/android/gms/analytics/GoogleAnalytics;)V");
        }

        private zzb(GoogleAnalytics p1, StartTimeStats p2) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;-><init>(Lcom/google/android/gms/analytics/GoogleAnalytics;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.analytics|Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;-><init>(Lcom/google/android/gms/analytics/GoogleAnalytics;)V")) {
                this.zzrs = p1;
            } else {
                this.zzrs = p1;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_GoogleAnalytics$zzb_onActivityCreated_ef31ae2a7ebabd20d41cd8252582cda0(activity, bundle);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_GoogleAnalytics$zzb_onActivityDestroyed_8670f4f8fc73277954d0013ace514524(activity);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_GoogleAnalytics$zzb_onActivityPaused_bf1172c633d72592bbe34c96be7f77cc(activity);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_GoogleAnalytics$zzb_onActivityResumed_b9134ebd6d0ed351de86d7f04f6ca103(activity);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_GoogleAnalytics$zzb_onActivitySaveInstanceState_102135ada5fab345cf9dda0e0f682ab8(activity, bundle);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_GoogleAnalytics$zzb_onActivityStarted_be7ae23986dd1452174fc4b282ad496d(activity);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_GoogleAnalytics$zzb_onActivityStopped_21126caa302c34805d4d25174373ad6d(activity);
                startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics$zzb;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        public void safedk_GoogleAnalytics$zzb_onActivityStarted_be7ae23986dd1452174fc4b282ad496d(Activity p0) {
            this.zzrs.zza(p0);
        }

        public void safedk_GoogleAnalytics$zzb_onActivityStopped_21126caa302c34805d4d25174373ad6d(Activity p0) {
            this.zzrs.zzb(p0);
        }

        public void safedk_GoogleAnalytics$zzb_onActivityCreated_ef31ae2a7ebabd20d41cd8252582cda0(Activity p0, Bundle p1) {
        }

        public void safedk_GoogleAnalytics$zzb_onActivityDestroyed_8670f4f8fc73277954d0013ace514524(Activity p0) {
        }

        public void safedk_GoogleAnalytics$zzb_onActivityPaused_bf1172c633d72592bbe34c96be7f77cc(Activity p0) {
        }

        public void safedk_GoogleAnalytics$zzb_onActivityResumed_b9134ebd6d0ed351de86d7f04f6ca103(Activity p0) {
        }

        public void safedk_GoogleAnalytics$zzb_onActivitySaveInstanceState_102135ada5fab345cf9dda0e0f682ab8(Activity p0, Bundle p1) {
        }
    }

    static {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/GoogleAnalytics;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;-><clinit>()V");
        safedk_GoogleAnalytics_clinit_fd66911b982e9bfb60a756a2c5d6d4ba();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;-><clinit>()V");
    }

    public final void zzq() {
        zzdh zzdhVarZzce = zzl().zzce();
        zzdhVarZzce.zzfr();
        if (zzdhVarZzce.zzfs()) {
            setDryRun(zzdhVarZzce.zzft());
        }
        zzdhVarZzce.zzfr();
        this.zzrm = true;
    }

    public final boolean isInitialized() {
        return this.zzrm;
    }

    @VisibleForTesting
    public GoogleAnalytics(zzaw zzawVar) {
        super(zzawVar);
        this.zzrn = new HashSet();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public static GoogleAnalytics getInstance(Context context) {
        return zzaw.zzc(context).zzco();
    }

    public static void zzr() {
        synchronized (GoogleAnalytics.class) {
            if (zzrl != null) {
                Iterator<Runnable> it = zzrl.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                zzrl = null;
            }
        }
    }

    public final void setDryRun(boolean z) {
        this.zzrp = z;
    }

    public final boolean isDryRunEnabled() {
        return this.zzrp;
    }

    @TargetApi(14)
    public final void enableAutoActivityReports(Application application) {
        if (!this.zzro) {
            zzb zzbVar = new zzb(this);
            if (zzbVar != null) {
                application.registerActivityLifecycleCallbacks(zzbVar);
            }
            this.zzro = true;
        }
    }

    public final void reportActivityStart(Activity activity) {
        if (!this.zzro) {
            zza(activity);
        }
    }

    @VisibleForTesting
    final void zza(Activity activity) {
        Iterator<zza> it = this.zzrn.iterator();
        while (it.hasNext()) {
            it.next().zzc(activity);
        }
    }

    public final void reportActivityStop(Activity activity) {
        if (!this.zzro) {
            zzb(activity);
        }
    }

    @VisibleForTesting
    final void zzb(Activity activity) {
        Iterator<zza> it = this.zzrn.iterator();
        while (it.hasNext()) {
            it.next().zzd(activity);
        }
    }

    public final Tracker newTracker(String str) {
        Tracker tracker;
        synchronized (this) {
            tracker = new Tracker(zzl(), str, null);
            tracker.zzq();
        }
        return tracker;
    }

    public final Tracker newTracker(int i) {
        Tracker tracker;
        zzdf zzdfVarZzq;
        synchronized (this) {
            tracker = new Tracker(zzl(), null, null);
            if (i > 0 && (zzdfVarZzq = new zzdd(zzl()).zzq(i)) != null) {
                tracker.zza(zzdfVarZzq);
            }
            tracker.zzq();
        }
        return tracker;
    }

    final void zza(zza zzaVar) {
        this.zzrn.add(zzaVar);
        Context context = zzl().getContext();
        if (context instanceof Application) {
            enableAutoActivityReports((Application) context);
        }
    }

    final void zzb(zza zzaVar) {
        this.zzrn.remove(zzaVar);
    }

    public final void setAppOptOut(boolean z) {
        this.zzrq = z;
        if (this.zzrq) {
            zzl().zzcc().zzbr();
        }
    }

    public final boolean getAppOptOut() {
        return this.zzrq;
    }

    @Deprecated
    public final Logger getLogger() {
        return zzco.getLogger();
    }

    @Deprecated
    public final void setLogger(Logger logger) {
        zzco.setLogger(logger);
        if (!this.zzrr) {
            String str = zzcf.zzyx.get();
            String str2 = zzcf.zzyx.get();
            Log.i(str, new StringBuilder(String.valueOf(str2).length() + 112).append("GoogleAnalytics.setLogger() is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag.").append(str2).append(" DEBUG").toString());
            this.zzrr = true;
        }
    }

    public final void setLocalDispatchPeriod(int i) {
        zzl().zzcc().setLocalDispatchPeriod(i);
    }

    public final void dispatchLocalHits() {
        zzl().zzcc().zzbs();
    }

    static void safedk_GoogleAnalytics_clinit_fd66911b982e9bfb60a756a2c5d6d4ba() {
        zzrl = new ArrayList();
    }
}
