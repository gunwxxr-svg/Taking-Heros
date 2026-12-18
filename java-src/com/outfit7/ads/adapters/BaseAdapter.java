package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.adapters.BaseAdapter.GridParams;
import com.outfit7.ads.barcode.FingerprintPayload;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.interfaces.O7ShowFailStatus;
import com.outfit7.ads.interfaces.O7VideoCompleteCallback;
import com.outfit7.ads.selectors.AdSelectorCallback;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseAdapter<T extends GridParams> implements Adapter<T> {
    private static String TAG = Logger.createTag(BaseAdapter.class);
    AdOpenCloseCallback mAdOpenCloseCallback;
    private String mAdProviderBEIdentifier;
    private AdSummaryEventHandler mAdSummaryEventHandler;
    private final O7AdType mAdType;
    private AgeGateInfo mAgeGateInfo;
    private final Context mApplicationContext;
    private BaseEventHandler mEventHandler;
    private AdSelectorCallback mFetchCallback;
    private int mGridIndex;
    private final String mGridName;
    private GridParams mGridParams;
    private boolean mIBAMode;
    private boolean mIsDebugMode;
    private boolean mIsSetupDone;
    private boolean mIsTestMode;
    private long mLoadStartTime;
    private FingerprintPayload mPayload;
    protected long mShowStartTime;
    private O7ShowFailStatus mShowStatus;
    private int mShownCount;
    private Integer mTimeoutSeconds;
    private boolean timeoutCalled;
    private int mFingerprint = 999;
    private Handler mUiHandler = HandlerFactory.createUiHandler();
    private boolean mIsIBAFiltersPassed = false;
    private String mCoppaDynamic = null;
    private final AtomicInteger mOperationCountGuard = new AtomicInteger();
    private AdNetworkName networkName = AdNetworkName.NONE;
    private int adProviderAgeLimit = -1;

    public abstract void fetch(Activity activity);

    protected abstract T newGridParams();

    public abstract void show(Activity activity);

    public BaseAdapter(Context context, String gridName, O7AdType adType) {
        this.mApplicationContext = context.getApplicationContext();
        this.mGridName = gridName;
        this.mAdType = adType;
    }

    public void setup(Activity activity) {
    }

    public void setEventHandler(BaseEventHandler eventHandler) {
        this.mEventHandler = eventHandler;
    }

    public void setUiHandler(Handler handler) {
        this.mUiHandler = handler;
    }

    @Override // com.outfit7.ads.interfaces.O7AdapterInfo
    public String getName() {
        return this.mGridName;
    }

    public void fetch(Activity activity, AdSelectorCallback callback) {
        this.mShownCount = 0;
        if (this.mOperationCountGuard.incrementAndGet() == 1) {
            this.mFetchCallback = callback;
            this.timeoutCalled = false;
            this.mLoadStartTime = System.currentTimeMillis();
            fetch(activity);
            if (this.mEventHandler != null) {
                this.mEventHandler.fetchCalled(this);
            } else {
                Logger.error(TAG, "Event handler is null");
            }
            if (this.mAdSummaryEventHandler != null) {
                this.mAdSummaryEventHandler.onRequest(getAdType(), getName());
                return;
            }
            return;
        }
        Logger.error(TAG, "Wrong method operation call order. Doing nothing. Operation call count is: %s", (Object) Integer.valueOf(this.mOperationCountGuard.get()));
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public boolean isForceIBAFilters() {
        return false;
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public boolean isIBAFiltersPassed() {
        return this.mIsIBAFiltersPassed;
    }

    public void setIBAFiltersPassed(boolean passed) {
        this.mIsIBAFiltersPassed = passed;
    }

    public void setCoppaDynamic(String coppaDynamic) {
        this.mCoppaDynamic = coppaDynamic;
    }

    public String getCoppaDynamic() {
        return this.mCoppaDynamic;
    }

    public void skipFetch(AdapterSkipReason reason) {
        if (this.mEventHandler != null) {
            this.mEventHandler.onSkipped(this, reason);
            Logger.debug(TAG, "Skipping ad provider: '%s' for reason: '%s' / '%s'", getName(), reason.name(), reason);
        } else {
            Logger.error(TAG, "Event handler is null");
        }
    }

    public void show(Activity activity, AdOpenCloseCallback adOpenCloseCallback) {
        if (getAdType() == O7AdType.BANNER) {
            int i = this.mShownCount;
            this.mShownCount = i + 1;
            if (i != 0) {
                return;
            }
        }
        this.mShowStartTime = System.currentTimeMillis();
        this.mAdOpenCloseCallback = adOpenCloseCallback;
        show(activity);
        if (this.mEventHandler != null) {
            this.mEventHandler.showCalled(this);
        }
    }

    public void hide() {
    }

    public void timeout() {
        if (this.mOperationCountGuard.decrementAndGet() == 0) {
            this.timeoutCalled = true;
            if (this.mEventHandler != null) {
                this.mEventHandler.timeoutCalled(this);
                return;
            }
            return;
        }
        Logger.error(TAG, "Wrong method operation call order. Doing nothing. Operation call count is: %s", (Object) Integer.valueOf(this.mOperationCountGuard.get()));
    }

    public boolean isTimeoutCalled() {
        return this.timeoutCalled;
    }

    @Override // com.outfit7.ads.interfaces.O7AdapterInfo
    public String getAdProviderBEIdentifier() {
        return this.mAdProviderBEIdentifier;
    }

    public void setAdProviderBEIdentifier(String adProviderBEIdentifier) {
        this.mAdProviderBEIdentifier = adProviderBEIdentifier;
    }

    public long getLoadTimeMs() {
        return System.currentTimeMillis() - this.mLoadStartTime;
    }

    public long getShowTimeMs() {
        return System.currentTimeMillis() - this.mShowStartTime;
    }

    public long getStoredTimeMs() {
        return System.currentTimeMillis();
    }

    public boolean isSetupDone() {
        return this.mIsSetupDone;
    }

    public void markSetupDone() {
        this.mIsSetupDone = true;
    }

    public int getGridIndex() {
        return this.mGridIndex;
    }

    public void setGridIndex(int gridIndex) {
        this.mGridIndex = gridIndex;
    }

    public void onPause(Activity activity) {
    }

    public void onResume(Activity activity) {
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public O7AdType getAdType() {
        return this.mAdType;
    }

    public void setTimeoutOverride(int seconds) {
        this.mTimeoutSeconds = Integer.valueOf(seconds);
    }

    public String toString() {
        return "BaseAdapter{name='" + this.mGridName + "', adType=" + this.mAdType + '}';
    }

    public void softPause() {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.warning(BaseAdapter.TAG, "%s softPause called, mAdopenCloseCallback is null = %s", BaseAdapter.this.getName(), Boolean.valueOf(BaseAdapter.this.mAdOpenCloseCallback == null));
                if (BaseAdapter.this.mAdOpenCloseCallback != null) {
                    BaseAdapter.this.mAdOpenCloseCallback.softPause(new O7AdInfo(this.getAdType(), this));
                }
            }
        });
    }

    public void softResume() {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.warning(BaseAdapter.TAG, "%s softResume called, mAdopenCloseCallback is null = %s", BaseAdapter.this.getName(), Boolean.valueOf(BaseAdapter.this.mAdOpenCloseCallback == null));
                if (BaseAdapter.this.mAdOpenCloseCallback != null) {
                    BaseAdapter.this.mAdOpenCloseCallback.softResume(new O7AdInfo(this.getAdType(), this));
                }
            }
        });
    }

    public void onAdLoadSuccess() {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAdapter.this.mOperationCountGuard.decrementAndGet() == 0) {
                    Logger.debug(BaseAdapter.TAG, "%s Load success", (Object) BaseAdapter.this.getName());
                    BaseAdapter.this.mFetchCallback.adLoadSuccess(BaseAdapter.this.getName());
                    if (BaseAdapter.this.mEventHandler != null) {
                        BaseAdapter.this.mEventHandler.onAdLoadSuccessCalled(BaseAdapter.this);
                    }
                    if (BaseAdapter.this.mAdSummaryEventHandler != null) {
                        BaseAdapter.this.mAdSummaryEventHandler.onLoad(BaseAdapter.this.getAdType(), BaseAdapter.this.getName());
                        return;
                    }
                    return;
                }
                Logger.warning(BaseAdapter.TAG, "%s Got callback after timeout has been reached. Doing nothing. Operation call count is: %s", BaseAdapter.this.getName(), Integer.valueOf(BaseAdapter.this.mOperationCountGuard.get()));
            }
        });
    }

    public void onAdLoadFailed(final O7LoadStatus failReason) {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAdapter.this.mOperationCountGuard.decrementAndGet() == 0) {
                    Logger.warning(BaseAdapter.TAG, "%s Load failed", (Object) BaseAdapter.this.getName());
                    BaseAdapter.this.mFetchCallback.adLoadFailed(BaseAdapter.this.getName());
                    if (BaseAdapter.this.mEventHandler != null) {
                        BaseAdapter.this.mEventHandler.onAdLoadFailCalled(BaseAdapter.this, failReason);
                        return;
                    }
                    return;
                }
                Logger.warning(BaseAdapter.TAG, "%s Got callback after timeout has been reached. Doing nothing. Operation call count is: %s", BaseAdapter.this.getName(), Integer.valueOf(BaseAdapter.this.mOperationCountGuard.get()));
            }
        });
    }

    public void onAdShowSuccess() {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAdapter.this.mAdOpenCloseCallback == null) {
                    Logger.warning(BaseAdapter.TAG, "%s Got callback from ad provider but no listener is registered. Doing nothing", (Object) BaseAdapter.this.getName());
                    return;
                }
                BaseAdapter.this.mAdOpenCloseCallback.onAdShown(BaseAdapter.this);
                if (BaseAdapter.this.mEventHandler != null) {
                    BaseAdapter.this.mEventHandler.onAdShowSuccessCalled(BaseAdapter.this);
                }
                if (BaseAdapter.this.mAdSummaryEventHandler != null) {
                    BaseAdapter.this.mAdSummaryEventHandler.onImpression(BaseAdapter.this.getAdType(), BaseAdapter.this.getName());
                }
            }
        });
    }

    public void onAdShowFail() {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAdapter.this.mAdOpenCloseCallback == null) {
                    Logger.warning(BaseAdapter.TAG, "%s Got callback from ad provider but no listener is registered. Doing nothing", (Object) BaseAdapter.this.getName());
                    return;
                }
                BaseAdapter.this.mAdOpenCloseCallback.onAdShownFail(BaseAdapter.this.getAdType());
                if (BaseAdapter.this.mEventHandler != null) {
                    BaseAdapter.this.mEventHandler.onAdShowFailCalled(BaseAdapter.this);
                }
            }
        });
    }

    public void onAdClicked() {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAdapter.this.mAdOpenCloseCallback == null) {
                    Logger.warning(BaseAdapter.TAG, "%s Got callback from ad provider but no listener is registered. Doing nothing", (Object) BaseAdapter.this.getName());
                    return;
                }
                BaseAdapter.this.mAdOpenCloseCallback.onAdClicked(BaseAdapter.this);
                if (BaseAdapter.this.mEventHandler != null) {
                    BaseAdapter.this.mEventHandler.onAdClickCalled(BaseAdapter.this);
                }
                if (BaseAdapter.this.mAdSummaryEventHandler != null) {
                    BaseAdapter.this.mAdSummaryEventHandler.onClick(BaseAdapter.this.getAdType(), BaseAdapter.this.getName());
                }
            }
        });
    }

    public BaseAdapter enableIBAMode(AdNetworkName networkName) {
        this.mIBAMode = true;
        if (!TAG.endsWith("-13plus")) {
            TAG += "-13plus";
        }
        setNetworkName(networkName);
        return this;
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public boolean isIBAMode() {
        return this.mIBAMode;
    }

    public void setAgeGateInfo(AgeGateInfo ageGateInfo) {
        this.mAgeGateInfo = ageGateInfo;
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public AgeGateInfo getAgeGateInfo() {
        return this.mAgeGateInfo;
    }

    public void setTestMode(boolean isTestMode) {
        this.mIsTestMode = isTestMode;
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public boolean isTestMode() {
        return this.mIsTestMode;
    }

    public void setDebugMode(boolean isDebugMode) {
        this.mIsDebugMode = isDebugMode;
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public boolean isDebugMode() {
        return this.mIsDebugMode;
    }

    public void onAdClosed(final boolean isReward) {
        this.mUiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.BaseAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                if (BaseAdapter.this.mAdOpenCloseCallback == null) {
                    Logger.warning(BaseAdapter.TAG, "%s Got callback from ad provider but no listener is registered. Doing nothing", (Object) BaseAdapter.this.getName());
                    return;
                }
                BaseAdapter.this.mAdOpenCloseCallback.onAdClosed(BaseAdapter.this, isReward);
                if (BaseAdapter.this.mEventHandler != null) {
                    BaseAdapter.this.mEventHandler.onAdClosedCalled(BaseAdapter.this, isReward);
                }
                if (isReward) {
                    if (BaseAdapter.this.mAdSummaryEventHandler != null) {
                        BaseAdapter.this.mAdSummaryEventHandler.onReward(BaseAdapter.this.getAdType(), BaseAdapter.this.getName());
                    }
                    if (O7VideoCompleteCallback.getVideoCompleteCallback() != null) {
                        O7VideoCompleteCallback.getVideoCompleteCallback().onVideoCompleted(BaseAdapter.this);
                    }
                }
            }
        });
    }

    public int getFingerPrint() {
        return this.mFingerprint;
    }

    public BaseAdapter setFingerPrint(int value) {
        this.mFingerprint = value;
        return this;
    }

    public FingerprintPayload getPayload() {
        return this.mPayload;
    }

    public void setTimestampAndPayload() {
        this.mPayload = new FingerprintPayload();
    }

    public void clearTimestampAndPayload() {
        this.mPayload = null;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000a A[Catch: IOException -> 0x0028, TryCatch #0 {IOException -> 0x0028, blocks: (B:3:0x0002, B:8:0x0017, B:6:0x000d, B:5:0x000a), top: B:12:0x0002 }] */
    public void setGridParams(String gridParams) {
        if (gridParams == null) {
            this.mGridParams = null;
        } else {
            try {
                if (gridParams.equals("")) {
                    this.mGridParams = null;
                } else {
                    this.mGridParams = (GridParams) Util.JSONStringToObj(gridParams, getGridParams().getClass());
                }
            } catch (IOException e) {
                Logger.error(TAG, "Error in setting dynamic grid params for %s %s", this, gridParams, e);
                return;
            }
        }
        Logger.debug(TAG, "Setting dynamic grid params for %s %s", this, this.mGridParams);
    }

    public T getGridParams() {
        if (this.mGridParams == null) {
            this.mGridParams = newGridParams();
        }
        return (T) this.mGridParams;
    }

    public void resetOperationCount() {
        Util.ensureNotUiThread();
        this.mOperationCountGuard.set(0);
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public AdNetworkName getNetworkName() {
        return this.networkName;
    }

    public BaseAdapter setNetworkName(AdNetworkName networkName) {
        this.networkName = networkName;
        return this;
    }

    public void setAdProviderAgeLimit(int adProviderAgeLimit) {
        this.adProviderAgeLimit = adProviderAgeLimit;
    }

    public int getAdProviderAgeLimit() {
        return this.adProviderAgeLimit;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class GridParams implements NonObfuscatable {
        public String toString() {
            return "" + getClass().getName() + "{" + getParams() + "}@" + hashCode();
        }

        protected String getParams() {
            return "";
        }
    }

    private boolean isGridParamsNull(GridParams gridParams, Field field) {
        try {
            if (field.get(gridParams) != null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            return true;
        }
    }

    public boolean checkGridParams() {
        GridParams gridParams = getGridParams();
        if (gridParams == null) {
            return true;
        }
        Field[] fields = gridParams.getClass().getFields();
        for (Field field : fields) {
            if (isGridParamsNull(gridParams, field)) {
                if (!Logger.isErrorEnabled()) {
                    return false;
                }
                Logger.error(TAG, "Grid parameter with the name '%s' for provider %s is null. Please check BE configuration!", field.getName(), getName());
                return false;
            }
        }
        return true;
    }

    public O7ShowFailStatus getShowStatus() {
        return this.mShowStatus == null ? O7ShowFailStatus.OTHER : this.mShowStatus;
    }

    public void setShowFailStatus(O7ShowFailStatus status) {
        this.mShowStatus = status;
    }

    public void setAdSummaryEventHandler(AdSummaryEventHandler adSummaryEventHandler) {
        this.mAdSummaryEventHandler = adSummaryEventHandler;
    }
}
