package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzarr;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class zzj implements zzv {
    static final zzv zzbmg = null;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/gmsg/zzj;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/gmsg/zzj;-><clinit>()V");
        safedk_zzj_clinit_992b4be5cf4671738f575d011cb49c0b();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/gmsg/zzj;-><clinit>()V");
    }

    private zzj() {
    }

    static void safedk_zzj_clinit_992b4be5cf4671738f575d011cb49c0b() {
        zzbmg = new zzj();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map map) {
        zzf.zza((zzarr) obj, map);
    }
}
