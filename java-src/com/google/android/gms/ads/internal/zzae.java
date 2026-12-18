package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzanj;
import com.google.android.gms.internal.ads.zzano;
import com.google.android.gms.internal.ads.zzanz;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzae implements zzanj {
    static final zzanj zzxn = null;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzae;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzae;-><clinit>()V");
        safedk_zzae_clinit_dfd3c87e3c3a98f04a1ae9936ed271b0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzae;-><clinit>()V");
    }

    private zzae() {
    }

    static void safedk_zzae_clinit_dfd3c87e3c3a98f04a1ae9936ed271b0() {
        zzxn = new zzae();
    }

    @Override // com.google.android.gms.internal.ads.zzanj
    public final zzanz zzc(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optBoolean("isSuccessful", false)) {
            zzbv.zzeo().zzqh().zzcs(jSONObject.getString("appSettingsJson"));
        }
        return zzano.zzi(null);
    }
}
