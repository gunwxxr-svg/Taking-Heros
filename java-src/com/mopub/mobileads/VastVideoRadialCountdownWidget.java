package com.mopub.mobileads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.resource.RadialCountdownDrawable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class VastVideoRadialCountdownWidget extends ImageView {
    private int mLastProgressMilliseconds;

    @NonNull
    private RadialCountdownDrawable mRadialCountdownDrawable;

    /* JADX WARN: Illegal instructions before constructor call */
    public VastVideoRadialCountdownWidget(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;-><init>(Landroid/content/Context;)V");
    }

    public void calibrateAndMakeVisible(int initialCountdownMilliseconds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->calibrateAndMakeVisible(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->calibrateAndMakeVisible(I)V");
            safedk_VastVideoRadialCountdownWidget_calibrateAndMakeVisible_71b4d5874e31c777eab019db759764a6(initialCountdownMilliseconds);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->calibrateAndMakeVisible(I)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    public RadialCountdownDrawable getImageViewDrawable() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->getImageViewDrawable()Lcom/mopub/mobileads/resource/RadialCountdownDrawable;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (RadialCountdownDrawable) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/resource/RadialCountdownDrawable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->getImageViewDrawable()Lcom/mopub/mobileads/resource/RadialCountdownDrawable;");
        RadialCountdownDrawable radialCountdownDrawableSafedk_VastVideoRadialCountdownWidget_getImageViewDrawable_4c88f908aedbf1e3fa24383cbec7aa8b = safedk_VastVideoRadialCountdownWidget_getImageViewDrawable_4c88f908aedbf1e3fa24383cbec7aa8b();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->getImageViewDrawable()Lcom/mopub/mobileads/resource/RadialCountdownDrawable;");
        return radialCountdownDrawableSafedk_VastVideoRadialCountdownWidget_getImageViewDrawable_4c88f908aedbf1e3fa24383cbec7aa8b;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @VisibleForTesting
    @Deprecated
    public void setImageViewDrawable(RadialCountdownDrawable drawable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->setImageViewDrawable(Lcom/mopub/mobileads/resource/RadialCountdownDrawable;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->setImageViewDrawable(Lcom/mopub/mobileads/resource/RadialCountdownDrawable;)V");
            safedk_VastVideoRadialCountdownWidget_setImageViewDrawable_ab0c9694d19686c18b62fce728ffa48b(drawable);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->setImageViewDrawable(Lcom/mopub/mobileads/resource/RadialCountdownDrawable;)V");
        }
    }

    public void updateCountdownProgress(int initialCountdownMilliseconds, int currentProgressMilliseconds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->updateCountdownProgress(II)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->updateCountdownProgress(II)V");
            safedk_VastVideoRadialCountdownWidget_updateCountdownProgress_77ac95f69da9a9b198acd92870978b36(initialCountdownMilliseconds, currentProgressMilliseconds);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;->updateCountdownProgress(II)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastVideoRadialCountdownWidget(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastVideoRadialCountdownWidget;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setId((int) Utils.generateUniqueId());
        int sideLength = Dips.dipsToIntPixels(45.0f, p1);
        int topMargin = Dips.dipsToIntPixels(16.0f, p1);
        int rightMargin = Dips.dipsToIntPixels(16.0f, p1);
        int padding = Dips.dipsToIntPixels(5.0f, p1);
        this.mRadialCountdownDrawable = new RadialCountdownDrawable(p1);
        setImageDrawable(this.mRadialCountdownDrawable);
        setPadding(padding, padding, padding, padding);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(sideLength, sideLength);
        layoutParams.setMargins(0, topMargin, rightMargin, 0);
        layoutParams.addRule(11);
        setLayoutParams(layoutParams);
    }

    public void safedk_VastVideoRadialCountdownWidget_calibrateAndMakeVisible_71b4d5874e31c777eab019db759764a6(int p0) {
        this.mRadialCountdownDrawable.setInitialCountdown(p0);
        setVisibility(0);
    }

    public void safedk_VastVideoRadialCountdownWidget_updateCountdownProgress_77ac95f69da9a9b198acd92870978b36(int p0, int p1) {
        if (p1 >= this.mLastProgressMilliseconds) {
            int millisecondsUntilSkippable = p0 - p1;
            if (millisecondsUntilSkippable < 0) {
                setVisibility(8);
            } else {
                this.mRadialCountdownDrawable.updateCountdownProgress(p1);
                this.mLastProgressMilliseconds = p1;
            }
        }
    }

    @VisibleForTesting
    @Deprecated
    public RadialCountdownDrawable safedk_VastVideoRadialCountdownWidget_getImageViewDrawable_4c88f908aedbf1e3fa24383cbec7aa8b() {
        return this.mRadialCountdownDrawable;
    }

    @VisibleForTesting
    @Deprecated
    public void safedk_VastVideoRadialCountdownWidget_setImageViewDrawable_ab0c9694d19686c18b62fce728ffa48b(RadialCountdownDrawable p0) {
        this.mRadialCountdownDrawable = p0;
    }
}
