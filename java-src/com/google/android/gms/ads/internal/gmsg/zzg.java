package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzarr;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class zzg implements zzv {
    static final zzv zzbmg = null;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/gmsg/zzg;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/gmsg/zzg;-><clinit>()V");
        safedk_zzg_clinit_a552b113a1707c785501082bc8a1a5a0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/gmsg/zzg;-><clinit>()V");
    }

    private zzg() {
    }

    static void safedk_zzg_clinit_a552b113a1707c785501082bc8a1a5a0() {
        zzbmg = new zzg();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map map) {
        zzf.zzc((zzarr) obj, map);
    }
}
