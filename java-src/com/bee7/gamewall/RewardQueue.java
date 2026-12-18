package com.bee7.gamewall;

import android.app.Activity;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class RewardQueue {
    public static final String TAG = null;
    private Activity activity;
    private boolean immersiveMode;
    private boolean isProcessing;
    private DefaultPublisher mPublisher;
    private Queue<NotifyReward> q = new LinkedList();

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/RewardQueue;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/RewardQueue;-><clinit>()V");
            safedk_RewardQueue_clinit_c5b219363e1f77c7e194883be9ccdc77();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/RewardQueue;-><clinit>()V");
        }
    }

    static void safedk_RewardQueue_clinit_c5b219363e1f77c7e194883be9ccdc77() {
        TAG = RewardQueue.class.getName();
    }

    public RewardQueue(DefaultPublisher publisher) {
        this.mPublisher = publisher;
    }

    public synchronized RewardQueue addMessage(NotifyReward msg) {
        if (this.isProcessing || msg.queueOnStoppedQueue) {
            this.q.offer(msg);
            msg.messageQueue = this;
            if (this.q.size() == 1 && this.isProcessing) {
                msg.activity = this.activity;
                msg.exec(this.mPublisher);
            }
        }
        return this;
    }

    public synchronized RewardQueue removeMessage() {
        if (this.isProcessing) {
            this.q.poll();
            if (this.q.size() != 0) {
                NotifyReward msg = this.q.peek();
                msg.activity = this.activity;
                msg.exec(this.mPublisher);
            }
        }
        return this;
    }

    public synchronized RewardQueue dropMessage() {
        this.q.poll();
        return this;
    }

    public synchronized RewardQueue startProcessing(Activity activity, boolean immersiveMode) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "startProcessing", new Object[0]);
        if (!this.isProcessing) {
            this.immersiveMode = immersiveMode;
            this.activity = activity;
            this.isProcessing = true;
            NotifyReward msg = this.q.peek();
            if (msg == null) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "msg == null", new Object[0]);
            } else {
                msg.activity = activity;
                com.bee7.sdk.common.util.Logger.debug(TAG, "msg.exec()", new Object[0]);
                msg.exec(this.mPublisher);
            }
        }
        return this;
    }

    public boolean getImmersiveMode() {
        return this.immersiveMode;
    }

    public void setImmersiveMode(boolean immersiveMode) {
        this.immersiveMode = immersiveMode;
    }
}
