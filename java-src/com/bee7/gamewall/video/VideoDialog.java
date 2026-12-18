package com.bee7.gamewall.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bee7.gamewall.GameWallImpl;
import com.bee7.gamewall.GameWallView;
import com.bee7.gamewall.R;
import com.bee7.gamewall.assets.AssetsManager;
import com.bee7.gamewall.assets.AssetsManagerSetBitmapTask;
import com.bee7.gamewall.assets.UnscaledBitmapLoader;
import com.bee7.gamewall.dialogs.Bee7Dialog;
import com.bee7.gamewall.dialogs.DialogNoInternet;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferV2;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class VideoDialog extends Bee7Dialog {
    private static final String TAG = null;
    private TextView adText;
    private AppOffer appOffer;
    private AppOfferWithResult appOfferWithResult;
    private Bee7ImageView closeIcon;
    private TextView description;
    private ExoVideoPlayer.GameWallCallback gameWallCallback;
    private Bee7ImageView icon;
    private boolean immersiveMode;
    private OnOfferClickListener onOfferClickListener;
    private OnVideoRewardGeneratedListener onVideoRewardGeneratedListener;
    private Publisher publisher;
    private LinearLayout ratingsLayout;
    private Bee7ImageView replayIcon;
    private ProgressBar spinner;
    private TextView title;
    private LinearLayout titleLayout;
    private VideoComponent videoComponent;
    private Button videoOfferButton;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoDialog;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoDialog;-><clinit>()V");
            safedk_VideoDialog_clinit_5846b37c02ee63422240484c49671e1f();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoDialog;-><clinit>()V");
        }
    }

    static void safedk_VideoDialog_clinit_5846b37c02ee63422240484c49671e1f() {
        TAG = VideoDialog.class.toString();
    }

    public VideoDialog(Context context, boolean immersiveMode) {
        super(context, immersiveMode);
        this.immersiveMode = false;
        this.immersiveMode = immersiveMode;
        if (Build.VERSION.SDK_INT >= 11) {
            getWindow().setFlags(16777216, 16777216);
        }
        setContentView(R.layout.gamewall_video_dialog);
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.title = (TextView) findViewById(R.id.gamewallGamesListItemTitle);
        this.description = (TextView) findViewById(R.id.gamewallGamesListItemDescription);
        this.ratingsLayout = (LinearLayout) findViewById(R.id.gamewallGamesListItemRatingLayout);
        this.spinner = (ProgressBar) findViewById(R.id.gamewallGamesListItemSpinner);
        this.replayIcon = (Bee7ImageView) findViewById(R.id.replay_icon);
        this.closeIcon = (Bee7ImageView) findViewById(R.id.close_icon);
        this.videoOfferButton = (Button) findViewById(R.id.video_offer_button);
        this.titleLayout = (LinearLayout) findViewById(R.id.gamewallGamesListItemTitleLayout);
        this.videoComponent = (VideoComponent) findViewById(R.id.video_component);
        this.adText = (TextView) findViewById(R.id.gamewallGamesListItemAdText);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setLayout(-1, -1);
    }

    public void setup(AppOffer _appOffer, AppOfferWithResult _appOfferWithResult, long currentProgress, boolean videoMuted, AppOffersModel.VideoPrequalType videoPrequalType, Publisher _publisher, OnVideoRewardGeneratedListener onVideoRewardGeneratedListener, OnOfferClickListener _onOfferClickListener, ExoVideoPlayer.GameWallCallback gameWallCallback) {
        this.appOffer = _appOffer;
        this.appOfferWithResult = _appOfferWithResult;
        this.publisher = _publisher;
        this.onVideoRewardGeneratedListener = onVideoRewardGeneratedListener;
        this.onOfferClickListener = _onOfferClickListener;
        this.gameWallCallback = gameWallCallback;
        this.videoComponent.setup(this.appOffer, this.onOfferClickListener, onVideoRewardGeneratedListener, this.appOfferWithResult, new VideoComponent.VideoComponentCallbacks() { // from class: com.bee7.gamewall.video.VideoDialog.1
            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoEnd() {
                VideoDialog.this.replayIcon.setVisibility(0);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoStart() {
                VideoDialog.this.replayIcon.setVisibility(8);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onHide(View v) {
                VideoDialog.this.hide(false);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoFailedEvent(String appId, String error, boolean isVideoDisabled) {
                VideoDialog.this.publisher.onVideoFailedEvent(appId, error, isVideoDisabled);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoMuteEvent(String appId, boolean mute) {
                VideoDialog.this.publisher.onVideoMuteEvent(appId, mute);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoPrequalificationWatched(String appId, int watchedProgress, long rewardGiven) {
                VideoDialog.this.publisher.onVideoPrequalificationWatched(appId, watchedProgress, rewardGiven, DefaultPublisher.gwUnitId);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoPrequalificationEnd(String appId, int watchedProgress, long rewardGiven) {
                VideoDialog.this.publisher.onVideoPrequalificationWatched(appId, 100, rewardGiven, DefaultPublisher.gwUnitId);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoStartEvent(String appId) {
                VideoDialog.this.publisher.onVideoStartEvent(appId);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public AppOffersModel getAppOffersModel() {
                return VideoDialog.this.publisher.getAppOffersModel();
            }
        }, gameWallCallback, this.immersiveMode, false);
        this.videoComponent.showCloseButton(false);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.title.setTypeface(typeface);
                this.description.setTypeface(typeface);
                this.videoOfferButton.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        if (this.appOffer.showUserRatings()) {
            this.description.setVisibility(8);
            this.ratingsLayout.removeAllViews();
            this.ratingsLayout.setVisibility(0);
            double num = this.appOffer.getUserRating();
            int numberOfFullStars = (int) num;
            double fractionalPart = num - ((double) numberOfFullStars);
            for (int i = 0; i < 5; i++) {
                ImageView imageView = new ImageView(getContext());
                if (i < numberOfFullStars) {
                    imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.bee7_star_full));
                } else if (i == numberOfFullStars && fractionalPart > 0.0d) {
                    imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.bee7_star_half));
                } else {
                    imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.bee7_star_empty));
                }
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
                params.rightMargin = getContext().getResources().getDimensionPixelSize(R.dimen.bee7_offer_banner_rating_spacing);
                imageView.setLayoutParams(params);
                LinearLayout linearLayout = this.ratingsLayout;
                if (imageView != null) {
                    linearLayout.addView(imageView);
                }
            }
        } else {
            this.ratingsLayout.setVisibility(8);
            this.description.setVisibility(0);
            this.description.setText(this.appOffer.getLocalizedDescription());
        }
        if (this.title == null) {
            throw new IllegalStateException("GameWallUnit title view must not be null!");
        }
        this.title.setText(this.appOffer.getLocalizedName());
        setAppOfferIcon();
        if (this.adText != null && ((AppOfferV2) this.appOffer).isShowAdLabel() && this.appOffer.getOfferType() != FrequencyCappingConfiguration.OfferType.CROSS_PROMO && !Utils.isZhCn()) {
            this.adText.setVisibility(0);
        }
        this.replayIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (Utils.isOnline(VideoDialog.this.getContext())) {
                    if (VideoDialog.this.videoComponent.replayVideo()) {
                        VideoDialog.this.publisher.onVideoReplayEvent(VideoDialog.this.appOffer.getId());
                        return;
                    }
                    return;
                }
                new DialogNoInternet(VideoDialog.this.getContext(), VideoDialog.this.immersiveMode).show();
            }
        });
        this.closeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VideoDialog.this.hide(false);
            }
        });
        this.videoOfferButton.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (VideoDialog.this.onOfferClickListener != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        } else {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            VideoDialog.this.onOfferClickListener.onOfferClick(VideoDialog.this.appOffer, VideoDialog.this.appOfferWithResult, true, Publisher.AppOfferStartOrigin.DIALOG_VIDEO_BTN);
                        }
                    }
                }
            }
        });
        this.icon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (VideoDialog.this.onOfferClickListener != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        } else {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            VideoDialog.this.onOfferClickListener.onOfferClick(VideoDialog.this.appOffer, VideoDialog.this.appOfferWithResult, true, Publisher.AppOfferStartOrigin.OFFER_ICON);
                        }
                    }
                }
            }
        });
        this.titleLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoDialog.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (VideoDialog.this.onOfferClickListener != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        } else {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            VideoDialog.this.onOfferClickListener.onOfferClick(VideoDialog.this.appOffer, VideoDialog.this.appOfferWithResult, true, Publisher.AppOfferStartOrigin.OFFER_TEXT);
                        }
                    }
                }
            }
        });
        this.titleLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.video.VideoDialog.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    if (VideoDialog.this.icon != null) {
                        VideoDialog.this.icon.setOnTouchPaddingChange(true);
                    }
                } else if ((event.getAction() == 1 || event.getAction() == 3) && VideoDialog.this.icon != null) {
                    VideoDialog.this.icon.setOnTouchPaddingChange(false);
                }
                return false;
            }
        });
    }

    private void setAppOfferIcon() {
        if (this.icon == null || this.spinner == null) {
            throw new IllegalStateException("GameWallUnit icon view or spinner view must not be null!");
        }
        AppOffer.IconUrlSize iconUrlSize = GameWallImpl.getAppOfIconUrlSize(getContext().getResources());
        UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(getContext().getResources().getString(R.string.bee7_gamewallSourceIconDPI));
        AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(this.appOffer.getIconUrl(iconUrlSize), getContext()) { // from class: com.bee7.gamewall.video.VideoDialog.8
            @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
            public void bitmapLoadedPost(Bitmap bitmap) {
                if (getParams() == VideoDialog.this.appOffer) {
                    if (VideoDialog.this.icon != null && VideoDialog.this.spinner != null) {
                        VideoDialog.this.icon.setImageBitmap(bitmap);
                        if (bitmap != null) {
                            VideoDialog.this.spinner.setVisibility(8);
                            return;
                        } else if (Utils.isOnline(getContext())) {
                            VideoDialog.this.spinner.setVisibility(0);
                            return;
                        } else {
                            VideoDialog.this.spinner.setVisibility(8);
                            return;
                        }
                    }
                    com.bee7.sdk.common.util.Logger.debug("", "icon or spinner == null", new Object[0]);
                    return;
                }
                com.bee7.sdk.common.util.Logger.debug("", "View already changed: old = {0}, new = {1}", getParams(), VideoDialog.this.appOffer);
            }
        };
        task.setParams(this.appOffer);
        task.setSourceImageDPI(screenDPI);
        AssetsManager.getInstance().runIconTask(task);
    }

    public void hide(boolean forceHide) {
        if (forceHide) {
            if (this.videoComponent.isVideoPlaying()) {
                this.videoComponent.reportVideoWatchedEvent();
            }
            dismiss();
        } else {
            if (this.videoComponent.isCloseNoticeShown()) {
                this.videoComponent.reportVideoWatchedEvent();
                dismiss();
                return;
            }
            boolean rewardAlreadyGiven = new SharedPreferencesRewardsHelper(getContext(), this.publisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq()).hasBeenRewardAlreadyGiven(this.appOffer.getId(), this.appOffer.getCampaignId());
            if ((this.publisher.getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.INLINE_REWARD || this.publisher.getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.FULLSCREEN_REWARD) && !rewardAlreadyGiven && !isCtaShowing()) {
                this.videoComponent.showCloseNotice();
                return;
            }
            if (this.videoComponent.isVideoPlaying()) {
                this.videoComponent.reportVideoWatchedEvent();
            }
            dismiss();
        }
    }

    public boolean isCtaShowing() {
        return this.videoComponent.isCtaShowing();
    }

    public boolean isCloseNoticeShown() {
        return this.videoComponent.isCloseNoticeShown();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        hide(false);
    }

    public View getRootView() {
        return this.videoComponent;
    }
}
