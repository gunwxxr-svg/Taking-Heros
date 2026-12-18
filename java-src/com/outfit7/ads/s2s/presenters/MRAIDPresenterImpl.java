package com.outfit7.ads.s2s.presenters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.ads.barcode.FingerprintPayload;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.s2s.O7S2SAdType;
import com.outfit7.ads.s2s.S2SAdapterEventCallback;
import com.outfit7.ads.s2s.javascript.interfaces.S2SBannerJSBridge;
import com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge;
import com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge;
import com.outfit7.ads.s2s.presenters.interfaces.MRAIDPresenter;
import com.outfit7.ads.s2s.presenters.interfaces.SoftActionListener;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.ads.utils.s2s.S2SUtil;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.tonyodev.fetch.FetchService;
import java.util.ArrayList;
import java.util.Arrays;
import o7.org.nexage.sourcekit.mraid.MRAIDBrowser;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener;
import o7.org.nexage.sourcekit.mraid.MRAIDView;
import o7.org.nexage.sourcekit.mraid.MRAIDViewListener;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDLog;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDNativeFeatureManager;
import o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider;

/* JADX INFO: loaded from: classes.dex */
public class MRAIDPresenterImpl implements MRAIDViewListener, MRAIDNativeFeatureListener, MRAIDPresenter {
    private static final String TAG = Logger.createTag(MRAIDPresenterImpl.class);
    private final String[] SUPPORTED_NATIVE_FEATURES;
    private boolean adLoadedIntoWebView;
    private S2SAdapterEventCallback adapterEventCallback;
    private BaseConfig config;
    private String content;
    private DeviceSizeProvider deviceSizeProvider;
    private int fingerprint;
    private FingerprintPayload fingerprintPayload;
    private int hidden;
    private boolean isEndCard;
    private boolean isInDebugMode;
    private boolean isReady;
    private boolean isRewarded;
    private S2SBaseJSBridge javascriptBridge;
    private boolean loadCancelled;
    private int loaded;
    private MRAIDView mraidView;
    private MRAIDNativeFeatureProvider nativeFeatureProvider;
    private O7S2SAdType s2sAdType;
    private long s2sWebViewLoadWaitTimeSeconds;
    private int showCloseButtonDelayedSeconds;
    private int shown;
    private SoftActionListener softActionListener;
    private Handler uiHandler;
    private boolean useBuiltInBrowser;
    private boolean useExtendedBarcode;

    public MRAIDPresenterImpl(String content, Handler uiHandler, S2SBaseJSBridge javascriptBridge, S2SAdapterEventCallback adapterEventCallback, BaseConfig config, DeviceSizeProvider deviceSizeProvider, O7S2SAdType s2sAdType, boolean isDebugMode, boolean isRewarded, FingerprintPayload fingerprintPayload, int fingerprint) {
        this(content, uiHandler, javascriptBridge, adapterEventCallback, config, deviceSizeProvider, s2sAdType, isDebugMode, isRewarded, fingerprintPayload, fingerprint, false, 0, null);
    }

    public MRAIDPresenterImpl(String content, Handler uiHandler, S2SBaseJSBridge javascriptBridge, S2SAdapterEventCallback adapterEventCallback, BaseConfig config, DeviceSizeProvider deviceSizeProvider, O7S2SAdType s2sAdType, boolean isDebugMode, boolean isRewarded, FingerprintPayload fingerprintPayload, int fingerprint, boolean isEndCard, int showCloseButtonDelayedSeconds, SoftActionListener softActionListener) {
        this.SUPPORTED_NATIVE_FEATURES = new String[0];
        this.uiHandler = uiHandler;
        this.javascriptBridge = javascriptBridge;
        this.content = content;
        this.adapterEventCallback = adapterEventCallback;
        this.deviceSizeProvider = deviceSizeProvider;
        this.s2sAdType = s2sAdType;
        this.isRewarded = isRewarded;
        this.isInDebugMode = isDebugMode;
        this.fingerprintPayload = fingerprintPayload;
        this.fingerprint = fingerprint;
        this.isEndCard = isEndCard;
        this.showCloseButtonDelayedSeconds = showCloseButtonDelayedSeconds;
        this.softActionListener = softActionListener;
        setupMraid(config);
    }

