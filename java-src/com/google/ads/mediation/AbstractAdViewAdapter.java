package com.google.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.NativeAdView;
import com.google.android.gms.ads.formats.NativeAdViewHolder;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAdView;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.NativeAppInstallAdMapper;
import com.google.android.gms.ads.mediation.NativeContentAdMapper;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdListener;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzatm;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzlo;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@zzadh
public abstract class AbstractAdViewAdapter implements com.google.android.gms.ads.mediation.MediationBannerAdapter, MediationNativeAdapter, OnImmersiveModeUpdatedListener, com.google.android.gms.ads.mediation.zza, MediationRewardedVideoAdAdapter, zzatm {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private AdView zzgw;
    private InterstitialAd zzgx;
    private AdLoader zzgy;
    private Context zzgz;
    private InterstitialAd zzha;
    private MediationRewardedVideoAdListener zzhb;

    @VisibleForTesting
    private final RewardedVideoAdListener zzhc;

    /* JADX INFO: loaded from: classes4.dex */
    static class zza extends NativeAppInstallAdMapper {
        private final NativeAppInstallAd zzhe;

        public zza(NativeAppInstallAd nativeAppInstallAd) {
            this.zzhe = nativeAppInstallAd;
            setHeadline(nativeAppInstallAd.getHeadline().toString());
            setImages(nativeAppInstallAd.getImages());
            setBody(nativeAppInstallAd.getBody().toString());
            setIcon(nativeAppInstallAd.getIcon());
            setCallToAction(nativeAppInstallAd.getCallToAction().toString());
            if (nativeAppInstallAd.getStarRating() != null) {
                setStarRating(nativeAppInstallAd.getStarRating().doubleValue());
            }
            if (nativeAppInstallAd.getStore() != null) {
                setStore(nativeAppInstallAd.getStore().toString());
            }
            if (nativeAppInstallAd.getPrice() != null) {
                setPrice(nativeAppInstallAd.getPrice().toString());
            }
            setOverrideImpressionRecording(true);
            setOverrideClickHandling(true);
            zza(nativeAppInstallAd.getVideoController());
        }

