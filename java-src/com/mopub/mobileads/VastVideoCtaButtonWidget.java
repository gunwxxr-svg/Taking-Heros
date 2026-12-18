package com.mopub.mobileads;

import android.content.Context;
import android.content.res.Configuration;
import android.support.annotation.NonNull;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.resource.CtaButtonDrawable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class VastVideoCtaButtonWidget extends ImageView {

    @NonNull
    private CtaButtonDrawable mCtaButtonDrawable;
    private boolean mHasClickthroughUrl;
    private boolean mHasCompanionAd;
    private boolean mHasSocialActions;
    private boolean mIsVideoComplete;
    private boolean mIsVideoSkippable;

    @NonNull
    private final RelativeLayout.LayoutParams mLandscapeLayoutParams;

    @NonNull
    private final RelativeLayout.LayoutParams mPortraitLayoutParams;

    /* JADX WARN: Illegal instructions before constructor call */
    public VastVideoCtaButtonWidget(@NonNull Context context, int videoViewId, boolean hasCompanionAd, boolean hasClickthroughUrl) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;-><init>(Landroid/content/Context;IZZ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, videoViewId, hasCompanionAd, hasClickthroughUrl, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;-><init>(Landroid/content/Context;IZZ)V");
    }

    private void updateLayoutAndVisibility() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->updateLayoutAndVisibility()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->updateLayoutAndVisibility()V");
            safedk_VastVideoCtaButtonWidget_updateLayoutAndVisibility_c5d81d596ff20c7f342eac8163144c8e();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->updateLayoutAndVisibility()V");
        }
    }

    @VisibleForTesting
    @Deprecated
    String getCtaText() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->getCtaText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->getCtaText()Ljava/lang/String;");
        String strSafedk_VastVideoCtaButtonWidget_getCtaText_3a1adc8bb6ef979246a804e9a2c3d731 = safedk_VastVideoCtaButtonWidget_getCtaText_3a1adc8bb6ef979246a804e9a2c3d731();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->getCtaText()Ljava/lang/String;");
        return strSafedk_VastVideoCtaButtonWidget_getCtaText_3a1adc8bb6ef979246a804e9a2c3d731;
    }

    boolean getHasSocialActions() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->getHasSocialActions()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->getHasSocialActions()Z");
        boolean zSafedk_VastVideoCtaButtonWidget_getHasSocialActions_bdba7c3a8c581f4f0c5cbc94aa0bb16d = safedk_VastVideoCtaButtonWidget_getHasSocialActions_bdba7c3a8c581f4f0c5cbc94aa0bb16d();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->getHasSocialActions()Z");
        return zSafedk_VastVideoCtaButtonWidget_getHasSocialActions_bdba7c3a8c581f4f0c5cbc94aa0bb16d;
    }

    @VisibleForTesting
    @Deprecated
    boolean hasLandscapeLayoutParams() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->hasLandscapeLayoutParams()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->hasLandscapeLayoutParams()Z");
        boolean zSafedk_VastVideoCtaButtonWidget_hasLandscapeLayoutParams_006c3e2c6cf80f317a4372a7f4e180f8 = safedk_VastVideoCtaButtonWidget_hasLandscapeLayoutParams_006c3e2c6cf80f317a4372a7f4e180f8();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->hasLandscapeLayoutParams()Z");
        return zSafedk_VastVideoCtaButtonWidget_hasLandscapeLayoutParams_006c3e2c6cf80f317a4372a7f4e180f8;
    }

    @VisibleForTesting
    @Deprecated
    boolean hasPortraitLayoutParams() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->hasPortraitLayoutParams()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->hasPortraitLayoutParams()Z");
        boolean zSafedk_VastVideoCtaButtonWidget_hasPortraitLayoutParams_099573e80d9a882fa3c6a5e09442f351 = safedk_VastVideoCtaButtonWidget_hasPortraitLayoutParams_099573e80d9a882fa3c6a5e09442f351();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->hasPortraitLayoutParams()Z");
        return zSafedk_VastVideoCtaButtonWidget_hasPortraitLayoutParams_099573e80d9a882fa3c6a5e09442f351;
    }

    void notifyVideoComplete() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->notifyVideoComplete()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->notifyVideoComplete()V");
            safedk_VastVideoCtaButtonWidget_notifyVideoComplete_1db5a2fa122ee8f932a8cf049598b592();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->notifyVideoComplete()V");
        }
    }

    void notifyVideoSkippable() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->notifyVideoSkippable()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->notifyVideoSkippable()V");
            safedk_VastVideoCtaButtonWidget_notifyVideoSkippable_1b3a2b2686509c8314745ca795af054c();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->notifyVideoSkippable()V");
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onConfigurationChanged(newConfig);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_VastVideoCtaButtonWidget_onConfigurationChanged_d86db42a92f9f4cec86f5cce58401112(newConfig);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    void setHasSocialActions(boolean hasSocialActions) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->setHasSocialActions(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->setHasSocialActions(Z)V");
            safedk_VastVideoCtaButtonWidget_setHasSocialActions_794b33cce6e7402e1354176dbbb3301c(hasSocialActions);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->setHasSocialActions(Z)V");
        }
    }

    void updateCtaText(@NonNull String customCtaText) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->updateCtaText(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->updateCtaText(Ljava/lang/String;)V");
            safedk_VastVideoCtaButtonWidget_updateCtaText_1defeb44abe2a6c7951ff79e529c2aaf(customCtaText);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoCtaButtonWidget;->updateCtaText(Ljava/lang/String;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastVideoCtaButtonWidget(Context p1, int p2, boolean p3, boolean p4, StartTimeStats p5) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoCtaButtonWidget;-><init>(Landroid/content/Context;IZZ)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastVideoCtaButtonWidget;-><init>(Landroid/content/Context;IZZ)V")) {
            return;
        }
        super(p1);
        this.mHasCompanionAd = p3;
        this.mHasClickthroughUrl = p4;
        this.mHasSocialActions = false;
        setId((int) Utils.generateUniqueId());
        int width = Dips.dipsToIntPixels(150.0f, p1);
        int height = Dips.dipsToIntPixels(38.0f, p1);
        int margin = Dips.dipsToIntPixels(16.0f, p1);
        this.mCtaButtonDrawable = new CtaButtonDrawable(p1);
        setImageDrawable(this.mCtaButtonDrawable);
        this.mLandscapeLayoutParams = new RelativeLayout.LayoutParams(width, height);
        this.mLandscapeLayoutParams.setMargins(margin, margin, margin, margin);
        this.mLandscapeLayoutParams.addRule(8, p2);
        this.mLandscapeLayoutParams.addRule(7, p2);
        this.mPortraitLayoutParams = new RelativeLayout.LayoutParams(width, height);
        this.mPortraitLayoutParams.setMargins(margin, margin, margin, margin);
        this.mPortraitLayoutParams.addRule(12);
        this.mPortraitLayoutParams.addRule(11);
        updateLayoutAndVisibility();
    }

    protected void safedk_VastVideoCtaButtonWidget_onConfigurationChanged_d86db42a92f9f4cec86f5cce58401112(Configuration p0) {
        super.onConfigurationChanged(p0);
        updateLayoutAndVisibility();
    }

    void safedk_VastVideoCtaButtonWidget_updateCtaText_1defeb44abe2a6c7951ff79e529c2aaf(String p0) {
        this.mCtaButtonDrawable.setCtaText(p0);
    }

    void safedk_VastVideoCtaButtonWidget_setHasSocialActions_794b33cce6e7402e1354176dbbb3301c(boolean p0) {
        this.mHasSocialActions = p0;
    }

    boolean safedk_VastVideoCtaButtonWidget_getHasSocialActions_bdba7c3a8c581f4f0c5cbc94aa0bb16d() {
        return this.mHasSocialActions;
    }

    void safedk_VastVideoCtaButtonWidget_notifyVideoSkippable_1b3a2b2686509c8314745ca795af054c() {
        this.mIsVideoSkippable = true;
        updateLayoutAndVisibility();
    }

    void safedk_VastVideoCtaButtonWidget_notifyVideoComplete_1db5a2fa122ee8f932a8cf049598b592() {
        this.mIsVideoSkippable = true;
        this.mIsVideoComplete = true;
        updateLayoutAndVisibility();
    }

    private void safedk_VastVideoCtaButtonWidget_updateLayoutAndVisibility_c5d81d596ff20c7f342eac8163144c8e() {
        if (!this.mHasClickthroughUrl) {
            setVisibility(8);
            return;
        }
        if (!this.mIsVideoSkippable) {
            setVisibility(4);
            return;
        }
        if (this.mIsVideoComplete && this.mHasCompanionAd && !this.mHasSocialActions) {
            setVisibility(8);
            return;
        }
        int currentOrientation = getResources().getConfiguration().orientation;
        switch (currentOrientation) {
            case 0:
                MoPubLog.d("Screen orientation undefined: CTA button widget defaulting to portrait layout");
                setLayoutParams(this.mPortraitLayoutParams);
                break;
            case 1:
                setLayoutParams(this.mPortraitLayoutParams);
                break;
            case 2:
                setLayoutParams(this.mLandscapeLayoutParams);
                break;
            case 3:
                MoPubLog.d("Screen orientation is deprecated ORIENTATION_SQUARE: CTA button widget defaulting to portrait layout");
                setLayoutParams(this.mPortraitLayoutParams);
                break;
            default:
                MoPubLog.d("Unrecognized screen orientation: CTA button widget defaulting to portrait layout");
                setLayoutParams(this.mPortraitLayoutParams);
                break;
        }
        setVisibility(0);
    }

    @VisibleForTesting
    @Deprecated
    String safedk_VastVideoCtaButtonWidget_getCtaText_3a1adc8bb6ef979246a804e9a2c3d731() {
        return this.mCtaButtonDrawable.getCtaText();
    }

    @VisibleForTesting
    @Deprecated
    boolean safedk_VastVideoCtaButtonWidget_hasPortraitLayoutParams_099573e80d9a882fa3c6a5e09442f351() {
        return getLayoutParams().equals(this.mPortraitLayoutParams);
    }

    @VisibleForTesting
    @Deprecated
    boolean safedk_VastVideoCtaButtonWidget_hasLandscapeLayoutParams_006c3e2c6cf80f317a4372a7f4e180f8() {
        return getLayoutParams().equals(this.mLandscapeLayoutParams);
    }
}
