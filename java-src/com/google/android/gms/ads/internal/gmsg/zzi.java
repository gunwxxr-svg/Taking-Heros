package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzue;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class zzi implements zzv {
    static final zzv zzbmg = null;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/gmsg/zzi;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/gmsg/zzi;-><clinit>()V");
        safedk_zzi_clinit_dbfdf28c6f229adbc301142b714e20eb();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/gmsg/zzi;-><clinit>()V");
    }

    private zzi() {
    }

    static void safedk_zzi_clinit_dbfdf28c6f229adbc301142b714e20eb() {
        zzbmg = new zzi();
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, Map map) {
        zzf.zza((zzue) obj, map);
    }
}
