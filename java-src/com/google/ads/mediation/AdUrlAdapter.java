package com.google.ads.mediation;

import android.os.Bundle;
import android.support.annotation.Keep;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class AdUrlAdapter extends AbstractAdViewAdapter implements com.google.android.gms.ads.mediation.MediationBannerAdapter, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, MediationNativeAdapter {
    /* JADX WARN: Illegal instructions before constructor call */
    public AdUrlAdapter() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AdUrlAdapter;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AdUrlAdapter;-><init>()V");
    }

    private AdUrlAdapter(StartTimeStats p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AdUrlAdapter;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/ads/mediation/AdUrlAdapter;-><init>()V")) {
        }
    }

    @Override // com.google.ads.mediation.AbstractAdViewAdapter
    public final String getAdUnitId(Bundle bundle) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AdUrlAdapter;->getAdUnitId(Landroid/os/Bundle;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AdUrlAdapter;->getAdUnitId(Landroid/os/Bundle;)Ljava/lang/String;");
        String strSafedk_AdUrlAdapter_getAdUnitId_37a13d9e0580eb1f22129118bd546264 = safedk_AdUrlAdapter_getAdUnitId_37a13d9e0580eb1f22129118bd546264(bundle);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AdUrlAdapter;->getAdUnitId(Landroid/os/Bundle;)Ljava/lang/String;");
        return strSafedk_AdUrlAdapter_getAdUnitId_37a13d9e0580eb1f22129118bd546264;
    }

    public String safedk_AdUrlAdapter_getAdUnitId_37a13d9e0580eb1f22129118bd546264(Bundle p0) {
        return "adurl";
    }

    protected Bundle safedk_AdUrlAdapter_zza_f719d80f293bedd7923e77db0287856d(Bundle p0, Bundle p1) {
        if (p0 == null) {
            p0 = new Bundle();
        }
        p0.putBundle("sdk_less_server_data", p1);
        p0.putBoolean("_noRefresh", true);
        return p0;
    }

    @Override // com.google.ads.mediation.AbstractAdViewAdapter
    protected final Bundle zza(Bundle bundle, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AdUrlAdapter;->zza(Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AdUrlAdapter;->zza(Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;");
        Bundle bundleSafedk_AdUrlAdapter_zza_f719d80f293bedd7923e77db0287856d = safedk_AdUrlAdapter_zza_f719d80f293bedd7923e77db0287856d(bundle, bundle2);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AdUrlAdapter;->zza(Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;");
        return bundleSafedk_AdUrlAdapter_zza_f719d80f293bedd7923e77db0287856d;
    }
}
