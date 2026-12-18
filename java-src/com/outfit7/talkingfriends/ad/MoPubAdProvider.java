package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubView;
import com.outfit7.ads.O7Ads;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.AgeGenderCheckHelper;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class MoPubAdProvider extends AdProviderBase<GridParams> implements MoPubView.BannerAdListener {
    private static final String TAG = Logger.createTag(MoPubAdProvider.class, "MopubAdProvider");
    private static Map<String, Long> lastLoadTimes = new HashMap();
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private MoPubView adView;
    private BaseAdManager.OnBackPressedListener bpl;
    private String installedApps;
    private boolean isExpanded;
    private boolean isTwitter;
    private long lastAdDelivered;
    private long lastAdReceived;

    public static String safedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a(MoPubView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->getAdUnitId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getAdUnitId()Ljava/lang/String;");
        String adUnitId = p0.getAdUnitId();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getAdUnitId()Ljava/lang/String;");
        return adUnitId;
    }

    public static ViewParent safedk_MoPubView_getParent_93cd159f70a83631747dda304bd91c72(MoPubView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->getParent()Landroid/view/ViewParent;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (ViewParent) DexBridge.generateEmptyObject("Landroid/view/ViewParent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->getParent()Landroid/view/ViewParent;");
        ViewParent parent = p0.getParent();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->getParent()Landroid/view/ViewParent;");
        return parent;
    }

    public static void safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(MoPubView p0, String p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
            p0.setAdUnitId(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(MoPubView p0, String p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
            p0.setKeywords(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        }
    }

    public static MoPubErrorCode safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: SField> Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (MoPubErrorCode) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/MoPubErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        MoPubErrorCode moPubErrorCode = MoPubErrorCode.NO_FILL;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        return moPubErrorCode;
    }

    public MoPubAdProvider(AdManager adManager, int width) {
        this(adManager, width, false);
    }

    public MoPubAdProvider(AdManager adManager, int width, boolean isTwitter) throws Throwable {
        super(adManager, width);
        this.bpl = new BaseAdManager.OnBackPressedListener() { // from class: com.outfit7.talkingfriends.ad.MoPubAdProvider.3
            @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
            public boolean onBackPressed() {
                return true;
            }
        };
        this.name = isTwitter ? BaseAdManager.AD_PROVIDER_MOPUB_TWITTER : "mopub";
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        this.isTwitter = isTwitter;
        try {
            String gridData = Util.retrieveData(adManager.getActivity(), "gridData");
            this.installedApps = Util.getIas(adManager.getActivity(), gridData);
        } catch (IOException e) {
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        if (getId(false) == null) {
            throw new MissingAdProviderIdException(this);
        }
        if (this.isTwitter) {
            BaseAdManager baseAdManager = this.adManager;
            if (!BaseAdManager.canUseOver13AdPositions()) {
                throw new AgeGateNotPassedException(this);
            }
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.MoPubAdProvider.1
                public static void safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(MoPubView p0, boolean p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
                        p0.setAutorefreshEnabled(p1);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
                    }
                }

                public static void safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(MoPubView p0, MoPubView.BannerAdListener p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                        p0.setBannerAdListener(p1);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
                    }
                }

                public static void safedk_MoPubView_setTesting_3a495aafd9077e3897d3250f47a35b17(MoPubView p0, boolean p1) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
                        p0.setTesting(p1);
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    MoPubAdProvider.this.adView = new MoPubView(MoPubAdProvider.this.adManager.getActivity());
                    safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(MoPubAdProvider.this.adView, MoPubAdProvider.this);
                    safedk_MoPubView_setTesting_3a495aafd9077e3897d3250f47a35b17(MoPubAdProvider.this.adView, MoPubAdProvider.this.adManager.runAdsInTestMode());
                    safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(MoPubAdProvider.this.adView, false);
                    RelativeLayout topLevel = MoPubAdProvider.this.createTopLevel(MoPubAdProvider.this.adView);
                    MoPubView moPubView = MoPubAdProvider.this.adView;
                    if (moPubView != null) {
                        topLevel.addView(moPubView);
                    }
                    MoPubAdProvider.this.setupLayout(topLevel);
                    MoPubAdProvider.this.adReceivedLock.lock();
                    try {
                        MoPubAdProvider.this.adReceivedCond.signal();
                    } finally {
                        MoPubAdProvider.this.adReceivedLock.unlock();
                    }
                }
            });
            this.adReceivedCond.await();
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    private String getKeywords() throws Throwable {
        Map<String, String> params = getKeywordParams(this.isTwitter);
        params.put("o7mopubfirst", this.index == 1 ? "1" : "0");
        params.put("o7seqcount", "" + this.adManager.getNCycle());
        params.put("o7w", "" + this.adManager.getAdWidthLP());
        params.put("o7h", "" + this.adManager.getAdHeightLP());
        return stringifyKeywordParams(params);
    }

    public static Map<String, String> getKeywordParams(boolean is13PlusRequest) throws Throwable {
        int yob;
        Map<String, String> params = new HashMap<>();
        Activity main = AdManager.getAdManagerCallback().getActivity();
        AdManager adManager = AdManager.getAdManagerCallback().getAdManager();
        try {
            String gridData = Util.retrieveData(main, "gridData");
            String installedApps = Util.getIas(main, gridData);
            if (installedApps != null) {
                String[] apps = installedApps.split(",");
                for (String app : apps) {
                    params.put(app, "1");
                }
            }
        } catch (IOException e) {
        }
        params.put("o7v", FunNetworks.getVersion());
        params.put("o7lc", Locale.getDefault().getLanguage());
        params.put("o7wifi", "" + Util.isWifi(main));
        params.put("o7appid", "" + main.getPackageName());
        try {
            com.outfit7.ads.utils.O7AdInfo adInfo = O7Ads.getO7AdInfo();
            if (adInfo.canUse) {
                if (adInfo.ID != null) {
                    params.put("o7uid", "" + adInfo.ID);
                } else {
                    params.put("o7uid", "" + Util.getUniqueUserID(main));
                }
            }
        } catch (Exception e2) {
            params.put("o7uid", "" + Util.getUniqueUserID(main));
        }
        boolean canPassAge = false;
        boolean canPassGender = false;
        if (is13PlusRequest && AdManager.canUseOver13AdPositions()) {
            canPassAge = AgeGenderCheckHelper.canPassAge(main);
            canPassGender = AgeGenderCheckHelper.canPassGender(main);
        }
        if (canPassAge && (yob = adManager.getAgeGateYearOfBirth()) > 0) {
            int age = Calendar.getInstance().get(1) - yob;
            params.put("m_age", "" + age);
        }
        if (canPassGender) {
            int i_gender = AdManager.getAgeGateUserGender(main);
            if (i_gender == 1) {
                params.put("m_gender", "m");
            }
            if (i_gender == 2) {
                params.put("m_gender", "f");
            }
        }
        return params;
    }

    public static String stringifyKeywordParams(Map<String, String> params) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> elt : params.entrySet()) {
            sb.append(elt.getKey()).append(":").append(elt.getValue()).append(",");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    private String getId(boolean isTest) {
        if (isTest) {
            String id = AdParams.MoPub.testBannerUnitID;
            return id;
        }
        if (getGridParams().placement != null) {
            String id2 = getGridParams().placement;
            return id2;
        }
        if (this.isTwitter) {
            String id3 = AdParams.MoPub.twitterBannerUnitID;
            return id3;
        }
        String id4 = AdParams.MoPub.bannerUnitID;
        return id4;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085 A[ExcHandler: Exception -> 0x0085] */
    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(this.adView, getId(this.adManager.runAdsInTestMode()));
        O7AdInfo o7AdInfo = AdManager.getAdInfo(AdManager.getAdManagerCallback().getActivity());
        if (this.isTwitter && o7AdInfo.isLAT) {
            Logger.debug(TAG, "requestFreshAd(), can't use 13plus because Limited Ad Tracking is checked");
            return false;
        }
        safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(this.adView, getKeywords());
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.MoPubAdProvider.2
                public static void safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(MoPubView p0) {
                    com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->loadAd()V");
                    if (DexBridge.isSDKEnabled("com.mopub")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadAd()V");
                        p0.loadAd();
                        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadAd()V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(MoPubAdProvider.this.adView);
                }
            });
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
            return false;
        } catch (Exception e) {
            this.failReason = "fail-other";
            return false;
        } catch (InterruptedException e2) {
            return false;
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected synchronized View getAdView() {
        return (View) safedk_MoPubView_getParent_93cd159f70a83631747dda304bd91c72(this.adView);
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerLoaded(MoPubView banner) {
        Logger.debug(TAG, "OnBannerLoaded");
        this.adReceivedLock.lock();
        try {
            this.lastAdReceived = System.currentTimeMillis();
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerFailed(MoPubView banner, MoPubErrorCode errorCode) {
        Logger.debug(TAG, "OnBannerFailed = %s", (Object) errorCode);
        if (errorCode == safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8()) {
            this.failReason = "fail-nofill";
        } else {
            this.failReason = "fail-other";
        }
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerClicked(MoPubView banner) {
        adClicked();
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerExpanded(MoPubView banner) {
        Logger.debug(TAG, "onBannerExpanded");
        this.adManager.incMenuDisabled();
        this.adManager.softPause();
        this.adManager.bannerExpanded();
        AdManager.getAdManagerCallback().setOnBackPressedListener(new BaseAdManager.OnBackPressedListener() { // from class: com.outfit7.talkingfriends.ad.MoPubAdProvider.4
            @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
            public boolean onBackPressed() {
                return MoPubAdProvider.this.bpl.onBackPressed();
            }
        });
        AdManager.getAdManagerCallback().addOnBackPressedListener(this.bpl);
        this.isExpanded = true;
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerCollapsed(MoPubView banner) {
        if (this.isExpanded) {
            Logger.debug(TAG, "onBannerCollapsed");
            AdManager.getAdManagerCallback().setOnBackPressedListener(new BaseAdManager.OnBackPressedListener() { // from class: com.outfit7.talkingfriends.ad.MoPubAdProvider.5
                @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
                public boolean onBackPressed() {
                    return false;
                }
            });
            AdManager.getAdManagerCallback().removeOnBackPressedListener(this.bpl);
            this.adManager.bannerCollapsed();
            this.isExpanded = false;
            this.adManager.decMenuDisabled();
            this.adManager.softResume();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public String getName() {
        return getName(this.index);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public String getName(int index) {
        String str;
        StringBuilder sbAppend = new StringBuilder().append(super.getName());
        if (this.isTwitter) {
            str = "-twitter";
        } else {
            str = index == 1 ? "-rtb" : "";
        }
        return sbAppend.append(str).toString();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected void setLastLoadTime() {
        String id = safedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a(this.adView);
        synchronized (lastLoadTimes) {
            lastLoadTimes.put(id, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected void resetLastLoadTime() {
        String id = safedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a(this.adView);
        synchronized (lastLoadTimes) {
            lastLoadTimes.put(id, 0L);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public long getLastLoadTime() {
        String id;
        long jLongValue = 0;
        if (this.adView != null && (id = safedk_MoPubView_getAdUnitId_edc63954856c7ae6249b9ca00fba719a(this.adView)) != null) {
            synchronized (lastLoadTimes) {
                jLongValue = lastLoadTimes.get(id) != null ? lastLoadTimes.get(id).longValue() : 0L;
            }
        }
        return jLongValue;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        if (this.isTwitter) {
            return 29;
        }
        return super.getFingerPrint();
    }

    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    public GridParams newGridParams() {
        return new GridParams();
    }
}
