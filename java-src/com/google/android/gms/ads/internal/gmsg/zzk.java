package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzarz;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class zzk implements zzv {
    static final zzv zzbmg = null;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/gmsg/zzk;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/gmsg/zzk;-><clinit>()V");
        safedk_zzk_clinit_e54306524cce5e7bfa3fb3c6631b3d9e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/gmsg/zzk;-><clinit>()V");
    }

    private zzk() {
    }

    static void safedk_zzk_clinit_e54306524cce5e7bfa3fb3c6631b3d9e() {
        zzbmg = new zzk();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map map) {
        zzf.zza((zzarz) obj, map);
    }
}
