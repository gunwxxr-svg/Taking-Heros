package com.outfit7.gamewall.publisher;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.bee7.gamewall.Bee7InnerAppImpl;
import com.bee7.gamewall.GameWallImpl;
import com.bee7.gamewall.interfaces.Bee7GameWallManager;
import com.bee7.gamewall.interfaces.Bee7GameWallViewsInterface;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.gamewall.publisher.control.GamewallPublisherEvents;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GameWallPublisherManager extends AbstractSoftViewHelper implements EventListener, Bee7GameWallManager {
    public static final int SOFT_VIEW_ID = 19873568;
    private static String TAG = "GameWallPublisherManager";
    private Activity activity;
    private Bee7GameWallViewsInterface bee7GameWallViewsInterface;
    private EventBus eventBus;
    private GameWallImpl gameWall;
    private List<Bee7InnerAppImpl> localMinigames;
    private ViewGroup placeholderViewGroup;
    private int reentered;
    private RewardInterface rewardInterface;
    private String testVendorId;
    private boolean debugMode = false;
    private boolean appInChildmode = false;
    private String promoConfigurationJ = null;
    private boolean available = false;
    private boolean gameWallVisible = false;

    /* JADX INFO: loaded from: classes4.dex */
    public interface RewardInterface {
        void giveReward(Reward reward);
    }

    public static void safedk_GameWallImpl_checkForClaimData_b921758e873b31cd3d8362ce188bb21e(GameWallImpl p0, Intent p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->checkForClaimData(Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->checkForClaimData(Landroid/content/Intent;)V");
            p0.checkForClaimData(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->checkForClaimData(Landroid/content/Intent;)V");
        }
    }

    public static void safedk_GameWallImpl_destroy_8775f616c26e1eacd3e09002d74f2e15(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->destroy()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->destroy()V");
        }
    }

    public static Bitmap safedk_GameWallImpl_getAppOfferIcon_692116525c19eba74cfd9cee9ec54ac0(GameWallImpl p0, Reward p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->getAppOfferIcon(Lcom/bee7/sdk/common/Reward;)Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->getAppOfferIcon(Lcom/bee7/sdk/common/Reward;)Landroid/graphics/Bitmap;");
        Bitmap appOfferIcon = p0.getAppOfferIcon(p1);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->getAppOfferIcon(Lcom/bee7/sdk/common/Reward;)Landroid/graphics/Bitmap;");
        return appOfferIcon;
    }

    public static Bitmap safedk_GameWallImpl_getAppOfferIcon_8d6af553404f544d73d12b47b9b70964(GameWallImpl p0, String p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->getAppOfferIcon(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->getAppOfferIcon(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        Bitmap appOfferIcon = p0.getAppOfferIcon(p1);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->getAppOfferIcon(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        return appOfferIcon;
    }

    public static void safedk_GameWallImpl_hide_c536c39eeedeaf6fbb7e2f66f26504a0(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->hide()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->hide()V");
            p0.hide();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->hide()V");
        }
    }

    public static GameWallImpl safedk_GameWallImpl_init_6204be76f8d17d205b305d4bc93dbed2(Context p0, Bee7GameWallManager p1, List p2) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Ljava/util/List;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Ljava/util/List;)V");
        GameWallImpl gameWallImpl = new GameWallImpl(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Ljava/util/List;)V");
        return gameWallImpl;
    }

    public static GameWallImpl safedk_GameWallImpl_init_7c61b5f8fec81f01edf24fd3983d4d70(Context p0, Bee7GameWallManager p1, String p2, String p3, List p4) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V");
        GameWallImpl gameWallImpl = new GameWallImpl(p0, p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V");
        return gameWallImpl;
    }

    public static boolean safedk_GameWallImpl_onBackPressed_b0d3d842f003a654c79f07a4607062eb(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->onBackPressed()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->onBackPressed()Z");
        boolean zOnBackPressed = p0.onBackPressed();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->onBackPressed()Z");
        return zOnBackPressed;
    }

    public static void safedk_GameWallImpl_onGameWallButtonImpression_0d0e3a0a61d1ec7d812695a10f73568b(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->onGameWallButtonImpression()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->onGameWallButtonImpression()V");
            p0.onGameWallButtonImpression();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->onGameWallButtonImpression()V");
        }
    }

    public static void safedk_GameWallImpl_pause_c9d5721d44a0a441108944612231c41f(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->pause()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->pause()V");
            p0.pause();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->pause()V");
        }
    }

    public static void safedk_GameWallImpl_resume_5d121b61f75e2df675242d1aba7bdb58(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->resume()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->resume()V");
            p0.resume();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->resume()V");
        }
    }

    public static void safedk_GameWallImpl_setAgeGate_28ca4420baf6c78a90b62468b9e6cfff(GameWallImpl p0, boolean p1, int p2) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->setAgeGate(ZI)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->setAgeGate(ZI)V");
            p0.setAgeGate(p1, p2);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->setAgeGate(ZI)V");
        }
    }

    public static void safedk_GameWallImpl_setAgeGate_87fb1f3eeeec6ec5bf36bbbe1f4c4f2b(GameWallImpl p0, boolean p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->setAgeGate(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->setAgeGate(Z)V");
            p0.setAgeGate(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->setAgeGate(Z)V");
        }
    }

    public static void safedk_GameWallImpl_setBee7GameWallViewsInterface_20e31516a9d392d8dc554b2b99713731(GameWallImpl p0, Bee7GameWallViewsInterface p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->setBee7GameWallViewsInterface(Lcom/bee7/gamewall/interfaces/Bee7GameWallViewsInterface;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->setBee7GameWallViewsInterface(Lcom/bee7/gamewall/interfaces/Bee7GameWallViewsInterface;)V");
            p0.setBee7GameWallViewsInterface(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->setBee7GameWallViewsInterface(Lcom/bee7/gamewall/interfaces/Bee7GameWallViewsInterface;)V");
        }
    }

    public static void safedk_GameWallImpl_setTestVariant_90828c08adecdbaf0fe177fbdaac7a86(GameWallImpl p0, String p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->setTestVariant(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->setTestVariant(Ljava/lang/String;)V");
            p0.setTestVariant(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->setTestVariant(Ljava/lang/String;)V");
        }
    }

    public static void safedk_GameWallImpl_setUserGender_e1235279258fd3bba81071e0242958d7(GameWallImpl p0, int p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->setUserGender(I)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->setUserGender(I)V");
            p0.setUserGender(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->setUserGender(I)V");
        }
    }

    public static void safedk_GameWallImpl_show_ae4e838d9b02071b69304d73eb08eac7(GameWallImpl p0, Activity p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->show(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->show(Landroid/app/Activity;)V");
            p0.show(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->show(Landroid/app/Activity;)V");
        }
    }

    public static boolean safedk_GameWallImpl_startingMinigame_7811320271a817e0e49308d283c2a868(GameWallImpl p0) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->startingMinigame()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->startingMinigame()Z");
        boolean zStartingMinigame = p0.startingMinigame();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->startingMinigame()Z");
        return zStartingMinigame;
    }

    public static void safedk_GameWallImpl_updatePromoConfiguration_77dc07f420bf8e15ab26651666caaebe(GameWallImpl p0, String p1) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->updatePromoConfiguration(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->updatePromoConfiguration(Ljava/lang/String;)V");
            p0.updatePromoConfiguration(p1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->updatePromoConfiguration(Ljava/lang/String;)V");
        }
    }

    public static void safedk_Logger_warn_3f646680bbaef5099b699404a3e2aef1(String p0, String p1, Object[] p2) {
        Logger.d("Bee7|SafeDK: Call> Lcom/bee7/sdk/common/util/Logger;->warn(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Logger;->warn(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V");
            com.bee7.sdk.common.util.Logger.warn(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Logger;->warn(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V");
        }
    }

    public abstract void hideView();

    public GameWallPublisherManager(Activity activity, ViewGroup placeholderViewGroup) {
        this.activity = activity;
        this.placeholderViewGroup = placeholderViewGroup;
    }

    public void startPublisher(String apiKey, String scheme, EventBus eventBus, RewardInterface rewardInterface) {
        this.rewardInterface = rewardInterface;
        this.eventBus = eventBus;
        List<AppOffer> minigames = new ArrayList<>();
        if (this.localMinigames != null) {
            for (Object minigame : this.localMinigames) {
                minigames.add((AppOffer) minigame);
            }
        }
        if (TextUtils.isEmpty(apiKey)) {
            safedk_Logger_warn_3f646680bbaef5099b699404a3e2aef1(TAG, "Gamewall publisher API key empty. Probably Amazon built", new Object[0]);
            this.gameWall = safedk_GameWallImpl_init_6204be76f8d17d205b305d4bc93dbed2(this.activity, this, minigames);
        } else {
            this.gameWall = safedk_GameWallImpl_init_7c61b5f8fec81f01edf24fd3983d4d70(this.activity, this, apiKey, this.testVendorId, minigames);
        }
        if (this.promoConfigurationJ != null) {
            safedk_GameWallImpl_updatePromoConfiguration_77dc07f420bf8e15ab26651666caaebe(this.gameWall, this.promoConfigurationJ);
        }
        if (eventBus != null) {
            eventBus.addListener(-1, this);
            eventBus.addListener(-7, this);
            eventBus.addListener(-2, this);
            eventBus.addListener(-6, this);
            eventBus.addListener(CommonEvents.AGE_GATE_RESULT, this);
        }
        if (this.bee7GameWallViewsInterface != null) {
            safedk_GameWallImpl_setBee7GameWallViewsInterface_20e31516a9d392d8dc554b2b99713731(this.gameWall, this.bee7GameWallViewsInterface);
        }
        safedk_GameWallImpl_checkForClaimData_b921758e873b31cd3d8362ce188bb21e(this.gameWall, this.activity.getIntent());
    }

    public boolean isDebugMode() {
        return this.debugMode;
    }

    public List<Bee7InnerAppImpl> getLocalMinigames() {
        return this.localMinigames;
    }

    public void setLocalMinigames(List<Bee7InnerAppImpl> localMinigames) {
        this.localMinigames = localMinigames;
    }

    public String getTestVendorId() {
        return this.testVendorId;
    }

    public void setTestVendorId(String testVendorId) {
        this.testVendorId = testVendorId;
    }

    public void setDebugMode(boolean debugMode) {
        this.debugMode = debugMode;
    }

    public boolean isAppInChildmode() {
        return this.appInChildmode;
    }

    public void setAppInChildmode(boolean appInChildmode) {
        this.appInChildmode = appInChildmode;
    }

    public void onGameWallButtonImpression() {
        if (this.gameWall != null) {
            safedk_GameWallImpl_onGameWallButtonImpression_0d0e3a0a61d1ec7d812695a10f73568b(this.gameWall);
        }
    }

    public Bitmap getAppOfferIcon(String appId) {
        return safedk_GameWallImpl_getAppOfferIcon_8d6af553404f544d73d12b47b9b70964(this.gameWall, appId);
    }

    public Bitmap getAppOfferIcon(Reward reward) {
        return safedk_GameWallImpl_getAppOfferIcon_692116525c19eba74cfd9cee9ec54ac0(this.gameWall, reward);
    }

    public void setAgeGate(boolean hasPassed) {
        if (this.gameWall != null) {
            safedk_GameWallImpl_setAgeGate_87fb1f3eeeec6ec5bf36bbbe1f4c4f2b(this.gameWall, hasPassed);
        }
    }

    public void setAgeGate(boolean hasPassed, int birthYear) {
        if (this.gameWall != null) {
            safedk_GameWallImpl_setAgeGate_28ca4420baf6c78a90b62468b9e6cfff(this.gameWall, hasPassed, birthYear);
        }
    }

    public void setUserGender(int gender) {
        if (this.gameWall != null) {
            safedk_GameWallImpl_setUserGender_e1235279258fd3bba81071e0242958d7(this.gameWall, gender);
        }
    }

    public void setTestVariant(String testId) {
        if (this.gameWall != null) {
            safedk_GameWallImpl_setTestVariant_90828c08adecdbaf0fe177fbdaac7a86(this.gameWall, testId);
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        if (this.debugMode || this.available) {
            return true;
        }
        return this.localMinigames != null && this.localMinigames.size() > 1;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        if (this.gameWall != null) {
            safedk_GameWallImpl_show_ae4e838d9b02071b69304d73eb08eac7(this.gameWall, this.activity);
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        if (this.reentered == 0) {
            this.reentered++;
            try {
                if (this.gameWall != null) {
                    safedk_GameWallImpl_hide_c536c39eeedeaf6fbb7e2f66f26504a0(this.gameWall);
                }
            } finally {
                this.reentered--;
            }
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
        hideView();
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        if (this.gameWall != null) {
            return safedk_GameWallImpl_onBackPressed_b0d3d842f003a654c79f07a4607062eb(this.gameWall);
        }
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
    public void onGiveReward(Reward reward) {
        if (this.rewardInterface != null) {
            this.rewardInterface.giveReward(reward);
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
    public void onAvailableChange(boolean available) {
        this.available = available;
        if (this.eventBus != null) {
            this.eventBus.fireEvent(GamewallPublisherEvents.GAMEWALL_PUBLISHER_ENABLED_CHANGED, Boolean.valueOf(available));
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
    public void onVisibleChange(boolean visible, boolean isGameWall) {
        if (isGameWall && !visible) {
            this.gameWallVisible = false;
            hideView();
        } else if (isGameWall && visible) {
            this.gameWallVisible = true;
        }
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case CommonEvents.AGE_GATE_RESULT /* -154 */:
                if (this.gameWall != null) {
                    safedk_GameWallImpl_setAgeGate_28ca4420baf6c78a90b62468b9e6cfff(this.gameWall, ((Boolean) eventData).booleanValue(), FunNetworks.getAgeGateYearOfBirth(this.activity));
                }
                break;
            case -7:
            case -2:
                if (this.gameWall != null) {
                    safedk_GameWallImpl_pause_c9d5721d44a0a441108944612231c41f(this.gameWall);
                }
                break;
            case -6:
                if (this.gameWall != null) {
                    safedk_GameWallImpl_destroy_8775f616c26e1eacd3e09002d74f2e15(this.gameWall);
                }
                break;
            case -1:
                if (this.gameWall != null) {
                    safedk_GameWallImpl_checkForClaimData_b921758e873b31cd3d8362ce188bb21e(this.gameWall, this.activity.getIntent());
                    safedk_GameWallImpl_resume_5d121b61f75e2df675242d1aba7bdb58(this.gameWall);
                }
                break;
        }
    }

    public boolean isGameWallVisible() {
        return this.gameWallVisible;
    }

    public GameWallImpl getGameWall() {
        return this.gameWall;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
    public boolean onGameWallWillClose() {
        return true;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
    public void onReportingId(String reportingId, long reportingIdTs) {
    }

    public void setBee7GameWallViewsInterface(Bee7GameWallViewsInterface bee7GameWallViewsInterface) {
        this.bee7GameWallViewsInterface = bee7GameWallViewsInterface;
    }

    protected boolean startingMinigame() {
        return this.gameWall != null && safedk_GameWallImpl_startingMinigame_7811320271a817e0e49308d283c2a868(this.gameWall);
    }

    public void updatePromoConfiguration(String configurationJ) {
        if (this.gameWall != null) {
            safedk_GameWallImpl_updatePromoConfiguration_77dc07f420bf8e15ab26651666caaebe(this.gameWall, configurationJ);
        } else {
            this.promoConfigurationJ = configurationJ;
        }
    }
}
