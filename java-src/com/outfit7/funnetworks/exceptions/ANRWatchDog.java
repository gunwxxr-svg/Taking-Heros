package com.outfit7.funnetworks.exceptions;

import android.os.Debug;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public class ANRWatchDog extends Thread {
    private static final int DEFAULT_ANR_TIMEOUT = 5000;
    private boolean _ignoreDebugger;
    private InterruptionListener _interruptionListener;
    private volatile int _tick;
    private final Runnable _ticker;
    private final int _timeoutInterval;
    private static final String TAG = ANRWatchDog.class.getName();
    private static final InterruptionListener DEFAULT_INTERRUPTION_LISTENER = new InterruptionListener() { // from class: com.outfit7.funnetworks.exceptions.ANRWatchDog.1
        @Override // com.outfit7.funnetworks.exceptions.ANRWatchDog.InterruptionListener
        public void onInterrupted(InterruptedException exception) {
            Logger.error(ANRWatchDog.TAG, "Interrupted", (Throwable) exception);
        }
    };

    public interface InterruptionListener {
        void onInterrupted(InterruptedException interruptedException);
    }

    public ANRWatchDog() {
        this(5000);
    }

    public ANRWatchDog(int timeoutInterval) {
        this._interruptionListener = DEFAULT_INTERRUPTION_LISTENER;
        this._ignoreDebugger = true;
        this._tick = 0;
        this._ticker = new Runnable() { // from class: com.outfit7.funnetworks.exceptions.ANRWatchDog.2
            @Override // java.lang.Runnable
            public void run() {
                ANRWatchDog.this._tick = (ANRWatchDog.this._tick + 1) % Integer.MAX_VALUE;
            }
        };
        this._timeoutInterval = timeoutInterval;
    }

    public ANRWatchDog setIgnoreDebugger(boolean ignoreDebugger) {
        this._ignoreDebugger = ignoreDebugger;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("O7-ANR-Checker");
        int lastIgnored = -1;
        while (!Thread.currentThread().isInterrupted()) {
            int lastTick = this._tick;
            Util.postOnMainThread(this._ticker);
            try {
                Thread.sleep(this._timeoutInterval);
                if (this._tick == lastTick) {
                    if (!this._ignoreDebugger && Debug.isDebuggerConnected()) {
                        if (this._tick != lastIgnored) {
                            Logger.error(TAG, "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                        }
                        lastIgnored = this._tick;
                    } else {
                        interrupt();
                        throw new ANRException("This is ANR exception.");
                    }
                }
            } catch (InterruptedException e) {
                this._interruptionListener.onInterrupted(e);
                return;
            }
        }
    }
}
