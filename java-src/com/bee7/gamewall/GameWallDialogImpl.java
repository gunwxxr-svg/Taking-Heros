package com.bee7.gamewall;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.bee7.gamewall.dialogs.Bee7GameWallDialog;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface;
import com.bee7.gamewall.interfaces.Bee7GameWallManager;
import com.bee7.gamewall.interfaces.Bee7GameWallViewsInterface;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.publisher.OnOfferListener;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GameWallDialogImpl implements Bee7BannerNotificationInterface {
    static final String TAG = null;
    private static boolean immersiveMode;
    private Bee7GameWallDialog dialog;
    private GameWallImpl mGameWall;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallDialogImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallDialogImpl;-><clinit>()V");
            safedk_GameWallDialogImpl_clinit_ecd25231560d606b5710eddb5a5e921b();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallDialogImpl;-><clinit>()V");
        }
    }

    static void safedk_GameWallDialogImpl_clinit_ecd25231560d606b5710eddb5a5e921b() {
        TAG = GameWallDialogImpl.class.getSimpleName();
        immersiveMode = false;
    }

    public GameWallDialogImpl(Activity activity, Bee7GameWallManager manager, List<AppOffer> miniGames) {
        this(activity, manager, null, null, miniGames, true);
    }

    public GameWallDialogImpl(Activity activity, Bee7GameWallManager manager, List<AppOffer> miniGames, boolean showNotifications) {
        this(activity, manager, null, null, miniGames, showNotifications);
    }

    public GameWallDialogImpl(Activity activity, Bee7GameWallManager manager, String apiKey, String vendorId, List<AppOffer> miniGames) {
        this(activity, manager, apiKey, vendorId, miniGames, true);
    }

    public GameWallDialogImpl(Activity activity, Bee7GameWallManager manager, String apiKey, String vendorId, List<AppOffer> miniGames, boolean showNotifications) {
        if (this.mGameWall == null) {
            try {
                this.mGameWall = new GameWallImpl(activity, manager, apiKey, vendorId, miniGames, showNotifications);
                this.mGameWall.checkForClaimData(activity.getIntent());
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to init game wall", new Object[0]);
            }
        }
    }

    public void resume() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "resume()", new Object[0]);
        if (this.mGameWall != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW resumed", new Object[0]);
            this.mGameWall.resume();
        }
    }

    public void pause() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "pause()", new Object[0]);
        if (this.mGameWall != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW paused", new Object[0]);
            this.mGameWall.pause();
        }
    }

    public void destroy() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "destroy()", new Object[0]);
        if (this.mGameWall != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "GW destroyed", new Object[0]);
            this.mGameWall.destroy();
            this.mGameWall = null;
        }
    }

    public void checkForClaimData(Intent intent) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "checkForClaimData()", new Object[0]);
        if (this.mGameWall != null && intent != null) {
            this.mGameWall.checkForClaimData(intent);
        }
    }

    public void setAgeGate(boolean hasPassed) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setAgeGate()", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.setAgeGate(hasPassed);
        }
    }

    public void setImmersiveMode(boolean _immersiveMode) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setImmersiveMode()", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.setAgeGate(_immersiveMode);
        }
    }

    public void show(Activity activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "show()", new Object[0]);
        try {
            if (this.dialog == null) {
                if (activity != null) {
                    this.dialog = new Bee7GameWallDialog(activity, immersiveMode);
                    this.dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bee7.gamewall.GameWallDialogImpl.1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public void onCancel(DialogInterface dialog) {
                            if (GameWallDialogImpl.this.mGameWall != null) {
                                GameWallDialogImpl.this.mGameWall.hide();
                            }
                        }
                    });
                    this.dialog.setOnBackPressedListener(new Bee7GameWallDialog.OnBackPressedListener() { // from class: com.bee7.gamewall.GameWallDialogImpl.2
                        @Override // com.bee7.gamewall.dialogs.Bee7GameWallDialog.OnBackPressedListener
                        public void onBackPressed() {
                            if (GameWallDialogImpl.this.mGameWall != null) {
                                GameWallDialogImpl.this.mGameWall.onBackPressed();
                            } else {
                                GameWallDialogImpl.this.dialog.dismiss();
                            }
                        }
                    });
                    this.mGameWall.show(this.dialog);
                    com.bee7.sdk.common.util.Logger.debug(TAG, "GW starting dialog", new Object[0]);
                }
            } else if (this.mGameWall != null) {
                this.mGameWall.show(this.dialog);
                com.bee7.sdk.common.util.Logger.debug(TAG, "GW showed", new Object[0]);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to show game wall", new Object[0]);
        }
    }

    public boolean canShowReward(Reward reward, Activity activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "canShowReward()", new Object[0]);
        if (this.mGameWall != null) {
            return this.mGameWall.canShowReward(reward, activity);
        }
        return false;
    }

    public boolean showReward(Reward reward, Activity activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "showReward()", new Object[0]);
        if (this.mGameWall == null) {
            return false;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "GW show reward on main activity", new Object[0]);
        return this.mGameWall.showReward(reward, activity);
    }

    public void onGameWallButtonImpression() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "onGameWallButtonImpression()", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.onGameWallButtonImpression();
        }
    }

    public void updateView() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "updateView()", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.updateView();
        }
    }

    public void hide() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "hide()", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.hide();
        }
    }

    public void setTestVariant(String testId) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setTestVariant " + testId, new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.setTestVariant(testId);
        }
    }

    public void requestAppOffersOfType(Publisher.AppOffersType type) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "requestAppOffersOfType " + type, new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.requestAppOffersOfType(type);
        }
    }

    public void updateMiniGames(List<AppOffer> miniGames) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "updateMiniGames", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.updateMiniGames(miniGames);
        }
    }

    public void setBee7GameWallViewsInterface(Bee7GameWallViewsInterface bee7GameWallViewsInterface) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setBee7GameWallViewsInterface", new Object[0]);
        if (bee7GameWallViewsInterface != null) {
            this.mGameWall.setBee7GameWallViewsInterface(bee7GameWallViewsInterface);
        }
    }

    public void setOnOfferListener(OnOfferListener onOfferListener) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setOnOfferListener", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.setOnOfferListener(onOfferListener);
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void toggleNotificationShowing(boolean enableNotifications) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "toggleNotificationShowing " + enableNotifications, new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.toggleNotificationShowing(enableNotifications);
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void setVirtualCurrencyState(boolean lowCurrency) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setVirtualCurrencyState " + lowCurrency, new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.setVirtualCurrencyState(lowCurrency);
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public boolean isBannerNotificationShown() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "isBannerNotificationShown", new Object[0]);
        if (this.mGameWall != null) {
            return this.mGameWall.isBannerNotificationShown();
        }
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public Reward showBannerNotification(View anchorView, BannerNotificationPosition bannerNotificationPosition) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "showBannerNotification", new Object[0]);
        if (this.mGameWall != null) {
            return this.mGameWall.showBannerNotification(anchorView, bannerNotificationPosition);
        }
        return null;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void closeBannerNotification() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "closeBannerNotification", new Object[0]);
        if (this.mGameWall != null) {
            this.mGameWall.closeBannerNotification();
        }
    }
}
