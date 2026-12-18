package com.tapjoy;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.webkit.ConsoleMessage;
import android.webkit.WebView;
import android.widget.VideoView;
import com.android.vending.billing.IabHelper;
import com.facebook.ads.AudienceNetworkActivity;
import com.my.target.ab;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.ep;
import com.tapjoy.internal.fh;
import com.tapjoy.internal.gp;
import com.tapjoy.mraid.listener.MraidViewListener;
import com.tapjoy.mraid.view.BasicWebView;
import com.tapjoy.mraid.view.MraidView;
import com.tonyodev.fetch.FetchConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TJAdUnit implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener {
    public static TJVideoListener publisherVideoListener;
    private boolean A;
    private boolean B;
    private ep C;
    TJAdUnitJSBridge a;
    BasicWebView b;
    MraidView c;
    VideoView d;
    volatile boolean e;
    private TJAdUnitWebViewListener g;
    private TJAdUnitVideoListener h;
    private TJAdUnitActivity i;
    private MediaPlayer j;
    private int k;
    private boolean l;
    private boolean m;
    private boolean n;
    private ScheduledFuture o;
    private AudioManager p;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private final Handler f = new Handler(Looper.getMainLooper());
    private int q = 0;
    private int z = -1;
    private final Runnable D = new Runnable() { // from class: com.tapjoy.TJAdUnit.1
        @Override // java.lang.Runnable
        public final void run() {
            int streamVolume = TJAdUnit.this.p.getStreamVolume(3);
            if (TJAdUnit.this.q != streamVolume) {
                TJAdUnit.this.q = streamVolume;
                TJAdUnit.c(TJAdUnit.this);
            }
        }
    };
    private final Runnable E = new Runnable() { // from class: com.tapjoy.TJAdUnit.6
        @Override // java.lang.Runnable
        public final void run() {
            if (TJAdUnit.this.d.getCurrentPosition() != 0) {
                if (!TJAdUnit.this.m) {
                    TJAdUnit.this.m = true;
                }
                TJAdUnit.this.a.onVideoStarted(TJAdUnit.this.k);
                TJAdUnit.this.F.run();
                return;
            }
            if (!TJAdUnit.this.A) {
                TJAdUnit.this.f.postDelayed(TJAdUnit.this.E, 200L);
            } else {
                TJAdUnit.o(TJAdUnit.this);
            }
        }
    };
    private final Runnable F = new Runnable() { // from class: com.tapjoy.TJAdUnit.7
        @Override // java.lang.Runnable
        public final void run() {
            TJAdUnit.this.a.onVideoProgress(TJAdUnit.this.d.getCurrentPosition());
            TJAdUnit.this.f.postDelayed(TJAdUnit.this.F, 500L);
        }
    };

    /* JADX INFO: loaded from: classes4.dex */
    public interface TJAdUnitVideoListener {
        void onVideoCompleted();

        void onVideoError(String str);

        void onVideoStart();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface TJAdUnitWebViewListener {
        void onClosed();

        void onContentReady();
    }

    static /* synthetic */ boolean o(TJAdUnit tJAdUnit) {
        tJAdUnit.B = true;
        return true;
    }

    static /* synthetic */ boolean p(TJAdUnit tJAdUnit) {
        tJAdUnit.l = false;
        return false;
    }

    static /* synthetic */ int q(TJAdUnit tJAdUnit) {
        tJAdUnit.k = 0;
        return 0;
    }

    static /* synthetic */ boolean t(TJAdUnit tJAdUnit) {
        tJAdUnit.y = true;
        return true;
    }

    public boolean preload(TJPlacementData placementData, Context context) {
        if (this.w || !placementData.isPrerenderingRequested() || !TJPlacementManager.canPreRenderPlacement() || TapjoyConnectCore.isViewOpen()) {
            fireContentReady();
            return false;
        }
        TapjoyLog.i("TJAdUnit", "Pre-rendering ad unit for placement: " + placementData.getPlacementName());
        TJPlacementManager.incrementPlacementPreRenderCount();
        load(placementData, true, context);
        return true;
    }

    public void load(final TJPlacementData placementData, final boolean shouldPrerenderContent, final Context context) {
        this.w = false;
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnit.2
            @Override // java.lang.Runnable
            public final void run() {
                byte b = 0;
                TJAdUnit tJAdUnit = TJAdUnit.this;
                Context context2 = context;
                if (Looper.myLooper() == Looper.getMainLooper() && !tJAdUnit.e && context2 != null) {
                    TapjoyLog.d("TJAdUnit", "Constructing ad unit");
                    tJAdUnit.e = true;
                    tJAdUnit.b = new BasicWebView(context2);
                    TapJoyNetworkBridge.webviewLoadDataWithBaseURL(tJAdUnit.b, null, "<!DOCTYPE html><html><head><title>Tapjoy Background Webview</title></head></html>", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    tJAdUnit.c = new MraidView(context2);
                    tJAdUnit.c.setListener(new a(tJAdUnit, b));
                    tJAdUnit.d = new VideoView(context2);
                    tJAdUnit.d.setOnCompletionListener(tJAdUnit);
                    tJAdUnit.d.setOnErrorListener(tJAdUnit);
                    tJAdUnit.d.setOnPreparedListener(tJAdUnit);
                    tJAdUnit.d.setVisibility(4);
                    tJAdUnit.a = new TJAdUnitJSBridge(context2, tJAdUnit);
                    if (context2 instanceof TJAdUnitActivity) {
                        tJAdUnit.setAdUnitActivity((TJAdUnitActivity) context2);
                    }
                }
                if (tJAdUnit.e) {
                    TapjoyLog.i("TJAdUnit", "Loading ad unit content");
                    TJAdUnit.this.w = true;
                    if (!ct.c(placementData.getRedirectURL())) {
                        if (placementData.isPreloadDisabled()) {
                            TapJoyNetworkBridge.webviewPostUrl(TJAdUnit.this.c, placementData.getRedirectURL(), null);
                        } else {
                            TJAdUnit.this.c.loadUrl(placementData.getRedirectURL());
                        }
                    } else if (placementData.getBaseURL() != null && placementData.getHttpResponse() != null) {
                        TJAdUnit.this.c.loadDataWithBaseURL(placementData.getBaseURL(), placementData.getHttpResponse(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    } else {
                        TapjoyLog.e("TJAdUnit", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error loading ad unit content"));
                        TJAdUnit.this.w = false;
                    }
                    TJAdUnit.this.x = TJAdUnit.this.w && shouldPrerenderContent;
                }
            }
        });
    }

    public void resume(TJAdUnitSaveStateData saveStateData) {
        if (this.a.didLaunchOtherActivity) {
            TapjoyLog.d("TJAdUnit", "onResume bridge.didLaunchOtherActivity callbackID: " + this.a.otherActivityCallbackID);
            this.a.invokeJSCallback(this.a.otherActivityCallbackID, Boolean.TRUE);
            this.a.didLaunchOtherActivity = false;
        }
        this.A = false;
        this.a.setEnabled(true);
        if (saveStateData != null) {
            this.k = saveStateData.seekTime;
            this.d.seekTo(this.k);
            if (this.j != null) {
                this.s = saveStateData.isVideoMuted;
            }
        }
        if (this.B) {
            this.B = false;
            this.f.postDelayed(this.E, 200L);
        }
    }

    public void pause() {
        this.A = true;
        this.a.setEnabled(false);
        pauseVideo();
    }

    public void invokeBridgeCallback(String callbackID, Object... argArray) {
        if (this.a != null && callbackID != null) {
            this.a.invokeJSCallback(callbackID, argArray);
        }
    }

    public void destroy() {
        this.a.destroy();
        if (this.b != null) {
            this.b.removeAllViews();
            this.b = null;
        }
        if (this.c != null) {
            this.c.removeAllViews();
            this.c = null;
        }
        b();
        this.e = false;
        this.v = false;
        setAdUnitActivity(null);
        a();
        this.j = null;
        if (this.g != null) {
            this.g.onClosed();
        }
        resetContentLoadState();
    }

    public void resetContentLoadState() {
        this.w = false;
        this.y = false;
        this.x = false;
        this.z = -1;
        this.u = false;
        this.s = false;
    }

    public void setVisible(boolean visible) {
        this.v = visible;
        if (!this.v || !this.y) {
            return;
        }
        this.a.display();
    }

    public void fireContentReady() {
        if (this.g != null) {
            this.g.onContentReady();
        }
    }

    public void closeRequested(boolean shouldForceClose) {
        if (this.c != null && this.c.videoPlaying()) {
            this.c.videoViewCleanup();
        } else {
            this.a.closeRequested(Boolean.valueOf(shouldForceClose));
        }
    }

    public void setOrientation(int requestedOrientation) {
        int i = 0;
        TJAdUnitActivity tJAdUnitActivity = this.i;
        if (tJAdUnitActivity == null) {
            return;
        }
        TJAdUnitActivity tJAdUnitActivity2 = this.i;
        if (tJAdUnitActivity2 != null) {
            int rotation = tJAdUnitActivity2.getWindowManager().getDefaultDisplay().getRotation();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            tJAdUnitActivity2.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            if (((rotation != 0 && rotation != 2) || i3 <= i2) && ((rotation != 1 && rotation != 3) || i2 <= i3)) {
                switch (rotation) {
                    case 0:
                        break;
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 8;
                        break;
                    case 3:
                        i = 9;
                        break;
                    default:
                        TapjoyLog.w("TJAdUnit", "Unknown screen orientation. Defaulting to landscape.");
                        break;
                }
            } else {
                switch (rotation) {
                    case 0:
                        i = 1;
                        break;
                    case 1:
                        break;
                    case 2:
                        i = 9;
                        break;
                    case 3:
                        i = 8;
                        break;
                    default:
                        i = 1;
                        break;
                }
            }
        } else {
            i = -1;
        }
        if (this.z != -1) {
            i = this.z;
        }
        if ((a(i) && a(requestedOrientation)) || (b(i) && b(requestedOrientation))) {
            requestedOrientation = this.z;
        }
        tJAdUnitActivity.setRequestedOrientation(requestedOrientation);
        this.z = requestedOrientation;
        this.u = true;
    }

    public void unsetOrientation() {
        TJAdUnitActivity tJAdUnitActivity = this.i;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.setRequestedOrientation(-1);
        }
        this.z = -1;
        this.u = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        TapjoyLog.d("TJAdUnit", "detachVolumeListener");
        if (this.o != null) {
            this.o.cancel(false);
            this.o = null;
        }
        this.p = null;
    }

    private static boolean a(int i) {
        return i == 0 || i == 8 || i == 6 || i == 11;
    }

    private static boolean b(int i) {
        return i == 1 || i == 9 || i == 7 || i == 12;
    }

    public void setAdUnitActivity(TJAdUnitActivity activity) {
        this.i = activity;
        if (this.c != null) {
            this.c.setContext(this.i);
        }
        if (this.a != null) {
            this.a.setAdUnitActivity(this.i);
        }
    }

    public void setAdContentTracker(ep adContentTracker) {
        this.C = adContentTracker;
    }

    public void setBackgroundColor(final String hexColor, final TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnit.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TapjoyLog.d("TJAdUnit", "setBackgroundColor: " + hexColor);
                    TJAdUnit.this.b.setBackgroundColor(Color.parseColor(hexColor));
                    adUnitAsyncTaskListner.onComplete(true);
                } catch (Exception e) {
                    TapjoyLog.d("TJAdUnit", "Error setting background color. backgroundWebView: " + TJAdUnit.this.b + ", hexColor: " + hexColor);
                    adUnitAsyncTaskListner.onComplete(false);
                }
            }
        });
    }

    public void setBackgroundContent(final String backgroundHTML, final TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnit.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    TapjoyLog.d("TJAdUnit", "setBackgroundContent: " + backgroundHTML);
                    TapJoyNetworkBridge.webviewLoadDataWithBaseURL(TJAdUnit.this.b, null, backgroundHTML, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    adUnitAsyncTaskListner.onComplete(true);
                } catch (Exception e) {
                    TapjoyLog.d("TJAdUnit", "Error setting background content. backgroundWebView: " + TJAdUnit.this.b + ", content: " + backgroundHTML);
                    adUnitAsyncTaskListner.onComplete(false);
                }
            }
        });
    }

    public void setWebViewListener(TJAdUnitWebViewListener adUnitWebViewListener) {
        this.g = adUnitWebViewListener;
    }

    public void setVideoListener(TJAdUnitVideoListener adUnitVideoListener) {
        this.h = adUnitVideoListener;
    }

    public int getOrientation() {
        return this.z;
    }

    public boolean hasCalledLoad() {
        return this.w;
    }

    public boolean isPrerendered() {
        return this.x;
    }

    public boolean isLockedOrientation() {
        return this.u;
    }

    public BasicWebView getBackgroundWebView() {
        return this.b;
    }

    public MraidView getWebView() {
        return this.c;
    }

    public boolean getCloseRequested() {
        return this.a.closeRequested;
    }

    public void loadVideoUrl(final String videoURL, final TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnit.5
            @Override // java.lang.Runnable
            public final void run() {
                if (TJAdUnit.this.d != null) {
                    TapjoyLog.i("TJAdUnit", "loadVideoUrl: " + videoURL);
                    TJAdUnit.this.d.setVideoPath(videoURL);
                    TJAdUnit.this.d.setVisibility(0);
                    TJAdUnit.this.d.seekTo(0);
                    adUnitAsyncTaskListner.onComplete(true);
                    return;
                }
                adUnitAsyncTaskListner.onComplete(false);
            }
        });
    }

    public boolean playVideo() {
        TapjoyLog.i("TJAdUnit", ab.bv);
        if (this.d == null) {
            return false;
        }
        this.d.start();
        this.n = false;
        this.f.postDelayed(this.E, 200L);
        return true;
    }

    public boolean pauseVideo() {
        b();
        if (this.d == null || !this.d.isPlaying()) {
            return false;
        }
        this.d.pause();
        this.k = this.d.getCurrentPosition();
        TapjoyLog.i("TJAdUnit", "Video paused at: " + this.k);
        this.a.onVideoPaused(this.k);
        return true;
    }

    public void clearVideo(final TJAdUnitJSBridge.AdUnitAsyncTaskListner adUnitAsyncTaskListner) {
        if (this.d != null) {
            b();
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnit.8
                @Override // java.lang.Runnable
                public final void run() {
                    TJAdUnit.this.d.setVisibility(4);
                    TJAdUnit.this.d.stopPlayback();
                    TJAdUnit.this.m = false;
                    TJAdUnit.p(TJAdUnit.this);
                    TJAdUnit.q(TJAdUnit.this);
                    adUnitAsyncTaskListner.onComplete(true);
                }
            });
        } else {
            adUnitAsyncTaskListner.onComplete(false);
        }
    }

    final void a(boolean z) {
        if (this.j != null) {
            if (z) {
                this.j.setVolume(0.0f, 0.0f);
            } else {
                this.j.setVolume(1.0f, 1.0f);
            }
            if (this.t != z) {
                this.t = z;
                this.a.onVolumeChanged();
                return;
            }
            return;
        }
        this.s = z;
    }

    public void attachVolumeListener(boolean isAttached, int interval) {
        TJAdUnitActivity tJAdUnitActivity;
        TapjoyLog.d("TJAdUnit", "attachVolumeListener: isAttached=" + isAttached + "; interval=" + interval);
        a();
        if (isAttached && (tJAdUnitActivity = this.i) != null) {
            this.p = (AudioManager) tJAdUnitActivity.getSystemService("audio");
            this.q = this.p.getStreamVolume(3);
            this.r = this.p.getStreamMaxVolume(3);
            this.o = gp.a.scheduleWithFixedDelay(this.D, interval, interval, TimeUnit.MILLISECONDS);
        }
    }

    public VideoView getVideoView() {
        return this.d;
    }

    public int getVideoSeekTime() {
        return this.k;
    }

    public boolean isVideoComplete() {
        return this.n;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        TapjoyLog.i("TJAdUnit", "video -- onPrepared");
        final int duration = this.d.getDuration();
        final int measuredWidth = this.d.getMeasuredWidth();
        final int measuredHeight = this.d.getMeasuredHeight();
        this.j = mp;
        if (this.s) {
            a(this.s);
        }
        if (this.k > 0 && this.d.getCurrentPosition() != this.k) {
            this.j.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.tapjoy.TJAdUnit.9
                @Override // android.media.MediaPlayer.OnSeekCompleteListener
                public final void onSeekComplete(MediaPlayer mp2) {
                    TJAdUnit.this.a.onVideoReady(duration, measuredWidth, measuredHeight);
                }
            });
        } else {
            this.a.onVideoReady(duration, measuredWidth, measuredHeight);
        }
        this.j.setOnInfoListener(this);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        String str;
        String str2;
        TapjoyLog.e("TJAdUnit", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Error encountered when instantiating the VideoView: " + what + " - " + extra));
        this.l = true;
        b();
        switch (what) {
            case 100:
                str = "MEDIA_ERROR_SERVER_DIED";
                break;
            default:
                str = "MEDIA_ERROR_UNKNOWN";
                break;
        }
        String str3 = str + " -- ";
        switch (extra) {
            case IabHelper.IABHELPER_INVALID_CONSUMPTION /* -1010 */:
                str2 = str3 + "MEDIA_ERROR_UNSUPPORTED";
                break;
            case IabHelper.IABHELPER_MISSING_TOKEN /* -1007 */:
                str2 = str3 + "MEDIA_ERROR_MALFORMED";
                break;
            case IabHelper.IABHELPER_SEND_INTENT_FAILED /* -1004 */:
                str2 = str3 + "MEDIA_ERROR_IO";
                break;
            case FetchConst.ERROR_SERVER_ERROR /* -110 */:
                str2 = str3 + "MEDIA_ERROR_TIMED_OUT";
                break;
            default:
                str2 = str3 + "MEDIA_ERROR_EXTRA_UNKNOWN";
                break;
        }
        this.a.onVideoError(str2);
        return what == 1 || extra == -1004;
    }

    private void b() {
        this.f.removeCallbacks(this.E);
        this.f.removeCallbacks(this.F);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        TapjoyLog.i("TJAdUnit", "video -- onCompletion");
        b();
        this.n = true;
        if (!this.l) {
            this.a.onVideoCompletion();
        }
        this.l = false;
    }

    public void fireOnVideoStart() {
        TapjoyLog.v("TJAdUnit", "Firing onVideoStart");
        if (getPublisherVideoListener() != null) {
            getPublisherVideoListener().onVideoStart();
        }
        if (this.h != null) {
            this.h.onVideoStart();
        }
    }

    public void fireOnVideoError(String errorMessage) {
        TapjoyLog.e("TJAdUnit", "Firing onVideoError with error: " + errorMessage);
        if (getPublisherVideoListener() != null) {
            getPublisherVideoListener().onVideoError(3);
        }
        if (this.h != null) {
            this.h.onVideoError(errorMessage);
        }
    }

    public void fireOnVideoComplete() {
        TapjoyLog.v("TJAdUnit", "Firing onVideoComplete");
        if (getPublisherVideoListener() != null) {
            getPublisherVideoListener().onVideoComplete();
        }
        if (this.h != null) {
            this.h.onVideoCompleted();
        }
    }

    public String getVolume() {
        return String.format("%.2f", Double.valueOf(((double) this.q) / ((double) this.r)));
    }

    public boolean isMuted() {
        return this.t;
    }

    public void startAdContentTracking(String name, JSONObject adUnitParams) {
        if (this.C != null) {
            this.C.a(name, adUnitParams);
        }
    }

    public void endAdContentTracking(String name, JSONObject adUnitParams) {
        if (this.C != null) {
            c();
            this.C.b(name, adUnitParams);
        }
    }

    public void sendAdContentTracking(String name, JSONObject adUnitParams) {
        if (this.C != null) {
            c();
            ep epVar = this.C;
            Map mapA = ep.a(adUnitParams);
            fh.e(name).a(epVar.a).a(mapA).b(ep.b(adUnitParams)).c();
        }
    }

    private void c() {
        if (this.C != null) {
            this.C.a("prerendered", Boolean.valueOf(this.x));
        }
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mp, int what, int extra) {
        String str = "";
        switch (what) {
            case 3:
                str = "MEDIA_INFO_VIDEO_RENDERING_START";
                break;
            case 700:
                str = "MEDIA_INFO_VIDEO_TRACK_LAGGING";
                break;
            case 701:
                str = "MEDIA_INFO_BUFFERING_START";
                break;
            case 702:
                str = "MEDIA_INFO_BUFFERING_END";
                break;
            case 801:
                str = "MEDIA_INFO_NOT_SEEKABLE";
                break;
        }
        this.a.onVideoInfo(str);
        return false;
    }

    public TJVideoListener getPublisherVideoListener() {
        return publisherVideoListener;
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a implements MraidViewListener {
        private a() {
        }

        /* synthetic */ a(TJAdUnit tJAdUnit, byte b) {
            this();
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final boolean onResizeClose() {
            return false;
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final boolean onResize() {
            return false;
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final boolean onReady() {
            return false;
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final boolean onEventFired() {
            return false;
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final boolean onClose() {
            TJAdUnitActivity tJAdUnitActivity = TJAdUnit.this.i;
            if (tJAdUnitActivity != null) {
                tJAdUnitActivity.handleClose();
                return false;
            }
            return false;
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        @TargetApi(8)
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (TJAdUnit.this.a.closeRequested) {
                String[] strArr = {"Uncaught", "uncaught", "Error", "error", "not defined"};
                TapjoyLog.d("TJAdUnit", "shouldClose...");
                TJAdUnitActivity tJAdUnitActivity = TJAdUnit.this.i;
                if (tJAdUnitActivity != null) {
                    for (int i = 0; i < 5; i++) {
                        if (consoleMessage.message().contains(strArr[i])) {
                            tJAdUnitActivity.handleClose();
                            break;
                        }
                    }
                }
            }
            return true;
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            TJAdUnitActivity tJAdUnitActivity = TJAdUnit.this.i;
            if (tJAdUnitActivity != null) {
                tJAdUnitActivity.showErrorDialog();
            }
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final void onPageStarted(WebView view, String url, Bitmap favicon) {
            TapjoyLog.d("TJAdUnit", "onPageStarted: " + url);
            if (TJAdUnit.this.a != null) {
                TJAdUnit.this.a.allowRedirect = true;
                TJAdUnit.this.a.customClose = false;
                TJAdUnit.this.a.closeRequested = false;
                TJAdUnit.this.a();
            }
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        public final void onPageFinished(WebView view, String url) {
            TapjoyLog.d("TJAdUnit", "onPageFinished: " + url);
            if (TJAdUnit.this != null && TJAdUnit.this.c != null && TJAdUnit.this.c.isMraid()) {
                TJAdUnit.this.a.allowRedirect = false;
            }
            TJAdUnitActivity tJAdUnitActivity = TJAdUnit.this.i;
            if (tJAdUnitActivity != null) {
                tJAdUnitActivity.setProgressSpinnerVisibility(false);
            }
            TJAdUnit.t(TJAdUnit.this);
            if (TJAdUnit.this.v) {
                TJAdUnit.v(TJAdUnit.this);
            }
            TJAdUnit.this.a.flushMessageQueue();
        }

        @Override // com.tapjoy.mraid.listener.MraidViewListener
        @TargetApi(9)
        public final boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!a()) {
                TJAdUnitActivity tJAdUnitActivity = TJAdUnit.this.i;
                if (tJAdUnitActivity == null) {
                    return true;
                }
                tJAdUnitActivity.showErrorDialog();
                return true;
            }
            TapjoyLog.d("TJAdUnit", "interceptURL: " + url);
            if (TJAdUnit.this != null && TJAdUnit.this.c != null && TJAdUnit.this.c.isMraid() && url.contains("mraid")) {
                return false;
            }
            if (!a(url)) {
                if (TJAdUnit.this.a.allowRedirect) {
                    return false;
                }
                TapJoyNetworkBridge.webviewLoadUrl(view, url);
                return true;
            }
            TapjoyLog.d("TJAdUnit", "Open redirecting URL:" + url);
            ((MraidView) view).loadUrlStandard(url);
            return true;
        }

        private static boolean a(String str) {
            try {
                String host = new URL(TapjoyConfig.TJC_SERVICE_URL).getHost();
                return (host != null && str.contains(host)) || str.contains(TapjoyConnectCore.getRedirectDomain()) || str.contains(TapjoyUtil.getRedirectDomain(TapjoyConnectCore.getPlacementURL()));
            } catch (MalformedURLException e) {
                return false;
            }
        }

        private boolean a() {
            try {
                NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = TapJoyNetworkBridge.connectivityManagerGetActiveNetworkInfo(TJAdUnit.this.c.getConnectivityManager());
                return networkInfoConnectivityManagerGetActiveNetworkInfo != null && TapJoyNetworkBridge.networkInfoIsAvailable(networkInfoConnectivityManagerGetActiveNetworkInfo) && TapJoyNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo);
            } catch (Exception e) {
                return false;
            }
        }
    }

    static /* synthetic */ void c(TJAdUnit tJAdUnit) {
        tJAdUnit.a.onVolumeChanged();
    }

    static /* synthetic */ void v(TJAdUnit tJAdUnit) {
        tJAdUnit.a.display();
    }
}
