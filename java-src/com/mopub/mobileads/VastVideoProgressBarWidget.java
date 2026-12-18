package com.mopub.mobileads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.resource.ProgressBarDrawable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class VastVideoProgressBarWidget extends ImageView {

    @NonNull
    private ProgressBarDrawable mProgressBarDrawable;
    private final int mProgressBarHeight;

    /* JADX WARN: Illegal instructions before constructor call */
    public VastVideoProgressBarWidget(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;-><init>(Landroid/content/Context;)V");
    }

    public void calibrateAndMakeVisible(int duration, int skipOffset) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;->calibrateAndMakeVisible(II)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoProgressBarWidget;->calibrateAndMakeVisible(II)V");
            safedk_VastVideoProgressBarWidget_calibrateAndMakeVisible_9c682ef8faeda1207a95d82de4a5c056(duration, skipOffset);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;->calibrateAndMakeVisible(II)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    ProgressBarDrawable getImageViewDrawable() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;->getImageViewDrawable()Lcom/mopub/mobileads/resource/ProgressBarDrawable;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (ProgressBarDrawable) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/resource/ProgressBarDrawable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoProgressBarWidget;->getImageViewDrawable()Lcom/mopub/mobileads/resource/ProgressBarDrawable;");
        ProgressBarDrawable progressBarDrawableSafedk_VastVideoProgressBarWidget_getImageViewDrawable_8fc7c2643300a5a12ff92a30a80a4517 = safedk_VastVideoProgressBarWidget_getImageViewDrawable_8fc7c2643300a5a12ff92a30a80a4517();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;->getImageViewDrawable()Lcom/mopub/mobileads/resource/ProgressBarDrawable;");
        return progressBarDrawableSafedk_VastVideoProgressBarWidget_getImageViewDrawable_8fc7c2643300a5a12ff92a30a80a4517;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void reset() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;->reset()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoProgressBarWidget;->reset()V");
            safedk_VastVideoProgressBarWidget_reset_5676688255a693ae465caa4a78eefb0b();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;->reset()V");
        }
    }

    public void setAnchorId(int anchorId) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;->setAnchorId(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoProgressBarWidget;->setAnchorId(I)V");
            safedk_VastVideoProgressBarWidget_setAnchorId_2ff3665917f8f4e8f94228fa8a57bfb6(anchorId);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;->setAnchorId(I)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    void setImageViewDrawable(@NonNull ProgressBarDrawable drawable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;->setImageViewDrawable(Lcom/mopub/mobileads/resource/ProgressBarDrawable;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoProgressBarWidget;->setImageViewDrawable(Lcom/mopub/mobileads/resource/ProgressBarDrawable;)V");
            safedk_VastVideoProgressBarWidget_setImageViewDrawable_ac8b3ac04d4043e5a850b7eba35fa7ba(drawable);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;->setImageViewDrawable(Lcom/mopub/mobileads/resource/ProgressBarDrawable;)V");
        }
    }

    public void updateProgress(int progress) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;->updateProgress(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoProgressBarWidget;->updateProgress(I)V");
            safedk_VastVideoProgressBarWidget_updateProgress_99d7506874bf9ee1e7596de84c51da52(progress);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoProgressBarWidget;->updateProgress(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastVideoProgressBarWidget(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoProgressBarWidget;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastVideoProgressBarWidget;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setId((int) Utils.generateUniqueId());
        this.mProgressBarDrawable = new ProgressBarDrawable(p1);
        setImageDrawable(this.mProgressBarDrawable);
        this.mProgressBarHeight = Dips.dipsToIntPixels(4.0f, p1);
    }

    public void safedk_VastVideoProgressBarWidget_setAnchorId_2ff3665917f8f4e8f94228fa8a57bfb6(int p0) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.mProgressBarHeight);
        layoutParams.addRule(8, p0);
        setLayoutParams(layoutParams);
    }

    public void safedk_VastVideoProgressBarWidget_calibrateAndMakeVisible_9c682ef8faeda1207a95d82de4a5c056(int p0, int p1) {
        this.mProgressBarDrawable.setDurationAndSkipOffset(p0, p1);
        setVisibility(0);
    }

    public void safedk_VastVideoProgressBarWidget_updateProgress_99d7506874bf9ee1e7596de84c51da52(int p0) {
        this.mProgressBarDrawable.setProgress(p0);
    }

    public void safedk_VastVideoProgressBarWidget_reset_5676688255a693ae465caa4a78eefb0b() {
        this.mProgressBarDrawable.reset();
        this.mProgressBarDrawable.setProgress(0);
    }

    @VisibleForTesting
    @Deprecated
    ProgressBarDrawable safedk_VastVideoProgressBarWidget_getImageViewDrawable_8fc7c2643300a5a12ff92a30a80a4517() {
        return this.mProgressBarDrawable;
    }

    @VisibleForTesting
    @Deprecated
    void safedk_VastVideoProgressBarWidget_setImageViewDrawable_ac8b3ac04d4043e5a850b7eba35fa7ba(ProgressBarDrawable p0) {
        this.mProgressBarDrawable = p0;
    }
}
