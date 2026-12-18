package com.google.ads.mediation.customevent;

import android.app.Activity;
import android.view.View;
import com.google.ads.AdRequest;
import com.google.ads.AdSize;
import com.google.ads.mediation.MediationAdRequest;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationBannerListener;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationInterstitialListener;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;
import com.google.android.gms.ads.mediation.customevent.CustomEventExtras;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzane;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
public final class CustomEventAdapter implements MediationBannerAdapter<CustomEventExtras, CustomEventServerParameters>, MediationInterstitialAdapter<CustomEventExtras, CustomEventServerParameters> {
    private View zzhq;

    @VisibleForTesting
    private CustomEventBanner zzhr;

    @VisibleForTesting
    private CustomEventInterstitial zzhs;

    @VisibleForTesting
    static final class zza implements CustomEventBannerListener {
        private final CustomEventAdapter zzht;
        private final MediationBannerListener zzhu;

        public zza(CustomEventAdapter customEventAdapter, MediationBannerListener mediationBannerListener) {
            this.zzht = customEventAdapter;
            this.zzhu = mediationBannerListener;
        }

        @Override // com.google.ads.mediation.customevent.CustomEventBannerListener
        public final void onClick() {
            zzane.zzck("Custom event adapter called onFailedToReceiveAd.");
            this.zzhu.onClick(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onDismissScreen() {
            zzane.zzck("Custom event adapter called onFailedToReceiveAd.");
            this.zzhu.onDismissScreen(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onFailedToReceiveAd() {
            zzane.zzck("Custom event adapter called onFailedToReceiveAd.");
            this.zzhu.onFailedToReceiveAd(this.zzht, AdRequest.ErrorCode.NO_FILL);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onLeaveApplication() {
            zzane.zzck("Custom event adapter called onFailedToReceiveAd.");
            this.zzhu.onLeaveApplication(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onPresentScreen() {
            zzane.zzck("Custom event adapter called onFailedToReceiveAd.");
            this.zzhu.onPresentScreen(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventBannerListener
        public final void onReceivedAd(View view) {
            zzane.zzck("Custom event adapter called onReceivedAd.");
            CustomEventAdapter.zza(this.zzht, view);
            this.zzhu.onReceivedAd(this.zzht);
        }
    }

    @VisibleForTesting
    class zzb implements CustomEventInterstitialListener {
        private final CustomEventAdapter zzht;
        private final MediationInterstitialListener zzhv;

        public zzb(CustomEventAdapter customEventAdapter, MediationInterstitialListener mediationInterstitialListener) {
            this.zzht = customEventAdapter;
            this.zzhv = mediationInterstitialListener;
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onDismissScreen() {
            zzane.zzck("Custom event adapter called onDismissScreen.");
            this.zzhv.onDismissScreen(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onFailedToReceiveAd() {
            zzane.zzck("Custom event adapter called onFailedToReceiveAd.");
            this.zzhv.onFailedToReceiveAd(this.zzht, AdRequest.ErrorCode.NO_FILL);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onLeaveApplication() {
            zzane.zzck("Custom event adapter called onLeaveApplication.");
            this.zzhv.onLeaveApplication(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventListener
        public final void onPresentScreen() {
            zzane.zzck("Custom event adapter called onPresentScreen.");
            this.zzhv.onPresentScreen(this.zzht);
        }

        @Override // com.google.ads.mediation.customevent.CustomEventInterstitialListener
        public final void onReceivedAd() {
            zzane.zzck("Custom event adapter called onReceivedAd.");
            this.zzhv.onReceivedAd(CustomEventAdapter.this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomEventAdapter() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;-><init>()V");
    }

    private CustomEventAdapter(StartTimeStats p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/ads/mediation/customevent/CustomEventAdapter;-><init>()V")) {
        }
    }

    private void safedk_CustomEventAdapter_zza_06924cfa11134fdf4835c58801a9bfdb(View p0) {
        this.zzhq = p0;
    }

    static void safedk_CustomEventAdapter_zza_ff5d34b7e6babe869cf9ef77f39758cd(CustomEventAdapter p0, View p1) {
        p0.zza(p1);
    }

    private static <T> T safedk_CustomEventAdapter_zzi_8860b53dcc19edfa6a9d1f6a4d9754c2(String str) {
        try {
            return (T) Class.forName(str).newInstance();
        } catch (Throwable th) {
            String message = th.getMessage();
            zzane.zzdk(new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(message).length()).append("Could not instantiate custom event adapter: ").append(str).append(". ").append(message).toString());
            return null;
        }
    }

    private final void zza(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zza(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zza(Landroid/view/View;)V");
            safedk_CustomEventAdapter_zza_06924cfa11134fdf4835c58801a9bfdb(view);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zza(Landroid/view/View;)V");
        }
    }

    static /* synthetic */ void zza(CustomEventAdapter customEventAdapter, View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zza(Lcom/google/ads/mediation/customevent/CustomEventAdapter;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zza(Lcom/google/ads/mediation/customevent/CustomEventAdapter;Landroid/view/View;)V");
            safedk_CustomEventAdapter_zza_ff5d34b7e6babe869cf9ef77f39758cd(customEventAdapter, view);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zza(Lcom/google/ads/mediation/customevent/CustomEventAdapter;Landroid/view/View;)V");
        }
    }

    private static <T> T zzi(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zzi(Ljava/lang/String;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (T) DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zzi(Ljava/lang/String;)Ljava/lang/Object;");
        T t = (T) safedk_CustomEventAdapter_zzi_8860b53dcc19edfa6a9d1f6a4d9754c2(str);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->zzi(Ljava/lang/String;)Ljava/lang/Object;");
        return t;
    }

    @Override // com.google.ads.mediation.MediationAdapter
    public final void destroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->destroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->destroy()V");
            safedk_CustomEventAdapter_destroy_d4fbbe438d94cc28287e5f9cd70f80e8();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->destroy()V");
        }
    }

    @Override // com.google.ads.mediation.MediationAdapter
    public final Class<CustomEventExtras> getAdditionalParametersType() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getAdditionalParametersType()Ljava/lang/Class;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (Class) DexBridge.generateEmptyObject("Ljava/lang/Class;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getAdditionalParametersType()Ljava/lang/Class;");
        Class<CustomEventExtras> clsSafedk_CustomEventAdapter_getAdditionalParametersType_bf7c8e969180c051bb1e8f462173a9c3 = safedk_CustomEventAdapter_getAdditionalParametersType_bf7c8e969180c051bb1e8f462173a9c3();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getAdditionalParametersType()Ljava/lang/Class;");
        return clsSafedk_CustomEventAdapter_getAdditionalParametersType_bf7c8e969180c051bb1e8f462173a9c3;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter
    public final View getBannerView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getBannerView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getBannerView()Landroid/view/View;");
        View viewSafedk_CustomEventAdapter_getBannerView_d59f1119dc1f44f293f612ae7fcc0f6f = safedk_CustomEventAdapter_getBannerView_d59f1119dc1f44f293f612ae7fcc0f6f();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getBannerView()Landroid/view/View;");
        return viewSafedk_CustomEventAdapter_getBannerView_d59f1119dc1f44f293f612ae7fcc0f6f;
    }

    @Override // com.google.ads.mediation.MediationAdapter
    public final Class<CustomEventServerParameters> getServerParametersType() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getServerParametersType()Ljava/lang/Class;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (Class) DexBridge.generateEmptyObject("Ljava/lang/Class;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getServerParametersType()Ljava/lang/Class;");
        Class<CustomEventServerParameters> clsSafedk_CustomEventAdapter_getServerParametersType_1377531ec08de2074f3bb6a0ca67a713 = safedk_CustomEventAdapter_getServerParametersType_1377531ec08de2074f3bb6a0ca67a713();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->getServerParametersType()Ljava/lang/Class;");
        return clsSafedk_CustomEventAdapter_getServerParametersType_1377531ec08de2074f3bb6a0ca67a713;
    }

    @Override // com.google.ads.mediation.MediationBannerAdapter
    public final /* bridge */ /* synthetic */ void requestBannerAd(MediationBannerListener mediationBannerListener, Activity activity, MediationServerParameters mediationServerParameters, AdSize adSize, MediationAdRequest mediationAdRequest, NetworkExtras networkExtras) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestBannerAd(Lcom/google/ads/mediation/MediationBannerListener;Landroid/app/Activity;Lcom/google/ads/mediation/MediationServerParameters;Lcom/google/ads/AdSize;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/ads/mediation/NetworkExtras;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestBannerAd(Lcom/google/ads/mediation/MediationBannerListener;Landroid/app/Activity;Lcom/google/ads/mediation/MediationServerParameters;Lcom/google/ads/AdSize;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/ads/mediation/NetworkExtras;)V");
            safedk_CustomEventAdapter_requestBannerAd_d6cde573e423e0da4e92e935e15c6dae(mediationBannerListener, activity, mediationServerParameters, adSize, mediationAdRequest, networkExtras);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestBannerAd(Lcom/google/ads/mediation/MediationBannerListener;Landroid/app/Activity;Lcom/google/ads/mediation/MediationServerParameters;Lcom/google/ads/AdSize;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/ads/mediation/NetworkExtras;)V");
        }
    }

    public final void requestBannerAd(MediationBannerListener mediationBannerListener, Activity activity, CustomEventServerParameters customEventServerParameters, AdSize adSize, MediationAdRequest mediationAdRequest, CustomEventExtras customEventExtras) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestBannerAd(Lcom/google/ads/mediation/MediationBannerListener;Landroid/app/Activity;Lcom/google/ads/mediation/customevent/CustomEventServerParameters;Lcom/google/ads/AdSize;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/android/gms/ads/mediation/customevent/CustomEventExtras;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestBannerAd(Lcom/google/ads/mediation/MediationBannerListener;Landroid/app/Activity;Lcom/google/ads/mediation/customevent/CustomEventServerParameters;Lcom/google/ads/AdSize;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/android/gms/ads/mediation/customevent/CustomEventExtras;)V");
            safedk_CustomEventAdapter_requestBannerAd_b0f7122a9d9e9593a53c1b2031adcc7c(mediationBannerListener, activity, customEventServerParameters, adSize, mediationAdRequest, customEventExtras);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestBannerAd(Lcom/google/ads/mediation/MediationBannerListener;Landroid/app/Activity;Lcom/google/ads/mediation/customevent/CustomEventServerParameters;Lcom/google/ads/AdSize;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/android/gms/ads/mediation/customevent/CustomEventExtras;)V");
        }
    }

    @Override // com.google.ads.mediation.MediationInterstitialAdapter
    public final /* bridge */ /* synthetic */ void requestInterstitialAd(MediationInterstitialListener mediationInterstitialListener, Activity activity, MediationServerParameters mediationServerParameters, MediationAdRequest mediationAdRequest, NetworkExtras networkExtras) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestInterstitialAd(Lcom/google/ads/mediation/MediationInterstitialListener;Landroid/app/Activity;Lcom/google/ads/mediation/MediationServerParameters;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/ads/mediation/NetworkExtras;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestInterstitialAd(Lcom/google/ads/mediation/MediationInterstitialListener;Landroid/app/Activity;Lcom/google/ads/mediation/MediationServerParameters;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/ads/mediation/NetworkExtras;)V");
            safedk_CustomEventAdapter_requestInterstitialAd_3a40c17bc37b654a10eea9249f925abd(mediationInterstitialListener, activity, mediationServerParameters, mediationAdRequest, networkExtras);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestInterstitialAd(Lcom/google/ads/mediation/MediationInterstitialListener;Landroid/app/Activity;Lcom/google/ads/mediation/MediationServerParameters;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/ads/mediation/NetworkExtras;)V");
        }
    }

    public final void requestInterstitialAd(MediationInterstitialListener mediationInterstitialListener, Activity activity, CustomEventServerParameters customEventServerParameters, MediationAdRequest mediationAdRequest, CustomEventExtras customEventExtras) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestInterstitialAd(Lcom/google/ads/mediation/MediationInterstitialListener;Landroid/app/Activity;Lcom/google/ads/mediation/customevent/CustomEventServerParameters;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/android/gms/ads/mediation/customevent/CustomEventExtras;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestInterstitialAd(Lcom/google/ads/mediation/MediationInterstitialListener;Landroid/app/Activity;Lcom/google/ads/mediation/customevent/CustomEventServerParameters;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/android/gms/ads/mediation/customevent/CustomEventExtras;)V");
            safedk_CustomEventAdapter_requestInterstitialAd_fb0484525af359c93e0a9a21b544d7b0(mediationInterstitialListener, activity, customEventServerParameters, mediationAdRequest, customEventExtras);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->requestInterstitialAd(Lcom/google/ads/mediation/MediationInterstitialListener;Landroid/app/Activity;Lcom/google/ads/mediation/customevent/CustomEventServerParameters;Lcom/google/ads/mediation/MediationAdRequest;Lcom/google/android/gms/ads/mediation/customevent/CustomEventExtras;)V");
        }
    }

    public void safedk_CustomEventAdapter_destroy_d4fbbe438d94cc28287e5f9cd70f80e8() {
        if (this.zzhr != null) {
            this.zzhr.destroy();
        }
        if (this.zzhs != null) {
            this.zzhs.destroy();
        }
    }

    public Class<CustomEventExtras> safedk_CustomEventAdapter_getAdditionalParametersType_bf7c8e969180c051bb1e8f462173a9c3() {
        return CustomEventExtras.class;
    }

    public View safedk_CustomEventAdapter_getBannerView_d59f1119dc1f44f293f612ae7fcc0f6f() {
        return this.zzhq;
    }

    public Class<CustomEventServerParameters> safedk_CustomEventAdapter_getServerParametersType_1377531ec08de2074f3bb6a0ca67a713() {
        return CustomEventServerParameters.class;
    }

    public void safedk_CustomEventAdapter_requestBannerAd_b0f7122a9d9e9593a53c1b2031adcc7c(MediationBannerListener p0, Activity p1, CustomEventServerParameters p2, AdSize p3, MediationAdRequest p4, CustomEventExtras p5) {
        this.zzhr = (CustomEventBanner) zzi(p2.className);
        if (this.zzhr == null) {
            p0.onFailedToReceiveAd(this, AdRequest.ErrorCode.INTERNAL_ERROR);
        } else {
            this.zzhr.requestBannerAd(new zza(this, p0), p1, p2.label, p2.parameter, p3, p4, p5 == null ? null : p5.getExtra(p2.label));
        }
    }

    public void safedk_CustomEventAdapter_requestBannerAd_d6cde573e423e0da4e92e935e15c6dae(MediationBannerListener p0, Activity p1, MediationServerParameters p2, AdSize p3, MediationAdRequest p4, NetworkExtras p5) {
        requestBannerAd(p0, p1, (CustomEventServerParameters) p2, p3, p4, (CustomEventExtras) p5);
    }

    public void safedk_CustomEventAdapter_requestInterstitialAd_3a40c17bc37b654a10eea9249f925abd(MediationInterstitialListener p0, Activity p1, MediationServerParameters p2, MediationAdRequest p3, NetworkExtras p4) {
        requestInterstitialAd(p0, p1, (CustomEventServerParameters) p2, p3, (CustomEventExtras) p4);
    }

    public void safedk_CustomEventAdapter_requestInterstitialAd_fb0484525af359c93e0a9a21b544d7b0(MediationInterstitialListener p0, Activity p1, CustomEventServerParameters p2, MediationAdRequest p3, CustomEventExtras p4) {
        this.zzhs = (CustomEventInterstitial) zzi(p2.className);
        if (this.zzhs == null) {
            p0.onFailedToReceiveAd(this, AdRequest.ErrorCode.INTERNAL_ERROR);
        } else {
            this.zzhs.requestInterstitialAd(new zzb(this, p0), p1, p2.label, p2.parameter, p3, p4 == null ? null : p4.getExtra(p2.label));
        }
    }

    public void safedk_CustomEventAdapter_showInterstitial_96e5c9602c7d4e93f877e414b8f0dfdb() {
        this.zzhs.showInterstitial();
    }

    @Override // com.google.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/customevent/CustomEventAdapter;->showInterstitial()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/customevent/CustomEventAdapter;->showInterstitial()V");
            safedk_CustomEventAdapter_showInterstitial_96e5c9602c7d4e93f877e414b8f0dfdb();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/customevent/CustomEventAdapter;->showInterstitial()V");
        }
    }
}
