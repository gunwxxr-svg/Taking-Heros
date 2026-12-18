package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.bee7.gamewall.dialogs.Bee7PopupManager;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV2;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.util.SharedPreferencesNotificationsHelper;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class BannerNotificationQueue {
    public static final String TAG = null;
    private View anchorView;
    private BannerNotificationPosition bannerNotificationPosition;
    private Context context;
    private Bee7GameWallManagerV2 gameWallManagerV2;
    private GameWallView gameWallView;
    private boolean isProcessing;
    private DefaultPublisher mPublisher;
    private boolean showNotifications;
    private Bee7PopupManager tempBee7PopupManager;
    private Queue<BannerNotificationNotify> queue = new LinkedList();
    public boolean isGWShown = false;
    private boolean showNotificationsOnGameWall = true;
    private boolean moreThanOneBannersInQueue = false;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/BannerNotificationQueue;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/BannerNotificationQueue;-><clinit>()V");
            safedk_BannerNotificationQueue_clinit_9d45740ba84f397e25c61f54304a9a6c();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/BannerNotificationQueue;-><clinit>()V");
        }
    }

    static void safedk_BannerNotificationQueue_clinit_9d45740ba84f397e25c61f54304a9a6c() {
        TAG = BannerNotificationQueue.class.getName();
    }

    public BannerNotificationQueue(Context context, Bee7GameWallManagerV2 manager, boolean showNotifications) {
        this.context = context;
        this.gameWallManagerV2 = manager;
        this.showNotifications = showNotifications;
    }

    public synchronized Reward addMessage(BannerNotificationNotify msg) {
        Reward reward = null;
        synchronized (this) {
            if (this.isProcessing || msg.queueOnStoppedQueue) {
                this.queue.offer(msg);
                msg.messageQueue = this;
                msg.context = this.context;
                if (this.queue.size() == 1 && this.isProcessing) {
                    com.bee7.sdk.common.util.Logger.debug(TAG, "addMessage exec queue.size() == 1 && isProcessing", new Object[0]);
                    if (this.anchorView == null || this.anchorView.getWindowToken() == null) {
                        com.bee7.sdk.common.util.Logger.debug(TAG, "anchorView is null, requesting onBannerNotificationShowRequest", new Object[0]);
                        this.isProcessing = false;
                        this.gameWallManagerV2.onBannerNotificationShowRequest();
                    } else {
                        msg.exec(this.anchorView, this.bannerNotificationPosition, this.mPublisher, this.gameWallManagerV2, this.gameWallView, false);
                        if (msg.getBannerNotification() instanceof BannerNotificationWithReward) {
                            reward = ((BannerNotificationWithReward) msg.getBannerNotification()).getReward();
                        }
                    }
                }
            }
        }
        return reward;
    }

    public synchronized Reward runNextMessage() {
        if (this.isProcessing) {
            if (this.queue.size() == 0) {
                this.isProcessing = false;
                this.moreThanOneBannersInQueue = false;
            } else {
                this.isProcessing = false;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationQueue.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bee7.sdk.common.util.Logger.debug(BannerNotificationQueue.TAG, "runNextMessage gameWallManagerV2.onBannerNotificationShowRequest();", new Object[0]);
                        BannerNotificationQueue.this.gameWallManagerV2.onBannerNotificationShowRequest();
                    }
                }, this.context.getResources().getInteger(R.integer.bee7_notification_banner_anim_speed));
            }
        }
        return null;
    }

    public synchronized BannerNotificationQueue dropMessage() {
        this.queue.poll();
        return this;
    }

    public synchronized Reward startProcessing(Context context, View anchorView, BannerNotificationPosition bannerNotificationPosition, Bee7GameWallManagerV2 gameWallManagerV2, GameWallView gameWallView) {
        Reward reward = null;
        synchronized (this) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "startProcessing, enabled " + this.showNotifications, new Object[0]);
            if (!this.isProcessing) {
                this.context = context;
                this.bannerNotificationPosition = bannerNotificationPosition;
                this.gameWallManagerV2 = gameWallManagerV2;
                this.anchorView = anchorView;
                this.gameWallView = gameWallView;
                this.isProcessing = true;
                BannerNotificationNotify msg = this.queue.peek();
                if (msg != null) {
                    if (this.queue.size() > 1) {
                        this.moreThanOneBannersInQueue = true;
                    }
                    msg.context = context;
                    com.bee7.sdk.common.util.Logger.debug(TAG, "startProcessing exec", new Object[0]);
                    msg.exec(anchorView, bannerNotificationPosition, this.mPublisher, gameWallManagerV2, gameWallView, this.moreThanOneBannersInQueue);
                    if (msg.getBannerNotification() instanceof BannerNotificationWithReward) {
                        reward = ((BannerNotificationWithReward) msg.getBannerNotification()).getReward();
                        this.mPublisher.removePendingReward(((BannerNotificationWithReward) msg.getBannerNotification()).getPendingId());
                    }
                }
            }
        }
        return reward;
    }

    public synchronized boolean isEmpty() {
        return this.queue == null || this.queue.isEmpty();
    }

    public void stop() {
        if (this.tempBee7PopupManager != null && this.tempBee7PopupManager.isShowing()) {
            this.tempBee7PopupManager.dismiss(false);
            boolean dismissedPrematurely = this.tempBee7PopupManager.dismissedPrematurely();
            if (!dismissedPrematurely) {
                dropMessage();
                clearNonRewardBannersFromQueue();
            } else {
                triggerDelayedBannerRequest();
            }
        }
        this.isProcessing = false;
        this.moreThanOneBannersInQueue = this.queue.size() > 1;
    }

    public boolean isProcessing() {
        return this.isProcessing;
    }

    public void setBannerNotificationConfig(DefaultPublisher mPublisher) {
        this.mPublisher = mPublisher;
    }

    public void addToSessionBannerNotificationCount() {
        SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(this.context, this.mPublisher);
        helper.addToSessionBannerNotificationCount();
    }

    public boolean isBannerNotificationAllowedToShow(BannerNotification.BannerNotificationType bannerNotificationType) {
        SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(this.context, this.mPublisher);
        return bannerNotificationType == BannerNotification.BannerNotificationType.REWARD || (!this.isGWShown && this.queue.size() < this.mPublisher.getBannerNotificationConfig().getBannersPerSession() && helper.isBannerNotificationAllowedToShow(bannerNotificationType.toString()));
    }

    public void reportPopup(Bee7PopupManager bee7PopupManager) {
        this.tempBee7PopupManager = bee7PopupManager;
        SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(this.context, this.mPublisher);
        helper.saveUsedMessageConfig(bee7PopupManager.getBannerNotificationType().toString());
    }

    public boolean isBannerNotificationShown() {
        return this.tempBee7PopupManager != null && this.tempBee7PopupManager.isShowing();
    }

    public boolean areAnyBannerNotificationsPending() {
        return this.queue != null && this.queue.size() > 0;
    }

    public void setGWVisibility(boolean isGWShown) {
        this.isGWShown = isGWShown;
        this.showNotificationsOnGameWall = isGWShown;
    }

    public void setVirtualCurrencyState(boolean lowCurrency) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "setVirtualCurrencyState " + lowCurrency, new Object[0]);
        try {
            if (this.mPublisher != null && this.mPublisher.getBannerNotificationConfig() != null && this.mPublisher.getBannerNotificationConfig().isEnabled()) {
                SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(this.context, this.mPublisher);
                helper.setVirtualCurrencyState(lowCurrency);
                if (lowCurrency && helper.shouldShowLowCurrencyBanner(Utils.getNumberOfItemsInGwUnitListHolder(this.context), Utils.isPortrate(this.context))) {
                    addLowCurrencyNotificationBannerToQueue();
                }
            }
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e, "reportLowVirtualCurrency {0}", e.getMessage());
        }
    }

    public void addLowCurrencyNotificationBannerToQueue() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "addReminderNotificationBannerToQueue", new Object[0]);
        if (this.mPublisher != null && this.mPublisher.getBannerNotificationConfig() != null) {
            BannerNotificationNotify bannerNotificationNotify = new BannerNotificationNotify(this.context, new BannerNotification(BannerNotification.BannerNotificationType.LOW_CURRENCY));
            bannerNotificationNotify.queueOnStoppedQueue = true;
            addNotificationBannerToQueue(bannerNotificationNotify);
        }
    }

    private void addNotificationBannerToQueue(BannerNotificationNotify bannerNotificationNotify) {
        if (isBannerNotificationAllowedToShow(bannerNotificationNotify.getBannerNotification().bannerNotificationType)) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "addNotificationBannerToQueue", new Object[0]);
            addMessage(bannerNotificationNotify);
            int delay = 0;
            if (this.queue.size() > 0) {
                delay = 1000;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationQueue.2
                @Override // java.lang.Runnable
                public void run() {
                    BannerNotificationQueue.this.triggerBannerRequest();
                }
            }, delay);
        }
    }

    public void toggleNotificationShowing(boolean enableNotifications) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.enableNotificationShowing() " + enableNotifications, new Object[0]);
        this.showNotifications = enableNotifications;
        if (this.showNotifications) {
            if (areAnyBannerNotificationsPending() && !isProcessing()) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.onBannerNotificationShowRequest();", new Object[0]);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationQueue.3
                    @Override // java.lang.Runnable
                    public void run() {
                        BannerNotificationQueue.this.gameWallManagerV2.onBannerNotificationShowRequest();
                    }
                });
                return;
            }
            return;
        }
        closeBannerNotification();
    }

    public void toggleNotificationShowingOnGameWall(boolean enableNotifications) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.toggleNotificationShowingOnGameWall() " + enableNotifications, new Object[0]);
        this.showNotificationsOnGameWall = enableNotifications;
        if (this.showNotificationsOnGameWall) {
            if (areAnyBannerNotificationsPending() && !isProcessing()) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.onBannerNotificationShowRequest();", new Object[0]);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationQueue.4
                    @Override // java.lang.Runnable
                    public void run() {
                        BannerNotificationQueue.this.gameWallManagerV2.onBannerNotificationShowRequest();
                    }
                });
                return;
            }
            return;
        }
        closeBannerNotification();
    }

    public void closeBannerNotification() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "closeBannerNotification isProcessing: " + isProcessing(), new Object[0]);
        if (isProcessing()) {
            stop();
        }
    }

    public void addReminderNotificationBannerToQueue() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "addReminderNotificationBannerToQueue", new Object[0]);
        if (this.mPublisher != null && this.mPublisher.getBannerNotificationConfig() != null) {
            BannerNotificationNotify bannerNotificationNotify = new BannerNotificationNotify(this.context, new BannerNotification(BannerNotification.BannerNotificationType.REMINDER));
            bannerNotificationNotify.queueOnStoppedQueue = true;
            addNotificationBannerToQueue(bannerNotificationNotify);
        }
    }

    public void addRewardNotificationBannerToQueue(String amountStr, Bitmap appIcon, Drawable bitmapPublisherIcon, Reward reward) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "addRewardNotificationBannerToQueue", new Object[0]);
        if (this.mPublisher != null && this.mPublisher.getBannerNotificationConfig() != null) {
            BannerNotificationNotify bannerNotificationNotify = new BannerNotificationNotify(this.context, new BannerNotificationWithReward(amountStr, appIcon, this.context.getResources().getDrawable(R.drawable.bee7_icon_reward), bitmapPublisherIcon, reward));
            bannerNotificationNotify.queueOnStoppedQueue = true;
            clearNonRewardBannersFromQueue();
            addNotificationBannerToQueue(bannerNotificationNotify);
        }
    }

    public void clearNonRewardBannersFromQueue() {
        if (this.queue != null && this.queue.size() > 0) {
            BannerNotificationNotify bannerNotificationNotify1 = this.queue.peek();
            if (bannerNotificationNotify1.getBannerNotification().getBannerNotificationType() != BannerNotification.BannerNotificationType.REWARD) {
                this.queue.poll();
                clearNonRewardBannersFromQueue();
            }
        }
    }

    public void triggerDelayedBannerRequest() {
        new Handler().postDelayed(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationQueue.5
            @Override // java.lang.Runnable
            public void run() {
                BannerNotificationQueue.this.triggerBannerRequest();
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void triggerBannerRequest() {
        if (this.isGWShown) {
            if (!isProcessing() && this.showNotificationsOnGameWall) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.onBannerNotificationShowRequest();", new Object[0]);
                this.gameWallManagerV2.onBannerNotificationShowRequest();
                return;
            }
            return;
        }
        if (!isProcessing() && this.showNotifications) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.onBannerNotificationShowRequest();", new Object[0]);
            this.gameWallManagerV2.onBannerNotificationShowRequest();
        }
    }

    public void resumeNotificationShowingOnGameWall() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "resumeNotificationShowingOnGameWall ", new Object[0]);
        if (this.showNotificationsOnGameWall && areAnyBannerNotificationsPending() && !isProcessing()) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "gameWallManagerV2.onBannerNotificationShowRequest();", new Object[0]);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationQueue.6
                @Override // java.lang.Runnable
                public void run() {
                    BannerNotificationQueue.this.gameWallManagerV2.onBannerNotificationShowRequest();
                }
            });
        }
    }
}
