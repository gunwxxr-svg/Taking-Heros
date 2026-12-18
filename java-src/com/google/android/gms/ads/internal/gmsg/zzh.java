package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzarr;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class zzh implements zzv {
    static final zzv zzbmg = null;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/gmsg/zzh;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/gmsg/zzh;-><clinit>()V");
        safedk_zzh_clinit_13aaaeb50db72ae76416539370df0de5();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/gmsg/zzh;-><clinit>()V");
    }

    private zzh() {
    }

    static void safedk_zzh_clinit_13aaaeb50db72ae76416539370df0de5() {
        zzbmg = new zzh();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map map) {
        zzf.zzb((zzarr) obj, map);
    }
}
