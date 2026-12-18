package com.bee7.gamewall;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.bee7.gamewall.dialogs.Bee7PopupManager;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV2;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class BannerNotificationNotify {
    public static final String TAG = null;
    private BannerNotification bannerNotification;
    private Bee7PopupManager bee7PopupManager;
    public Context context;
    protected boolean dontRun;
    public long executeTime;
    private Handler handler;
    public BannerNotificationQueue messageQueue;
    private long now;
    public boolean queueOnStoppedQueue;
    protected Lock msgLock = new ReentrantLock();
    private long notificationBannerDisplayTime = 3;
    private Runnable runnable = new Runnable() { // from class: com.bee7.gamewall.BannerNotificationNotify.2
        @Override // java.lang.Runnable
        public void run() {
            BannerNotificationNotify.this.removeBubble(true, BannerNotificationNotify.this.now);
        }
    };

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/BannerNotificationNotify;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/BannerNotificationNotify;-><clinit>()V");
            safedk_BannerNotificationNotify_clinit_54f5351e7f178f75eb674b952fb0ffab();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/BannerNotificationNotify;-><clinit>()V");
        }
    }

    static void safedk_BannerNotificationNotify_clinit_54f5351e7f178f75eb674b952fb0ffab() {
        TAG = BannerNotificationNotify.class.getName();
    }

    public BannerNotificationNotify(Context context, BannerNotification bannerNotification) {
        this.context = context;
        this.bannerNotification = bannerNotification;
    }

    public synchronized boolean exec(View anchorView, BannerNotificationPosition bannerNotificationPosition, DefaultPublisher mPublisher, Bee7GameWallManagerV2 gameWallManagerV2, GameWallView gameWallView, boolean moreThanOneInQueue) {
        boolean z = false;
        synchronized (this) {
            if (this.context != null) {
                this.dontRun = false;
                this.now = System.currentTimeMillis();
                this.executeTime = this.now;
                this.handler = new Handler();
                this.bee7PopupManager = new Bee7PopupManager(this.context, anchorView, bannerNotificationPosition, this.bannerNotification, mPublisher, gameWallManagerV2, gameWallView, this);
                new Handler().post(new Runnable() { // from class: com.bee7.gamewall.BannerNotificationNotify.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BannerNotificationNotify.this.msgLock.lock();
                        try {
                            if (!BannerNotificationNotify.this.dontRun) {
                                BannerNotificationNotify.this.messageQueue.addToSessionBannerNotificationCount();
                                BannerNotificationNotify.this.messageQueue.reportPopup(BannerNotificationNotify.this.bee7PopupManager);
                                BannerNotificationNotify.this.bee7PopupManager.show();
                                if (BannerNotificationNotify.this.getBannerNotification() instanceof BannerNotificationWithReward) {
                                    ((BannerNotificationWithReward) BannerNotificationNotify.this.getBannerNotification()).setReward(null);
                                }
                            }
                        } finally {
                            BannerNotificationNotify.this.msgLock.unlock();
                        }
                    }
                });
                if (mPublisher != null && mPublisher.getBannerNotificationConfig() != null) {
                    this.notificationBannerDisplayTime = mPublisher.getBannerNotificationConfig().getDisplayTime();
                    if (moreThanOneInQueue) {
                        this.notificationBannerDisplayTime = mPublisher.getBannerNotificationConfig().getDisplayTimeSecsMultiple();
                    }
                }
                this.handler.postDelayed(this.runnable, this.notificationBannerDisplayTime);
                z = true;
            }
        }
        return z;
    }

    public synchronized void removeBubble(boolean runNextMessage, long tm) {
        if (tm == this.executeTime || tm == 0) {
            this.msgLock.lock();
            try {
                this.dontRun = true;
                this.msgLock.unlock();
                if (this.bee7PopupManager != null) {
                    if (this.bee7PopupManager.isShowing()) {
                        try {
                            this.bee7PopupManager.dismiss(false);
                        } catch (Exception e) {
                            com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to dismiss reward dialog, already removed.", new Object[0]);
                        }
                    }
                    this.messageQueue.dropMessage();
                    if (runNextMessage) {
                        this.messageQueue.runNextMessage();
                    }
                }
            } catch (Throwable th) {
                this.msgLock.unlock();
                throw th;
            }
        }
    }

    public synchronized void cancel() {
        try {
            this.handler.removeCallbacks(this.runnable);
        } catch (Exception e) {
        }
    }

    public synchronized void dismiss() {
        try {
            this.messageQueue.dropMessage();
            this.messageQueue.runNextMessage();
        } catch (Exception e) {
        }
    }

    public BannerNotification getBannerNotification() {
        return this.bannerNotification;
    }
}