    private void setupMraid(BaseConfig config) {
        this.config = config;
        MRAIDBrowser.useDownloadManager = !config.ad.s2sDisableDownloadManager;
        this.useBuiltInBrowser = config.ad.s2sUseBuiltInBrowser;
        this.s2sWebViewLoadWaitTimeSeconds = config.ad.s2sWebViewLoadWaitTimeSeconds;
        this.useExtendedBarcode = config.ad.bannerFingerPrintingUseExtendedBarcode;
        MRAIDLog.setLoggingLevel(this.isInDebugMode ? MRAIDLog.LOG_LEVEL.verbose : MRAIDLog.LOG_LEVEL.error);
    }

    private void createNativeFeatureProvider(final Context context) {
        MRAIDNativeFeatureManager nativeFeatureManager = new MRAIDNativeFeatureManager(context, new ArrayList(Arrays.asList(this.SUPPORTED_NATIVE_FEATURES)));
        this.nativeFeatureProvider = new MRAIDNativeFeatureProvider(context, nativeFeatureManager) { // from class: com.outfit7.ads.s2s.presenters.MRAIDPresenterImpl.1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            {
                this.adType = MRAIDPresenterImpl.this.s2sAdType.getS2SAdType();
            }

            @Override // o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider
            public void openBrowser(String url) {
                if (MRAIDPresenterImpl.this.useBuiltInBrowser) {
                    this.fingerPrint = MRAIDPresenterImpl.this.fingerprint;
                    this.timestamp = MRAIDPresenterImpl.this.fingerprintPayload.timestamp;
                    this.payload = MRAIDPresenterImpl.this.fingerprintPayload.payload;
                    this.useExtendedBarcode = MRAIDPresenterImpl.this.useExtendedBarcode;
                    this.isInDebugMode = MRAIDPresenterImpl.this.isInDebugMode;
                    super.openBrowser(url);
                    return;
                }
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent("android.intent.action.VIEW", Uri.parse(url)));
                } catch (Throwable th) {
                }
            }
        };
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewLoaded(MRAIDView mraidView, String url) {
        Logger.debug("-MRAIDViewListener", "mraidViewLoaded");
        this.isReady = true;
        if (this.s2sAdType != O7S2SAdType.BANNER) {
            Logger.debug(TAG, "mraidInterstitialLoaded");
            adLoaded();
            this.adLoadedIntoWebView = true;
        }
        fireBeacons();
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewExpand(MRAIDView mraidView) {
        Logger.debug("-MRAIDViewListener", "mraidViewExpand");
        Logger.debug(TAG, "mraidInterstitialShowed");
        int i = this.shown;
        this.shown = i + 1;
        if (i <= 0 && this.softActionListener != null) {
            this.softActionListener.softPause();
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewClose(MRAIDView mraidView) {
        Logger.debug("-MRAIDViewListener", "mraidViewClose");
        this.isReady = false;
        if (!mraidView.delayedClosingEnabled()) {
            mraidView.destroy();
        }
        Logger.debug(TAG, "mraidInterstitialHide");
        int i = this.hidden;
        this.hidden = i + 1;
        if (i <= 0) {
            if (this.loadCancelled) {
                if (this.loaded == 0 || this.s2sAdType == O7S2SAdType.BANNER) {
                    this.adapterEventCallback.adLoadFailed("adLoadCanceled", O7LoadStatus.OTHER);
                } else {
                    this.adapterEventCallback.adShowFailed("adShowCanceled");
                }
            }
            this.loaded = 0;
            this.adapterEventCallback.adClosed(this.loadCancelled);
            if (this.softActionListener != null) {
                this.softActionListener.softResume();
            }
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public boolean mraidViewResize(MRAIDView mraidView, int width, int height, int offsetX, int offsetY) {
        return false;
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void loadCancelled() {
        Logger.debug(TAG, "loadCancelled");
        this.loadCancelled = true;
        mraidViewClose(this.mraidView);
    }

    public void hide() {
        if (!this.isReady) {
            MRAIDLog.w(getClass().getSimpleName(), "interstitial is not ready to show");
        } else {
            if (this.s2sAdType == O7S2SAdType.BANNER || this.mraidView == null) {
                return;
            }
            this.mraidView.close();
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureCallTel(String url) {
        Logger.debug(TAG, "mraidNativeFeatureCallTel %s", (Object) url);
        this.nativeFeatureProvider.callTel(url);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureCreateCalendarEvent(String eventJSON) {
        Logger.debug(TAG, "mraidNativeFeatureCreateCalendarEvent %s", (Object) eventJSON);
        this.nativeFeatureProvider.createCalendarEvent(eventJSON);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeaturePlayVideo(String url) {
        Logger.debug(TAG, "mraidNativeFeaturePlayVideo %s", (Object) url);
        this.nativeFeatureProvider.playVideo(url);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureOpenBrowser(String url) {
        Logger.debug(TAG, "mraidNativeFeatureOpenBrowser %s", (Object) url);
        this.nativeFeatureProvider.openBrowser(url);
        if (this.s2sAdType != O7S2SAdType.BANNER) {
            hide();
        }
        this.adapterEventCallback.adClicked();
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureStorePicture(String url) {
        Logger.debug(TAG, "mraidNativeFeatureStorePicture %s", (Object) url);
        this.nativeFeatureProvider.storePicture(url);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureSendSms(String url) {
        Logger.debug(TAG, "mraidNativeFeatureSendSms %s", (Object) url);
        this.nativeFeatureProvider.sendSms(url);
    }

    private void fireBeacons() {
        if (this.javascriptBridge != null) {
            String beacon = this.javascriptBridge.getBeacon();
            String userAgent = this.javascriptBridge.getUserAgent();
            if (beacon != null) {
                S2SUtil.fireURL(beacon, userAgent, this.config);
            }
            S2SUtil.fireImpressionTrackers(this.isEndCard ? ((S2SFullpageJSBridge) this.javascriptBridge).getEndcardImpressionTrackers() : this.javascriptBridge.getImpressionTrackers(), userAgent, this.config);
            this.adapterEventCallback.adShown();
        }
    }

    private void startProgressBarTimer() {
        this.uiHandler.postDelayed(new Runnable() { // from class: com.outfit7.ads.s2s.presenters.MRAIDPresenterImpl.2
            @Override // java.lang.Runnable
            public void run() {
                if (MRAIDPresenterImpl.this.mraidView != null) {
                    MRAIDPresenterImpl.this.mraidView.cancelLoad();
                }
            }
        }, this.s2sWebViewLoadWaitTimeSeconds * 1000);
    }

    private boolean createInterstitialMRAIDView(Context context, boolean isRewardedInterstitial) {
        LinearLayout barCodeLayout;
        if (MRAIDHtmlProcessor.processRawHtml(this.content) == null) {
            return false;
        }
        this.mraidView = new MRAIDView(context, this.javascriptBridge.getBaseUrl(), this.content, this.SUPPORTED_NATIVE_FEATURES, this, this, true, this, this.showCloseButtonDelayedSeconds, isRewardedInterstitial, this.isInDebugMode);
        if (this.useExtendedBarcode) {
            barCodeLayout = AdBarcodePainter.setupExtendedBarCode(context, this.fingerprint, this.s2sAdType.getS2SAdType(), this.fingerprintPayload.payload, this.fingerprintPayload.timestamp);
        } else {
            barCodeLayout = AdBarcodePainter.setupShortBarCode(context, this.fingerprint);
        }
        this.mraidView.setBarCodeLayout(barCodeLayout);
        int w = this.deviceSizeProvider.getScreenWidthLP() >= 768 ? 768 : FetchService.ACTION_LOGGING;
        int h = w == 768 ? 1024 : 480;
        int requestedWidthDp = this.javascriptBridge.getWidth();
        int requestedHeightDp = this.javascriptBridge.getHeight();
        if (requestedHeightDp > 0 && requestedWidthDp > 0) {
            w = requestedWidthDp;
            h = requestedHeightDp;
        }
        if (this.isEndCard) {
            this.mraidView.enableDelayedClosing();
            this.mraidView.setRootColour(-16777216);
            if (requestedHeightDp > 0 && requestedWidthDp > 0) {
                float wr = this.deviceSizeProvider.getScreenWidthLP() / w;
                float hr = this.deviceSizeProvider.getScreenHeightLP() / h;
                float r = wr > hr ? hr : wr;
                w = (int) (w * r);
                h = (int) (h * r);
            }
        }
        int w2 = (int) (w * this.deviceSizeProvider.getDPI());
        int h2 = (int) (h * this.deviceSizeProvider.getDPI());
        Logger.debug(TAG, "width = %s height = %s", Integer.valueOf(w2), Integer.valueOf(h2));
        this.mraidView.setWidth(w2);
        this.mraidView.setHeight(h2);
        createNativeFeatureProvider(context);
        return true;
    }

    private MRAIDView createBannerMRAIDView(Context context) {
        LinearLayout barCodeLayout;
        if (MRAIDHtmlProcessor.processRawHtml(this.content) == null) {
            return null;
        }
        this.mraidView = new MRAIDView(context, this.javascriptBridge.getBaseUrl(), this.content, this.SUPPORTED_NATIVE_FEATURES, this, this, false, this, 0, false, this.isInDebugMode);
        if (this.useExtendedBarcode) {
            barCodeLayout = AdBarcodePainter.setupExtendedBarCode(context, this.fingerprint, this.s2sAdType.getS2SAdType(), this.fingerprintPayload.payload, this.fingerprintPayload.timestamp);
        } else {
            barCodeLayout = AdBarcodePainter.setupShortBarCode(context, this.fingerprint);
        }
        this.mraidView.setBarCodeLayout(barCodeLayout);
        createNativeFeatureProvider(context);
        return setViewParams(this.mraidView, context, ((S2SBannerJSBridge) this.javascriptBridge).adWidth(), ((S2SBannerJSBridge) this.javascriptBridge).adHeight());
    }

    public void adLoaded() {
        if (this.loaded != 0 && this.s2sAdType != O7S2SAdType.BANNER) {
            this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.presenters.MRAIDPresenterImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    if (MRAIDPresenterImpl.this.mraidView.canShow()) {
                        MRAIDPresenterImpl.this.showAsInterstitial();
                    }
                }
            });
        } else {
            this.loaded++;
        }
    }

    public void showAsInterstitial() {
        if (!this.isReady) {
            MRAIDLog.w(getClass().getSimpleName(), "interstitial is not ready to show");
        } else {
            this.mraidView.showAsInterstitial();
        }
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.BasePresenter
    public boolean showAd(Activity activity) {
        return showInterstitialAd(activity, this.isRewarded);
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.BasePresenter
    public boolean loadAd(Activity activity) {
        if (this.s2sAdType == O7S2SAdType.BANNER) {
            this.mraidView = createBannerMRAIDView(activity);
            return this.mraidView != null;
        }
        adLoaded();
        return true;
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.MRAIDPresenter
    public View getView() {
        return this.mraidView;
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.BasePresenter
    public void fail() {
    }

    public boolean showInterstitialAd(Context context, boolean isRewardedInterstitial) {
        if (this.loaded == 0) {
            return false;
        }
        if ((this.content != null && this.mraidView != null && !this.adLoadedIntoWebView) || this.loadCancelled) {
            return false;
        }
        startProgressBarTimer();
        if (!createInterstitialMRAIDView(context, isRewardedInterstitial)) {
            return false;
        }
        this.mraidView.setupDlg();
        mraidViewExpand(this.mraidView);
        return true;
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.MRAIDPresenter
    public void runDelayedEndCardClosingRoutine() {
        if (this.mraidView != null) {
            this.mraidView.runDelayedClosingRoutine();
            Util.postOnMainThread(new Runnable() { // from class: com.outfit7.ads.s2s.presenters.MRAIDPresenterImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    MRAIDPresenterImpl.this.mraidView.destroy();
                    MRAIDPresenterImpl.this.mraidView = null;
                }
            });
        }
    }

    private MRAIDView setViewParams(MRAIDView adView, Context context, int adWidth, int adHeight) {
        Display display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (adWidth * metrics.density), (int) (adHeight * metrics.density));
        layoutParams.addRule(14);
        adView.setLayoutParams(layoutParams);
        return adView;
    }
}
