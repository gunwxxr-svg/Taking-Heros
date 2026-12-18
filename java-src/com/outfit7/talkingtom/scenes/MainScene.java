package com.outfit7.talkingtom.scenes;

import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.outfit7.ads.O7Ads;
import com.outfit7.engine.Engine;
import com.outfit7.engine.touchzone.TouchZone;
import com.outfit7.engine.touchzone.TouchZoneManager;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.O7AdsManager;
import com.outfit7.talkingfriends.scenes.Scene;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.R;
import com.outfit7.talkingtom.TouchZones;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class MainScene extends Scene {
    private static final int HIDE_BUTTONS_ANIMATION_DURATION = 700;
    private static final int SHOW_FOOD_BUTTONS_ANIMATION_DURATION = 800;
    private TouchZone bellyZone;
    private View bottomLeftButtonLayout;
    private float currentAnimationPosition;
    private View emptyContainer;
    private ImageView foodButton;
    private ArrayList<ImageView> foodItemButtons;
    private ImageView foodItemCake;
    private ImageView foodItemChilly;
    private float foodItemContainerHeight;
    private ImageView foodItemIceCream;
    private ImageView foodItemMilk;
    private ImageView foodItemSandwich;
    private ImageView foodItemWatermelon;
    private View foodItemsAndButtonContainer;
    private View foodItemsContainer;
    private ImageView foodRewardHand;
    private ImageView gasMaskButton;
    private Handler handler;
    private Runnable handlerRunnable;
    private TouchZone headBentOverZone;
    private TouchZone headZone;
    private View infoAndGridContainer;
    private boolean init;
    private TouchZone leftFootZone;
    private Main main;
    private ImageView pawnButton;
    private View recAndVideoContainer;
    private TouchZone rightFootZone;
    private TouchZone tailZone;
    private final TouchZoneManager touchZoneManager;
    private TouchZone trashCanZone;
    private boolean emptyContainerCanBeClicked = true;
    private long appStartTs = System.currentTimeMillis();
    private long foodHandLastShownTs = 0;
    private boolean foodHandClickedToggle = false;
    private boolean foodClickable = false;
    private boolean clearFoodCalled = false;
    private boolean handlerStarted = false;
    private boolean canShowAdHand = true;
    private boolean foodAnimationPlaying = false;
    private boolean shouldShow = true;

    public MainScene(Main main, TouchZoneManager touchZoneManager) {
        this.main = main;
        this.touchZoneManager = touchZoneManager;
    }

    @Override // com.outfit7.talkingfriends.scenes.Scene
    public void onEnter() {
        if (!isEntered()) {
            super.onEnter();
            if (!this.init) {
                init();
            }
            this.main.showAds();
            this.main.loadPremium();
            this.main.loadClip();
            MainProxy.messageQueue.startProcessing(this.main);
            showMainSceneTouchZones();
            this.main.getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingtom.scenes.MainScene.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MainScene.this.main.getSceneManager().getMainScene().isEntered()) {
                        MainScene.this.showMainSceneButtons();
                        MainScene.this.main.getSceneManager().getBaseScene().afterPreferencesChange();
                    }
                }
            }, 100L);
            if (GridManager.shouldShowAdLabel(this.main)) {
                this.foodRewardHand.setImageResource(R.drawable.food_reward_hand_ad_label);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.scenes.Scene
    public void onExit() {
        if (isEntered()) {
            super.onExit();
            MainProxy.messageQueue.stopProcessing();
            hideMainSceneTouchZones();
            hideMainSceneButtons();
            this.main.getSceneManager().getBaseScene().hideMainSceneButtons();
            this.emptyContainerCanBeClicked = true;
        }
    }

    private void init() {
        initButtons();
        this.init = true;
        showMainSceneButtons();
    }

    public void initTouchZones() {
        this.headZone = new TouchZone(this.main);
        this.touchZoneManager.addTouchZone(this.headZone, TouchZones.HEAD);
        this.touchZoneManager.addClickZone(this.headZone, 1);
        new View.OnTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return false;
            }
        };
        this.touchZoneManager.addHorizontalAndVerticalSlideZone(this.headZone, 6);
        this.bellyZone = new TouchZone(this.main);
        this.touchZoneManager.addTouchZone(this.bellyZone, TouchZones.BELLY);
        this.touchZoneManager.addClickZone(this.bellyZone, 2);
        this.touchZoneManager.addHorizontalAndVerticalSlideZone(this.bellyZone, 6);
        this.leftFootZone = new TouchZone(this.main);
        this.rightFootZone = new TouchZone(this.main);
        this.touchZoneManager.addTouchZone(this.leftFootZone, TouchZones.FOOT_LEFT);
        this.touchZoneManager.addTouchZone(this.rightFootZone, TouchZones.FOOT_RIGHT);
        this.touchZoneManager.addClickZone(this.leftFootZone, 4);
        this.touchZoneManager.addClickZone(this.rightFootZone, 5);
        this.tailZone = new TouchZone(this.main);
        this.touchZoneManager.addTouchZone(this.tailZone, TouchZones.TAIL);
        this.touchZoneManager.addClickZone(this.tailZone, 3);
        this.trashCanZone = new TouchZone(this.main);
        this.touchZoneManager.addTouchZone(this.trashCanZone, TouchZones.TRASH_CAN);
        this.touchZoneManager.addClickZone(this.trashCanZone, 26);
        this.headBentOverZone = new TouchZone(this.main);
        this.touchZoneManager.addTouchZone(this.headBentOverZone, TouchZones.HEAD_BENT_OVER);
        this.touchZoneManager.addClickZone(this.headBentOverZone, 1);
    }

    public void removeTouchZones() {
        this.touchZoneManager.removeTouchZone(this.headZone);
        this.touchZoneManager.removeTouchZone(this.headBentOverZone);
        this.touchZoneManager.removeTouchZone(this.bellyZone);
        this.touchZoneManager.removeTouchZone(this.leftFootZone);
        this.touchZoneManager.removeTouchZone(this.rightFootZone);
        this.touchZoneManager.removeTouchZone(this.tailZone);
        this.touchZoneManager.removeTouchZone(this.trashCanZone);
    }

    private void initButtons() {
        initTouchZones();
        this.bottomLeftButtonLayout = this.main.findViewById(R.id.bottomLeftButtons);
        this.recAndVideoContainer = this.main.findViewById(R.id.recAndVideoBtnZone);
        this.infoAndGridContainer = this.main.findViewById(R.id.infoAndGridBtnZone);
        this.pawnButton = (ImageView) this.main.findViewById(R.id.pawn);
        this.gasMaskButton = (ImageView) this.main.findViewById(R.id.gasmask);
        this.foodButton = (ImageView) this.main.findViewById(R.id.foodButton);
        this.foodItemsContainer = this.main.findViewById(R.id.foodItemsContainer);
        this.foodItemsAndButtonContainer = this.main.findViewById(R.id.foodButtonFrameLayout);
        this.foodRewardHand = (ImageView) this.main.findViewById(R.id.foodRewardHand);
        this.foodItemContainerHeight = this.foodItemsContainer.getHeight();
        this.currentAnimationPosition = this.foodItemContainerHeight;
        initFoodItemButtonListeners();
        this.emptyContainer = this.main.findViewById(R.id.emptyContainer);
        ButtonOnActionTouchListener pawnButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onPress(View v, MotionEvent event) {
                super.onPress(v, event);
                MainScene.this.clearFood();
                if (!MainScene.this.shouldShow) {
                    MainScene.this.shouldShow = true;
                }
                MainScene.this.canShowAdHand = false;
                MainScene.this.main.getStateManager().fireAction(13);
            }
        };
        this.touchZoneManager.addButtonZone(this.pawnButton.getId(), pawnButtonListener);
        ButtonOnActionTouchListener gasMaskButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.4
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onPress(View v, MotionEvent event) {
                super.onPress(v, event);
                MainScene.this.clearFood();
                if (!MainScene.this.shouldShow) {
                    MainScene.this.shouldShow = true;
                }
                MainScene.this.main.getStateManager().fireAction(8);
            }
        };
        this.touchZoneManager.addButtonZone(this.gasMaskButton.getId(), gasMaskButtonListener);
        ButtonOnActionTouchListener foodButtonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.5
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (MainScene.this.foodButton != null && !MainScene.this.checkIfNoFoodAndOpenPurchase()) {
                    MainScene.this.foodItemsContainer.clearAnimation();
                    if (MainScene.this.main.getMainState().canStartFoodAnim()) {
                        Logger.debug("SHOULDSHOW_CURRPOS", MainScene.this.shouldShow + "  " + MainScene.this.currentAnimationPosition);
                        if (!MainScene.this.shouldShow || MainScene.this.currentAnimationPosition != MainScene.this.foodItemContainerHeight) {
                            if (!MainScene.this.shouldShow && MainScene.this.currentAnimationPosition == 0.0f) {
                                MainScene.this.hideFoodTray();
                                MainScene.this.shouldShow = true;
                                return;
                            }
                            return;
                        }
                        MainScene.this.showFood();
                        MainScene.this.emptyContainer.setVisibility(0);
                        MainScene.this.shouldShow = false;
                    }
                }
            }
        };
        this.touchZoneManager.addButtonZone(this.foodButton.getId(), foodButtonListener);
        this.emptyContainer.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (!MainScene.this.emptyContainerCanBeClicked) {
                    return true;
                }
                if (MainScene.this.foodItemsContainer.getVisibility() == 0) {
                    MainScene.this.clearFood();
                    MainScene.this.shouldShow = true;
                }
                return false;
            }
        });
        ButtonOnActionTouchListener foodHandListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.7
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onPress(View v, MotionEvent event) {
                super.onPress(v, event);
                MainScene.this.foodHandClickedToggle = true;
                MainScene.this.hideFoodRewardHand();
                if (O7AdsManager.USE_O7_ADS_LIBRARY) {
                    if (MainScene.this.main.mO7adsManager == null || !O7Ads.getRewardedVideos().isLoaded()) {
                        return;
                    }
                } else if (MainScene.this.main.getClipManager() == null || MainScene.this.main.getClipManager().getCurrentProvider() == null || !MainScene.this.main.getClipManager().haveClipASync()) {
                    return;
                }
                MainScene.this.main.setClipLoaded(false);
                MainScene.this.main.setAdHandStarted(true);
                MainScene.this.handlerStarted = false;
                MainScene.this.adHandClipWatchAnother(false);
                String clipProvider = "";
                if (!O7AdsManager.USE_O7_ADS_LIBRARY) {
                    if (MainScene.this.main.getClipManager().getCurrentProvider() != null) {
                        clipProvider = MainScene.this.main.getClipManager().getCurrentProvider().getProviderID();
                    }
                } else {
                    clipProvider = O7Ads.getRewardedVideos().getProviderBEIdentifier();
                }
                MainScene.this.main.setPreviousVideoOfferedCounter(MainScene.this.main.getVideoOfferedCounter());
                MainScene.this.main.getEventTracker().logEvent(EventTrackerEvents.eventClickVideoOffers, "p1", "hand", "p2", clipProvider, "p3", MainScene.this.main.getVideoOfferedCounter() + "");
                MainScene.this.main.setVideoOfferedCounter(0);
                MainScene.this.main.setVideoClickOnHand(true);
                MainScene.this.main.startClip();
            }
        };
        this.touchZoneManager.addButtonZone(this.foodRewardHand.getId(), foodHandListener);
    }

    public void hideMainSceneTouchZones() {
        this.headZone.setVisibility(8);
        this.headBentOverZone.setVisibility(8);
        this.bellyZone.setVisibility(8);
        this.leftFootZone.setVisibility(8);
        this.rightFootZone.setVisibility(8);
        this.tailZone.setVisibility(8);
        this.trashCanZone.setVisibility(8);
    }

    public void showMainSceneTouchZones() {
        this.headZone.setVisibility(0);
        this.headBentOverZone.setVisibility(8);
        this.bellyZone.setVisibility(0);
        this.leftFootZone.setVisibility(0);
        this.rightFootZone.setVisibility(0);
        this.tailZone.setVisibility(0);
        this.trashCanZone.setVisibility(0);
    }

    public void hideMainSceneButtons() {
        this.pawnButton.setVisibility(8);
        this.gasMaskButton.setVisibility(8);
    }

    public void showMainSceneButtons() {
        this.gasMaskButton.setVisibility(0);
        this.pawnButton.setVisibility(0);
    }

    private void initFoodItemButtonListeners() {
        this.foodItemChilly = (ImageView) this.main.findViewById(R.id.foodItemChilly);
        this.foodItemSandwich = (ImageView) this.main.findViewById(R.id.foodItemSandwich);
        this.foodItemMilk = (ImageView) this.main.findViewById(R.id.foodItemMilk);
        this.foodItemCake = (ImageView) this.main.findViewById(R.id.foodItemCake);
        this.foodItemIceCream = (ImageView) this.main.findViewById(R.id.foodItemIceCream);
        this.foodItemWatermelon = (ImageView) this.main.findViewById(R.id.foodItemWatermelon);
        this.foodItemButtons = new ArrayList<>();
        this.foodItemButtons.add(this.foodItemChilly);
        this.foodItemButtons.add(this.foodItemSandwich);
        this.foodItemButtons.add(this.foodItemMilk);
        this.foodItemButtons.add(this.foodItemCake);
        this.foodItemButtons.add(this.foodItemIceCream);
        this.foodItemButtons.add(this.foodItemWatermelon);
        ButtonOnActionTouchListener foodItemChillyListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.8
            @Override // com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && !MainScene.this.foodClickable) {
                    return false;
                }
                if (event.getAction() == 1 && !MainScene.this.checkIfNoFoodAndOpenPurchase() && MainScene.this.foodClickable) {
                    MainScene.this.hideFoodRewardHand();
                    MainScene.this.canShowAdHand = false;
                    MainScene.this.main.getStateManager().fireAction(20);
                    super.onRelease(v, event);
                    return true;
                }
                return super.onTouch(v, event);
            }
        };
        ButtonOnActionTouchListener foodItemSandwichListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.9
            @Override // com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && !MainScene.this.foodClickable) {
                    return false;
                }
                if (event.getAction() == 1 && !MainScene.this.checkIfNoFoodAndOpenPurchase() && MainScene.this.foodClickable) {
                    MainScene.this.hideFoodRewardHand();
                    MainScene.this.canShowAdHand = false;
                    MainScene.this.main.getStateManager().fireAction(21);
                    super.onRelease(v, event);
                    return true;
                }
                return super.onTouch(v, event);
            }
        };
        ButtonOnActionTouchListener foodItemMilkListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.10
            @Override // com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && !MainScene.this.foodClickable) {
                    return false;
                }
                if (event.getAction() == 1 && !MainScene.this.checkIfNoFoodAndOpenPurchase() && MainScene.this.foodClickable) {
                    MainScene.this.hideFoodRewardHand();
                    MainScene.this.canShowAdHand = false;
                    MainScene.this.main.getStateManager().fireAction(22);
                    super.onRelease(v, event);
                    return true;
                }
                return super.onTouch(v, event);
            }
        };
        ButtonOnActionTouchListener foodItemCakeListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.11
            @Override // com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && !MainScene.this.foodClickable) {
                    return false;
                }
                if (event.getAction() == 1 && !MainScene.this.checkIfNoFoodAndOpenPurchase() && MainScene.this.foodClickable) {
                    MainScene.this.hideFoodRewardHand();
                    MainScene.this.canShowAdHand = false;
                    MainScene.this.main.getStateManager().fireAction(23);
                    super.onRelease(v, event);
                    return true;
                }
                return super.onTouch(v, event);
            }
        };
        ButtonOnActionTouchListener foodItemIceCreamListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.12
            @Override // com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && !MainScene.this.foodClickable) {
                    return false;
                }
                if (event.getAction() == 1 && !MainScene.this.checkIfNoFoodAndOpenPurchase() && MainScene.this.foodClickable) {
                    MainScene.this.hideFoodRewardHand();
                    MainScene.this.canShowAdHand = false;
                    MainScene.this.main.getStateManager().fireAction(24);
                    super.onRelease(v, event);
                    return true;
                }
                return super.onTouch(v, event);
            }
        };
        ButtonOnActionTouchListener foodItemWatermelonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.13
            @Override // com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener, android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && !MainScene.this.foodClickable) {
                    return false;
                }
                if (event.getAction() == 1 && !MainScene.this.checkIfNoFoodAndOpenPurchase() && MainScene.this.foodClickable) {
                    MainScene.this.hideFoodRewardHand();
                    MainScene.this.canShowAdHand = false;
                    MainScene.this.main.getStateManager().fireAction(25);
                    super.onRelease(v, event);
                    return true;
                }
                return super.onTouch(v, event);
            }
        };
        this.touchZoneManager.addButtonZone(this.foodItemChilly.getId(), foodItemChillyListener);
        this.touchZoneManager.addButtonZone(this.foodItemSandwich.getId(), foodItemSandwichListener);
        this.touchZoneManager.addButtonZone(this.foodItemMilk.getId(), foodItemMilkListener);
        this.touchZoneManager.addButtonZone(this.foodItemCake.getId(), foodItemCakeListener);
        this.touchZoneManager.addButtonZone(this.foodItemIceCream.getId(), foodItemIceCreamListener);
        this.touchZoneManager.addButtonZone(this.foodItemWatermelon.getId(), foodItemWatermelonListener);
    }

    public void hideButtons() {
        this.emptyContainerCanBeClicked = false;
        TranslateAnimation hideUp = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, -1.0f);
        hideUp.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.14
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MainScene.this.recAndVideoContainer.setVisibility(8);
                MainScene.this.infoAndGridContainer.setVisibility(8);
                MainScene.this.emptyContainerCanBeClicked = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        TranslateAnimation hideLeft = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
        hideLeft.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.15
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MainScene.this.pawnButton.setEnabled(false);
                MainScene.this.gasMaskButton.setEnabled(false);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MainScene.this.bottomLeftButtonLayout.setVisibility(8);
                MainScene.this.emptyContainerCanBeClicked = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        TranslateAnimation hideRight = new TranslateAnimation(2, 0.0f, 2, 1.0f, 2, 0.0f, 2, 0.0f);
        hideRight.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.16
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                for (int i = 0; i < 6; i++) {
                    ((ImageView) MainScene.this.foodItemButtons.get(i)).setEnabled(false);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MainScene.this.foodItemsAndButtonContainer.setVisibility(4);
                MainScene.this.emptyContainerCanBeClicked = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        hideRight.setDuration(700L);
        hideUp.setDuration(700L);
        hideLeft.setDuration(700L);
        this.foodItemsAndButtonContainer.startAnimation(hideRight);
        this.bottomLeftButtonLayout.startAnimation(hideLeft);
        this.recAndVideoContainer.startAnimation(hideUp);
        this.infoAndGridContainer.startAnimation(hideUp);
    }

    public void showButtons() {
        TranslateAnimation showUp = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, -1.0f, 2, 0.0f);
        showUp.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.17
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MainScene.this.recAndVideoContainer.setVisibility(0);
                MainScene.this.infoAndGridContainer.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        TranslateAnimation showLeft = new TranslateAnimation(2, -1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        showLeft.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.18
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MainScene.this.bottomLeftButtonLayout.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MainScene.this.pawnButton.setEnabled(true);
                MainScene.this.gasMaskButton.setEnabled(true);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        TranslateAnimation showRight = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        showRight.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.19
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MainScene.this.foodItemsAndButtonContainer.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                for (int i = 0; i < 6; i++) {
                    ((ImageView) MainScene.this.foodItemButtons.get(i)).setEnabled(true);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        showRight.setDuration(700L);
        showUp.setDuration(700L);
        showLeft.setDuration(700L);
        this.foodItemsAndButtonContainer.startAnimation(showRight);
        this.bottomLeftButtonLayout.startAnimation(showLeft);
        this.recAndVideoContainer.startAnimation(showUp);
        this.infoAndGridContainer.startAnimation(showUp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFood() {
        Logger.debug("==CURRENT_POSITION_SHOW==", "" + this.currentAnimationPosition + "  " + (this.currentAnimationPosition / this.foodItemContainerHeight));
        if (this.foodItemsContainer.getVisibility() == 4) {
            this.clearFoodCalled = false;
        }
        final TranslateAnimation anim = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, this.currentAnimationPosition / this.foodItemContainerHeight, 1, 0.0f);
        anim.setFillAfter(true);
        anim.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.20
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (MainScene.this.foodItemsContainer.getVisibility() == 0) {
                    MainScene.this.foodClickable = true;
                }
                Transformation outTransformation = new Transformation();
                anim.getTransformation(AnimationUtils.currentAnimationTimeMillis(), outTransformation);
                Matrix transformationMatrix = outTransformation.getMatrix();
                float[] matrixValues = new float[9];
                transformationMatrix.getValues(matrixValues);
                MainScene.this.currentAnimationPosition = matrixValues[5];
                Logger.debug("==CURRENT_POSITION_SHOW_END==", "" + MainScene.this.currentAnimationPosition + "  " + (MainScene.this.currentAnimationPosition / MainScene.this.foodItemContainerHeight) + "  " + MainScene.this.clearFoodCalled);
                if (MainScene.this.currentAnimationPosition <= 0.0f || MainScene.this.clearFoodCalled) {
                    if (MainScene.this.clearFoodCalled) {
                        MainScene.this.currentAnimationPosition = MainScene.this.foodItemContainerHeight;
                    }
                } else {
                    MainScene.this.shouldShow = true;
                    MainScene.this.hideFoodTray();
                }
                MainScene.this.clearFoodCalled = false;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        anim.setDuration(800L);
        this.foodItemsContainer.setVisibility(0);
        this.foodItemsContainer.startAnimation(anim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideFoodTray() {
        Logger.debug("==CURRENT_POSITION_HIDE==", "" + this.currentAnimationPosition + "  " + (this.currentAnimationPosition / this.foodItemContainerHeight));
        final TranslateAnimation anim = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, this.currentAnimationPosition / this.foodItemContainerHeight, 1, 1.0f);
        anim.setDuration(800L);
        anim.setFillAfter(true);
        anim.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.21
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MainScene.this.foodClickable = false;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MainScene.this.foodItemsContainer.setVisibility(4);
                Transformation outTransformation = new Transformation();
                anim.getTransformation(AnimationUtils.currentAnimationTimeMillis(), outTransformation);
                Matrix transformationMatrix = outTransformation.getMatrix();
                float[] matrixValues = new float[9];
                transformationMatrix.getValues(matrixValues);
                MainScene.this.currentAnimationPosition = matrixValues[5];
                Logger.debug("==CURRENT_POSITION_HIDE_END==", "" + MainScene.this.currentAnimationPosition + "  " + (MainScene.this.currentAnimationPosition / MainScene.this.foodItemContainerHeight) + "  " + MainScene.this.clearFoodCalled);
                if (MainScene.this.currentAnimationPosition >= MainScene.this.foodItemContainerHeight || MainScene.this.clearFoodCalled) {
                    if (MainScene.this.clearFoodCalled) {
                        MainScene.this.currentAnimationPosition = MainScene.this.foodItemContainerHeight;
                    }
                } else {
                    MainScene.this.shouldShow = false;
                    MainScene.this.emptyContainer.setVisibility(0);
                    MainScene.this.showFood();
                }
                MainScene.this.clearFoodCalled = false;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        });
        this.foodItemsContainer.startAnimation(anim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFood() {
        this.foodClickable = false;
        this.clearFoodCalled = true;
        this.currentAnimationPosition = this.foodItemContainerHeight;
        this.foodItemsContainer.clearAnimation();
        this.foodItemsContainer.setVisibility(4);
        if (this.emptyContainer != null && this.emptyContainer.getVisibility() != 8) {
            this.emptyContainer.setVisibility(8);
        }
    }

    public void showFoodRewardHand(boolean ignoreTimeout) {
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            if (this.main.mO7adsManager == null || !O7Ads.getRewardedVideos().isLoaded()) {
                return;
            }
        } else if (this.main.getClipManager() == null || this.main.getClipManager().getCurrentProvider() == null || !this.main.getClipManager().haveClipASync()) {
            return;
        }
        SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
        if (!prefs.getString("fHC-d", "false").equals("true") && !Engine.getEngine().getRecorder().isRecording() && this.foodItemsContainer.getVisibility() != 0 && this.main.getSharedPreferences("PushNotifications", 0).getInt("numStarts", 0) >= Integer.parseInt(prefs.getString("fHC-mS", "2")) && !this.main.isFullVersion(false)) {
            O7CommonOkAlertDialog foodRewardDialog = this.main.getFoodBuyViewHelper().getFoodPurchaseHelper().getVideoRewardDialog();
            if ((foodRewardDialog == null || !foodRewardDialog.isShowing()) && this.canShowAdHand) {
                if (!ignoreTimeout) {
                    if (System.currentTimeMillis() - ((long) (Integer.parseInt(prefs.getString("fHC-tS", "30")) * 1000)) < this.appStartTs) {
                        return;
                    }
                    if (this.foodHandLastShownTs != 0) {
                        if (System.currentTimeMillis() - ((long) ((!this.foodHandClickedToggle ? Integer.parseInt(prefs.getString("fHC-nCT", "45")) : Integer.parseInt(prefs.getString("fHC-t", "20"))) * 1000)) < this.foodHandLastShownTs) {
                            return;
                        }
                    }
                }
                TranslateAnimation showLeft = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
                final TranslateAnimation hideLeft = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
                showLeft.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.22
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        MainScene.this.foodRewardHand.setVisibility(0);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        if (MainScene.this.canShowAdHand) {
                            AnimationSet animSet = new AnimationSet(true);
                            animSet.addAnimation(MainScene.this.rotateAnimation(10, 0));
                            animSet.addAnimation(MainScene.this.rotateAnimation(-20, 200));
                            animSet.addAnimation(MainScene.this.rotateAnimation(20, 400));
                            animSet.addAnimation(MainScene.this.rotateAnimation(-10, 600));
                            animSet.addAnimation(hideLeft);
                            MainScene.this.foodRewardHand.startAnimation(animSet);
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
                hideLeft.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingtom.scenes.MainScene.23
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        MainScene.this.foodRewardHand.setVisibility(8);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
                showLeft.setDuration(500L);
                hideLeft.setDuration(500L);
                hideLeft.setStartOffset(3800L);
                this.foodRewardHand.startAnimation(showLeft);
                this.main.setVideoOfferedCounter(this.main.getVideoOfferedCounter() + 1);
                String clipProvider = "";
                if (O7AdsManager.USE_O7_ADS_LIBRARY) {
                    if (this.main.mO7adsManager != null) {
                        clipProvider = O7Ads.getRewardedVideos().getProviderBEIdentifier();
                    }
                } else if (this.main.getClipManager().getCurrentProvider() != null) {
                    clipProvider = this.main.getClipManager().getCurrentProvider().getProviderID();
                }
                this.main.getEventTracker().logEvent(EventTrackerEvents.eventShowVideoOffers, "p1", "hand", "p2", clipProvider, "p3", this.main.getVideoOfferedCounter() + "");
                this.foodHandLastShownTs = System.currentTimeMillis();
                this.foodHandClickedToggle = false;
            }
        }
    }

    public void hideFoodRewardHand() {
        this.foodRewardHand.clearAnimation();
        this.foodRewardHand.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RotateAnimation rotateAnimation(int angle, int startOffset) {
        RotateAnimation rotateAnim = new RotateAnimation(0.0f, angle, 1, 0.0f, 1, 0.6f);
        rotateAnim.setDuration(200L);
        rotateAnim.setFillAfter(true);
        rotateAnim.setStartOffset(startOffset);
        return rotateAnim;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkIfNoFoodAndOpenPurchase() {
        if (this.main.isFullVersion(false) || this.main.getFoodManager().getNumber() > 0) {
            return false;
        }
        if (this.main.checkAndOpenDialog(-10) != null) {
            return true;
        }
        clearFood();
        this.main.setPurchaseScreenClosed(false);
        this.main.getStateManager().fireAction(19);
        this.shouldShow = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean haveClipAsyncWithNewAdsLib() {
        return O7AdsManager.USE_O7_ADS_LIBRARY ? O7Ads.getRewardedVideos().isLoaded() : this.main.getClipManager().haveClipASync();
    }

    public void adHandClipWatchAnother(boolean clipLoaded) {
        this.handlerStarted = true;
        Logger.debug("==CLIP_ERROR==", "adHandClipWatchAnother -> clipLoaded = " + clipLoaded);
        if (clipLoaded && haveClipAsyncWithNewAdsLib()) {
            O7CommonOkAlertDialog dialog = this.main.getFoodPurchaseHelper().getVideoRewardDialog();
            if (dialog != null) {
                dialog.getAlertDialogView().setSpinner(1);
            }
            this.handlerStarted = false;
            return;
        }
        this.handler = new Handler();
        this.handlerRunnable = new Runnable() { // from class: com.outfit7.talkingtom.scenes.MainScene.24
            @Override // java.lang.Runnable
            public void run() {
                boolean hClip = MainScene.this.haveClipAsyncWithNewAdsLib();
                Logger.debug("==CLIP_ERROR==", "adHandClipWatchAnother -> handler -> haveClip = " + hClip);
                if (!hClip) {
                    O7CommonOkAlertDialog dialog2 = MainScene.this.main.getFoodPurchaseHelper().getVideoRewardDialog();
                    if (dialog2 != null) {
                        dialog2.getAlertDialogView().setSpinner(2);
                    }
                    MainScene.this.main.setAdHandStarted(false);
                }
            }
        };
        this.handler.postDelayed(this.handlerRunnable, 20000L);
    }

    public void removeAdHandClipWatchAnother() {
        if (this.handler != null && this.handlerRunnable != null) {
            this.handler.removeCallbacks(this.handlerRunnable);
            this.handlerStarted = false;
        }
    }

    public boolean isHandlerStarted() {
        return this.handlerStarted;
    }

    public void setCanShowAdHand(boolean canShowAdHand) {
        this.canShowAdHand = canShowAdHand;
    }

    public void setFoodAnimationPlaying(boolean foodAnimationPlaying) {
        this.foodAnimationPlaying = foodAnimationPlaying;
    }

    public boolean isFoodAnimationPlaying() {
        return this.foodAnimationPlaying;
    }

    public void switchHeadTouchZones(boolean isBentOver) {
        if (isBentOver) {
            this.headBentOverZone.setVisibility(0);
            this.headZone.setVisibility(8);
        } else {
            this.headBentOverZone.setVisibility(8);
            this.headZone.setVisibility(0);
        }
    }

    public void changeButtonZonePositions(boolean shouldMirror) {
        int leftPosition;
        int rightPosition;
        if (shouldMirror) {
            leftPosition = 11;
            rightPosition = 9;
        } else {
            leftPosition = 9;
            rightPosition = 11;
        }
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.infoAndGridContainer.getLayoutParams();
        params.addRule(leftPosition, 0);
        params.addRule(rightPosition);
        this.infoAndGridContainer.setLayoutParams(params);
        RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) this.recAndVideoContainer.getLayoutParams();
        params2.addRule(rightPosition, 0);
        params2.addRule(leftPosition);
        this.recAndVideoContainer.setLayoutParams(params2);
    }
}
