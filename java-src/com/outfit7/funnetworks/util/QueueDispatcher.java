package com.outfit7.funnetworks.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class QueueDispatcher {
    private static final String THREAD_NAME = "QueueHandler";
    private static QueueDispatcher instance;
    private final Handler handler;

    private QueueDispatcher() {
        HandlerThread handlerThread = new HandlerThread(THREAD_NAME, 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        this.handler = new Handler(looper);
    }

    public static synchronized QueueDispatcher getInstance() {
        if (instance == null) {
            instance = new QueueDispatcher();
        }
        return instance;
    }

    public void postFirst(Runnable runnable) {
        Preconditions.checkNotNull(runnable, "runnable must not be null");
        this.handler.postAtFrontOfQueue(runnable);
    }

    public void post(Runnable runnable) {
        Preconditions.checkNotNull(runnable, "runnable must not be null");
        this.handler.post(runnable);
    }

    public void removeCallbacks(Runnable runnable) {
        Preconditions.checkNotNull(runnable, "runnable must not be null");
        this.handler.removeCallbacks(runnable);
    }
}
