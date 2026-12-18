package o7.org.nexage.sourcekit.vast.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mopub.mobileads.resource.DrawableConstants;
import com.my.target.v;
import com.outfit7.ads.R;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.util.Connectivity;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.S2SVideoManager;
import com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import o7.org.nexage.sourcekit.util.HttpTools;
import o7.org.nexage.sourcekit.vast.VASTPlayer;
import o7.org.nexage.sourcekit.vast.model.TRACKING_EVENTS_TYPE;
import o7.org.nexage.sourcekit.vast.model.VASTModel;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes2.dex */
public class O7VASTActivity2 extends Activity implements SurfaceHolder.Callback, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnInfoListener, SeekBar.OnSeekBarChangeListener {
    private static final float ASPECT_RATIO = 1.7777778f;
    private static final int BACKGROUND_COLOUR = -1118482;
    private static final int CC_BTN = 1232;
    private static final int CURRENT = 1230;
    private static final int DURATION = 1228;
    private static final String EVENT_ACTION_ENGAGEMENT = "Engagement";
    private static final String EVENT_ACTION_PAID_VIDEO = "ID";
    private static final String EVENT_CATEGORY_ADS = "Ads";
    private static final String EVENT_CATEGORY_O7_VIDEO = "O7 Video";
    private static final String EVENT_CATEGORY_PAID_VIDEO = "VG Ads";
    private static final int FONT_GREY = -6118750;
    private static final int FULL_SCREEN_BTN = 1226;
    private static final int HEADER_ID = 1225;
    private static final int LABEL_ID = 1224;
    private static final int PLAY_BTN = 1227;
    private static final int SEEK_BAR = 1229;
    private static final int SURFACE_VIEW_ID = 1222;
    private static final int TOOL_BAR = 1231;
    private static final int VC_ID = 1223;
    private static S2SVideoManager adManager;
    private static AdQManager adQManager;
    private static EventTracker eventTracker;
    public static boolean isInDebugMode;
    private static JSONResponse jsonResponse;
    public static boolean showAds;
    private static VGData vgData;
    private boolean aborting;
    private VastProvider availableAd;
    private CallToAction callToAction;
    private DefPadImageButton ccBtn;
    private CCManager ccManager;
    private boolean clickDisabled;
    private ClickZone clickZone;
    private ImageButton closeButton;
    private BitmapDrawable currSeekBarThumb;
    private VastProvider currVast;
    private TextView current;
    private View disabledSeekBar;
    private TextView duration;
    private ImageButton enterFullScreenButton;
    private ImageButton exitFullScreenButton;
    private RelativeLayout header;
    private ImageManager imageManager;
    private boolean isForcedFullScreen;
    private boolean isFullScreen;
    private boolean isLandscape;
    private boolean isPaused;
    private boolean isPlayingAd;
    private boolean isRestarting;
    private boolean isTrackingTouch;
    private Label label;
    private int lastOrientation;
    private long lastOrientationChangeRequestTimestamp;
    private int lastSeek;
    private ListView listView;
    private VastMediaPlayer mediaPlayer;
    private int nFetches;
    private int nResumed;
    private int nextAd;
    private AdInfoLayout nextVideoCountdown;
    private ImageButton pauseButton;
    private VastProvider pendingVast;
    private ImageButton playButton;
    private List<VastProvider> playList;
    private int playPauseButtonsShown;
    private boolean previousFullScreenState;
    private O7ProgressBar progressBar;
    private int progressBarShown;
    private boolean progressBarShownByInfo;
    private ScheduledFuture progressBarTimer;
    private ImageButton replayButton;
    private boolean resumePending;
    private RelativeLayout rootLayout;
    private SeekBar seekBar;
    private BitmapDrawable seekBarProgressBtn;
    private BitmapDrawable seekBarProgressPressedBtn;
    private boolean seekInProgress;
    private SubtitleFrame subFrame;
    private SurfaceHolder surfaceHolder;
    private SurfaceView surfaceView;
    private ScheduledThreadPoolExecutor timer;
    private long tmNextAd;
    private Toast toast;
    private ToolBarLayout toolBar;
    private VASTModel vastModel;
    private RelativeLayout videoContainer;
    private RelContainer videoList;
    private VideoListAdapter videoListAdapter;
    private FrameLayout videoListContent;
    private int videosPlayed;
    private static ExecutorService vgDataPool = Executors.newFixedThreadPool(1);
    private static final Pattern TIME_PATTERN = Pattern.compile("(\\d\\d):(\\d\\d):(\\d\\d),(\\d\\d\\d) --> (\\d\\d):(\\d\\d):(\\d\\d),(\\d\\d\\d)");
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private Map<String, InstreamAd> adProviders = new HashMap();
    private AdHandler adHandler = new AdHandler();
    private DetectFG fgCheck = new DetectFG();
    private Set<ListItem> listItems = new HashSet();
    private List<String> emptySubtitle = new ArrayList();
    private LinkedList<VastProvider> playQ = new LinkedList<>();

    /* JADX INFO: loaded from: classes5.dex */
    private interface ImageRequestListener {
        boolean deliverImage(long j, byte[] bArr);

        String getImageUrl();

