package com.mopub.mobileads;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.NonNull;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.DeviceUtils;
import com.mopub.common.util.Dips;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class VastVideoGradientStripWidget extends ImageView {

    @NonNull
    DeviceUtils.ForceOrientation mForceOrientation;
    private boolean mHasCompanionAd;
    private boolean mIsVideoComplete;
    private int mVisibilityForCompanionAd;

    /* JADX WARN: Illegal instructions before constructor call */
    public VastVideoGradientStripWidget(@NonNull Context context, @NonNull GradientDrawable.Orientation gradientOrientation, @NonNull DeviceUtils.ForceOrientation forceOrientation, boolean hasCompanionAd, int visibilityForCompanionAd, int layoutVerb, int layoutAnchor) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoGradientStripWidget;-><init>(Landroid/content/Context;Landroid/graphics/drawable/GradientDrawable$Orientation;Lcom/mopub/common/util/DeviceUtils$ForceOrientation;ZIII)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, gradientOrientation, forceOrientation, hasCompanionAd, visibilityForCompanionAd, layoutVerb, layoutAnchor, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoGradientStripWidget;-><init>(Landroid/content/Context;Landroid/graphics/drawable/GradientDrawable$Orientation;Lcom/mopub/common/util/DeviceUtils$ForceOrientation;ZIII)V");
    }

    private void updateVisibility() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoGradientStripWidget;->updateVisibility()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoGradientStripWidget;->updateVisibility()V");
            safedk_VastVideoGradientStripWidget_updateVisibility_0e3f0b0af064e347c76b6d22e1037651();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoGradientStripWidget;->updateVisibility()V");
        }
    }

    void notifyVideoComplete() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoGradientStripWidget;->notifyVideoComplete()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoGradientStripWidget;->notifyVideoComplete()V");
            safedk_VastVideoGradientStripWidget_notifyVideoComplete_447a4b1ebb7fc79a4c4a202e17e424e2();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoGradientStripWidget;->notifyVideoComplete()V");
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoGradientStripWidget;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onConfigurationChanged(newConfig);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoGradientStripWidget;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_VastVideoGradientStripWidget_onConfigurationChanged_7ec0f13fad2339ef9d42f139f3d965a6(newConfig);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoGradientStripWidget;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastVideoGradientStripWidget(Context p1, GradientDrawable.Orientation p2, DeviceUtils.ForceOrientation p3, boolean p4, int p5, int p6, int p7, StartTimeStats p8) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoGradientStripWidget;-><init>(Landroid/content/Context;Landroid/graphics/drawable/GradientDrawable$Orientation;Lcom/mopub/common/util/DeviceUtils$ForceOrientation;ZIII)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastVideoGradientStripWidget;-><init>(Landroid/content/Context;Landroid/graphics/drawable/GradientDrawable$Orientation;Lcom/mopub/common/util/DeviceUtils$ForceOrientation;ZIII)V")) {
            return;
        }
        super(p1);
        this.mForceOrientation = p3;
        this.mVisibilityForCompanionAd = p5;
        this.mHasCompanionAd = p4;
        Drawable gradientDrawable = new GradientDrawable(p2, new int[]{DrawableConstants.GradientStrip.START_COLOR, DrawableConstants.GradientStrip.END_COLOR});
        setImageDrawable(gradientDrawable);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, Dips.dipsToIntPixels(72.0f, p1));
        layoutParams.addRule(p6, p7);
        setLayoutParams(layoutParams);
        updateVisibility();
    }

    void safedk_VastVideoGradientStripWidget_notifyVideoComplete_447a4b1ebb7fc79a4c4a202e17e424e2() {
        this.mIsVideoComplete = true;
        updateVisibility();
    }

    protected void safedk_VastVideoGradientStripWidget_onConfigurationChanged_7ec0f13fad2339ef9d42f139f3d965a6(Configuration p0) {
        super.onConfigurationChanged(p0);
        updateVisibility();
    }

    private void safedk_VastVideoGradientStripWidget_updateVisibility_0e3f0b0af064e347c76b6d22e1037651() {
        if (this.mIsVideoComplete) {
            if (this.mHasCompanionAd) {
                setVisibility(this.mVisibilityForCompanionAd);
            } else {
                setVisibility(8);
                return;
            }
        }
        if (this.mForceOrientation == DeviceUtils.ForceOrientation.FORCE_PORTRAIT) {
            setVisibility(4);
            return;
        }
        if (this.mForceOrientation == DeviceUtils.ForceOrientation.FORCE_LANDSCAPE) {
            setVisibility(0);
            return;
        }
        int currentOrientation = getResources().getConfiguration().orientation;
        switch (currentOrientation) {
            case 0:
                MoPubLog.d("Screen orientation undefined: do not show gradient strip widget");
                setVisibility(4);
                break;
            case 1:
                setVisibility(4);
                break;
            case 2:
                setVisibility(0);
                break;
            case 3:
                MoPubLog.d("Screen orientation is deprecated ORIENTATION_SQUARE: do not show gradient strip widget");
                setVisibility(4);
                break;
            default:
                MoPubLog.d("Unrecognized screen orientation: do not show gradient strip widget");
                setVisibility(4);
                break;
        }
    }
}
