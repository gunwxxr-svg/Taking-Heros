package tv.superawesome.sdk.publisher;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import tv.superawesome.lib.sabumperpage.SABumperPage;
import tv.superawesome.lib.saevents.SAEvents;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACampaignType;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.samodelspace.saad.SAResponse;
import tv.superawesome.lib.saparentalgate.SAParentalGate;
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
import tv.superawesome.lib.savideoplayer.SAVideoPlayer;
import tv.superawesome.lib.savideoplayer.SAVideoPlayerClickInterface;
import tv.superawesome.lib.savideoplayer.SAVideoPlayerEvent;
import tv.superawesome.lib.savideoplayer.SAVideoPlayerEventInterface;

/* JADX INFO: loaded from: classes2.dex */
public class SAVideoAd extends Activity {
    private static HashMap<Integer, Object> ads = null;
    private static SAConfiguration configuration = null;
    private static boolean isBackButtonEnabled = false;
    private static boolean isBumperPageEnabled = false;
    private static boolean isMoatLimitingEnabled = false;
    private static boolean isParentalGateEnabled = false;
    private static boolean isTestingEnabled = false;
    private static SAInterface listener = null;
    private static SAOrientation orientation = null;
    private static SARTBStartDelay playback = null;
    private static SASession session = null;
    private static boolean shouldAutomaticallyCloseAtEnd = false;
    private static boolean shouldShowCloseButton = false;
    private static boolean shouldShowSmallClickButton = false;
    private static final String videoTag = "SAVideoTag";
    private SAAd ad;
    private ImageButton closeButton;
    private Long currentClickThreshold;
    private SAEvents events;
    private ImageButton padlock;
    private RelativeLayout parent;
    private SAVideoPlayer videoPlayer;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAVideoAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAVideoAd;-><clinit>()V");
            safedk_SAVideoAd_clinit_81de2f8e175de4d128406c9d09aeffa2();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAVideoAd;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAVideoAd() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAVideoAd;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAVideoAd;-><init>()V");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "tv.superawesome");
        SuperAwesomeCameraBridge.activityStartActivity(p0, p1);
    }

    public static FragmentTransaction safedk_FragmentTransaction_add_7fa38e7d5125109ebba202efca7c7f88(FragmentTransaction p0, int p1, Fragment p2, String p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/FragmentTransaction;->add(ILandroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;");
        return p2 == null ? p0 : p0.add(p1, p2, p3);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void safedk_SAVideoAd_startActivity_8027e87e11b9bc43cf480e12430b2c7d(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAVideoAd;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "tv.superawesome");
        SuperAwesomeCameraBridge.activityStartActivity(p0, p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("tv.superawesome");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAVideoAd;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAVideoAd;->onCreate(Landroid/os/Bundle;)V");
            safedk_SAVideoAd_onCreate_a923e91f0cc27233c81c035ff978a355(savedInstanceState);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAVideoAd;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private SAVideoAd(StartTimeStats p1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAVideoAd;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/sdk/publisher/SAVideoAd;-><init>()V")) {
            this.ad = null;
            this.events = null;
            this.parent = null;
            this.padlock = null;
            this.closeButton = null;
            this.videoPlayer = null;
            this.currentClickThreshold = 0L;
        }
    }

    static void safedk_SAVideoAd_clinit_81de2f8e175de4d128406c9d09aeffa2() {
        session = null;
        ads = new HashMap<>();
        listener = new SAInterface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.1
            @Override // tv.superawesome.sdk.publisher.SAInterface
            public void onEvent(int placementId, SAEvent event) {
            }
        };
        isParentalGateEnabled = SADefaults.defaultParentalGate();
        isBumperPageEnabled = SADefaults.defaultBumperPage();
        shouldShowCloseButton = SADefaults.defaultCloseButton();
        shouldAutomaticallyCloseAtEnd = SADefaults.defaultCloseAtEnd();
        shouldShowSmallClickButton = SADefaults.defaultSmallClick();
        isTestingEnabled = SADefaults.defaultTestMode();
        isBackButtonEnabled = SADefaults.defaultBackButton();
        orientation = SADefaults.defaultOrientation();
        configuration = SADefaults.defaultConfiguration();
        playback = SADefaults.defaultPlaybackMode();
        isMoatLimitingEnabled = SADefaults.defaultMoatLimitingState();
    }

    protected void safedk_SAVideoAd_onCreate_a923e91f0cc27233c81c035ff978a355(Bundle p0) {
        super.onCreate(p0);
        final SAInterface listenerL = getListener();
        final boolean isParentalGateEnabledL = getIsParentalGateEnabled();
        final boolean shouldShowCloseButtonL = getShouldShowCloseButton();
        final boolean shouldAutomaticallyCloseAtEndL = getShouldAutomaticallyCloseAtEnd();
        boolean shouldShowSmallClickButtonL = getShouldShowSmallClickButton();
        SAOrientation orientationL = getOrientation();
        boolean isMoatLimitingEnabledL = getMoatLimitingState();
        Bundle bundle = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        String adString = bundle.getString(AppleConstantsExtended.kEventSmsOpenedAd);
        this.ad = new SAAd(SAJsonParser.newObject(adString));
        switch (AnonymousClass8.$SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[orientationL.ordinal()]) {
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
        this.events = new SAEvents();
        this.events.setAd(this, session, this.ad);
        if (!isMoatLimitingEnabledL) {
            this.events.disableMoatLimiting();
        }
        this.parent = new RelativeLayout(this);
        this.parent.setId(SAUtils.randomNumberBetween(1000000, 1500000));
        this.parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setContentView(this.parent);
        this.padlock = new ImageButton(this);
        this.padlock.setImageBitmap(SAImageUtils.createPadlockBitmap());
        this.padlock.setPadding(0, 0, 0, 0);
        this.padlock.setBackgroundColor(0);
        this.padlock.setScaleType(ImageView.ScaleType.FIT_XY);
        float sf = SAUtils.getScaleFactor(this);
        this.padlock.setLayoutParams(new ViewGroup.LayoutParams((int) (83.0f * sf), (int) (31.0f * sf)));
        this.padlock.setOnClickListener(new View.OnClickListener() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.2
            public static void safedk_SAVideoAd_startActivity_8027e87e11b9bc43cf480e12430b2c7d(Context p1, Intent p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Ltv/superawesome/sdk/publisher/SAVideoAd;->startActivity(Landroid/content/Intent;)V");
                if (p2 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p2, "tv.superawesome");
                SuperAwesomeCameraBridge.activityStartActivity(p1, p2);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent browserIntent = new Intent("android.intent.action.VIEW", Uri.parse("https://ads.superawesome.tv/v2/safead"));
                safedk_SAVideoAd_startActivity_8027e87e11b9bc43cf480e12430b2c7d(SAVideoAd.this, browserIntent);
            }
        });
        this.closeButton = new ImageButton(this);
        this.closeButton.setImageBitmap(SAImageUtils.createCloseButtonBitmap());
        this.closeButton.setPadding(0, 0, 0, 0);
        this.closeButton.setBackgroundColor(0);
        this.closeButton.setScaleType(ImageView.ScaleType.FIT_XY);
        float fp = SAUtils.getScaleFactor(this);
        RelativeLayout.LayoutParams buttonLayout = new RelativeLayout.LayoutParams((int) (30.0f * fp), (int) (30.0f * fp));
        buttonLayout.addRule(11);
        buttonLayout.addRule(10);
        this.closeButton.setLayoutParams(buttonLayout);
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SAVideoAd.this.close();
            }
        });
        FragmentManager manager = getFragmentManager();
        if (manager.findFragmentByTag(videoTag) == null) {
            this.videoPlayer = new SAVideoPlayer();
            SAVideoPlayer sAVideoPlayer = this.videoPlayer;
            if (sAVideoPlayer != null) {
                sAVideoPlayer.setShouldShowSmallClickButton(shouldShowSmallClickButtonL);
            }
            SAVideoPlayer sAVideoPlayer2 = this.videoPlayer;
            SAVideoPlayerEventInterface sAVideoPlayerEventInterface = new SAVideoPlayerEventInterface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.4
                @Override // tv.superawesome.lib.savideoplayer.SAVideoPlayerEventInterface
                public void saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent saVideoPlayerEvent, int time, int duration) {
                    switch (AnonymousClass8.$SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[saVideoPlayerEvent.ordinal()]) {
                        case 1:
                            try {
                                SAVideoPlayer sAVideoPlayer3 = SAVideoAd.this.videoPlayer;
                                String str = SAVideoAd.this.ad.creative.details.media.path;
                                if (sAVideoPlayer3 != null) {
                                    sAVideoPlayer3.play(str);
                                }
                                Log.d("AwesomeAds", "PLAYING " + SAVideoAd.this.ad.creative.details.media.path);
                            } catch (Throwable th) {
                                return;
                            }
                            break;
                        case 2:
                            boolean result = SAVideoAd.this.events.startMoatTrackingForVideoPlayer(SAVideoAd.this.videoPlayer.getVideoPlayer(), duration);
                            Log.d("SADefaults", "Moat Video start: " + result);
                            SAVideoAd.this.padlock.setVisibility(SAVideoAd.this.ad.isPadlockVisible ? 0 : 8);
                            RelativeLayout relativeLayout = SAVideoAd.this.parent;
                            ImageButton imageButton = SAVideoAd.this.padlock;
                            if (imageButton != null) {
                                relativeLayout.addView(imageButton);
                            }
                            SAVideoAd.this.closeButton.setVisibility(shouldShowCloseButtonL ? 0 : 8);
                            RelativeLayout relativeLayout2 = SAVideoAd.this.parent;
                            ImageButton imageButton2 = SAVideoAd.this.closeButton;
                            if (imageButton2 != null) {
                                relativeLayout2.addView(imageButton2);
                            }
                            if (listenerL != null) {
                                listenerL.onEvent(SAVideoAd.this.ad.placementId, SAEvent.adShown);
                            } else {
                                Log.w("AwesomeAds", "Video Ad listener not implemented. Should have been adShown");
                            }
                            SAVideoAd.this.events.triggerVASTImpressionEvent();
                            SAVideoAd.this.events.triggerVASTStartEvent();
                            SAVideoAd.this.events.triggerVASTCreativeViewEvent();
                            SAVideoAd.this.events.sendMoatPlayingEvent(time);
                            SAVideoAd.this.events.sendMoatStartEvent(time);
                            break;
                        case 3:
                            boolean isViewable = SAVideoAd.this.events.isChildInRect(SAVideoAd.this.videoPlayer.getVideoHolder());
                            Log.d("AwesomeAds", "Is viewable is " + isViewable);
                            if (isViewable) {
                                SAVideoAd.this.events.triggerViewableImpressionEvent();
                            }
                            break;
                        case 4:
                            SAVideoAd.this.events.sendMoatFirstQuartileEvent(time);
                            SAVideoAd.this.events.triggerVASTFirstQuartileEvent();
                            break;
                        case 5:
                            SAVideoAd.this.events.sendMoatMidpointEvent(time);
                            SAVideoAd.this.events.triggerVASTMidpointEvent();
                            break;
                        case 6:
                            SAVideoAd.this.events.sendMoatThirdQuartileEvent(time);
                            SAVideoAd.this.events.triggerVASTThirdQuartileEvent();
                            break;
                        case 7:
                            SAVideoAd.this.events.sendMoatCompleteEvent(duration);
                            SAVideoAd.this.events.triggerVASTCompleteEvent();
                            if (listenerL != null) {
                                listenerL.onEvent(SAVideoAd.this.ad.placementId, SAEvent.adEnded);
                            } else {
                                Log.w("AwesomeAds", "Video Ad listener not implemented. Should have been adEnded");
                            }
                            SAVideoAd.this.closeButton.setVisibility(0);
                            if (shouldAutomaticallyCloseAtEndL) {
                                SAVideoAd.this.close();
                            }
                            break;
                        case 9:
                            SAVideoAd.this.events.stopMoatTrackingForVideoPlayer();
                            SAVideoAd.this.events.triggerVASTErrorEvent();
                            if (listenerL != null) {
                                listenerL.onEvent(SAVideoAd.this.ad.placementId, SAEvent.adFailedToShow);
                            } else {
                                Log.w("AwesomeAds", "Video Ad listener not implemented. Should have been adFailedToShow");
                            }
                            SAVideoAd.this.close();
                            break;
                    }
                }
            };
            if (sAVideoPlayer2 != null) {
                sAVideoPlayer2.setEventListener(sAVideoPlayerEventInterface);
            }
            SAVideoPlayer sAVideoPlayer3 = this.videoPlayer;
            SAVideoPlayerClickInterface sAVideoPlayerClickInterface = new SAVideoPlayerClickInterface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.5
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    final String destinationUrl = SAVideoAd.this.ad.campaignType == SACampaignType.CPI ? SAVideoAd.this.ad.creative.clickUrl : SAVideoAd.this.events.getVASTClickThroughEvent();
                    if (destinationUrl != null) {
                        if (isParentalGateEnabledL) {
                            SAParentalGate.setListener(new SAParentalGate.Interface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.5.1
                                @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                public void parentalGateOpen() {
                                    SAVideoAd.this.pause();
                                    SAVideoAd.this.events.triggerPgOpenEvent();
                                }

                                @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                public void parentalGateSuccess() {
                                    SAVideoAd.this.events.triggerPgSuccessEvent();
                                    SAVideoAd.this.click(destinationUrl);
                                    SAVideoAd.this.pause();
                                }

                                @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                public void parentalGateFailure() {
                                    SAVideoAd.this.events.triggerPgFailEvent();
                                    SAVideoAd.this.resume();
                                }

                                @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                public void parentalGateCancel() {
                                    SAVideoAd.this.events.triggerPgCloseEvent();
                                    SAVideoAd.this.resume();
                                }
                            });
                            SAParentalGate.show(SAVideoAd.this);
                        } else {
                            SAVideoAd.this.click(destinationUrl);
                        }
                    }
                }
            };
            if (sAVideoPlayer3 != null) {
                sAVideoPlayer3.setClickListener(sAVideoPlayerClickInterface);
            }
            try {
                safedk_FragmentTransaction_add_7fa38e7d5125109ebba202efca7c7f88(manager.beginTransaction(), this.parent.getId(), this.videoPlayer, videoTag).commit();
                return;
            } catch (Exception e) {
                return;
            }
        }
        this.videoPlayer = (SAVideoPlayer) manager.findFragmentByTag(videoTag);
    }

    /* JADX INFO: renamed from: tv.superawesome.sdk.publisher.SAVideoAd$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent = null;
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAVideoAd$8;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAVideoAd$8;-><clinit>()V");
                safedk_SAVideoAd$8_clinit_a35525a6e75142a7ef31ad76cd29db0c();
                startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAVideoAd$8;-><clinit>()V");
            }
        }

        static void safedk_SAVideoAd$8_clinit_a35525a6e75142a7ef31ad76cd29db0c() {
            $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent = new int[SAVideoPlayerEvent.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_Prepared.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_Start.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_2s.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_1_4.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_1_2.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_3_4.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_End.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_15s.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$savideoplayer$SAVideoPlayerEvent[SAVideoPlayerEvent.Video_Error.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation = new int[SAOrientation.values().length];
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[SAOrientation.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[SAOrientation.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$tv$superawesome$sdk$publisher$SAOrientation[SAOrientation.LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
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

    public void click(final String destination) {
        boolean isBumperPageEnabledL = getIsBumperPageEnabled();
        if (isBumperPageEnabledL || this.ad.creative.bumper) {
            SABumperPage.setListener(new SABumperPage.Interface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.6
                @Override // tv.superawesome.lib.sabumperpage.SABumperPage.Interface
                public void didEndBumper() {
                    SAVideoAd.this.handleUrl(destination);
                }
            });
            SABumperPage.play(this);
        } else {
            handleUrl(destination);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUrl(String destination) {
        Long currentTime = Long.valueOf(System.currentTimeMillis() / 1000);
        Long diff = Long.valueOf(Math.abs(currentTime.longValue() - this.currentClickThreshold.longValue()));
        if (diff.longValue() < SADefaults.defaultClickThreshold().longValue()) {
            Log.d("AwesomeAds-2", "Current diff is " + diff);
            return;
        }
        this.currentClickThreshold = currentTime;
        Log.d("AwesomeAds-2", "Going to " + destination);
        SAInterface listenerL = getListener();
        if (listenerL != null) {
            listenerL.onEvent(this.ad.placementId, SAEvent.adClicked);
        } else {
            Log.w("AwesomeAds", "Video Ad listener not implemented. Should have been adClicked");
        }
        this.events.triggerVASTClickTrackingEvent();
        if (this.ad.campaignType == SACampaignType.CPI) {
            this.events.triggerVASTClickThroughEvent();
        }
        try {
            safedk_SAVideoAd_startActivity_8027e87e11b9bc43cf480e12430b2c7d(this, new Intent("android.intent.action.VIEW", Uri.parse(destination + (this.ad.campaignType == SACampaignType.CPI ? "&referrer=" + this.ad.creative.referral.writeToReferralQuery() : ""))));
        } catch (Exception e) {
        }
    }

    public void pause() {
        SAVideoPlayer sAVideoPlayer = this.videoPlayer;
        if (sAVideoPlayer != null) {
            sAVideoPlayer.pausePlayer();
        }
    }

    public void resume() {
        SAVideoPlayer sAVideoPlayer = this.videoPlayer;
        if (sAVideoPlayer != null) {
            sAVideoPlayer.resumePlayer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        SAInterface listenerL = getListener();
        this.events.stopMoatTrackingForVideoPlayer();
        if (listenerL != null) {
            listenerL.onEvent(this.ad.placementId, SAEvent.adClosed);
        } else {
            Log.w("AwesomeAds", "Video Ad listener not implemented. Should have been adClosed");
        }
        SAParentalGate.close();
        ads.remove(Integer.valueOf(this.ad.placementId));
        SAVideoPlayer sAVideoPlayer = this.videoPlayer;
        if (sAVideoPlayer != null) {
            sAVideoPlayer.close();
        }
        finish();
        setRequestedOrientation(-1);
    }

    public static void load(final int placementId, Context context) {
        try {
            AwesomeAds.init(((Activity) context).getApplication(), false);
        } catch (Exception e) {
            Log.d("SuperAwesome", "Error initing AwesomeAds in SAVideoAd " + e.getMessage());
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
            session.setSkip(shouldShowCloseButton ? SARTBSkip.SKIP : SARTBSkip.NO_SKIP);
            session.setStartDelay(getPlaybackMode());
            try {
                SAUtils.SASize size = SAUtils.getRealScreenSize((Activity) context, false);
                session.setWidth(size.width);
                session.setHeight(size.height);
            } catch (Exception e2) {
            }
            session.prepareSession(new SASessionInterface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.7
                @Override // tv.superawesome.lib.sasession.session.SASessionInterface
                public void didFindSessionReady() {
                    loader.loadAd(placementId, SAVideoAd.session, new SALoaderInterface() { // from class: tv.superawesome.sdk.publisher.SAVideoAd.7.1
                        @Override // tv.superawesome.lib.saadloader.SALoaderInterface
                        public void saDidLoadAd(SAResponse response) {
                            if (response.status != 200) {
                                SAVideoAd.ads.remove(Integer.valueOf(placementId));
                                if (SAVideoAd.listener != null) {
                                    SAVideoAd.listener.onEvent(placementId, SAEvent.adFailedToLoad);
                                    return;
                                } else {
                                    Log.w("AwesomeAds", "Video Ad listener not implemented. Event would have been adFailedToLoad");
                                    return;
                                }
                            }
                            boolean isValid = response.isValid();
                            SAAd first = isValid ? response.ads.get(0) : null;
                            boolean isValid2 = first != null && isValid && first.creative.details.media.isDownloaded;
                            if (isValid2) {
                                SAVideoAd.ads.put(Integer.valueOf(placementId), first);
                            } else {
                                SAVideoAd.ads.remove(Integer.valueOf(placementId));
                            }
                            if (SAVideoAd.listener != null) {
                                SAVideoAd.listener.onEvent(placementId, isValid2 ? SAEvent.adLoaded : SAEvent.adEmpty);
                            } else {
                                Log.w("AwesomeAds", "Video Ad listener not implemented. Event would have been either adLoaded or adEmpty");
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
            Log.w("AwesomeAds", "Video Ad listener not implemented. Event would have been adAlreadyLoaded");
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
            if (adL.creative.format == SACreativeFormat.video && context != null) {
                Intent intent = new Intent(context, (Class<?>) SAVideoAd.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AppleConstantsExtended.kEventSmsOpenedAd, adL.writeToJson().toString());
                ads.remove(Integer.valueOf(placementId));
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return;
            }
            if (listener != null) {
                listener.onEvent(placementId, SAEvent.adFailedToShow);
                return;
            } else {
                Log.w("AwesomeAds", "Video Ad listener not implemented. Event would have been adFailedToShow");
                return;
            }
        }
        if (listener != null) {
            listener.onEvent(placementId, SAEvent.adFailedToShow);
        } else {
            Log.w("AwesomeAds", "Video Ad listener not implemented. Event would have been adFailedToShow");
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

    public static void setPlaybackMode(SARTBStartDelay mode) {
        playback = mode;
    }

    public static void enableBackButton() {
        setBackButton(true);
    }

    public static void disableBackButton() {
        setBackButton(false);
    }

    public static void enableCloseButton() {
        setCloseButton(true);
    }

    public static void disableCloseButton() {
        setCloseButton(false);
    }

    public static void enableCloseAtEnd() {
        setCloseAtEnd(true);
    }

    public static void disableCloseAtEnd() {
        setCloseAtEnd(false);
    }

    public static void enableSmallClickButton() {
        setSmallClick(true);
    }

    public static void disableSmallClickButton() {
        setSmallClick(false);
    }

    private static SAInterface getListener() {
        return listener;
    }

    private static boolean getIsTestEnabled() {
        return isTestingEnabled;
    }

    private static boolean getIsParentalGateEnabled() {
        return isParentalGateEnabled;
    }

    private static boolean getIsBumperPageEnabled() {
        return isBumperPageEnabled;
    }

    private static boolean getShouldShowCloseButton() {
        return shouldShowCloseButton;
    }

    private static SARTBStartDelay getPlaybackMode() {
        return playback;
    }

    private static boolean getShouldAutomaticallyCloseAtEnd() {
        return shouldAutomaticallyCloseAtEnd;
    }

    private static boolean getMoatLimitingState() {
        return isMoatLimitingEnabled;
    }

    private static boolean getShouldShowSmallClickButton() {
        return shouldShowSmallClickButton;
    }

    private static SAOrientation getOrientation() {
        return orientation;
    }

    private static SAConfiguration getConfiguration() {
        return configuration;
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

    public static void setConfiguration(SAConfiguration value) {
        configuration = value;
    }

    public static void setOrientation(SAOrientation value) {
        orientation = value;
    }

    public static void setBackButton(boolean value) {
        isBackButtonEnabled = value;
    }

    public static void setCloseButton(boolean value) {
        shouldShowCloseButton = value;
    }

    public static void setCloseAtEnd(boolean value) {
        shouldAutomaticallyCloseAtEnd = value;
    }

    public static void setSmallClick(boolean value) {
        shouldShowSmallClickButton = value;
    }

    public static void disableMoatLimiting() {
        isMoatLimitingEnabled = false;
    }
}
