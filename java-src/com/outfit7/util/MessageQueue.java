package com.outfit7.util;

import android.app.Activity;
import com.outfit7.funnetworks.util.Logger;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class MessageQueue {
    public static final String TAG = MessageQueue.class.getName();
    private Activity activity;
    private boolean isProcessing;
    private MessageQueueCallback mqc;
    private LinkedList<NotifyMessage> q = new LinkedList<>();

    public interface MessageQueueCallback {
        void msgHidden();

        void msgShown();

        void queueStarted();

        void queueStopped();
    }

    public synchronized MessageQueue addMessage(NotifyMessage msg) {
        if (this.isProcessing || msg.queueOnStoppedQueue) {
            this.q.offer(msg);
            msg.messageQueue = this;
            if (this.q.size() == 1 && this.isProcessing) {
                msg.exec();
            }
        }
        return this;
    }

    public synchronized MessageQueue removeMessage() {
        this.q.poll();
        if (!this.q.isEmpty() && this.isProcessing) {
            NotifyMessage msg = this.q.peek();
            msg.activity = this.activity;
            msg.exec();
        }
        return this;
    }

    public synchronized MessageQueue dropMessage() {
        this.q.poll();
        return this;
    }

    public void setMessageQueueCallback(MessageQueueCallback mqc) {
        this.mqc = mqc;
    }

    void msgShown() {
        if (this.mqc != null) {
            this.mqc.msgShown();
        }
    }

    void msgHidden() {
        if (this.mqc != null) {
            this.mqc.msgHidden();
        }
    }

    public synchronized MessageQueue startProcessing(Activity activity) {
        Logger.debug("");
        if (!this.isProcessing) {
            Logger.debug("==1420==", "startProcessing");
            if (this.mqc != null) {
                this.mqc.queueStarted();
            }
            this.activity = activity;
            this.isProcessing = true;
            NotifyMessage msg = this.q.peek();
            if (msg != null) {
                msg.activity = activity;
                msg.exec();
            }
        }
        return this;
    }

    public synchronized MessageQueue stopProcessing() {
        Logger.debug("");
        if (this.isProcessing) {
            Logger.debug("==1420==", "stopProcessing");
            if (this.mqc != null) {
                this.mqc.queueStopped();
            }
        }
        this.isProcessing = false;
        NotifyMessage msg = this.q.peek();
        if (msg != null) {
            msg.removeBubble(false, 0L);
        }
        return this;
    }

    public int getQueueLength() {
        return this.q.size();
    }

    public synchronized MessageQueue processLastMessage(Activity activity) {
        if (!this.isProcessing) {
            Logger.debug("==1420==", "processLastMessage");
            this.activity = activity;
            NotifyMessage msg = this.q.pollLast();
            if (msg != null) {
                this.q.addFirst(msg);
                msg.activity = activity;
                msg.exec();
            }
        }
        return this;
    }
}
