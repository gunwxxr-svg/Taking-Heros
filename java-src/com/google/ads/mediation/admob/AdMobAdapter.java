package com.google.ads.mediation.admob;

import android.os.Bundle;
import android.support.annotation.Keep;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public final class AdMobAdapter extends AbstractAdViewAdapter {
    public static final String NEW_BUNDLE = "_newBundle";

    /* JADX WARN: Illegal instructions before constructor call */
    public AdMobAdapter() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/admob/AdMobAdapter;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/admob/AdMobAdapter;-><init>()V");
    }

    private AdMobAdapter(StartTimeStats p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/admob/AdMobAdapter;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/ads/mediation/admob/AdMobAdapter;-><init>()V")) {
        }
    }

    protected Bundle safedk_AdMobAdapter_zza_563018696ac15c4adca7938cac581774(Bundle p0, Bundle p1) {
        if (p0 == null) {
            p0 = new Bundle();
        }
        if (p0.getBoolean(NEW_BUNDLE)) {
            p0 = new Bundle(p0);
        }
        p0.putInt("gw", 1);
        p0.putString("mad_hac", p1.getString("mad_hac"));
        if (!TextUtils.isEmpty(p1.getString("adJson"))) {
            p0.putString("_ad", p1.getString("adJson"));
        }
        p0.putBoolean("_noRefresh", true);
        return p0;
    }

    @Override // com.google.ads.mediation.AbstractAdViewAdapter
    protected final Bundle zza(Bundle bundle, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/admob/AdMobAdapter;->zza(Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/admob/AdMobAdapter;->zza(Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;");
        Bundle bundleSafedk_AdMobAdapter_zza_563018696ac15c4adca7938cac581774 = safedk_AdMobAdapter_zza_563018696ac15c4adca7938cac581774(bundle, bundle2);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/admob/AdMobAdapter;->zza(Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;");
        return bundleSafedk_AdMobAdapter_zza_563018696ac15c4adca7938cac581774;
    }
}
