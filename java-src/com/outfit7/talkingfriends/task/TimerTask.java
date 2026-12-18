package com.outfit7.talkingfriends.task;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class TimerTask implements Runnable {
    private final Handler handler = new Handler();
    private long delayMs = 100;
    private boolean started = false;
    private boolean completed = false;

    protected abstract void runTask();

    @Override // java.lang.Runnable
    public void run() {
        runTask();
        if (isCompleted()) {
            this.started = false;
        } else {
            this.handler.removeCallbacks(this);
            this.handler.postDelayed(this, getDelayMs());
        }
    }

    public void start() {
        if (!this.started) {
            setCompleted(false);
            this.handler.removeCallbacks(this);
            this.handler.postDelayed(this, getDelayMs());
        }
    }

    public void stop() {
        setCompleted(true);
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public long getDelayMs() {
        return this.delayMs;
    }

    public void setDelayMs(long delayMs) {
        this.delayMs = delayMs;
    }
}
