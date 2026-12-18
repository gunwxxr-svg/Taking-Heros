package com.outfit7.ads.premiums;

import android.os.Handler;
import com.outfit7.ads.adapters.FloaterAdapter;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.events.FloaterEventHandler;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.managers.FloaterAdManager;
import com.outfit7.ads.premiums.listeners.FloaterEvents;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class FloaterEventsImpl implements FloaterEvents {
    private static final String TAG = Logger.createTag(FloaterEventsImpl.class);
    private Handler uiHandler = HandlerFactory.createUiHandler();

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdLoaded(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.1
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdLoaded success");
                    eventHandler.onAdLoadSuccessCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdLoaded fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdLoadFailed(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager, final O7LoadStatus status) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.2
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdLoadFailed success");
                    eventHandler.onAdLoadFailCalled(adapter, status);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdLoadFailed fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdShown(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.3
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdShown success");
                    eventHandler.onAdShowSuccessCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdShown fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdShowFailed(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.4
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdShowFailed success");
                    eventHandler.onAdShowFailCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdShowFailed fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdClicked(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.5
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdClicked success");
                    eventHandler.onAdClickCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdClicked fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdFetch(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.6
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdFetch success");
                    eventHandler.fetchCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdFetch fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logWaterfallStarted(FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.7
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logWaterfallStarted success");
                    eventHandler.onWaterfallStarted();
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logWaterfallStarted fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logShowCalled(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.8
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logShowCalled success");
                    eventHandler.showCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logShowCalled fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logTimeoutCalled(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.9
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logTimeoutCalled success");
                    eventHandler.timeoutCalled(adapter);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logTimeoutCalled fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logAdClosed(final FloaterAdapter adapter, final FloaterAdManager floaterAdManager, final boolean isRewarded) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.10
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdClosed success");
                    eventHandler.onAdClosedCalled(adapter, isRewarded);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logAdClosed fail");
                }
            }
        });
    }

    @Override // com.outfit7.ads.premiums.listeners.FloaterEvents
    public void logInContextAdRequest(final String countryCode, final String position, final FloaterAdManager floaterAdManager) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.premiums.FloaterEventsImpl.11
            @Override // java.lang.Runnable
            public void run() {
                BaseEventHandler eventHandler = floaterAdManager.getEventHandler();
                if (eventHandler != null) {
                    Logger.debug(FloaterEventsImpl.TAG, "logInContextAdRequest success");
                    ((FloaterEventHandler) eventHandler).inContextAdRequest(countryCode, position);
                } else {
                    Logger.debug(FloaterEventsImpl.TAG, "logInContextAdRequest fail");
                }
            }
        });
    }
}
