package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.adapters.BaseAdapter.GridParams;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.events.InlineBannerEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.nativeads.GameAdCallback;
import com.outfit7.ads.nativeads.GameAdFetchResult;
import com.outfit7.ads.nativeads.GameAdsInfo;
import com.outfit7.funnetworks.util.Logger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class InlineBannerAdapter<T extends BaseAdapter.GridParams> extends BaseAdapter<T> {
    private static final String TAG = Logger.createTag(InlineBannerAdapter.class);
    private Lock clickLock;
    private InlineBannerEventHandler eventHandler;
    private Lock fetchLock;
    private GameAdCallback gameAdCallback;
    private boolean isFetching;
    private long loadedTime;
    private long requestStartTime;
    private long retryTime;
    private Lock showLock;
    private long showStartTime;
    private long timeoutMs;

    protected abstract void doClick(Activity activity, String str);

    protected abstract void doFetch(Activity activity, String str);

    protected abstract void doShow(Activity activity, String str);

    public InlineBannerAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        this.isFetching = false;
        this.retryTime = 4000L;
        this.timeoutMs = 30000L;
        this.fetchLock = new ReentrantLock();
        this.showLock = new ReentrantLock();
        this.clickLock = new ReentrantLock();
    }

    public void setup(Activity activity, GameAdCallback callback) {
        this.gameAdCallback = callback;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    @Deprecated
    public void show(Activity activity) {
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    @Deprecated
    public void fetch(Activity activity) {
    }

    public void fetch(Activity activity, String id) {
        this.fetchLock.lock();
        try {
            if (this.isFetching && getLoadTimeMs() > this.timeoutMs) {
                this.isFetching = false;
            }
            if (!this.isFetching) {
                this.isFetching = true;
                this.requestStartTime = System.currentTimeMillis();
                doFetch(activity, id);
                if (this.eventHandler != null) {
                    this.eventHandler.fetchCalled(this);
                } else {
                    Logger.warning(TAG, "Inline Banner fetch called but no Event Handler is set, do nothing, inline banner id: %s", (Object) id);
                }
            } else {
                Logger.warning(TAG, "Inline Banner is still fetch, ignore this fetching ");
            }
        } finally {
            this.fetchLock.unlock();
        }
    }

    public void show(Activity activity, String id) {
        this.showLock.lock();
        try {
            this.showStartTime = System.currentTimeMillis();
            doShow(activity, id);
            if (this.eventHandler != null) {
                this.eventHandler.onAdShowSuccessCalled(this);
            } else {
                Logger.warning(TAG, "Inline Banner show called but no Event Handler is set, do nothing, inline banner id: %s", (Object) id);
            }
        } finally {
            this.showLock.unlock();
        }
    }

    public void showFail(String id, String reason) {
        if (this.eventHandler != null) {
            this.eventHandler.onAdShowFailCalled(this, reason);
        } else {
            Logger.warning(TAG, "Inline Banner show failed but no Event Handler is set, inline banner id: %s reason: %s", id, reason);
        }
    }

    public void click(Activity activity, String id) {
        if (this.clickLock.tryLock()) {
            try {
                doClick(activity, id);
                if (this.eventHandler != null) {
                    this.eventHandler.onAdClickCalled(this);
                } else {
                    Logger.warning(TAG, "Inline Banner clicked but no Event Handler is set, inline banner id: %s", (Object) id);
                }
            } finally {
                this.clickLock.unlock();
            }
        }
    }

    public void close(Activity activity, String id, boolean isReward) {
        if (this.eventHandler != null) {
            this.eventHandler.onAdClosedCalled(this, isReward);
        } else {
            Logger.warning(TAG, "Inline Banner closed but no Event Handler is set, inline banner id: %s", (Object) id);
        }
    }

    public void disappear(Activity activity, String id) {
        if (this.eventHandler != null) {
            this.eventHandler.onAdClosedCalled(this, false);
        } else {
            Logger.warning(TAG, "Inline Banner disappeared but no Event Handler is set, inline banner id: %s", (Object) id);
        }
    }

    public void onFetchComplete(final Activity activity, GameAdFetchResult result, final GameAdsInfo info) {
        this.fetchLock.lock();
        try {
            this.isFetching = false;
            this.loadedTime = System.currentTimeMillis();
            if (result == GameAdFetchResult.LOADED) {
                Logger.info(TAG, "Fetch Ads complete, forward Native Ads info to Game");
                this.gameAdCallback.forwardAdsInfo(info);
            } else if (result == GameAdFetchResult.NO_FILL) {
                Logger.info(TAG, "Fetch Ads no fill, will try to fetch again after %s ms", (Object) Long.valueOf(this.retryTime));
                new Handler().postDelayed(new Runnable() { // from class: com.outfit7.ads.adapters.InlineBannerAdapter.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InlineBannerAdapter.this.fetch(activity, info.id);
                    }
                }, this.retryTime);
            }
            if (this.eventHandler != null) {
                switch (result) {
                    case ERROR:
                        this.eventHandler.onAdLoadFailCalled(this, O7LoadStatus.ERROR);
                        break;
                    case LOADED:
                        this.eventHandler.onAdLoadSuccessCalled(this);
                        break;
                    case TIME_OUT:
                        this.eventHandler.onAdLoadFailCalled(this, O7LoadStatus.TIMEOUT);
                        break;
                    case NO_FILL:
                        this.eventHandler.onAdLoadFailCalled(this, O7LoadStatus.NO_FILL);
                        break;
                    case OTHER:
                        this.eventHandler.onAdLoadFailCalled(this, O7LoadStatus.OTHER);
                        break;
                }
            } else {
                Logger.warning(TAG, "Fetch already have result but EventHandler is no set,fetch result event was not fire, fetch result: %s", (Object) result);
            }
        } finally {
            this.fetchLock.unlock();
        }
    }

    public void setRetryTime(long retryTime) {
        this.retryTime = 1000 * retryTime;
    }

    public void setTimeoutMs(long timeout) {
        this.timeoutMs = 1000 * timeout;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public long getLoadTimeMs() {
        return System.currentTimeMillis() - this.requestStartTime;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public long getStoredTimeMs() {
        return System.currentTimeMillis() - this.loadedTime;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public long getShowTimeMs() {
        return System.currentTimeMillis() - this.showStartTime;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setEventHandler(BaseEventHandler eventHandler) {
        if (eventHandler instanceof InlineBannerEventHandler) {
            this.eventHandler = (InlineBannerEventHandler) eventHandler;
        } else {
            Logger.warning(TAG, "Unsupport EventHandler set in InlineBannerAdapter,Event Handler won't set");
        }
    }
}
