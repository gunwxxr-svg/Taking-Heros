package com.unity3d.ads.video;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Build;
import android.widget.VideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class VideoPlayerView extends VideoView {
    private boolean _infoListenerEnabled;
    private MediaPlayer _mediaPlayer;
    private Timer _prepareTimer;
    private int _progressEventInterval;
    private Timer _videoTimer;
    private String _videoUrl;
    private Float _volume;

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoPlayerView(Context context) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ String access$000(VideoPlayerView x0) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->access$000(Lcom/unity3d/ads/video/VideoPlayerView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->access$000(Lcom/unity3d/ads/video/VideoPlayerView;)Ljava/lang/String;");
        String str = x0._videoUrl;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->access$000(Lcom/unity3d/ads/video/VideoPlayerView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ MediaPlayer access$102(VideoPlayerView x0, MediaPlayer x1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->access$102(Lcom/unity3d/ads/video/VideoPlayerView;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->access$102(Lcom/unity3d/ads/video/VideoPlayerView;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayer = x0._mediaPlayer = x1;
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->access$102(Lcom/unity3d/ads/video/VideoPlayerView;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        return mediaPlayer;
    }

    private void startPrepareTimer(long delay) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->startPrepareTimer(J)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->startPrepareTimer(J)V");
            safedk_VideoPlayerView_startPrepareTimer_746aa64af21cd9c24581367f2d568908(delay);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->startPrepareTimer(J)V");
        }
    }

    private void startVideoProgressTimer() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->startVideoProgressTimer()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->startVideoProgressTimer()V");
            safedk_VideoPlayerView_startVideoProgressTimer_6e3623da362ea58d45b503da27e8841d();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->startVideoProgressTimer()V");
        }
    }

    public int getProgressEventInterval() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->getProgressEventInterval()I");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->getProgressEventInterval()I");
        int iSafedk_VideoPlayerView_getProgressEventInterval_3d1116beab45c3a629850a137be2dc79 = safedk_VideoPlayerView_getProgressEventInterval_3d1116beab45c3a629850a137be2dc79();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->getProgressEventInterval()I");
        return iSafedk_VideoPlayerView_getProgressEventInterval_3d1116beab45c3a629850a137be2dc79;
    }

    public float getVolume() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->getVolume()F");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->getVolume()F");
        float fSafedk_VideoPlayerView_getVolume_301f7abf8c93d1a3b386cb36ba22bd9c = safedk_VideoPlayerView_getVolume_301f7abf8c93d1a3b386cb36ba22bd9c();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->getVolume()F");
        return fSafedk_VideoPlayerView_getVolume_301f7abf8c93d1a3b386cb36ba22bd9c;
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void pause() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->pause()V");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.pause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->pause()V");
        safedk_VideoPlayerView_pause_caa02affbec2d179e066d0a094085134();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->pause()V");
    }

    public void play() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->play()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->play()V");
            safedk_VideoPlayerView_play_aa4a99fa3684ae1f7f0152c91de27f88();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->play()V");
        }
    }

    public boolean prepare(String url, float initialVolume, int timeout) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->prepare(Ljava/lang/String;FI)Z");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->prepare(Ljava/lang/String;FI)Z");
        boolean zSafedk_VideoPlayerView_prepare_79c12e2e5f4eafc34592db54563e49c5 = safedk_VideoPlayerView_prepare_79c12e2e5f4eafc34592db54563e49c5(url, initialVolume, timeout);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->prepare(Ljava/lang/String;FI)Z");
        return zSafedk_VideoPlayerView_prepare_79c12e2e5f4eafc34592db54563e49c5;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void seekTo(int msec) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->seekTo(I)V");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.seekTo(msec);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->seekTo(I)V");
        safedk_VideoPlayerView_seekTo_2317f51935c2e9492284a2e238fac67a(msec);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->seekTo(I)V");
    }

    public void setInfoListenerEnabled(boolean enabled) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->setInfoListenerEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->setInfoListenerEnabled(Z)V");
            safedk_VideoPlayerView_setInfoListenerEnabled_e96c6f26f51c0443c8b51292ce756455(enabled);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->setInfoListenerEnabled(Z)V");
        }
    }

    public void setProgressEventInterval(int ms) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->setProgressEventInterval(I)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->setProgressEventInterval(I)V");
            safedk_VideoPlayerView_setProgressEventInterval_b35ace5c5094b7389619fb7ab9d5b0f5(ms);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->setProgressEventInterval(I)V");
        }
    }

    public void setVolume(Float volume) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->setVolume(Ljava/lang/Float;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->setVolume(Ljava/lang/Float;)V");
            safedk_VideoPlayerView_setVolume_5a845f9c0f751ad2bf9c05ca6d254281(volume);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->setVolume(Ljava/lang/Float;)V");
        }
    }

    public void stop() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->stop()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->stop()V");
            safedk_VideoPlayerView_stop_4fca2c2bf6ea1b4d18bb8cde0a6e0ede();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->stop()V");
        }
    }

    public void stopPrepareTimer() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->stopPrepareTimer()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->stopPrepareTimer()V");
            safedk_VideoPlayerView_stopPrepareTimer_0b958fff41cce9c9c5151974a90b3ccb();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->stopPrepareTimer()V");
        }
    }

    public void stopVideoProgressTimer() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;->stopVideoProgressTimer()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/video/VideoPlayerView;->stopVideoProgressTimer()V");
            safedk_VideoPlayerView_stopVideoProgressTimer_5f664b068d4373e74d453acfb9272c03();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/video/VideoPlayerView;->stopVideoProgressTimer()V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VideoPlayerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/video/VideoPlayerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/video/VideoPlayerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this._progressEventInterval = 500;
        this._mediaPlayer = null;
        this._volume = null;
        this._infoListenerEnabled = true;
    }

    private void safedk_VideoPlayerView_startVideoProgressTimer_6e3623da362ea58d45b503da27e8841d() {
        this._videoTimer = new Timer();
        this._videoTimer.scheduleAtFixedRate(new TimerTask() { // from class: com.unity3d.ads.video.VideoPlayerView.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                boolean isPlaying = false;
                try {
                    isPlaying = VideoPlayerView.this.isPlaying();
                    WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PROGRESS, Integer.valueOf(VideoPlayerView.this.getCurrentPosition()));
                } catch (IllegalStateException e) {
                    DeviceLog.exception("Exception while sending current position to webapp", e);
                    WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.ILLEGAL_STATE, VideoPlayerEvent.PROGRESS, VideoPlayerView.access$000(VideoPlayerView.this), Boolean.valueOf(isPlaying));
                }
            }
        }, this._progressEventInterval, this._progressEventInterval);
    }

    public void safedk_VideoPlayerView_stopVideoProgressTimer_5f664b068d4373e74d453acfb9272c03() {
        if (this._videoTimer != null) {
            this._videoTimer.cancel();
            this._videoTimer.purge();
            this._videoTimer = null;
        }
    }

    private void safedk_VideoPlayerView_startPrepareTimer_746aa64af21cd9c24581367f2d568908(long p0) {
        this._prepareTimer = new Timer();
        this._prepareTimer.schedule(new TimerTask() { // from class: com.unity3d.ads.video.VideoPlayerView.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!VideoPlayerView.this.isPlaying()) {
                    WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PREPARE_TIMEOUT, VideoPlayerView.access$000(VideoPlayerView.this));
                    DeviceLog.error("Video player prepare timeout: " + VideoPlayerView.access$000(VideoPlayerView.this));
                }
            }
        }, p0);
    }

    public void safedk_VideoPlayerView_stopPrepareTimer_0b958fff41cce9c9c5151974a90b3ccb() {
        if (this._prepareTimer != null) {
            this._prepareTimer.cancel();
            this._prepareTimer.purge();
            this._prepareTimer = null;
        }
    }

    public boolean safedk_VideoPlayerView_prepare_79c12e2e5f4eafc34592db54563e49c5(String p0, final float p1, int p2) {
        DeviceLog.entered();
        this._videoUrl = p0;
        setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.unity3d.ads.video.VideoPlayerView.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mp) {
                VideoPlayerView.this.stopPrepareTimer();
                if (mp != null) {
                    VideoPlayerView.access$102(VideoPlayerView.this, mp);
                }
                VideoPlayerView.this.setVolume(Float.valueOf(p1));
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PREPARED, VideoPlayerView.access$000(VideoPlayerView.this), Integer.valueOf(mp.getDuration()), Integer.valueOf(mp.getVideoWidth()), Integer.valueOf(mp.getVideoHeight()));
            }
        });
        setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.unity3d.ads.video.VideoPlayerView.4
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp, int what, int extra) {
                VideoPlayerView.this.stopPrepareTimer();
                if (mp != null) {
                    VideoPlayerView.access$102(VideoPlayerView.this, mp);
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.GENERIC_ERROR, VideoPlayerView.access$000(VideoPlayerView.this), Integer.valueOf(what), Integer.valueOf(extra));
                VideoPlayerView.this.stopVideoProgressTimer();
                return true;
            }
        });
        setInfoListenerEnabled(this._infoListenerEnabled);
        if (p2 > 0) {
            startPrepareTimer(p2);
        }
        try {
            setVideoPath(this._videoUrl);
            return true;
        } catch (Exception e) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PREPARE_ERROR, this._videoUrl);
            DeviceLog.exception("Error preparing video: " + this._videoUrl, e);
            return false;
        }
    }

    public void safedk_VideoPlayerView_play_aa4a99fa3684ae1f7f0152c91de27f88() {
        DeviceLog.entered();
        setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.unity3d.ads.video.VideoPlayerView.5
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mp) {
                if (mp != null) {
                    VideoPlayerView.access$102(VideoPlayerView.this, mp);
                }
                WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.COMPLETED, VideoPlayerView.access$000(VideoPlayerView.this));
                VideoPlayerView.this.stopVideoProgressTimer();
            }
        });
        start();
        stopVideoProgressTimer();
        startVideoProgressTimer();
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PLAY, this._videoUrl);
    }

    public void safedk_VideoPlayerView_setInfoListenerEnabled_e96c6f26f51c0443c8b51292ce756455(boolean p0) {
        this._infoListenerEnabled = p0;
        if (Build.VERSION.SDK_INT > 16) {
            if (this._infoListenerEnabled) {
                setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.unity3d.ads.video.VideoPlayerView.6
                    @Override // android.media.MediaPlayer.OnInfoListener
                    public boolean onInfo(MediaPlayer mp, int what, int extra) {
                        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.INFO, VideoPlayerView.access$000(VideoPlayerView.this), Integer.valueOf(what), Integer.valueOf(extra));
                        return true;
                    }
                });
            } else {
                setOnInfoListener(null);
            }
        }
    }

    public void safedk_VideoPlayerView_pause_caa02affbec2d179e066d0a094085134() {
        try {
            super.pause();
            stopVideoProgressTimer();
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PAUSE, this._videoUrl);
        } catch (Exception e) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PAUSE_ERROR, this._videoUrl);
            DeviceLog.exception("Error pausing video", e);
        }
    }

    public void safedk_VideoPlayerView_seekTo_2317f51935c2e9492284a2e238fac67a(int p0) {
        try {
            super.seekTo(p0);
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.SEEKTO, this._videoUrl);
        } catch (Exception e) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.SEEKTO_ERROR, this._videoUrl);
            DeviceLog.exception("Error seeking video", e);
        }
    }

    public void safedk_VideoPlayerView_stop_4fca2c2bf6ea1b4d18bb8cde0a6e0ede() {
        stopPlayback();
        stopVideoProgressTimer();
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.STOP, this._videoUrl);
    }

    public float safedk_VideoPlayerView_getVolume_301f7abf8c93d1a3b386cb36ba22bd9c() {
        return this._volume.floatValue();
    }

    public void safedk_VideoPlayerView_setVolume_5a845f9c0f751ad2bf9c05ca6d254281(Float p0) {
        try {
            this._mediaPlayer.setVolume(p0.floatValue(), p0.floatValue());
            this._volume = p0;
        } catch (Exception e) {
            DeviceLog.exception("MediaPlayer generic error", e);
        }
    }

    public void safedk_VideoPlayerView_setProgressEventInterval_b35ace5c5094b7389619fb7ab9d5b0f5(int p0) {
        this._progressEventInterval = p0;
        if (this._videoTimer != null) {
            stopVideoProgressTimer();
            startVideoProgressTimer();
        }
    }

    public int safedk_VideoPlayerView_getProgressEventInterval_3d1116beab45c3a629850a137be2dc79() {
        return this._progressEventInterval;
    }
}
