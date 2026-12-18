package com.mopub.mraid;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mopub.common.AdReport;
import com.mopub.common.CloseableLayout;
import com.mopub.common.IntentActions;
import com.mopub.common.VisibleForTesting;
import com.mopub.mobileads.BaseBroadcastReceiver;
import com.mopub.mobileads.RewardedMraidCountdownRunnable;
import com.mopub.mobileads.VastVideoRadialCountdownWidget;

/* JADX INFO: loaded from: classes.dex */
public class RewardedMraidController extends MraidController {

    @VisibleForTesting
    static final int DEFAULT_PLAYABLE_DURATION_FOR_CLOSE_BUTTON_MILLIS = 30000;
    public static final int DEFAULT_PLAYABLE_DURATION_FOR_CLOSE_BUTTON_SECONDS = 30;
    public static final boolean DEFAULT_PLAYABLE_SHOULD_REWARD_ON_CLICK = false;
    public static final int MILLIS_IN_SECOND = 1000;

    @VisibleForTesting
    static final long PLAYABLE_COUNTDOWN_UPDATE_INTERVAL_MILLIS = 250;
    private final long mBroadcastIdentifier;

    @NonNull
    private CloseableLayout mCloseableLayout;

    @NonNull
    private RewardedMraidCountdownRunnable mCountdownRunnable;
    private int mCurrentElapsedTimeMillis;
    private boolean mIsCalibrationDone;
    private boolean mIsRewarded;

    @NonNull
    private VastVideoRadialCountdownWidget mRadialCountdownWidget;
    private final int mShowCloseButtonDelay;
    private boolean mShowCloseButtonEventFired;

    @VisibleForTesting
    public RewardedMraidController(@NonNull Context context, @Nullable AdReport adReport, @NonNull PlacementType placementType, int rewardedDurationInSeconds, long broadcastIdentifier) {
        super(context, adReport, placementType);
        int rewardedDurationInMillis = rewardedDurationInSeconds * 1000;
        if (rewardedDurationInMillis < 0 || rewardedDurationInMillis > 30000) {
            this.mShowCloseButtonDelay = 30000;
        } else {
            this.mShowCloseButtonDelay = rewardedDurationInMillis;
        }
        this.mBroadcastIdentifier = broadcastIdentifier;
    }

    public void create(@NonNull Context context, CloseableLayout closeableLayout) {
        this.mCloseableLayout = closeableLayout;
        this.mCloseableLayout.setCloseAlwaysInteractable(false);
        this.mCloseableLayout.setCloseVisible(false);
        addRadialCountdownWidget(context, 4);
        this.mRadialCountdownWidget.calibrateAndMakeVisible(this.mShowCloseButtonDelay);
        this.mIsCalibrationDone = true;
        Handler mainHandler = new Handler(Looper.getMainLooper());
        this.mCountdownRunnable = new RewardedMraidCountdownRunnable(this, mainHandler);
    }

    public void pause() {
        stopRunnables();
    }

    @Override // com.mopub.mraid.MraidController
    public void resume() {
        startRunnables();
    }

    @Override // com.mopub.mraid.MraidController
    public void destroy() {
        stopRunnables();
    }

    @Override // com.mopub.mraid.MraidController
    protected void handleCustomClose(boolean useCustomClose) {
    }

    @Override // com.mopub.mraid.MraidController
    protected void handleClose() {
        if (this.mShowCloseButtonEventFired) {
            super.handleClose();
        }
    }

    public boolean backButtonEnabled() {
        return this.mShowCloseButtonEventFired;
    }

    public boolean isPlayableCloseable() {
        return !this.mShowCloseButtonEventFired && this.mCurrentElapsedTimeMillis >= this.mShowCloseButtonDelay;
    }

    public void showPlayableCloseButton() {
        this.mShowCloseButtonEventFired = true;
        this.mRadialCountdownWidget.setVisibility(8);
        this.mCloseableLayout.setCloseVisible(true);
        if (!this.mIsRewarded) {
            BaseBroadcastReceiver.broadcastAction(getContext(), this.mBroadcastIdentifier, IntentActions.ACTION_REWARDED_PLAYABLE_COMPLETE);
            this.mIsRewarded = true;
        }
    }

    public void updateCountdown(int currentElapsedTimeMillis) {
        this.mCurrentElapsedTimeMillis = currentElapsedTimeMillis;
        if (this.mIsCalibrationDone) {
            this.mRadialCountdownWidget.updateCountdownProgress(this.mShowCloseButtonDelay, this.mCurrentElapsedTimeMillis);
        }
    }

    private void startRunnables() {
        this.mCountdownRunnable.startRepeating(250L);
    }

    private void stopRunnables() {
        this.mCountdownRunnable.stop();
    }

    private void addRadialCountdownWidget(@NonNull Context context, int initialVisibility) {
        this.mRadialCountdownWidget = new VastVideoRadialCountdownWidget(context);
        this.mRadialCountdownWidget.setVisibility(initialVisibility);
        ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) this.mRadialCountdownWidget.getLayoutParams();
        int widgetWidth = lp.width + lp.leftMargin + lp.rightMargin;
        int widgetHeight = lp.height + lp.topMargin + lp.bottomMargin;
        FrameLayout.LayoutParams widgetLayoutParams = new FrameLayout.LayoutParams(widgetWidth, widgetHeight);
        widgetLayoutParams.gravity = 53;
        CloseableLayout closeableLayout = this.mCloseableLayout;
        VastVideoRadialCountdownWidget vastVideoRadialCountdownWidget = this.mRadialCountdownWidget;
        if (vastVideoRadialCountdownWidget != null) {
            closeableLayout.addView(vastVideoRadialCountdownWidget, widgetLayoutParams);
        }
    }

    @VisibleForTesting
    @Deprecated
    public int getShowCloseButtonDelay() {
        return this.mShowCloseButtonDelay;
    }

    @VisibleForTesting
    @Deprecated
    public VastVideoRadialCountdownWidget getRadialCountdownWidget() {
        return this.mRadialCountdownWidget;
    }

    @VisibleForTesting
    @Deprecated
    public RewardedMraidCountdownRunnable getCountdownRunnable() {
        return this.mCountdownRunnable;
    }

    @VisibleForTesting
    @Deprecated
    public boolean isCalibrationDone() {
        return this.mIsCalibrationDone;
    }

    @VisibleForTesting
    @Deprecated
    public boolean isShowCloseButtonEventFired() {
        return this.mShowCloseButtonEventFired;
    }

    @VisibleForTesting
    @Deprecated
    public boolean isRewarded() {
        return this.mIsRewarded;
    }
}
