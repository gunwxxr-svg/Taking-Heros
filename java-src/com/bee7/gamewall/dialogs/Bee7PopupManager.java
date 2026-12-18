package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.bee7.gamewall.BannerNotification;
import com.bee7.gamewall.BannerNotificationNotify;
import com.bee7.gamewall.GameWallView;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV2;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class Bee7PopupManager {
    private static final String TAG = null;
    private BannerNotification bannerNotification;
    private BannerNotificationNotify bannerNotificationNotify;
    private Bee7PopupWindow bee7PopupWindow;
    private Bee7PopupWindowView bee7PopupWindowView;
    private Context context;
    private Bee7GameWallManagerV2 gameWallManagerV2;
    private GameWallView gameWallView;
    private DefaultPublisher mPublisher;
    private boolean clickOnBannerHappened = false;
    private boolean timeoutHappened = false;
    private long shownTimestamp = 0;
    private PopupWindow.OnDismissListener onDismissListener = new PopupWindow.OnDismissListener() { // from class: com.bee7.gamewall.dialogs.Bee7PopupManager.1
        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (!Bee7PopupManager.this.clickOnBannerHappened && !Bee7PopupManager.this.timeoutHappened && Bee7PopupManager.this.mPublisher != null) {
                Bee7PopupManager.this.mPublisher.onBannerNotificationEvent(Bee7PopupManager.this.getBannerType(), Bee7PopupManager.this.getLayoutType(), 3);
                Bee7PopupManager.this.cancelNotify();
                Bee7PopupManager.this.dismissNotify();
            }
            if (Bee7PopupManager.this.gameWallManagerV2 != null) {
                Bee7PopupManager.this.gameWallManagerV2.onBannerNotificationVisibilityChanged(false);
            }
        }
    };
    private GamewallBannerInterface gamewallBannerInterface = new GamewallBannerInterface() { // from class: com.bee7.gamewall.dialogs.Bee7PopupManager.2
        @Override // com.bee7.gamewall.dialogs.Bee7PopupManager.GamewallBannerInterface
        public void OnBannerClick() {
            Bee7PopupManager.this.clickOnBannerHappened = true;
            if (Bee7PopupManager.this.gameWallView == null || (Bee7PopupManager.this.gameWallView != null && !Bee7PopupManager.this.gameWallView.isShown())) {
                if (Bee7PopupManager.this.mPublisher != null) {
                    Bee7PopupManager.this.mPublisher.onBannerNotificationEvent(Bee7PopupManager.this.getBannerType(), Bee7PopupManager.this.getLayoutType(), 1);
                }
                Bee7PopupManager.this.dismiss();
                Bee7PopupManager.this.gameWallManagerV2.onBannerNotificationClick();
                Bee7PopupManager.this.gameWallManagerV2.onGameWallShowRequest();
            }
            if (Bee7PopupManager.this.gameWallView != null && Bee7PopupManager.this.gameWallView.isShown() && Bee7PopupManager.this.mPublisher != null) {
                Bee7PopupManager.this.mPublisher.onBannerNotificationEvent(Bee7PopupManager.this.getBannerType(), Bee7PopupManager.this.getLayoutType(), 1);
            }
            Bee7PopupManager.this.dismiss();
            Bee7PopupManager.this.dismissNotify();
        }

        @Override // com.bee7.gamewall.dialogs.Bee7PopupManager.GamewallBannerInterface
        public void OnCloseClick() {
            Bee7PopupManager.this.clickOnBannerHappened = true;
            if (Bee7PopupManager.this.gameWallView == null || (Bee7PopupManager.this.gameWallView != null && !Bee7PopupManager.this.gameWallView.isShown())) {
                if (Bee7PopupManager.this.mPublisher != null) {
                    Bee7PopupManager.this.mPublisher.onBannerNotificationEvent(Bee7PopupManager.this.getBannerType(), Bee7PopupManager.this.getLayoutType(), 2);
                }
                Bee7PopupManager.this.dismiss();
                Bee7PopupManager.this.gameWallManagerV2.onBannerNotificationClick();
            }
            if (Bee7PopupManager.this.gameWallView != null && Bee7PopupManager.this.gameWallView.isShown() && Bee7PopupManager.this.mPublisher != null) {
                Bee7PopupManager.this.mPublisher.onBannerNotificationEvent(Bee7PopupManager.this.getBannerType(), Bee7PopupManager.this.getLayoutType(), 2);
            }
            Bee7PopupManager.this.dismiss();
            Bee7PopupManager.this.dismissNotify();
        }
    };

    public interface GamewallBannerInterface {
        void OnBannerClick();

        void OnCloseClick();
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/Bee7PopupManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/Bee7PopupManager;-><clinit>()V");
            safedk_Bee7PopupManager_clinit_4887c33959e7eee10e75b87525bde7bc();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/Bee7PopupManager;-><clinit>()V");
        }
    }

    static void safedk_Bee7PopupManager_clinit_4887c33959e7eee10e75b87525bde7bc() {
        TAG = Bee7PopupManager.class.getSimpleName();
    }

    public Bee7PopupManager(Context _context, View anchorView, BannerNotificationPosition bannerNotificationPosition, BannerNotification bannerNotification, DefaultPublisher mPublisher, Bee7GameWallManagerV2 _gameWallManagerV2, GameWallView gameWallView, BannerNotificationNotify bannerNotificationNotify) {
        this.gameWallManagerV2 = _gameWallManagerV2;
        this.context = _context;
        this.mPublisher = mPublisher;
        this.bannerNotification = bannerNotification;
        this.bannerNotificationNotify = bannerNotificationNotify;
        this.gameWallView = gameWallView;
        this.bee7PopupWindowView = new Bee7PopupWindowView(this.context, bannerNotification, mPublisher, this.gamewallBannerInterface);
        this.bee7PopupWindow = new Bee7PopupWindow(this.bee7PopupWindowView.getView(), -1, -2, true, bannerNotificationPosition, gameWallView, this.onDismissListener);
        this.bee7PopupWindow.showAsDropDown(anchorView);
    }

    public boolean isShowing() {
        if (this.bee7PopupWindow != null) {
            return this.bee7PopupWindow.isShowing();
        }
        return false;
    }

    public void dismiss(boolean userDismissed) {
        if (this.mPublisher != null) {
            if (userDismissed) {
                this.mPublisher.onBannerNotificationEvent(getBannerType(), getLayoutType(), 3);
            } else {
                this.timeoutHappened = true;
                this.mPublisher.onBannerNotificationEvent(getBannerType(), getLayoutType(), 4);
            }
        }
        dismiss();
    }

    public boolean dismissedPrematurely() {
        if (this.mPublisher.getBannerNotificationConfig() == null || (System.currentTimeMillis() - this.shownTimestamp) - 200 >= this.mPublisher.getBannerNotificationConfig().getDisplayTimeSecsMultiple() || !this.mPublisher.getBannerNotificationConfig().getNotificationShowAgain()) {
            return false;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "Banner was dismissed prematurely DisplayTimeSecsMultiple: " + this.mPublisher.getBannerNotificationConfig().getDisplayTimeSecsMultiple() + ", time shown: " + ((System.currentTimeMillis() - this.shownTimestamp) - 200), new Object[0]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismiss() {
        if (this.bee7PopupWindow != null && this.bee7PopupWindow.isShowing()) {
            this.bee7PopupWindow.dismiss();
            cancelNotify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelNotify() {
        if (this.bannerNotificationNotify != null) {
            this.bannerNotificationNotify.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissNotify() {
        if (this.bannerNotificationNotify != null) {
            this.bannerNotificationNotify.dismiss();
        }
    }

    public void show() {
        if (this.bee7PopupWindow != null) {
            this.bee7PopupWindow.show();
            this.shownTimestamp = System.currentTimeMillis();
            if (this.mPublisher != null) {
                this.mPublisher.onBannerNotificationEvent(getBannerType(), getLayoutType(), 0);
            }
            if (this.gameWallManagerV2 != null) {
                this.gameWallManagerV2.onBannerNotificationVisibilityChanged(true);
            }
        }
    }

    public BannerNotification.BannerNotificationType getBannerNotificationType() {
        return this.bannerNotification.getBannerNotificationType();
    }

    /* JADX INFO: renamed from: com.bee7.gamewall.dialogs.Bee7PopupManager$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$gamewall$BannerNotification$BannerNotificationType = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/Bee7PopupManager$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/Bee7PopupManager$3;-><clinit>()V");
                safedk_Bee7PopupManager$3_clinit_177a9499b28cca39cd3e7bfa23bb206d();
                startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/Bee7PopupManager$3;-><clinit>()V");
            }
        }

        static void safedk_Bee7PopupManager$3_clinit_177a9499b28cca39cd3e7bfa23bb206d() {
            $SwitchMap$com$bee7$gamewall$BannerNotification$BannerNotificationType = new int[BannerNotification.BannerNotificationType.values().length];
            try {
                $SwitchMap$com$bee7$gamewall$BannerNotification$BannerNotificationType[BannerNotification.BannerNotificationType.REWARD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$gamewall$BannerNotification$BannerNotificationType[BannerNotification.BannerNotificationType.LOW_CURRENCY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$bee7$gamewall$BannerNotification$BannerNotificationType[BannerNotification.BannerNotificationType.REMINDER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public int getBannerType() {
        switch (AnonymousClass3.$SwitchMap$com$bee7$gamewall$BannerNotification$BannerNotificationType[this.bannerNotification.getBannerNotificationType().ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            default:
                return 0;
        }
    }

    public int getLayoutType() {
        return this.bee7PopupWindowView.getLayoutType();
    }
}
