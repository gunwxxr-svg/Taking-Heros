package com.outfit7.ads.events;

import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseEventHandler {
    private static final String TAG = Logger.createTag(BaseEventHandler.class);
    private O7EventLogger eventLogger;

    public abstract void fetchCalled(BaseAdapter baseAdapter);

    public abstract void onAdClickCalled(BaseAdapter baseAdapter);

    public abstract void onAdClosedCalled(BaseAdapter baseAdapter, boolean z);

    public abstract void onAdLoadFailCalled(BaseAdapter baseAdapter, O7LoadStatus o7LoadStatus);

    public abstract void onAdLoadSuccessCalled(BaseAdapter baseAdapter);

    public abstract void onAdShowFailCalled(BaseAdapter baseAdapter);

    public abstract void onAdShowSuccessCalled(BaseAdapter baseAdapter);

    public abstract void onSkipped(BaseAdapter baseAdapter, AdapterSkipReason adapterSkipReason);

    public abstract void onVpaidFailedCalled(BaseAdapter baseAdapter);

    public abstract void onWaterfallStarted();

    public abstract void showCalled(BaseAdapter baseAdapter);

    public abstract void timeoutCalled(BaseAdapter baseAdapter);

    public BaseEventHandler(O7EventLogger eventLogger) {
        this.eventLogger = eventLogger;
    }

    protected synchronized void logEvent(O7EventType eventType, boolean force, O7EventParams params, O7EventLogger eventLogger) {
        try {
            if (eventLogger != null) {
                eventLogger.logEvent(eventType, force, params.getParamsArray());
            } else {
                Logger.warning(TAG, "logEvent called but eventLogger not initialized. Doing nothing");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public O7EventLogger getEventLogger() {
        return this.eventLogger;
    }
}
