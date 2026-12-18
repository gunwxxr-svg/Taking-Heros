package com.avocarrot.sdk.banner;

import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import com.avocarrot.sdk.logger.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class RefreshController {
    private static final int DEFAULT_REFRESH_MILLIS = 30000;

    @Nullable
    private volatile Listener listener;

    @Nullable
    private volatile Runnable runnable;
    private boolean started;
    private boolean stopped;
    private int refreshIntervalMillis = -1;

    @NonNull
    private final Handler handler = new Handler();
    private AtomicBoolean enabled = new AtomicBoolean(true);
    private AtomicBoolean running = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes3.dex */
    interface Listener {
        void onRefresh();
    }

    RefreshController() {
    }

    synchronized void setListener(@Nullable Listener listener) {
        this.listener = listener;
    }

    private int getRefreshIntervalMillis() {
        if (this.refreshIntervalMillis > 0) {
            return this.refreshIntervalMillis;
        }
        return 30000;
    }

    void setRefreshIntervalMillis(int refreshIntervalMillis) {
        this.refreshIntervalMillis = refreshIntervalMillis;
    }

    void enable(boolean enable) {
        this.enabled.set(enable);
        updateRunning();
    }

    boolean isEnabled() {
        return this.enabled.get();
    }

    @UiThread
    void start() {
        this.started = true;
        updateRunning();
    }

    @UiThread
    void resume() {
        this.stopped = false;
        updateRunning();
    }

    @UiThread
    void stop() {
        this.stopped = true;
        updateRunning();
    }

    void updateRunning() {
        boolean newRunning = false;
        if (this.enabled.get() && this.started && !this.stopped && getRefreshIntervalMillis() > 0) {
            newRunning = true;
        }
        synchronized (this) {
            if (newRunning != this.running.get()) {
                this.running.set(newRunning);
                if (newRunning) {
                    this.handler.removeCallbacks(this.runnable);
                    this.runnable = new RefreshRunnable(this.listener);
                    this.handler.postDelayed(this.runnable, getRefreshIntervalMillis());
                    Logger.debug("Auto refresh for banner is enabled: " + getRefreshIntervalMillis() + "ms", new String[0]);
                } else {
                    this.handler.removeCallbacks(this.runnable);
                    Logger.warn("Auto refresh for banner is disabled", new String[0]);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private final class RefreshRunnable implements Runnable {

        @Nullable
        private final Listener listener;

        private RefreshRunnable(Listener listener) {
            this.listener = listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            RefreshController.this.handler.removeCallbacks(this);
            if (RefreshController.this.running.get()) {
                if (this.listener != null) {
                    this.listener.onRefresh();
                }
                RefreshController.this.running.set(false);
            }
        }
    }
}
