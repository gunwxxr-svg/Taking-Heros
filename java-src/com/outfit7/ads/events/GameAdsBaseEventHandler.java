package com.outfit7.ads.events;

import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.selectors.AdapterSkipReason;

/* JADX INFO: loaded from: classes.dex */
public abstract class GameAdsBaseEventHandler extends BaseEventHandler {
    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void fetchCalled(BaseAdapter baseAdapter);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onAdClickCalled(BaseAdapter baseAdapter);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onAdClosedCalled(BaseAdapter baseAdapter, boolean z);

    public abstract void onAdDiscardedCalled(BaseAdapter baseAdapter, String str);

    public abstract void onAdFetchStoppedCalled(BaseAdapter baseAdapter, String str);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onAdLoadFailCalled(BaseAdapter baseAdapter, O7LoadStatus o7LoadStatus);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onAdLoadSuccessCalled(BaseAdapter baseAdapter);

    public abstract void onAdShowFailCalled(BaseAdapter baseAdapter, String str);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onAdShowSuccessCalled(BaseAdapter baseAdapter);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onSkipped(BaseAdapter baseAdapter, AdapterSkipReason adapterSkipReason);

    @Override // com.outfit7.ads.events.BaseEventHandler
    public abstract void onWaterfallStarted();

    public GameAdsBaseEventHandler(O7EventLogger eventLogger) {
        super(eventLogger);
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    @Deprecated
    public void showCalled(BaseAdapter adapter) {
        throw new UnsupportedOperationException();
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    @Deprecated
    public void onVpaidFailedCalled(BaseAdapter adapter) {
        throw new UnsupportedOperationException();
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    @Deprecated
    public void timeoutCalled(BaseAdapter adapter) {
        onAdLoadFailCalled(adapter, O7LoadStatus.TIMEOUT);
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    @Deprecated
    public void onAdShowFailCalled(BaseAdapter adapter) {
        onAdShowFailCalled(adapter, "unknown");
    }
}
