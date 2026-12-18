package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdb;
import com.google.android.gms.stats.WakeLock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcx<T extends Context & zzdb> {
    private static Boolean zzabz;
    private final Handler handler;
    private final T zzaby;

    public zzcx(T t) {
        Preconditions.checkNotNull(t);
        this.zzaby = t;
        this.handler = new zzdx();
    }

    public static boolean zze(Context context) {
        Preconditions.checkNotNull(context);
        if (zzabz != null) {
            return zzabz.booleanValue();
        }
        boolean zZzc = zzdg.zzc(context, "com.google.android.gms.analytics.AnalyticsService");
        zzabz = Boolean.valueOf(zZzc);
        return zZzc;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onCreate() {
        zzaw.zzc(this.zzaby).zzby().zzq("Local AnalyticsService is starting up");
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onDestroy() {
        zzaw.zzc(this.zzaby).zzby().zzq("Local AnalyticsService is shutting down");
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final int onStartCommand(Intent intent, int i, final int i2) {
        try {
            synchronized (zzcw.lock) {
                WakeLock wakeLock = zzcw.zzabx;
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
            }
        } catch (SecurityException e) {
        }
        final zzcp zzcpVarZzby = zzaw.zzc(this.zzaby).zzby();
        if (intent == null) {
            zzcpVarZzby.zzt("AnalyticsService started with null intent");
        } else {
            String action = intent.getAction();
            zzcpVarZzby.zza("Local AnalyticsService called. startId, action", Integer.valueOf(i2), action);
            if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(action)) {
                zzb(new Runnable(this, i2, zzcpVarZzby) { // from class: com.google.android.gms.internal.measurement.zzcy
                    private final zzcx zzaca;
                    private final int zzacb;
                    private final zzcp zzacc;

                    {
                        this.zzaca = this;
                        this.zzacb = i2;
                        this.zzacc = zzcpVarZzby;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zzaca.zza(this.zzacb, this.zzacc);
                    }
                });
            }
        }
        return 2;
    }

    private final void zzb(Runnable runnable) {
        zzaw.zzc(this.zzaby).zzcc().zza(new zzda(this, runnable));
    }

    @TargetApi(24)
    public final boolean onStartJob(final JobParameters jobParameters) {
        final zzcp zzcpVarZzby = zzaw.zzc(this.zzaby).zzby();
        String string = jobParameters.getExtras().getString("action");
        zzcpVarZzby.zza("Local AnalyticsJobService called. action", string);
        if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(string)) {
            zzb(new Runnable(this, zzcpVarZzby, jobParameters) { // from class: com.google.android.gms.internal.measurement.zzcz
                private final zzcx zzaca;
                private final zzcp zzacd;
                private final JobParameters zzace;

                {
                    this.zzaca = this;
                    this.zzacd = zzcpVarZzby;
                    this.zzace = jobParameters;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zzaca.zza(this.zzacd, this.zzace);
                }
            });
            return true;
        }
        return true;
    }

    final /* synthetic */ void zza(zzcp zzcpVar, JobParameters jobParameters) {
        zzcpVar.zzq("AnalyticsJobService processed last dispatch request");
        this.zzaby.zza(jobParameters, false);
    }

    final /* synthetic */ void zza(int i, zzcp zzcpVar) {
        if (this.zzaby.callServiceStopSelfResult(i)) {
            zzcpVar.zzq("Local AnalyticsService processed last dispatch request");
        }
    }
}
