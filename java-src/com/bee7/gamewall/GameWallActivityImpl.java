package com.bee7.gamewall;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface;
import com.bee7.gamewall.interfaces.Bee7GameWallManager;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV2;
import com.bee7.gamewall.interfaces.Bee7GameWallViewsInterface;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.publisher.OnOfferListener;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7CameraBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GameWallActivityImpl implements Bee7BannerNotificationInterface {
    static final String TAG = null;
    private static boolean immersiveMode;
    private static GameWallActivityImpl instance;
    private Activity activity;
    private Bee7GameWallManager bee7GameWallManager;
    private GameWallActivity gameWallActivityActivity;
    private GameWallImpl gameWallImpl;
    private Bee7GameWallManager manager;
    private boolean settingUpGameWall;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallActivityImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallActivityImpl;-><clinit>()V");
            safedk_GameWallActivityImpl_clinit_270b48474aa91a4621528f0d3ee369eb();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallActivityImpl;-><clinit>()V");
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bee7");
        Bee7CameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_GameWallActivityImpl_clinit_270b48474aa91a4621528f0d3ee369eb() {
        TAG = GameWallActivityImpl.class.getSimpleName();
        immersiveMode = false;
    }

    public static GameWallActivityImpl sharedInstance() {
        if (instance == null) {
            instance = new GameWallActivityImpl();
        }
        return instance;
    }

    private GameWallActivityImpl() {
    }

    public void init(Activity activity, Bee7GameWallManager bee7GameWallManager, String apiKey) {
        init(activity, bee7GameWallManager, apiKey, "", null, false);
    }

    public void init(Activity activity, Bee7GameWallManager bee7GameWallManager, String apiKey, String vendorId) {
        init(activity, bee7GameWallManager, apiKey, vendorId, null, false);
    }

    public void init(Activity activity, Bee7GameWallManager bee7GameWallManager, String apiKey, String vendorId, boolean showNotifications) {
        init(activity, bee7GameWallManager, apiKey, vendorId, null, showNotifications);
    }

    public void init(Activity activity, Bee7GameWallManager bee7GameWallManager, String apiKey, String vendorId, List<AppOffer> miniGames) {
        init(activity, bee7GameWallManager, apiKey, vendorId, miniGames, false);
    }

    public void init(Activity activity, Bee7GameWallManager _bee7GameWallManager, String apiKey, String vendorId, List<AppOffer> miniGames, boolean showNotifications) {
        if (this.gameWallImpl == null) {
            try {
                this.bee7GameWallManager = _bee7GameWallManager;
                if (this.bee7GameWallManager instanceof Bee7GameWallManagerV2) {
                    this.manager = new Bee7GameWallManagerV2() { // from class: com.bee7.gamewall.GameWallActivityImpl.1
                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV2
                        public void onGameWallShowRequest() {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                ((Bee7GameWallManagerV2) GameWallActivityImpl.this.bee7GameWallManager).onGameWallShowRequest();
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV2
                        public void onBannerNotificationShowRequest() {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                ((Bee7GameWallManagerV2) GameWallActivityImpl.this.bee7GameWallManager).onBannerNotificationShowRequest();
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV2
                        public void onBannerNotificationClick() {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                ((Bee7GameWallManagerV2) GameWallActivityImpl.this.bee7GameWallManager).onBannerNotificationClick();
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV2
                        public void onBannerNotificationVisibilityChanged(boolean visible) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                ((Bee7GameWallManagerV2) GameWallActivityImpl.this.bee7GameWallManager).onBannerNotificationVisibilityChanged(visible);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onGiveReward(Reward reward) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onGiveReward(reward);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onAvailableChange(boolean available) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onAvailableChange(available);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onVisibleChange(boolean visible, boolean isGameWall) {
                            if (!visible && isGameWall && GameWallActivityImpl.this.gameWallActivityActivity != null) {
                                GameWallActivityImpl.this.gameWallActivityActivity.finish();
                                GameWallActivityImpl.this.gameWallActivityActivity = null;
                            }
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onVisibleChange(visible, isGameWall);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public boolean onGameWallWillClose() {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                return GameWallActivityImpl.this.bee7GameWallManager.onGameWallWillClose();
                            }
                            return false;
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onReportingId(String reportingId, long reportingIdTs) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onReportingId(reportingId, reportingIdTs);
                            }
                        }
                    };
                } else {
                    this.manager = new Bee7GameWallManager() { // from class: com.bee7.gamewall.GameWallActivityImpl.2
                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onGiveReward(Reward reward) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onGiveReward(reward);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onAvailableChange(boolean available) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onAvailableChange(available);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onVisibleChange(boolean visible, boolean isGameWall) {
                            if (!visible && isGameWall && GameWallActivityImpl.this.gameWallActivityActivity != null) {
                                GameWallActivityImpl.this.gameWallActivityActivity.finish();
                                GameWallActivityImpl.this.gameWallActivityActivity = null;
                            }
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onVisibleChange(visible, isGameWall);
                            }
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public boolean onGameWallWillClose() {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                return GameWallActivityImpl.this.bee7GameWallManager.onGameWallWillClose();
                            }
                            return false;
                        }

                        @Override // com.bee7.gamewall.interfaces.Bee7GameWallManager
                        public void onReportingId(String reportingId, long reportingIdTs) {
                            if (GameWallActivityImpl.this.bee7GameWallManager != null) {
                                GameWallActivityImpl.this.bee7GameWallManager.onReportingId(reportingId, reportingIdTs);
                            }
                        }
                    };
                }
                this.gameWallImpl = new GameWallImpl(activity, this.manager, apiKey, vendorId, miniGames, showNotifications);
                this.gameWallImpl.checkForClaimData(activity.getIntent());
                this.activity = activity;
                this.gameWallActivityActivity = null;
                this.settingUpGameWall = false;
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to init game wall", new Object[0]);
            }
        }
    }

    public void resume() {
        if (this.gameWallImpl != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW resumed", new Object[0]);
            this.gameWallImpl.resume();
        }
    }

    public void pause() {
        if (!this.settingUpGameWall && this.gameWallImpl != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW paused", new Object[0]);
            this.gameWallImpl.pause();
        }
    }

    public void hide() {
        destroy();
    }

    public void destroy() {
        if (this.gameWallActivityActivity == null && this.gameWallImpl != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW destroyed", new Object[0]);
            this.gameWallImpl.destroy();
            this.gameWallImpl = null;
        }
    }

    public void checkForClaimData(Intent intent) {
        if (this.gameWallImpl != null && intent != null) {
            this.gameWallImpl.checkForClaimData(intent);
        }
    }

    public void setAgeGate(boolean hasPassed) {
        if (this.gameWallImpl != null) {
            this.gameWallImpl.setAgeGate(hasPassed);
        }
    }

    public void setImmersiveMode(boolean _immersiveMode) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setImmersiveMode()", new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.setImmersiveMode(_immersiveMode);
        }
    }

    public void show() {
        try {
            if (this.gameWallActivityActivity == null || this.gameWallActivityActivity.isFinishing()) {
                if (this.activity != null) {
                    this.settingUpGameWall = true;
                    Intent intent = new Intent(this.activity, (Class<?>) GameWallActivity.class);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "immersiveMode", immersiveMode);
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.activity, intent);
                    com.bee7.sdk.common.util.Logger.debug(TAG, "GW starting activity", new Object[0]);
                }
            } else if (this.gameWallImpl != null) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "GW showed", new Object[0]);
                this.gameWallImpl.show(this.gameWallActivityActivity);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to show game wall", new Object[0]);
        }
    }

    public void showReward(Reward reward) {
        if (this.gameWallImpl != null) {
            if (this.gameWallActivityActivity != null && this.gameWallActivityActivity.isVisible()) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "GW show reward on GW activity", new Object[0]);
                this.gameWallImpl.showReward(reward, this.gameWallActivityActivity);
            } else {
                com.bee7.sdk.common.util.Logger.debug(TAG, "GW show reward on main activity", new Object[0]);
                this.gameWallImpl.showReward(reward, this.activity);
            }
        }
    }

    public void onGameWallButtonImpression() {
        if (this.gameWallImpl != null) {
            this.gameWallImpl.onGameWallButtonImpression();
        }
    }

    public void setTestVariant(String testId) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setTestVariant " + testId, new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.setTestVariant(testId);
        }
    }

    public void setBee7GameWallViewsInterface(Bee7GameWallViewsInterface bee7GameWallViewsInterface) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setBee7GameWallViewsInterface", new Object[0]);
        if (bee7GameWallViewsInterface != null) {
            this.gameWallImpl.setBee7GameWallViewsInterface(bee7GameWallViewsInterface);
        }
    }

    public void setOnOfferListener(OnOfferListener onOfferListener) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setOnOfferListener", new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.setOnOfferListener(onOfferListener);
        }
    }

    public void requestAppOffersOfType(Publisher.AppOffersType type) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "requestAppOffersOfType " + type, new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.requestAppOffersOfType(type);
        }
    }

    public boolean canShowReward(Reward reward, Activity activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "canShowReward()", new Object[0]);
        if (this.gameWallImpl != null) {
            return this.gameWallImpl.canShowReward(reward, activity);
        }
        return false;
    }

    public void addGameWallContent(GameWallActivity activity) {
        this.gameWallActivityActivity = activity;
        this.settingUpGameWall = true;
        if (this.gameWallImpl != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW show on GW activity", new Object[0]);
            this.gameWallImpl.show(this.gameWallActivityActivity);
        }
    }

    public void resumeGameWall() {
        if (this.settingUpGameWall) {
            this.settingUpGameWall = false;
            if (this.gameWallImpl != null) {
                this.gameWallImpl.saveAppStartTimestamp();
                return;
            }
            return;
        }
        if (this.gameWallImpl != null) {
            this.gameWallImpl.resume();
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW resumed from GW activity", new Object[0]);
        }
    }

    public void pauseGameWall() {
        if (this.gameWallImpl != null) {
            this.gameWallImpl.saveAppCloseTimestamp();
        }
        if (this.gameWallActivityActivity != null && this.gameWallImpl != null) {
            this.gameWallImpl.pause();
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW paused from GW activity", new Object[0]);
        }
    }

    public void destroyGameWall() {
        if (this.gameWallImpl != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW hide from GW activity", new Object[0]);
            this.gameWallImpl.hide();
        }
        this.gameWallActivityActivity = null;
    }

    public boolean onBackPressed() {
        if (this.gameWallImpl != null) {
            return this.gameWallImpl.onBackPressed();
        }
        return false;
    }

    public void updateView() {
        if (this.gameWallActivityActivity != null && this.gameWallImpl != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW updated from GW activity", new Object[0]);
            this.gameWallImpl.updateView();
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public Reward showBannerNotification(View anchorView, BannerNotificationPosition bannerNotificationPosition) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "showBannerNotification", new Object[0]);
        if (this.gameWallImpl != null) {
            return this.gameWallImpl.showBannerNotification(anchorView, bannerNotificationPosition);
        }
        return null;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public boolean isBannerNotificationShown() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "isBannerNotificationShown", new Object[0]);
        if (this.gameWallImpl != null) {
            return this.gameWallImpl.isBannerNotificationShown();
        }
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void closeBannerNotification() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "closeBannerNotification", new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.closeBannerNotification();
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void setVirtualCurrencyState(boolean lowCurrency) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setVirtualCurrencyState " + lowCurrency, new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.setVirtualCurrencyState(lowCurrency);
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void toggleNotificationShowing(boolean notificationShowing) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "toggleNotificationShowing " + notificationShowing, new Object[0]);
        if (this.gameWallImpl != null) {
            this.gameWallImpl.toggleNotificationShowing(notificationShowing);
        }
    }
}
