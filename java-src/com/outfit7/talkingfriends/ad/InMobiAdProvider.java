package com.outfit7.talkingfriends.ad;

import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.InmobiManager;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class InMobiAdProvider extends AdProviderBase<GridParams> implements InMobiBanner.BannerAdListener {
    private static final long LOAD_BANNER_MIN_TIME_MS = 20000;
    private static final String TAG = Logger.createTag(InMobiAdProvider.class, "InMobiAdProvider");
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private InMobiBanner adView;
    private volatile long lastAdDelivered;
    private volatile long lastAdReceived;
    private long lastLoadBannerTm;

    public static InMobiAdRequestStatus.StatusCode safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(InMobiAdRequestStatus p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (InMobiAdRequestStatus.StatusCode) DexBridge.generateEmptyObject("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        InMobiAdRequestStatus.StatusCode statusCode = p0.getStatusCode();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus;->getStatusCode()Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        return statusCode;
    }

    public static ViewParent safedk_InMobiBanner_getParent_31d323a92a7ea76d8ff3a4e89fc81b12(InMobiBanner p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->getParent()Landroid/view/ViewParent;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (ViewParent) DexBridge.generateEmptyObject("Landroid/view/ViewParent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiBanner;->getParent()Landroid/view/ViewParent;");
        ViewParent parent = p0.getParent();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->getParent()Landroid/view/ViewParent;");
        return parent;
    }

    public static void safedk_InMobiBanner_load_599ea5787007b1f222cf2df2c97af757(InMobiBanner p0) {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->load()V");
        if (DexBridge.isSDKEnabled(b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiBanner;->load()V");
            p0.load();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->load()V");
        }
    }

    public static InMobiAdRequestStatus.StatusCode safedk_getSField_InMobiAdRequestStatus$StatusCode_NO_FILL_2a7c8ba88e33557101cf534fafd9435f() {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: SField> Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_FILL:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        if (!DexBridge.isSDKEnabled(b.l)) {
            return (InMobiAdRequestStatus.StatusCode) DexBridge.generateEmptyObject("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_FILL:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        InMobiAdRequestStatus.StatusCode statusCode = InMobiAdRequestStatus.StatusCode.NO_FILL;
        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;->NO_FILL:Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;");
        return statusCode;
    }

    public InMobiAdProvider(AdManager adManager, int width, boolean is13plus) {
        super(adManager, width);
        this.is13plus = is13plus;
        this.name = is13plus ? BaseAdManager.AD_PROVIDER_INMOBI_13PLUS : BaseAdManager.AD_PROVIDER_INMOBI;
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        final Long bannerPlacementId = getId();
        if (bannerPlacementId == null) {
            throw new MissingAdProviderIdException(getName() + " banner placement is missing");
        }
        if (this.is13plus) {
            BaseAdManager baseAdManager = this.adManager;
            if (!BaseAdManager.canUseOver13AdPositions()) {
                throw new AgeGateNotPassedException(this);
            }
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.InMobiAdProvider.1
                public static void safedk_InMobiBanner_setEnableAutoRefresh_904605de2a59817b8f1b63b36588ff6f(InMobiBanner p0, boolean p1) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->setEnableAutoRefresh(Z)V");
                    if (DexBridge.isSDKEnabled(b.l)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiBanner;->setEnableAutoRefresh(Z)V");
                        p0.setEnableAutoRefresh(p1);
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->setEnableAutoRefresh(Z)V");
                    }
                }

                public static void safedk_InMobiBanner_setListener_16d0dfca2c3f652c4fa5f1c955a21831(InMobiBanner p0, InMobiBanner.BannerAdListener p1) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiBanner;->setListener(Lcom/inmobi/ads/InMobiBanner$BannerAdListener;)V");
                    if (DexBridge.isSDKEnabled(b.l)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(b.l, "Lcom/inmobi/ads/InMobiBanner;->setListener(Lcom/inmobi/ads/InMobiBanner$BannerAdListener;)V");
                        p0.setListener(p1);
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiBanner;->setListener(Lcom/inmobi/ads/InMobiBanner$BannerAdListener;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    InmobiManager.initInMobi(InMobiAdProvider.this.adManager.isInDebugMode(), InMobiAdProvider.this.adManager.getActivity());
                    InMobiAdProvider.this.adView = new InMobiBanner(InMobiAdProvider.this.adManager.getActivity(), bannerPlacementId.longValue());
                    safedk_InMobiBanner_setListener_16d0dfca2c3f652c4fa5f1c955a21831(InMobiAdProvider.this.adView, InMobiAdProvider.this);
                    safedk_InMobiBanner_setEnableAutoRefresh_904605de2a59817b8f1b63b36588ff6f(InMobiAdProvider.this.adView, false);
                    RelativeLayout topLevel = InMobiAdProvider.this.createTopLevel(InMobiAdProvider.this.adView);
                    InMobiBanner inMobiBanner = InMobiAdProvider.this.adView;
                    if (inMobiBanner != null) {
                        topLevel.addView(inMobiBanner);
                    }
                    InMobiAdProvider.this.setupLayout(topLevel);
                    InMobiAdProvider.this.adReceivedLock.lock();
                    try {
                        InMobiAdProvider.this.adReceivedCond.signal();
                    } finally {
                        InMobiAdProvider.this.adReceivedLock.unlock();
                    }
                }
            });
            this.adReceivedCond.await();
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    private Long getId() {
        if (getGridParams().placement != null) {
            return getGridParams().placement;
        }
        return this.is13plus ? AdParams.InMobi.bannerPlacement13Plus : AdParams.InMobi.bannerPlacement;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        return (View) safedk_InMobiBanner_getParent_31d323a92a7ea76d8ff3a4e89fc81b12(this.adView);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        InmobiManager.setInMobiAgeAndGenderMaybe(this.is13plus, AdManager.getAdManagerCallback().getAdManager());
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        if (this.is13plus) {
            BaseAdManager baseAdManager = this.adManager;
            if (!BaseAdManager.canUseOver13AdPositions()) {
                Logger.warning(TAG, "not fetching new InMobi 13+ banner ad as we are not allowed to use 13+ banners");
                return false;
            }
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.InMobiAdProvider.2
                @Override // java.lang.Runnable
                public void run() {
                    InMobiAdProvider.this.loadBanner();
                }
            });
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
            return false;
        } catch (InterruptedException e) {
            Logger.error(TAG, "requestFreshAd", (Throwable) e);
            return false;
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadBanner() {
        long curTime = System.currentTimeMillis();
        if (curTime > this.lastLoadBannerTm + LOAD_BANNER_MIN_TIME_MS) {
            this.lastLoadBannerTm = curTime;
            safedk_InMobiBanner_load_599ea5787007b1f222cf2df2c97af757(this.adView);
        } else if (Logger.isWarningEnabled()) {
            Logger.warning(TAG, "At least %s, must pass between load calls. Time now: %s", 20L, new Date(curTime));
        }
    }

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onAdLoadSucceeded(InMobiBanner inMobiBanner) {
        Logger.debug(TAG, "onAdLoadSucceeded");
        this.adReceivedLock.lock();
        try {
            this.lastAdReceived = System.currentTimeMillis();
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onAdLoadFailed(InMobiBanner inMobiBanner, InMobiAdRequestStatus inMobiAdRequestStatus) {
        Logger.debug(TAG, "onAdLoadFailed, status: %s", (Object) safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(inMobiAdRequestStatus));
        if (safedk_InMobiAdRequestStatus_getStatusCode_4627463983bd3fae5c58a1a8ebe6cda2(inMobiAdRequestStatus) == safedk_getSField_InMobiAdRequestStatus$StatusCode_NO_FILL_2a7c8ba88e33557101cf534fafd9435f()) {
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

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onAdDisplayed(InMobiBanner inMobiBanner) {
        Logger.debug(TAG, "onAdDisplayed");
    }

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onAdDismissed(InMobiBanner inMobiBanner) {
        Logger.debug(TAG, "onAdDismissed");
    }

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onAdInteraction(InMobiBanner inMobiBanner, Map<Object, Object> map) {
        Logger.debug(TAG, "onAdInteraction");
    }

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onUserLeftApplication(InMobiBanner inMobiBanner) {
        Logger.debug(TAG, "onUserLeftApplication");
    }

    @Override // com.inmobi.ads.InMobiBanner.BannerAdListener
    public void onAdRewardActionCompleted(InMobiBanner inMobiBanner, Map<Object, Object> map) {
        Logger.debug(TAG, "onAdRewardActionCompleted");
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public String getName() {
        return this.name;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        if (this.is13plus) {
            return 35;
        }
        return super.getFingerPrint();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public Long placement;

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
