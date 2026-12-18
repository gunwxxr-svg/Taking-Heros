package com.outfit7.talkingfriends.util;

import android.view.View;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class CancelableWaiter {
    private Thread waiterThread;

    public void runAfter(final Runnable runnable, final long waitMillis, String threadName) {
        Preconditions.checkState(this.waiterThread == null, "Already run");
        Preconditions.checkArgument(waitMillis > 0, "millis must be > 0");
        Preconditions.checkNotNull(runnable, "runnable must not be null");
        Runnable waiter = new Runnable() { // from class: com.outfit7.talkingfriends.util.CancelableWaiter.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(waitMillis);
                    runnable.run();
                } catch (InterruptedException e) {
                    Logger.debug("Waiter canceled");
                }
            }
        };
        this.waiterThread = new Thread(waiter);
        if (threadName != null) {
            this.waiterThread.setName(threadName);
        }
        this.waiterThread.start();
    }

    public void runOnUiThreadAfter(final View view, final Runnable runnable, long waitMillis, String threadName) {
        Preconditions.checkNotNull(view, "view must not be null");
        Runnable uiWaiter = new Runnable() { // from class: com.outfit7.talkingfriends.util.CancelableWaiter.2
            @Override // java.lang.Runnable
            public void run() {
                view.post(runnable);
            }
        };
        runAfter(uiWaiter, waitMillis, threadName);
    }

    public void cancel() {
        Preconditions.checkState(this.waiterThread != null, "Not run yet");
        this.waiterThread.interrupt();
    }

    public boolean hasRun() {
        return this.waiterThread != null;
    }
}
