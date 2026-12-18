package com.ironsource.mediationsdk;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.ironsource.eventsmodule.EventData;
import com.ironsource.mediationsdk.events.InterstitialEventsManager;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.BannerLayoutListener;
import com.ironsource.mediationsdk.sdk.BannerListener;
import com.ironsource.mediationsdk.sdk.BannerManagerListener;
import com.ironsource.mediationsdk.utils.CappingManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class IronSourceBannerLayout extends FrameLayout implements BannerLayoutListener {
    private boolean isAdLoaded;
    private boolean isDestroyed;
    private boolean isImpressionReported;
    private Activity mActivity;
    private BannerListener mBannerListener;
    private BannerManagerListener mBannerManager;
    private View mBannerView;
    private BannerSmash mCurrentlyDisplayedSmash;
    private boolean mIsBannerDisplayed;
    private String mPlacementName;
    private EBannerSize mSize;
    private BannerSmash mSmash;

    /* JADX WARN: Illegal instructions before constructor call */
    public IronSourceBannerLayout(Activity activity, EBannerSize size, BannerManagerListener bannerManager) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;-><init>(Landroid/app/Activity;Lcom/ironsource/mediationsdk/EBannerSize;Lcom/ironsource/mediationsdk/sdk/BannerManagerListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, size, bannerManager, startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;-><init>(Landroid/app/Activity;Lcom/ironsource/mediationsdk/EBannerSize;Lcom/ironsource/mediationsdk/sdk/BannerManagerListener;)V");
    }

    static /* synthetic */ boolean access$000(IronSourceBannerLayout x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->access$000(Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->access$000(Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)Z");
        boolean z = x0.isAdLoaded;
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->access$000(Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)Z");
        return z;
    }

    static /* synthetic */ void access$100(IronSourceBannerLayout x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->access$100(Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->access$100(Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)V");
            x0.reportFirstBannerImpression();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->access$100(Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void reportFirstBannerImpression() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->reportFirstBannerImpression()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->reportFirstBannerImpression()V");
            safedk_IronSourceBannerLayout_reportFirstBannerImpression_9bc1a295c2634d6b6fa75b650335ded3();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->reportFirstBannerImpression()V");
        }
    }

    private synchronized void resetBannerImpression() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->resetBannerImpression()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->resetBannerImpression()V");
            safedk_IronSourceBannerLayout_resetBannerImpression_656755fc5b227b1850bb6d4e1dd0d371();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->resetBannerImpression()V");
        }
    }

    private boolean shoudIgnoreThisCallback(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->shoudIgnoreThisCallback(Lcom/ironsource/mediationsdk/BannerSmash;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->shoudIgnoreThisCallback(Lcom/ironsource/mediationsdk/BannerSmash;)Z");
        boolean zSafedk_IronSourceBannerLayout_shoudIgnoreThisCallback_6287f04cd2a2049dda2f3e19b24cc736 = safedk_IronSourceBannerLayout_shoudIgnoreThisCallback_6287f04cd2a2049dda2f3e19b24cc736(smash);
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->shoudIgnoreThisCallback(Lcom/ironsource/mediationsdk/BannerSmash;)Z");
        return zSafedk_IronSourceBannerLayout_shoudIgnoreThisCallback_6287f04cd2a2049dda2f3e19b24cc736;
    }

    public void addViewWithFrameLayoutParams(View adView, FrameLayout.LayoutParams layoutParams) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->addViewWithFrameLayoutParams(Landroid/view/View;Landroid/widget/FrameLayout$LayoutParams;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->addViewWithFrameLayoutParams(Landroid/view/View;Landroid/widget/FrameLayout$LayoutParams;)V");
            safedk_IronSourceBannerLayout_addViewWithFrameLayoutParams_eeca6e63950899529e46a9605bfc3651(adView, layoutParams);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->addViewWithFrameLayoutParams(Landroid/view/View;Landroid/widget/FrameLayout$LayoutParams;)V");
        }
    }

    public void bindSmash(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->bindSmash(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->bindSmash(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_bindSmash_c0d9c839a89c9bece9c887ddb6f061fd(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->bindSmash(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    public void clearSmash() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->clearSmash()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->clearSmash()V");
            safedk_IronSourceBannerLayout_clearSmash_21d5c3478b30f314e9b46c021480818e();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->clearSmash()V");
        }
    }

    protected void destroyBanner() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->destroyBanner()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->destroyBanner()V");
            safedk_IronSourceBannerLayout_destroyBanner_2d67b4c2ce8d3a7d8247c38ce79be21d();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->destroyBanner()V");
        }
    }

    public Activity getActivity() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getActivity()Landroid/app/Activity;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Activity) DexBridge.generateEmptyObject("Landroid/app/Activity;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getActivity()Landroid/app/Activity;");
        Activity activitySafedk_IronSourceBannerLayout_getActivity_07a8ee0915e5e958b19ef92244e24579 = safedk_IronSourceBannerLayout_getActivity_07a8ee0915e5e958b19ef92244e24579();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getActivity()Landroid/app/Activity;");
        return activitySafedk_IronSourceBannerLayout_getActivity_07a8ee0915e5e958b19ef92244e24579;
    }

    public BannerListener getBannerListener() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getBannerListener()Lcom/ironsource/mediationsdk/sdk/BannerListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getBannerListener()Lcom/ironsource/mediationsdk/sdk/BannerListener;");
        BannerListener bannerListenerSafedk_IronSourceBannerLayout_getBannerListener_da342bd756b933e147afbda484c1a98c = safedk_IronSourceBannerLayout_getBannerListener_da342bd756b933e147afbda484c1a98c();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getBannerListener()Lcom/ironsource/mediationsdk/sdk/BannerListener;");
        return bannerListenerSafedk_IronSourceBannerLayout_getBannerListener_da342bd756b933e147afbda484c1a98c;
    }

    public View getBannerView() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getBannerView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getBannerView()Landroid/view/View;");
        View viewSafedk_IronSourceBannerLayout_getBannerView_8c9ecb0bcbe69828ed5314b938390491 = safedk_IronSourceBannerLayout_getBannerView_8c9ecb0bcbe69828ed5314b938390491();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getBannerView()Landroid/view/View;");
        return viewSafedk_IronSourceBannerLayout_getBannerView_8c9ecb0bcbe69828ed5314b938390491;
    }

    public String getPlacementName() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getPlacementName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getPlacementName()Ljava/lang/String;");
        String strSafedk_IronSourceBannerLayout_getPlacementName_feeacc23c5fcd73d303118ab317ec3ad = safedk_IronSourceBannerLayout_getPlacementName_feeacc23c5fcd73d303118ab317ec3ad();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getPlacementName()Ljava/lang/String;");
        return strSafedk_IronSourceBannerLayout_getPlacementName_feeacc23c5fcd73d303118ab317ec3ad;
    }

    public EBannerSize getSize() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getSize()Lcom/ironsource/mediationsdk/EBannerSize;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (EBannerSize) DexBridge.generateEmptyObject("Lcom/ironsource/mediationsdk/EBannerSize;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getSize()Lcom/ironsource/mediationsdk/EBannerSize;");
        EBannerSize eBannerSizeSafedk_IronSourceBannerLayout_getSize_fcbfd8baabeb5c2ef495bac6887434c6 = safedk_IronSourceBannerLayout_getSize_fcbfd8baabeb5c2ef495bac6887434c6();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->getSize()Lcom/ironsource/mediationsdk/EBannerSize;");
        return eBannerSizeSafedk_IronSourceBannerLayout_getSize_fcbfd8baabeb5c2ef495bac6887434c6;
    }

    public boolean isDestroyed() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->isDestroyed()Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->isDestroyed()Z");
        boolean zSafedk_IronSourceBannerLayout_isDestroyed_0a1ff63cc503d7117ee70cbe08be589d = safedk_IronSourceBannerLayout_isDestroyed_0a1ff63cc503d7117ee70cbe08be589d();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->isDestroyed()Z");
        return zSafedk_IronSourceBannerLayout_isDestroyed_0a1ff63cc503d7117ee70cbe08be589d;
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdClicked(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdClicked(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdClicked(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdClicked_5a9c1a9aeb283ad3ecafca75363b9597(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdClicked(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdLeftApplication(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLeftApplication(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLeftApplication(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdLeftApplication_522bd1bb5508784ad2b5fd171c11873b(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLeftApplication(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdLoadFailed(IronSourceError error, BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdLoadFailed_c98191fb028c4c0f8854f1d72a4058e4(error, smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdLoaded(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLoaded(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLoaded(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdLoaded_fe88dff9874cb35ea08c00acfd7229d5(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdLoaded(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdReloadFailed(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdReloadFailed(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdReloadFailed(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdReloadFailed_ca4750c568035bd4573d49783cc5a5cb(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdReloadFailed(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdReloaded(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdReloaded(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdReloaded(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdReloaded_fd42c2e085a1f4fc951d60d707cf1a61(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdReloaded(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdScreenDismissed(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdScreenDismissed(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdScreenDismissed(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdScreenDismissed_de8f120614ae1f6df77bb1cb948e3a8e(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdScreenDismissed(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerLayoutListener
    public void onBannerAdScreenPresented(BannerSmash smash) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdScreenPresented(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdScreenPresented(Lcom/ironsource/mediationsdk/BannerSmash;)V");
            safedk_IronSourceBannerLayout_onBannerAdScreenPresented_193b554c39805efae2bec07c035cd451(smash);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->onBannerAdScreenPresented(Lcom/ironsource/mediationsdk/BannerSmash;)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.e)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void removeBannerListener() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->removeBannerListener()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->removeBannerListener()V");
            safedk_IronSourceBannerLayout_removeBannerListener_6910172a6e58b3c334a01d8d2d8c9508();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->removeBannerListener()V");
        }
    }

    public void setBannerListener(BannerListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->setBannerListener(Lcom/ironsource/mediationsdk/sdk/BannerListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->setBannerListener(Lcom/ironsource/mediationsdk/sdk/BannerListener;)V");
            safedk_IronSourceBannerLayout_setBannerListener_8ea593e7547a758069499c20732c5563(listener);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->setBannerListener(Lcom/ironsource/mediationsdk/sdk/BannerListener;)V");
        }
    }

    public void setPlacementName(String placementName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->setPlacementName(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->setPlacementName(Ljava/lang/String;)V");
            safedk_IronSourceBannerLayout_setPlacementName_6b70678971531720ab4f84f2c8ecf1ff(placementName);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSourceBannerLayout;->setPlacementName(Ljava/lang/String;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IronSourceBannerLayout(Activity p1, EBannerSize p2, BannerManagerListener p3, StartTimeStats p4) {
        super(p1);
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSourceBannerLayout;-><init>(Landroid/app/Activity;Lcom/ironsource/mediationsdk/EBannerSize;Lcom/ironsource/mediationsdk/sdk/BannerManagerListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/mediationsdk/IronSourceBannerLayout;-><init>(Landroid/app/Activity;Lcom/ironsource/mediationsdk/EBannerSize;Lcom/ironsource/mediationsdk/sdk/BannerManagerListener;)V")) {
            return;
        }
        super(p1);
        this.mCurrentlyDisplayedSmash = null;
        this.isImpressionReported = false;
        this.isAdLoaded = false;
        this.isDestroyed = false;
        this.mIsBannerDisplayed = false;
        this.mBannerManager = p3;
        this.mActivity = p1;
        this.mSize = p2 == null ? EBannerSize.BANNER : p2;
    }

    public void safedk_IronSourceBannerLayout_bindSmash_c0d9c839a89c9bece9c887ddb6f061fd(BannerSmash p0) {
        this.mSmash = p0;
        resetBannerImpression();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ironsource.mediationsdk.IronSourceBannerLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (IronSourceBannerLayout.this.isShown()) {
                    if (Build.VERSION.SDK_INT < 16) {
                        IronSourceBannerLayout.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    } else {
                        IronSourceBannerLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                    if (IronSourceBannerLayout.access$000(IronSourceBannerLayout.this)) {
                        IronSourceBannerLayout.access$100(IronSourceBannerLayout.this);
                    }
                }
            }
        });
    }

    public void safedk_IronSourceBannerLayout_onBannerAdReloaded_fd42c2e085a1f4fc951d60d707cf1a61(BannerSmash p0) {
        if (this.mBannerManager != null) {
            this.mBannerManager.onBannerAdReloaded(p0);
        }
    }

    public void safedk_IronSourceBannerLayout_onBannerAdReloadFailed_ca4750c568035bd4573d49783cc5a5cb(BannerSmash p0) {
        if (this.mBannerManager != null) {
            this.mBannerManager.onBannerAdReloadFailed(null, p0);
        }
    }

    protected void safedk_IronSourceBannerLayout_destroyBanner_2d67b4c2ce8d3a7d8247c38ce79be21d() {
        this.isDestroyed = true;
        if (this.mSmash != null) {
            this.mSmash.destroyBanner(this);
        }
        resetBannerImpression();
        this.mBannerManager = null;
        this.mBannerListener = null;
        this.mActivity = null;
        this.mSize = null;
        this.mPlacementName = null;
        this.mBannerView = null;
    }

    public boolean safedk_IronSourceBannerLayout_isDestroyed_0a1ff63cc503d7117ee70cbe08be589d() {
        return this.isDestroyed;
    }

    public View safedk_IronSourceBannerLayout_getBannerView_8c9ecb0bcbe69828ed5314b938390491() {
        return this.mBannerView;
    }

    public Activity safedk_IronSourceBannerLayout_getActivity_07a8ee0915e5e958b19ef92244e24579() {
        return this.mActivity;
    }

    public EBannerSize safedk_IronSourceBannerLayout_getSize_fcbfd8baabeb5c2ef495bac6887434c6() {
        return this.mSize;
    }

    public String safedk_IronSourceBannerLayout_getPlacementName_feeacc23c5fcd73d303118ab317ec3ad() {
        return this.mPlacementName;
    }

    public void safedk_IronSourceBannerLayout_setPlacementName_6b70678971531720ab4f84f2c8ecf1ff(String p0) {
        this.mPlacementName = p0;
    }

    public void safedk_IronSourceBannerLayout_setBannerListener_8ea593e7547a758069499c20732c5563(BannerListener p0) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setBannerListener()", 1);
        this.mBannerListener = p0;
    }

    public void safedk_IronSourceBannerLayout_removeBannerListener_6910172a6e58b3c334a01d8d2d8c9508() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "removeBannerListener()", 1);
        this.mBannerListener = null;
    }

    public BannerListener safedk_IronSourceBannerLayout_getBannerListener_da342bd756b933e147afbda484c1a98c() {
        return this.mBannerListener;
    }

    public void safedk_IronSourceBannerLayout_onBannerAdLoaded_fe88dff9874cb35ea08c00acfd7229d5(BannerSmash p0) {
        if (this.mCurrentlyDisplayedSmash != null && this.mCurrentlyDisplayedSmash != p0) {
            this.mCurrentlyDisplayedSmash.destroyBanner(this);
        }
        this.mCurrentlyDisplayedSmash = p0;
        if (!shoudIgnoreThisCallback(p0) && !this.isAdLoaded) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onBannerAdLoaded() | internal | adapter: " + p0.getName(), 0);
            this.isAdLoaded = true;
            if (isShown()) {
                reportFirstBannerImpression();
            }
            if (this.mBannerManager != null) {
                this.mBannerManager.onBannerAdLoaded(p0);
            }
            if (this.mBannerListener != null && !this.mIsBannerDisplayed) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onBannerAdLoaded()", 1);
                this.mBannerListener.onBannerAdLoaded();
            }
            this.mIsBannerDisplayed = true;
        }
    }

    public void safedk_IronSourceBannerLayout_onBannerAdLoadFailed_c98191fb028c4c0f8854f1d72a4058e4(IronSourceError p0, BannerSmash p1) {
        if (this.mIsBannerDisplayed) {
            this.mBannerManager.onBannerAdReloadFailed(p0, p1);
            return;
        }
        if (!shoudIgnoreThisCallback(p1)) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onBannerAdLoadFailed() | internal | adapter: " + p1.getName(), 0);
            this.mSmash = null;
            try {
                if (this.mBannerView != null) {
                    removeView(this.mBannerView);
                    this.mBannerView = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            p1.destroyBanner(this);
            JSONObject data = IronSourceUtils.getProviderAdditionalData(p1, false);
            try {
                int bannerSizeData = getSize().getValue();
                data.put("status", "false");
                data.put(IronSourceConstants.ERROR_CODE_KEY, p0.getErrorCode());
                data.put("bannerAdSize", bannerSizeData);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            EventData event = new EventData(IronSourceConstants.BANNER_AD_READY_RESULT, data);
            InterstitialEventsManager.getInstance().log(event);
            if (this.mBannerManager != null) {
                this.mBannerManager.onBannerAdLoadFailed(p0, p1);
            }
        }
    }

    public void safedk_IronSourceBannerLayout_onBannerAdClicked_5a9c1a9aeb283ad3ecafca75363b9597(BannerSmash p0) {
        if (!shoudIgnoreThisCallback(p0)) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onBannerAdClicked() | internal | adapter: " + p0.getName(), 0);
            JSONObject data = IronSourceUtils.getProviderAdditionalData(p0, false);
            try {
                int bannerSizeData = getSize().getValue();
                data.put("bannerAdSize", bannerSizeData);
            } catch (Exception e) {
                e.printStackTrace();
            }
            EventData event = new EventData(IronSourceConstants.BANNER_AD_CLICKED, data);
            InterstitialEventsManager.getInstance().log(event);
            if (this.mBannerListener != null) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onBannerAdClicked()", 1);
                this.mBannerListener.onBannerAdClicked();
            }
        }
    }

    public void safedk_IronSourceBannerLayout_onBannerAdScreenPresented_193b554c39805efae2bec07c035cd451(BannerSmash p0) {
        if (!shoudIgnoreThisCallback(p0)) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onBannerAdScreenPresented() | internal | adapter: " + p0.getName(), 0);
            if (this.mBannerListener != null) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onBannerAdScreenPresented()", 1);
                this.mBannerListener.onBannerAdScreenPresented();
            }
        }
    }

    public void safedk_IronSourceBannerLayout_onBannerAdScreenDismissed_de8f120614ae1f6df77bb1cb948e3a8e(BannerSmash p0) {
        if (!shoudIgnoreThisCallback(p0)) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onBannerAdScreenDismissed() | internal | adapter: " + p0.getName(), 0);
            if (this.mBannerListener != null) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onBannerAdScreenDismissed()", 1);
                this.mBannerListener.onBannerAdScreenDismissed();
            }
        }
    }

    public void safedk_IronSourceBannerLayout_onBannerAdLeftApplication_522bd1bb5508784ad2b5fd171c11873b(BannerSmash p0) {
        if (!shoudIgnoreThisCallback(p0)) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onBannerAdLeftApplication() | internal | adapter: " + p0.getName(), 0);
            if (this.mBannerListener != null) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onBannerAdLeftApplication()", 1);
                this.mBannerListener.onBannerAdLeftApplication();
            }
        }
    }

    private boolean safedk_IronSourceBannerLayout_shoudIgnoreThisCallback_6287f04cd2a2049dda2f3e19b24cc736(BannerSmash p0) {
        return this.mSmash == null || p0 == null || !this.mSmash.getName().equals(p0.getName());
    }

    private void safedk_IronSourceBannerLayout_resetBannerImpression_656755fc5b227b1850bb6d4e1dd0d371() {
        synchronized (this) {
            this.isImpressionReported = false;
            this.isAdLoaded = false;
        }
    }

    private void safedk_IronSourceBannerLayout_reportFirstBannerImpression_9bc1a295c2634d6b6fa75b650335ded3() {
        synchronized (this) {
            if (!this.isImpressionReported) {
                this.isImpressionReported = true;
                CappingManager.incrementShowCounter(this.mActivity, this.mPlacementName);
                if (this.mBannerManager != null && this.mSmash != null) {
                    this.mBannerManager.onFirstBannerImpression(this, this.mSmash);
                }
            }
        }
    }

    public void safedk_IronSourceBannerLayout_addViewWithFrameLayoutParams_eeca6e63950899529e46a9605bfc3651(View p0, FrameLayout.LayoutParams p1) {
        removeAllViews();
        this.mBannerView = p0;
        if (p0 != null) {
            addView(p0, 0, p1);
        }
    }

    public void safedk_IronSourceBannerLayout_clearSmash_21d5c3478b30f314e9b46c021480818e() {
        if (this.mCurrentlyDisplayedSmash != null) {
            this.mCurrentlyDisplayedSmash.destroyBanner(this);
        }
    }
}
