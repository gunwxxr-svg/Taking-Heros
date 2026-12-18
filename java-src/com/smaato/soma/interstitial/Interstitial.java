package com.smaato.soma.interstitial;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdDimension;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdListenerInterface;
import com.smaato.soma.AdSettings;
import com.smaato.soma.BaseInterface;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.dispatcher.InterstitialAdDispatcher;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.mediation.MediationEventInterstitial;

/* JADX INFO: loaded from: classes4.dex */
public class Interstitial implements BaseInterface, AdListenerInterface {
    private static InterstitialAdDispatcher interstitialAdDispatcher;
    static InterstitialBannerView mInterstitialBannerView;
    Context mApplicationContext;
    private MediationEventInterstitial.MediationEventInterstitialListener mMediationEventInterstitialListener;
    InterstitialStates states;
    private boolean isMediation = false;
    String TAG = "Interstitial";
    private InterstitialOrientation interstitialOrientation = InterstitialOrientation.PORTRAIT;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/Interstitial;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial;-><clinit>()V");
            safedk_Interstitial_clinit_034691f59a2f22eeb8a07ffaa2b67855();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial;-><clinit>()V");
        }
    }

    public void setMediationEventInterstitialListener(MediationEventInterstitial.MediationEventInterstitialListener mediationEventInterstitialListener) {
        this.mMediationEventInterstitialListener = mediationEventInterstitialListener;
    }

    public void destroy() {
        try {
            if (mInterstitialBannerView != null) {
                mInterstitialBannerView.onDetachedFromWindow();
            }
            setInterstitialAdListener(null);
            this.mApplicationContext = null;
            if (mInterstitialBannerView != null) {
                mInterstitialBannerView.removeAllViews();
                mInterstitialBannerView.destroyDrawingCache();
                mInterstitialBannerView.destroy();
            }
            mInterstitialBannerView = null;
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCustomEventInterstitial() {
        if (this.mMediationEventInterstitialListener != null) {
            this.mMediationEventInterstitialListener.onWillShow();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    protected static final class InterstitialStates {
        private static final /* synthetic */ InterstitialStates[] $VALUES = null;
        public static final InterstitialStates IS_NOT_READY = null;
        public static final InterstitialStates IS_READY = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/Interstitial$InterstitialStates;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial$InterstitialStates;-><clinit>()V");
            safedk_Interstitial$InterstitialStates_clinit_d1ecbb8f9754df2e6bb15c38d4b6b65f();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial$InterstitialStates;-><clinit>()V");
        }

        private InterstitialStates(String str, int i) {
            super(str, i);
        }

        public static InterstitialStates valueOf(String name) {
            return (InterstitialStates) Enum.valueOf(InterstitialStates.class, name);
        }

        public static InterstitialStates[] values() {
            return (InterstitialStates[]) $VALUES.clone();
        }

        static void safedk_Interstitial$InterstitialStates_clinit_d1ecbb8f9754df2e6bb15c38d4b6b65f() {
            IS_READY = new InterstitialStates("IS_READY", 0);
            IS_NOT_READY = new InterstitialStates("IS_NOT_READY", 1);
            $VALUES = new InterstitialStates[]{IS_READY, IS_NOT_READY};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class InterstitialOrientation {
        private static final /* synthetic */ InterstitialOrientation[] $VALUES = null;
        public static final InterstitialOrientation LANDSCAPE = null;
        public static final InterstitialOrientation PORTRAIT = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/Interstitial$InterstitialOrientation;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial$InterstitialOrientation;-><clinit>()V");
            safedk_Interstitial$InterstitialOrientation_clinit_d4304cf53a3ee83669740015e52c8b1a();
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial$InterstitialOrientation;-><clinit>()V");
        }

        private InterstitialOrientation(String str, int i) {
            super(str, i);
        }

        public static InterstitialOrientation valueOf(String name) {
            return (InterstitialOrientation) Enum.valueOf(InterstitialOrientation.class, name);
        }

        public static InterstitialOrientation[] values() {
            return (InterstitialOrientation[]) $VALUES.clone();
        }

        static void safedk_Interstitial$InterstitialOrientation_clinit_d4304cf53a3ee83669740015e52c8b1a() {
            PORTRAIT = new InterstitialOrientation("PORTRAIT", 0);
            LANDSCAPE = new InterstitialOrientation("LANDSCAPE", 1);
            $VALUES = new InterstitialOrientation[]{PORTRAIT, LANDSCAPE};
        }
    }

    static void safedk_Interstitial_clinit_034691f59a2f22eeb8a07ffaa2b67855() {
        interstitialAdDispatcher = new InterstitialAdDispatcher();
    }

    public Interstitial(final Context context) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Interstitial.this.init(context);
                return null;
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init(Context context) {
        this.mApplicationContext = context;
        mInterstitialBannerView = new InterstitialBannerView(this.mApplicationContext);
        mInterstitialBannerView.setInterstitialParent(this);
        mInterstitialBannerView.addAdListener(this);
        mInterstitialBannerView.setScalingEnabled(false);
        if (mInterstitialBannerView.getInterstitialParent() != null) {
        }
        setDimension();
    }

    /* JADX INFO: renamed from: com.smaato.soma.interstitial.Interstitial$12, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass12 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$interstitial$Interstitial$InterstitialOrientation = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/Interstitial$12;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/Interstitial$12;-><clinit>()V");
                safedk_Interstitial$12_clinit_768d8d6767023460b3147dc8214972b1();
                startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/Interstitial$12;-><clinit>()V");
            }
        }

        static void safedk_Interstitial$12_clinit_768d8d6767023460b3147dc8214972b1() {
            $SwitchMap$com$smaato$soma$interstitial$Interstitial$InterstitialOrientation = new int[InterstitialOrientation.values().length];
            try {
                $SwitchMap$com$smaato$soma$interstitial$Interstitial$InterstitialOrientation[InterstitialOrientation.LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    private void setDimension() {
        switch (AnonymousClass12.$SwitchMap$com$smaato$soma$interstitial$Interstitial$InterstitialOrientation[getInterstitialOrientation().ordinal()]) {
            case 1:
                mInterstitialBannerView.getAdSettings().setAdDimension(AdDimension.INTERSTITIAL_LANDSCAPE);
                RequestsBuilder.getInstance().setPortrait(false);
                break;
            default:
                mInterstitialBannerView.getAdSettings().setAdDimension(AdDimension.INTERSTITIAL_PORTRAIT);
                break;
        }
    }

    public void show() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.2
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (Interstitial.this.isInterstitialReady() && !Interstitial.this.isMediation) {
                    Interstitial.getInterstitialAdDispatcher().dispatchOnWillShow();
                    Interstitial.this.setStateToNotReady();
                    Intent i = new Intent(Interstitial.this.mApplicationContext, (Class<?>) InterstitialActivity.class);
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 343932928);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Interstitial.this.mApplicationContext.getApplicationContext(), i);
                } else if (Interstitial.this.isInterstitialReady() && Interstitial.this.isMediation) {
                    Interstitial.this.showCustomEventInterstitial();
                    Interstitial.getInterstitialAdDispatcher().dispatchOnWillShow();
                    Interstitial.this.setStateToNotReady();
                } else {
                    Debugger.showLog(new LogMessage(Interstitial.this.TAG, "Interstitial Banner not ready", 1, DebugCategory.DEBUG));
                    Interstitial.this.setStateToNotReady();
                }
                return null;
            }
        }.execute();
    }

    protected static InterstitialBannerView getBanner() {
        if (mInterstitialBannerView.getParent() != null) {
            ((ViewGroup) mInterstitialBannerView.getParent()).removeView(mInterstitialBannerView);
        }
        return mInterstitialBannerView;
    }

    public void setInterstitialAdListener(InterstitialAdListener listener) {
        interstitialAdDispatcher.setListener(listener);
    }

    public static InterstitialAdDispatcher getInterstitialAdDispatcher() {
        return interstitialAdDispatcher;
    }

    public boolean isInterstitialReady() {
        return this.states == InterstitialStates.IS_READY;
    }

    @Override // com.smaato.soma.AdListenerInterface
    public void onReceiveAd(AdDownloaderInterface sender, final ReceivedBannerInterface receivedBanner) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (Interstitial.interstitialAdDispatcher.getListener() != null) {
                    if (receivedBanner.getStatus() == BannerStatus.SUCCESS && !receivedBanner.isMediationSuccess()) {
                        Interstitial.mInterstitialBannerView.setShouldNotifyIdle(true);
                        Interstitial.this.isMediation = false;
                    } else if (receivedBanner.isMediationSuccess()) {
                        Interstitial.this.isMediation = true;
                        Interstitial.mInterstitialBannerView.setShouldNotifyIdle(true);
                    } else {
                        Interstitial.this.isMediation = false;
                        Interstitial.mInterstitialBannerView.setShouldNotifyIdle(false);
                        Interstitial.getInterstitialAdDispatcher().dispatchOnFailedToLoadAd();
                        Interstitial.this.setStateToNotReady();
                    }
                }
                return null;
            }
        }.execute();
    }

    protected void setStateToReady() {
        this.states = InterstitialStates.IS_READY;
    }

    protected void setStateToNotReady() {
        this.states = InterstitialStates.IS_NOT_READY;
    }

    @Override // com.smaato.soma.BaseInterface
    public void asyncLoadNewBanner() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.4
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (DeviceDataCollector.getInstance().isPortrait()) {
                    Interstitial.this.setInterstitialOrientation(InterstitialOrientation.PORTRAIT);
                } else {
                    Interstitial.this.setInterstitialOrientation(InterstitialOrientation.LANDSCAPE);
                }
                Interstitial.mInterstitialBannerView.asyncLoadNewBanner();
                DeviceDataCollector.getInstance().doGoogleAdvertisingId();
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.BaseInterface
    public void setLocationUpdateEnabled(final boolean updateEnabled) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.5
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Interstitial.mInterstitialBannerView.setLocationUpdateEnabled(updateEnabled);
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.BaseInterface
    public boolean isLocationUpdateEnabled() {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.interstitial.Interstitial.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                return Boolean.valueOf(Interstitial.mInterstitialBannerView.isLocationUpdateEnabled());
            }
        }.execute().booleanValue();
    }

    @Override // com.smaato.soma.BaseInterface
    public UserSettings getUserSettings() {
        return new CrashReportTemplate<UserSettings>() { // from class: com.smaato.soma.interstitial.Interstitial.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public UserSettings process() throws Exception {
                return Interstitial.mInterstitialBannerView.getUserSettings();
            }
        }.execute();
    }

    @Override // com.smaato.soma.BaseInterface
    public void setUserSettings(final UserSettings userSettings) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.8
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Interstitial.mInterstitialBannerView.setUserSettings(userSettings);
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.BaseInterface
    public AdSettings getAdSettings() {
        return new CrashReportTemplate<AdSettings>() { // from class: com.smaato.soma.interstitial.Interstitial.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public AdSettings process() throws Exception {
                return Interstitial.mInterstitialBannerView.getAdSettings();
            }
        }.execute();
    }

    @Override // com.smaato.soma.BaseInterface
    public void setAdSettings(final AdSettings adSettings) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.10
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Interstitial.mInterstitialBannerView.setAdSettings(adSettings);
                return null;
            }
        }.execute();
    }

    public void setBackgroundColor(final int color) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.Interstitial.11
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Interstitial.mInterstitialBannerView.setBackgroundColor(color);
                return null;
            }
        }.execute();
    }

    private InterstitialOrientation getInterstitialOrientation() {
        return this.interstitialOrientation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInterstitialOrientation(InterstitialOrientation interstitialOrientation) {
        this.interstitialOrientation = interstitialOrientation;
        setDimension();
    }
}
