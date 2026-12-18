package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.android.IQzoneBannerView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class IQzoneAdProvider extends AdProviderBase<GridParams> implements AdEventsListener {
    private static final String TAG = Logger.createTag(IQzoneAdProvider.class, "IQzoneBannerProvider");
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private IQzoneBannerView adView;
    private long lastAdDelivered;
    private long lastAdReceived;

    public static ViewParent safedk_IQzoneBannerView_getParent_6352903c927518c56e9d8a0ef5c91482(IQzoneBannerView p0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneBannerView;->getParent()Landroid/view/ViewParent;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (ViewParent) DexBridge.generateEmptyObject("Landroid/view/ViewParent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->getParent()Landroid/view/ViewParent;");
        ViewParent parent = p0.getParent();
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->getParent()Landroid/view/ViewParent;");
        return parent;
    }

    public IQzoneAdProvider(AdManager adManager, int width) {
        super(adManager, width);
        this.name = BaseAdManager.AD_PROVIDER_IQZONE;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        if (TextUtils.isEmpty(getId(false))) {
            throw new MissingAdProviderIdException(this);
        }
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.IQzoneAdProvider.1
                public static void safedk_IQzoneBannerView_onAttached_5d7901b656c2f2bd852a121734805b35(IQzoneBannerView p0, Activity p1) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
                        p0.onAttached(p1);
                        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    IQzoneAdProvider.this.adView = new IQzoneBannerView(IQzoneAdProvider.this.adManager.getActivity());
                    RelativeLayout topLevel = IQzoneAdProvider.this.createTopLevel(IQzoneAdProvider.this.adView);
                    IQzoneBannerView iQzoneBannerView = IQzoneAdProvider.this.adView;
                    if (iQzoneBannerView != null) {
                        topLevel.addView(iQzoneBannerView);
                    }
                    IQzoneAdProvider.this.setupLayout(topLevel);
                    safedk_IQzoneBannerView_onAttached_5d7901b656c2f2bd852a121734805b35(IQzoneAdProvider.this.adView, IQzoneAdProvider.this.adManager.getActivity());
                    IQzoneAdProvider.this.adReceivedLock.lock();
                    try {
                        IQzoneAdProvider.this.adReceivedCond.signal();
                    } finally {
                        IQzoneAdProvider.this.adReceivedLock.unlock();
                    }
                }
            });
            this.adReceivedCond.await();
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        return (View) safedk_IQzoneBannerView_getParent_6352903c927518c56e9d8a0ef5c91482(this.adView);
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        Logger.debug(TAG, "requestFreshAd");
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        this.adReceivedLock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.IQzoneAdProvider.2
                public static void safedk_IQzoneBannerView_loadAd_8784d11119a13c8db13c57962bacde3a(IQzoneBannerView p0, String p1, int p2, AdEventsListener p3) {
                    com.safedk.android.utils.Logger.d("IQzone|SafeDK: Call> Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
                    if (DexBridge.isSDKEnabled("com.IQzone")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
                        p0.loadAd(p1, p2, p3);
                        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    safedk_IQzoneBannerView_loadAd_8784d11119a13c8db13c57962bacde3a(IQzoneAdProvider.this.adView, IQzoneAdProvider.this.getId(IQzoneAdProvider.this.adManager.runAdsInTestMode()), 0, IQzoneAdProvider.this);
                }
            });
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        return 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getId(boolean isTestMode) {
        return isTestMode ? AdParams.IQzone.testBannerID : getGridParams().placement;
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adLoaded() {
        Logger.debug(TAG, "onAdLoaded");
        this.adReceivedLock.lock();
        try {
            this.lastAdReceived = System.currentTimeMillis();
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adImpression() {
        Logger.debug(TAG, "onImpression");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adFailedToLoad() {
        Logger.debug(TAG, "adFailedToLoad");
        this.failReason = "fail-nofill";
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoStarted() {
        Logger.debug(TAG, "videoStarted");
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void videoCompleted(boolean value) {
        Logger.debug(TAG, "videoCompleted: %s", (Object) Boolean.valueOf(value));
    }

    @Override // com.p002iqzone.android.AdEventsListener
    public void adDismissed() {
        Logger.debug(TAG, "adDismissed");
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String placement = AdParams.IQzone.bannerID;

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
