package com.outfit7.talkingtom.scenes;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.m;
import com.outfit7.engine.touchzone.TouchZoneManager;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.UpdateAppView;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.ui.videogallery.VideoGallery;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.RecorderButtonAndCounterManager;
import com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGallery;
import com.outfit7.talkingfriends.scenes.Scene;
import com.outfit7.talkingfriends.vg.VG;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.R;
import com.outfit7.util.Util;
import java.text.NumberFormat;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class BaseScene extends Scene implements EventListener {
    private static final int HIDE_UPDATE_APP_VIEW_TIMEOUT = 10000;
    private TextView foodNumberContainer;
    private View gridButton;
    private View infoButton;
    private boolean init;
    private Main main;
    private RecorderButtonAndCounterManager recBtnAndCntMgr;
    private ImageView recorderButton;
    private ViewGroup scene;
    private SceneManager sceneManager;
    private boolean showNewVideoGalleryButton;
    private TouchZoneManager touchZoneManager;
    private UpdateAppView updateAppView;
    private Runnable updateAppViewRunnable;
    private VG vg;
    private View videoGalleryButton;
    private TextView videoSharingGalleryButtonBadge;
    private boolean shouldSendABTestLog = true;
    private boolean showUpdateAppPopUp = false;
    private ExecutorService tpool = Executors.newFixedThreadPool(1);

    public BaseScene(final Main main, SceneManager sceneManager) {
        this.main = main;
        this.sceneManager = sceneManager;
        this.touchZoneManager = sceneManager.getTouchZoneManager();
        this.scene = this.touchZoneManager.getViewGroup();
        main.getEventBus().addListener(2, this);
        this.recBtnAndCntMgr = RecorderButtonAndCounterManager.createInstance(main, main.getEventBus(), R.id.recorderButton, R.id.recorderCounterView, R.id.recorderCounterText, R.drawable.button_rec1, R.drawable.button_rec0, R.drawable.button_rec2, R.anim.recorder_counter_slide_down);
        this.tpool.execute(new Runnable() { // from class: com.outfit7.talkingtom.scenes.BaseScene.1
            @Override // java.lang.Runnable
            public void run() {
                BaseScene.this.vg = new VG(main, main.isInDebugMode(), main.isFullVersion(true) ? false : true);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.scenes.Scene
    public void onEnter() {
        if (!isEntered()) {
            super.onEnter();
            this.touchZoneManager.setDebugBackgroundToAllTouchZones();
            this.touchZoneManager.setDebugBackgroundToAllButtons();
            this.scene.setVisibility(0);
            if (!this.init) {
                init();
            }
            afterPreferencesChange();
            if (this.showUpdateAppPopUp) {
                checkAndShowUpdateAppPopUp();
            }
        }
    }

    public void checkAndShowUpdateAppPopUp() {
        if (this.main.getGridManager().getUpdateUrl(false) != null) {
            if (isEntered() && Util.isOnline(this.main)) {
                showUpdateApp();
                this.showUpdateAppPopUp = false;
            } else {
                this.showUpdateAppPopUp = true;
            }
        }
    }

    @Override // com.outfit7.talkingfriends.scenes.Scene
    public void onExit() {
        if (isEntered()) {
            super.onExit();
            this.scene.setVisibility(8);
        }
    }

    public void init() {
        Logger.debug("TOUCH", m.at);
        initButtons();
        this.init = true;
    }

    private void initButtons() {
        this.recorderButton = (ImageView) this.main.findViewById(R.id.recorderButton);
        this.videoGalleryButton = this.main.findViewById(R.id.videoSharingGalleryButton);
        this.videoSharingGalleryButtonBadge = (TextView) this.main.findViewById(R.id.videoSharingGalleryButtonBadge);
        this.infoButton = this.main.findViewById(R.id.buttonInfo);
        this.gridButton = this.main.findViewById(R.id.gridButtonLayout);
        this.foodNumberContainer = (TextView) this.main.findViewById(R.id.foodButtonNumber);
        Typeface extraBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_extra_bold_typeface), this.main.getAssets());
        if (extraBoldTypeface != null) {
            this.foodNumberContainer.setTypeface(extraBoldTypeface);
        }
        ButtonOnActionTouchListener recordButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                BaseScene.this.main.getStateManager().fireAction(18);
            }
        };
        this.touchZoneManager.addButtonZone(this.recorderButton.getId(), recordButtonListener);
        ButtonOnActionTouchListener videoGalleryButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onPress(View v, MotionEvent event) {
                super.onPress(v, event);
                if (!Util.isOnline(BaseScene.this.main)) {
                    BaseScene.this.main.checkAndOpenDialog(-8);
                } else {
                    BaseScene.this.main.openVideoGallery();
                }
                BaseScene.this.main.getSharedPreferences("prefs", 0).edit().putString(GridManager.PREFS_VIDEO_GALLERY_BADGE, "").apply();
                BaseScene.this.videoSharingGalleryButtonBadge.setText("");
                BaseScene.this.videoSharingGalleryButtonBadge.setVisibility(8);
            }
        };
        this.touchZoneManager.addButtonZone(this.videoGalleryButton.getId(), videoGalleryButtonListener);
        ButtonOnActionTouchListener infoButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.4
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                BaseScene.this.main.getStateManager().fireAction(16);
            }
        };
        this.touchZoneManager.addButtonZone(this.infoButton.getId(), infoButtonListener);
        ButtonOnActionTouchListener gridButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.5
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onPress(View v, MotionEvent event) {
                super.onPress(v, event);
                BaseScene.this.main.getStateManager().fireAction(15);
            }
        };
        this.touchZoneManager.addButtonZone(this.gridButton.getId(), gridButtonListener);
    }

    private void reportVGButtonImpression() {
        if (this.videoGalleryButton.getVisibility() == 0) {
            this.tpool.execute(new Runnable() { // from class: com.outfit7.talkingtom.scenes.BaseScene.6
                @Override // java.lang.Runnable
                public void run() {
                    BaseScene.this.vg.reportVGButtonImpression();
                }
            });
        }
    }

    public void afterPreferencesChange() {
        if (isEntered()) {
            this.main.getSharedPreferences(this.main.getPreferencesName(), 0);
            if (VideoSharingGallery.getInstance().getTopList() == null || !VideoSharingGallery.getInstance().getTopList().isEmpty()) {
            }
            this.showNewVideoGalleryButton = 1 != 0 && VideoGallery.isVideoGalleryUrlAvailable(this.main.getApplicationContext());
            this.infoButton.setVisibility(1 != 0 ? 0 : 8);
            this.recorderButton.setVisibility(0);
            this.videoGalleryButton.setVisibility(this.showNewVideoGalleryButton ? 0 : 8);
            reportVGButtonImpression();
            String videoGalleryBadge = this.main.getSharedPreferences("prefs", 0).getString(GridManager.PREFS_VIDEO_GALLERY_BADGE, "");
            this.videoSharingGalleryButtonBadge.setText(videoGalleryBadge);
            this.videoSharingGalleryButtonBadge.setVisibility(!videoGalleryBadge.equals("") ? 0 : 8);
            boolean showBuyButton = !this.main.isFullVersion(false) && this.main.getFoodManager().isReady();
            this.foodNumberContainer.setVisibility(showBuyButton ? 0 : 8);
            onFoodNumberChange();
            boolean mirrorUpperButtons = GridManager.getABTestingConfiguration(this.main).equals("MIRRORED");
            if (this.shouldSendABTestLog) {
                this.shouldSendABTestLog = false;
            }
            changeUpperButtonPositions(mirrorUpperButtons);
        }
    }

    private void showUpdateApp() {
        Logger.debug("updateAppView: showUpdateApp()");
        if (this.updateAppView == null) {
            this.updateAppView = (UpdateAppView) this.main.findViewById(R.id.updateAppViewStub);
            this.updateAppView.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.7
                public static void safedk_Main_startActivity_7056d77114b8e26a7844f1f4c9ec9d9f(Main p0, Intent p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingtom/Main;->startActivity(Landroid/content/Intent;)V");
                    if (p1 == null) {
                        return;
                    }
                    p0.startActivity(p1);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    Logger.debug("updateAppView: layout onClick()");
                    if (BaseScene.this.updateAppView.getTextUpdateNow().getVisibility() != 0 && !TextUtils.isEmpty(BaseScene.this.main.getGridManager().getUpdateUrl(false))) {
                        safedk_Main_startActivity_7056d77114b8e26a7844f1f4c9ec9d9f(BaseScene.this.main, new Intent("android.intent.action.VIEW", Uri.parse(BaseScene.this.main.getGridManager().getUpdateUrl(true))));
                        BaseScene.this.main.finish();
                    }
                }
            });
            this.updateAppView.getTextUpdateNow().setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.8
                public static void safedk_Main_startActivity_7056d77114b8e26a7844f1f4c9ec9d9f(Main p0, Intent p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingtom/Main;->startActivity(Landroid/content/Intent;)V");
                    if (p1 == null) {
                        return;
                    }
                    p0.startActivity(p1);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    Logger.debug("updateAppView: updateButton onClick()");
                    if (!TextUtils.isEmpty(BaseScene.this.main.getGridManager().getUpdateUrl(false))) {
                        safedk_Main_startActivity_7056d77114b8e26a7844f1f4c9ec9d9f(BaseScene.this.main, new Intent("android.intent.action.VIEW", Uri.parse(BaseScene.this.main.getGridManager().getUpdateUrl(true))));
                        BaseScene.this.main.finish();
                    }
                }
            });
            this.updateAppView.getCloseButton().setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.9
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    Logger.debug("updateAppView: closeButton onClick()");
                    BaseScene.this.hideUpdateApp();
                }
            });
        }
        if (this.updateAppView.getTextUpdateNow().getVisibility() != 0) {
            this.updateAppView.getCloseButton().setVisibility(8);
            this.updateAppView.getTextUpdateNow().setVisibility(8);
            this.updateAppView.getTextNewUpdateAvailable().setGravity(17);
        }
        this.main.hideAds();
        this.updateAppView.setAnimation(AnimationUtils.loadAnimation(this.main, R.anim.update_app_slide_down));
        this.updateAppView.setVisibility(0);
        this.updateAppViewRunnable = new Runnable() { // from class: com.outfit7.talkingtom.scenes.BaseScene.10
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("updateAppView: postDelayed()");
                BaseScene.this.hideUpdateApp();
            }
        };
        this.updateAppView.postDelayed(this.updateAppViewRunnable, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideUpdateApp() {
        Logger.debug("updateAppView: hideUpdateApp()");
        if (this.updateAppView != null && this.updateAppView.getVisibility() == 0) {
            Logger.debug("updateAppView: hideUpdateApp(): HIDDEN");
            if (this.updateAppView.isShown()) {
                Animation animation = AnimationUtils.loadAnimation(this.main, R.anim.update_app_slide_up);
                animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.BaseScene.11
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation2) {
                        BaseScene.this.main.showAds();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation2) {
                    }
                });
                this.updateAppView.setAnimation(animation);
            }
            this.updateAppView.setVisibility(8);
            this.main.showAds();
            if (this.updateAppViewRunnable != null) {
                this.updateAppView.removeCallbacks(this.updateAppViewRunnable);
                this.updateAppViewRunnable = null;
            }
        }
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case 2:
                onFoodNumberChange();
                return;
            default:
                throw new IllegalArgumentException("Unknown eventId=" + eventId);
        }
    }

    public void hideMainSceneButtons() {
        this.recorderButton.setVisibility(8);
        this.videoGalleryButton.setVisibility(8);
    }

    public void onFoodNumberChange() {
        if (isEntered()) {
            int toothPasteN = this.main.getFoodManager().getNumber();
            String numberS = NumberFormat.getIntegerInstance().format(toothPasteN);
            this.foodNumberContainer.setText(numberS);
        }
    }

    private void changeUpperButtonPositions(boolean shouldMirror) {
        this.main.getSceneManager().getMainScene().changeButtonZonePositions(shouldMirror);
        RelativeLayout recordingLayout = (RelativeLayout) this.main.findViewById(R.id.buttonRecordingLayout);
        RelativeLayout.LayoutParams paramsRecording = (RelativeLayout.LayoutParams) recordingLayout.getLayoutParams();
        RelativeLayout.LayoutParams paramsGallery = (RelativeLayout.LayoutParams) this.videoGalleryButton.getLayoutParams();
        RelativeLayout.LayoutParams paramsGrid = (RelativeLayout.LayoutParams) this.gridButton.getLayoutParams();
        RelativeLayout.LayoutParams paramsInfo = (RelativeLayout.LayoutParams) this.infoButton.getLayoutParams();
        if (shouldMirror) {
            paramsRecording.addRule(1, this.videoGalleryButton.getId());
            paramsInfo.addRule(1, this.gridButton.getId());
            paramsGallery.addRule(1, 0);
            paramsGrid.addRule(1, 0);
            this.infoButton.setPadding(0, 0, (int) this.main.getResources().getDimension(R.dimen.button_info_video_share_padding_left_right), 0);
        } else {
            paramsGallery.addRule(1, recordingLayout.getId());
            paramsGrid.addRule(1, this.infoButton.getId());
            paramsRecording.addRule(1, 0);
            paramsInfo.addRule(1, 0);
        }
        recordingLayout.setLayoutParams(paramsRecording);
        this.videoGalleryButton.setLayoutParams(paramsGallery);
        this.infoButton.setLayoutParams(paramsInfo);
        this.gridButton.setLayoutParams(paramsGrid);
    }
}
