package com.smaato.soma.video;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdDimension;
import com.smaato.soma.AdDownloaderInterface;
import com.smaato.soma.AdListenerInterface;
import com.smaato.soma.AdSettings;
import com.smaato.soma.AdType;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.DefaultFactory;
import com.smaato.soma.internal.dispatcher.VideoAdDispatcher;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.requests.reports.PingPongReporterTask;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.internal.utilities.GetRequestTask;
import com.smaato.soma.internal.vast.VASTAd;
import com.smaato.soma.video.utilities.DiskCacheService;
import com.smaato.soma.video.utilities.VideoDownloader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Video implements AdListenerInterface {
    protected static VASTView vastView;
    private AdDownloaderInterface adDownloader;
    private Context mContext;
    private VASTAd vastAd;
    private final String TAG = "VIDEO";
    Handler backgroundHandler = new Handler();
    private AdSettings adSettings = new AdSettings();
    private UserSettings userSettings = new UserSettings();
    private VideoAdDispatcher dispatcher = new VideoAdDispatcher();
    private boolean rewardedVideo = false;
    private boolean clickable = false;
    private boolean isAutoCloseDisabled = false;
    private int autoCloseDuration = 3;
    private int videoSkipInterval = 15;

    public Video(final Context context, final boolean isRewarded) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.Video.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Video.this.setRewardedVideo(isRewarded);
                Video.this.init(context, isRewarded);
                return null;
            }
        }.execute();
    }

    public Video(final Context context) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.Video.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Video.this.init(context, false);
                return null;
            }
        }.execute();
    }

    protected static VASTView getBanner() {
        if (vastView.getParent() != null) {
            ((ViewGroup) vastView.getParent()).removeView(vastView);
        }
        return vastView;
    }

    public boolean isClickable() {
        return this.clickable;
    }

    public void setClickable(boolean clickable) {
        this.clickable = clickable;
    }

    public boolean isAutoCloseDisabled() {
        return this.isAutoCloseDisabled;
    }

    public void disableAutoClose(boolean autoCloseDisabled) {
        this.isAutoCloseDisabled = autoCloseDisabled;
    }

    public int getAutoCloseDuration() {
        return this.autoCloseDuration;
    }

    public void setAutoCloseDuration(int seconds) {
        if (this.autoCloseDuration > 0) {
            this.autoCloseDuration = seconds;
        }
    }

    public int getVideoSkipInterval() {
        return this.videoSkipInterval;
    }

    public void setVideoSkipInterval(int videoSkipInterval) {
        if (videoSkipInterval > 0) {
            this.videoSkipInterval = videoSkipInterval;
        }
    }

    public boolean isRewardedVideo() {
        return this.rewardedVideo;
    }

    protected void setRewardedVideo(boolean rewardedVideo) {
        this.rewardedVideo = rewardedVideo;
    }

    public void setSOMAEndPoint(String somaEndPoint) {
        if (somaEndPoint != null) {
            RequestsBuilder.getInstance().setSecureSomaEndPoint(somaEndPoint);
        }
    }

    public boolean isFirstQuartileHandled() {
        if (vastView != null) {
            return vastView.isFirstQuartileHandled();
        }
        return false;
    }

    public boolean isSecondQuartileHandled() {
        if (vastView != null) {
            return vastView.isSecondQuartileHandled();
        }
        return false;
    }

    public boolean isThirdQuartileHandled() {
        if (vastView != null) {
            return vastView.isThirdQuartileHandled();
        }
        return false;
    }

    public boolean isImpressionFired() {
        if (vastView != null) {
            return vastView.isImpressionFired();
        }
        return false;
    }

    public boolean isStartFired() {
        if (vastView != null) {
            return vastView.isStartFired();
        }
        return false;
    }

    public boolean isFullScreenFired() {
        if (vastView != null) {
            return vastView.isFullScreenFired();
        }
        return false;
    }

    protected void init(Context context, boolean isRewardedVideo) {
        this.mContext = context;
        this.adDownloader = DefaultFactory.getDefaultFactory().createAdDownloader(context, null);
        this.adDownloader.addAdListener(this);
        if (isRewardedVideo) {
            this.adSettings.setAdType(AdType.REWARDED);
        } else {
            this.adSettings.setAdType(AdType.VAST);
        }
        this.adSettings.setAdDimension(AdDimension.INTERSTITIAL_PORTRAIT);
        String userAgent = new WebView(context).getSettings().getUserAgentString();
        RequestsBuilder.getInstance().setUserAgent(userAgent);
    }

    public void asyncLoadNewBanner() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.Video.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (Video.this.dispatcher.getListener() == null) {
                    Debugger.showLog(new LogMessage("VIDEO", " Video AdListener can not be Null.", 1, DebugCategory.ERROR));
                }
                Video.this.adDownloader.asyncLoadNewBanner(Video.this.adSettings, Video.this.userSettings);
                DeviceDataCollector.getInstance().doGoogleAdvertisingId();
                return null;
            }
        }.execute();
    }

    public void setVastAdListener(VASTAdListener vastAdListener) {
        this.dispatcher.setListener(vastAdListener);
    }

    public AdSettings getAdSettings() {
        return this.adSettings;
    }

    public void setAdSettings(AdSettings adSettings) {
        this.adSettings = adSettings;
    }

    public UserSettings getUserSettings() {
        return this.userSettings;
    }

    public void setUserSettings(UserSettings userSettings) {
        this.userSettings = userSettings;
    }

    public void show() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.Video.4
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
                if (Video.vastView != null) {
                    Video.this.dispatcher.dispatchOnWillShow();
                    Intent i = new Intent(Video.this.mContext, (Class<?>) VASTAdActivity.class);
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(i, 268435456);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Video.this.mContext, i);
                } else {
                    Debugger.showLog(new LogMessage("VIDEO", "Video must be loaded before showing it.", 1, DebugCategory.ERROR));
                }
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.AdListenerInterface
    public void onReceiveAd(AdDownloaderInterface sender, final ReceivedBannerInterface receivedBanner) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.Video.5
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (receivedBanner.getErrorCode() == ErrorCode.NO_ERROR && ((receivedBanner.getAdType() == AdType.VAST || receivedBanner.getAdType() == AdType.REWARDED) && receivedBanner.getVastAd() != null)) {
                    Video.this.vastAd = receivedBanner.getVastAd();
                    if (!DiskCacheService.initializeDiskCache(Video.this.mContext)) {
                        Video.this.dispatcher.dispatchOnFailedToLoadAd();
                    } else if (Video.this.updateDiskMediaFileUrl(Video.this.vastAd)) {
                        Video.this.handleVideoEvents();
                    } else {
                        VideoDownloader.VideoDownloaderListener videoDownloaderListener = new VideoDownloader.VideoDownloaderListener() { // from class: com.smaato.soma.video.Video.5.1
                            @Override // com.smaato.soma.video.utilities.VideoDownloader.VideoDownloaderListener
                            public void onComplete(boolean success) {
                                if (success) {
                                    Debugger.showLog(new LogMessage("VIDEO", "Cached", 1, DebugCategory.DEBUG));
                                    Video.this.updateDiskMediaFileUrl(Video.this.vastAd);
                                    Video.this.handleVideoEvents();
                                } else {
                                    Video.this.reportViolation(receivedBanner);
                                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), Video.this.vastAd.getErrorUrls());
                                    Video.this.dispatcher.dispatchOnFailedToLoadAd();
                                }
                            }
                        };
                        VideoDownloader.cache(String.valueOf(Video.this.vastAd.getVideoURL()), videoDownloaderListener);
                    }
                } else {
                    Debugger.showLog(new LogMessage("VIDEO", "No Ad", 1, DebugCategory.DEBUG));
                    Video.this.dispatcher.dispatchOnFailedToLoadAd();
                }
                return null;
            }
        }.execute();
    }

    public void handleVideoEvents() {
        if (isVideoPlayable()) {
            vastView = new VASTView(this.mContext, this.vastAd, this.rewardedVideo, this.dispatcher.getVASTAdListener(), getAutoCloseDuration(), isAutoCloseDisabled(), getVideoSkipInterval());
            this.dispatcher.dispatchOnReadyToShow();
        } else {
            SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), this.vastAd.getErrorUrls());
            this.dispatcher.dispatchOnFailedToLoadAd();
        }
    }

    public boolean isVideoPlayable() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(this.vastAd.getVideoURL().toString());
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.smaato.soma.video.Video.6
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer2, int what, int extra) {
                    Debugger.showLog(new LogMessage("VIDEO", "MP Err" + what, 1, DebugCategory.DEBUG));
                    Video.this.backgroundHandler.removeCallbacksAndMessages(null);
                    mediaPlayer2.release();
                    Runtime.getRuntime().gc();
                    Video.this.dispatcher.dispatchOnFailedToLoadAd();
                    return false;
                }
            });
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.smaato.soma.video.Video.7
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(final MediaPlayer mediaPlayer2) {
                    Debugger.showLog(new LogMessage("VIDEO", "MP prep", 1, DebugCategory.DEBUG));
                    if (Video.this.backgroundHandler != null) {
                        Video.this.backgroundHandler.postDelayed(new Runnable() { // from class: com.smaato.soma.video.Video.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                mediaPlayer2.release();
                                Runtime.getRuntime().gc();
                            }
                        }, 250L);
                    }
                }
            });
            mediaPlayer.prepare();
            mediaPlayer.start();
            return true;
        } catch (Exception e) {
            try {
                mediaPlayer.release();
                Runtime.getRuntime().gc();
            } catch (Exception e2) {
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateDiskMediaFileUrl(VASTAd vastAd) {
        String networkMediaFileUrl = String.valueOf(vastAd.getVideoURL());
        if (!DiskCacheService.containsKeyDiskCache(networkMediaFileUrl)) {
            return false;
        }
        String filePathDiskCache = DiskCacheService.getFilePathDiskCache(networkMediaFileUrl);
        vastAd.setVideoURL(filePathDiskCache);
        return true;
    }

    public void destroy() {
        try {
            if (vastView != null) {
                vastView.destroy();
                vastView.destroyDrawingCache();
                vastView = null;
            }
            if (this.adDownloader != null) {
                this.adDownloader.destroy();
                this.adDownloader = null;
            }
            this.mContext = null;
        } catch (Exception e) {
        }
    }

    public void reportViolation(ReceivedBannerInterface banner) {
        if (banner != null) {
            try {
                HashMap<String, Object> reportData = new HashMap<>();
                reportData.put("platform", "android");
                reportData.put(Values.SDK_VER, Values.SOMA_SDK_VERSION);
                if (this.adSettings != null) {
                    reportData.put(Values.PUB, String.valueOf(this.adSettings.getPublisherId()));
                    reportData.put(Values.ADSPACE, String.valueOf(this.adSettings.getAdspaceId()));
                }
                if (banner.getSessionId() != null) {
                    reportData.put(Values.SESSION_ID, banner.getSessionId());
                } else {
                    reportData.put(Values.SESSION_ID, "");
                }
                reportData.put("type", Values.VID_CACHE_FAIL);
                if (banner.getVastAd() != null) {
                    reportData.put(Values.VIOLATED_URL, banner.getVastAd().getVideoURL());
                    reportData.put(Values.ORIGINAL_URL, banner.getVastAd().getVideoURL());
                } else {
                    reportData.put(Values.VIOLATED_URL, "");
                    reportData.put(Values.ORIGINAL_URL, "");
                }
                reportData.put("timestamp", String.valueOf(System.currentTimeMillis()));
                if (this.mContext != null) {
                    reportData.put(Values.BUNDLE_ID, this.mContext.getApplicationContext().getPackageName() != null ? this.mContext.getApplicationContext().getPackageName() : "");
                }
                reportData.put(Values.SCI, banner.getSci() != null ? banner.getSci() : "");
                reportData.put(Values.API_KEY, "0");
                reportData.put(Values.API_VER, Integer.valueOf(Values.SOMA_API_VER));
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new PingPongReporterTask(), reportData);
            } catch (Exception e) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    protected static final class InterstitialStates {
        private static final /* synthetic */ InterstitialStates[] $VALUES = null;
        public static final InterstitialStates IS_NOT_READY = null;
        public static final InterstitialStates IS_READY = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/Video$InterstitialStates;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/Video$InterstitialStates;-><clinit>()V");
            safedk_Video$InterstitialStates_clinit_44d56f5302c1fa5c81d17a7153424378();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/Video$InterstitialStates;-><clinit>()V");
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

        static void safedk_Video$InterstitialStates_clinit_44d56f5302c1fa5c81d17a7153424378() {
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
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/Video$InterstitialOrientation;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/Video$InterstitialOrientation;-><clinit>()V");
            safedk_Video$InterstitialOrientation_clinit_8f7f08db49cda1b9f0e80b686a77a584();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/Video$InterstitialOrientation;-><clinit>()V");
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

        static void safedk_Video$InterstitialOrientation_clinit_8f7f08db49cda1b9f0e80b686a77a584() {
            PORTRAIT = new InterstitialOrientation("PORTRAIT", 0);
            LANDSCAPE = new InterstitialOrientation("LANDSCAPE", 1);
            $VALUES = new InterstitialOrientation[]{PORTRAIT, LANDSCAPE};
        }
    }
}
