package com.smaato.soma.nativead;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.MediaView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.moat.analytics.mobile.sma.MoatFactory;
import com.moat.analytics.mobile.sma.NativeDisplayTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.AdDimension;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdListenerInterface;
import com.smaato.soma.AdSettings;
import com.smaato.soma.AdType;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.SOMA;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.DefaultFactory;
import com.smaato.soma.internal.nativead.BannerNativeAd;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.internal.utilities.GetRequestTask;
import com.smaato.soma.mediation.CSMAdFormat;
import com.smaato.soma.mediation.MediationEventNative;
import com.smaato.soma.mediation.Views;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class NativeAd implements AdListenerInterface {
    static String LEFT;
    static String RIGHT;
    private AdDownloaderInterface adDownloaderInterface;
    private Button clickToActionButton;
    HorizontalScrollView horizontalScrollView;
    private ImageView iconImageView;
    private AdDownloaderInterface mAdDownloader;
    private Context mContext;
    private ImageView mainImageView;
    private RelativeLayout mainLayout;
    private MediaView mediaView;

    @Deprecated
    private WeakReference<MediationEventNative> mediationEventNativeWeakReference;
    private StringBuffer nSupport;
    private NativeAdTypeListener nativeAdTypeListener;
    private WeakReference<NativeAd> nativeAdWeakReference;
    private AdListenerInterface publisherAdListener;
    private RatingBar ratingBarView;
    private ReceivedBannerInterface receivedBannerInterface;
    private AtomicInteger seq;
    private TextView sponsoredLayout;
    private TextView textView;
    private TextView titleView;
    private NativeDisplayTracker tracker;
    private AtomicInteger runningDownloadTasks = new AtomicInteger(0);
    private UserSettings mUserSettings = new UserSettings();
    private AdSettings mAdSettings = new AdSettings();
    private boolean isBeaconFired = false;
    private boolean isClickImpFired = false;
    private int widthWithoutDensity = 70;
    private int heightWithoutDensity = 70;
    private int titleTextSize = 20;
    private int descTextSize = 15;
    private int btn_textSize = 15;
    private int numStars = 5;
    private ArrayList<ImageView> layouts = null;
    private BannerNativeAd banner = null;
    private NativeType nativeType = NativeType.ALL;
    private final String TAG = "NATIVE";
    private boolean showSponsoredText = true;

    /* JADX INFO: loaded from: classes2.dex */
    public interface NativeAdListener {
        void onAdResponse(BannerNativeAd bannerNativeAd);

        void onError(ErrorCode errorCode, String str);
    }

    public interface NativeAdTypeListener {
        void onAdResponse(ViewGroup viewGroup);

        void onError(ErrorCode errorCode, String str);
    }

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/nativead/NativeAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd;-><clinit>()V");
            safedk_NativeAd_clinit_b84232a30d269757d642ffdece05d88d();
            startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd;-><clinit>()V");
        }
    }

    public static int safedk_MediaView_getId_b59b92b561fd9e9236253a84ae41ae9a(MediaView p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/MediaView;->getId()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->getId()I");
        int id = p0.getId();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->getId()I");
        return id;
    }

    public static void safedk_MediaView_removeAllViews_9baa2de01faa5582bcfcad36dcf6052b(MediaView p0) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/MediaView;->removeAllViews()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->removeAllViews()V");
            p0.removeAllViews();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->removeAllViews()V");
        }
    }

    public static void safedk_MediaView_setId_9ce3de00f52fc26e4ea097577e889614(MediaView p0, int p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/MediaView;->setId(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setId(I)V");
            p0.setId(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setId(I)V");
        }
    }

    public static void safedk_MediaView_setNativeAd_b65722a288dbee31b83ffc8cce90be75(MediaView p0, com.facebook.ads.NativeAd p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/MediaView;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
            p0.setNativeAd(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        }
    }

    public static void safedk_MediaView_setVisibility_b237907b1796a2327dfdfe92a5cb5e17(MediaView p0, int p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/MediaView;->setVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setVisibility(I)V");
            p0.setVisibility(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setVisibility(I)V");
        }
    }

    public static NativeDisplayTracker safedk_MoatFactory_createNativeDisplayTracker_6aceb803b07036a5316c348edaa11b25(MoatFactory p0, View p1, Map p2) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatFactory;->createNativeDisplayTracker(Landroid/view/View;Ljava/util/Map;)Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatFactory;->createNativeDisplayTracker(Landroid/view/View;Ljava/util/Map;)Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;");
        NativeDisplayTracker nativeDisplayTrackerCreateNativeDisplayTracker = p0.createNativeDisplayTracker(p1, p2);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatFactory;->createNativeDisplayTracker(Landroid/view/View;Ljava/util/Map;)Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;");
        return nativeDisplayTrackerCreateNativeDisplayTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
        return moatFactoryCreate;
    }

    public static void safedk_NativeAd_registerViewForInteraction_77bcc5a5cf1a4b6991b572dfcfb6fbc9(com.facebook.ads.NativeAd p0, View p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
            p0.registerViewForInteraction(p1);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
        }
    }

    public static void safedk_NativeDisplayTracker_reportUserInteractionEvent_7aebe5d6f2cb009820ac851bfd10fdec(NativeDisplayTracker p0, NativeDisplayTracker.MoatUserInteractionType p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;)V");
            p0.reportUserInteractionEvent(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;)V");
        }
    }

    public static void safedk_NativeDisplayTracker_startTracking_278724114177f26d775fe77d2995532e(NativeDisplayTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->startTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->startTracking()V");
            p0.startTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->startTracking()V");
        }
    }

    public static void safedk_NativeDisplayTracker_stopTracking_779fa6a282304b56a3bf639e6b1402ac(NativeDisplayTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker;->stopTracking()V");
        }
    }

    public TextView getTitleView() {
        return this.titleView;
    }

    public boolean isBeaconFired() {
        return this.isBeaconFired;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBeaconFired(boolean beaconFired) {
        this.isBeaconFired = beaconFired;
    }

    public boolean isClickImpFired() {
        return this.isClickImpFired;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClickImpFired(boolean clickImpFired) {
        this.isClickImpFired = clickImpFired;
    }

    public void setSOMAEndPoint(String somaEndPoint) {
        if (somaEndPoint != null) {
            RequestsBuilder.getInstance().setSecureSomaEndPoint(somaEndPoint);
        }
    }

    public ArrayList<ImageView> getCarouselImages() {
        return this.layouts;
    }

    @Deprecated
    private WeakReference<MediationEventNative> getMediationEventNative() {
        return this.mediationEventNativeWeakReference;
    }

    @Deprecated
    public void setMediationEventNative(WeakReference<MediationEventNative> mediationEventNativeWeakReference) {
        this.mediationEventNativeWeakReference = mediationEventNativeWeakReference;
    }

    static void safedk_NativeAd_clinit_b84232a30d269757d642ffdece05d88d() {
        RIGHT = TtmlNode.RIGHT;
        LEFT = TtmlNode.LEFT;
    }

    public void registerViewForInteraction(final View view) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (view != null && view != null && (view instanceof ViewGroup) && (view instanceof RelativeLayout)) {
                    NativeAd.this.insertSponsoredView((RelativeLayout) view);
                    return null;
                }
                return null;
            }
        }.execute();
    }

    public void unRegisterView(View view) {
    }

    public void fireViewedImpression(final View view) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (NativeAd.this.checkRenderedView(view)) {
                    NativeAd.this.trackImpression();
                    NativeAd.this.setBeaconFired(true);
                }
                Debugger.showLog(new LogMessage("NATIVE", "fireViewedImpression called from Smaato SDK", 1, DebugCategory.DEBUG));
                return null;
            }
        }.execute();
    }

    public void recordClickImpression(View view) {
        setClickImpFired(true);
        Debugger.showLog(new LogMessage("NATIVE", "recordClickImpression called from Smaato SDK", 1, DebugCategory.DEBUG));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkRenderedView(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0) {
                    if (!(view instanceof ViewGroup) && (view.getParent() instanceof View)) {
                    }
                    return true;
                }
            } catch (Exception e) {
                Debugger.showLog(new LogMessage("NATIVE", "Exception in Visibility checks", 1, DebugCategory.DEBUG));
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class NativeType {
        private static final /* synthetic */ NativeType[] $VALUES = null;
        public static final NativeType ALL = null;
        public static final NativeType APP_WALL = null;
        public static final NativeType CAROUSEL = null;
        public static final NativeType CHAT_LIST = null;
        public static final NativeType CONTENT_STREAM = null;
        public static final NativeType CONTENT_WALL = null;
        public static final NativeType NEWS_FEED = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/nativead/NativeAd$NativeType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd$NativeType;-><clinit>()V");
            safedk_NativeAd$NativeType_clinit_3f5ce63c621c693d09425149c71d8e37();
            startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd$NativeType;-><clinit>()V");
        }

        private NativeType(String str, int i) {
            super(str, i);
        }

        public static NativeType valueOf(String name) {
            return (NativeType) Enum.valueOf(NativeType.class, name);
        }

        public static NativeType[] values() {
            return (NativeType[]) $VALUES.clone();
        }

        static void safedk_NativeAd$NativeType_clinit_3f5ce63c621c693d09425149c71d8e37() {
            APP_WALL = new NativeType("APP_WALL", 0);
            CONTENT_WALL = new NativeType("CONTENT_WALL", 1);
            NEWS_FEED = new NativeType("NEWS_FEED", 2);
            CHAT_LIST = new NativeType("CHAT_LIST", 3);
            CAROUSEL = new NativeType("CAROUSEL", 4);
            CONTENT_STREAM = new NativeType("CONTENT_STREAM", 5);
            ALL = new NativeType(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 6);
            $VALUES = new NativeType[]{APP_WALL, CONTENT_WALL, NEWS_FEED, CHAT_LIST, CAROUSEL, CONTENT_STREAM, ALL};
        }
    }

    public void setNativeType(NativeType nativeType) {
        this.nativeType = nativeType;
    }

    public RelativeLayout getMainLayout() {
        return this.mainLayout;
    }

    public NativeAd() {
    }

    public NativeAd(final Context context) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                NativeAd.this.nativeAdWeakReference = new WeakReference(NativeAd.this);
                NativeAd.this.mAdDownloader = DefaultFactory.getDefaultFactory().createAdDownloader(context, null);
                NativeAd.this.mAdDownloader.setNativeAdWeakReference(NativeAd.this.nativeAdWeakReference);
                NativeAd.this.mAdSettings.setAdType(AdType.NATIVE);
                NativeAd.this.mAdSettings.setAdDimension(AdDimension.NOT_SET);
                NativeAd.this.mAdDownloader.setAdSettings(NativeAd.this.mAdSettings);
                NativeAd.this.mAdDownloader.setUserSettings(NativeAd.this.mUserSettings);
                NativeAd.this.mAdDownloader.addAdListener(NativeAd.this);
                NativeAd.this.mContext = context;
                NativeAd.this.sponsoredLayout = new TextView(context);
                NativeAd.this.sponsoredLayout.setText("Sponsored");
                NativeAd.this.sponsoredLayout.setTextSize(10.0f);
                NativeAd.this.sponsoredLayout.setBackgroundColor(-7829368);
                NativeAd.this.sponsoredLayout.setTextColor(-16777216);
                NativeAd.this.sponsoredLayout.getBackground().setAlpha(125);
                if (RequestsBuilder.getInstance().getUserAgent() == null) {
                    WebView webView = new WebView(context);
                    String userAgent = webView.getSettings().getUserAgentString();
                    RequestsBuilder.getInstance().setUserAgent(userAgent);
                    webView.destroy();
                }
                return null;
            }
        }.execute();
    }

    public void asyncLoadNewBanner() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.4
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (NativeAd.this.nSupport == null) {
                    NativeAd.this.nSupport = new StringBuffer();
                    if (NativeAd.this.iconImageView != null) {
                        NativeAd.this.nSupport.append("icon,");
                    }
                    if (NativeAd.this.mainImageView != null) {
                        NativeAd.this.nSupport.append("image,");
                    }
                    if (NativeAd.this.titleView != null) {
                        NativeAd.this.nSupport.append("title,");
                    }
                    if (NativeAd.this.textView != null) {
                        NativeAd.this.nSupport.append("txt,");
                    }
                    if (NativeAd.this.nSupport.length() > 0) {
                        NativeAd.this.getAdSettings().setNativeSupport(NativeAd.this.nSupport.toString().substring(0, NativeAd.this.nSupport.length() - 1));
                    }
                }
                NativeAd.this.mAdDownloader.asyncLoadNewBanner();
                DeviceDataCollector.getInstance().doGoogleAdvertisingId();
                return null;
            }
        }.execute();
    }

    /* JADX INFO: renamed from: com.smaato.soma.nativead.NativeAd$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass5 extends CrashReportTemplate<Void> {
        final /* synthetic */ MediationNativeAdListener val$mediationNativeAdListener;

        AnonymousClass5(MediationNativeAdListener mediationNativeAdListener) {
            this.val$mediationNativeAdListener = mediationNativeAdListener;
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            if (this.val$mediationNativeAdListener == null) {
                Debugger.showLog(new LogMessage("NATIVE", "NativeAdListener cannot be null !", 1, DebugCategory.ERROR));
            }
            NativeAd.this.getAdSettings().setNativeSupport("icon,image,title,txt");
            NativeAd.this.mAdDownloader.addAdListener(new AdListenerInterface() { // from class: com.smaato.soma.nativead.NativeAd.5.1
                @Override // com.smaato.soma.AdListenerInterface
                public void onReceiveAd(AdDownloaderInterface sender, final ReceivedBannerInterface receivedBanner) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.5.1.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            if (receivedBanner.getErrorCode() == ErrorCode.NO_ERROR) {
                                AnonymousClass5.this.val$mediationNativeAdListener.onAdLoaded(receivedBanner.getNativeAd());
                                NativeAd.this.banner = receivedBanner.getNativeAd();
                                return null;
                            }
                            AnonymousClass5.this.val$mediationNativeAdListener.onError(receivedBanner.getErrorCode(), receivedBanner.getErrorMessage());
                            return null;
                        }
                    }.execute();
                }
            });
            NativeAd.this.mAdDownloader.asyncLoadNewBanner();
            return null;
        }
    }

    public void loadMediationNativeAd(MediationNativeAdListener mediationNativeAdListener) {
        new AnonymousClass5(mediationNativeAdListener).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildNativeSupportParam(boolean isIconImageStrict, boolean isMainImageStrict, boolean isTitleStrict, boolean isTextStrict) {
        if (this.nSupport == null) {
            this.nSupport = new StringBuffer();
        } else {
            this.nSupport.setLength(0);
        }
        if (isIconImageStrict) {
            this.nSupport.append("icon,");
        }
        if (isMainImageStrict) {
            this.nSupport.append("image,");
        }
        if (isTitleStrict) {
            this.nSupport.append("title,");
        }
        if (isTextStrict) {
            this.nSupport.append("txt,");
        }
        getAdSettings().setNativeSupport(this.nSupport.toString().substring(0, this.nSupport.length() - 1));
    }

    /* JADX INFO: renamed from: com.smaato.soma.nativead.NativeAd$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass6 extends CrashReportTemplate<Void> {
        final /* synthetic */ boolean val$isIconImageStrict;
        final /* synthetic */ boolean val$isMainImageStrict;
        final /* synthetic */ boolean val$isTextStrict;
        final /* synthetic */ boolean val$isTitleStrict;
        final /* synthetic */ NativeAdListener val$nativeAdListener;

        AnonymousClass6(NativeAdListener nativeAdListener, boolean z, boolean z2, boolean z3, boolean z4) {
            this.val$nativeAdListener = nativeAdListener;
            this.val$isIconImageStrict = z;
            this.val$isMainImageStrict = z2;
            this.val$isTitleStrict = z3;
            this.val$isTextStrict = z4;
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            if (this.val$nativeAdListener == null) {
                Debugger.showLog(new LogMessage("NATIVE", "NativeAdListener cannot be null !", 1, DebugCategory.ERROR));
            }
            NativeAd.this.buildNativeSupportParam(this.val$isIconImageStrict, this.val$isMainImageStrict, this.val$isTitleStrict, this.val$isTextStrict);
            NativeAd.this.mAdDownloader.addAdListener(new AdListenerInterface() { // from class: com.smaato.soma.nativead.NativeAd.6.1
                @Override // com.smaato.soma.AdListenerInterface
                public void onReceiveAd(AdDownloaderInterface sender, final ReceivedBannerInterface receivedBanner) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.6.1.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            if (receivedBanner.getErrorCode() == ErrorCode.NO_ERROR) {
                                AnonymousClass6.this.val$nativeAdListener.onAdResponse(receivedBanner.getNativeAd());
                                return null;
                            }
                            AnonymousClass6.this.val$nativeAdListener.onError(receivedBanner.getErrorCode(), receivedBanner.getErrorMessage());
                            return null;
                        }
                    }.execute();
                }
            });
            NativeAd.this.mAdDownloader.asyncLoadNewBanner();
            return null;
        }
    }

    public void asyncLoadPlainNativeAd(boolean isIconImageStrict, boolean isMainImageStrict, boolean isTitleStrict, boolean isTextStrict, NativeAdListener nativeAdListener) {
        new AnonymousClass6(nativeAdListener, isIconImageStrict, isMainImageStrict, isTitleStrict, isTextStrict).execute();
    }

    public void asyncLoadNativeType(final NativeType nativeType, final NativeAdTypeListener nativeAdTypeListener) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.7
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (nativeAdTypeListener == null || nativeType == null || NativeAd.this.mainLayout == null || nativeType.equals(NativeType.ALL)) {
                    Debugger.showLog(new LogMessage("NATIVE", "Check config set for NativeAdListener, NativeType, NativeLayoutContainer", 1, DebugCategory.ERROR));
                } else {
                    NativeAd.this.setNativeType(nativeType);
                    NativeAd.this.setNativeAdTypeListener(nativeAdTypeListener);
                    NativeAd.this.seq = new AtomicInteger(250);
                    NativeAd.this.buildFlagsAndSupportParam(nativeType);
                    NativeAd.this.mAdDownloader.asyncLoadNewBanner();
                    DeviceDataCollector.getInstance().doGoogleAdvertisingId();
                }
                return null;
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildFlagsAndSupportParam(NativeType nativeType) {
        boolean isIconImageStrict = false;
        boolean isMainImageStrict = false;
        boolean isTitleStrict = false;
        boolean isTextStrict = false;
        switch (AnonymousClass12.$SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[nativeType.ordinal()]) {
            case 1:
                isTitleStrict = true;
                isIconImageStrict = true;
                isTextStrict = false;
                isMainImageStrict = false;
                break;
            case 2:
                isTextStrict = true;
                isTitleStrict = true;
                isIconImageStrict = true;
                isMainImageStrict = false;
                break;
            case 3:
                isTitleStrict = true;
                isMainImageStrict = true;
                isIconImageStrict = false;
                isTextStrict = false;
                break;
            case 4:
                isMainImageStrict = true;
                isTextStrict = false;
                isTitleStrict = false;
                isIconImageStrict = false;
                break;
            case 5:
                isTextStrict = true;
                isTitleStrict = true;
                isIconImageStrict = true;
                isMainImageStrict = true;
                break;
            case 6:
                isTextStrict = true;
                isTitleStrict = true;
                isIconImageStrict = true;
                isMainImageStrict = true;
                break;
            default:
                Debugger.showLog(new LogMessage("NATIVE", "Sent NativeAdType is not recognized!", 1, DebugCategory.ERROR));
                break;
        }
        buildNativeSupportParam(isIconImageStrict, isMainImageStrict, isTitleStrict, isTextStrict);
    }

    /* JADX INFO: renamed from: com.smaato.soma.nativead.NativeAd$12, reason: invalid class name */
    static /* synthetic */ class AnonymousClass12 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/nativead/NativeAd$12;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/nativead/NativeAd$12;-><clinit>()V");
                safedk_NativeAd$12_clinit_49b4b96066fe13b3aad629190929962d();
                startTimeStats.stopMeasure("Lcom/smaato/soma/nativead/NativeAd$12;-><clinit>()V");
            }
        }

        static void safedk_NativeAd$12_clinit_49b4b96066fe13b3aad629190929962d() {
            $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType = new int[NativeType.values().length];
            try {
                $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[NativeType.APP_WALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[NativeType.CHAT_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[NativeType.NEWS_FEED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[NativeType.CONTENT_WALL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[NativeType.CONTENT_STREAM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[NativeType.CAROUSEL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private void createNativeLayout(NativeType nativeType, BannerNativeAd bannerNativeAd, RelativeLayout relativeLayout) {
        try {
            switch (AnonymousClass12.$SwitchMap$com$smaato$soma$nativead$NativeAd$NativeType[nativeType.ordinal()]) {
                case 1:
                    createDynamicNativeLayout(nativeType, bannerNativeAd, relativeLayout);
                    break;
                case 2:
                    createDynamicNativeLayout(nativeType, bannerNativeAd, relativeLayout);
                    break;
                case 3:
                    createDynamicNativeLayout(nativeType, bannerNativeAd, relativeLayout);
                    break;
                case 4:
                    createAndAddMainImageView(bannerNativeAd, relativeLayout);
                    break;
                case 5:
                    createDynamicNativeLayout(nativeType, bannerNativeAd, relativeLayout);
                    break;
                case 6:
                    createDynamicNativeLayout(nativeType, bannerNativeAd, relativeLayout);
                    break;
                default:
                    Debugger.showLog(new LogMessage("NATIVE", "Sent NativeAdType is not recognized!", 1, DebugCategory.ERROR));
                    break;
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage("NATIVE", "Problem in creating Dynamic createNativeLayout()", 1, DebugCategory.ERROR));
        }
    }

    private void createAndAddMainImageView(BannerNativeAd bannerNativeAd, RelativeLayout relativeLayout) {
        this.mainImageView = new ImageView(this.mContext);
        if (bannerNativeAd.getMainImageUrl() != null) {
            SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadImageTask(this.mainImageView), bannerNativeAd.getMainImageUrl());
            this.mainImageView.setOnClickListener(new CommonOnClickListener(bannerNativeAd.getClickToActionUrl()));
            setMainImageView(this.mainImageView);
            ImageView imageView = this.mainImageView;
            if (imageView != null) {
                relativeLayout.addView(imageView);
            }
        }
        if (isFBNative(bannerNativeAd) && getMainLayout() != null) {
            safedk_NativeAd_registerViewForInteraction_77bcc5a5cf1a4b6991b572dfcfb6fbc9(bannerNativeAd.getFBNativeAd(), getMainLayout());
        }
    }

    private void createDynamicNativeLayout(NativeType nativeType, BannerNativeAd bannerNativeAd, RelativeLayout relativeLayout) {
        View view;
        View view2;
        boolean generationSucces = false;
        float density = this.mContext.getResources().getDisplayMetrics().density;
        int image_width = (int) (this.widthWithoutDensity * density);
        int image_height = (int) (this.heightWithoutDensity * density);
        if (nativeType.equals(NativeType.CAROUSEL) || nativeType.equals(NativeType.APP_WALL) || nativeType.equals(NativeType.CONTENT_STREAM) || nativeType.equals(NativeType.CHAT_LIST)) {
            createIconImage(nativeType, bannerNativeAd, relativeLayout, image_width, image_height);
        }
        if (isFBNative(bannerNativeAd) && getMainLayout() != null && (nativeType.equals(NativeType.NEWS_FEED) || nativeType.equals(NativeType.CONTENT_STREAM))) {
            createMainImage(nativeType, bannerNativeAd, relativeLayout, image_width, image_height, true);
            generationSucces = generateMediaView(bannerNativeAd);
        } else if (nativeType.equals(NativeType.NEWS_FEED) || nativeType.equals(NativeType.CONTENT_STREAM)) {
            createMainImage(nativeType, bannerNativeAd, relativeLayout, image_width, image_height, false);
        }
        RelativeLayout carousel_container = null;
        if (nativeType.equals(NativeType.CAROUSEL)) {
            carousel_container = new RelativeLayout(this.mContext);
            RelativeLayout.LayoutParams carousel_params = new RelativeLayout.LayoutParams(-1, -2);
            carousel_params.addRule(9);
            if (this.iconImageView != null && this.iconImageView.getId() > 0) {
                carousel_params.addRule(3, this.iconImageView.getId());
            }
            carousel_container.setLayoutParams(carousel_params);
            carousel_container.setId(this.seq.incrementAndGet());
            if (isFBNative(bannerNativeAd) && getMainLayout() != null) {
                createMainImage(nativeType, bannerNativeAd, relativeLayout, image_width, image_height, true);
                generationSucces = generateMediaView(bannerNativeAd);
            } else {
                createCarouselImages(bannerNativeAd, carousel_container);
            }
            if (carousel_container != null) {
                relativeLayout.addView(carousel_container);
            }
        }
        RelativeLayout middle_relative_container = new RelativeLayout(this.mContext);
        RelativeLayout.LayoutParams rlp = new RelativeLayout.LayoutParams(-1, -2);
        if ((nativeType.equals(NativeType.CAROUSEL) || nativeType.equals(NativeType.APP_WALL) || nativeType.equals(NativeType.CONTENT_STREAM) || nativeType.equals(NativeType.CHAT_LIST)) && this.iconImageView != null) {
            rlp.addRule(1, this.iconImageView.getId());
        } else if (nativeType.equals(NativeType.NEWS_FEED) && this.mainImageView != null) {
            rlp.addRule(1, this.mainImageView.getId());
        }
        middle_relative_container.setLayoutParams(rlp);
        createTitleView(nativeType, bannerNativeAd);
        if (this.titleView != null && (view2 = this.titleView) != null) {
            middle_relative_container.addView(view2);
        }
        if (nativeType.equals(NativeType.CAROUSEL) || nativeType.equals(NativeType.APP_WALL) || nativeType.equals(NativeType.NEWS_FEED) || nativeType.equals(NativeType.CONTENT_STREAM)) {
            createRatingBar(nativeType, bannerNativeAd);
            if (this.ratingBarView != null && (view = this.ratingBarView) != null) {
                middle_relative_container.addView(view);
            }
        } else if (nativeType.equals(NativeType.CHAT_LIST)) {
            createDescriptionText(nativeType, bannerNativeAd);
            View view3 = this.textView;
            if (view3 != null) {
                middle_relative_container.addView(view3);
            }
        }
        if (middle_relative_container != null) {
            relativeLayout.addView(middle_relative_container);
        }
        if (nativeType.equals(NativeType.APP_WALL) || nativeType.equals(NativeType.NEWS_FEED)) {
            createClickToActionButton(nativeType, bannerNativeAd, relativeLayout, null);
        } else if (nativeType.equals(NativeType.CONTENT_STREAM) || nativeType.equals(NativeType.CAROUSEL)) {
            RelativeLayout bottom_Layout = new RelativeLayout(this.mContext);
            RelativeLayout.LayoutParams bottom_Params = new RelativeLayout.LayoutParams(-1, -2);
            bottom_Params.addRule(12);
            if (nativeType.equals(NativeType.CONTENT_STREAM)) {
                if (this.mainImageView != null && this.mainImageView.getId() > 0) {
                    bottom_Params.addRule(3, this.mainImageView.getId());
                }
            } else if (nativeType.equals(NativeType.CAROUSEL)) {
                if (carousel_container != null && carousel_container.getId() > 0) {
                    bottom_Params.addRule(3, carousel_container.getId());
                } else if (this.iconImageView != null && this.iconImageView.getId() > 0) {
                    bottom_Params.addRule(3, this.iconImageView.getId());
                }
            }
            bottom_Layout.setLayoutParams(bottom_Params);
            if (nativeType.equals(NativeType.CONTENT_STREAM)) {
                createClickToActionButton(nativeType, bannerNativeAd, relativeLayout, bottom_Layout);
            }
            createDescriptionText(nativeType, bannerNativeAd);
            View view4 = this.textView;
            if (view4 != null) {
                bottom_Layout.addView(view4);
            }
            if (generationSucces && this.mediaView != null && bottom_Layout != null && bottom_Layout.getLayoutParams() != null) {
                RelativeLayout.LayoutParams p = (RelativeLayout.LayoutParams) bottom_Layout.getLayoutParams();
                p.addRule(3, safedk_MediaView_getId_b59b92b561fd9e9236253a84ae41ae9a(this.mediaView));
                bottom_Layout.setLayoutParams(p);
            }
            if (bottom_Layout != null) {
                relativeLayout.addView(bottom_Layout);
            }
        }
        relativeLayout.setOnClickListener(new CommonOnClickListener(bannerNativeAd.getClickToActionUrl()));
    }

    private void createCarouselImages(BannerNativeAd bannerNativeAd, RelativeLayout carousel_container) {
        int viewWidth;
        ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay();
        Point size = new Point();
        ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getSize(size);
        int mWidth = size.x;
        this.horizontalScrollView = new HorizontalScrollView(this.mContext);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.horizontalScrollView.setLayoutParams(layoutParams);
        this.horizontalScrollView.setHorizontalScrollBarEnabled(false);
        this.horizontalScrollView.setVerticalScrollBarEnabled(false);
        CarouselGestureDetector carouselGestureDetector = new CarouselGestureDetector();
        if (bannerNativeAd.getClickToActionUrl() != null) {
            carouselGestureDetector.setClickURL(bannerNativeAd.getClickToActionUrl());
        }
        final GestureDetector gestureDetector = new GestureDetector(this.mContext, carouselGestureDetector);
        this.layouts = new ArrayList<>();
        Vector<String> carouselImagesURLs = bannerNativeAd.getCarouselImagesURLs();
        LinearLayout images_container = new LinearLayout(this.mContext);
        LinearLayout.LayoutParams linear_params = new LinearLayout.LayoutParams(-1, -2);
        images_container.setLayoutParams(linear_params);
        images_container.setOrientation(0);
        if (carouselImagesURLs != null && carouselImagesURLs.size() > 0) {
            if (carouselImagesURLs.size() > 1) {
                viewWidth = (int) (((double) mWidth) * 0.9d);
            } else {
                viewWidth = mWidth;
            }
            LinearLayout.LayoutParams images_params = new LinearLayout.LayoutParams(viewWidth, -2);
            for (String url : carouselImagesURLs) {
                ImageView singleCarouselView = new ImageView(this.mContext);
                if (url != null) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadImageTask(singleCarouselView), url);
                }
                singleCarouselView.setLayoutParams(images_params);
                singleCarouselView.setAdjustViewBounds(true);
                singleCarouselView.setCropToPadding(false);
                this.layouts.add(singleCarouselView);
                if (singleCarouselView != null) {
                    images_container.addView(singleCarouselView);
                }
            }
        }
        HorizontalScrollView horizontalScrollView = this.horizontalScrollView;
        if (images_container != null) {
            horizontalScrollView.addView(images_container);
        }
        this.horizontalScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.smaato.soma.nativead.NativeAd.8
            public static NativeDisplayTracker.MoatUserInteractionType safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_TOUCH_2db17f359b8b946b5c5c0ad4146cba79() {
                Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                    return (NativeDisplayTracker.MoatUserInteractionType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType = NativeDisplayTracker.MoatUserInteractionType.TOUCH;
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                return moatUserInteractionType;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (!gestureDetector.onTouchEvent(event)) {
                    return false;
                }
                NativeAd.this.reportMoatInteractionEvent(safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_TOUCH_2db17f359b8b946b5c5c0ad4146cba79());
                return true;
            }
        });
        carousel_container.setOnClickListener(new CommonOnClickListener(bannerNativeAd.getClickToActionUrl()));
        HorizontalScrollView horizontalScrollView2 = this.horizontalScrollView;
        if (horizontalScrollView2 != null) {
            carousel_container.addView(horizontalScrollView2);
        }
    }

    private void createMainImage(NativeType nativeType, BannerNativeAd bannerNativeAd, RelativeLayout relativeLayout, int image_width, int image_height, boolean isFB_CSM) {
        this.mainImageView = new ImageView(this.mContext);
        this.mainImageView.setAdjustViewBounds(true);
        this.mainImageView.setCropToPadding(false);
        if (bannerNativeAd.getMainImageUrl() != null) {
            SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadImageTask(this.mainImageView), bannerNativeAd.getMainImageUrl());
        }
        RelativeLayout.LayoutParams params = null;
        if (nativeType.equals(NativeType.NEWS_FEED)) {
            params = new RelativeLayout.LayoutParams(image_width, image_height);
            params.addRule(10);
            params.addRule(9);
        } else if (nativeType.equals(NativeType.CONTENT_STREAM) || (isFB_CSM && nativeType.equals(NativeType.CAROUSEL))) {
            params = new RelativeLayout.LayoutParams(-1, -2);
            params.addRule(9);
            if (this.iconImageView != null && this.iconImageView.getId() > 0) {
                params.addRule(3, this.iconImageView.getId());
            }
        }
        this.mainImageView.setLayoutParams(params);
        this.mainImageView.setId(this.seq.incrementAndGet());
        setMainImageView(this.mainImageView);
        ImageView imageView = this.mainImageView;
        if (imageView != null) {
            relativeLayout.addView(imageView);
        }
    }

    private void createIconImage(NativeType nativeType, BannerNativeAd bannerNativeAd, RelativeLayout relativeLayout, int wt, int ht) {
        this.iconImageView = new ImageView(this.mContext);
        this.iconImageView.setAdjustViewBounds(true);
        this.iconImageView.setCropToPadding(false);
        if (bannerNativeAd.getIconImageUrl() != null) {
            SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadImageTask(this.iconImageView), bannerNativeAd.getIconImageUrl());
        }
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(wt, ht);
        params.addRule(10);
        params.addRule(9);
        this.iconImageView.setLayoutParams(params);
        this.iconImageView.setId(this.seq.incrementAndGet());
        setIconImageView(this.iconImageView);
        ImageView imageView = this.iconImageView;
        if (imageView != null) {
            relativeLayout.addView(imageView);
        }
    }

    private void createRatingBar(NativeType nativeType, BannerNativeAd bannerNativeAd) {
        this.ratingBarView = new RatingBar(this.mContext, null, R.attr.ratingBarStyleSmall);
        RelativeLayout.LayoutParams ratingbar_params = new RelativeLayout.LayoutParams(-2, -2);
        ratingbar_params.addRule(3, this.titleView.getId());
        this.ratingBarView.setLayoutParams(ratingbar_params);
        this.ratingBarView.setNumStars(this.numStars);
        this.ratingBarView.setIsIndicator(true);
        if (bannerNativeAd.getStarrating() > 0.0f) {
            this.ratingBarView.setRating(bannerNativeAd.getStarrating());
        }
        setRatingBar(this.ratingBarView);
    }

    private void createTitleView(NativeType nativeType, BannerNativeAd bannerNativeAd) {
        this.titleView = new TextView(this.mContext);
        if (bannerNativeAd.getTitle() != null) {
            this.titleView.setText(bannerNativeAd.getTitle());
        }
        RelativeLayout.LayoutParams titleview_params = new RelativeLayout.LayoutParams(-2, -2);
        titleview_params.addRule(10);
        this.titleView.setLayoutParams(titleview_params);
        this.titleView.setTextSize(this.titleTextSize);
        this.titleView.setId(this.seq.incrementAndGet());
        setTitleView(this.titleView);
    }

    private void createDescriptionText(NativeType nativeType, BannerNativeAd bannerNativeAd) {
        this.textView = new TextView(this.mContext);
        if (bannerNativeAd.getText() != null) {
            this.textView.setText(bannerNativeAd.getText());
        }
        RelativeLayout.LayoutParams textview_params = new RelativeLayout.LayoutParams(-2, -2);
        textview_params.addRule(9);
        if (nativeType.equals(NativeType.CONTENT_STREAM)) {
            textview_params.addRule(10);
            if (this.clickToActionButton != null && this.clickToActionButton.getId() > 0) {
                textview_params.addRule(0, this.clickToActionButton.getId());
            }
        } else if (nativeType.equals(NativeType.CHAT_LIST) && this.titleView != null && this.titleView.getId() > 0) {
            textview_params.addRule(3, this.titleView.getId());
        }
        this.textView.setLayoutParams(textview_params);
        this.textView.setTextSize(this.descTextSize);
        this.textView.setId(this.seq.incrementAndGet());
        setTextView(this.textView);
    }

    private void createClickToActionButton(NativeType nativeType, BannerNativeAd bannerNativeAd, RelativeLayout relativeLayout, RelativeLayout bottom_Layout) {
        this.clickToActionButton = new Button(this.mContext);
        this.clickToActionButton.setTextSize(this.btn_textSize);
        if (bannerNativeAd.getClickToActionText() != null) {
            this.clickToActionButton.setText(bannerNativeAd.getClickToActionText());
        } else {
            this.clickToActionButton.setText("Click here");
        }
        this.clickToActionButton.setOnClickListener(new CommonOnClickListener(bannerNativeAd.getClickToActionUrl()));
        RelativeLayout.LayoutParams cta_params = new RelativeLayout.LayoutParams(-2, -2);
        cta_params.addRule(11);
        cta_params.addRule(12);
        if (nativeType.equals(NativeType.CONTENT_STREAM)) {
            this.clickToActionButton.setId(this.seq.incrementAndGet());
            this.clickToActionButton.setLayoutParams(cta_params);
            Button button = this.clickToActionButton;
            if (button != null) {
                bottom_Layout.addView(button);
            }
        } else {
            this.clickToActionButton.setLayoutParams(cta_params);
            Button button2 = this.clickToActionButton;
            if (button2 != null) {
                relativeLayout.addView(button2);
            }
        }
        setClickToActionButton(this.clickToActionButton);
    }

    public UserSettings getUserSettings() {
        return this.mUserSettings;
    }

    public void setUserSettings(UserSettings mUserSettings) {
        this.mUserSettings = mUserSettings;
    }

    public AdSettings getAdSettings() {
        return this.mAdSettings;
    }

    public void setAdSettings(AdSettings mAdSettings) {
        this.mAdSettings = mAdSettings;
    }

    public final ImageView getIconImageView() {
        return this.iconImageView;
    }

    public final NativeAd setRatingBar(RatingBar rating) {
        this.ratingBarView = rating;
        return this;
    }

    public final NativeAd setIconImageView(ImageView iconImageView) {
        this.iconImageView = iconImageView;
        return this;
    }

    public final ImageView getMainImageView() {
        return this.mainImageView;
    }

    public final NativeAd setMainLayout(RelativeLayout view) {
        this.mainLayout = view;
        return this;
    }

    public final NativeAd setMainImageView(ImageView mainImageView) {
        this.mainImageView = mainImageView;
        return this;
    }

    public final Button getClickToActionButton() {
        return this.clickToActionButton;
    }

    public final NativeAd setClickToActionButton(Button clickToActionButton) {
        this.clickToActionButton = clickToActionButton;
        return this;
    }

    public final NativeAd setTitleView(TextView titleView) {
        this.titleView = titleView;
        return this;
    }

    public final NativeAd setTextView(TextView textView) {
        this.textView = textView;
        return this;
    }

    public void setAdListener(AdListenerInterface listener) {
        this.publisherAdListener = listener;
    }

    @Override // com.smaato.soma.AdListenerInterface
    public void onReceiveAd(final AdDownloaderInterface sender, final ReceivedBannerInterface receivedBanner) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.nativead.NativeAd.9
            public static void safedk_NativeAd_registerViewForInteraction_77bcc5a5cf1a4b6991b572dfcfb6fbc9(com.facebook.ads.NativeAd p0, View p1) {
                Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
                if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
                    p0.registerViewForInteraction(p1);
                    startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->registerViewForInteraction(Landroid/view/View;)V");
                }
            }

            public static void safedk_NativeAd_unregisterView_b96ac16887b4187843c0859fec8bb6f9(com.facebook.ads.NativeAd p0) {
                Logger.d("FacebookAudienceNetwork|SafeDK: Call> Lcom/facebook/ads/NativeAd;->unregisterView()V");
                if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAd;->unregisterView()V");
                    p0.unregisterView();
                    startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAd;->unregisterView()V");
                }
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (receivedBanner != null) {
                    NativeAd.this.adDownloaderInterface = sender;
                    NativeAd.this.receivedBannerInterface = receivedBanner;
                    NativeAd.this.banner = receivedBanner.getNativeAd();
                    if (NativeAd.this.banner != null) {
                        if (receivedBanner.getErrorCode() != ErrorCode.NO_ERROR || receivedBanner.getAdType() != AdType.NATIVE) {
                            if (NativeAd.this.getNativeAdTypeListener() != null) {
                                NativeAd.this.getNativeAdTypeListener().onError(ErrorCode.GENERAL_ERROR, ErrorCode.GENERAL_ERROR.getResponseString());
                            }
                        } else {
                            if (NativeAd.this.nativeType != null && !NativeAd.this.nativeType.equals(NativeType.ALL)) {
                                NativeAd.this.banner.setCSMAdFormat(receivedBanner.getCSMAdFormat());
                                NativeAd.this.createCommonNativeLayout(NativeAd.this.banner);
                            } else {
                                NativeAd.this.renderNativeAd(receivedBanner);
                            }
                            NativeAd.this.triggerCallbackIfRunningDownloadTasksAreDone();
                            Debugger.showLog(new LogMessage("NATIVE", "Ad available", 1, DebugCategory.DEBUG));
                            if (receivedBanner.getCSMAdFormat() != null) {
                                NativeAd.this.banner.setCSMAdFormat(receivedBanner.getCSMAdFormat());
                            }
                            if (NativeAd.this.isFBNative(receivedBanner.getNativeAd()) && NativeAd.this.getMainLayout() != null) {
                                safedk_NativeAd_unregisterView_b96ac16887b4187843c0859fec8bb6f9(NativeAd.this.banner.getFBNativeAd());
                                safedk_NativeAd_registerViewForInteraction_77bcc5a5cf1a4b6991b572dfcfb6fbc9(NativeAd.this.banner.getFBNativeAd(), NativeAd.this.getMainLayout());
                            }
                        }
                    }
                }
                return null;
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createCommonNativeLayout(BannerNativeAd bannerNativeAd) {
        RelativeLayout dynamicRelativeLayout = null;
        try {
            if (this.mContext != null) {
                RelativeLayout dynamicRelativeLayout2 = new RelativeLayout(this.mContext);
                try {
                    RelativeLayout.LayoutParams rlp = new RelativeLayout.LayoutParams(-2, -2);
                    dynamicRelativeLayout2.setLayoutParams(rlp);
                    createNativeLayout(this.nativeType, bannerNativeAd, dynamicRelativeLayout2);
                    insertSponsoredView(dynamicRelativeLayout2);
                    dynamicRelativeLayout = dynamicRelativeLayout2;
                } catch (RuntimeException e) {
                    dynamicRelativeLayout = dynamicRelativeLayout2;
                    if (getNativeAdTypeListener() != null) {
                        getNativeAdTypeListener().onError(ErrorCode.GENERAL_ERROR, "ERROR in NativeTypeLayoutBuilding");
                    }
                } catch (Exception e2) {
                    dynamicRelativeLayout = dynamicRelativeLayout2;
                    if (getNativeAdTypeListener() != null) {
                        getNativeAdTypeListener().onError(ErrorCode.GENERAL_ERROR, "ERROR in NativeTypeLayoutBuilding");
                    }
                }
            } else if (getNativeAdTypeListener() != null) {
                getNativeAdTypeListener().onError(ErrorCode.GENERAL_ERROR, "mContext is null");
            }
        } catch (RuntimeException e3) {
        } catch (Exception e4) {
        }
        if (getNativeAdTypeListener() != null) {
            getNativeAdTypeListener().onAdResponse(dynamicRelativeLayout);
        }
    }

    protected void renderNativeAd(ReceivedBannerInterface receivedBanner) {
        if (receivedBanner != null) {
            CommonOnClickListener commonOnClickListener = null;
            if (receivedBanner.getNativeAd() != null && receivedBanner.getNativeAd().getClickToActionUrl() != null) {
                commonOnClickListener = new CommonOnClickListener(receivedBanner.getNativeAd().getClickToActionUrl());
            }
            if (this.iconImageView != null && receivedBanner.getNativeAd().getIconImageUrl() != null) {
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadImageTask(this.iconImageView), receivedBanner.getNativeAd().getIconImageUrl());
                this.iconImageView.setOnClickListener(commonOnClickListener);
            }
            if (this.textView != null && receivedBanner.getNativeAd().getText() != null) {
                this.textView.setText(receivedBanner.getNativeAd().getText());
                this.textView.setOnClickListener(commonOnClickListener);
            }
            if (this.titleView != null && receivedBanner.getNativeAd().getTitle() != null) {
                this.titleView.setText(receivedBanner.getNativeAd().getTitle());
                this.titleView.setOnClickListener(commonOnClickListener);
            }
            if (this.clickToActionButton != null && receivedBanner.getNativeAd().getClickToActionText() != null && receivedBanner.getNativeAd().getClickToActionUrl() != null) {
                this.clickToActionButton.setText(receivedBanner.getNativeAd().getClickToActionText());
                this.clickToActionButton.setOnClickListener(commonOnClickListener);
            }
            if (this.ratingBarView != null && receivedBanner.getNativeAd().getStarrating() > 0.0f) {
                this.ratingBarView.setIsIndicator(true);
                this.ratingBarView.setRating(receivedBanner.getNativeAd().getStarrating());
                this.ratingBarView.setOnClickListener(commonOnClickListener);
            }
            if (receivedBanner != null && receivedBanner.isMediationSuccess() && receivedBanner.getCSMAdFormat() != null && receivedBanner.getCSMAdFormat() == CSMAdFormat.NATIVE) {
                boolean generationSucces = generateMediaView(receivedBanner.getNativeAd());
                if (generationSucces && this.mediaView != null) {
                    RelativeLayout.LayoutParams p = (RelativeLayout.LayoutParams) this.clickToActionButton.getLayoutParams();
                    p.addRule(3, safedk_MediaView_getId_b59b92b561fd9e9236253a84ae41ae9a(this.mediaView));
                    this.clickToActionButton.setLayoutParams(p);
                    RelativeLayout.LayoutParams param = (RelativeLayout.LayoutParams) this.ratingBarView.getLayoutParams();
                    param.addRule(3, safedk_MediaView_getId_b59b92b561fd9e9236253a84ae41ae9a(this.mediaView));
                    this.ratingBarView.setLayoutParams(param);
                }
                if (receivedBanner.getNativeAd() != null && receivedBanner.getNativeAd().getBeacons() != null && receivedBanner.getNativeAd().getBeacons().size() > 0) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), receivedBanner.getNativeAd().getBeacons());
                }
                setBeaconFired(true);
            } else {
                if (this.mainImageView != null && receivedBanner.getNativeAd().getMainImageUrl() != null) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadImageTask(this.mainImageView), receivedBanner.getNativeAd().getMainImageUrl());
                    this.mainImageView.setVisibility(0);
                    this.mainImageView.setOnClickListener(commonOnClickListener);
                    try {
                        if (this.mediaView != null) {
                            safedk_MediaView_setVisibility_b237907b1796a2327dfdfe92a5cb5e17(this.mediaView, 4);
                        }
                    } catch (Exception e) {
                    }
                }
                int mainImageID = this.mainImageView.getId();
                if (mainImageID < 1) {
                    if (this.seq == null) {
                        this.seq = new AtomicInteger(250);
                    }
                    mainImageID = this.seq.incrementAndGet();
                    this.mainImageView.setId(mainImageID);
                }
                RelativeLayout.LayoutParams p2 = (RelativeLayout.LayoutParams) this.clickToActionButton.getLayoutParams();
                p2.addRule(3, mainImageID);
                this.clickToActionButton.setLayoutParams(p2);
                RelativeLayout.LayoutParams param2 = (RelativeLayout.LayoutParams) this.ratingBarView.getLayoutParams();
                param2.addRule(3, mainImageID);
                this.ratingBarView.setLayoutParams(param2);
            }
            if (this.showSponsoredText) {
                addSponsoredView();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class CommonOnClickListener implements View.OnClickListener {
        private String clickUrl;

        public static NativeDisplayTracker.MoatUserInteractionType safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_CLICK_0ef5a73dfde51d5e22552ec43f35da29() {
            Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->CLICK:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
            if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                return (NativeDisplayTracker.MoatUserInteractionType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->CLICK:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
            NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType = NativeDisplayTracker.MoatUserInteractionType.CLICK;
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->CLICK:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
            return moatUserInteractionType;
        }

        public CommonOnClickListener(String clickUrl) {
            this.clickUrl = clickUrl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (this.clickUrl != null) {
                ActivityIntentHandler.openBrowserApp(this.clickUrl, NativeAd.this.mContext);
            }
            NativeAd.this.reportMoatInteractionEvent(safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_CLICK_0ef5a73dfde51d5e22552ec43f35da29());
            NativeAd.this.setClickImpFired(true);
        }
    }

    private void addSponsoredView() {
        try {
            buildSponsoredView();
            RelativeLayout relativeLayout = this.mainLayout;
            TextView textView = this.sponsoredLayout;
            if (textView != null) {
                relativeLayout.addView(textView);
            }
        } catch (Exception e) {
        }
    }

    private void buildSponsoredView() {
        if (this.sponsoredLayout.getParent() != null) {
            ((ViewGroup) this.sponsoredLayout.getParent()).removeView(this.sponsoredLayout);
        }
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
        params.addRule(10);
        params.addRule(11);
        this.sponsoredLayout.setLayoutParams(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void insertSponsoredView(RelativeLayout relativeLayout) {
        try {
            buildSponsoredView();
            TextView textView = this.sponsoredLayout;
            if (textView != null) {
                relativeLayout.addView(textView);
            }
        } catch (Exception e) {
        }
    }

    public void bindAdResponse(ViewGroup generatedLayout) {
        boolean attached = false;
        try {
            if (this.mainLayout != null && generatedLayout != null && this.mainLayout.getVisibility() == 0 && generatedLayout.getVisibility() == 0) {
                this.mainLayout.removeAllViews();
                RelativeLayout relativeLayout = this.mainLayout;
                if (generatedLayout != null) {
                    relativeLayout.addView(generatedLayout);
                }
                attached = true;
            } else {
                Debugger.showLog(new LogMessage("NATIVE", "Binding failed. check MainLayout and their Visibiltiy", 1, DebugCategory.ERROR));
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage("NATIVE", "Exception in Binding", 1, DebugCategory.ERROR));
        }
        if (attached) {
            trackImpression();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackImpression() {
        if (this.banner != null) {
            SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), this.banner.getBeacons());
        }
        if (this.banner.getMoatParams() != null && !this.banner.getMoatParams().isEmpty()) {
            if (this.tracker != null) {
                safedk_NativeDisplayTracker_stopTracking_779fa6a282304b56a3bf639e6b1402ac(this.tracker);
            }
            if (SOMA.isInitialized()) {
                this.tracker = safedk_MoatFactory_createNativeDisplayTracker_6aceb803b07036a5316c348edaa11b25(safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898(), this.mainLayout, this.banner.getMoatParams());
                safedk_NativeDisplayTracker_startTracking_278724114177f26d775fe77d2995532e(this.tracker);
            }
            this.mainLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.smaato.soma.nativead.NativeAd.10
                public static NativeDisplayTracker.MoatUserInteractionType safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_TOUCH_2db17f359b8b946b5c5c0ad4146cba79() {
                    Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                    if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                        return (NativeDisplayTracker.MoatUserInteractionType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                    NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType = NativeDisplayTracker.MoatUserInteractionType.TOUCH;
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/sma/NativeDisplayTracker$MoatUserInteractionType;");
                    return moatUserInteractionType;
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    NativeAd.this.reportMoatInteractionEvent(safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_TOUCH_2db17f359b8b946b5c5c0ad4146cba79());
                    return false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportMoatInteractionEvent(NativeDisplayTracker.MoatUserInteractionType eventType) {
        if (this.tracker != null) {
            safedk_NativeDisplayTracker_reportUserInteractionEvent_7aebe5d6f2cb009820ac851bfd10fdec(this.tracker, eventType);
        }
    }

    public void registerImpression() {
        try {
            if (this.mainLayout != null && this.mainLayout.getVisibility() == 0 && this.mainImageView != null && this.mainImageView.getVisibility() == 0 && this.titleView != null && this.titleView.getVisibility() == 0) {
                trackImpression();
                setBeaconFired(true);
            } else {
                Debugger.showLog(new LogMessage("NATIVE", "Native component not visibile", 1, DebugCategory.ERROR));
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage("NATIVE", "Error in BeconFiring", 1, DebugCategory.ERROR));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerCallbackIfRunningDownloadTasksAreDone() {
        if (this.runningDownloadTasks.get() == 0 && this.adDownloaderInterface != null && this.receivedBannerInterface != null && this.publisherAdListener != null) {
            Handler mainHandler = new Handler(Looper.getMainLooper());
            mainHandler.post(new Runnable() { // from class: com.smaato.soma.nativead.NativeAd.11
                @Override // java.lang.Runnable
                public void run() {
                    NativeAd.this.publisherAdListener.onReceiveAd(NativeAd.this.adDownloaderInterface, NativeAd.this.receivedBannerInterface);
                }
            });
        }
    }

    public boolean isShowSponsoredText() {
        return this.showSponsoredText;
    }

    public void setShowSponsoredText(boolean showSponsoredText) {
        this.showSponsoredText = showSponsoredText;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {
        ImageView bmImage;

        public DownloadImageTask(ImageView bmImage) {
            this.bmImage = null;
            this.bmImage = bmImage;
            NativeAd.this.runningDownloadTasks.incrementAndGet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Bitmap doInBackground(String... urls) {
            String urldisplay = urls[0];
            if (urldisplay == null) {
                return null;
            }
            Bitmap mIcon11 = null;
            try {
                URL url = new URL(urldisplay);
                HttpURLConnection connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url);
                connection.setConnectTimeout(50000);
                connection.setReadTimeout(50000);
                connection.setDoInput(true);
                SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
                InputStream in = SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(connection);
                mIcon11 = BitmapFactory.decodeStream(in);
                in.close();
                return mIcon11;
            } catch (Exception e) {
                return mIcon11;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap result) {
            try {
                this.bmImage.setImageResource(0);
                this.bmImage.setImageBitmap(result);
                NativeAd.this.runningDownloadTasks.decrementAndGet();
                NativeAd.this.triggerCallbackIfRunningDownloadTasksAreDone();
                Runtime.getRuntime().gc();
            } catch (Exception e) {
            }
        }
    }

    public int getTitleTextSize() {
        return this.titleTextSize;
    }

    public void setTitleTextSize(int titleTextSize) {
        this.titleTextSize = titleTextSize;
    }

    public int getDescTextSize() {
        return this.descTextSize;
    }

    public void setDescTextSize(int descTextSize) {
        this.descTextSize = descTextSize;
    }

    public int getBtn_textSize() {
        return this.btn_textSize;
    }

    public void setBtn_textSize(int btn_textSize) {
        this.btn_textSize = btn_textSize;
    }

    public int getHeightWithoutDensity() {
        return this.heightWithoutDensity;
    }

    public void setHeightWithoutDensity(int heightWithoutDensity) {
        this.heightWithoutDensity = heightWithoutDensity;
    }

    public int getWidthWithoutDensity() {
        return this.widthWithoutDensity;
    }

    public void setWidthWithoutDensity(int widthWithoutDensity) {
        this.widthWithoutDensity = widthWithoutDensity;
    }

    public TextView getTextView() {
        return this.textView;
    }

    public RatingBar getRatingBarView() {
        return this.ratingBarView;
    }

    public void setRatingBarView(RatingBar ratingBarView) {
        this.ratingBarView = ratingBarView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NativeAdTypeListener getNativeAdTypeListener() {
        return this.nativeAdTypeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNativeAdTypeListener(NativeAdTypeListener nativeAdTypeListener) {
        this.nativeAdTypeListener = nativeAdTypeListener;
    }

    /* JADX INFO: loaded from: classes4.dex */
    class CarouselGestureDetector extends GestureDetector.SimpleOnGestureListener {
        private String clickURL = null;

        CarouselGestureDetector() {
        }

        public void setClickURL(String clickURL) {
            this.clickURL = clickURL;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            int currPosition;
            if (e1.getX() < e2.getX()) {
                currPosition = getVisibleViews(NativeAd.LEFT);
            } else {
                currPosition = getVisibleViews(NativeAd.RIGHT);
            }
            if (NativeAd.this.horizontalScrollView != null && NativeAd.this.layouts != null) {
                NativeAd.this.horizontalScrollView.smoothScrollTo(((ImageView) NativeAd.this.layouts.get(currPosition)).getLeft(), 0);
                return true;
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            if (this.clickURL != null) {
                ActivityIntentHandler.openBrowserApp(this.clickURL, NativeAd.this.mContext);
                return false;
            }
            return false;
        }

        public int getVisibleViews(String direction) {
            Rect hitRect = new Rect();
            int position = 0;
            int rightCounter = 0;
            for (int i = 0; NativeAd.this.layouts != null && i < NativeAd.this.layouts.size(); i++) {
                if (((ImageView) NativeAd.this.layouts.get(i)).getLocalVisibleRect(hitRect)) {
                    if (direction.equals(NativeAd.LEFT)) {
                        int position2 = i;
                        return position2;
                    }
                    if (direction.equals(NativeAd.RIGHT)) {
                        rightCounter++;
                        position = i;
                        if (rightCounter == 2) {
                            return position;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return position;
        }
    }

    public boolean generateMediaView(BannerNativeAd bannerNativeAd) {
        try {
            if (this.mainImageView != null && this.mainImageView.getLayoutParams() != null) {
                ViewGroup.LayoutParams mainImageViewLayoutParams = this.mainImageView.getLayoutParams();
                int wd = mainImageViewLayoutParams.width;
                int ht = mainImageViewLayoutParams.height;
                if (wd < 0) {
                    wd = DeviceDataCollector.getInstance().getScreenWidth();
                }
                int ht2 = (int) (((double) wd) / 1.778d);
                RelativeLayout.LayoutParams mediaViewLayoutParams = new RelativeLayout.LayoutParams(wd, ht2);
                try {
                    if (mainImageViewLayoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginParams = (ViewGroup.MarginLayoutParams) mainImageViewLayoutParams;
                        mediaViewLayoutParams.setMargins(marginParams.leftMargin, marginParams.topMargin, marginParams.rightMargin, marginParams.bottomMargin);
                    }
                    if (mainImageViewLayoutParams instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams mainImageViewRelativeLayoutParams = (RelativeLayout.LayoutParams) mainImageViewLayoutParams;
                        int[] rules = mainImageViewRelativeLayoutParams.getRules();
                        for (int i = 0; i < rules.length; i++) {
                            mediaViewLayoutParams.addRule(i, rules[i]);
                        }
                        this.mainImageView.setVisibility(4);
                    } else {
                        this.mainImageView.setVisibility(8);
                    }
                    if (this.mediaView != null) {
                        clearMediaView();
                    }
                    this.mediaView = new MediaView(this.mContext);
                    ViewGroup mainImageParent = (ViewGroup) this.mainImageView.getParent();
                    int mainImageIndex = mainImageParent.indexOfChild(this.mainImageView);
                    MediaView mediaView = this.mediaView;
                    int i2 = mainImageIndex + 1;
                    if (mediaView != null) {
                        mainImageParent.addView(mediaView, i2, mediaViewLayoutParams);
                    }
                    if (this.mainImageView.getId() > 0) {
                        safedk_MediaView_setId_9ce3de00f52fc26e4ea097577e889614(this.mediaView, this.mainImageView.getId());
                    } else {
                        if (this.seq == null) {
                            this.seq = new AtomicInteger(250);
                        }
                        safedk_MediaView_setId_9ce3de00f52fc26e4ea097577e889614(this.mediaView, this.seq.incrementAndGet());
                    }
                    safedk_MediaView_setVisibility_b237907b1796a2327dfdfe92a5cb5e17(this.mediaView, 0);
                    safedk_MediaView_setNativeAd_b65722a288dbee31b83ffc8cce90be75(this.mediaView, bannerNativeAd.getFBNativeAd());
                    if (getMainLayout() != null) {
                        safedk_NativeAd_registerViewForInteraction_77bcc5a5cf1a4b6991b572dfcfb6fbc9(bannerNativeAd.getFBNativeAd(), getMainLayout());
                    }
                    return true;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    return false;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return false;
    }

    private void clearMediaView() {
        try {
            safedk_MediaView_removeAllViews_9baa2de01faa5582bcfcad36dcf6052b(this.mediaView);
            Views.removeFromParent(this.mediaView);
            this.mediaView = null;
            System.gc();
        } catch (Exception e) {
        }
    }

    public void clear() {
        try {
            if (this.tracker != null) {
                safedk_NativeDisplayTracker_stopTracking_779fa6a282304b56a3bf639e6b1402ac(this.tracker);
                this.tracker = null;
            }
            if (this.mainLayout != null) {
                this.mainLayout.removeAllViews();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroy() {
        clear();
        try {
            if (this.mediationEventNativeWeakReference != null && this.mediationEventNativeWeakReference.get() != null) {
                this.mediationEventNativeWeakReference.get().onInvalidate();
            }
            setAdListener(null);
            if (this.mAdDownloader != null) {
                this.mAdDownloader.destroy();
                this.mAdDownloader = null;
            }
            if (this.nativeAdWeakReference != null) {
                this.nativeAdWeakReference.clear();
            }
            if (this.horizontalScrollView != null) {
                this.horizontalScrollView.removeAllViews();
            }
            if (this.mediaView != null) {
                safedk_MediaView_removeAllViews_9baa2de01faa5582bcfcad36dcf6052b(this.mediaView);
            }
            this.mAdSettings = null;
            this.mUserSettings = null;
            if (this.iconImageView != null) {
                this.iconImageView.setImageResource(0);
            }
            if (this.mainImageView != null) {
                this.mainImageView.setImageResource(0);
            }
        } catch (RuntimeException e) {
        } catch (Exception e2) {
            Debugger.showLog(new LogMessage("NativeAd:destroy()", "Exception during destroy()", 1, DebugCategory.DEBUG));
        } catch (NoClassDefFoundError e3) {
        }
    }

    public boolean isFBNative(BannerNativeAd bannerNativeAd) {
        if (bannerNativeAd == null) {
            return false;
        }
        try {
            return (bannerNativeAd.getFBNativeAd() == null || bannerNativeAd.getCSMAdFormat() == null || bannerNativeAd.getCSMAdFormat() != CSMAdFormat.NATIVE) ? false : true;
        } catch (Exception e) {
            return false;
        }
    }
}
