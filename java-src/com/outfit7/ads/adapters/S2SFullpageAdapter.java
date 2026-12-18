package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.barcode.FingerprintPayload;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.configuration.ClipConfig;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.s2s.O7S2SAdType;
import com.outfit7.ads.s2s.S2SAdapterEventCallback;
import com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl;
import com.outfit7.ads.s2s.javascript.S2SFullpageJSBridgeImpl;
import com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageAdapterJSInfoProvider;
import com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge;
import com.outfit7.ads.s2s.presenters.MRAIDPresenterImpl;
import com.outfit7.ads.s2s.presenters.VASTPresenterImpl;
import com.outfit7.ads.s2s.presenters.interfaces.BasePresenter;
import com.outfit7.ads.s2s.presenters.interfaces.MRAIDPresenter;
import com.outfit7.ads.s2s.presenters.interfaces.SoftActionListener;
import com.outfit7.ads.s2s.presenters.interfaces.VASTPresenter;
import com.outfit7.ads.s2s.presenters.interfaces.VASTPresenterCallback;
import com.outfit7.ads.s2s.presenters.vast.O7VASTAdActivity;
import com.outfit7.ads.s2s.presenters.vast.interfaces.VASTCommunication;
import com.outfit7.ads.s2s.utils.S2STemplateProviderCallback;
import com.outfit7.ads.s2s.utils.S2STemplateProviderImpl;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.ads.utils.s2s.S2SUtil;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class S2SFullpageAdapter extends FullpageAdapter<GridParams> implements S2SFullpageAdapterJSInfoProvider, VASTPresenterCallback, S2STemplateProviderCallback, S2SAdapterEventCallback, SoftActionListener {
    private static final String TAG = Logger.createTag(S2SFullpageAdapter.class);
    private WeakReference<Activity> activityWeakReference;
    private boolean adLoadFailedCalled;
    private boolean adShowFailedCalled;
    private BasePresenter basePresenter;
    private String clickUrl;
    private int closeButtonDelayedSeconds;
    private boolean closeUponCompletion;
    private BaseConfig config;
    Condition dCond;
    Lock dLock;
    private DeviceSizeProvider deviceSizeProvider;
    MRAIDPresenter endCardPresenterInterface;
    private String gridName;
    private String gridParams;
    boolean isEndCard;
    private boolean isRewarded;
    boolean isVast;
    private S2SFullpageJSBridge javascriptBridge;
    Lock pLock;
    private O7S2SAdType s2SAdType;
    private String templateContent;
    private String templateName;
    private S2STemplateProviderImpl templateProvider;
    private Handler templateProviderHandler;
    private Handler uiHandler;
    private Queue<VASTPresenter> vastPresenter;

    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
    }

    public S2SFullpageAdapter(Context context, String gridName, O7AdType adType, Handler uiHandler, String templateName, BaseConfig config, DeviceSizeProvider deviceSizeProvider) {
        super(context, gridName, adType);
        this.dLock = new ReentrantLock();
        this.dCond = this.dLock.newCondition();
        this.pLock = new ReentrantLock();
        this.adShowFailedCalled = false;
        this.adLoadFailedCalled = false;
        this.isVast = false;
        this.isEndCard = false;
        this.vastPresenter = new LinkedList();
        Logger.debug(TAG, "provider = %s, adType = %s", gridName, adType);
        this.templateProvider = new S2STemplateProviderImpl(this, config, adType);
        this.templateProviderHandler = HandlerFactory.createHandler(gridName + "_templateProvider_handler");
        this.uiHandler = uiHandler;
        this.config = config;
        this.gridName = gridName;
        this.isRewarded = adType == O7AdType.REWARDED;
        this.templateName = templateName;
        this.deviceSizeProvider = deviceSizeProvider;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.outfit7.ads.adapters.S2SFullpageAdapter$1] */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(final Activity activity) {
        Logger.debug(TAG, "fetch()");
        this.activityWeakReference = new WeakReference<>(activity);
        this.adShowFailedCalled = false;
        this.adLoadFailedCalled = false;
        clearTimestampAndPayload();
        new Thread() { // from class: com.outfit7.ads.adapters.S2SFullpageAdapter.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                S2SFullpageAdapter.this.dLock.lock();
                try {
                    S2SFullpageAdapter.this.templateProviderHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.S2SFullpageAdapter.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.debug(S2SFullpageAdapter.TAG, "provide template");
                            S2SFullpageAdapter.this.templateProvider.getTemplateContent(S2SFullpageAdapter.this.templateName, activity.getApplicationContext(), S2SFullpageAdapter.this, S2SFullpageAdapter.this.isDebugMode());
                        }
                    });
                    if (S2SFullpageAdapter.this.dCond.await(S2SFullpageAdapter.this.config.adLoadTimeout * 1000, TimeUnit.MILLISECONDS)) {
                        if (S2SFullpageAdapter.this.templateContent == null) {
                            S2SFullpageAdapter.this.adLoadFailed("Template content null", O7LoadStatus.OTHER);
                        } else {
                            S2SFullpageAdapter.this.javascriptBridge = new S2SFullpageJSBridgeImpl(S2SFullpageAdapter.this, S2SFullpageAdapter.this, S2SFullpageAdapter.this.uiHandler, S2SFullpageAdapter.this.config, activity.getApplicationContext(), S2SFullpageAdapter.this.deviceSizeProvider, S2SFullpageAdapter.this.isRewarded);
                            S2SFullpageAdapter.this.javascriptBridge.execJS(activity.getApplicationContext(), S2SFullpageAdapter.this.templateContent);
                        }
                    } else {
                        S2SFullpageAdapter.this.adLoadFailed("Template download error", O7LoadStatus.TIMEOUT);
                    }
                } catch (Exception e) {
                } finally {
                    S2SFullpageAdapter.this.dLock.unlock();
                }
            }
        }.start();
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "show()");
        this.pLock.lock();
        try {
            if (this.isVast) {
                VASTPresenter presenter = fetchPresenter();
                if (presenter == null) {
                    adShowFailed("No VASTPresenters in queue");
                }
                this.basePresenter = presenter;
            }
            if (this.basePresenter != null && this.basePresenter.showAd(activity)) {
                if (this.isVast) {
                    adShown();
                }
            } else {
                adShowFailed("Failed to show ad");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.pLock.unlock();
        }
    }

    @Override // com.outfit7.ads.s2s.S2SAdapterEventCallback
    public void adShowFailed(String error) {
        VASTCommunication vastCommunication;
        Logger.debug(TAG, "adShowFailed = %s, adShowFailedCalled = %s", error, Boolean.valueOf(this.adShowFailedCalled));
        if (!this.adShowFailedCalled) {
            if ((this.isEndCard || this.isVast) && (vastCommunication = ((VASTPresenter) this.basePresenter).getVASTCommunicationInterface()) != null) {
                vastCommunication.close();
            }
            this.adShowFailedCalled = true;
            super.onAdShowFail();
        }
    }

    @Override // com.outfit7.ads.s2s.S2SAdapterEventCallback
    public void adShown() {
        VASTCommunication vastCommunication;
        Logger.debug(TAG, "adShowSuccess");
        Logger.debug(TAG, "adShown -> adType = %s", (Object) Integer.valueOf(getAdType().getFingerprintType()));
        if (this.isEndCard && (vastCommunication = ((VASTPresenter) this.basePresenter).getVASTCommunicationInterface()) != null) {
            vastCommunication.makeBlank();
        }
        super.onAdShowSuccess();
    }

    @Override // com.outfit7.ads.s2s.S2SAdapterEventCallback
    public void adLoadFailed(String error, O7LoadStatus status) {
        Logger.debug(TAG, "adLoadFailed = %s, adLoadFailedCalled = %s", error, Boolean.valueOf(this.adLoadFailedCalled));
        if (!this.adLoadFailedCalled) {
            this.adLoadFailedCalled = true;
            if (this.basePresenter != null) {
                this.basePresenter.fail();
            }
            super.onAdLoadFailed(status);
        }
    }

    @Override // com.outfit7.ads.s2s.S2SAdapterEventCallback
    public void adLoaded() {
        Logger.debug(TAG, "adLoaded");
        super.onAdLoadSuccess();
    }

    @Override // com.outfit7.ads.s2s.S2SAdapterEventCallback
    public void adClosed(boolean loadCanceled) {
        Logger.debug(TAG, "adClosed");
        if (this.isEndCard && !this.closeUponCompletion) {
            VASTCommunication vastCommunication = ((VASTPresenter) this.basePresenter).getVASTCommunicationInterface();
            if (vastCommunication != null) {
                vastCommunication.close();
            }
            this.isEndCard = false;
            return;
        }
        if (!loadCanceled) {
            super.onAdClosed(this.isRewarded);
        }
    }

    @Override // com.outfit7.ads.s2s.S2SAdapterEventCallback
    public void adClicked() {
        Logger.debug(TAG, "adClicked");
        super.onAdClicked();
        S2SUtil.fireClickTrackers(this.isEndCard ? this.javascriptBridge.getEndcardClickTrackers() : this.javascriptBridge.getClickTrackers(), this.javascriptBridge.getUserAgent(), this.config);
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider
    public void setJSFingerPrint(int fingerprint) {
        setFingerPrint(fingerprint);
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider
    public FingerprintPayload getFingerprintPayload() {
        FingerprintPayload fingerprintPayload = getPayload();
        if (fingerprintPayload == null) {
            setTimestampAndPayload();
            return getPayload();
        }
        return fingerprintPayload;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider
    public void setAdResponseAndType(S2SBaseJSBridgeImpl.S2SResponseType responseType, String adResponse) {
        this.pLock.lock();
        try {
            if (!isTimeoutCalled()) {
                switch (responseType) {
                    case VAST:
                        Logger.debug(TAG, "VAST type");
                        this.isVast = true;
                        this.s2SAdType = this.isRewarded ? O7S2SAdType.VIDEO_REWARDED : O7S2SAdType.VIDEO_INTERSTITIAL;
                        this.basePresenter = new VASTPresenterImpl(adResponse, this, this.javascriptBridge, this.isRewarded, (ClipConfig) this.config, this.closeUponCompletion, getFingerprintPayload(), getFingerPrint(), this.clickUrl);
                        Activity activity = this.activityWeakReference.get();
                        if (activity != null && this.basePresenter.loadAd(activity)) {
                            adLoaded();
                        } else {
                            adLoadFailed("VAST load failed", O7LoadStatus.OTHER);
                        }
                        break;
                    case MRAID:
                        Logger.debug(TAG, "MRAID type");
                        this.s2SAdType = this.isRewarded ? O7S2SAdType.INTERSTITIAL_REWARDED : O7S2SAdType.INTERSTITIAL;
                        this.basePresenter = new MRAIDPresenterImpl(adResponse, this.uiHandler, this.javascriptBridge, this, this.config, this.deviceSizeProvider, this.s2SAdType, isDebugMode(), this.isRewarded, getFingerprintPayload(), getFingerPrint(), false, this.closeButtonDelayedSeconds, this);
                        Activity activity2 = this.activityWeakReference.get();
                        if (activity2 != null && this.basePresenter.loadAd(activity2)) {
                            adLoaded();
                        } else {
                            adLoadFailed("MRAID load failed", O7LoadStatus.OTHER);
                        }
                        break;
                    default:
                        adLoadFailed("responseType not supported or null", O7LoadStatus.OTHER);
                        break;
                }
            } else {
                adLoadFailed("timeout called", O7LoadStatus.TIMEOUT);
            }
        } catch (Exception e) {
        } finally {
            this.pLock.unlock();
        }
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter, com.outfit7.ads.interfaces.Adapter
    public boolean isTestMode() {
        return super.isTestMode();
    }

    @Override // com.outfit7.ads.s2s.utils.S2STemplateProviderCallback
    public void provideTemplateContent(String content) {
        this.dLock.lock();
        try {
            this.templateContent = content;
            this.dCond.signal();
        } catch (Exception e) {
        } finally {
            this.dLock.unlock();
        }
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.VASTPresenterCallback
    public void storePresenter(VASTPresenter clip) {
        synchronized (this.vastPresenter) {
            this.vastPresenter.offer(clip);
            Logger.debug(TAG, "+ vastPresenter = %s", (Object) this.vastPresenter);
        }
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.VASTPresenterCallback
    public VASTPresenter fetchPresenter() {
        VASTPresenter clip;
        synchronized (this.vastPresenter) {
            clip = this.vastPresenter.poll();
            Logger.debug(TAG, "- vastPresenter = %s", (Object) this.vastPresenter);
        }
        return clip;
    }

    public boolean havePresenter() {
        boolean z;
        synchronized (this.vastPresenter) {
            Logger.debug(TAG, "? vastPresenter = %s", (Object) this.vastPresenter);
            z = !this.vastPresenter.isEmpty();
        }
        return z;
    }

    public void cleanUp() {
        Logger.debug(TAG, "cleanUp for %s", (Object) this.gridName);
        synchronized (this.vastPresenter) {
            while (true) {
                VASTPresenter presenter = this.vastPresenter.poll();
                if (presenter != null) {
                    Logger.debug(TAG, "cleaning, clip = %s", (Object) presenter);
                    presenter.cleanUp();
                }
            }
        }
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageAdapterJSInfoProvider
    public void setCloseUponCompletion(boolean closeUponCompletion) {
        this.closeUponCompletion = closeUponCompletion;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageAdapterJSInfoProvider
    public void setClickUrl(String clickUrl) {
        this.clickUrl = clickUrl;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageAdapterJSInfoProvider
    public void setCloseButtonDelayedSeconds(int delayedSeconds) {
        this.closeButtonDelayedSeconds = delayedSeconds;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider
    public Activity getWeakReferenceActivity() {
        return this.activityWeakReference.get();
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageAdapterJSInfoProvider
    public void showEndCard(final String content) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.adapters.S2SFullpageAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                S2SFullpageAdapter.this.pLock.lock();
                try {
                    Logger.debug(S2SFullpageAdapter.TAG, "Endcard MRAID type");
                    S2SFullpageAdapter.this.isEndCard = true;
                    S2SFullpageAdapter.this.endCardPresenterInterface = new MRAIDPresenterImpl(content, S2SFullpageAdapter.this.uiHandler, S2SFullpageAdapter.this.javascriptBridge, S2SFullpageAdapter.this, S2SFullpageAdapter.this.config, S2SFullpageAdapter.this.deviceSizeProvider, S2SFullpageAdapter.this.s2SAdType, S2SFullpageAdapter.this.isDebugMode(), false, S2SFullpageAdapter.this.getFingerprintPayload(), S2SFullpageAdapter.this.getFingerPrint(), S2SFullpageAdapter.this.isEndCard, S2SFullpageAdapter.this.closeButtonDelayedSeconds, null);
                    VASTCommunication vastCommunication = ((VASTPresenter) S2SFullpageAdapter.this.basePresenter).getVASTCommunicationInterface();
                    Activity activity = vastCommunication != null ? (O7VASTAdActivity) vastCommunication.getContext() : null;
                    if (activity == null || !S2SFullpageAdapter.this.endCardPresenterInterface.loadAd(activity) || !S2SFullpageAdapter.this.endCardPresenterInterface.showAd(activity)) {
                        Logger.debug(S2SFullpageAdapter.TAG, "Endcard LoadFailed");
                        S2SFullpageAdapter.this.adClosed(false);
                    } else {
                        Logger.debug(S2SFullpageAdapter.TAG, "Endcard shown");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    S2SFullpageAdapter.this.pLock.unlock();
                }
            }
        });
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.VASTPresenterCallback
    public void runEndCardDelayedClosingRoutine() {
        this.endCardPresenterInterface.runDelayedEndCardClosingRoutine();
    }

    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        Logger.debug(TAG, "getPlacementId = %s", (Object) this.gridParams);
        return this.gridParams;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider
    public String getParams() {
        Logger.debug(TAG, "getParams = %s", (Object) this.gridParams);
        return this.gridParams;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setGridParams(String gridParams) {
        Logger.debug(TAG, "setParams = %s", (Object) gridParams);
        this.gridParams = gridParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