        @Override // com.google.android.gms.ads.mediation.NativeAdMapper
        public final void trackView(View view) {
            if (view instanceof NativeAdView) {
                ((NativeAdView) view).setNativeAd(this.zzhe);
            }
            NativeAdViewHolder nativeAdViewHolder = NativeAdViewHolder.zzvk.get(view);
            if (nativeAdViewHolder != null) {
                nativeAdViewHolder.setNativeAd(this.zzhe);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class zzb extends NativeContentAdMapper {
        private final NativeContentAd zzhf;

        public zzb(NativeContentAd nativeContentAd) {
            this.zzhf = nativeContentAd;
            setHeadline(nativeContentAd.getHeadline().toString());
            setImages(nativeContentAd.getImages());
            setBody(nativeContentAd.getBody().toString());
            if (nativeContentAd.getLogo() != null) {
                setLogo(nativeContentAd.getLogo());
            }
            setCallToAction(nativeContentAd.getCallToAction().toString());
            setAdvertiser(nativeContentAd.getAdvertiser().toString());
            setOverrideImpressionRecording(true);
            setOverrideClickHandling(true);
            zza(nativeContentAd.getVideoController());
        }

        @Override // com.google.android.gms.ads.mediation.NativeAdMapper
        public final void trackView(View view) {
            if (view instanceof NativeAdView) {
                ((NativeAdView) view).setNativeAd(this.zzhf);
            }
            NativeAdViewHolder nativeAdViewHolder = NativeAdViewHolder.zzvk.get(view);
            if (nativeAdViewHolder != null) {
                nativeAdViewHolder.setNativeAd(this.zzhf);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class zzc extends UnifiedNativeAdMapper {
        private final UnifiedNativeAd zzhg;

        public zzc(UnifiedNativeAd unifiedNativeAd) {
            this.zzhg = unifiedNativeAd;
            setHeadline(unifiedNativeAd.getHeadline());
            setImages(unifiedNativeAd.getImages());
            setBody(unifiedNativeAd.getBody());
            setIcon(unifiedNativeAd.getIcon());
            setCallToAction(unifiedNativeAd.getCallToAction());
            setAdvertiser(unifiedNativeAd.getAdvertiser());
            setStarRating(unifiedNativeAd.getStarRating());
            setStore(unifiedNativeAd.getStore());
            setPrice(unifiedNativeAd.getPrice());
            zzl(unifiedNativeAd.zzbh());
            setOverrideImpressionRecording(true);
            setOverrideClickHandling(true);
            zza(unifiedNativeAd.getVideoController());
        }

        @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
        public final void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
            if (view instanceof UnifiedNativeAdView) {
                ((UnifiedNativeAdView) view).setNativeAd(this.zzhg);
                return;
            }
            NativeAdViewHolder nativeAdViewHolder = NativeAdViewHolder.zzvk.get(view);
            if (nativeAdViewHolder != null) {
                nativeAdViewHolder.setNativeAd(this.zzhg);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static final class zzd extends AdListener implements AppEventListener, zzjd {

        @VisibleForTesting
        private final AbstractAdViewAdapter zzhh;

        @VisibleForTesting
        private final com.google.android.gms.ads.mediation.MediationBannerListener zzhi;

        public zzd(AbstractAdViewAdapter abstractAdViewAdapter, com.google.android.gms.ads.mediation.MediationBannerListener mediationBannerListener) {
            this.zzhh = abstractAdViewAdapter;
            this.zzhi = mediationBannerListener;
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.internal.ads.zzjd
        public final void onAdClicked() {
            this.zzhi.onAdClicked(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdClosed() {
            this.zzhi.onAdClosed(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdFailedToLoad(int i) {
            this.zzhi.onAdFailedToLoad(this.zzhh, i);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLeftApplication() {
            this.zzhi.onAdLeftApplication(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLoaded() {
            this.zzhi.onAdLoaded(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdOpened() {
            this.zzhi.onAdOpened(this.zzhh);
        }

        @Override // com.google.android.gms.ads.doubleclick.AppEventListener
        public final void onAppEvent(String str, String str2) {
            this.zzhi.zza(this.zzhh, str, str2);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static final class zze extends AdListener implements zzjd {

        @VisibleForTesting
        private final AbstractAdViewAdapter zzhh;

        @VisibleForTesting
        private final com.google.android.gms.ads.mediation.MediationInterstitialListener zzhj;

        public zze(AbstractAdViewAdapter abstractAdViewAdapter, com.google.android.gms.ads.mediation.MediationInterstitialListener mediationInterstitialListener) {
            this.zzhh = abstractAdViewAdapter;
            this.zzhj = mediationInterstitialListener;
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.internal.ads.zzjd
        public final void onAdClicked() {
            this.zzhj.onAdClicked(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdClosed() {
            this.zzhj.onAdClosed(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdFailedToLoad(int i) {
            this.zzhj.onAdFailedToLoad(this.zzhh, i);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLeftApplication() {
            this.zzhj.onAdLeftApplication(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLoaded() {
            this.zzhj.onAdLoaded(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdOpened() {
            this.zzhj.onAdOpened(this.zzhh);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static final class zzf extends AdListener implements NativeAppInstallAd.OnAppInstallAdLoadedListener, NativeContentAd.OnContentAdLoadedListener, NativeCustomTemplateAd.OnCustomClickListener, NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener, UnifiedNativeAd.OnUnifiedNativeAdLoadedListener {

        @VisibleForTesting
        private final AbstractAdViewAdapter zzhh;

        @VisibleForTesting
        private final MediationNativeListener zzhk;

        public zzf(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
            this.zzhh = abstractAdViewAdapter;
            this.zzhk = mediationNativeListener;
        }

        @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.internal.ads.zzjd
        public final void onAdClicked() {
            this.zzhk.onAdClicked(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdClosed() {
            this.zzhk.onAdClosed(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdFailedToLoad(int i) {
            this.zzhk.onAdFailedToLoad(this.zzhh, i);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdImpression() {
            this.zzhk.onAdImpression(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLeftApplication() {
            this.zzhk.onAdLeftApplication(this.zzhh);
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdLoaded() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdOpened() {
            this.zzhk.onAdOpened(this.zzhh);
        }

        @Override // com.google.android.gms.ads.formats.NativeAppInstallAd.OnAppInstallAdLoadedListener
        public final void onAppInstallAdLoaded(NativeAppInstallAd nativeAppInstallAd) {
            this.zzhk.onAdLoaded(this.zzhh, new zza(nativeAppInstallAd));
        }

        @Override // com.google.android.gms.ads.formats.NativeContentAd.OnContentAdLoadedListener
        public final void onContentAdLoaded(NativeContentAd nativeContentAd) {
            this.zzhk.onAdLoaded(this.zzhh, new zzb(nativeContentAd));
        }

        @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd.OnCustomClickListener
        public final void onCustomClick(NativeCustomTemplateAd nativeCustomTemplateAd, String str) {
            this.zzhk.zza(this.zzhh, nativeCustomTemplateAd, str);
        }

        @Override // com.google.android.gms.ads.formats.NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener
        public final void onCustomTemplateAdLoaded(NativeCustomTemplateAd nativeCustomTemplateAd) {
            this.zzhk.zza(this.zzhh, nativeCustomTemplateAd);
        }

        @Override // com.google.android.gms.ads.formats.UnifiedNativeAd.OnUnifiedNativeAdLoadedListener
        public final void onUnifiedNativeAdLoaded(UnifiedNativeAd unifiedNativeAd) {
            this.zzhk.onAdLoaded(this.zzhh, new zzc(unifiedNativeAd));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractAdViewAdapter() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;-><init>()V");
    }

    private AbstractAdViewAdapter(StartTimeStats p1) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/ads/mediation/AbstractAdViewAdapter;-><init>()V")) {
            this.zzhc = new com.google.ads.mediation.zza(this);
        }
    }

    private AdRequest safedk_AbstractAdViewAdapter_zza_138b607e8436109727e731fc304b4617(Context p0, com.google.android.gms.ads.mediation.MediationAdRequest p1, Bundle p2, Bundle p3) {
        AdRequest.Builder builder = new AdRequest.Builder();
        Date birthday = p1.getBirthday();
        if (birthday != null) {
            builder.setBirthday(birthday);
        }
        int gender = p1.getGender();
        if (gender != 0) {
            builder.setGender(gender);
        }
        Set<String> keywords = p1.getKeywords();
        if (keywords != null) {
            Iterator<String> it = keywords.iterator();
            while (it.hasNext()) {
                builder.addKeyword(it.next());
            }
        }
        Location location = p1.getLocation();
        if (location != null) {
            builder.setLocation(location);
        }
        if (p1.isTesting()) {
            zzkb.zzif();
            builder.addTestDevice(zzamu.zzbc(p0));
        }
        if (p1.taggedForChildDirectedTreatment() != -1) {
            builder.tagForChildDirectedTreatment(p1.taggedForChildDirectedTreatment() == 1);
        }
        builder.setIsDesignedForFamilies(p1.isDesignedForFamilies());
        builder.addNetworkExtrasBundle(AdMobAdapter.class, zza(p2, p3));
        return builder.build();
    }

    static InterstitialAd safedk_AbstractAdViewAdapter_zza_6697f62c5e3926462f2d0f7bc3e5e659(AbstractAdViewAdapter p0, InterstitialAd p1) {
        p0.zzha = null;
        return null;
    }

    static MediationRewardedVideoAdListener safedk_AbstractAdViewAdapter_zza_ce38a31b19060958688a9bfbb902638c(AbstractAdViewAdapter p0) {
        return p0.zzhb;
    }

    static InterstitialAd safedk_AbstractAdViewAdapter_zzb_bcf93e409f81b4b47f46143551e4b4c5(AbstractAdViewAdapter p0) {
        return p0.zzha;
    }

    private final AdRequest zza(Context context, com.google.android.gms.ads.mediation.MediationAdRequest mediationAdRequest, Bundle bundle, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;Landroid/os/Bundle;)Lcom/google/android/gms/ads/AdRequest;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;Landroid/os/Bundle;)Lcom/google/android/gms/ads/AdRequest;");
        AdRequest adRequestSafedk_AbstractAdViewAdapter_zza_138b607e8436109727e731fc304b4617 = safedk_AbstractAdViewAdapter_zza_138b607e8436109727e731fc304b4617(context, mediationAdRequest, bundle, bundle2);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;Landroid/os/Bundle;)Lcom/google/android/gms/ads/AdRequest;");
        return adRequestSafedk_AbstractAdViewAdapter_zza_138b607e8436109727e731fc304b4617;
    }

    static /* synthetic */ InterstitialAd zza(AbstractAdViewAdapter abstractAdViewAdapter, InterstitialAd interstitialAd) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lcom/google/android/gms/ads/InterstitialAd;)Lcom/google/android/gms/ads/InterstitialAd;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lcom/google/android/gms/ads/InterstitialAd;)Lcom/google/android/gms/ads/InterstitialAd;");
        InterstitialAd interstitialAdSafedk_AbstractAdViewAdapter_zza_6697f62c5e3926462f2d0f7bc3e5e659 = safedk_AbstractAdViewAdapter_zza_6697f62c5e3926462f2d0f7bc3e5e659(abstractAdViewAdapter, interstitialAd);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Lcom/google/ads/mediation/AbstractAdViewAdapter;Lcom/google/android/gms/ads/InterstitialAd;)Lcom/google/android/gms/ads/InterstitialAd;");
        return interstitialAdSafedk_AbstractAdViewAdapter_zza_6697f62c5e3926462f2d0f7bc3e5e659;
    }

    static /* synthetic */ MediationRewardedVideoAdListener zza(AbstractAdViewAdapter abstractAdViewAdapter) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Lcom/google/ads/mediation/AbstractAdViewAdapter;)Lcom/google/android/gms/ads/reward/mediation/MediationRewardedVideoAdListener;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Lcom/google/ads/mediation/AbstractAdViewAdapter;)Lcom/google/android/gms/ads/reward/mediation/MediationRewardedVideoAdListener;");
        MediationRewardedVideoAdListener mediationRewardedVideoAdListenerSafedk_AbstractAdViewAdapter_zza_ce38a31b19060958688a9bfbb902638c = safedk_AbstractAdViewAdapter_zza_ce38a31b19060958688a9bfbb902638c(abstractAdViewAdapter);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->zza(Lcom/google/ads/mediation/AbstractAdViewAdapter;)Lcom/google/android/gms/ads/reward/mediation/MediationRewardedVideoAdListener;");
        return mediationRewardedVideoAdListenerSafedk_AbstractAdViewAdapter_zza_ce38a31b19060958688a9bfbb902638c;
    }

    static /* synthetic */ InterstitialAd zzb(AbstractAdViewAdapter abstractAdViewAdapter) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->zzb(Lcom/google/ads/mediation/AbstractAdViewAdapter;)Lcom/google/android/gms/ads/InterstitialAd;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->zzb(Lcom/google/ads/mediation/AbstractAdViewAdapter;)Lcom/google/android/gms/ads/InterstitialAd;");
        InterstitialAd interstitialAdSafedk_AbstractAdViewAdapter_zzb_bcf93e409f81b4b47f46143551e4b4c5 = safedk_AbstractAdViewAdapter_zzb_bcf93e409f81b4b47f46143551e4b4c5(abstractAdViewAdapter);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->zzb(Lcom/google/ads/mediation/AbstractAdViewAdapter;)Lcom/google/android/gms/ads/InterstitialAd;");
        return interstitialAdSafedk_AbstractAdViewAdapter_zzb_bcf93e409f81b4b47f46143551e4b4c5;
    }

    public String getAdUnitId(Bundle bundle) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->getAdUnitId(Landroid/os/Bundle;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->getAdUnitId(Landroid/os/Bundle;)Ljava/lang/String;");
        String strSafedk_AbstractAdViewAdapter_getAdUnitId_9887f3fd75b72fb8a1d70d4dbedb65c6 = safedk_AbstractAdViewAdapter_getAdUnitId_9887f3fd75b72fb8a1d70d4dbedb65c6(bundle);
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->getAdUnitId(Landroid/os/Bundle;)Ljava/lang/String;");
        return strSafedk_AbstractAdViewAdapter_getAdUnitId_9887f3fd75b72fb8a1d70d4dbedb65c6;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->getBannerView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->getBannerView()Landroid/view/View;");
        View viewSafedk_AbstractAdViewAdapter_getBannerView_ab55be7120817eb591241c2bb15422e4 = safedk_AbstractAdViewAdapter_getBannerView_ab55be7120817eb591241c2bb15422e4();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->getBannerView()Landroid/view/View;");
        return viewSafedk_AbstractAdViewAdapter_getBannerView_ab55be7120817eb591241c2bb15422e4;
    }

    @Override // com.google.android.gms.internal.ads.zzatm
    public Bundle getInterstitialAdapterInfo() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->getInterstitialAdapterInfo()Landroid/os/Bundle;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->getInterstitialAdapterInfo()Landroid/os/Bundle;");
        Bundle bundleSafedk_AbstractAdViewAdapter_getInterstitialAdapterInfo_d40f39b07f9c0531b3079611846dee06 = safedk_AbstractAdViewAdapter_getInterstitialAdapterInfo_d40f39b07f9c0531b3079611846dee06();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->getInterstitialAdapterInfo()Landroid/os/Bundle;");
        return bundleSafedk_AbstractAdViewAdapter_getInterstitialAdapterInfo_d40f39b07f9c0531b3079611846dee06;
    }

    @Override // com.google.android.gms.ads.mediation.zza
    public zzlo getVideoController() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->getVideoController()Lcom/google/android/gms/internal/ads/zzlo;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->getVideoController()Lcom/google/android/gms/internal/ads/zzlo;");
        zzlo zzloVarSafedk_AbstractAdViewAdapter_getVideoController_be732c7fbffb356b8a9e63cd075d8124 = safedk_AbstractAdViewAdapter_getVideoController_be732c7fbffb356b8a9e63cd075d8124();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->getVideoController()Lcom/google/android/gms/internal/ads/zzlo;");
        return zzloVarSafedk_AbstractAdViewAdapter_getVideoController_be732c7fbffb356b8a9e63cd075d8124;
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public void initialize(Context context, com.google.android.gms.ads.mediation.MediationAdRequest mediationAdRequest, String str, MediationRewardedVideoAdListener mediationRewardedVideoAdListener, Bundle bundle, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->initialize(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Ljava/lang/String;Lcom/google/android/gms/ads/reward/mediation/MediationRewardedVideoAdListener;Landroid/os/Bundle;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->initialize(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Ljava/lang/String;Lcom/google/android/gms/ads/reward/mediation/MediationRewardedVideoAdListener;Landroid/os/Bundle;Landroid/os/Bundle;)V");
            safedk_AbstractAdViewAdapter_initialize_e1e75f375e3ca9c7c9dcef6ce4cb9232(context, mediationAdRequest, str, mediationRewardedVideoAdListener, bundle, bundle2);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->initialize(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Ljava/lang/String;Lcom/google/android/gms/ads/reward/mediation/MediationRewardedVideoAdListener;Landroid/os/Bundle;Landroid/os/Bundle;)V");
        }
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public boolean isInitialized() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->isInitialized()Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->isInitialized()Z");
        boolean zSafedk_AbstractAdViewAdapter_isInitialized_07630d43843b1cb8f3311e28788b3eb9 = safedk_AbstractAdViewAdapter_isInitialized_07630d43843b1cb8f3311e28788b3eb9();
        startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->isInitialized()Z");
        return zSafedk_AbstractAdViewAdapter_isInitialized_07630d43843b1cb8f3311e28788b3eb9;
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public void loadAd(com.google.android.gms.ads.mediation.MediationAdRequest mediationAdRequest, Bundle bundle, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->loadAd(Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->loadAd(Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;Landroid/os/Bundle;)V");
            safedk_AbstractAdViewAdapter_loadAd_89648f91e727b80cead807145dede7f2(mediationAdRequest, bundle, bundle2);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->loadAd(Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;Landroid/os/Bundle;)V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->onDestroy()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->onDestroy()V");
            safedk_AbstractAdViewAdapter_onDestroy_76a15d50c9d8b771ebadbaad8132aed8();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->onDestroy()V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener
    public void onImmersiveModeUpdated(boolean z) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->onImmersiveModeUpdated(Z)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->onImmersiveModeUpdated(Z)V");
            safedk_AbstractAdViewAdapter_onImmersiveModeUpdated_c2a7d32481037780b16ebc5bb226afd9(z);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->onImmersiveModeUpdated(Z)V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->onPause()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->onPause()V");
            safedk_AbstractAdViewAdapter_onPause_2c0f761fcab9c2658096398e1862f298();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->onPause()V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->onResume()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->onResume()V");
            safedk_AbstractAdViewAdapter_onResume_205d1cb0e69e792148b6cd48b317ef48();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->onResume()V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, com.google.android.gms.ads.mediation.MediationBannerListener mediationBannerListener, Bundle bundle, AdSize adSize, com.google.android.gms.ads.mediation.MediationAdRequest mediationAdRequest, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestBannerAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationBannerListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/AdSize;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestBannerAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationBannerListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/AdSize;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;)V");
            safedk_AbstractAdViewAdapter_requestBannerAd_77b6a374e608b243fa35895091eabb78(context, mediationBannerListener, bundle, adSize, mediationAdRequest, bundle2);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestBannerAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationBannerListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/AdSize;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;)V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, com.google.android.gms.ads.mediation.MediationInterstitialListener mediationInterstitialListener, Bundle bundle, com.google.android.gms.ads.mediation.MediationAdRequest mediationAdRequest, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestInterstitialAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationInterstitialListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestInterstitialAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationInterstitialListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;)V");
            safedk_AbstractAdViewAdapter_requestInterstitialAd_82b2d757529fe566699ca96d6bc7e5d3(context, mediationInterstitialListener, bundle, mediationAdRequest, bundle2);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestInterstitialAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationInterstitialListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/mediation/MediationAdRequest;Landroid/os/Bundle;)V");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, MediationNativeListener mediationNativeListener, Bundle bundle, NativeMediationAdRequest nativeMediationAdRequest, Bundle bundle2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestNativeAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationNativeListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/mediation/NativeMediationAdRequest;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestNativeAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationNativeListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/mediation/NativeMediationAdRequest;Landroid/os/Bundle;)V");
            safedk_AbstractAdViewAdapter_requestNativeAd_f9fe79d14dd5cad3e71bf4e09965572b(context, mediationNativeListener, bundle, nativeMediationAdRequest, bundle2);
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->requestNativeAd(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/MediationNativeListener;Landroid/os/Bundle;Lcom/google/android/gms/ads/mediation/NativeMediationAdRequest;Landroid/os/Bundle;)V");
        }
    }

    public String safedk_AbstractAdViewAdapter_getAdUnitId_9887f3fd75b72fb8a1d70d4dbedb65c6(Bundle p0) {
        return p0.getString(AD_UNIT_ID_PARAMETER);
    }

    public View safedk_AbstractAdViewAdapter_getBannerView_ab55be7120817eb591241c2bb15422e4() {
        return this.zzgw;
    }

    public Bundle safedk_AbstractAdViewAdapter_getInterstitialAdapterInfo_d40f39b07f9c0531b3079611846dee06() {
        return new com.google.android.gms.ads.mediation.MediationAdapter.zza().zzaj(1).zzvx();
    }

    public zzlo safedk_AbstractAdViewAdapter_getVideoController_be732c7fbffb356b8a9e63cd075d8124() {
        VideoController videoController;
        if (this.zzgw == null || (videoController = this.zzgw.getVideoController()) == null) {
            return null;
        }
        return videoController.zzbc();
    }

    public void safedk_AbstractAdViewAdapter_initialize_e1e75f375e3ca9c7c9dcef6ce4cb9232(Context p0, com.google.android.gms.ads.mediation.MediationAdRequest p1, String p2, MediationRewardedVideoAdListener p3, Bundle p4, Bundle p5) {
        this.zzgz = p0.getApplicationContext();
        this.zzhb = p3;
        this.zzhb.onInitializationSucceeded(this);
    }

    public boolean safedk_AbstractAdViewAdapter_isInitialized_07630d43843b1cb8f3311e28788b3eb9() {
        return this.zzhb != null;
    }

    public void safedk_AbstractAdViewAdapter_loadAd_89648f91e727b80cead807145dede7f2(com.google.android.gms.ads.mediation.MediationAdRequest p0, Bundle p1, Bundle p2) {
        if (this.zzgz == null || this.zzhb == null) {
            zzane.e("AdMobAdapter.loadAd called before initialize.");
            return;
        }
        this.zzha = new InterstitialAd(this.zzgz);
        this.zzha.zza(true);
        this.zzha.setAdUnitId(getAdUnitId(p1));
        this.zzha.setRewardedVideoAdListener(this.zzhc);
        this.zzha.zza(new com.google.ads.mediation.zzb(this));
        this.zzha.loadAd(zza(this.zzgz, p0, p2, p1));
    }

    public void safedk_AbstractAdViewAdapter_onDestroy_76a15d50c9d8b771ebadbaad8132aed8() {
        if (this.zzgw != null) {
            this.zzgw.destroy();
            this.zzgw = null;
        }
        if (this.zzgx != null) {
            this.zzgx = null;
        }
        if (this.zzgy != null) {
            this.zzgy = null;
        }
        if (this.zzha != null) {
            this.zzha = null;
        }
    }

    public void safedk_AbstractAdViewAdapter_onImmersiveModeUpdated_c2a7d32481037780b16ebc5bb226afd9(boolean p0) {
        if (this.zzgx != null) {
            this.zzgx.setImmersiveMode(p0);
        }
        if (this.zzha != null) {
            this.zzha.setImmersiveMode(p0);
        }
    }

    public void safedk_AbstractAdViewAdapter_onPause_2c0f761fcab9c2658096398e1862f298() {
        if (this.zzgw != null) {
            this.zzgw.pause();
        }
    }

    public void safedk_AbstractAdViewAdapter_onResume_205d1cb0e69e792148b6cd48b317ef48() {
        if (this.zzgw != null) {
            this.zzgw.resume();
        }
    }

    public void safedk_AbstractAdViewAdapter_requestBannerAd_77b6a374e608b243fa35895091eabb78(Context p0, com.google.android.gms.ads.mediation.MediationBannerListener p1, Bundle p2, AdSize p3, com.google.android.gms.ads.mediation.MediationAdRequest p4, Bundle p5) {
        this.zzgw = new AdView(p0);
        this.zzgw.setAdSize(new AdSize(p3.getWidth(), p3.getHeight()));
        this.zzgw.setAdUnitId(getAdUnitId(p2));
        this.zzgw.setAdListener(new zzd(this, p1));
        this.zzgw.loadAd(zza(p0, p4, p5, p2));
    }

    public void safedk_AbstractAdViewAdapter_requestInterstitialAd_82b2d757529fe566699ca96d6bc7e5d3(Context p0, com.google.android.gms.ads.mediation.MediationInterstitialListener p1, Bundle p2, com.google.android.gms.ads.mediation.MediationAdRequest p3, Bundle p4) {
        this.zzgx = new InterstitialAd(p0);
        this.zzgx.setAdUnitId(getAdUnitId(p2));
        this.zzgx.setAdListener(new zze(this, p1));
        this.zzgx.loadAd(zza(p0, p3, p4, p2));
    }

    public void safedk_AbstractAdViewAdapter_requestNativeAd_f9fe79d14dd5cad3e71bf4e09965572b(Context p0, MediationNativeListener p1, Bundle p2, NativeMediationAdRequest p3, Bundle p4) {
        zzf zzfVar = new zzf(this, p1);
        AdLoader.Builder builderWithAdListener = new AdLoader.Builder(p0, p2.getString(AD_UNIT_ID_PARAMETER)).withAdListener(zzfVar);
        NativeAdOptions nativeAdOptions = p3.getNativeAdOptions();
        if (nativeAdOptions != null) {
            builderWithAdListener.withNativeAdOptions(nativeAdOptions);
        }
        if (p3.isUnifiedNativeAdRequested()) {
            builderWithAdListener.forUnifiedNativeAd(zzfVar);
        }
        if (p3.isAppInstallAdRequested()) {
            builderWithAdListener.forAppInstallAd(zzfVar);
        }
        if (p3.isContentAdRequested()) {
            builderWithAdListener.forContentAd(zzfVar);
        }
        if (p3.zzna()) {
            for (String str : p3.zznb().keySet()) {
                builderWithAdListener.forCustomTemplateAd(str, zzfVar, p3.zznb().get(str).booleanValue() ? zzfVar : null);
            }
        }
        this.zzgy = builderWithAdListener.build();
        this.zzgy.loadAd(zza(p0, p3, p4, p2));
    }

    public void safedk_AbstractAdViewAdapter_showInterstitial_fca346fdbd648cd7060e0757eec7f324() {
        this.zzgx.show();
    }

    public void safedk_AbstractAdViewAdapter_showVideo_d8948847447f8eb0402c9b67658c9076() {
        this.zzha.show();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->showInterstitial()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->showInterstitial()V");
            safedk_AbstractAdViewAdapter_showInterstitial_fca346fdbd648cd7060e0757eec7f324();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->showInterstitial()V");
        }
    }

    @Override // com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter
    public void showVideo() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/mediation/AbstractAdViewAdapter;->showVideo()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/mediation/AbstractAdViewAdapter;->showVideo()V");
            safedk_AbstractAdViewAdapter_showVideo_d8948847447f8eb0402c9b67658c9076();
            startTimeStats.stopMeasure("Lcom/google/ads/mediation/AbstractAdViewAdapter;->showVideo()V");
        }
    }

    protected abstract Bundle zza(Bundle bundle, Bundle bundle2);
}
