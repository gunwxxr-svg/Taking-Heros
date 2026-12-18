package com.outfit7.engine;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class MessageLooperThread extends Thread {
    private MessageHandler msgHandler;

    public MessageLooperThread(String threadName) {
        super(threadName);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.msgHandler = new MessageHandler();
        synchronized (this) {
            notify();
        }
        Looper.loop();
    }

    public MessageHandler getMsgHandler() {
        return this.msgHandler;
    }
}
