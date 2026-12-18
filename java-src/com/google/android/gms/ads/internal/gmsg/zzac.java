package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.internal.ads.zzaab;
import com.google.android.gms.internal.ads.zzaad;
import com.google.android.gms.internal.ads.zzaae;
import com.google.android.gms.internal.ads.zzaam;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zzzy;
import com.my.target.ab;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@zzadh
public final class zzac implements zzv<zzaqw> {
    private static final Map<String, Integer> zzbmz = null;
    private final com.google.android.gms.ads.internal.zzx zzbmw;
    private final zzaab zzbmx;
    private final zzaam zzbmy;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/gmsg/zzac;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/gmsg/zzac;-><clinit>()V");
        safedk_zzac_clinit_306ba4fa3821b800cada61882fa8722c();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/gmsg/zzac;-><clinit>()V");
    }

    public zzac(com.google.android.gms.ads.internal.zzx zzxVar, zzaab zzaabVar, zzaam zzaamVar) {
        this.zzbmw = zzxVar;
        this.zzbmx = zzaabVar;
        this.zzbmy = zzaamVar;
    }

    static void safedk_zzac_clinit_306ba4fa3821b800cada61882fa8722c() {
        zzbmz = CollectionUtils.mapOfKeyValueArrays(new String[]{ab.br, ab.bv, "storePicture", ab.bx, ab.bu, "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        int iIntValue = zzbmz.get((String) map.get(i.N)).intValue();
        if (iIntValue != 5 && iIntValue != 7 && this.zzbmw != null && !this.zzbmw.zzcy()) {
            this.zzbmw.zzs(null);
        }
        switch (iIntValue) {
            case 1:
                this.zzbmx.zzk(map);
                break;
            case 2:
            default:
                zzakb.zzdj("Unknown MRAID command called.");
                break;
            case 3:
                new zzaae(zzaqwVar2, map).execute();
                break;
            case 4:
                new zzzy(zzaqwVar2, map).execute();
                break;
            case 5:
                new zzaad(zzaqwVar2, map).execute();
                break;
            case 6:
                this.zzbmx.zzm(true);
                break;
            case 7:
                if (((Boolean) zzkb.zzik().zzd(zznk.zzawg)).booleanValue()) {
                    this.zzbmy.zzcz();
                }
                break;
        }
    }
}
