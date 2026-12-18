package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.RequiresPermission;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzaw;
import com.google.android.gms.internal.measurement.zzbx;
import com.google.android.gms.internal.measurement.zzcp;
import com.google.android.gms.internal.measurement.zzdg;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public class CampaignTrackingReceiver extends BroadcastReceiver {
    private static Boolean zzre;

    /* JADX WARN: Illegal instructions before constructor call */
    public CampaignTrackingReceiver() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/CampaignTrackingReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/CampaignTrackingReceiver;-><init>()V");
    }

    private CampaignTrackingReceiver(StartTimeStats p1) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/CampaignTrackingReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.analytics|Lcom/google/android/gms/analytics/CampaignTrackingReceiver;-><init>()V")) {
        }
    }

    @Override // android.content.BroadcastReceiver
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onReceive(Context context, Intent intent) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/CampaignTrackingReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/CampaignTrackingReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_CampaignTrackingReceiver_onReceive_08d8c66baaf578baccd8f25299e3898d(context, intent);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/CampaignTrackingReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    public static boolean zza(Context context) {
        Preconditions.checkNotNull(context);
        if (zzre != null) {
            return zzre.booleanValue();
        }
        boolean zZza = zzdg.zza(context, "com.google.android.gms.analytics.CampaignTrackingReceiver", true);
        zzre = Boolean.valueOf(zZza);
        return zZza;
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void safedk_CampaignTrackingReceiver_onReceive_08d8c66baaf578baccd8f25299e3898d(Context p0, Intent p1) {
        zzaw zzawVarZzc = zzaw.zzc(p0);
        zzcp zzcpVarZzby = zzawVarZzc.zzby();
        if (p1 == null) {
            zzcpVarZzby.zzt("CampaignTrackingReceiver received null intent");
            return;
        }
        String stringExtra = p1.getStringExtra(TapjoyConstants.TJC_REFERRER);
        String action = p1.getAction();
        zzcpVarZzby.zza("CampaignTrackingReceiver received", action);
        if (!"com.android.vending.INSTALL_REFERRER".equals(action) || TextUtils.isEmpty(stringExtra)) {
            zzcpVarZzby.zzt("CampaignTrackingReceiver received unexpected intent without referrer extra");
            return;
        }
        zza(p0, stringExtra);
        int iZzdy = zzbx.zzdy();
        if (stringExtra.length() > iZzdy) {
            zzcpVarZzby.zzc("Campaign data exceed the maximum supported size and will be clipped. size, limit", Integer.valueOf(stringExtra.length()), Integer.valueOf(iZzdy));
            stringExtra = stringExtra.substring(0, iZzdy);
        }
        zzawVarZzc.zzcc().zza(stringExtra, (Runnable) new zzc(this, goAsync()));
    }

    protected void zza(Context context, String str) {
    }
}