        void setRequestTimestamp(long j);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private interface InstreamAd {
        void adError();

        boolean canSkip();

        boolean fetchAd();

        InstreamAd getProvider();

        String getUrl();

        void onCompletion();

        void onError();

        void onPause();

        void onPlay();

        void onResume();

        void startAd(Runnable runnable);

        void stopPlaying();

        boolean usingOwnPlayer();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class JSONResponse implements NonObfuscatable {
        public Ad ad = new Ad();

        /* JADX INFO: loaded from: classes4.dex */
        public static class Ad implements NonObfuscatable {
            public Vast vast = new Vast();

            /* JADX INFO: loaded from: classes3.dex */
            public static class Vast implements NonObfuscatable {
                public int maxWaitTimePerProviderSeconds = 5;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class VGData implements NonObfuscatable {
        public boolean forceVG;
        public Settings settings = new Settings();
        public boolean useAndroid6SeekBarFix = true;
        public boolean v2Fallback;
        public Video videoCharts;

        /* JADX INFO: loaded from: classes3.dex */
        public static class Item implements NonObfuscatable {
            public String campaignId;
            public String description;
            public int duration;
            public boolean isPaidVideo;
            public String promoText;
            public String promoUrl;
            public Map<String, String> subtitles;
            public String thumbnailUrl;
            public String title;
            public String videoType;
            public String vimeoFallbackUrl;
        }

        /* JADX INFO: loaded from: classes.dex */
        public static class Settings implements NonObfuscatable {
            public int numVideosBetweenAds;
            public int timeOutBeforeFirstAd;
            public int timeOutBetweenAds;
            public long adResumeValidSeconds = 30;
            public boolean enableVideosWhilePlayingAd = true;
            public long watchDogLimitSeconds = 15;
            public long vastDownloadLimitSeconds = 5;
            public int tabletMinDP = 800;
            public long autoPlayDelaySeconds = 5;
            public long toolBarHideDelaySeconds = 3;
            public long vastValidSeconds = 300;
            public long maxAdDurationSeconds = 30;
            public boolean loadAdOnCTA = true;
            public long galleryChoiceWaitTimeSeconds = 5;
            public long waitForAdSeconds = 5;
            public boolean precacheVideos = false;

            @JsonProperty("aECDS")
            public long adEndCardDurationSeconds = 2;

            @JsonProperty("uIM")
            public boolean useImmersiveMode = true;

            @JsonProperty("fATFS")
            public boolean forceAdsToFullScreen = true;

            @JsonProperty("pTEC")
            public int percentageToEnableClick = 75;

            @JsonProperty("sP")
            public boolean smartPrecache = true;

            @JsonProperty("sOS")
            public int skipOnStart = 0;

            @JsonProperty("dBFNAS")
            public int delayBeforeFetchingNextAdSeconds = 5;
        }

        public static class Video implements NonObfuscatable {
            public List<Item> videos;
        }
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static void safedk_O7VASTActivity2_startActivity_59e171ae09603a19b92291719458abf2(O7VASTActivity2 p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lo7/org/nexage/sourcekit/vast/activity/O7VASTActivity2;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    static /* synthetic */ int access$3008(O7VASTActivity2 x0) {
        int i = x0.nFetches;
        x0.nFetches = i + 1;
        return i;
    }

    private static String getAppName(Context ctx) {
        String pkg = ctx.getPackageName();
        int dot = pkg.lastIndexOf(46) + 1;
        return (dot <= 0 || dot >= pkg.length()) ? pkg : pkg.substring(dot);
    }

    public static synchronized void initVG(final Context ctx) {
        try {
            jsonResponse = (JSONResponse) Util.JSONToObj(ctx, GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
        } catch (IOException e) {
        }
        if (jsonResponse == null) {
            jsonResponse = new JSONResponse();
        }
        if (adQManager == null) {
            adQManager = new AdQManager();
            AdQManager adQManager2 = adQManager;
            Context unused = AdQManager.ctx = ctx;
        }
        if (adManager == null) {
            adManager = new S2SVideoManager(new S2SVideoManager.Callback() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.1
                @Override // com.outfit7.talkingfriends.ad.S2SVideoManager.Callback
                public int getAdWidth() {
                    DisplayMetrics displayMetrics = ctx.getResources().getDisplayMetrics();
                    return Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                }

                @Override // com.outfit7.talkingfriends.ad.S2SVideoManager.Callback
                public int getAdHeight() {
                    DisplayMetrics displayMetrics = ctx.getResources().getDisplayMetrics();
                    return (int) ((Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) * 9.0f) / 16.0f);
                }

                @Override // com.outfit7.talkingfriends.ad.S2SVideoManager.Callback
                public Context getContext() {
                    return ctx;
                }

                @Override // com.outfit7.talkingfriends.ad.S2SVideoManager.Callback
                public int getMaxDuration() {
                    return (int) O7VASTActivity2.vgData.settings.maxAdDurationSeconds;
                }

                @Override // com.outfit7.talkingfriends.ad.S2SVideoManager.Callback
                public boolean isInDebugMode() {
                    return O7VASTActivity2.isInDebugMode;
                }

                @Override // com.outfit7.talkingfriends.ad.S2SVideoManager.Callback
                public SharedPreferences getPreferences() {
                    return ctx.getSharedPreferences(ctx.getPackageName() + "_preferences", 0);
                }
            });
            adManager.setMaxWaitTimePerProviderSeconds(jsonResponse.ad.vast.maxWaitTimePerProviderSeconds);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            adQManager.setupUserAgent();
        } else {
            final Object mon = new Object();
            synchronized (mon) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        O7VASTActivity2.adQManager.setupUserAgent();
                        synchronized (mon) {
                            mon.notify();
                        }
                    }
                });
                try {
                    mon.wait();
                } catch (InterruptedException e2) {
                }
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onCreate = %s", (Object) savedInstanceState);
        if (savedInstanceState != null) {
            this.aborting = true;
            finish();
            return;
        }
        if (eventTracker != null) {
            eventTracker.logEvent(BigQueryCommonEventParams.EventId.VideoGalleryEnter, BigQueryCommonEventParams.GroupId.VideoGallery, "p2", "vimeo");
        }
        getWindow().addFlags(128);
        showAds = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(getIntent(), "showAds", true);
        if (jsonResponse == null) {
            initVG(this);
        }
        this.imageManager = new ImageManager();
        this.ccManager = new CCManager();
        setupPlayList();
        createUIComponents();
        setupOrientation();
        createTimers();
        setupAds();
        play();
    }

    private void setupAds() {
        this.adProviders.put(BaseAdManager.AD_PROVIDER_ADX, new AdxInstreamProvider());
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class AdHandler {
        private Handler handler;
        private HandlerThread handlerThread = new HandlerThread("AdHandlerThread");
        private int running;

        static /* synthetic */ int access$504(AdHandler x0) {
            int i = x0.running + 1;
            x0.running = i;
            return i;
        }

        static /* synthetic */ int access$506(AdHandler x0) {
            int i = x0.running - 1;
            x0.running = i;
            return i;
        }

        AdHandler() {
            this.handlerThread.start();
            this.handler = new Handler(this.handlerThread.getLooper());
        }

        void fetchAd() {
            O7VASTActivity2.this.mainHandler.postDelayed(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (AdHandler.this) {
                        if (AdHandler.this.running <= 0) {
                            AdHandler.access$504(AdHandler.this);
                            AdHandler.this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdHandler.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    String s;
                                    InstreamAd ad;
                                    try {
                                        com.outfit7.funnetworks.util.Logger.debug("==344==", "Fetching an ad");
                                        List<String> adProvidersList = O7VASTActivity2.adManager.getAdProvidersList();
                                        com.outfit7.funnetworks.util.Logger.debug("==344==", "adProvidersList = %s", (Object) adProvidersList);
                                        Iterator<String> it = adProvidersList.iterator();
                                        while (it.hasNext() && ((s = it.next()) == null || (ad = (InstreamAd) O7VASTActivity2.this.adProviders.get(s.toLowerCase(Locale.US))) == null || !ad.fetchAd())) {
                                        }
                                        synchronized (AdHandler.this) {
                                            AdHandler.access$506(AdHandler.this);
                                        }
                                    } catch (Throwable th) {
                                        synchronized (AdHandler.this) {
                                            AdHandler.access$506(AdHandler.this);
                                            throw th;
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
            }, O7VASTActivity2.vgData.settings.delayBeforeFetchingNextAdSeconds * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchNextAd() {
        com.outfit7.funnetworks.util.Logger.debug("==948==", "!showAds?");
        if (showAds) {
            com.outfit7.funnetworks.util.Logger.debug("==948==", "Nope, fetch it!");
            this.adHandler.fetchAd();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private abstract class BaseInstreamProvider {
        private boolean adLoaded;
        protected Condition cond;
        protected Lock lock;

        private BaseInstreamProvider() {
            this.lock = new ReentrantLock();
            this.cond = this.lock.newCondition();
        }

        void loadAd(Runnable r) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "loadAd");
            final C1C c = new C1C();
            synchronized (c) {
                O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.BaseInstreamProvider.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (O7VASTActivity2.this.availableAd != null) {
                            c.alreadyHaveAd = true;
                        }
                        synchronized (c) {
                            c.notify();
                        }
                    }
                });
                try {
                    c.wait();
                } catch (InterruptedException e) {
                }
            }
            if (c.alreadyHaveAd) {
                com.outfit7.funnetworks.util.Logger.debug("==344==", "Already have an ad");
                return;
            }
            this.adLoaded = false;
            this.lock.lock();
            try {
                if (O7VASTActivity2.this.fgCheck.isAppRunning()) {
                    O7VASTActivity2.this.mainHandler.post(r);
                    try {
                        this.cond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e2) {
                    }
                } else {
                    com.outfit7.funnetworks.util.Logger.debug("==344==", "Not fetching an ad, app in bg");
                }
            } finally {
                this.lock.unlock();
            }
        }

        /* JADX INFO: renamed from: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$BaseInstreamProvider$1C, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        class C1C {
            boolean alreadyHaveAd;

            C1C() {
            }
        }

        void signalAdLoaded() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "signalAdLoaded");
            this.lock.lock();
            try {
                this.adLoaded = true;
                this.cond.signal();
            } finally {
                this.lock.unlock();
            }
        }

        void signalAdError() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "signalAdError");
            this.lock.lock();
            try {
                this.cond.signal();
            } finally {
                this.lock.unlock();
            }
        }

        boolean haveAd() {
            return this.adLoaded;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMsg(final String msg) {
        if (isInDebugMode) {
            runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.3
                @Override // java.lang.Runnable
                public void run() {
                    if (O7VASTActivity2.this.toast == null) {
                        O7VASTActivity2.this.toast = Toast.makeText(O7VASTActivity2.this.getApplicationContext(), "", 0);
                    }
                    O7VASTActivity2.this.toast.setText(msg);
                    O7VASTActivity2.this.toast.show();
                }
            });
        }
    }

    private class AdxInstreamProvider extends BaseInstreamProvider implements InstreamAd, VideoPlayerController.O7VideoAdPlayer {
        private boolean isPlaying;
        private final List<VideoAdPlayer.VideoAdPlayerCallback> mAdCallbacks;
        private Runnable r;
        private String url;
        private VideoPlayerController vpc;

        public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onEnded_41f6f6966ee0d63b440047a814769adc(VideoAdPlayer.VideoAdPlayerCallback p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onEnded()V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onEnded()V");
                p0.onEnded();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onEnded()V");
            }
        }

        public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onError_1f88d3c63ab4617acc969bef455c470c(VideoAdPlayer.VideoAdPlayerCallback p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onError()V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onError()V");
                p0.onError();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onError()V");
            }
        }

        public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onPause_a6ca6a7dd492208b9a837205a9e3c013(VideoAdPlayer.VideoAdPlayerCallback p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPause()V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPause()V");
                p0.onPause();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPause()V");
            }
        }

        public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onPlay_3abaa7472e9b80e5375f6c8788ba091b(VideoAdPlayer.VideoAdPlayerCallback p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPlay()V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPlay()V");
                p0.onPlay();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onPlay()V");
            }
        }

        public static void safedk_VideoAdPlayer$VideoAdPlayerCallback_onResume_cddfaeb08c8552ee1eb7469e3940b8c4(VideoAdPlayer.VideoAdPlayerCallback p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onResume()V");
            if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onResume()V");
                p0.onResume();
                startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoAdPlayer$VideoAdPlayerCallback;->onResume()V");
            }
        }

        public static VideoProgressUpdate safedk_VideoProgressUpdate_init_a50a97a8d5b6f383bbc62bfb85afa0ff(long p0, long p1) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V");
            VideoProgressUpdate videoProgressUpdate = new VideoProgressUpdate(p0, p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;-><init>(JJ)V");
            return videoProgressUpdate;
        }

        public static VideoProgressUpdate safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
            VideoProgressUpdate videoProgressUpdate = VideoProgressUpdate.VIDEO_TIME_NOT_READY;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;->VIDEO_TIME_NOT_READY:Lcom/google/ads/interactivemedia/v3/api/player/VideoProgressUpdate;");
            return videoProgressUpdate;
        }

        AdxInstreamProvider() {
            super();
            this.mAdCallbacks = new ArrayList();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public AdxInstreamProvider getProvider() {
            return this;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public boolean fetchAd() {
            if (AdParams.AdMob.prerollVideoUrl == null && !O7VASTActivity2.isInDebugMode) {
                return false;
            }
            loadAd(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdxInstreamProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    AdxInstreamProvider.this.fetchAd010();
                }
            });
            return haveAd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fetchAd010() {
            this.isPlaying = false;
            if (AdParams.AdMob.prerollVideoUrl == null) {
                O7VASTActivity2.this.showMsg("Adx pre-roll URL missing.");
            }
            this.vpc = new VideoPlayerController(O7VASTActivity2.this, this, O7VASTActivity2.this.videoContainer, O7VASTActivity2.isInDebugMode ? AdParams.AdMob.testPrerollVideoUrl : AdParams.AdMob.prerollVideoUrl);
            this.vpc.play();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void startAd(Runnable r) {
            this.r = r;
            this.vpc.initAdsManager();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public String getUrl() {
            return this.url;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void onCompletion() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "onCompletion");
            for (VideoAdPlayer.VideoAdPlayerCallback callback : this.mAdCallbacks) {
                safedk_VideoAdPlayer$VideoAdPlayerCallback_onEnded_41f6f6966ee0d63b440047a814769adc(callback);
            }
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void onPlay() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "onPlay");
            this.isPlaying = true;
            for (VideoAdPlayer.VideoAdPlayerCallback callback : this.mAdCallbacks) {
                safedk_VideoAdPlayer$VideoAdPlayerCallback_onPlay_3abaa7472e9b80e5375f6c8788ba091b(callback);
            }
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void onPause() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "onPause");
            for (VideoAdPlayer.VideoAdPlayerCallback callback : this.mAdCallbacks) {
                safedk_VideoAdPlayer$VideoAdPlayerCallback_onPause_a6ca6a7dd492208b9a837205a9e3c013(callback);
            }
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void onResume() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "onResume");
            for (VideoAdPlayer.VideoAdPlayerCallback callback : this.mAdCallbacks) {
                safedk_VideoAdPlayer$VideoAdPlayerCallback_onResume_cddfaeb08c8552ee1eb7469e3940b8c4(callback);
            }
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void onError() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", v.aG);
            for (VideoAdPlayer.VideoAdPlayerCallback callback : this.mAdCallbacks) {
                safedk_VideoAdPlayer$VideoAdPlayerCallback_onError_1f88d3c63ab4617acc969bef455c470c(callback);
            }
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public void stopPlaying() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "stopPlaying");
            this.vpc.quit();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public boolean canSkip() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "canSkip");
            return this.vpc.isSkippable();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd, com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController.O7VideoAdPlayer
        public void adError() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "adError");
            signalAdError();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamAd
        public boolean usingOwnPlayer() {
            return false;
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void playAd() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "playAd");
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void loadAd(String url) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "loadAd = %s", (Object) url);
            this.url = url;
            O7VASTActivity2.this.mainHandler.post(this.r);
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void stopAd() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "stopAd");
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void pauseAd() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "pauseAd");
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void resumeAd() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "resumeAd");
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "addCallback");
            this.mAdCallbacks.add(videoAdPlayerCallback);
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
        public void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "removeCallback");
            this.mAdCallbacks.remove(videoAdPlayerCallback);
        }

        @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
        public VideoProgressUpdate getAdProgress() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "getAdProgress");
            if (this.isPlaying && O7VASTActivity2.this.mediaPlayer != null) {
                return safedk_VideoProgressUpdate_init_a50a97a8d5b6f383bbc62bfb85afa0ff(O7VASTActivity2.this.mediaPlayer.getCurrentPosition(), O7VASTActivity2.this.mediaPlayer.getDuration());
            }
            return safedk_getSField_VideoProgressUpdate_VIDEO_TIME_NOT_READY_60b9190afe561fcaf8ad8339132d4a68();
        }

        @Override // com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController.O7VideoAdPlayer
        public void adLoaded() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "adLoaded");
            O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdxInstreamProvider.2
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.this.availableAd = new InstreamVastProvider(System.currentTimeMillis(), AdxInstreamProvider.this);
                    AdxInstreamProvider.this.signalAdLoaded();
                }
            });
        }

        @Override // com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController.O7VideoAdPlayer
        public void pauseContent() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "pauseContent");
        }

        @Override // com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController.O7VideoAdPlayer
        public void resumeContent() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "resumeContent");
            O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdxInstreamProvider.3
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.this.availableAd = null;
                    O7VASTActivity2.this.incAdsCompleted();
                    if (O7VASTActivity2.this.fgCheck.isAppRunning()) {
                        O7VASTActivity2.this.playNext();
                    }
                }
            });
        }

        @Override // com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController.O7VideoAdPlayer
        public void allAdsCompleted() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "allAdsCompleted");
            O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdxInstreamProvider.4
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }

        @Override // com.outfit7.talkingfriends.ad.video.instream.ima.VideoPlayerController.O7VideoAdPlayer
        public void adStarted() {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "adStarted");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onDestroy, aborting = %s", (Object) Boolean.valueOf(this.aborting));
        if (!this.aborting) {
            if (eventTracker != null) {
                eventTracker.logEvent(BigQueryCommonEventParams.EventId.VideoGalleryExit, BigQueryCommonEventParams.GroupId.VideoGallery, new String[0]);
            }
            destroyTimers();
            this.imageManager.destroy();
        }
    }

    private void createTimers() {
        this.timer = new ScheduledThreadPoolExecutor(10);
    }

    private void destroyTimers() {
        this.timer.shutdown();
    }

    private boolean isTablet() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "density = %s", (Object) Float.valueOf(displayMetrics.density));
        return Math.max(((float) displayMetrics.widthPixels) * 1.0f, ((float) displayMetrics.heightPixels) * 1.0f) > ((float) vgData.settings.tabletMinDP) * displayMetrics.density;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onStart");
        this.nResumed = 0;
        if (this.isRestarting) {
            this.isRestarting = false;
            this.resumePending = true;
        } else {
            this.resumePending = false;
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onRestart");
        this.isRestarting = true;
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onStop");
        if (this.currVast != null) {
            if (this.currVast.disableUI()) {
                this.currVast.stopPlaying();
            } else {
                this.playQ.addFirst(this.currVast);
            }
            com.outfit7.funnetworks.util.Logger.debug("==344==", "playQ = %s", (Object) this.playQ);
        }
        destroyMediaPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resume010() {
        reportVGResume();
        if (!isLinkOK()) {
            finishWithNoConnection();
        }
        if (vgData != null && vgData.settings.useImmersiveMode) {
            Util.enableImmersiveMode(this);
        }
        if (this.resumePending) {
            play();
        } else {
            int i = this.nResumed;
            this.nResumed = i + 1;
            if (i > 0 && this.mediaPlayer != null && !this.mediaPlayer.isPlaying()) {
                this.mediaPlayer.start();
            }
        }
        if (this.currVast != null) {
            this.currVast.onResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pause010() {
        reportVGPause();
        if (this.currVast != null) {
            this.currVast.onPause();
        }
        if (this.mediaPlayer != null && this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.pause();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class DetectFG {
        private boolean appResumed;
        private boolean appRunning;

        private DetectFG() {
        }

        private void pauseOrResumeMaybe() {
            boolean hasFocus = O7VASTActivity2.this.hasWindowFocus();
            if (this.appRunning) {
                if (!hasFocus || !this.appResumed) {
                    this.appRunning = false;
                    O7VASTActivity2.this.pause010();
                    return;
                }
                return;
            }
            if (hasFocus && this.appResumed) {
                this.appRunning = true;
                O7VASTActivity2.this.resume010();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onResume() {
            this.appResumed = true;
            pauseOrResumeMaybe();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onPause() {
            this.appResumed = false;
            pauseOrResumeMaybe();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onWindowFocusChanged() {
            pauseOrResumeMaybe();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isAppRunning() {
            return this.appRunning;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onResume");
        com.outfit7.funnetworks.util.Logger.debug("==344==", "onResume");
        this.fgCheck.onResume();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onPause");
        com.outfit7.funnetworks.util.Logger.debug("==344==", "onPause");
        this.fgCheck.onPause();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        com.outfit7.funnetworks.util.Logger.debug("==344==", "onWindowFocusChanged = %s", (Object) Boolean.valueOf(hasFocus));
        this.fgCheck.onWindowFocusChanged();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onConfigurationChanged");
        setupOrientation();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if ((this.currVast == null || this.currVast.canSkip()) && !this.isPlayingAd) {
            if (this.isForcedFullScreen) {
                toggleFullScreen();
                return;
            }
            reportClose();
            setResult(-1);
            super.onBackPressed();
        }
    }

    private void createUIComponents() {
        createRootLayout();
        createHeader();
        createVideoContainer();
        createSurface();
        createSubtitles();
        createLabel();
        createVideoList();
        createVideoClickZone();
        createCallToAction();
        createToolBar();
        createNextVideoCountdown();
    }

    private void disableUI() {
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.4
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.videoList.disable();
                O7VASTActivity2.this.label.disable();
                if (O7VASTActivity2.this.isFullScreen) {
                }
            }
        });
    }

    private void enableUI() {
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.5
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.videoList.enable();
                O7VASTActivity2.this.label.enable();
                if (O7VASTActivity2.this.isFullScreen) {
                }
            }
        });
    }

    private void disableVideoList() {
        runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.6
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.videoList.disableTransparently();
            }
        });
    }

    private void enableVideoList() {
        runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.7
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.videoList.enableTransparently();
            }
        });
    }

    private void createRootLayout() {
        this.rootLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        this.rootLayout.setLayoutParams(params);
        this.rootLayout.setBackgroundColor(-16777216);
        setContentView(this.rootLayout);
    }

    private void createHeader() {
        this.header = new RelativeLayout(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.8
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            final int toolBarHeight = (int) (70.0f * this.displayMetrics.density);

            @Override // android.widget.RelativeLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) O7VASTActivity2.this.videoContainer.getLayoutParams();
                super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.toolBarHeight > params.height / 4 ? params.height / 4 : this.toolBarHeight, 1073741824));
            }
        };
        this.header.setId(HEADER_ID);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(10);
        this.header.setLayoutParams(params);
        this.header.setBackgroundDrawable(getResources().getDrawable(R.drawable.vg010_header_wrapper));
        RelativeLayout relativeLayout = this.rootLayout;
        RelativeLayout relativeLayout2 = this.header;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
        createHeaderText();
        createCloseButton();
    }

    private void createVideoContainer() {
        this.videoContainer = new RelativeLayout(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.9
            @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
                super.onLayout(changed, left, top, right, bottom);
                if (changed && right - left > 0 && bottom - top > 0 && O7VASTActivity2.access$3008(O7VASTActivity2.this) == 0) {
                    O7VASTActivity2.this.fetchNextAd();
                }
            }
        };
        this.videoContainer.setId(VC_ID);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(0, 0);
        params.addRule(3, HEADER_ID);
        this.videoContainer.setLayoutParams(params);
        this.videoContainer.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout = this.rootLayout;
        RelativeLayout relativeLayout2 = this.videoContainer;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
    }

    private void createSurface() {
        this.surfaceView = new SurfaceView(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(13);
        this.surfaceView.setLayoutParams(params);
        this.surfaceView.setId(SURFACE_VIEW_ID);
        this.surfaceHolder = this.surfaceView.getHolder();
        this.surfaceHolder.addCallback(this);
        this.surfaceHolder.setType(3);
        RelativeLayout relativeLayout = this.videoContainer;
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            relativeLayout.addView(surfaceView);
        }
    }

    private class RelContainer extends RelativeLayout {
        private View cover;
        private FrameLayout fl;

        public RelContainer() {
            super(O7VASTActivity2.this);
            this.fl = new FrameLayout(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.1
                {
                    RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                    setLayoutParams(params);
                }
            };
            this.cover = new View(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.2
                {
                    RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                    setLayoutParams(params);
                    setVisibility(8);
                    setOnTouchListener(new View.OnTouchListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View v, MotionEvent event) {
                            return true;
                        }
                    });
                }
            };
            FrameLayout frameLayout = this.fl;
            if (frameLayout != null) {
                super.addView(frameLayout);
            }
        }

        @Override // android.view.ViewGroup
        public void addView(View v) {
            FrameLayout frameLayout = this.fl;
            if (v != null) {
                frameLayout.addView(v);
            }
        }

        void setup() {
            FrameLayout frameLayout = this.fl;
            View view = this.cover;
            if (view != null) {
                frameLayout.addView(view);
            }
        }

        void disable() {
            if (O7VASTActivity2.this.disableVGOnAds()) {
                O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.3
                    @Override // java.lang.Runnable
                    public void run() {
                        RelContainer.this.cover.setBackgroundColor(-587202560);
                        RelContainer.this.cover.setVisibility(0);
                    }
                });
            }
        }

        void enable() {
            if (O7VASTActivity2.this.disableVGOnAds()) {
                O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.4
                    @Override // java.lang.Runnable
                    public void run() {
                        RelContainer.this.cover.setVisibility(8);
                    }
                });
            }
        }

        void disableTransparently() {
            if (!O7VASTActivity2.this.disableVGOnAds()) {
                O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.5
                    @Override // java.lang.Runnable
                    public void run() {
                        RelContainer.this.cover.setBackgroundColor(0);
                        RelContainer.this.cover.setVisibility(0);
                    }
                });
            }
        }

        void enableTransparently() {
            if (!O7VASTActivity2.this.disableVGOnAds()) {
                O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.RelContainer.6
                    @Override // java.lang.Runnable
                    public void run() {
                        RelContainer.this.cover.setVisibility(8);
                    }
                });
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class Label extends RelContainer {
        final DisplayMetrics displayMetrics;
        private TextView textView;
        final int toolBarHeight;

        public Label() {
            super();
            this.displayMetrics = getResources().getDisplayMetrics();
            this.toolBarHeight = (int) (120.0f * this.displayMetrics.density);
            this.textView = new TextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.Label.1
                {
                    setGravity(19);
                    setTextColor(-16777216);
                    setMinLines(1);
                    setMaxLines(2);
                    setEllipsize(TextUtils.TruncateAt.END);
                    RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                    setLayoutParams(params);
                }

                @Override // android.view.View
                protected void onSizeChanged(int w, int h, int oldw, int oldh) {
                    com.outfit7.funnetworks.util.Logger.debug("==950==", "onSizeChanged");
                    super.onSizeChanged(w, h, oldw, oldh);
                    float fontSize = h * 0.3f;
                    float maxSize = 36.0f * Label.this.displayMetrics.density;
                    if (fontSize > maxSize) {
                        com.outfit7.funnetworks.util.Logger.debug("==950==", "Reducing fonts %s to %s", Float.valueOf(fontSize), Float.valueOf(maxSize));
                        fontSize = maxSize;
                    }
                    setTextSize(0, (int) fontSize);
                    int pad = (int) (15.0f * Label.this.displayMetrics.density);
                    setPadding(pad, (int) (h * 0.1f), pad, (int) (h * 0.1f));
                }
            };
            TextView textView = this.textView;
            if (textView != null) {
                addView(textView);
            }
            setup();
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) O7VASTActivity2.this.videoContainer.getLayoutParams();
            if (!O7VASTActivity2.this.isLandscape) {
                heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.toolBarHeight > params.height / 3 ? params.height / 3 : this.toolBarHeight, 1073741824);
            }
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }

        void setText(final String text) {
            O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.Label.2
                @Override // java.lang.Runnable
                public void run() {
                    Label.this.textView.setText(text);
                }
            });
        }
    }

    private void createLabel() {
        this.label = new Label();
        this.label.setId(LABEL_ID);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(3, VC_ID);
        params.addRule(5, VC_ID);
        params.addRule(7, VC_ID);
        this.label.setLayoutParams(params);
        this.label.setBackgroundColor(-1);
        RelativeLayout relativeLayout = this.rootLayout;
        Label label = this.label;
        if (label != null) {
            relativeLayout.addView(label);
        }
    }

    private void createVideoList() {
        this.videoList = new RelContainer();
        FrameLayout fl = new FrameLayout(this);
        fl.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int pad = (int) (5.0f * displayMetrics.density);
        fl.setPadding(pad, pad, pad, pad);
        this.videoListContent = fl;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(3, LABEL_ID);
        this.videoList.setLayoutParams(params);
        this.videoList.setBackgroundColor(-1118482);
        createListView();
        RelContainer relContainer = this.videoList;
        if (fl != null) {
            relContainer.addView(fl);
        }
        this.videoList.setup();
        RelativeLayout relativeLayout = this.rootLayout;
        RelContainer relContainer2 = this.videoList;
        if (relContainer2 != null) {
            relativeLayout.addView(relContainer2);
        }
    }

    private class ListItem extends RelativeLayout implements Checkable, ImageRequestListener {
        private static final int thumbId = 2222;
        private static final int titleId = 2223;
        private boolean checked;
        private TextView description;
        DisplayMetrics displayMetrics;
        private O7ImageView thumb;
        private String thumbUrl;
        private TextView time;
        private long timestamp;
        private TextView title;
        private int width;

        /* JADX INFO: loaded from: classes4.dex */
        class O7ImageView extends ImageView {
            O7ImageView() {
                super(O7VASTActivity2.this);
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams((int) (((ListItem.this.displayMetrics.density * 100.0f) * 16.0f) / 9.0f), (int) (ListItem.this.displayMetrics.density * 100.0f));
                params.addRule(9);
                params.addRule(15);
                setLayoutParams(params);
                setBackgroundColor(0);
                setScaleType(ImageView.ScaleType.CENTER_CROP);
                setId(ListItem.thumbId);
            }

            @Override // android.widget.ImageView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                View.MeasureSpec.getSize(heightMeasureSpec);
                int listItemWidth = ((ListItem) getParent()).width;
                if (parentWidth >= listItemWidth / 3) {
                    parentWidth = listItemWidth / 3;
                }
                int parentHeight = (int) ((parentWidth * 9.0f) / 16.0f);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(parentWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
            }

            void resetLayoutParams() {
                RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) getLayoutParams();
                params.width = (int) (((ListItem.this.displayMetrics.density * 100.0f) * 16.0f) / 9.0f);
                params.height = (int) (ListItem.this.displayMetrics.density * 100.0f);
                setLayoutParams(params);
            }
        }

        ListItem() {
            super(O7VASTActivity2.this);
            this.displayMetrics = getResources().getDisplayMetrics();
            setBackgroundColor(-1);
            int pad = (int) (10.0f * this.displayMetrics.density);
            setPadding(pad, pad, pad, pad);
            this.thumb = new O7ImageView();
            View view = this.thumb;
            if (view != null) {
                addView(view);
            }
            this.title = new TextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ListItem.1
                {
                    setMinLines(1);
                    setMaxLines(2);
                    setEllipsize(TextUtils.TruncateAt.END);
                    setId(ListItem.titleId);
                }

                @Override // android.widget.TextView, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    View.MeasureSpec.getSize(widthMeasureSpec);
                    View.MeasureSpec.getSize(heightMeasureSpec);
                    int measuredHeight = ListItem.this.thumb.getMeasuredHeight();
                    com.outfit7.funnetworks.util.Logger.debug("==950==", "thumb getMeasuredHeight = %s", (Object) Integer.valueOf(measuredHeight));
                    setTextSize(0, measuredHeight / 4);
                    int pad2 = measuredHeight / 10;
                    setPadding(pad2, 0, pad2, 0);
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            };
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            params.addRule(1, thumbId);
            this.title.setLayoutParams(params);
            this.title.setBackgroundColor(0);
            this.title.setTextColor(-16777216);
            View view2 = this.title;
            if (view2 != null) {
                addView(view2);
            }
            this.description = new TextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ListItem.2
                {
                    setMinLines(1);
                    setMaxLines(2);
                    setEllipsize(TextUtils.TruncateAt.END);
                }

                @Override // android.widget.TextView, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    View.MeasureSpec.getSize(widthMeasureSpec);
                    View.MeasureSpec.getSize(heightMeasureSpec);
                    int measuredHeight = ListItem.this.thumb.getMeasuredHeight();
                    com.outfit7.funnetworks.util.Logger.debug("==950==", "thumb getMeasuredHeight = %s", (Object) Integer.valueOf(measuredHeight));
                    setTextSize(0, measuredHeight / 6);
                    int pad2 = measuredHeight / 10;
                    setPadding(pad2, 0, pad2, 0);
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            };
            RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-1, -1);
            params2.addRule(1, thumbId);
            params2.addRule(3, titleId);
            this.description.setLayoutParams(params2);
            this.description.setBackgroundColor(0);
            this.description.setTextColor(O7VASTActivity2.FONT_GREY);
            View view3 = this.description;
            if (view3 != null) {
                addView(view3);
            }
            FrameLayout fl = new FrameLayout(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ListItem.3
                @Override // android.widget.FrameLayout, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    View.MeasureSpec.getSize(widthMeasureSpec);
                    View.MeasureSpec.getSize(heightMeasureSpec);
                    int pad2 = ListItem.this.thumb.getMeasuredHeight() / 20;
                    setPadding(0, 0, pad2, pad2);
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            };
            RelativeLayout.LayoutParams params3 = new RelativeLayout.LayoutParams(-2, -2);
            params3.addRule(7, thumbId);
            params3.addRule(8, thumbId);
            fl.setLayoutParams(params3);
            this.time = new TextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ListItem.4
                {
                    setGravity(17);
                }

                @Override // android.widget.TextView, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    View.MeasureSpec.getSize(widthMeasureSpec);
                    View.MeasureSpec.getSize(heightMeasureSpec);
                    int measuredHeight = ListItem.this.thumb.getMeasuredHeight();
                    com.outfit7.funnetworks.util.Logger.debug("==950==", "thumb getMeasuredHeight = %s", (Object) Integer.valueOf(measuredHeight));
                    setTextSize(0, measuredHeight / 6);
                    int pad2 = measuredHeight / 20;
                    setPadding(pad2, 0, pad2, 0);
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            };
            this.time.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.time.setBackgroundColor(DrawableConstants.TRANSPARENT_GRAY);
            this.time.setTextColor(-1);
            View view4 = this.time;
            if (view4 != null) {
                fl.addView(view4);
                if (fl == null) {
                    return;
                }
            }
            addView(fl);
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
            View.MeasureSpec.getSize(heightMeasureSpec);
            this.width = parentWidth;
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
            super.onLayout(changed, left, top, right, bottom);
            if (!changed) {
            }
        }

        void setTitle(String text) {
            this.title.setText(text);
        }

        void setDescription(String text) {
            this.description.setText(text);
        }

        void setDuration(int duration) {
            this.time.setText(O7VASTActivity2.formatInterval(duration * 1000));
        }

        void notifyResize() {
            this.thumb.resetLayoutParams();
        }

        @Override // android.widget.Checkable
        public boolean isChecked() {
            return this.checked;
        }

        @Override // android.widget.Checkable
        public void setChecked(boolean checked) {
            com.outfit7.funnetworks.util.Logger.debug("==950==", "checked = %s", (Object) Boolean.valueOf(checked));
            this.checked = checked;
            setupBgColor();
        }

        @Override // android.widget.Checkable
        public void toggle() {
            this.checked = !this.checked;
            com.outfit7.funnetworks.util.Logger.debug("==950==", "checked = %s", (Object) Boolean.valueOf(this.checked));
            setupBgColor();
        }

        void setupBgColor() {
            if (this.checked) {
                setBackgroundColor(-1118482);
            } else {
                setBackgroundColor(-1);
            }
        }

        void setImageUrl(String url) {
            com.outfit7.funnetworks.util.Logger.debug("==960==", "set image url = %s, this = %s", url, this);
            com.outfit7.funnetworks.util.Logger.debug("==960==", "prev image url = %s", (Object) this.thumbUrl);
            if (this.thumbUrl != null && !this.thumbUrl.equals(url)) {
                resetThumb(this.thumbUrl);
            }
            this.thumbUrl = url;
        }

        void resetThumb(final String url) {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ListItem.5
                @Override // java.lang.Runnable
                public void run() {
                    com.outfit7.funnetworks.util.Logger.debug("==960==", "Resetting image = %s", (Object) url);
                    ListItem.this.thumb.setImageBitmap(null);
                }
            });
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageRequestListener
        public String getImageUrl() {
            return this.thumbUrl;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageRequestListener
        public void setRequestTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageRequestListener
        public boolean deliverImage(final long timestamp, byte[] data) {
            com.outfit7.funnetworks.util.Logger.debug("==960==", "deliverImage 010 = %s", (Object) this);
            if (timestamp != this.timestamp) {
                com.outfit7.funnetworks.util.Logger.debug("==960==", "Stale image delivered");
                return true;
            }
            com.outfit7.funnetworks.util.Logger.debug("==960==", "deliverImage 020 = %s", (Object) this);
            final Bitmap bmp = BitmapFactory.decodeByteArray(data, 0, data.length);
            if (bmp == null) {
                return false;
            }
            com.outfit7.funnetworks.util.Logger.debug("==960==", "deliverImage 030 = %s", (Object) this);
            post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ListItem.6
                @Override // java.lang.Runnable
                public void run() {
                    com.outfit7.funnetworks.util.Logger.debug("==960==", "deliverImage 040 = %s", (Object) ListItem.this);
                    if (timestamp == ListItem.this.timestamp) {
                        if (ListItem.this.thumb.getDrawable() == null || ((BitmapDrawable) ListItem.this.thumb.getDrawable()).getBitmap() == null) {
                            com.outfit7.funnetworks.util.Logger.debug("==960==", "deliverImage 050 = %s", (Object) ListItem.this);
                            ListItem.this.thumb.setImageBitmap(bmp);
                            return;
                        }
                        return;
                    }
                    com.outfit7.funnetworks.util.Logger.debug("==960==", "Stale image not displayed");
                }
            });
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class VideoListAdapter extends ArrayAdapter<String> {
        VideoListAdapter() {
            super(O7VASTActivity2.this, 0);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = O7VASTActivity2.this.new ListItem();
            }
            ListItem view = (ListItem) convertView;
            O7VASTActivity2.this.listItems.add(view);
            view.setTitle(((VastProvider) O7VASTActivity2.this.playList.get(position)).item.title);
            view.setDescription(((VastProvider) O7VASTActivity2.this.playList.get(position)).item.description);
            view.setDuration(((VastProvider) O7VASTActivity2.this.playList.get(position)).item.duration);
            view.setImageUrl(((VastProvider) O7VASTActivity2.this.playList.get(position)).item.thumbnailUrl);
            O7VASTActivity2.this.imageManager.setupImage(view);
            return view;
        }

        @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
            for (ListItem view : O7VASTActivity2.this.listItems) {
                view.notifyResize();
            }
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            if (O7VASTActivity2.this.currVast == null || O7VASTActivity2.this.currVast.canSkip()) {
                return super.isEnabled(position);
            }
            return false;
        }
    }

