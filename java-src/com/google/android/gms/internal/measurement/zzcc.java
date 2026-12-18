package com.google.android.gms.internal.measurement;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.PersistableBundle;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcc extends zzau {
    private boolean zzyr;
    private boolean zzys;
    private final AlarmManager zzyt;
    private Integer zzyu;

    protected zzcc(zzaw zzawVar) {
        super(zzawVar);
        this.zzyt = (AlarmManager) getContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        ActivityInfo receiverInfo;
        try {
            cancel();
            if (zzbx.zzea() > 0 && (receiverInfo = getContext().getPackageManager().getReceiverInfo(new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsReceiver"), 2)) != null && receiverInfo.enabled) {
                zzq("Receiver registered for local dispatch.");
                this.zzyr = true;
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
    }

    public final boolean zzem() {
        return this.zzyr;
    }

    public final boolean zzej() {
        return this.zzys;
    }

    public final void zzen() {
        zzcl();
        Preconditions.checkState(this.zzyr, "Receiver not registered");
        long jZzea = zzbx.zzea();
        if (jZzea > 0) {
            cancel();
            long jElapsedRealtime = zzbx().elapsedRealtime() + jZzea;
            this.zzys = true;
            zzcf.zzaam.get().booleanValue();
            if (Build.VERSION.SDK_INT >= 24) {
                zzq("Scheduling upload with JobScheduler");
                ComponentName componentName = new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsJobService");
                JobScheduler jobScheduler = (JobScheduler) getContext().getSystemService("jobscheduler");
                JobInfo.Builder builder = new JobInfo.Builder(getJobId(), componentName);
                builder.setMinimumLatency(jZzea);
                builder.setOverrideDeadline(jZzea << 1);
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                builder.setExtras(persistableBundle);
                JobInfo jobInfoBuild = builder.build();
                zza("Scheduling job. JobID", Integer.valueOf(getJobId()));
                jobScheduler.schedule(jobInfoBuild);
                return;
            }
            zzq("Scheduling upload with AlarmManager");
            this.zzyt.setInexactRepeating(2, jElapsedRealtime, jZzea, zzeo());
        }
    }

    private final PendingIntent zzeo() {
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsReceiver"));
        return PendingIntent.getBroadcast(getContext(), 0, intent, 0);
    }

    public final void cancel() {
        this.zzys = false;
        this.zzyt.cancel(zzeo());
        if (Build.VERSION.SDK_INT >= 24) {
            JobScheduler jobScheduler = (JobScheduler) getContext().getSystemService("jobscheduler");
            zza("Cancelling job. JobID", Integer.valueOf(getJobId()));
            jobScheduler.cancel(getJobId());
        }
    }

    private final int getJobId() {
        if (this.zzyu == null) {
            String strValueOf = String.valueOf(getContext().getPackageName());
            this.zzyu = Integer.valueOf((strValueOf.length() != 0 ? "analytics".concat(strValueOf) : new String("analytics")).hashCode());
        }
        return this.zzyu.intValue();
    }
}
