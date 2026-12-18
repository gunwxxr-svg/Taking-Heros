package tv.superawesome.sdk.publisher;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SuperAwesomeCameraBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.saadloader.SALoader;
import tv.superawesome.lib.saadloader.SALoaderInterface;
import tv.superawesome.lib.sabumperpage.SABumperPage;
import tv.superawesome.lib.saevents.SAEvents;
import tv.superawesome.lib.saevents.SAViewableModule;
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
import tv.superawesome.lib.sawebplayer.SAWebPlayer;

/* JADX INFO: loaded from: classes4.dex */
public class SABannerAd extends FrameLayout {
    private final int BANNER_BACKGROUND;
    private SAAd ad;
    private boolean canPlay;
    private Long currentClickThreshold;
    private SAEvents events;
    private boolean firstPlay;
    private boolean isBumperPageEnabled;
    private boolean isClosed;
    private boolean isParentalGateEnabled;
    private SAInterface listener;
    private SALoader loader;
    private boolean moatLimiting;
    private ImageButton padlock;
    private SASession session;
    private SAWebPlayer webPlayer;

    /* JADX WARN: Illegal instructions before constructor call */
    public SABannerAd(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SABannerAd(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SABannerAd(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ SASession access$000(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$000(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/sasession/session/SASession;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$000(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/sasession/session/SASession;");
        SASession sASession = x0.session;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$000(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/sasession/session/SASession;");
        return sASession;
    }

    static /* synthetic */ SAInterface access$100(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$100(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/sdk/publisher/SAInterface;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$100(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/sdk/publisher/SAInterface;");
        SAInterface sAInterface = x0.listener;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$100(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/sdk/publisher/SAInterface;");
        return sAInterface;
    }

    static /* synthetic */ boolean access$202(SABannerAd x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$202(Ltv/superawesome/sdk/publisher/SABannerAd;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$202(Ltv/superawesome/sdk/publisher/SABannerAd;Z)Z");
        boolean z = x0.canPlay = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$202(Ltv/superawesome/sdk/publisher/SABannerAd;Z)Z");
        return z;
    }

    static /* synthetic */ SALoader access$300(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$300(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/saadloader/SALoader;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$300(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/saadloader/SALoader;");
        SALoader sALoader = x0.loader;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$300(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/saadloader/SALoader;");
        return sALoader;
    }

    static /* synthetic */ SAEvents access$400(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$400(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/saevents/SAEvents;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$400(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/saevents/SAEvents;");
        SAEvents sAEvents = x0.events;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$400(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/saevents/SAEvents;");
        return sAEvents;
    }

    static /* synthetic */ SAWebPlayer access$500(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$500(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/sawebplayer/SAWebPlayer;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (SAWebPlayer) DexBridge.generateEmptyObject("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$500(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/sawebplayer/SAWebPlayer;");
        SAWebPlayer sAWebPlayer = x0.webPlayer;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$500(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/sawebplayer/SAWebPlayer;");
        return sAWebPlayer;
    }

    static /* synthetic */ SAAd access$600(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$600(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (SAAd) DexBridge.generateEmptyObject("Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$600(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        SAAd sAAd = x0.ad;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$600(Ltv/superawesome/sdk/publisher/SABannerAd;)Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        return sAAd;
    }

    static /* synthetic */ ImageButton access$700(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$700(Ltv/superawesome/sdk/publisher/SABannerAd;)Landroid/widget/ImageButton;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new ImageButton(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$700(Ltv/superawesome/sdk/publisher/SABannerAd;)Landroid/widget/ImageButton;");
        ImageButton imageButton = x0.padlock;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$700(Ltv/superawesome/sdk/publisher/SABannerAd;)Landroid/widget/ImageButton;");
        return imageButton;
    }

    static /* synthetic */ ImageButton access$702(SABannerAd x0, ImageButton x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$702(Ltv/superawesome/sdk/publisher/SABannerAd;Landroid/widget/ImageButton;)Landroid/widget/ImageButton;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new ImageButton(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$702(Ltv/superawesome/sdk/publisher/SABannerAd;Landroid/widget/ImageButton;)Landroid/widget/ImageButton;");
        ImageButton imageButton = x0.padlock = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$702(Ltv/superawesome/sdk/publisher/SABannerAd;Landroid/widget/ImageButton;)Landroid/widget/ImageButton;");
        return imageButton;
    }

    static /* synthetic */ boolean access$800(SABannerAd x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$800(Ltv/superawesome/sdk/publisher/SABannerAd;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$800(Ltv/superawesome/sdk/publisher/SABannerAd;)Z");
        boolean z = x0.isParentalGateEnabled;
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$800(Ltv/superawesome/sdk/publisher/SABannerAd;)Z");
        return z;
    }

    static /* synthetic */ void access$900(SABannerAd x0, String x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->access$900(Ltv/superawesome/sdk/publisher/SABannerAd;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->access$900(Ltv/superawesome/sdk/publisher/SABannerAd;Ljava/lang/String;)V");
            x0.handleUrl(x1);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->access$900(Ltv/superawesome/sdk/publisher/SABannerAd;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUrl(String destination) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->handleUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->handleUrl(Ljava/lang/String;)V");
            safedk_SABannerAd_handleUrl_ab56ce6a865c34044ba997e501b1f68f(destination);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->handleUrl(Ljava/lang/String;)V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "tv.superawesome");
        SuperAwesomeCameraBridge.activityStartActivity(p0, p1);
    }

    public void click(String destination) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->click(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->click(Ljava/lang/String;)V");
            safedk_SABannerAd_click_9b34451ef36a6efc408d86bfc5396a1f(destination);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->click(Ljava/lang/String;)V");
        }
    }

    public void close() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->close()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->close()V");
            safedk_SABannerAd_close_66f04d4dd6c54612d592a488d231e535();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->close()V");
        }
    }

    public void disableBumperPage() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->disableBumperPage()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->disableBumperPage()V");
            safedk_SABannerAd_disableBumperPage_1b8d43a98d4a9a9892a348091d8329db();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->disableBumperPage()V");
        }
    }

    public void disableMoatLimiting() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->disableMoatLimiting()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->disableMoatLimiting()V");
            safedk_SABannerAd_disableMoatLimiting_5aa36e2d369db777722e686c8efb05bc();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->disableMoatLimiting()V");
        }
    }

    public void disableParentalGate() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->disableParentalGate()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->disableParentalGate()V");
            safedk_SABannerAd_disableParentalGate_a0246560a4a2e1d5bc85baf0ecb4acdb();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->disableParentalGate()V");
        }
    }

    public void disableTestMode() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->disableTestMode()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->disableTestMode()V");
            safedk_SABannerAd_disableTestMode_3690e135f791f38470022cac586d1e72();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->disableTestMode()V");
        }
    }

    public void enableBumperPage() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->enableBumperPage()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->enableBumperPage()V");
            safedk_SABannerAd_enableBumperPage_092d3339cdd2ef77b1fd568cdd750bc1();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->enableBumperPage()V");
        }
    }

    public void enableParentalGate() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->enableParentalGate()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->enableParentalGate()V");
            safedk_SABannerAd_enableParentalGate_a65eaa065da1ef029242238ae0b0330b();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->enableParentalGate()V");
        }
    }

    public void enableTestMode() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->enableTestMode()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->enableTestMode()V");
            safedk_SABannerAd_enableTestMode_3e687e4e4d498ef6b4ced54c479a4b24();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->enableTestMode()V");
        }
    }

    public SAAd getAd() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->getAd()Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (SAAd) DexBridge.generateEmptyObject("Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->getAd()Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        SAAd sAAdSafedk_SABannerAd_getAd_a890dbfba3bc89b56fb88e0fb1178486 = safedk_SABannerAd_getAd_a890dbfba3bc89b56fb88e0fb1178486();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->getAd()Ltv/superawesome/lib/samodelspace/saad/SAAd;");
        return sAAdSafedk_SABannerAd_getAd_a890dbfba3bc89b56fb88e0fb1178486;
    }

    public boolean hasAdAvailable() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->hasAdAvailable()Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->hasAdAvailable()Z");
        boolean zSafedk_SABannerAd_hasAdAvailable_7cbea22fc06a4f666f91c9d6ffe8f6fc = safedk_SABannerAd_hasAdAvailable_7cbea22fc06a4f666f91c9d6ffe8f6fc();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->hasAdAvailable()Z");
        return zSafedk_SABannerAd_hasAdAvailable_7cbea22fc06a4f666f91c9d6ffe8f6fc;
    }

    public boolean isClosed() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->isClosed()Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->isClosed()Z");
        boolean zSafedk_SABannerAd_isClosed_525059bf52534592133582a393f64879 = safedk_SABannerAd_isClosed_525059bf52534592133582a393f64879();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->isClosed()Z");
        return zSafedk_SABannerAd_isClosed_525059bf52534592133582a393f64879;
    }

    public void load(int placementId) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->load(I)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->load(I)V");
            safedk_SABannerAd_load_7a66f8d88f156ad6af0741a498de264e(placementId);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->load(I)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void play(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->play(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->play(Landroid/content/Context;)V");
            safedk_SABannerAd_play_9972cf9305c9d6171a5715778afb1f58(context);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->play(Landroid/content/Context;)V");
        }
    }

    public void setAd(SAAd ad) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setAd(Ltv/superawesome/lib/samodelspace/saad/SAAd;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setAd(Ltv/superawesome/lib/samodelspace/saad/SAAd;)V");
            safedk_SABannerAd_setAd_756038fae8b80c7dc8b214459e177ba7(ad);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setAd(Ltv/superawesome/lib/samodelspace/saad/SAAd;)V");
        }
    }

    public void setBumperPage(boolean value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setBumperPage(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setBumperPage(Z)V");
            safedk_SABannerAd_setBumperPage_22bf9af93714da80ce93a30f2a437288(value);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setBumperPage(Z)V");
        }
    }

    public void setColor(boolean value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setColor(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setColor(Z)V");
            safedk_SABannerAd_setColor_71922809ea5a0d70810e66315666ae34(value);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setColor(Z)V");
        }
    }

    public void setColorGray() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setColorGray()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setColorGray()V");
            safedk_SABannerAd_setColorGray_d11437c15eb9cc573d79a9e7ba0e8048();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setColorGray()V");
        }
    }

    public void setColorTransparent() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setColorTransparent()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setColorTransparent()V");
            safedk_SABannerAd_setColorTransparent_0c314f085eb644e460dd4c3e2b301e47();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setColorTransparent()V");
        }
    }

    public void setConfiguration(SAConfiguration value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setConfiguration(Ltv/superawesome/lib/sasession/defines/SAConfiguration;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setConfiguration(Ltv/superawesome/lib/sasession/defines/SAConfiguration;)V");
            safedk_SABannerAd_setConfiguration_ab77b0b8e6a66de2a1c59a2a112aabe9(value);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setConfiguration(Ltv/superawesome/lib/sasession/defines/SAConfiguration;)V");
        }
    }

    public void setConfigurationProduction() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setConfigurationProduction()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setConfigurationProduction()V");
            safedk_SABannerAd_setConfigurationProduction_4444a2d40ab810f2d9f244eccc158b52();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setConfigurationProduction()V");
        }
    }

    public void setConfigurationStaging() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setConfigurationStaging()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setConfigurationStaging()V");
            safedk_SABannerAd_setConfigurationStaging_7c4a93bc1f439a1ff4ce417675cc7362();
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setConfigurationStaging()V");
        }
    }

    public void setListener(SAInterface value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
            safedk_SABannerAd_setListener_1e0f95ef2bb54139309ce43e75e834f9(value);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setListener(Ltv/superawesome/sdk/publisher/SAInterface;)V");
        }
    }

    public void setParentalGate(boolean value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setParentalGate(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setParentalGate(Z)V");
            safedk_SABannerAd_setParentalGate_06bb528d2cfea579312a21f4476a0f2d(value);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setParentalGate(Z)V");
        }
    }

    public void setTestMode(boolean value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;->setTestMode(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd;->setTestMode(Z)V");
            safedk_SABannerAd_setTestMode_14fc7e5548d7cf569cbd522fd9190f6b(value);
            startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd;->setTestMode(Z)V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SABannerAd(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SABannerAd(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SABannerAd(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/sdk/publisher/SABannerAd;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.BANNER_BACKGROUND = Color.rgb(224, 224, 224);
        this.isParentalGateEnabled = false;
        this.isBumperPageEnabled = false;
        this.listener = new SAInterface() { // from class: tv.superawesome.sdk.publisher.SABannerAd.1
            @Override // tv.superawesome.sdk.publisher.SAInterface
            public void onEvent(int placementId, SAEvent event) {
            }
        };
        this.canPlay = true;
        this.firstPlay = true;
        this.isClosed = false;
        this.currentClickThreshold = 0L;
        if (!isInEditMode()) {
            this.session = new SASession(p1);
            this.loader = new SALoader(p1);
            this.events = new SAEvents();
            setColor(SADefaults.defaultBgColor());
            setParentalGate(SADefaults.defaultParentalGate());
            setBumperPage(SADefaults.defaultBumperPage());
            setConfiguration(SADefaults.defaultConfiguration());
            setTestMode(SADefaults.defaultTestMode());
            this.moatLimiting = SADefaults.defaultMoatLimitingState();
        }
    }

    public void safedk_SABannerAd_load_7a66f8d88f156ad6af0741a498de264e(final int p0) {
        try {
            AwesomeAds.init(((Activity) getContext()).getApplication(), false);
        } catch (Exception e) {
            Log.d("SuperAwesome", "Error initing AwesomeAds in SABannerAd " + e.getMessage());
        }
        this.canPlay = false;
        if (!this.firstPlay) {
            close();
        }
        this.isClosed = false;
        this.session.setVersion(SAVersion.getSDKVersion());
        this.session.setPos(SARTBPosition.ABOVE_THE_FOLD);
        this.session.setPlaybackMethod(SARTBPlaybackMethod.WITH_SOUND_ON_SCREEN);
        this.session.setInstl(SARTBInstl.NOT_FULLSCREEN);
        this.session.setSkip(SARTBSkip.NO_SKIP);
        this.session.setStartDelay(SARTBStartDelay.PRE_ROLL);
        try {
            this.session.setWidth(getWidth());
            this.session.setHeight(getHeight());
        } catch (Exception e2) {
        }
        this.session.prepareSession(new SASessionInterface() { // from class: tv.superawesome.sdk.publisher.SABannerAd.2
            @Override // tv.superawesome.lib.sasession.session.SASessionInterface
            public void didFindSessionReady() {
                SABannerAd.access$300(SABannerAd.this).loadAd(p0, SABannerAd.access$000(SABannerAd.this), new SALoaderInterface() { // from class: tv.superawesome.sdk.publisher.SABannerAd.2.1
                    @Override // tv.superawesome.lib.saadloader.SALoaderInterface
                    public void saDidLoadAd(SAResponse response) {
                        if (response.status != 200) {
                            if (SABannerAd.access$100(SABannerAd.this) != null) {
                                SABannerAd.access$100(SABannerAd.this).onEvent(p0, SAEvent.adFailedToLoad);
                                return;
                            } else {
                                Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been: adFailedToLoad");
                                return;
                            }
                        }
                        SABannerAd.access$202(SABannerAd.this, response.isValid());
                        SABannerAd.this.setAd(response.isValid() ? response.ads.get(0) : null);
                        if (SABannerAd.access$100(SABannerAd.this) != null) {
                            SABannerAd.access$100(SABannerAd.this).onEvent(p0, response.isValid() ? SAEvent.adLoaded : SAEvent.adEmpty);
                        } else {
                            Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been either adLoaded or adEmpty");
                        }
                    }
                });
            }
        });
    }

    public void safedk_SABannerAd_play_9972cf9305c9d6171a5715778afb1f58(final Context p0) {
        if (!this.moatLimiting && this.events != null) {
            this.events.disableMoatLimiting();
        }
        if (this.ad != null && this.ad.creative.format != SACreativeFormat.video && this.canPlay && !this.isClosed) {
            this.canPlay = false;
            this.firstPlay = false;
            this.webPlayer = new SAWebPlayer(p0);
            this.webPlayer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.webPlayer.setContentSize(this.ad.creative.details.width, this.ad.creative.details.height);
            this.webPlayer.setEventListener(new SAWebPlayer.Listener() { // from class: tv.superawesome.sdk.publisher.SABannerAd.3
                @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer.Listener
                public void saWebPlayerDidReceiveEvent(SAWebPlayer.Event event, final String destination) {
                    switch (AnonymousClass5.$SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[event.ordinal()]) {
                        case 1:
                            SABannerAd.access$400(SABannerAd.this).triggerImpressionEvent();
                            String moatString = SABannerAd.access$400(SABannerAd.this).startMoatTrackingForDisplay(SABannerAd.access$500(SABannerAd.this).getWebView());
                            String fullHTML = SABannerAd.access$600(SABannerAd.this).creative.details.media.html.replace("_MOAT_", moatString);
                            Log.d("SADefaults", "Full HTML is " + fullHTML);
                            SABannerAd.access$500(SABannerAd.this).loadHTML(SABannerAd.access$600(SABannerAd.this).creative.details.base, fullHTML);
                            break;
                        case 2:
                            SABannerAd.access$400(SABannerAd.this).checkViewableStatusForDisplay(SABannerAd.this, new SAViewableModule.Listener() { // from class: tv.superawesome.sdk.publisher.SABannerAd.3.1
                                @Override // tv.superawesome.lib.saevents.SAViewableModule.Listener
                                public void saDidFindViewOnScreen(boolean success) {
                                    if (success) {
                                        SABannerAd.access$400(SABannerAd.this).triggerViewableImpressionEvent();
                                    }
                                }
                            });
                            if (SABannerAd.access$100(SABannerAd.this) != null) {
                                SABannerAd.access$100(SABannerAd.this).onEvent(SABannerAd.access$600(SABannerAd.this).placementId, SAEvent.adShown);
                            } else {
                                Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been adShown");
                            }
                            break;
                        case 3:
                            float sf = SAUtils.getScaleFactor((Activity) p0);
                            SABannerAd.access$702(SABannerAd.this, new ImageButton(p0));
                            SABannerAd.access$700(SABannerAd.this).setImageBitmap(SAImageUtils.createPadlockBitmap());
                            SABannerAd.access$700(SABannerAd.this).setBackgroundColor(0);
                            SABannerAd.access$700(SABannerAd.this).setScaleType(ImageView.ScaleType.FIT_XY);
                            SABannerAd.access$700(SABannerAd.this).setPadding(0, 0, 0, 0);
                            SABannerAd.access$700(SABannerAd.this).setLayoutParams(new ViewGroup.LayoutParams((int) (83.0f * sf), (int) (31.0f * sf)));
                            try {
                                SABannerAd.access$700(SABannerAd.this).setVisibility(SABannerAd.access$600(SABannerAd.this).isPadlockVisible ? 0 : 8);
                            } catch (Exception e) {
                                SABannerAd.access$700(SABannerAd.this).setVisibility(8);
                            }
                            SABannerAd.access$700(SABannerAd.this).setOnClickListener(new View.OnClickListener() { // from class: tv.superawesome.sdk.publisher.SABannerAd.3.2
                                public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p1, Intent p2) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                                    if (p2 == null) {
                                        return;
                                    }
                                    BrandSafetyUtils.detectAdClick(p2, "tv.superawesome");
                                    SuperAwesomeCameraBridge.activityStartActivity(p1, p2);
                                }

                                @Override // android.view.View.OnClickListener
                                public void onClick(View v) {
                                    Intent browserIntent = new Intent("android.intent.action.VIEW", Uri.parse("https://ads.superawesome.tv/v2/safead"));
                                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(p0, browserIntent);
                                }
                            });
                            FrameLayout holder = SABannerAd.access$500(SABannerAd.this).getHolder();
                            ImageButton imageButtonAccess$700 = SABannerAd.access$700(SABannerAd.this);
                            if (imageButtonAccess$700 != null) {
                                holder.addView(imageButtonAccess$700);
                            }
                            SABannerAd.access$700(SABannerAd.this).setTranslationX(SABannerAd.access$500(SABannerAd.this).getWebView().getTranslationX());
                            SABannerAd.access$700(SABannerAd.this).setTranslationY(SABannerAd.access$500(SABannerAd.this).getWebView().getTranslationY());
                            break;
                        case 4:
                            if (SABannerAd.access$500(SABannerAd.this).getWebView() != null && SABannerAd.access$700(SABannerAd.this) != null) {
                                SABannerAd.access$700(SABannerAd.this).setTranslationX(SABannerAd.access$500(SABannerAd.this).getWebView().getTranslationX());
                                SABannerAd.access$700(SABannerAd.this).setTranslationY(SABannerAd.access$500(SABannerAd.this).getWebView().getTranslationY());
                                break;
                            }
                            break;
                        case 5:
                            if (SABannerAd.access$100(SABannerAd.this) != null) {
                                SABannerAd.access$100(SABannerAd.this).onEvent(SABannerAd.access$600(SABannerAd.this).placementId, SAEvent.adFailedToShow);
                            } else {
                                Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been adFailedToShow");
                            }
                            break;
                        case 6:
                            if (SABannerAd.access$100(SABannerAd.this) != null) {
                                SABannerAd.access$100(SABannerAd.this).onEvent(SABannerAd.access$600(SABannerAd.this).placementId, SAEvent.adFailedToLoad);
                            } else {
                                Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been adFailedToLoad");
                            }
                            break;
                        case 7:
                            if (destination != null) {
                                if (SABannerAd.access$800(SABannerAd.this)) {
                                    SAParentalGate.setListener(new SAParentalGate.Interface() { // from class: tv.superawesome.sdk.publisher.SABannerAd.3.3
                                        @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                        public void parentalGateOpen() {
                                            SABannerAd.access$400(SABannerAd.this).triggerPgOpenEvent();
                                        }

                                        @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                        public void parentalGateSuccess() {
                                            SABannerAd.access$400(SABannerAd.this).triggerPgSuccessEvent();
                                            SABannerAd.this.click(destination);
                                        }

                                        @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                        public void parentalGateFailure() {
                                            SABannerAd.access$400(SABannerAd.this).triggerPgFailEvent();
                                        }

                                        @Override // tv.superawesome.lib.saparentalgate.SAParentalGate.Interface
                                        public void parentalGateCancel() {
                                            SABannerAd.access$400(SABannerAd.this).triggerPgCloseEvent();
                                        }
                                    });
                                    SAParentalGate.show(p0);
                                } else {
                                    SABannerAd.this.click(destination);
                                }
                            }
                            break;
                    }
                }
            });
            SAWebPlayer sAWebPlayer = this.webPlayer;
            if (sAWebPlayer != null) {
                addView(sAWebPlayer);
            }
            this.webPlayer.setup();
            return;
        }
        if (this.listener != null) {
            this.listener.onEvent(0, SAEvent.adFailedToShow);
        } else {
            Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been adFailedToShow");
        }
    }

    /* JADX INFO: renamed from: tv.superawesome.sdk.publisher.SABannerAd$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SABannerAd$5;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SABannerAd$5;-><clinit>()V");
                safedk_SABannerAd$5_clinit_5475f274ab9f8d850068c426a8420cf1();
                startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SABannerAd$5;-><clinit>()V");
            }
        }

        static void safedk_SABannerAd$5_clinit_5475f274ab9f8d850068c426a8420cf1() {
            $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event = new int[SAWebPlayer.Event.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Prepared.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Loaded.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Started.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Layout.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Error.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Empty.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$SAWebPlayer$Event[SAWebPlayer.Event.Web_Click.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    public void safedk_SABannerAd_click_9b34451ef36a6efc408d86bfc5396a1f(final String p0) {
        if ((this.ad != null && this.ad.creative != null && this.ad.creative.bumper) || this.isBumperPageEnabled) {
            SABumperPage.setListener(new SABumperPage.Interface() { // from class: tv.superawesome.sdk.publisher.SABannerAd.4
                @Override // tv.superawesome.lib.sabumperpage.SABumperPage.Interface
                public void didEndBumper() {
                    SABannerAd.access$900(SABannerAd.this, p0);
                }
            });
            SABumperPage.play((Activity) getContext());
        } else {
            handleUrl(p0);
        }
    }

    private void safedk_SABannerAd_handleUrl_ab56ce6a865c34044ba997e501b1f68f(String p0) {
        if (this.ad != null && this.ad.creative != null) {
            Log.d("AwesomeAds-2", "Got here!");
            Long currentTime = Long.valueOf(System.currentTimeMillis() / 1000);
            Long diff = Long.valueOf(Math.abs(currentTime.longValue() - this.currentClickThreshold.longValue()));
            if (diff.longValue() < SADefaults.defaultClickThreshold().longValue()) {
                Log.d("AwesomeAds-2", "Current diff is " + diff);
                return;
            }
            this.currentClickThreshold = currentTime;
            Log.d("AwesomeAds-2", "Going to " + p0);
            if (this.listener != null) {
                this.listener.onEvent(this.ad.placementId, SAEvent.adClicked);
            } else {
                Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been adClicked");
            }
            if (this.ad != null && this.ad.creative != null && this.ad.creative.format != SACreativeFormat.rich && this.session != null && !p0.contains(this.session.getBaseUrl())) {
                this.events.triggerClickEvent();
            }
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), new Intent("android.intent.action.VIEW", Uri.parse(p0 + (this.ad.campaignType == SACampaignType.CPI ? "&referrer=" + this.ad.creative.referral.writeToReferralQuery() : ""))));
            } catch (Exception e) {
            }
        }
    }

    public void safedk_SABannerAd_close_66f04d4dd6c54612d592a488d231e535() {
        if (this.listener != null) {
            this.listener.onEvent(this.ad != null ? this.ad.placementId : 0, SAEvent.adClosed);
        } else {
            Log.w("AwesomeAds", "Banner Ad listener not implemented. Event would have been adClosed");
        }
        this.events.stopMoatTrackingForDisplay();
        setAd(null);
        if (this.webPlayer != null) {
            removeView(this.webPlayer);
        }
        if (this.padlock != null) {
            this.padlock.setVisibility(8);
        }
        this.isClosed = true;
    }

    public void safedk_SABannerAd_setAd_756038fae8b80c7dc8b214459e177ba7(SAAd p0) {
        this.ad = p0;
        this.events.setAd(getContext(), this.session, this.ad);
    }

    public boolean safedk_SABannerAd_hasAdAvailable_7cbea22fc06a4f666f91c9d6ffe8f6fc() {
        return this.ad != null;
    }

    public SAAd safedk_SABannerAd_getAd_a890dbfba3bc89b56fb88e0fb1178486() {
        return this.ad;
    }

    public boolean safedk_SABannerAd_isClosed_525059bf52534592133582a393f64879() {
        return this.isClosed;
    }

    public void safedk_SABannerAd_setListener_1e0f95ef2bb54139309ce43e75e834f9(SAInterface p0) {
        if (p0 == null) {
            p0 = this.listener;
        }
        this.listener = p0;
    }

    public void safedk_SABannerAd_enableParentalGate_a65eaa065da1ef029242238ae0b0330b() {
        setParentalGate(true);
    }

    public void safedk_SABannerAd_disableParentalGate_a0246560a4a2e1d5bc85baf0ecb4acdb() {
        setParentalGate(false);
    }

    public void safedk_SABannerAd_enableBumperPage_092d3339cdd2ef77b1fd568cdd750bc1() {
        setBumperPage(true);
    }

    public void safedk_SABannerAd_disableBumperPage_1b8d43a98d4a9a9892a348091d8329db() {
        setBumperPage(false);
    }

    public void safedk_SABannerAd_enableTestMode_3e687e4e4d498ef6b4ced54c479a4b24() {
        setTestMode(true);
    }

    public void safedk_SABannerAd_disableTestMode_3690e135f791f38470022cac586d1e72() {
        setTestMode(false);
    }

    public void safedk_SABannerAd_setConfigurationProduction_4444a2d40ab810f2d9f244eccc158b52() {
        setConfiguration(SAConfiguration.PRODUCTION);
    }

    public void safedk_SABannerAd_setConfigurationStaging_7c4a93bc1f439a1ff4ce417675cc7362() {
        setConfiguration(SAConfiguration.STAGING);
    }

    public void safedk_SABannerAd_setColorTransparent_0c314f085eb644e460dd4c3e2b301e47() {
        setColor(true);
    }

    public void safedk_SABannerAd_setColorGray_d11437c15eb9cc573d79a9e7ba0e8048() {
        setColor(false);
    }

    public void safedk_SABannerAd_setParentalGate_06bb528d2cfea579312a21f4476a0f2d(boolean p0) {
        this.isParentalGateEnabled = p0;
    }

    public void safedk_SABannerAd_setBumperPage_22bf9af93714da80ce93a30f2a437288(boolean p0) {
        this.isBumperPageEnabled = p0;
    }

    public void safedk_SABannerAd_setTestMode_14fc7e5548d7cf569cbd522fd9190f6b(boolean p0) {
        this.session.setTestMode(p0);
    }

    public void safedk_SABannerAd_setConfiguration_ab77b0b8e6a66de2a1c59a2a112aabe9(SAConfiguration p0) {
        this.session.setConfiguration(p0);
    }

    public void safedk_SABannerAd_setColor_71922809ea5a0d70810e66315666ae34(boolean p0) {
        if (p0) {
            setBackgroundColor(0);
        } else {
            setBackgroundColor(this.BANNER_BACKGROUND);
        }
    }

    public void safedk_SABannerAd_disableMoatLimiting_5aa36e2d369db777722e686c8efb05bc() {
        this.moatLimiting = false;
    }
}