    private void createListView() {
        this.listView = new ListView(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.10
            {
                setScrollingCacheEnabled(false);
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
            protected void onSizeChanged(int w, int h, int oldw, int oldh) {
                O7VASTActivity2.this.videoListAdapter.notifyDataSetChanged();
                int pos = O7VASTActivity2.this.listView.getCheckedItemPosition();
                if (pos != -1) {
                    O7VASTActivity2.this.listView.smoothScrollToPosition(pos);
                }
            }
        };
        this.listView.setDivider(null);
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.11
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                O7VASTActivity2.this.playOnClick();
            }
        });
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        this.listView.setLayoutParams(params);
        this.listView.setBackgroundColor(-1118482);
        this.listView.setChoiceMode(1);
        FrameLayout frameLayout = this.videoListContent;
        ListView listView = this.listView;
        if (listView != null) {
            frameLayout.addView(listView);
        }
        this.videoListAdapter = new VideoListAdapter();
        this.listView.setAdapter((ListAdapter) this.videoListAdapter);
        populateList();
        this.listView.setItemChecked(0, true);
    }

    private void populateList() {
        for (int i = 0; i < this.playList.size(); i++) {
            this.videoListAdapter.add("video " + i);
        }
    }

    private void createCloseButton() {
        final float CLOSE_BTN_SIZE_PERCENT = Float.parseFloat(getResources().getString(R.string.vg010_header_close_btn_size_frac));
        getResources().getDisplayMetrics();
        final RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(11);
        this.closeButton = new ImageButton(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.12
            private float topMargin;
            private float dr = Float.parseFloat(getResources().getString(R.string.vg010_header_close_btn_right_margin_dp));
            private float dt = Float.parseFloat(getResources().getString(R.string.vg010_header_close_btn_top_margin_dp));
            private boolean useCorrections = Boolean.parseBoolean(getResources().getString(R.string.vg010_header_close_btn_use_corrections));

            @Override // android.widget.ImageView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                int pad = (int) (parentHeight * ((1.0f - CLOSE_BTN_SIZE_PERCENT) / 2.0f));
                setPadding(pad, pad, pad, pad);
                if (this.useCorrections) {
                    Drawable d = getDrawable();
                    int w = d.getIntrinsicWidth();
                    int h = d.getIntrinsicHeight();
                    int dpx = parentHeight - pad;
                    float rw = dpx / w;
                    float rh = dpx / h;
                    params.rightMargin = (int) ((-pad) + (this.dr * rw));
                    this.topMargin = this.dt * rh;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824), View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
            }

            @Override // android.widget.ImageView, android.view.View
            protected void onDraw(Canvas canvas) {
                canvas.save();
                canvas.translate(0.0f, this.topMargin);
                super.onDraw(canvas);
                canvas.restore();
            }
        };
        final PorterDuffColorFilter pressedColorFilter = new PorterDuffColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
        this.closeButton.setOnTouchListener(new View.OnTouchListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.13
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getPointerId(0) != 0) {
                    return true;
                }
                int action = event.getAction();
                int actionCode = action & 255;
                switch (actionCode) {
                    case 0:
                        com.outfit7.funnetworks.util.Logger.debug("==933==", "down");
                        ((ImageView) v).setColorFilter(pressedColorFilter);
                        return false;
                    case 1:
                        com.outfit7.funnetworks.util.Logger.debug("==933==", "up");
                        ((ImageView) v).setColorFilter((ColorFilter) null);
                        return false;
                    case 2:
                    case 4:
                    default:
                        return false;
                    case 3:
                    case 5:
                        com.outfit7.funnetworks.util.Logger.debug("==933==", "cancel");
                        ((ImageView) v).setColorFilter((ColorFilter) null);
                        return false;
                }
            }
        });
        Drawable d = getResources().getDrawable(R.drawable.vg010_close);
        this.closeButton.setImageDrawable(d);
        this.closeButton.setLayoutParams(params);
        this.closeButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.closeButton.setBackgroundColor(0);
        this.closeButton.setVisibility(0);
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.14
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (O7VASTActivity2.this.currVast == null || O7VASTActivity2.this.currVast.canSkip()) {
                    O7VASTActivity2.this.reportClose();
                    O7VASTActivity2.this.setResult(-1);
                    O7VASTActivity2.this.finish();
                }
            }
        });
        RelativeLayout relativeLayout = this.header;
        ImageButton imageButton = this.closeButton;
        if (imageButton != null) {
            relativeLayout.addView(imageButton);
        }
    }

    private void createHeaderText() {
        final float HEADER_FONT_SIZE_PERCENT = Float.parseFloat(getResources().getString(R.string.vg010_header_font_size_frac));
        final DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        final boolean shouldCenterHorizontal = Boolean.parseBoolean(getResources().getString(R.string.vg010_header_text_centered));
        params.addRule(shouldCenterHorizontal ? 14 : 9);
        params.addRule(15);
        TextView text = new TextView(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.15
            private float dyFrac;

            {
                setGravity((shouldCenterHorizontal ? 1 : 3) | 16);
                this.dyFrac = Float.parseFloat(getResources().getString(R.string.vg010_header_font_dy));
            }

            @Override // android.widget.TextView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                setTextSize(0, (int) (parentHeight * HEADER_FONT_SIZE_PERCENT));
                RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) getLayoutParams();
                if (!shouldCenterHorizontal) {
                    params2.leftMargin = (int) (15.0f * displayMetrics.density);
                }
                super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
                if (Boolean.parseBoolean(getResources().getString(R.string.vg010_header_use_text_shadow))) {
                    float dpShadowValue = 1.0f * displayMetrics.density;
                    setShadowLayer(2.0f * dpShadowValue, 0.0f, dpShadowValue, Color.parseColor(getResources().getString(R.string.vg010_header_text_shadow_color)));
                }
            }

            @Override // android.widget.TextView, android.view.View
            protected void onDraw(Canvas canvas) {
                canvas.save();
                float dy = getHeight() * this.dyFrac;
                canvas.translate(0.0f, dy);
                super.onDraw(canvas);
                canvas.restore();
            }
        };
        text.setLayoutParams(params);
        text.setText(getResources().getString(R.string.VIDEOS));
        if (Boolean.parseBoolean(getResources().getString(R.string.vg010_header_font_is_bold))) {
            text.setTypeface(null, 1);
        }
        try {
            String fontFile = getResources().getString(R.string.vg010_header_font_file);
            if (fontFile != null && !fontFile.isEmpty()) {
                Typeface typeface = Typeface.createFromAsset(getAssets(), fontFile);
                text.setTypeface(typeface);
            }
        } catch (Exception e) {
        }
        text.setTextColor(getResources().getColor(R.color.vg010_header_text_colour));
        RelativeLayout relativeLayout = this.header;
        if (text != null) {
            relativeLayout.addView(text);
        }
    }

    private void createToolBar() {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(12);
        this.toolBar = new ToolBarLayout();
        this.toolBar.initTimer();
        this.toolBar.setLayoutParams(params);
        RelativeLayout relativeLayout = this.videoContainer;
        ToolBarLayout toolBarLayout = this.toolBar;
        if (toolBarLayout != null) {
            relativeLayout.addView(toolBarLayout);
        }
        createFullScreenButtons();
        createPlayPauseButtons();
        createSeekBar();
        createProgressBar();
        createCounters();
        createCCBtn();
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class O7ProgressBar extends ProgressBar {
        O7ProgressBar() {
            super(O7VASTActivity2.this);
        }

        void darken() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.O7ProgressBar.1
                @Override // java.lang.Runnable
                public void run() {
                    View parent = (View) O7ProgressBar.this.getParent();
                    parent.setBackgroundColor(-587202560);
                }
            });
        }

        void show(final boolean darken) {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.O7ProgressBar.2
                @Override // java.lang.Runnable
                public void run() {
                    View parent = (View) O7ProgressBar.this.getParent();
                    parent.setVisibility(0);
                    if (!darken) {
                        parent.setBackgroundColor(0);
                    } else {
                        parent.setBackgroundColor(-587202560);
                    }
                }
            });
        }

        void hide() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.O7ProgressBar.3
                @Override // java.lang.Runnable
                public void run() {
                    View parent = (View) O7ProgressBar.this.getParent();
                    parent.setVisibility(8);
                }
            });
        }
    }

    private void createProgressBar() {
        RelativeLayout rl = new RelativeLayout(this);
        rl.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.progressBar = new O7ProgressBar();
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
        params.addRule(13);
        this.progressBar.setLayoutParams(params);
        O7ProgressBar o7ProgressBar = this.progressBar;
        if (o7ProgressBar != null) {
            rl.addView(o7ProgressBar);
        }
        RelativeLayout relativeLayout = this.videoContainer;
        if (rl != null) {
            relativeLayout.addView(rl);
        }
        this.progressBar.hide();
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class DefPadImageButton extends ImageButton {
        DefPadImageButton() {
            super(O7VASTActivity2.this);
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int pad = (int) (10.0f * displayMetrics.density);
            setPadding(pad, pad, pad, pad);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            setLayoutParams(params);
        }
    }

    private void createFullScreenButtons() {
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(11);
        FrameLayout fl = new FrameLayout(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.16
            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) getLayoutParams();
                params2.width = parentHeight;
                params2.height = parentHeight;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(parentWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
            }
        };
        fl.setLayoutParams(params);
        fl.setId(FULL_SCREEN_BTN);
        this.enterFullScreenButton = new DefPadImageButton();
        Drawable d = getResources().getDrawable(R.drawable.vg010_fullscreen);
        ((BitmapDrawable) d).setFilterBitmap(true);
        this.enterFullScreenButton.setImageDrawable(d);
        this.enterFullScreenButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.enterFullScreenButton.setBackgroundColor(0);
        this.enterFullScreenButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.17
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity2.this.toggleFullScreen();
                O7VASTActivity2.this.toolBar.enableTimer();
            }
        });
        ImageButton imageButton = this.enterFullScreenButton;
        if (imageButton != null) {
            fl.addView(imageButton);
        }
        this.exitFullScreenButton = new DefPadImageButton();
        Drawable d2 = getResources().getDrawable(R.drawable.vg010_exitfullscreen);
        ((BitmapDrawable) d2).setFilterBitmap(true);
        this.exitFullScreenButton.setImageDrawable(d2);
        this.exitFullScreenButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.exitFullScreenButton.setBackgroundColor(0);
        this.exitFullScreenButton.setVisibility(8);
        this.exitFullScreenButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.18
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity2.this.toggleFullScreen();
                O7VASTActivity2.this.toolBar.enableTimer();
            }
        });
        ImageButton imageButton2 = this.exitFullScreenButton;
        if (imageButton2 != null) {
            fl.addView(imageButton2);
        }
        ToolBarLayout toolBarLayout = this.toolBar;
        if (fl != null) {
            toolBarLayout.addView(fl);
        }
    }

    private void hidePlayPauseBtn() {
        int i = this.playPauseButtonsShown;
        this.playPauseButtonsShown = i - 1;
        if (i == 0) {
            ((View) this.playButton.getParent()).setVisibility(4);
        }
    }

    private void showPlayPauseBtn() {
        int i = this.playPauseButtonsShown + 1;
        this.playPauseButtonsShown = i;
        if (i == 0) {
            ((View) this.playButton.getParent()).setVisibility(0);
        }
    }

    private void createPlayPauseButtons() {
        FrameLayout fl = new FrameLayout(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.19
            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) getLayoutParams();
                params.width = parentHeight;
                params.height = parentHeight;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(parentWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
            }
        };
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(9);
        fl.setLayoutParams(params);
        fl.setId(PLAY_BTN);
        this.playButton = new DefPadImageButton();
        Drawable d = getResources().getDrawable(R.drawable.vg010_play);
        ((BitmapDrawable) d).setFilterBitmap(true);
        this.playButton.setImageDrawable(d);
        this.playButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.playButton.setBackgroundColor(0);
        this.playButton.setVisibility(8);
        this.playButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.20
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity2.this.resumePlayback();
                O7VASTActivity2.this.reportResume();
                O7VASTActivity2.this.toolBar.enableTimer();
            }
        });
        View view = this.playButton;
        if (view != null) {
            fl.addView(view);
        }
        this.pauseButton = new DefPadImageButton();
        Drawable d2 = getResources().getDrawable(R.drawable.vg010_pause);
        ((BitmapDrawable) d2).setFilterBitmap(true);
        this.pauseButton.setImageDrawable(d2);
        this.pauseButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.pauseButton.setBackgroundColor(0);
        this.pauseButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.21
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity2.this.clickZone.performClick();
                O7VASTActivity2.this.toolBar.enableTimer();
            }
        });
        View view2 = this.pauseButton;
        if (view2 != null) {
            fl.addView(view2);
        }
        this.replayButton = new DefPadImageButton();
        Drawable d3 = getResources().getDrawable(R.drawable.vg010_reload);
        ((BitmapDrawable) d3).setFilterBitmap(true);
        this.replayButton.setImageDrawable(d3);
        this.replayButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.replayButton.setBackgroundColor(0);
        this.replayButton.setVisibility(8);
        this.replayButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.22
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VASTActivity2.this.replay();
                O7VASTActivity2.this.toolBar.enableTimer();
            }
        });
        View view3 = this.replayButton;
        if (view3 != null) {
            fl.addView(view3);
        }
        ToolBarLayout toolBarLayout = this.toolBar;
        if (fl != null) {
            toolBarLayout.addView(fl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replay() {
        this.currVast.initStatsOnReplay();
        seekTo(0);
        resumePlayback();
        this.mediaPlayer.ccAllowed = true;
        this.toolBar.enableTimer();
    }

    private void createSeekBar() {
        FrameLayout fl = new FrameLayout(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.23
            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) getLayoutParams();
                params.height = parentHeight;
                super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
            }
        };
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(0, DURATION);
        params.addRule(1, CURRENT);
        params.addRule(15);
        fl.setLayoutParams(params);
        this.seekBar = new SeekBar(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.24
            @Override // android.view.View
            protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
                super.onLayout(changed, left, top, right, bottom);
                O7VASTActivity2.this.createSeekBarButtons(bottom - top);
            }
        };
        this.seekBar.setId(SEEK_BAR);
        this.seekBar.setOnSeekBarChangeListener(this);
        View view = this.seekBar;
        if (view != null) {
            fl.addView(view);
        }
        this.disabledSeekBar = new View(this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.25
            {
                setVisibility(8);
                setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.25.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                    }
                });
            }
        };
        View view2 = this.disabledSeekBar;
        if (view2 != null) {
            fl.addView(view2);
        }
        ToolBarLayout toolBarLayout = this.toolBar;
        if (fl != null) {
            toolBarLayout.addView(fl);
        }
        createSeekBarDrawable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createSeekBarButtons(int radius) {
        if (this.currSeekBarThumb == null || this.currSeekBarThumb.getBitmap().getWidth() != radius) {
            Bitmap b = ((BitmapDrawable) getResources().getDrawable(R.drawable.vg010_progress)).getBitmap();
            Bitmap bitmapResized = Bitmap.createScaledBitmap(b, radius, radius, true);
            this.seekBarProgressBtn = new BitmapDrawable(getResources(), bitmapResized);
            if (!this.isTrackingTouch) {
                this.currSeekBarThumb = this.seekBarProgressBtn;
            }
            Bitmap b2 = ((BitmapDrawable) getResources().getDrawable(R.drawable.vg010_progress_press)).getBitmap();
            Bitmap bitmapResized2 = Bitmap.createScaledBitmap(b2, radius, radius, true);
            this.seekBarProgressPressedBtn = new BitmapDrawable(getResources(), bitmapResized2);
            if (this.isTrackingTouch) {
                this.currSeekBarThumb = this.seekBarProgressPressedBtn;
            }
            this.seekBar.setPadding(radius / 2, 0, radius / 2, 0);
            this.seekBar.setThumb(this.currSeekBarThumb);
        }
    }

    private void createSeekBarDrawable() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int padbg = (int) (5.0f * displayMetrics.density);
        int padother = (Build.VERSION.SDK_INT < 23 || !vgData.useAndroid6SeekBarFix) ? padbg : 0;
        LayerDrawable ld = new LayerDrawable(new Drawable[]{new InsetDrawable((Drawable) new ColorDrawable(-15263977), 0, padbg, 0, padbg), new ClipDrawable(new InsetDrawable((Drawable) new ColorDrawable(-10855846), 0, padother, 0, padother), 3, 1), new ClipDrawable(new InsetDrawable((Drawable) new ColorDrawable(-2289663), 0, padother, 0, padother), 3, 1)});
        ld.setId(0, android.R.id.background);
        ld.setId(1, android.R.id.secondaryProgress);
        ld.setId(2, android.R.id.progress);
        this.seekBar.setProgressDrawable(ld);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class CounterTextView extends TextView {
        public CounterTextView(Context ctx) {
            super(ctx);
            setGravity(17);
            setTextColor(-1);
            setPadding(0, 0, 0, 0);
            setMinLines(1);
            setMaxLines(1);
        }

        @Override // android.widget.TextView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            View.MeasureSpec.getSize(widthMeasureSpec);
            int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
            float h = parentHeight / 2.2f;
            setTextSize(0, (int) (0.9f * h));
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (2.5f * h), 1073741824), heightMeasureSpec);
        }
    }

    private void createCounters() {
        this.duration = new CounterTextView(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(0, 1232);
        params.addRule(15);
        this.duration.setLayoutParams(params);
        this.duration.setId(DURATION);
        ToolBarLayout toolBarLayout = this.toolBar;
        TextView textView = this.duration;
        if (textView != null) {
            toolBarLayout.addView(textView);
        }
        this.current = new CounterTextView(this);
        RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-1, -1);
        params2.addRule(1, PLAY_BTN);
        params2.addRule(15);
        this.current.setLayoutParams(params2);
        this.current.setId(CURRENT);
        ToolBarLayout toolBarLayout2 = this.toolBar;
        TextView textView2 = this.current;
        if (textView2 != null) {
            toolBarLayout2.addView(textView2);
        }
    }

    private void createCCBtn() {
        this.ccBtn = new DefPadImageButton() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.26
            {
                Drawable d = getResources().getDrawable(R.drawable.vg010_subtitles);
                ((BitmapDrawable) d).setFilterBitmap(true);
                setImageDrawable(d);
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                params.addRule(0, O7VASTActivity2.FULL_SCREEN_BTN);
                setLayoutParams(params);
                setId(1232);
                setScaleType(ImageView.ScaleType.CENTER_CROP);
                setBackgroundColor(0);
                setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.26.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        O7VASTActivity2.this.toolBar.showCCSelector();
                    }
                });
            }

            @Override // android.widget.ImageView, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
                int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) getLayoutParams();
                params.width = parentHeight;
                params.height = parentHeight;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(parentWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
            }
        };
        ToolBarLayout toolBarLayout = this.toolBar;
        DefPadImageButton defPadImageButton = this.ccBtn;
        if (defPadImageButton != null) {
            toolBarLayout.addView(defPadImageButton);
        }
    }

    private class NextVideoTextView extends TextView {
        public NextVideoTextView(Context ctx) {
            super(ctx);
        }

        @Override // android.widget.TextView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            View.MeasureSpec.getSize(widthMeasureSpec);
            int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
            setTextSize(0, (int) (parentHeight * 0.6f));
            super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(parentHeight, 1073741824));
        }
    }

    private class ToolBarLayout extends RelativeLayout {
        private boolean autoHideDisabled;
        private FrameLayout ccBgnd;
        private CCListView ccList;
        private boolean disabled;
        DisplayMetrics displayMetrics;
        private Timer timer;
        int toolBarHeight;
        private ExecutorService tpool;
        private boolean useTimer;

        public ToolBarLayout() {
            super(O7VASTActivity2.this);
            this.displayMetrics = getResources().getDisplayMetrics();
            this.toolBarHeight = (int) (50.0f * this.displayMetrics.density);
            this.tpool = Executors.newFixedThreadPool(1);
            Drawable d = getResources().getDrawable(R.drawable.vg010_gradient);
            setBackgroundDrawable(d);
            setId(O7VASTActivity2.TOOL_BAR);
        }

        @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
            super.onLayout(changed, left, top, right, bottom);
            if (changed) {
                if (right - left < 1024) {
                    O7VASTActivity2.this.duration.setVisibility(8);
                } else {
                    O7VASTActivity2.this.duration.setVisibility(0);
                }
            }
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            View.MeasureSpec.getSize(widthMeasureSpec);
            View.MeasureSpec.getSize(heightMeasureSpec);
            super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.toolBarHeight, 1073741824));
        }

        void initTimer() {
            this.useTimer = true;
        }

        void show() {
            show(true);
        }

        protected void finalize() {
            this.tpool.shutdownNow();
        }

        void show(final boolean useTimerThisTime) {
            this.tpool.execute(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (useTimerThisTime) {
                                ToolBarLayout.this.enableTimer();
                            }
                            ToolBarLayout.this.setVisibility(0);
                            O7VASTActivity2.this.subFrame.setBottomMargin(ToolBarLayout.this.getHeight());
                        }
                    });
                }
            });
        }

        void hide() {
            this.tpool.execute(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.2

                /* JADX INFO: renamed from: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$ToolBarLayout$2$1C, reason: invalid class name */
                /* JADX INFO: loaded from: classes2.dex */
                class C1C {
                    int h;
                    int top;

                    C1C() {
                        this.top = ToolBarLayout.this.getTop();
                        this.h = ToolBarLayout.this.getHeight();
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    final C1C c = new C1C();
                    int dh = c.h / 10;
                    for (int i = 0; i < 10 && c.h > 0; i++) {
                        c.top += dh;
                        O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) ToolBarLayout.this.getLayoutParams();
                                params.topMargin = c.top;
                                params.addRule(12, 0);
                                ToolBarLayout.this.setLayoutParams(params);
                            }
                        });
                        try {
                            Thread.sleep(25L);
                        } catch (InterruptedException e) {
                        }
                    }
                    O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ToolBarLayout.this.setVisibility(4);
                            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) ToolBarLayout.this.getLayoutParams();
                            params.topMargin = 0;
                            params.addRule(12);
                            ToolBarLayout.this.setLayoutParams(params);
                            O7VASTActivity2.this.subFrame.setBottomMargin(0);
                        }
                    });
                }
            });
        }

        void enable() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.this.disabledSeekBar.setVisibility(8);
                    ToolBarLayout.this.disabled = false;
                }
            });
        }

        void disable() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.4
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.this.disabledSeekBar.setVisibility(0);
                    ToolBarLayout.this.disabled = true;
                }
            });
        }

        void enableTimer() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.5
                @Override // java.lang.Runnable
                public void run() {
                    if (ToolBarLayout.this.timer != null) {
                        ToolBarLayout.this.timer.cancel();
                    }
                    if (ToolBarLayout.this.useTimer) {
                        ToolBarLayout.this.timer = new Timer();
                        ToolBarLayout.this.timer.schedule(new TimerTask() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.5.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                if (!O7VASTActivity2.this.isPaused && !ToolBarLayout.this.disabled && !ToolBarLayout.this.autoHideDisabled) {
                                    ToolBarLayout.this.hide();
                                }
                            }
                        }, O7VASTActivity2.vgData.settings.toolBarHideDelaySeconds * 1000);
                    }
                }
            });
        }

        void disableTimer() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.6
                @Override // java.lang.Runnable
                public void run() {
                    if (ToolBarLayout.this.timer != null) {
                        ToolBarLayout.this.timer.cancel();
                    }
                    ToolBarLayout.this.timer = null;
                }
            });
        }

        void enableAutoHide() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.7
                @Override // java.lang.Runnable
                public void run() {
                    ToolBarLayout.this.autoHideDisabled = false;
                }
            });
        }

        void disableAutoHide() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.8
                @Override // java.lang.Runnable
                public void run() {
                    ToolBarLayout.this.autoHideDisabled = true;
                }
            });
        }

        /* JADX INFO: loaded from: classes3.dex */
        private class CCListItem extends LinearLayout {
            private ImageView cb;
            private boolean checked;
            private int isUser;
            private int pos;

            /* JADX INFO: renamed from: tv, reason: collision with root package name */
            private TextView f2671tv;

            CCListItem() {
                super(O7VASTActivity2.this);
                this.isUser = 1;
                this.cb = new ImageView(O7VASTActivity2.this);
                this.f2671tv = new TextView(O7VASTActivity2.this);
                this.f2671tv.setGravity(19);
                float textSize = Math.min(ToolBarLayout.this.displayMetrics.widthPixels, ToolBarLayout.this.displayMetrics.heightPixels) / 28.0f;
                this.f2671tv.setTextSize(0, textSize);
                this.f2671tv.setTextColor(-1);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams((int) (textSize * 1.5f), (int) (textSize * 1.5f));
                this.cb.setLayoutParams(params);
                ImageView imageView = this.cb;
                if (imageView != null) {
                    addView(imageView);
                }
                TextView textView = this.f2671tv;
                if (textView != null) {
                    addView(textView);
                }
                setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.CCListItem.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        if (!CCListItem.this.checked) {
                            CCListItem.this.setChecked(true);
                        }
                    }
                });
                this.cb.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }

            public boolean isChecked() {
                return this.checked;
            }

            public void setChecked(boolean checked) {
                this.checked = checked;
                if (checked && this.isUser > 0) {
                    ToolBarLayout.this.ccList.setChecked(this.pos);
                    ToolBarLayout.this.hideCCSelector();
                }
                setupState();
            }

            public void toggle() {
            }

            void setText(String text) {
                this.f2671tv.setText(text);
            }

            void setupState() {
                if (this.checked) {
                    Drawable d = getResources().getDrawable(android.R.drawable.checkbox_on_background);
                    this.cb.setImageDrawable(d);
                    this.f2671tv.setTextColor(-1);
                } else {
                    Drawable d2 = getResources().getDrawable(android.R.drawable.checkbox_off_background);
                    this.cb.setImageDrawable(d2);
                    this.f2671tv.setTextColor(-7829368);
                }
            }

            public void setCheckedFromAdapter(boolean checked) {
                this.isUser--;
                try {
                    setChecked(checked);
                } finally {
                    this.isUser++;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getCCPref() {
            SharedPreferences prefs = O7VASTActivity2.this.getSharedPreferences("com.outfit7.vg", 0);
            return prefs.getString("preferred-cc", null);
        }

        /* JADX INFO: loaded from: classes3.dex */
        private class CCAdapter extends ArrayAdapter<String> {
            private int checked;
            private List<String> codes;
            private boolean isUser;

            CCAdapter() {
                super(O7VASTActivity2.this, 0);
                this.isUser = true;
            }

            void setup(Set<String> langs) {
                clear();
                this.codes = new ArrayList();
                int res = O7VASTActivity2.this.getResources().getIdentifier("None", SchemaSymbols.ATTVAL_STRING, O7VASTActivity2.this.getPackageName());
                if (res != 0) {
                    add(O7VASTActivity2.this.getResources().getString(res));
                }
                for (String lang : langs) {
                    int res2 = O7VASTActivity2.this.getResources().getIdentifier(lang, SchemaSymbols.ATTVAL_STRING, O7VASTActivity2.this.getPackageName());
                    if (res2 != 0) {
                        add(O7VASTActivity2.this.getResources().getString(res2));
                        this.codes.add(lang);
                    }
                }
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = ToolBarLayout.this.new CCListItem();
                }
                CCListItem view = (CCListItem) convertView;
                view.setText(getItem(position));
                view.pos = position;
                view.setCheckedFromAdapter(this.checked == position);
                return view;
            }

            void setChecked(int checked) {
                this.checked = checked;
                notifyDataSetChanged();
                if (checked == 0) {
                    O7VASTActivity2.this.ccManager.disableSubtitles(O7VASTActivity2.this.currVast);
                    if (this.isUser) {
                        clearCCPref();
                        O7VASTActivity2.this.reportCCOff();
                        return;
                    }
                    return;
                }
                O7VASTActivity2.this.ccManager.getSubtitles(this.codes.get(checked - 1), O7VASTActivity2.this.currVast);
                if (this.isUser) {
                    storeCCPref(this.codes.get(checked - 1));
                    O7VASTActivity2.this.reportCCOn();
                }
            }

            private void clearCCPref() {
                SharedPreferences prefs = O7VASTActivity2.this.getSharedPreferences("com.outfit7.vg", 0);
                SharedPreferences.Editor editor = prefs.edit();
                editor.remove("preferred-cc");
                editor.apply();
            }

            private void storeCCPref(String cc) {
                SharedPreferences prefs = O7VASTActivity2.this.getSharedPreferences("com.outfit7.vg", 0);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("preferred-cc", cc);
                editor.apply();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPreferredCC() {
                this.isUser = false;
                try {
                    String cc = ToolBarLayout.this.getCCPref();
                    if (cc == null) {
                        setChecked(0);
                    } else {
                        int i = this.codes.indexOf(cc);
                        if (i >= 0) {
                            setChecked(i + 1);
                        }
                    }
                } finally {
                    this.isUser = true;
                }
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        private class CCListView extends ListView {
            private CCAdapter ccAdapter;

            CCListView() {
                super(O7VASTActivity2.this);
                CCAdapter cCAdapter = ToolBarLayout.this.new CCAdapter();
                this.ccAdapter = cCAdapter;
                setAdapter((ListAdapter) cCAdapter);
                setChoiceMode(1);
                setBackgroundColor(-587202560);
                setScrollingCacheEnabled(false);
            }

            void setChecked(int checked) {
                this.ccAdapter.setChecked(checked);
            }

            void reset() {
                if (O7VASTActivity2.this.currVast.item != null && O7VASTActivity2.this.currVast.item.subtitles != null) {
                    ToolBarLayout.this.ccList.setup(O7VASTActivity2.this.currVast.item.subtitles.keySet());
                }
            }

            void setup(Set<String> langs) {
                this.ccAdapter.setup(langs);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setPreferredCC() {
                this.ccAdapter.setPreferredCC();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showCCSelector() {
            if ((this.ccList == null || !this.ccList.isShown()) && !this.disabled && O7VASTActivity2.this.currVast != null && O7VASTActivity2.this.currVast.item != null && O7VASTActivity2.this.currVast.item.subtitles != null && O7VASTActivity2.this.mediaPlayer.ccAllowed) {
                this.ccBgnd = new FrameLayout(O7VASTActivity2.this);
                this.ccBgnd.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.ccBgnd.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ToolBarLayout.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        ToolBarLayout.this.hideCCSelector();
                    }
                });
                RelativeLayout relativeLayout = O7VASTActivity2.this.videoContainer;
                FrameLayout frameLayout = this.ccBgnd;
                if (frameLayout != null) {
                    relativeLayout.addView(frameLayout);
                }
                if (this.ccList == null) {
                    this.ccList = new CCListView();
                    this.ccList.setup(O7VASTActivity2.this.currVast.item.subtitles.keySet());
                    Rect ccrect = new Rect();
                    O7VASTActivity2.this.ccBtn.getGlobalVisibleRect(ccrect);
                    Rect vcrect = new Rect();
                    O7VASTActivity2.this.videoContainer.getGlobalVisibleRect(vcrect);
                    int rightMargin = vcrect.right - ccrect.right;
                    int width = (int) (Math.min(this.displayMetrics.widthPixels, this.displayMetrics.heightPixels) / 2.0f);
                    FrameLayout fl = new FrameLayout(O7VASTActivity2.this);
                    RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width, -2);
                    params.addRule(2, O7VASTActivity2.TOOL_BAR);
                    params.addRule(11);
                    params.rightMargin = rightMargin;
                    fl.setLayoutParams(params);
                    View view = this.ccList;
                    if (view != null) {
                        fl.addView(view);
                    }
                }
                this.ccList.setPreferredCC();
                RelativeLayout relativeLayout2 = O7VASTActivity2.this.videoContainer;
                View view2 = (View) this.ccList.getParent();
                if (view2 != null) {
                    relativeLayout2.addView(view2);
                }
                O7VASTActivity2.this.toolBar.show();
                O7VASTActivity2.this.toolBar.disableAutoHide();
                O7VASTActivity2.this.ccBtn.setEnabled(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void hideCCSelector() {
            if (this.ccList != null && this.ccList.isShown()) {
                O7VASTActivity2.this.toolBar.enableAutoHide();
                O7VASTActivity2.this.toolBar.enableTimer();
                O7VASTActivity2.this.videoContainer.removeView((View) this.ccList.getParent());
                O7VASTActivity2.this.videoContainer.removeView(this.ccBgnd);
                this.ccBgnd.setOnClickListener(null);
                O7VASTActivity2.this.ccBtn.setEnabled(true);
            }
        }

        void enableCCBtn() {
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) O7VASTActivity2.this.ccBtn.getLayoutParams();
            params.addRule(0, O7VASTActivity2.FULL_SCREEN_BTN);
            O7VASTActivity2.this.ccBtn.setLayoutParams(params);
            O7VASTActivity2.this.ccBtn.setVisibility(0);
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) O7VASTActivity2.this.duration.getLayoutParams();
            params2.addRule(0, 1232);
            O7VASTActivity2.this.duration.setLayoutParams(params2);
        }

        void disableCCBtn() {
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) O7VASTActivity2.this.ccBtn.getLayoutParams();
            params.addRule(0, 0);
            O7VASTActivity2.this.ccBtn.setLayoutParams(params);
            O7VASTActivity2.this.ccBtn.setVisibility(8);
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) O7VASTActivity2.this.duration.getLayoutParams();
            params2.addRule(0, O7VASTActivity2.FULL_SCREEN_BTN);
            O7VASTActivity2.this.duration.setLayoutParams(params2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getAdEndCardDurationSeconds() {
        if (this.currVast == null || this.currVast.getPlayer().closeUponCompletion()) {
            return 0L;
        }
        return vgData.settings.adEndCardDurationSeconds;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class AdInfoLayout extends RelativeLayout {
        private static final long COUNTDOWN_PERIOD_MILLIS = 1000;
        private ScheduledFuture countDownTimer;
        DisplayMetrics displayMetrics;
        int height;
        private String nextVideoIn;
        private String seconds;
        private TextView text;
        private long tmEnabled;

        public AdInfoLayout() {
            super(O7VASTActivity2.this);
            this.displayMetrics = getResources().getDisplayMetrics();
            this.height = (int) (30.0f * this.displayMetrics.density);
            this.nextVideoIn = getResources().getString(R.string.Next_video_in);
            this.seconds = getResources().getString(R.string.seconds);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -1);
            params.addRule(5, O7VASTActivity2.VC_ID);
            params.addRule(7, O7VASTActivity2.VC_ID);
            setLayoutParams(params);
            positionUnderVC();
            setup();
        }

        private void setup() {
            this.text = new NextVideoTextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.1
                {
                    O7VASTActivity2 o7VASTActivity2 = O7VASTActivity2.this;
                    setGravity(19);
                }

                @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.NextVideoTextView, android.widget.TextView, android.view.View
                protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                    int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
                    RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) getLayoutParams();
                    params.leftMargin = (int) (parentHeight * 0.2f);
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            };
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -1);
            params.addRule(9);
            params.addRule(15);
            this.text.setLayoutParams(params);
            TextView textView = this.text;
            if (textView != null) {
                addView(textView);
            }
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            View.MeasureSpec.getSize(widthMeasureSpec);
            View.MeasureSpec.getSize(heightMeasureSpec);
            super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.height, 1073741824));
        }

        void show() {
            createCountDownTimer();
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    AdInfoLayout.this.setVisibility(0);
                }
            });
        }

        void hide() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    AdInfoLayout.this.setVisibility(8);
                }
            });
        }

        void positionAtBottomOfVC() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.4
                @Override // java.lang.Runnable
                public void run() {
                    RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) AdInfoLayout.this.getLayoutParams();
                    params.addRule(3, 0);
                    params.addRule(8, O7VASTActivity2.VC_ID);
                    Drawable d = AdInfoLayout.this.getResources().getDrawable(R.drawable.vg010_gradient);
                    AdInfoLayout.this.setBackgroundDrawable(d);
                }
            });
        }

        void positionUnderVC() {
            if (O7VASTActivity2.this.disableVGOnAds()) {
                O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.5
                    @Override // java.lang.Runnable
                    public void run() {
                        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) AdInfoLayout.this.getLayoutParams();
                        params.addRule(3, O7VASTActivity2.VC_ID);
                        params.addRule(8, 0);
                        AdInfoLayout.this.setBackgroundDrawable(null);
                    }
                });
            } else {
                positionAtBottomOfVC();
            }
        }

        void setTime(long t) {
            setTime(O7VASTActivity2.formatInterval((O7VASTActivity2.this.getAdEndCardDurationSeconds() * 1000) + t));
        }

        void setTime(final String t) {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.6
                @Override // java.lang.Runnable
                public void run() {
                    AdInfoLayout.this.text.setText(AdInfoLayout.this.nextVideoIn + " - " + t + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + AdInfoLayout.this.seconds);
                }
            });
        }

        private void createCountDownTimer() {
            O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.7
                @Override // java.lang.Runnable
                public void run() {
                    if (AdInfoLayout.this.countDownTimer == null) {
                        AdInfoLayout.this.countDownTimer = O7VASTActivity2.this.timer.scheduleAtFixedRate(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdInfoLayout.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (AdInfoLayout.this.tmEnabled != 0) {
                                    long now = System.currentTimeMillis();
                                    long dt = (AdInfoLayout.this.tmEnabled - now) - 500;
                                    if (dt < (-(O7VASTActivity2.this.getAdEndCardDurationSeconds() + 1)) * 1000) {
                                        AdInfoLayout.this.disableCountDownTimer();
                                    } else {
                                        AdInfoLayout.this.setTime(dt);
                                    }
                                }
                            }
                        }, 0L, 1000L, TimeUnit.MILLISECONDS);
                    }
                }
            });
        }

        void enableCountDownTimer() {
            this.tmEnabled = System.currentTimeMillis();
        }

        void disableCountDownTimer() {
            this.tmEnabled = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean disableVGOnAds() {
        return !vgData.settings.enableVideosWhilePlayingAd;
    }

    private void createNextVideoCountdown() {
        this.nextVideoCountdown = new AdInfoLayout();
    }

    private class CallToAction extends RelativeLayout {
        private Condition cond;
        Button download;
        private Lock lock;
        ImageButton play;
        View space010;
        View space020;
        View space030;
        TextView title;
        TextView upNext;

        public CallToAction() {
            super(O7VASTActivity2.this);
            this.lock = new ReentrantLock();
            this.cond = this.lock.newCondition();
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            setLayoutParams(params);
            setVisibility(8);
            setBackgroundColor(-587202560);
            setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                }
            });
            this.space010 = new View(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.2
                {
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(10);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    setId(1113);
                }
            };
            View view = this.space010;
            if (view != null) {
                addView(view);
            }
            this.upNext = new TextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.3
                {
                    setGravity(17);
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(3, 1113);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    setTextColor(-1);
                    setId(1111);
                    setMinLines(1);
                    setMaxLines(2);
                    setEllipsize(TextUtils.TruncateAt.END);
                }
            };
            this.upNext.setText(getResources().getString(R.string.Up_next));
            TextView textView = this.upNext;
            if (textView != null) {
                addView(textView);
            }
            this.space020 = new View(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.4
                {
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(3, 1111);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    setId(1114);
                }
            };
            View view2 = this.space020;
            if (view2 != null) {
                addView(view2);
            }
            this.title = new TextView(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.5
                {
                    setGravity(17);
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(3, 1114);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    setTextColor(-1);
                    setId(1112);
                    setMinLines(1);
                    setMaxLines(2);
                    setEllipsize(TextUtils.TruncateAt.END);
                }
            };
            TextView textView2 = this.title;
            if (textView2 != null) {
                addView(textView2);
            }
            this.space030 = new View(O7VASTActivity2.this) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.6
                {
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(3, 1112);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    setId(1115);
                }
            };
            View view3 = this.space030;
            if (view3 != null) {
                addView(view3);
            }
            this.play = new ImageButton() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.1O7ImageButton
                {
                    O7VASTActivity2 o7VASTActivity2 = O7VASTActivity2.this;
                    setBackgroundColor(0);
                    setScaleType(ImageView.ScaleType.CENTER_CROP);
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(3, 1115);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    Drawable d = getResources().getDrawable(R.drawable.vg010_play);
                    ((BitmapDrawable) d).setFilterBitmap(true);
                    setImageDrawable(d);
                    setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.1O7ImageButton.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                            O7VASTActivity2.this.playNext();
                        }
                    });
                }
            };
            ImageButton imageButton = this.play;
            if (imageButton != null) {
                addView(imageButton);
            }
            this.download = new Button() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.1BgndImageButton
                {
                    O7VASTActivity2 o7VASTActivity2 = O7VASTActivity2.this;
                    setBackgroundColor(0);
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(3, 1115);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    Drawable d = getResources().getDrawable(R.drawable.vg010_btnbgnd);
                    setBackgroundDrawable(d);
                    setText("DOWNLOAD");
                    setTextColor(-1);
                    setVisibility(8);
                }
            };
            Button button = this.download;
            if (button != null) {
                addView(button);
            }
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int parentWidth = View.MeasureSpec.getSize(widthMeasureSpec);
            int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
            int parentWidthMode = View.MeasureSpec.getMode(widthMeasureSpec);
            int parentHeightMode = View.MeasureSpec.getMode(heightMeasureSpec);
            com.outfit7.funnetworks.util.Logger.debug("==980==", "parentWidth = %s", (Object) Integer.valueOf(parentWidth));
            com.outfit7.funnetworks.util.Logger.debug("==980==", "parentWidthMode = %s", (Object) Integer.valueOf(parentWidthMode));
            com.outfit7.funnetworks.util.Logger.debug("==980==", "parentHeight = %s", (Object) Integer.valueOf(parentHeight));
            com.outfit7.funnetworks.util.Logger.debug("==980==", "parentHeightMode = %s", (Object) Integer.valueOf(parentHeightMode));
            this.upNext.setTextSize(0, parentHeight / 15.0f);
            this.title.setTextSize(0, parentHeight / 10.0f);
            this.download.setTextSize(0, parentHeight / 10.0f);
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.play.getLayoutParams();
            int i = parentHeight / 4;
            params.height = i;
            params.width = i;
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) this.space010.getLayoutParams();
            int i2 = parentHeight / 20;
            params2.height = i2;
            params2.width = i2;
            RelativeLayout.LayoutParams params3 = (RelativeLayout.LayoutParams) this.space020.getLayoutParams();
            int i3 = parentHeight / 20;
            params3.height = i3;
            params3.width = i3;
            RelativeLayout.LayoutParams params4 = (RelativeLayout.LayoutParams) this.space030.getLayoutParams();
            int i4 = parentHeight / 20;
            params4.height = i4;
            params4.width = i4;
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }

        void show() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.7
                @Override // java.lang.Runnable
                public void run() {
                    int pos = O7VASTActivity2.this.listView.getCheckedItemPosition();
                    String promoText = ((VastProvider) O7VASTActivity2.this.playList.get(pos)).item.promoText;
                    final String promoUrl = ((VastProvider) O7VASTActivity2.this.playList.get(pos)).item.promoUrl;
                    O7VASTActivity2.this.mediaPlayer.ccAllowed = false;
                    if (promoUrl == null || promoText == null) {
                        CallToAction.this.title.setText(O7VASTActivity2.this.getNextTitle());
                        CallToAction.this.upNext.setVisibility(0);
                        CallToAction.this.download.setVisibility(8);
                        CallToAction.this.play.setVisibility(0);
                        CallToAction.this.startAutoplayCountdown();
                    } else {
                        CallToAction.this.title.setText(((VastProvider) O7VASTActivity2.this.playList.get(pos)).item.title);
                        CallToAction.this.upNext.setVisibility(4);
                        CallToAction.this.download.setText(promoText);
                        CallToAction.this.download.setVisibility(0);
                        CallToAction.this.play.setVisibility(8);
                        CallToAction.this.download.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.7.1
                            public static void safedk_O7VASTActivity2_startActivity_59e171ae09603a19b92291719458abf2(O7VASTActivity2 p0, Intent p1) {
                                Logger.d("SafeDK-Special|SafeDK: Call> Lo7/org/nexage/sourcekit/vast/activity/O7VASTActivity2;->startActivity(Landroid/content/Intent;)V");
                                if (p1 == null) {
                                    return;
                                }
                                p0.startActivity(p1);
                            }

                            @Override // android.view.View.OnClickListener
                            public void onClick(View v) {
                                try {
                                    CallToAction.this.abortAutoPlay();
                                    O7VASTActivity2.this.playNext();
                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(promoUrl));
                                    safedk_O7VASTActivity2_startActivity_59e171ae09603a19b92291719458abf2(O7VASTActivity2.this, intent);
                                    O7VASTActivity2.this.reportPromoClick(O7VASTActivity2.this.currVast);
                                } catch (Exception e) {
                                    com.outfit7.funnetworks.util.Logger.debug("==944==", "", (Throwable) e);
                                }
                            }
                        });
                    }
                    O7VASTActivity2.this.getNextVastProvider();
                    CallToAction.this.setVisibility(0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void abortAutoPlay() {
            this.lock.lock();
            try {
                this.cond.signal();
            } finally {
                this.lock.unlock();
            }
        }

        void hide() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.8
                @Override // java.lang.Runnable
                public void run() {
                    CallToAction.this.setVisibility(8);
                    CallToAction.this.abortAutoPlay();
                    O7VASTActivity2.this.toolBar.hideCCSelector();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r1v5, types: [o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$CallToAction$9] */
        public void startAutoplayCountdown() {
            final Condition startCond = this.lock.newCondition();
            this.lock.lock();
            try {
                new Thread() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CallToAction.9
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        CallToAction.this.lock.lock();
                        try {
                            startCond.signal();
                            if (!CallToAction.this.cond.await(O7VASTActivity2.vgData.settings.autoPlayDelaySeconds, TimeUnit.SECONDS)) {
                                CallToAction.this.autoPlay();
                            }
                        } catch (InterruptedException e) {
                        } finally {
                            CallToAction.this.lock.unlock();
                        }
                    }
                }.start();
                startCond.await();
            } catch (InterruptedException e) {
            } finally {
                this.lock.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void autoPlay() {
            com.outfit7.funnetworks.util.Logger.debug("==950==", "autoPlay");
            if (O7VASTActivity2.this.mediaPlayer != null) {
                O7VASTActivity2.this.playNext();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void videoClicked() {
        if (!this.clickDisabled && this.vastModel != null && this.vastModel.getVideoClicks() != null) {
            String clickThroughUrl = this.vastModel.getVideoClicks().getClickThrough();
            try {
                Uri uri = Uri.parse(clickThroughUrl);
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                ResolveInfo resolvable = getPackageManager().resolveActivity(intent, 32);
                if (resolvable != null) {
                    reportClick();
                    playNext();
                    this.mediaPlayer.nextAlreadyPlayed = true;
                    safedk_O7VASTActivity2_startActivity_59e171ae09603a19b92291719458abf2(this, intent);
                }
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ClickZone extends RelativeLayout {
        ImageButton play;

        public ClickZone() {
            super(O7VASTActivity2.this);
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            setLayoutParams(params);
            setVisibility(0);
            setBackgroundColor(0);
            setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ClickZone.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (O7VASTActivity2.this.currVast != null) {
                        if (O7VASTActivity2.this.toolBar.isShown()) {
                            if (!O7VASTActivity2.this.isPaused) {
                                O7VASTActivity2.this.clickZone.showPlayButton();
                                O7VASTActivity2.this.pausePlayback();
                                O7VASTActivity2.this.reportPause();
                                return;
                            }
                            ClickZone.this.play.performClick();
                            return;
                        }
                        if (!O7VASTActivity2.this.currVast.disableUI()) {
                            O7VASTActivity2.this.toolBar.show();
                        } else {
                            O7VASTActivity2.this.videoClicked();
                        }
                    }
                }
            });
            this.play = new ImageButton() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ClickZone.1O7ImageButton
                {
                    O7VASTActivity2 o7VASTActivity2 = O7VASTActivity2.this;
                    setBackgroundColor(0);
                    setScaleType(ImageView.ScaleType.CENTER_CROP);
                    RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-2, -2);
                    params2.addRule(13);
                    setLayoutParams(params2);
                    Drawable d = getResources().getDrawable(R.drawable.vg010_play);
                    ((BitmapDrawable) d).setFilterBitmap(true);
                    setImageDrawable(d);
                    setVisibility(8);
                    setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ClickZone.1O7ImageButton.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                            O7VASTActivity2.this.resumePlayback();
                            O7VASTActivity2.this.reportResume();
                            O7VASTActivity2.this.toolBar.enableTimer();
                        }
                    });
                }
            };
            ImageButton imageButton = this.play;
            if (imageButton != null) {
                addView(imageButton);
            }
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            View.MeasureSpec.getSize(widthMeasureSpec);
            int parentHeight = View.MeasureSpec.getSize(heightMeasureSpec);
            View.MeasureSpec.getMode(widthMeasureSpec);
            View.MeasureSpec.getMode(heightMeasureSpec);
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.play.getLayoutParams();
            int i = parentHeight / 4;
            params.height = i;
            params.width = i;
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }

        void showPlayButton() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ClickZone.2
                @Override // java.lang.Runnable
                public void run() {
                    ClickZone.this.play.setVisibility(0);
                }
            });
        }

        void hidePlayButton() {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ClickZone.3
                @Override // java.lang.Runnable
                public void run() {
                    ClickZone.this.play.setVisibility(8);
                }
            });
        }
    }

    private void createCallToAction() {
        this.callToAction = new CallToAction();
        RelativeLayout relativeLayout = this.videoContainer;
        CallToAction callToAction = this.callToAction;
        if (callToAction != null) {
            relativeLayout.addView(callToAction);
        }
    }

    private void createVideoClickZone() {
        this.clickZone = new ClickZone();
        RelativeLayout relativeLayout = this.videoContainer;
        ClickZone clickZone = this.clickZone;
        if (clickZone != null) {
            relativeLayout.addView(clickZone);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetProgressBar() {
        this.progressBarShown = 1;
        hideProgressBar();
    }

    private void showProgressBar(final boolean darken) {
        this.progressBarShown++;
        com.outfit7.funnetworks.util.Logger.debug("==950==", "show !info = %s", (Object) Integer.valueOf(this.progressBarShown));
        if (this.progressBarShown > 1) {
            if (darken) {
                this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.27
                    @Override // java.lang.Runnable
                    public void run() {
                        O7VASTActivity2.this.progressBar.darken();
                    }
                });
                return;
            }
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.28
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.progressBar.show(darken);
            }
        });
    }

    private void hideProgressBar() {
        this.progressBarShown--;
        com.outfit7.funnetworks.util.Logger.debug("==950==", "hide !info = %s", (Object) Integer.valueOf(this.progressBarShown));
        if (this.progressBarShown <= 0) {
            this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.29
                @Override // java.lang.Runnable
                public void run() {
                    O7VASTActivity2.this.progressBar.hide();
                }
            });
        }
    }

    private void setupLayout() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int w = displayMetrics.widthPixels;
        int h = displayMetrics.heightPixels;
        if (isTablet() && this.isLandscape && !this.isFullScreen) {
            w = (int) (w * 0.66f);
            h = (int) (h * 0.66f);
        }
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.videoContainer.getLayoutParams();
        float sar = (1.0f * w) / h;
        if (sar >= ASPECT_RATIO) {
            params.height = h;
            params.width = (int) (h * ASPECT_RATIO);
        } else {
            params.width = w;
            params.height = (int) (w / ASPECT_RATIO);
        }
        if (this.isFullScreen) {
            params.addRule(13);
        } else {
            params.addRule(13, 0);
        }
        this.videoContainer.setLayoutParams(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupOrientation() {
        this.lastOrientationChangeRequestTimestamp = 0L;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
            enterLandscape();
        } else if (!this.isForcedFullScreen) {
            leaveLandscape();
        }
        setupLayout();
        setupSurfaceViewGeom();
    }

    private void enterFullScreen() {
        if (!this.isFullScreen) {
            this.isFullScreen = true;
            this.header.setVisibility(8);
            this.label.setVisibility(8);
            this.videoList.setVisibility(8);
            this.nextVideoCountdown.positionAtBottomOfVC();
            reportEnterFullScreen();
        }
    }

    private void leaveFullScreen() {
        if (this.isFullScreen) {
            this.isFullScreen = false;
            this.header.setVisibility(0);
            this.label.setVisibility(0);
            this.videoList.setVisibility(0);
            com.outfit7.funnetworks.util.Logger.debug("==950==", "+ visible");
            this.nextVideoCountdown.positionUnderVC();
        }
    }

    private void enterLandscape() {
        reportEnterLandscape();
        if (!isTablet() || this.isForcedFullScreen) {
            enterFullScreen();
        }
        if (isTablet() && !this.isForcedFullScreen) {
            leaveFullScreen();
        }
        this.isLandscape = true;
        if (isTablet() && !this.isForcedFullScreen) {
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.videoList.getLayoutParams();
            params.addRule(3, HEADER_ID);
            params.addRule(1, VC_ID);
            this.videoList.setLayoutParams(params);
            this.rootLayout.requestLayout();
        }
    }

    private void leaveLandscape() {
        if (this.isLandscape) {
            reportLeaveLandscape();
            this.isLandscape = false;
            leaveFullScreen();
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.videoList.getLayoutParams();
            params.addRule(1, 0);
            params.addRule(3, LABEL_ID);
            this.videoList.setLayoutParams(params);
            this.rootLayout.requestLayout();
        }
    }

    private void setupSurfaceViewGeom() {
        int videoWidth;
        int videoHeight;
        if (this.mediaPlayer != null && (videoWidth = this.mediaPlayer.getVideoWidth()) != 0 && (videoHeight = this.mediaPlayer.getVideoHeight()) != 0) {
            float videoAspect = (videoWidth * 1.0f) / videoHeight;
            int surfaceWidth = this.videoContainer.getLayoutParams().width;
            int surfaceHeight = this.videoContainer.getLayoutParams().height;
            float surfaceAspect = (surfaceWidth * 1.0f) / surfaceHeight;
            com.outfit7.funnetworks.util.Logger.debug("==950==", "setupSurfaceViewGeom");
            com.outfit7.funnetworks.util.Logger.debug("==950==", "vw = %s", (Object) Integer.valueOf(videoWidth));
            com.outfit7.funnetworks.util.Logger.debug("==950==", "vh = %s", (Object) Integer.valueOf(videoHeight));
            com.outfit7.funnetworks.util.Logger.debug("==950==", "sw = %s", (Object) Integer.valueOf(surfaceWidth));
            com.outfit7.funnetworks.util.Logger.debug("==950==", "sh = %s", (Object) Integer.valueOf(surfaceHeight));
            if (videoAspect > surfaceAspect) {
                surfaceHeight = (int) (surfaceWidth / videoAspect);
            } else {
                surfaceWidth = (int) (surfaceHeight * videoAspect);
            }
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) this.surfaceView.getLayoutParams();
            params.width = surfaceWidth;
            params.height = surfaceHeight;
            this.surfaceView.setLayoutParams(params);
            this.surfaceHolder.setFixedSize(surfaceWidth, surfaceHeight);
            com.outfit7.funnetworks.util.Logger.debug("==950==", "w = %s", (Object) Integer.valueOf(surfaceWidth));
            com.outfit7.funnetworks.util.Logger.debug("==950==", "h = %s", (Object) Integer.valueOf(surfaceHeight));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleFullScreen() {
        this.lastOrientationChangeRequestTimestamp = System.currentTimeMillis();
        if (this.isForcedFullScreen) {
            this.isForcedFullScreen = false;
            this.enterFullScreenButton.setVisibility(0);
            this.exitFullScreenButton.setVisibility(8);
            setRequestedOrientation(this.lastOrientation != 2 ? 1 : 0);
            setRequestedOrientation(4);
            this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.30
                @Override // java.lang.Runnable
                public void run() {
                    com.outfit7.funnetworks.util.Logger.debug("==950==", "Leaving full screen");
                    if (O7VASTActivity2.this.lastOrientationChangeRequestTimestamp != 0) {
                        O7VASTActivity2.this.setupOrientation();
                    }
                }
            });
            return;
        }
        this.lastOrientation = getResources().getConfiguration().orientation;
        this.isForcedFullScreen = true;
        setRequestedOrientation(6);
        this.enterFullScreenButton.setVisibility(8);
        this.exitFullScreenButton.setVisibility(0);
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.31
            @Override // java.lang.Runnable
            public void run() {
                com.outfit7.funnetworks.util.Logger.debug("==950==", "Entering full screen");
                if (O7VASTActivity2.this.lastOrientationChangeRequestTimestamp != 0) {
                    O7VASTActivity2.this.setupOrientation();
                }
            }
        });
    }

    void enablePlayButton() {
        runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.32
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.playButton.setVisibility(0);
                O7VASTActivity2.this.pauseButton.setVisibility(8);
                O7VASTActivity2.this.replayButton.setVisibility(8);
                O7VASTActivity2.this.callToAction.hide();
                O7VASTActivity2.this.toolBar.enable();
            }
        });
    }

    void enablePauseButton() {
        runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.33
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.playButton.setVisibility(8);
                O7VASTActivity2.this.pauseButton.setVisibility(0);
                O7VASTActivity2.this.replayButton.setVisibility(8);
                O7VASTActivity2.this.callToAction.hide();
                O7VASTActivity2.this.toolBar.enable();
                O7VASTActivity2.this.clickZone.hidePlayButton();
            }
        });
    }

    void enableReplayButton() {
        runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.34
            @Override // java.lang.Runnable
            public void run() {
                O7VASTActivity2.this.toolBar.hideCCSelector();
                O7VASTActivity2.this.playButton.setVisibility(8);
                O7VASTActivity2.this.pauseButton.setVisibility(8);
                O7VASTActivity2.this.replayButton.setVisibility(0);
                O7VASTActivity2.this.callToAction.show();
                O7VASTActivity2.this.toolBar.disable();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pausePlayback() {
        com.outfit7.funnetworks.util.Logger.debug("==344==", "pausePlayback");
        if (this.currVast != null && this.currVast.disableUI()) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "pausePlayback disabled");
            return;
        }
        enablePlayButton();
        if (this.mediaPlayer != null && this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.pause();
            this.isPaused = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumePlayback() {
        com.outfit7.funnetworks.util.Logger.debug("==344==", "resumePlayback");
        if (this.currVast != null && this.currVast.usingOwnPlayer()) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "This media player no longer valid, not resuming");
            return;
        }
        enablePauseButton();
        if (this.mediaPlayer != null && !this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.start();
            this.duration.setText(formatInterval(this.mediaPlayer.getDuration()));
            showVideoControls();
            this.isPaused = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatInterval(long l) {
        if (l % 1000 > 1) {
            l += 1000;
        }
        if (l < 0) {
            l = 0;
        }
        long hr = TimeUnit.MILLISECONDS.toHours(l);
        long min = TimeUnit.MILLISECONDS.toMinutes(l - TimeUnit.HOURS.toMillis(hr));
        long sec = TimeUnit.MILLISECONDS.toSeconds((l - TimeUnit.HOURS.toMillis(hr)) - TimeUnit.MINUTES.toMillis(min));
        return hr > 0 ? String.format("%d:%02d:%02d", Long.valueOf(hr), Long.valueOf(min), Long.valueOf(sec)) : String.format("%02d:%02d", Long.valueOf(min), Long.valueOf(sec));
    }

    private class VastMediaPlayer extends MediaPlayer {
        private boolean buffering;
        boolean ccAllowed;
        private boolean clearVideoTrackingPoints;
        private Condition cond;
        int errorCount;
        private boolean finished;
        private int hide;
        boolean isPrepared;
        private Lock lock;
        boolean nextAlreadyPlayed;
        private int seeking;
        private Condition startCond;

        private VastMediaPlayer() {
            this.lock = new ReentrantLock();
            this.cond = this.lock.newCondition();
            this.startCond = this.lock.newCondition();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$VastMediaPlayer$1] */
        void startWatchDog() {
            com.outfit7.funnetworks.util.Logger.debug("==950==", "watch dog starting");
            this.lock.lock();
            try {
                new Thread() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastMediaPlayer.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        VastMediaPlayer.this.lock.lock();
                        try {
                            VastMediaPlayer.this.startCond.signal();
                            if (!VastMediaPlayer.this.cond.await(O7VASTActivity2.vgData.settings.watchDogLimitSeconds, TimeUnit.SECONDS)) {
                                VastMediaPlayer.this.abort();
                            }
                        } catch (InterruptedException e) {
                        } finally {
                            VastMediaPlayer.this.lock.unlock();
                            com.outfit7.funnetworks.util.Logger.debug("==950==", "watch dog done");
                        }
                    }
                }.start();
                this.startCond.await();
            } catch (InterruptedException e) {
            } finally {
                com.outfit7.funnetworks.util.Logger.debug("==950==", "watch dog started");
                this.lock.unlock();
            }
        }

        void stopWatchDog() {
            this.lock.lock();
            try {
                this.cond.signal();
            } finally {
                this.lock.unlock();
            }
        }

        void abort() {
            String str;
            com.outfit7.funnetworks.util.Logger.debug("==950==", "watch dog abort");
            StringBuilder sbAppend = new StringBuilder().append("watch dog timeout trying to play ");
            if (O7VASTActivity2.this.currVast.disableUI()) {
                str = "an ad";
            } else {
                str = (O7VASTActivity2.this.currVast.item == null || O7VASTActivity2.this.currVast.item.title == null) ? "an unknown video" : O7VASTActivity2.this.currVast.item.title;
            }
            O7VASTActivity2.reportErrorToGA(sbAppend.append(str).toString());
            O7VASTActivity2.this.playNext();
        }

        @Override // android.media.MediaPlayer
        public int getDuration() {
            if (!this.isPrepared) {
                return 0;
            }
            try {
                return super.getDuration();
            } catch (IllegalStateException e) {
                return 0;
            }
        }

        void hideProgressBarMaybe(int pos) {
            if (pos > 0) {
                int i = this.hide;
                this.hide = i + 1;
                if (i == 0) {
                    O7VASTActivity2.this.resetProgressBar();
                    this.ccAllowed = true;
                }
            }
        }

        void finish() {
            this.finished = true;
        }

        boolean isFinished() {
            return this.finished;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void incSeekCnt() {
            this.seeking++;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void decSeekCnt() {
            this.seeking--;
            this.clearVideoTrackingPoints = true;
        }

        private boolean isSeeking() {
            return this.seeking > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBuffering(boolean buffering) {
            this.buffering = buffering;
            if (!buffering) {
                this.clearVideoTrackingPoints = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isBuffering() {
            return this.buffering;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isBufferingOrSeeking() {
            return isSeeking() || isBuffering();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean clearVideoTrackingPoints() {
            boolean z = false;
            if (this.clearVideoTrackingPoints) {
                z = this.clearVideoTrackingPoints ? false : true;
                this.clearVideoTrackingPoints = z;
            }
            return z;
        }
    }

    private void createMediaPlayer() {
        if (this.mediaPlayer == null && this.surfaceHolder.getSurface().isValid()) {
            com.outfit7.funnetworks.util.Logger.debug("==950==", "createMediaPlayer");
            this.mediaPlayer = new VastMediaPlayer() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.35
            };
            this.mediaPlayer.setOnCompletionListener(this);
            this.mediaPlayer.setOnErrorListener(this);
            this.mediaPlayer.setOnPreparedListener(this);
            this.mediaPlayer.setOnVideoSizeChangedListener(this);
            this.mediaPlayer.setOnBufferingUpdateListener(this);
            this.mediaPlayer.setOnSeekCompleteListener(this);
            this.mediaPlayer.setOnInfoListener(this);
            this.mediaPlayer.setAudioStreamType(3);
            this.mediaPlayer.setDisplay(this.surfaceHolder);
        }
    }

    private void destroyMediaPlayer() {
        if (this.mediaPlayer != null) {
            com.outfit7.funnetworks.util.Logger.debug("==950==", "destroyMediaPlayer");
            stopWatchDog(this.mediaPlayer);
            stopPlaying();
            this.mediaPlayer.setOnCompletionListener(null);
            this.mediaPlayer.setOnErrorListener(null);
            this.mediaPlayer.setOnPreparedListener(null);
            this.mediaPlayer.setOnVideoSizeChangedListener(null);
            this.mediaPlayer.setOnBufferingUpdateListener(null);
            this.mediaPlayer.setOnSeekCompleteListener(null);
            this.mediaPlayer.setOnInfoListener(null);
            this.mediaPlayer.release();
            this.mediaPlayer.finish();
            this.mediaPlayer = null;
        }
    }

    private void pushFullScreenState() {
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.36
            @Override // java.lang.Runnable
            public void run() {
                com.outfit7.funnetworks.util.Logger.debug("==1655==", "pushFullScreenState");
                if (O7VASTActivity2.vgData.settings.forceAdsToFullScreen) {
                    O7VASTActivity2.this.previousFullScreenState = O7VASTActivity2.this.isForcedFullScreen;
                    if (!O7VASTActivity2.this.isForcedFullScreen) {
                        O7VASTActivity2.this.toggleFullScreen();
                    }
                }
                O7VASTActivity2.this.isPlayingAd = true;
                O7VASTActivity2.this.clickDisabled = true;
            }
        });
    }

    private void popFullScreenState() {
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.37
            @Override // java.lang.Runnable
            public void run() {
                com.outfit7.funnetworks.util.Logger.debug("==1655==", "popFullScreenState");
                if (O7VASTActivity2.vgData.settings.forceAdsToFullScreen && !O7VASTActivity2.this.previousFullScreenState) {
                    O7VASTActivity2.this.toggleFullScreen();
                }
                O7VASTActivity2.this.isPlayingAd = false;
            }
        });
    }

    private void startPlaying() {
        if (this.currVast != null && this.currVast.usingOwnPlayer()) {
            com.outfit7.funnetworks.util.Logger.debug("==344==", "This media player no longer valid, not starting");
            return;
        }
        if (this.isFullScreen) {
            reportEnterFullScreen();
        }
        this.seekBar.setMax(this.mediaPlayer.getDuration());
        setSeekBarProgress(0);
        this.seekBar.setSecondaryProgress(0);
        startProgressBarTimer();
        this.seekInProgress = false;
        boolean isRestore = false;
        if (this.currVast.currentPos > 0) {
            isRestore = true;
            seekTo(this.currVast.currentPos);
        }
        resumePlayback();
        this.toolBar.enableTimer();
        VastProvider vastProvider = this.currVast;
        int i = vastProvider.replay;
        vastProvider.replay = i + 1;
        if (i == 0 && !isRestore) {
            reportImpression();
        }
        if (!isRestore) {
            incVideosPlayed();
        }
        if (this.currVast.item == null || this.currVast.item.subtitles == null) {
            this.toolBar.disableCCBtn();
        } else {
            this.toolBar.enableCCBtn();
        }
        this.currVast.onPlay();
    }

    private void incVideosPlayed() {
        synchronized (this) {
            if (!this.currVast.disableUI()) {
                this.videosPlayed++;
                com.outfit7.funnetworks.util.Logger.debug("==948==", "videosPlayed = %s", (Object) Integer.valueOf(this.videosPlayed));
                if (this.currVast.item.isPaidVideo) {
                    incNextAd(1);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void incAdsCompleted() {
        synchronized (this) {
            this.nextAd = vgData.settings.numVideosBetweenAds + this.videosPlayed;
            this.tmNextAd = System.currentTimeMillis() + ((long) (vgData.settings.timeOutBetweenAds * 1000));
            com.outfit7.funnetworks.util.Logger.debug("==948==", "nextAd                = %s", (Object) Integer.valueOf(this.nextAd));
            com.outfit7.funnetworks.util.Logger.debug("==948==", "  numVideosBetweenAds = %s", (Object) Integer.valueOf(vgData.settings.numVideosBetweenAds));
        }
    }

    private boolean canShowAd(VastProvider vp) {
        boolean z = false;
        com.outfit7.funnetworks.util.Logger.debug("==948==", "canShowAd skipOnStart?");
        if (this.videosPlayed < vgData.settings.skipOnStart) {
            return false;
        }
        com.outfit7.funnetworks.util.Logger.debug("==948==", "No, null check?");
        if (vp == null || vp.item == null) {
            return false;
        }
        com.outfit7.funnetworks.util.Logger.debug("==948==", "No, debug mode?");
        if (isInDebugMode) {
            return true;
        }
        com.outfit7.funnetworks.util.Logger.debug("==948==", "Nope, let's consider constraints");
        synchronized (this) {
            com.outfit7.funnetworks.util.Logger.debug("==948==", "videosPlayed = %s", (Object) Integer.valueOf(this.videosPlayed));
            com.outfit7.funnetworks.util.Logger.debug("==948==", "nextAd = %s", (Object) Integer.valueOf(this.nextAd));
            com.outfit7.funnetworks.util.Logger.debug("==948==", "tmNextAd = %s", (Object) Long.valueOf(this.tmNextAd));
            com.outfit7.funnetworks.util.Logger.debug("==948==", "isPaidVideo = %s", (Object) Boolean.valueOf(vp.item.isPaidVideo));
            com.outfit7.funnetworks.util.Logger.debug("==948==", "!showAds?");
            if (showAds) {
                long now = System.currentTimeMillis();
                com.outfit7.funnetworks.util.Logger.debug("==948==", "Nope, now < tmNextAd?");
                if (now >= this.tmNextAd) {
                    com.outfit7.funnetworks.util.Logger.debug("==948==", "Nope, vp.item.isPaidVideo?");
                    if (!vp.item.isPaidVideo) {
                        com.outfit7.funnetworks.util.Logger.debug("==948==", "Nope, videosPlayed < nextAd?");
                        if (this.videosPlayed >= this.nextAd) {
                            com.outfit7.funnetworks.util.Logger.debug("==948==", "Nope, we're good!");
                            z = true;
                        }
                    }
                }
            }
        }
        return z;
    }

    private void incNextAd(int d) {
        synchronized (this) {
            if (this.videosPlayed + d > this.nextAd) {
                this.nextAd = this.videosPlayed + d;
            }
        }
    }

    private void stopPlaying() {
        if (this.mediaPlayer != null) {
            if (this.mediaPlayer.isPlaying()) {
                this.mediaPlayer.stop();
            }
            stopProgressBarTimer();
        }
    }

    private void enableClickMaybe(int percentage) {
        if (this.clickDisabled && this.currVast.disableUI() && percentage >= vgData.settings.percentageToEnableClick) {
            this.clickDisabled = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkQuartiles(int currentPos) {
        int duration;
        if (this.mediaPlayer != null && (duration = this.mediaPlayer.getDuration()) != 0) {
            int percentage = (currentPos * 100) / duration;
            enableClickMaybe(percentage);
            if (percentage >= this.currVast.quartile * 25) {
                switch (this.currVast.quartile) {
                    case 0:
                        reportStart();
                        break;
                    case 1:
                        reportFirstQuartile();
                        break;
                    case 2:
                        reportSecondQuartile();
                        break;
                    case 3:
                        reportThirdQuartile();
                        break;
                    case 4:
                        reportCompletion();
                        break;
                }
                com.outfit7.funnetworks.util.Logger.debug("==990==", "quartile = %s", (Object) Integer.valueOf(this.currVast.quartile));
                this.currVast.quartile++;
            }
        }
    }

    /* JADX INFO: renamed from: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$38, reason: invalid class name */
    class AnonymousClass38 implements Runnable {
        private static final int MAX_VIDEO_TRACKING_POINTS = 20;
        VastMediaPlayer mp;
        private int step;
        private LinkedList<Integer> videoProgressTracker = new LinkedList<>();

        AnonymousClass38() {
            this.mp = O7VASTActivity2.this.mediaPlayer;
        }

        static /* synthetic */ int access$11904(AnonymousClass38 x0) {
            int i = x0.step + 1;
            x0.step = i;
            return i;
        }

        @Override // java.lang.Runnable
        public void run() {
            O7VASTActivity2.this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.38.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (AnonymousClass38.this.mp != null && !AnonymousClass38.this.mp.isFinished()) {
                            if (AnonymousClass38.this.mp.isPlaying() && O7VASTActivity2.this.currVast != null) {
                                O7VASTActivity2.this.currVast.currentPos = AnonymousClass38.this.mp.getCurrentPosition();
                                O7VASTActivity2.this.setSeekBarProgress(O7VASTActivity2.this.currVast.currentPos);
                            }
                            if (!O7VASTActivity2.this.isTrackingTouch && O7VASTActivity2.this.lastSeek == 0) {
                                if (AnonymousClass38.this.mp.clearVideoTrackingPoints()) {
                                    AnonymousClass38.this.videoProgressTracker.clear();
                                }
                                if (O7VASTActivity2.this.currVast != null) {
                                    AnonymousClass38.this.mp.hideProgressBarMaybe(O7VASTActivity2.this.currVast.currentPos);
                                }
                                if (AnonymousClass38.this.mp.isPlaying() && O7VASTActivity2.this.currVast != null) {
                                    O7VASTActivity2.this.checkQuartiles(O7VASTActivity2.this.currVast.currentPos);
                                    com.outfit7.funnetworks.util.Logger.debug("==993==", "videoProgressTracker = %s", (Object) AnonymousClass38.this.videoProgressTracker);
                                    if (AnonymousClass38.this.videoProgressTracker.size() == 20) {
                                        int firstPosition = ((Integer) AnonymousClass38.this.videoProgressTracker.removeFirst()).intValue();
                                        int lastPosition = ((Integer) AnonymousClass38.this.videoProgressTracker.getLast()).intValue();
                                        if (lastPosition == firstPosition) {
                                            O7VASTActivity2.this.playNext();
                                            return;
                                        }
                                    }
                                    boolean bufferingOrSeeking = AnonymousClass38.this.mp.isBufferingOrSeeking();
                                    com.outfit7.funnetworks.util.Logger.debug("==993==", "isBufferingOrSeeking = %s", (Object) Boolean.valueOf(bufferingOrSeeking));
                                    if (!bufferingOrSeeking) {
                                        AnonymousClass38.this.videoProgressTracker.addLast(Integer.valueOf(O7VASTActivity2.this.currVast.currentPos));
                                    } else {
                                        AnonymousClass38.this.videoProgressTracker.clear();
                                    }
                                }
                                if (AnonymousClass38.access$11904(AnonymousClass38.this) % 12 == 0) {
                                    O7VASTActivity2.this.checkNetConn();
                                    O7VASTActivity2.this.loadAdMaybe();
                                }
                            }
                        }
                    } catch (IllegalStateException e) {
                        com.outfit7.funnetworks.util.Logger.debug("==950==", "", (Throwable) e);
                    }
                }
            });
        }
    }

    private void startProgressBarTimer() {
        this.progressBarTimer = this.timer.scheduleAtFixedRate(new AnonymousClass38(), 0L, 250L, TimeUnit.MILLISECONDS);
    }

    private void stopProgressBarTimer() {
        if (this.progressBarTimer != null) {
            this.progressBarTimer.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNetConn() {
        com.outfit7.funnetworks.util.Logger.debug("==944==", "checkNetConn");
        if (!isLinkOK()) {
            finishWithNoConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAdMaybe() {
        com.outfit7.funnetworks.util.Logger.debug("==944==", "loadAdMaybe");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "surfaceCreated");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int format, int width, int height) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "surfaceChanged");
        com.outfit7.funnetworks.util.Logger.debug("==950==", "w = %s", (Object) Integer.valueOf(width));
        com.outfit7.funnetworks.util.Logger.debug("==950==", "h = %s", (Object) Integer.valueOf(height));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "surfaceDestroyed");
        destroyMediaPlayer();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(final MediaPlayer mediaPlayer) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onCompletion");
        this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.39
            @Override // java.lang.Runnable
            public void run() {
                int duration = mediaPlayer.getDuration();
                O7VASTActivity2.this.setSeekBarProgress(duration);
                O7VASTActivity2.this.checkQuartiles(duration);
                O7VASTActivity2.this.currVast.onCompletion();
            }
        });
        callToAction();
    }

    private void callToAction() {
        if (!this.currVast.disableUI()) {
            enableReplayButton();
            this.toolBar.show(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeekBarProgress(int l) {
        if (this.mediaPlayer != null) {
            if (!this.isTrackingTouch) {
                this.seekBar.setProgress(l);
            }
            this.current.setText(formatInterval(l));
            this.nextVideoCountdown.setTime(this.mediaPlayer.getDuration() - l);
            setSubtitle(l);
        }
    }

    private class SubtitleFrame extends LinearLayout {
        private List<SubTextView> lines;
        private int textSize;

        SubtitleFrame() {
            super(O7VASTActivity2.this);
            setOrientation(1);
            this.lines = new ArrayList();
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
            params.addRule(13);
            params.addRule(12);
            setLayoutParams(params);
        }

        void setBottomMargin(int margin) {
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) getLayoutParams();
            params.bottomMargin = margin;
            setLayoutParams(params);
        }

        void setTextSize(int size) {
            this.textSize = size;
        }

        class SubTextView extends TextView {
            SubTextView() {
                super(O7VASTActivity2.this);
                setMinLines(1);
                setMaxLines(2);
                setTextColor(-1);
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                float textSize = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / 28.0f;
                setTextSize(0, textSize);
                setBackgroundColor(DrawableConstants.TRANSPARENT_GRAY);
                setGravity(17);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
                params.gravity = 17;
                setLayoutParams(params);
            }
        }

        void setText(final List<String> text) {
            O7VASTActivity2.this.runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.SubtitleFrame.1
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < text.size(); i++) {
                        while (i >= SubtitleFrame.this.lines.size()) {
                            SubtitleFrame.this.lines.add(SubtitleFrame.this.new SubTextView());
                            SubtitleFrame subtitleFrame = SubtitleFrame.this;
                            View view = (View) SubtitleFrame.this.lines.get(i);
                            if (view != null) {
                                subtitleFrame.addView(view);
                            }
                        }
                        ((SubTextView) SubtitleFrame.this.lines.get(i)).setText((CharSequence) text.get(i));
                        ((SubTextView) SubtitleFrame.this.lines.get(i)).setVisibility(0);
                    }
                    for (int i2 = text.size(); i2 < SubtitleFrame.this.lines.size(); i2++) {
                        ((SubTextView) SubtitleFrame.this.lines.get(i2)).setVisibility(8);
                    }
                }
            });
        }
    }

    private void createSubtitles() {
        this.subFrame = new SubtitleFrame();
        RelativeLayout relativeLayout = this.videoContainer;
        SubtitleFrame subtitleFrame = this.subFrame;
        if (subtitleFrame != null) {
            relativeLayout.addView(subtitleFrame);
        }
    }

    private void setSubtitle(int pos) {
        com.outfit7.funnetworks.util.Logger.debug("==963==", "pos = %s", (Object) Integer.valueOf(pos));
        if (this.currVast.subtitles != null) {
            CCManager.SubtitleElt selected = null;
            for (CCManager.SubtitleElt subtitle : this.currVast.subtitles) {
                if (subtitle.tmStart <= pos) {
                    if (subtitle.tmEnd > pos) {
                        selected = subtitle;
                        break;
                    }
                } else {
                    break;
                }
            }
            displaySubtitle(selected == null ? this.emptySubtitle : selected.text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displaySubtitle(List<String> text) {
        if (this.currVast.currSubtitle != text) {
            com.outfit7.funnetworks.util.Logger.debug("==963==", "text = %s", (Object) text);
            this.currVast.currSubtitle = text;
            this.subFrame.setText(text);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
        String str;
        com.outfit7.funnetworks.util.Logger.debug("==950==", v.aG);
        com.outfit7.funnetworks.util.Logger.debug("==950==", "what = %s", (Object) Integer.valueOf(what));
        com.outfit7.funnetworks.util.Logger.debug("==950==", "extra = %s", (Object) Integer.valueOf(extra));
        com.outfit7.funnetworks.util.Logger.debug("==950==", "errorCount = %s", (Object) Integer.valueOf(((VastMediaPlayer) mediaPlayer).errorCount));
        if (mediaPlayer != this.mediaPlayer) {
            com.outfit7.funnetworks.util.Logger.debug("==950==", "onError for a previous MediaPlayer, ignoring");
        } else if (!this.currVast.disableUI() && what == 1 && extra == -110) {
            resume();
        } else {
            VastMediaPlayer vastMediaPlayer = (VastMediaPlayer) mediaPlayer;
            int i = vastMediaPlayer.errorCount;
            vastMediaPlayer.errorCount = i + 1;
            if (i <= 0) {
                this.currVast.onError();
                reportError();
                StringBuilder sbAppend = new StringBuilder().append("media player error while playing ");
                if (this.currVast.disableUI()) {
                    str = "an ad";
                } else {
                    str = (this.currVast.item == null || this.currVast.item.title == null) ? "an unknown video" : this.currVast.item.title;
                }
                reportErrorToGA(sbAppend.append(str).toString());
                playNext();
            }
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int width, int height) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onVideoSizeChanged");
        com.outfit7.funnetworks.util.Logger.debug("==950==", "w = %s", (Object) Integer.valueOf(width));
        com.outfit7.funnetworks.util.Logger.debug("==950==", "h = %s", (Object) Integer.valueOf(height));
        setupSurfaceViewGeom();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onPrepared");
        stopWatchDog((VastMediaPlayer) mediaPlayer);
        ((VastMediaPlayer) mediaPlayer).isPrepared = true;
        startPlaying();
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int percent) {
        this.seekBar.setSecondaryProgress((int) ((percent / 100.0f) * mediaPlayer.getDuration()));
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onSeekComplete");
        ((VastMediaPlayer) mediaPlayer).decSeekCnt();
        seekDone();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int what, int extra) {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "onInfo");
        switch (what) {
            case 701:
                com.outfit7.funnetworks.util.Logger.debug("==950==", "+ buffering");
                if (!((VastMediaPlayer) mediaPlayer).isBuffering()) {
                    ((VastMediaPlayer) mediaPlayer).setBuffering(true);
                    showProgressBar(false);
                }
                return false;
            case 702:
                com.outfit7.funnetworks.util.Logger.debug("==950==", "- buffering");
                if (((VastMediaPlayer) mediaPlayer).isBuffering()) {
                    ((VastMediaPlayer) mediaPlayer).setBuffering(false);
                    hideProgressBar();
                }
                return false;
            default:
                return false;
        }
    }

    private void startWatchDog(VastMediaPlayer mediaPlayer) {
        mediaPlayer.startWatchDog();
    }

    private void stopWatchDog(VastMediaPlayer mediaPlayer) {
        mediaPlayer.stopWatchDog();
    }

    private void seekTo(int pos) {
        VastMediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            if (pos == 0) {
                pos = 1;
            }
            setSeekBarProgress(pos);
            if (this.seekInProgress) {
                this.lastSeek = pos;
                return;
            }
            com.outfit7.funnetworks.util.Logger.debug("==950==", "seekTo = %s", (Object) Integer.valueOf(pos));
            this.lastSeek = 0;
            this.seekInProgress = true;
            showProgressBar(false);
            mediaPlayer.incSeekCnt();
            mediaPlayer.seekTo(pos);
        }
    }

    private void seekDone() {
        hideProgressBar();
        this.seekInProgress = false;
        if (!this.isTrackingTouch && this.lastSeek != 0) {
            seekTo(this.lastSeek);
        }
        com.outfit7.funnetworks.util.Logger.debug("==950==", "seekDone");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser) {
            seekTo(progress);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.isTrackingTouch = true;
        BitmapDrawable bitmapDrawable = this.seekBarProgressPressedBtn;
        this.currSeekBarThumb = bitmapDrawable;
        seekBar.setThumb(bitmapDrawable);
        this.toolBar.disableTimer();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        BitmapDrawable bitmapDrawable = this.seekBarProgressBtn;
        this.currSeekBarThumb = bitmapDrawable;
        seekBar.setThumb(bitmapDrawable);
        this.isTrackingTouch = false;
        if (this.lastSeek != 0) {
            seekTo(this.lastSeek);
        }
        this.toolBar.enableTimer();
    }

    private void resume() {
        play();
    }

    private void hideVideoControls() {
        this.toolBar.hide();
        this.nextVideoCountdown.hide();
    }

    private void showVideoControls() {
        if (!this.currVast.disableUI()) {
            this.toolBar.show();
        } else {
            this.nextVideoCountdown.show();
        }
    }

    private void playQEntry() {
        com.outfit7.funnetworks.util.Logger.debug("==950==", "playQ to play = %s", (Object) this.playQ);
        if (!this.playQ.isEmpty()) {
            final C1C c = new C1C();
            if (this.pendingVast != null && this.pendingVast == this.availableAd) {
                com.outfit7.funnetworks.util.Logger.debug("==344==", "Not restarting the current ad!");
                return;
            }
            if (this.availableAd != null && this.playQ.peek().currentPos == 0 && canShowAd(this.playQ.peek())) {
                c.vp = this.availableAd;
                disableUI();
            } else {
                c.vp = this.playQ.removeFirst();
                enableUI();
                fetchNextAd();
            }
            this.pendingVast = c.vp;
            com.outfit7.funnetworks.util.Logger.debug("==344==", "playQEntry considering %s", (Object) c.vp);
            enablePauseButton();
            showProgressBar(true);
            hideVideoControls();
            MediaPlayer mp = this.mediaPlayer;
            if (mp != null) {
                try {
                    if (mp.isPlaying()) {
                        mp.pause();
                    }
                } catch (Exception e) {
                    com.outfit7.funnetworks.util.Logger.debug("==950==", "", (Throwable) e);
                    return;
                }
            }
            c.vp.onStart(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.40
                @Override // java.lang.Runnable
                public void run() {
                    c.vp.setupVastPlayer(O7VASTActivity2.this);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$1C, reason: invalid class name */
    class C1C {
        VastProvider vp;

        C1C() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void play() {
        play(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playOnClick() {
        if (this.currVast == null || this.currVast.canSkip()) {
            play(true);
        }
    }

    private boolean isStillValid(VastProvider vp) {
        return System.currentTimeMillis() - vp.tmStopped < vgData.settings.adResumeValidSeconds * 1000;
    }

    private boolean canSwitch() {
        return this.pendingVast == null || this.pendingVast == this.currVast;
    }

    private void play(boolean isClick) {
        boolean zDisableUI;
        com.outfit7.funnetworks.util.Logger.debug("==950==", "play");
        if (canSwitch()) {
            disableVideoList();
            showProgressBar(false);
            try {
                com.outfit7.funnetworks.util.Logger.debug("==950==", "+ playQ on add = %s", (Object) this.playQ);
                int currPos = this.listView.getCheckedItemPosition();
                com.outfit7.funnetworks.util.Logger.debug("==950==", "currPos = %s", (Object) Integer.valueOf(currPos));
                VastProvider vp = this.playList.get(currPos);
                if (isClick) {
                    if (vp == this.currVast) {
                        if (zDisableUI) {
                            return;
                        } else {
                            return;
                        }
                    }
                    for (VastProvider qvp : this.playQ) {
                        if (qvp == vp) {
                            if (zDisableUI) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                }
                if ((this.playQ.isEmpty() || (this.playQ.size() == 1 && this.playQ.get(0).disableUI())) && !this.playQ.contains(vp)) {
                    this.playQ.add(vp);
                }
                com.outfit7.funnetworks.util.Logger.debug("==344==", "playQ = %s", (Object) this.playQ);
                this.label.setText(vp.item.title);
                if (vp.currentPos == 0) {
                    reportVideoStart(vp);
                }
                playQEntry();
                com.outfit7.funnetworks.util.Logger.debug("==950==", "- playQ on add = %s", (Object) this.playQ);
            } finally {
                hideProgressBar();
                if (!this.pendingVast.disableUI()) {
                    enableVideoList();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getNextTitle() {
        int nextPos = this.listView.getCheckedItemPosition() + 1;
        if (nextPos >= this.playList.size()) {
            nextPos = 0;
        }
        return this.playList.get(nextPos).item.title;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VastProvider getNextVastProvider() {
        int nextPos = this.listView.getCheckedItemPosition() + 1;
        if (nextPos >= this.playList.size()) {
            nextPos = 0;
        }
        return this.playList.get(nextPos);
    }

    private boolean isLinkOK() {
        return Connectivity.isConnectedFast(this);
    }

    private void finishWithNoConnection() {
        runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.41
            @Override // java.lang.Runnable
            public void run() {
                new AlertDialog.Builder(O7VASTActivity2.this).setMessage(O7VASTActivity2.this.getResources().getString(R.string.no_internet_connection)).setCancelable(false).setPositiveButton("ok", new DialogInterface.OnClickListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.41.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        O7VASTActivity2.this.finish();
                    }
                }).create().show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playNext() {
        if (!isLinkOK()) {
            finishWithNoConnection();
        } else {
            this.mainHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.42
                @Override // java.lang.Runnable
                public void run() {
                    if (!O7VASTActivity2.this.playQ.isEmpty()) {
                        O7VASTActivity2.this.play();
                        return;
                    }
                    int nextPos = O7VASTActivity2.this.listView.getCheckedItemPosition() + 1;
                    if (nextPos >= O7VASTActivity2.this.playList.size()) {
                        nextPos = 0;
                    }
                    O7VASTActivity2.this.listView.setItemChecked(nextPos, true);
                    O7VASTActivity2.this.listView.smoothScrollToPosition(nextPos);
                    O7VASTActivity2.this.play();
                }
            });
        }
    }

    private class O7VASTPlayer extends VASTPlayer {
        VastProvider vp;

        public O7VASTPlayer(Context ctx, VASTPlayer.VASTPlayerListener listener) {
            super(ctx, listener);
        }

        public void loadVideoWithData(String data, VastProvider vp) {
            this.vp = vp;
            super.loadVideoWithData(data);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class Video {
        private Video() {
        }
    }

    public static boolean isValid() {
        com.outfit7.funnetworks.util.Logger.debug("==921==", "isValid?");
        if (vgData == null) {
            com.outfit7.funnetworks.util.Logger.debug("==921==", "nope, vgData == null");
            return false;
        }
        if (vgData.settings == null) {
            com.outfit7.funnetworks.util.Logger.debug("==921==", "nope, vgData.settings == null");
            return false;
        }
        if (vgData.videoCharts == null) {
            com.outfit7.funnetworks.util.Logger.debug("==921==", "nope, vgData.videoCharts == null");
            return false;
        }
        if (vgData.videoCharts.videos == null) {
            com.outfit7.funnetworks.util.Logger.debug("==921==", "nope, vgData.videoCharts.videos == null");
            return false;
        }
        if (vgData.videoCharts.videos.isEmpty()) {
            com.outfit7.funnetworks.util.Logger.debug("==921==", "nope, vgData.videoCharts.videos.isEmpty == true");
            return false;
        }
        return true;
    }

    public static boolean havePaidAd() {
        return vgData.videoCharts.videos.get(0).isPaidVideo;
    }

    public static boolean fetchAd() {
        if (adQManager == null) {
            throw new IllegalStateException("AdQManager wasn't initialised.");
        }
        if (jsonResponse == null) {
            throw new IllegalStateException("Grid response invalid.");
        }
        if (adManager == null) {
            throw new IllegalStateException("AdManager wasn't initialised.");
        }
        return adQManager.fetchAd(vgData.settings.galleryChoiceWaitTimeSeconds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean precacheAds() {
        return (vgData.settings.precacheVideos || isInDebugMode) && !vgData.settings.smartPrecache;
    }

    public static void precacheAd() {
        vgDataPool.execute(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.43
            @Override // java.lang.Runnable
            public void run() {
                com.outfit7.funnetworks.util.Logger.debug("==921==", "+ precacheAd");
                if (O7VASTActivity2.precacheAds()) {
                    O7VASTActivity2.fetchAd();
                }
                com.outfit7.funnetworks.util.Logger.debug("==921==", "- precacheAd");
            }
        });
    }

    public static boolean forceNewVG() {
        return vgData.forceVG || isInDebugMode;
    }

    public static boolean forceOldVG() {
        return vgData.v2Fallback;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static abstract class VastProvider {
        int click;
        boolean completed;
        List<String> currSubtitle;
        int currentPos;
        boolean disableUI;
        VGData.Item item;
        private long lastSubCancel;
        private long lastSubGet;
        int quartile;
        int replay;
        List<CCManager.SubtitleElt> subtitles;
        long tm;
        long tmStopped;

        abstract VASTPlayer getPlayer();

        abstract void setupVastPlayer(O7VASTActivity2 o7VASTActivity2);

        private VastProvider() {
        }

        boolean disableUI() {
            return this.disableUI;
        }

        void initStats() {
            if (this.currentPos <= 0) {
                initStatsOnReplay();
                this.replay = 0;
            }
        }

        void initStatsOnReplay() {
            this.quartile = 0;
            this.completed = false;
            this.click = 0;
        }

        void setupSubtitles(final List<CCManager.SubtitleElt> subtitles) {
            if (this.lastSubGet > this.lastSubCancel) {
                Util.postOnMainThread(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VastProvider.this.subtitles = subtitles;
                        com.outfit7.funnetworks.util.Logger.debug("==963==", "subtitles = %s", (Object) subtitles);
                    }
                });
            }
        }

        void markSubGet() {
            this.lastSubGet = System.currentTimeMillis();
        }

        void markSubCancel() {
            this.lastSubCancel = System.currentTimeMillis();
        }

        void onStart(Runnable r) {
            r.run();
        }

        public void onCompletion() {
        }

        public void onPlay() {
        }

        public void onPause() {
        }

        public void onResume() {
        }

        public void onError() {
        }

        public void stopPlaying() {
        }

        public boolean canSkip() {
            return true;
        }

        boolean usingOwnPlayer() {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareVideo(VastProvider vp) {
        if (this.currVast != null && this.currVast != vp) {
            this.currVast.stopPlaying();
            this.currVast.currentPos = 0;
        }
        if (vp.usingOwnPlayer()) {
            this.currVast = vp;
            this.pendingVast = this.currVast;
            return;
        }
        this.vastModel = vp.getPlayer().getVastModel();
        String url = this.vastModel.getPickedMediaFileURL();
        try {
            destroyMediaPlayer();
            createMediaPlayer();
            if (this.mediaPlayer != null) {
                this.mediaPlayer.setDataSource(url);
                startWatchDog(this.mediaPlayer);
                this.currVast = vp;
                this.pendingVast = this.currVast;
                com.outfit7.funnetworks.util.Logger.debug("==344==", "currVast = %s", (Object) this.currVast);
                this.currVast.subtitles = null;
                if (this.toolBar.ccList != null) {
                    this.toolBar.ccList.reset();
                }
                if (this.currVast.disableUI()) {
                    this.ccManager.disableSubtitles(this.currVast);
                } else {
                    this.ccManager.getPreferredSubtitles(this.currVast);
                }
                this.currVast.initStats();
                this.mediaPlayer.prepareAsync();
            }
        } catch (IOException e) {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class CompletedVastProvider extends VastProvider {
        VASTPlayer vp;

        CompletedVastProvider(long tm, VASTPlayer vp) {
            super();
            this.tm = tm;
            this.vp = vp;
            this.disableUI = true;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        void setupVastPlayer(O7VASTActivity2 vastActivity) {
            vastActivity.prepareVideo(this);
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        VASTPlayer getPlayer() {
            return this.vp;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class InstreamVastProvider extends VastProvider {
        private InstreamAd adProvider;

        InstreamVastProvider(long tm, InstreamAd adProvider) {
            super();
            this.tm = tm;
            this.disableUI = true;
            this.adProvider = adProvider;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        void setupVastPlayer(O7VASTActivity2 vastActivity) {
            vastActivity.prepareVideo(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        VASTPlayer getPlayer() {
            return new VASTPlayer(null, 0 == true ? 1 : 0) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamVastProvider.1
                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer
                public VASTModel getVastModel() {
                    return new VASTModel(null) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.InstreamVastProvider.1.1
                        @Override // o7.org.nexage.sourcekit.vast.model.VASTModel
                        public String getPickedMediaFileURL() {
                            return InstreamVastProvider.this.adProvider.getUrl();
                        }
                    };
                }
            };
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        void onStart(Runnable r) {
            this.adProvider.startAd(r);
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public void onCompletion() {
            this.adProvider.onCompletion();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public void onPlay() {
            this.adProvider.onPlay();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public void onPause() {
            this.adProvider.onPause();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public void onResume() {
            this.adProvider.onResume();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public void onError() {
            this.adProvider.onError();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public void stopPlaying() {
            this.adProvider.stopPlaying();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        public boolean canSkip() {
            return this.adProvider.canSkip();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        boolean usingOwnPlayer() {
            return this.adProvider.usingOwnPlayer();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class AdQManager {
        private static Context ctx;
        private int download;
        private String userAgent;
        private Queue<VastProvider> vps = new LinkedList();
        private Lock lock = new ReentrantLock();
        private Condition cond = this.lock.newCondition();
        private Condition verifyCond = this.lock.newCondition();
        private ExecutorService adqpool = Executors.newFixedThreadPool(1);

        AdQManager() {
        }

        void destroy() {
        }

        boolean fetchAd() {
            return fetchAd(O7VASTActivity2.vgData.settings.waitForAdSeconds);
        }

        synchronized boolean fetchAd(long waitTimeSeconds) {
            return false;
        }

        void injectInstreamAd(VastProvider vp) {
            this.lock.lock();
            try {
                System.currentTimeMillis();
                this.vps.offer(vp);
                com.outfit7.funnetworks.util.Logger.debug("==344==", "vps = %s", (Object) this.vps);
            } finally {
                this.lock.unlock();
            }
        }

        boolean fetchAd010() {
            boolean haveAd = haveAd();
            com.outfit7.funnetworks.util.Logger.debug("==1400==", "haveAd = %s", (Object) Boolean.valueOf(haveAd));
            if (haveAd()) {
                return true;
            }
            com.outfit7.funnetworks.util.Logger.debug("==1400==", "fetchAd");
            Future<VASTPlayer> f = O7VASTActivity2.adManager.fetchAd();
            try {
                VASTPlayer vp = f.get();
                com.outfit7.funnetworks.util.Logger.debug("==992==", "ad vp = %s", (Object) vp);
                if (vp == null) {
                    return false;
                }
                this.lock.lock();
                try {
                    long now = System.currentTimeMillis();
                    this.vps.offer(new CompletedVastProvider(now, vp));
                    return true;
                } finally {
                    this.lock.unlock();
                }
            } catch (InterruptedException | ExecutionException e) {
                return false;
            }
        }

        private boolean haveAd() {
            this.lock.lock();
            while (!this.vps.isEmpty()) {
                try {
                    VastProvider vp = this.vps.peek();
                    long now = System.currentTimeMillis();
                    if (now - vp.tm >= O7VASTActivity2.vgData.settings.vastValidSeconds * 1000) {
                        this.vps.poll();
                    } else {
                        this.lock.unlock();
                        return true;
                    }
                } catch (Throwable th) {
                    this.lock.unlock();
                    throw th;
                }
            }
            this.lock.unlock();
            return false;
        }

        /* JADX WARN: Type inference failed for: r3v14, types: [o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2$AdQManager$1] */
        VastProvider getAd() {
            com.outfit7.funnetworks.util.Logger.debug("==1400==", "getAd");
            this.lock.lock();
            while (!this.vps.isEmpty()) {
                try {
                    VastProvider vp = this.vps.poll();
                    long now = System.currentTimeMillis();
                    if (now - vp.tm < O7VASTActivity2.vgData.settings.vastValidSeconds * 1000) {
                        if (O7VASTActivity2.precacheAds()) {
                            new Thread() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.AdQManager.1
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    try {
                                        Thread.sleep(O7VASTActivity2.vgData.settings.waitForAdSeconds * 1000);
                                    } catch (InterruptedException e) {
                                    }
                                    com.outfit7.funnetworks.util.Logger.debug("==1400==", "precaching the next ad");
                                    AdQManager.this.fetchAd();
                                }
                            }.start();
                        }
                        this.lock.unlock();
                        return vp;
                    }
                } catch (Throwable th) {
                    this.lock.unlock();
                    throw th;
                }
            }
            this.lock.unlock();
            com.outfit7.funnetworks.util.Logger.debug("==992==", "no ad");
            if (fetchAd()) {
                return getAd();
            }
            return null;
        }

        void setupUserAgent() {
            try {
                WebView wv = new WebView(ctx.getApplicationContext());
                this.userAgent = wv.getSettings().getUserAgentString();
                wv.destroy();
            } catch (Exception e) {
            }
        }
    }

    private class ResourceVastProvider extends VastProvider {
        int resource;
        private VASTPlayer vp;

        ResourceVastProvider(int resource, boolean disableUI) {
            super();
            this.resource = resource;
            this.disableUI = disableUI;
        }

        String getVastAsString() {
            StringBuilder sb = new StringBuilder();
            BufferedReader br = new BufferedReader(new InputStreamReader(O7VASTActivity2.this.getResources().openRawResource(this.resource)));
            while (true) {
                try {
                    try {
                        String line = br.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e);
                            }
                        }
                    } catch (IOException e2) {
                        com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e2);
                        try {
                            br.close();
                        } catch (IOException e3) {
                            com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e3);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        br.close();
                    } catch (IOException e4) {
                        com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e4);
                    }
                    throw th;
                }
            }
            br.close();
            return sb.toString();
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        VASTPlayer getPlayer() {
            return this.vp;
        }

        @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.VastProvider
        void setupVastPlayer(O7VASTActivity2 vastActivity) {
            if (this.vp != null) {
                com.outfit7.funnetworks.util.Logger.debug("==950==", "VASTPlayer already available");
                O7VASTActivity2.this.prepareVideo(this);
            } else {
                this.vp = O7VASTActivity2.this.new O7VASTPlayer(vastActivity, new VASTPlayer.VASTPlayerListener() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ResourceVastProvider.1
                    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                    public void vastReady() {
                        com.outfit7.funnetworks.util.Logger.debug("==950==", "vastReady");
                        O7VASTActivity2.this.prepareVideo(ResourceVastProvider.this);
                    }

                    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                    public void vastError(int error) {
                    }

                    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                    public void vastClick() {
                    }

                    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                    public void vastComplete() {
                    }

                    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                    public void vastDismiss() {
                    }
                });
                this.vp.loadVideoWithData(getVastAsString());
            }
        }
    }

    private VastProvider makeTemplate(final VGData.Item _item) {
        VastProvider vp = new ResourceVastProvider(R.raw.template, false) { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.44
            {
                this.item = _item;
            }

            @Override // o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ResourceVastProvider
            String getVastAsString() {
                return super.getVastAsString().replace("VIDEOURL", this.item.vimeoFallbackUrl);
            }
        };
        return vp;
    }

    private void setupPlayList() {
        this.playList = new ArrayList();
        if (vgData != null && vgData.settings != null && vgData.videoCharts != null) {
            this.tmNextAd = System.currentTimeMillis() + ((long) (vgData.settings.timeOutBeforeFirstAd * 1000));
            for (VGData.Item item : vgData.videoCharts.videos) {
                if (!item.isPaidVideo || showAds) {
                    this.playList.add(makeTemplate(item));
                }
            }
        }
    }

    private class ImageManager {
        private Cache cache;
        private Handler clientHandler;
        private HandlerThread clientHandlerThread;
        private Condition cond;
        private GateKeeper<String> currentDownloads;
        private Handler downloadHandler;
        private HandlerThread downloadHandlerThread;
        private ExecutorService downloadPool;
        private Map<String, byte[]> images;
        private Lock lock;

        private ImageManager() {
            this.lock = new ReentrantLock();
            this.cond = this.lock.newCondition();
            this.images = new HashMap();
            this.cache = O7VASTActivity2.this.new Cache("com.outfit7.vastvg");
            this.currentDownloads = new GateKeeper<>();
            createHandlers();
        }

        void destroy() {
            destroyHandlers();
        }

        private void createHandlers() {
            this.clientHandlerThread = new HandlerThread("VastImageManagerClientHandlerThread");
            this.clientHandlerThread.start();
            this.clientHandler = new Handler(this.clientHandlerThread.getLooper());
            this.downloadHandlerThread = new HandlerThread("VastImageManagerDownloadHandlerThread");
            this.downloadHandlerThread.start();
            this.downloadHandler = new Handler(this.downloadHandlerThread.getLooper());
            this.downloadPool = Executors.newFixedThreadPool(10);
        }

        private void destroyHandlers() {
            this.clientHandlerThread.quit();
            this.downloadHandlerThread.quit();
            this.downloadPool.shutdownNow();
        }

        void setupImage(final ImageRequestListener client) {
            this.lock.lock();
            try {
                final long timestamp = System.currentTimeMillis();
                client.setRequestTimestamp(timestamp);
                final String url = client.getImageUrl();
                final byte[] bmp = this.images.get(url);
                if (bmp != null) {
                    this.clientHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            client.deliverImage(timestamp, bmp);
                        }
                    });
                } else {
                    this.downloadPool.execute(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageManager.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ImageManager.this.currentDownloads.enter(url)) {
                                try {
                                    ImageManager.this.downloadImage(client, url, timestamp);
                                } finally {
                                    ImageManager.this.currentDownloads.exit(url);
                                }
                            }
                        }
                    });
                }
            } finally {
                this.lock.unlock();
            }
        }

        void downloadImage(final ImageRequestListener client, String url, final long timestamp) {
            com.outfit7.funnetworks.util.Logger.debug("==960==", "downloadImage");
            com.outfit7.funnetworks.util.Logger.debug("==960==", "client = %s", (Object) client);
            com.outfit7.funnetworks.util.Logger.debug("==960==", "url = %s", (Object) url);
            this.lock.lock();
            try {
                final byte[] bmp = this.images.get(url);
                if (bmp != null) {
                    this.clientHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageManager.3
                        @Override // java.lang.Runnable
                        public void run() {
                            client.deliverImage(timestamp, bmp);
                        }
                    });
                    this.lock.unlock();
                    return;
                }
                this.lock.unlock();
                final byte[] data = getImageData(url);
                if (data != null) {
                    this.lock.lock();
                    try {
                        this.images.put(url, data);
                        this.clientHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.ImageManager.4
                            @Override // java.lang.Runnable
                            public void run() {
                                client.deliverImage(timestamp, data);
                            }
                        });
                    } finally {
                        this.lock.unlock();
                    }
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }

        byte[] getImageData(String url) {
            com.outfit7.funnetworks.util.Logger.debug("==960==", "url = %s", (Object) url);
            byte[] data = this.cache.get(url);
            if (data != null) {
                com.outfit7.funnetworks.util.Logger.debug("==960==", "Cached  = %s", (Object) url);
            } else {
                MyHttpResponse response = null;
                try {
                    try {
                        MyHttpResponse response2 = RESTClient.getResponse(url.toString(), null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), null, null);
                        com.outfit7.funnetworks.util.Logger.debug("==960==", "statusLine = %s", (Object) Integer.valueOf(response2.getResponseCode()));
                        if (response2.getResponseCode() != 200) {
                            data = null;
                            if (response2 != null) {
                                response2.closeConnection();
                            }
                        } else if (response2.getResponse() == null) {
                            data = null;
                            if (response2 != null) {
                                response2.closeConnection();
                            }
                        } else {
                            ByteArrayOutputStream baos = new ByteArrayOutputStream();
                            try {
                                byte[] buf = new byte[16384];
                                InputStream is = response2.getResponse();
                                while (true) {
                                    int nRead = is.read(buf, 0, buf.length);
                                    if (nRead == -1) {
                                        break;
                                    }
                                    baos.write(buf, 0, nRead);
                                }
                                this.cache.put(url, baos.toByteArray());
                                data = baos.toByteArray();
                                baos.close();
                                if (response2 != null) {
                                    response2.closeConnection();
                                }
                            } catch (Throwable th) {
                                baos.close();
                                throw th;
                            }
                        }
                    } catch (Exception e) {
                        com.outfit7.funnetworks.util.Logger.debug("==950==", "", (Throwable) e);
                        data = null;
                        if (0 != 0) {
                            response.closeConnection();
                        }
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        response.closeConnection();
                    }
                    throw th2;
                }
            }
            return data;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class Cache {
        File cacheDir;

        public static byte[] safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(InputStream p0) throws IOException {
            Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
            if (!DexBridge.isSDKEnabled("org.springframework")) {
                return (byte[]) DexBridge.generateEmptyObject("[B");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
            byte[] bArrCopyToByteArray = FileCopyUtils.copyToByteArray(p0);
            startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copyToByteArray(Ljava/io/InputStream;)[B");
            return bArrCopyToByteArray;
        }

        public static void safedk_FileCopyUtils_copy_421d689cbc90bec55482798e54afc296(byte[] p0, OutputStream p1) throws IOException {
            Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/OutputStream;)V");
            if (DexBridge.isSDKEnabled("org.springframework")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/OutputStream;)V");
                FileCopyUtils.copy(p0, p1);
                startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy([BLjava/io/OutputStream;)V");
            }
        }

        Cache(String tag) {
            try {
                this.cacheDir = new File(O7VASTActivity2.this.getCacheDir(), tag);
                com.outfit7.funnetworks.util.Logger.debug("==970==", "cacheDir = %s", (Object) this.cacheDir);
                this.cacheDir.mkdirs();
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.debug("==970==", "", (Throwable) e);
            }
        }

        boolean isValid() {
            return this.cacheDir != null && this.cacheDir.exists() && this.cacheDir.isDirectory();
        }

        private OutputStream getOutputStream(String fileName) throws IOException {
            if (isValid()) {
                return new FileOutputStream(new File(this.cacheDir, fileName));
            }
            throw new IOException("Invalid cache");
        }

        private InputStream getInputStream(String fileName) throws IOException {
            if (isValid()) {
                return new FileInputStream(new File(this.cacheDir, fileName));
            }
            throw new IOException("Invalid cache");
        }

        private void writeStream(OutputStream os, byte[] data) throws IOException {
            safedk_FileCopyUtils_copy_421d689cbc90bec55482798e54afc296(data, os);
        }

        private byte[] readStream(InputStream is) throws IOException {
            return safedk_FileCopyUtils_copyToByteArray_227a0bf207e574d18c43bd841091c9eb(is);
        }

        private String md5(String s) {
            try {
                MessageDigest algorithm = MessageDigest.getInstance(CommonMD5.TAG);
                algorithm.reset();
                algorithm.update(s.getBytes("UTF-8"));
                byte[] messageDigest = algorithm.digest();
                StringBuffer sigHex = new StringBuffer();
                for (byte b : messageDigest) {
                    String hex = Integer.toHexString(b & 255);
                    if (hex.length() == 1) {
                        sigHex.append('0');
                    }
                    sigHex.append(hex);
                }
                return sigHex.toString();
            } catch (Exception e) {
                throw new RuntimeException();
            }
        }

        void put(String name, byte[] data) {
            String cacheName = md5(name);
            com.outfit7.funnetworks.util.Logger.debug("==970==", "name = %s", (Object) name);
            com.outfit7.funnetworks.util.Logger.debug("==970==", "cacheName = %s", (Object) cacheName);
            try {
                OutputStream os = getOutputStream(cacheName);
                try {
                    writeStream(os, data);
                } finally {
                    os.close();
                }
            } catch (IOException e) {
                com.outfit7.funnetworks.util.Logger.debug("==970==", "", (Throwable) e);
            }
        }

        byte[] get(String name) {
            String cacheName = md5(name);
            com.outfit7.funnetworks.util.Logger.debug("==970==", "name = %s", (Object) name);
            com.outfit7.funnetworks.util.Logger.debug("==970==", "cacheName = %s", (Object) cacheName);
            try {
                InputStream is = getInputStream(cacheName);
                try {
                    return readStream(is);
                } finally {
                    is.close();
                }
            } catch (IOException e) {
                com.outfit7.funnetworks.util.Logger.debug("==970==", "", (Throwable) e);
                return null;
            }
        }
    }

    private String getVideoType() {
        return (this.currVast == null || this.currVast.item == null || this.currVast.item.videoType == null) ? "Unknown" : this.currVast.item.videoType;
    }

    private String getAdType() {
        return "PreRoll";
    }

    private void reportStart() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.creativeView);
            fireUrls(urls);
            List<String> urls2 = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.start);
            fireUrls(urls2);
        }
    }

    private void reportFirstQuartile() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.firstQuartile);
            fireUrls(urls);
        }
    }

    private void reportSecondQuartile() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.midpoint);
            fireUrls(urls);
        }
    }

    private void reportThirdQuartile() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.thirdQuartile);
            fireUrls(urls);
        }
    }

    private void reportCompletion() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.complete);
            fireUrls(urls);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportPause() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.pause);
            fireUrls(urls);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportResume() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.resume);
            fireUrls(urls);
        }
    }

    private void reportEnterFullScreen() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.fullscreen);
            fireUrls(urls);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportClose() {
        if (this.vastModel != null && this.vastModel.getTrackingUrls() != null) {
            List<String> urls = this.vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.close);
            fireUrls(urls);
        }
    }

    private void reportImpression() {
        if (this.vastModel != null) {
            List<String> urls = this.vastModel.getImpressions();
            fireUrls(urls);
        }
    }

    private void reportError() {
        if (this.vastModel != null) {
            List<String> urls = this.vastModel.getErrorUrl();
            fireUrls(urls);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void reportErrorToGA(String error) {
    }

    private void reportClick() {
        if (this.vastModel != null) {
            List<String> urls = this.vastModel.getVideoClicks().getClickTracking();
            fireUrls(urls);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportPromoClick(VastProvider currVast) {
    }

    private void reportEnterLandscape() {
    }

    private void reportLeaveLandscape() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportCCOn() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportCCOff() {
    }

    public static void reportVGButtonImpression() {
    }

    public static void reportVGButtonClick(String scene) {
    }

    public static void reportYTRedirect() {
    }

    public static void reportVGRedirect() {
    }

    private void reportVGResume() {
    }

    private void reportVGPause() {
    }

    private void reportVideoStart(VastProvider vp) {
    }

    public static void reportWaitCancelled() {
    }

    private void fireUrls(List<String> urls) {
        if (urls != null && this.currVast != null && this.currVast.disableUI()) {
            com.outfit7.funnetworks.util.Logger.debug("==990==", "fireUrls = %s", (Object) urls);
            for (String url : urls) {
                HttpTools.httpGetURL(url);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class GateKeeper<T> {
        private Condition cond;
        private Set<T> currentDownloads;
        private Lock lock;

        private GateKeeper() {
            this.currentDownloads = new HashSet();
            this.lock = new ReentrantLock();
            this.cond = this.lock.newCondition();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean enter(T url) {
            Lock lock;
            this.lock.lock();
            try {
                if (!this.currentDownloads.contains(url)) {
                    this.currentDownloads.add(url);
                    return true;
                }
                return false;
            } finally {
                this.lock.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void exit(T url) {
            this.lock.lock();
            try {
                this.currentDownloads.remove(url);
            } finally {
                this.lock.unlock();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class CCManager {
        private Cache cache;
        private ExecutorService downloadPool;
        private GateKeeper<String> gk;

        private CCManager() {
            this.cache = O7VASTActivity2.this.new Cache("com.outfit7.vastvg.cc");
            this.downloadPool = Executors.newFixedThreadPool(1);
            this.gk = new GateKeeper<>();
        }

        protected void finalize() {
            this.downloadPool.shutdownNow();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void disableSubtitles(VastProvider vp) {
            vp.subtitles = null;
            vp.currSubtitle = null;
            O7VASTActivity2.this.displaySubtitle(O7VASTActivity2.this.emptySubtitle);
            vp.markSubCancel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void getPreferredSubtitles(VastProvider vp) {
            if (vp.item != null && vp.item.subtitles != null) {
                if (getSubtitles(O7VASTActivity2.this.toolBar.getCCPref(), vp)) {
                    O7VASTActivity2.this.reportCCOn();
                    return;
                }
                return;
            }
            disableSubtitles(vp);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean getSubtitles(String lang, final VastProvider vp) {
            if (vp.item == null || vp.item.subtitles == null) {
                return false;
            }
            final String url = vp.item.subtitles.get(lang);
            com.outfit7.funnetworks.util.Logger.debug("==963==", "subtitles url = %s", (Object) url);
            if (url == null) {
                disableSubtitles(vp);
                return false;
            }
            vp.markSubGet();
            byte[] data = this.cache.get(url);
            if (data != null) {
                setupSubtitles(data, vp);
                return true;
            }
            this.downloadPool.execute(new Runnable() { // from class: o7.org.nexage.sourcekit.vast.activity.O7VASTActivity2.CCManager.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CCManager.this.gk.enter(url)) {
                        try {
                            CCManager.this.downloadSubtitle(url, vp);
                        } finally {
                            CCManager.this.gk.exit(url);
                        }
                    }
                }
            });
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void downloadSubtitle(String url, VastProvider vp) {
            MyHttpResponse response = null;
            try {
                try {
                    MyHttpResponse response2 = RESTClient.getResponse(url.toString(), null, RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), null, null);
                    com.outfit7.funnetworks.util.Logger.debug("==800==", "statusLine = %s", (Object) Integer.valueOf(response2.getResponseCode()));
                    if (response2.getResponseCode() != 200) {
                        if (response2 != null) {
                            response2.closeConnection();
                            return;
                        }
                        return;
                    }
                    if (response2.getResponse() == null) {
                        if (response2 != null) {
                            response2.closeConnection();
                            return;
                        }
                        return;
                    }
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    try {
                        byte[] buf = new byte[16384];
                        InputStream is = response2.getResponse();
                        while (true) {
                            int nRead = is.read(buf, 0, buf.length);
                            if (nRead == -1) {
                                break;
                            } else {
                                baos.write(buf, 0, nRead);
                            }
                        }
                        this.cache.put(url, baos.toByteArray());
                        setupSubtitles(baos.toByteArray(), vp);
                        baos.close();
                        if (response2 != null) {
                            response2.closeConnection();
                        }
                    } catch (Throwable th) {
                        baos.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        response.closeConnection();
                    }
                    throw th2;
                }
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.debug("==950==", "", (Throwable) e);
                if (0 != 0) {
                    response.closeConnection();
                }
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        class SubtitleElt {
            int index = -1;
            List<String> text = new ArrayList();
            long tmEnd;
            long tmStart;

            SubtitleElt() {
            }

            public String toString() {
                return "\n{[" + this.index + "] <" + this.tmStart + "," + this.tmEnd + "> " + this.text.toString() + "}\n";
            }
        }

        private void setupSubtitles(byte[] data, VastProvider vp) {
            List<SubtitleElt> subtitles = new ArrayList<>();
            BufferedReader br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(data)));
            try {
                try {
                    SubtitleElt elt = new SubtitleElt();
                    while (true) {
                        String line = br.readLine();
                        if (line != null) {
                            if (TextUtils.isEmpty(line)) {
                                subtitles.add(elt);
                                elt = new SubtitleElt();
                            } else if (elt.index >= 0) {
                                Matcher m = O7VASTActivity2.TIME_PATTERN.matcher(line);
                                if (m.find()) {
                                    elt.tmStart = Integer.parseInt(m.group(4)) + 0 + (Integer.parseInt(m.group(3)) * 1000) + (Integer.parseInt(m.group(2)) * 1000 * 60) + (Integer.parseInt(m.group(1)) * 1000 * 60 * 60);
                                    elt.tmEnd = Integer.parseInt(m.group(8)) + 0 + (Integer.parseInt(m.group(7)) * 1000) + (Integer.parseInt(m.group(6)) * 1000 * 60) + (Integer.parseInt(m.group(5)) * 1000 * 60 * 60);
                                } else {
                                    elt.text.add(line);
                                }
                            } else {
                                try {
                                    elt.index = Integer.parseInt(line);
                                } catch (Exception e) {
                                    elt.index = 0;
                                }
                            }
                        } else {
                            try {
                                break;
                            } catch (IOException e2) {
                                com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e2);
                            }
                        }
                    }
                    br.close();
                } catch (IOException e3) {
                    com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e3);
                    try {
                        br.close();
                    } catch (IOException e4) {
                        com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e4);
                    }
                }
                vp.setupSubtitles(subtitles);
            } catch (Throwable th) {
                try {
                    br.close();
                } catch (IOException e5) {
                    com.outfit7.funnetworks.util.Logger.error("==100==", "", (Throwable) e5);
                }
                throw th;
            }
        }
    }

    private boolean isAllowedByAgeGate() {
        try {
            AdManager.getAdManagerCallback().getAdManager();
            return AdManager.canUseOver13AdPositions();
        } catch (Exception e) {
            return false;
        }
    }

    public static void setEventTracker(EventTracker eventTracker2) {
        eventTracker = eventTracker2;
    }
}
