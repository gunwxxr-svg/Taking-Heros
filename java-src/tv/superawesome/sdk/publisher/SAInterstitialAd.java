package tv.superawesome.sdk.publisher;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SuperAwesomeCameraBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import tv.superawesome.lib.saadloader.SALoader;
import tv.superawesome.lib.saadloader.SALoaderInterface;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.samodelspace.saad.SAResponse;
import tv.superawesome.lib.sasession.defines.SAConfiguration;
import tv.superawesome.lib.sasession.defines.SARTBInstl;
import tv.superawesome.lib.sasession.defines.SARTBPlaybackMethod;
import tv.superawesome.lib.sasession.defines.SARTBPosition;
import tv.superawesome.lib.sasession.defines.SARTBSkip;
import tv.superawesome.lib.sasession.defines.SARTBStartDelay;
import tv.superawesome.lib.sasession.session.SASession;
import tv.superawesome.lib.sasession.session.SASessionInterface;
import tv.superawesome.lib.sautils.SAImageUtils;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAInterstitialAd extends Activity {
    private static HashMap<Integer, Object> ads;
    private static SAConfiguration configuration;
    private static boolean isBackButtonEnabled;
    private static boolean isBumperPageEnabled;
    private static boolean isMoatLimitingEnabled;
    private static boolean isParentalGateEnabled;
    private static boolean isTestingEnabled;
    private static SAInterface listener;
    private static SAOrientation orientation;
    private static SASession session;
    private SAAd ad;
    private ImageButton closeButton;
    private SABannerAd interstitialBanner;
    private RelativeLayout parent;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><clinit>()V");
            safedk_SAInterstitialAd_clinit_2152d1070ec3e31db85cb71477c38b93();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAInterstitialAd() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "tv.superawesome");
        SuperAwesomeCameraBridge.activityStartActivity(p0, p1);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("tv.superawesome");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAInterstitialAd;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd;->onCreate(Landroid/os/Bundle;)V");
            safedk_SAInterstitialAd_onCreate_b1dfdf8796da61e2c92d7b1651b3626f(savedInstanceState);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private SAInterstitialAd(StartTimeStats p1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/sdk/publisher/SAInterstitialAd;-><init>()V")) {
            this.parent = null;
            this.interstitialBanner = null;
            this.closeButton = null;
            this.ad = null;
        }
    }

    static void safedk_SAInterstitialAd_clinit_2152d1070ec3e31db85cb71477c38b93() {
        session = null;
        ads = new HashMap<>();
        listener = new SAInterface() { // from class: tv.superawesome.sdk.publisher.SAInterstitialAd.1
            @Override // tv.superawesome.sdk.publisher.SAInterface
            public void onEvent(int placementId, SAEvent event) {
            }
        };
        isParentalGateEnabled = SADefaults.defaultParentalGate();
        isBumperPageEnabled = SADefaults.defaultBumperPage();
        isTestingEnabled = SADefaults.defaultTestMode();
        isBackButtonEnabled = SADefaults.defaultBackButton();
        orientation = SADefaults.defaultOrientation();
        configuration = SADefaults.defaultConfiguration();
        isMoatLimitingEnabled = SADefaults.defaultMoatLimitingState();
    }

    protected void safedk_SAInterstitialAd_onCreate_b1dfdf8796da61e2c92d7b1651b3626f(Bundle p0) {
        super.onCreate(p0);
        boolean isParentalGateEnabledL = getIsParentalGateEnabled();
        boolean isBumperPageEnabledL = getIsBumperPageEnabled();
        SAOrientation orientationL = getOrientation();
        SAInterface listenerL = getListener();
        boolean isMoatLimitingEnabledL = getMoatLimitingState();
        Bundle bundle = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        String adStr = bundle.getString(AppleConstantsExtended.kEventSmsOpenedAd);
        this.ad = new SAAd(SAJsonParser.newObject(adStr));
        switch (AnonymousClass4.$SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[orientationL.ordinal()]) {
            case 1:
                setRequestedOrientation(-1);
                break;
            case 2:
                setRequestedOrientation(1);
                break;
            case 3:
                setRequestedOrientation(0);
                break;
        }
        this.parent = new RelativeLayout(this);
        this.parent.setId(SAUtils.randomNumberBetween(1000000, 1500000));
        this.parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.interstitialBanner = new SABannerAd(this);
        this.interstitialBanner.setId(SAUtils.randomNumberBetween(1000000, 1500000));
        this.interstitialBanner.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.interstitialBanner.setColor(false);
        this.interstitialBanner.setAd(this.ad);
        this.interstitialBanner.setTestMode(isTestingEnabled);
        this.interstitialBanner.setConfiguration(configuration);
        this.interstitialBanner.setListener(listenerL);
        this.interstitialBanner.setBumperPage(isBumperPageEnabledL);
        this.interstitialBanner.setParentalGate(isParentalGateEnabledL);
        if (!isMoatLimitingEnabledL) {
            this.interstitialBanner.disableMoatLimiting();
        }
        float fp = SAUtils.getScaleFactor(this);
        this.closeButton = new ImageButton(this);
        this.closeButton.setImageBitmap(SAImageUtils.createCloseButtonBitmap());
        this.closeButton.setBackgroundColor(0);
        this.closeButton.setPadding(0, 0, 0, 0);
        this.closeButton.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams buttonLayout = new RelativeLayout.LayoutParams((int) (30.0f * fp), (int) (30.0f * fp));
        buttonLayout.addRule(11);
        buttonLayout.addRule(10);
        this.closeButton.setLayoutParams(buttonLayout);
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: tv.superawesome.sdk.publisher.SAInterstitialAd.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SAInterstitialAd.this.close();
            }
        });
        RelativeLayout relativeLayout = this.parent;
        SABannerAd sABannerAd = this.interstitialBanner;
        if (sABannerAd != null) {
            relativeLayout.addView(sABannerAd);
        }
        RelativeLayout relativeLayout2 = this.parent;
        ImageButton imageButton = this.closeButton;
        if (imageButton != null) {
            relativeLayout2.addView(imageButton);
        }
        setContentView(this.parent);
        this.interstitialBanner.play(this);
    }

    /* JADX INFO: renamed from: tv.superawesome.sdk.publisher.SAInterstitialAd$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAInterstitialAd$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAInterstitialAd$4;-><clinit>()V");
                safedk_SAInterstitialAd$4_clinit_4e55160f4da0d20cfd2e2ac1e3da0bc1();
                startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAInterstitialAd$4;-><clinit>()V");
            }
        }

        static void safedk_SAInterstitialAd$4_clinit_4e55160f4da0d20cfd2e2ac1e3da0bc1() {
            $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation = new int[SAOrientation.values().length];
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[SAOrientation.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[SAOrientation.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[SAOrientation.LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        boolean isBackButtonEnabledL = getIsBackButtonEnabled();
        if (isBackButtonEnabledL) {
            close();
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        this.interstitialBanner.close();
        this.interstitialBanner.setAd(null);
        ads.remove(Integer.valueOf(this.ad.placementId));
        finish();
        setRequestedOrientation(-1);
    }

    public static void load(final int placementId, Context context) {
        try {
            AwesomeAds.init(((Activity) context).getApplication(), false);
        } catch (Exception e) {
            Log.d("SuperAwesome", "Error initing AwesomeAds in SAInterstitialAd " + e.getMessage());
        }
        if (!ads.containsKey(Integer.valueOf(placementId))) {
            ads.put(Integer.valueOf(placementId), new Object());
            final SALoader loader = new SALoader(context);
            session = new SASession(context);
            session.setTestMode(isTestingEnabled);
            session.setConfiguration(configuration);
            session.setVersion(SAVersion.getSDKVersion());
            session.setPos(SARTBPosition.FULLSCREEN);
            session.setPlaybackMethod(SARTBPlaybackMethod.WITH_SOUND_ON_SCREEN);
            session.setInstl(SARTBInstl.FULLSCREEN);
            session.setSkip(SARTBSkip.SKIP);
            session.setStartDelay(SARTBStartDelay.PRE_ROLL);
            try {
                SAUtils.SASize size = SAUtils.getRealScreenSize((Activity) context, false);
                session.setWidth(size.width);
                session.setHeight(size.height);
            } catch (Exception e2) {
            }
            session.prepareSession(new SASessionInterface() { // from class: tv.superawesome.sdk.publisher.SAInterstitialAd.3
                @Override // tv.superawesome.lib.sasession.session.SASessionInterface
                public void didFindSessionReady() {
                    loader.loadAd(placementId, SAInterstitialAd.session, new SALoaderInterface() { // from class: tv.superawesome.sdk.publisher.SAInterstitialAd.3.1
                        @Override // tv.superawesome.lib.saadloader.SALoaderInterface
                        public void saDidLoadAd(SAResponse response) {
                            if (response.status != 200) {
                                SAInterstitialAd.ads.remove(Integer.valueOf(placementId));
                                if (SAInterstitialAd.listener != null) {
                                    SAInterstitialAd.listener.onEvent(placementId, SAEvent.adFailedToLoad);
                                    return;
                                } else {
                                    Log.w("AwesomeAds", "Interstitial Ad listener not implemented. Event would have been adFailedToLoad");
                                    return;
                                }
                            }
                            if (response.isValid()) {
                                SAInterstitialAd.ads.put(Integer.valueOf(placementId), response.ads.get(0));
                            } else {
                                SAInterstitialAd.ads.remove(Integer.valueOf(placementId));
                            }
                            if (SAInterstitialAd.listener != null) {
                                SAInterstitialAd.listener.onEvent(placementId, response.isValid() ? SAEvent.adLoaded : SAEvent.adEmpty);
                            } else {
                                Log.w("AwesomeAds", "Interstitial Ad listener not implemented. Event would have been either adLoaded or adEmpty");
                            }
                        }
                    });
                }
            });
            return;
        }
        if (listener != null) {
            listener.onEvent(placementId, SAEvent.adAlreadyLoaded);
        } else {
            Log.w("AwesomeAds", "Interstitial Ad listener not implemented. Event would have been adAlreadyLoaded");
        }
    }

    public static boolean hasAdAvailable(int placementId) {
        Object object = ads.get(Integer.valueOf(placementId));
        return object != null && (object instanceof SAAd);
    }

    public static SAAd getAd(int placementId) {
        if (!ads.containsKey(Integer.valueOf(placementId))) {
            return null;
        }
        Object object = ads.get(Integer.valueOf(placementId));
        if (object instanceof SAAd) {
            return (SAAd) object;
        }
        return null;
    }

    public static void play(int placementId, Context context) {
        Object generic = ads.get(Integer.valueOf(placementId));
        if (generic != null && (generic instanceof SAAd)) {
            SAAd adL = (SAAd) generic;
            if (adL.creative.format != SACreativeFormat.video && context != null) {
                Intent intent = new Intent(context, (Class<?>) SAInterstitialAd.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AppleConstantsExtended.kEventSmsOpenedAd, adL.writeToJson().toString());
                ads.remove(Integer.valueOf(placementId));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return;
            }
            if (listener != null) {
                listener.onEvent(placementId, SAEvent.adFailedToShow);
                return;
            } else {
                Log.w("AwesomeAds", "Interstitial Ad listener not implemented. Event would have been adFailedToShow");
                return;
            }
        }
        if (listener != null) {
            listener.onEvent(placementId, SAEvent.adFailedToShow);
        } else {
            Log.w("AwesomeAds", "Interstitial Ad listener not implemented. Event would have been adFailedToShow");
        }
    }

    public static void setAd(SAAd ad) {
        if (ad != null && ad.isValid()) {
            ads.put(Integer.valueOf(ad.placementId), ad);
        }
    }

    public static void setListener(SAInterface value) {
        if (value == null) {
            value = listener;
        }
        listener = value;
    }

    public static void enableParentalGate() {
        setParentalGate(true);
    }

    public static void disableParentalGate() {
        setParentalGate(false);
    }

    public static void enableBumperPage() {
        setBumperPage(true);
    }

    public static void disableBumperPage() {
        setBumperPage(false);
    }

    public static void enableTestMode() {
        setTestMode(true);
    }

    public static void disableTestMode() {
        setTestMode(false);
    }

    public static void enableBackButton() {
        setBackButton(true);
    }

    public static void disableBackButton() {
        setBackButton(false);
    }

    public static void setConfigurationProduction() {
        setConfiguration(SAConfiguration.PRODUCTION);
    }

    public static void setConfigurationStaging() {
        setConfiguration(SAConfiguration.STAGING);
    }

    public static void setOrientationAny() {
        setOrientation(SAOrientation.ANY);
    }

    public static void setOrientationPortrait() {
        setOrientation(SAOrientation.PORTRAIT);
    }

    public static void setOrientationLandscape() {
        setOrientation(SAOrientation.LANDSCAPE);
    }

    private static SAInterface getListener() {
        return listener;
    }

    private static boolean getIsParentalGateEnabled() {
        return isParentalGateEnabled;
    }

    public static boolean getIsBumperPageEnabled() {
        return isBumperPageEnabled;
    }

    private static SAOrientation getOrientation() {
        return orientation;
    }

    private static boolean getIsBackButtonEnabled() {
        return isBackButtonEnabled;
    }

    public static void setParentalGate(boolean value) {
        isParentalGateEnabled = value;
    }

    public static void setBumperPage(boolean value) {
        isBumperPageEnabled = value;
    }

    public static void setTestMode(boolean value) {
        isTestingEnabled = value;
    }

    public static void setBackButton(boolean value) {
        isBackButtonEnabled = value;
    }

    public static void setConfiguration(SAConfiguration value) {
        configuration = value;
    }

    public static void setOrientation(SAOrientation value) {
        orientation = value;
    }

    public static void disableMoatLimiting() {
        isMoatLimitingEnabled = false;
    }

    private static boolean getMoatLimitingState() {
        return isMoatLimitingEnabled;
    }
}
