package com.bee7.gamewall;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.bee7.gamewall.dialogs.DialogReward;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyReward {
    public static final String TAG = null;
    public Activity activity;
    private DialogReward dialogReward;
    protected boolean dontRun;
    public long executeTime;
    private Handler handler;
    private Bitmap mAppIcon;
    private DisplayedChangeListener mDisplayedListener;
    private Drawable mPublisherIcon;
    private String mText;
    private Drawable mVCIcon;
    private boolean mVideoReward;
    public RewardQueue messageQueue;
    private long now;
    public String pendingId;
    public boolean queueOnStoppedQueue;
    protected Lock msgLock = new ReentrantLock();
    private Runnable runnable = new Runnable() { // from class: com.bee7.gamewall.NotifyReward.3
        @Override // java.lang.Runnable
        public void run() {
            NotifyReward.this.removeBubble(true, NotifyReward.this.now);
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    public interface DisplayedChangeListener {
        void onDisplayedChange(boolean z);
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/NotifyReward;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/NotifyReward;-><clinit>()V");
            safedk_NotifyReward_clinit_b9471ce5baa925465d2613ef83932704();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/NotifyReward;-><clinit>()V");
        }
    }

    static void safedk_NotifyReward_clinit_b9471ce5baa925465d2613ef83932704() {
        TAG = NotifyReward.class.getName();
    }

    public NotifyReward(DisplayedChangeListener displayedListener) {
        this.mDisplayedListener = displayedListener;
    }

    public NotifyReward addMsg(String text, Bitmap appIcon, Drawable vcIcon, Drawable publisherIcon, boolean videoReward, String pendingId) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "addMsg isVideoReward " + videoReward, new Object[0]);
        this.mText = text;
        this.mAppIcon = appIcon;
        this.mVCIcon = vcIcon;
        this.mPublisherIcon = publisherIcon;
        this.mVideoReward = videoReward;
        this.pendingId = pendingId;
        return this;
    }

    public synchronized boolean exec(DefaultPublisher publisher) {
        this.dontRun = false;
        this.now = System.currentTimeMillis();
        this.executeTime = this.now;
        this.handler = new Handler();
        if (publisher != null) {
            publisher.removePendingReward(this.pendingId);
        }
        this.dialogReward = new DialogReward(this.activity, this.mVideoReward, this.messageQueue.getImmersiveMode());
        this.dialogReward.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bee7.gamewall.NotifyReward.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                NotifyReward.this.handler.removeCallbacks(NotifyReward.this.runnable);
                NotifyReward.this.runnable.run();
            }
        });
        this.activity.runOnUiThread(new Runnable() { // from class: com.bee7.gamewall.NotifyReward.2
            @Override // java.lang.Runnable
            public void run() {
                com.bee7.sdk.common.util.Logger.debug(NotifyReward.TAG, "exec runOnUiThread run", new Object[0]);
                NotifyReward.this.msgLock.lock();
                try {
                    if (!NotifyReward.this.dontRun) {
                        NotifyReward.this.dialogReward.show(NotifyReward.this.mText, NotifyReward.this.mAppIcon, NotifyReward.this.mVCIcon, NotifyReward.this.mPublisherIcon);
                    }
                } finally {
                    NotifyReward.this.msgLock.unlock();
                }
            }
        });
        this.handler.postDelayed(this.runnable, 10000L);
        return true;
    }

    public synchronized void removeBubble(boolean removeMsg, long tm) {
        if (tm == this.executeTime || tm == 0) {
            this.msgLock.lock();
            try {
                this.dontRun = true;
                this.msgLock.unlock();
                if (this.dialogReward != null) {
                    if (this.dialogReward.isShowing()) {
                        try {
                            this.dialogReward.dismiss();
                        } catch (Exception e) {
                            com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to dismiss reward dialog, already removed.", new Object[0]);
                        }
                    }
                    long now = System.currentTimeMillis();
                    if (removeMsg) {
                        this.messageQueue.removeMessage();
                    } else if (now - this.executeTime > RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS) {
                        this.messageQueue.dropMessage();
                    }
                    if (this.mDisplayedListener != null) {
                        this.mDisplayedListener.onDisplayedChange(false);
                    }
                }
            } catch (Throwable th) {
                this.msgLock.unlock();
                throw th;
            }
        }
    }
}
