package com.vungle.warren.ui;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.android.vending.billing.IabHelper;
import com.ironsource.sdk.constants.Constants;
import com.moat.analytics.mobile.vng.ReactiveVideoTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleCameraBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.TJAdUnitConstants;
import com.tonyodev.fetch.FetchConst;
import com.vungle.warren.AdvertisementPresenterFactory;
import com.vungle.warren.Vungle;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.presenter.AdvertisementPresenter;
import com.vungle.warren.utility.ViewUtility;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class VungleActivity extends Activity implements AdView, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener {
    protected static final double NINE_BY_SIXTEEN_ASPECT_RATIO = 0.5625d;
    public static final String PLACEMENT_EXTRA = "placement";
    private static final String TAG = "VungleActivity";
    private static AdvertisementPresenter.EventListener bus;
    private BroadcastReceiver broadcastReciever;
    private ImageView closeButton;
    private ImageView ctaOverlay;
    private AlertDialog dialog;
    private Handler handler;
    private MediaPlayer mediaPlayer;
    private ImageView muteButton;
    private boolean muted;
    private boolean pendingPause;
    private String placementId;
    private AdvertisementPresenter presenter;
    private AdvertisementPresenterFactory presenterFactory;
    private ImageView privacyOverlay;
    private ProgressBar progressBar;
    private boolean released;
    private Runnable reportProgress;
    private int videoPosition;
    private VideoView videoView;
    private ReactiveVideoTracker viewabilityTracker;
    private WebView webView;

    /* JADX WARN: Illegal instructions before constructor call */
    public VungleActivity() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleActivity;-><init>()V");
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static void safedk_VungleActivity_startActivity_7e5fd1368991034e8ee75d8c2e375b23(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/vungle/warren/ui/VungleActivity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.b);
        VungleCameraBridge.activityStartActivity(p0, p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.b);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.b)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_VungleActivity_onCreate_463cfc1c6e029abc6264777fc986f124(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(b.b)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleActivity;->onDestroy()V");
        safedk_VungleActivity_onDestroy_d32b81807eb6197b1b72f0d3637f26be();
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleActivity;->onDestroy()V");
    }

    private VungleActivity(StartTimeStats p1) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/ui/VungleActivity;-><init>()V")) {
            this.handler = new Handler();
            this.videoPosition = 0;
            this.muted = false;
            this.released = false;
        }
    }

    public static void setEventListener(AdvertisementPresenter.EventListener listener) {
        bus = listener;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void safedk_VungleActivity_onCreate_463cfc1c6e029abc6264777fc986f124(Bundle p0) {
        super.onCreate(p0);
        requestWindowFeature(1);
        getWindow().setFlags(16777216, 16777216);
        Resources resources = getResources();
        RelativeLayout parentLayout = new RelativeLayout(this);
        ViewGroup.LayoutParams matchParentLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
        parentLayout.setLayoutParams(matchParentLayoutParams);
        this.videoView = new VideoView(this);
        RelativeLayout.LayoutParams videoViewLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
        videoViewLayoutParams.addRule(13);
        this.videoView.setLayoutParams(videoViewLayoutParams);
        View view = this.videoView;
        if (view != null) {
            parentLayout.addView(view, videoViewLayoutParams);
        }
        this.webView = new WebView(this);
        this.webView.setLayoutParams(matchParentLayoutParams);
        View view2 = this.webView;
        if (view2 != null) {
            parentLayout.addView(view2, matchParentLayoutParams);
        }
        this.progressBar = new ProgressBar(this, null, R.attr.progressBarStyleHorizontal);
        int progressBarHeight = (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics());
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, progressBarHeight);
        progressBarLayoutParams.addRule(12);
        this.progressBar.setLayoutParams(progressBarLayoutParams);
        this.progressBar.setMax(100);
        this.progressBar.setIndeterminate(false);
        this.progressBar.setVisibility(4);
        View view3 = this.progressBar;
        if (view3 != null) {
            parentLayout.addView(view3);
        }
        int imageViewDimension = (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics());
        RelativeLayout.LayoutParams imageViewLayoutParams = new RelativeLayout.LayoutParams(imageViewDimension, imageViewDimension);
        int imageViewMargin = (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics());
        imageViewLayoutParams.setMargins(imageViewMargin, imageViewMargin, imageViewMargin, imageViewMargin);
        this.muteButton = new ImageView(this);
        this.muteButton.setImageBitmap(ViewUtility.getBitmap(ViewUtility.Asset.unMute, this));
        this.muteButton.setLayoutParams(imageViewLayoutParams);
        this.muteButton.setVisibility(8);
        View view4 = this.muteButton;
        if (view4 != null) {
            parentLayout.addView(view4);
        }
        RelativeLayout.LayoutParams closeLayoutParams = new RelativeLayout.LayoutParams(imageViewDimension, imageViewDimension);
        closeLayoutParams.setMargins(imageViewMargin, imageViewMargin, imageViewMargin, imageViewMargin);
        this.closeButton = new ImageView(this);
        this.closeButton.setImageBitmap(ViewUtility.getBitmap(ViewUtility.Asset.close, this));
        closeLayoutParams.addRule(11);
        this.closeButton.setLayoutParams(closeLayoutParams);
        this.closeButton.setVisibility(8);
        View view5 = this.closeButton;
        if (view5 != null) {
            parentLayout.addView(view5);
        }
        RelativeLayout.LayoutParams ctaOverlayLayoutParams = new RelativeLayout.LayoutParams(imageViewDimension, imageViewDimension);
        ctaOverlayLayoutParams.addRule(12);
        ctaOverlayLayoutParams.addRule(11);
        ctaOverlayLayoutParams.setMargins(imageViewMargin, imageViewMargin, imageViewMargin, imageViewMargin);
        this.ctaOverlay = new ImageView(this);
        this.ctaOverlay.setLayoutParams(ctaOverlayLayoutParams);
        this.ctaOverlay.setVisibility(8);
        View view6 = this.ctaOverlay;
        if (view6 != null) {
            parentLayout.addView(view6);
        }
        RelativeLayout.LayoutParams privacyLayoutParams = new RelativeLayout.LayoutParams(imageViewDimension, imageViewDimension);
        privacyLayoutParams.addRule(12);
        privacyLayoutParams.addRule(9);
        privacyLayoutParams.setMargins(imageViewMargin, imageViewMargin, imageViewMargin, imageViewMargin);
        this.privacyOverlay = new ImageView(this);
        this.privacyOverlay.setLayoutParams(privacyLayoutParams);
        this.privacyOverlay.setVisibility(8);
        View view7 = this.privacyOverlay;
        if (view7 != null) {
            parentLayout.addView(view7);
        }
        setContentView(parentLayout, matchParentLayoutParams);
        if (!Vungle.isInitialized() || bus == null) {
            finish();
            return;
        }
        String user = safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), "userID") ? safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "userID") : null;
        this.placementId = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), PLACEMENT_EXTRA);
        this.presenterFactory = new AdvertisementPresenterFactory();
        this.presenter = this.presenterFactory.getAdPresenter(this.placementId, p0, user);
        if (this.presenter == null) {
            if (bus != null) {
                bus.onError(new VungleException(10));
            }
            finish();
        } else {
            this.presenter.setEventListener(bus);
            this.presenter.attach(this);
            this.presenter.prepare(p0);
            prepare(p0);
        }
    }

    private void prepare(Bundle savedInstanceState) {
        this.videoView.setOnPreparedListener(this);
        this.webView.setWebViewClient(this.presenter.getWebViewClient());
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.addJavascriptInterface(new JavascriptBridge(this.presenter), Constants.JAVASCRIPT_INTERFACE_NAME);
        if (Build.VERSION.SDK_INT >= 17 && Build.VERSION.SDK_INT <= 19) {
            this.webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.videoView.setVisibility(8);
        this.webView.setVisibility(8);
    }

    /* JADX INFO: renamed from: com.vungle.warren.ui.VungleActivity$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ VungleActivity this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(VungleActivity this$0) {
            Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity$1;-><init>(Lcom/vungle/warren/ui/VungleActivity;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleActivity$1;-><init>(Lcom/vungle/warren/ui/VungleActivity;)V");
        }

        public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(b.b)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleActivity$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_VungleActivity$1_onReceive_5176b9683ff79d95b445709ce17f5afd(context, intent);
                startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleActivity$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(VungleActivity p1, StartTimeStats p2) {
            Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleActivity$1;-><init>(Lcom/vungle/warren/ui/VungleActivity;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/ui/VungleActivity$1;-><init>(Lcom/vungle/warren/ui/VungleActivity;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_VungleActivity$1_onReceive_5176b9683ff79d95b445709ce17f5afd(Context p0, Intent p1) {
            String command = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, TJAdUnitConstants.String.COMMAND);
            switch (command) {
                case "closeFlex":
                    String placementID = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, VungleActivity.PLACEMENT_EXTRA);
                    if (this.this$0.presenter.handleExit(placementID)) {
                        this.this$0.close();
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("No such command " + command);
            }
        }
    }

    private void connectBroadcastReceiver() {
        this.broadcastReciever = new AnonymousClass1(this);
        registerReceiver(this.broadcastReciever, new IntentFilter("AdvertisementBus"));
    }

    @Override // android.app.Activity
    protected void onStart() {
        connectBroadcastReceiver();
        super.onStart();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (this.videoView != null) {
            this.videoView.seekTo(this.videoPosition);
        }
        setupPlayerProgressBar();
    }

    @Override // android.app.Activity
    protected void onStop() {
        if (this.reportProgress != null) {
            this.handler.removeCallbacks(this.reportProgress);
        }
        unregisterReceiver(this.broadcastReciever);
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            resumeAd();
        } else {
            pauseAd();
        }
    }

    private void pauseAd() {
        if (this.webView != null) {
            this.webView.onPause();
        }
        if (!this.released && this.videoView.isPlaying()) {
            this.videoView.pause();
            this.videoPosition = this.videoView.getCurrentPosition();
        }
        this.presenter.stop(isChangingConfigurations(), isFinishing());
    }

    private void resumeAd() {
        setImmersiveMode();
        if (this.webView != null) {
            this.webView.onResume();
        }
        if (this.dialog == null || !this.dialog.isShowing()) {
            if (!this.videoView.isPlaying() && this.mediaPlayer != null) {
                this.videoView.requestFocus();
                this.videoView.seekTo(this.videoPosition);
                this.videoView.start();
                return;
            }
            this.presenter.play();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 2) {
            Log.d(TAG, "landscape");
        } else if (newConfig.orientation == 1) {
            Log.d(TAG, "portrait");
        }
        this.presenter.notifyPropertiesChanged();
    }

    @Override // android.app.Activity
    @SuppressLint({"ResourceType"})
    public void onBackPressed() {
        if (this.presenter.handleExit(null)) {
            close();
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onRestoreInstanceState(savedInstanceState, persistentState);
        if (savedInstanceState != null) {
            this.videoPosition = savedInstanceState.getInt("videoPosition");
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        this.mediaPlayer = mp;
        this.muteButton.setVisibility(0);
        if (this.muted) {
            mp.setVolume(0.0f, 0.0f);
        }
        mp.seekTo(this.videoPosition);
        mp.start();
        this.presenter.initializeViewabilityTracker(mp.getDuration(), this.videoView);
        mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.vungle.warren.ui.VungleActivity.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mp2) {
                Log.d(VungleActivity.TAG, "mediaplayer onCompletion");
                if (VungleActivity.this.reportProgress != null) {
                    VungleActivity.this.handler.removeCallbacks(VungleActivity.this.reportProgress);
                }
                VungleActivity.this.presenter.onProgressUpdate(100);
                VungleActivity.this.runOnUiThread(new Runnable() { // from class: com.vungle.warren.ui.VungleActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VungleActivity.this.muteButton.setEnabled(false);
                        VungleActivity.this.presenter.stopViewabilityTracker();
                    }
                });
            }
        });
        mp.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.vungle.warren.ui.VungleActivity.3
            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0000. Please report as an issue. */
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp2, int what, int extra) {
                switch (what) {
                }
                return true;
            }
        });
        this.presenter.reportAction(TJAdUnitConstants.String.VIDEO_LENGTH, String.format(Locale.ENGLISH, "%d", Integer.valueOf(mp.getDuration())));
        setupPlayerProgressBar();
        if (this.pendingPause || (this.dialog != null && this.dialog.isShowing())) {
            this.pendingPause = false;
            this.videoView.pause();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState");
        this.presenter.generateSaveState(outState);
        this.presenterFactory.saveState(outState);
        if (this.videoView != null) {
            outState.putInt("videoPosition", this.videoPosition);
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Log.d(TAG, "onRestoreInstanceState(" + savedInstanceState + ")");
        this.presenter.restoreFromSave(savedInstanceState);
        if (savedInstanceState != null) {
            this.videoPosition = savedInstanceState.getInt("videoPosition", 0);
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void updateWindow(boolean isFlexView) {
        if (isFlexView) {
            DisplayMetrics metrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(metrics);
            int heightPixels = metrics.heightPixels;
            int widthPixels = metrics.widthPixels;
            int orientation = getResources().getConfiguration().orientation;
            RelativeLayout.LayoutParams params = null;
            if (orientation == 1) {
                getWindow().setGravity(83);
                getWindow().setLayout(widthPixels, (int) Math.round(((double) widthPixels) * NINE_BY_SIXTEEN_ASPECT_RATIO));
                params = new RelativeLayout.LayoutParams(widthPixels, (int) (((double) widthPixels) * NINE_BY_SIXTEEN_ASPECT_RATIO));
            } else if (orientation == 2) {
                getWindow().setLayout((int) Math.round(((double) heightPixels) * NINE_BY_SIXTEEN_ASPECT_RATIO), heightPixels);
                getWindow().setGravity(85);
                params = new RelativeLayout.LayoutParams((int) Math.round(((double) heightPixels) * NINE_BY_SIXTEEN_ASPECT_RATIO), heightPixels);
                params.addRule(11, -1);
            }
            this.webView.setLayoutParams(params);
            getWindow().addFlags(288);
            return;
        }
        getWindow().setFlags(1024, 1024);
        getWindow().getDecorView().setBackgroundColor(-16777216);
    }

    @Override // com.vungle.warren.ui.AdView
    public void setVisibility(boolean isVisible) {
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
        StringBuilder description = new StringBuilder();
        switch (what) {
            case 1:
                description.append("MEDIA_ERROR_UNKNOWN");
                break;
            case 100:
                description.append("MEDIA_ERROR_SERVER_DIED");
                break;
            default:
                description.append("UNKNOWN");
                break;
        }
        description.append(":");
        switch (extra) {
            case IabHelper.IABHELPER_INVALID_CONSUMPTION /* -1010 */:
                description.append("MEDIA_ERROR_UNSUPPORTED");
                break;
            case IabHelper.IABHELPER_MISSING_TOKEN /* -1007 */:
                description.append("MEDIA_ERROR_MALFORMED");
                break;
            case IabHelper.IABHELPER_SEND_INTENT_FAILED /* -1004 */:
                description.append("MEDIA_ERROR_IO");
                break;
            case FetchConst.ERROR_SERVER_ERROR /* -110 */:
                description.append("MEDIA_ERROR_TIMED_OUT");
                break;
            case 200:
                description.append("MEDIA_ERROR_NOT_VALID_FOR_PROGRESSIVE_PLAYBACK");
                break;
            default:
                description.append("MEDIA_ERROR_SYSTEM");
                break;
        }
        this.presenter.reportError(description.toString());
        return true;
    }

    @Override // com.vungle.warren.ui.AdView
    public void setOrientation(int orientation) {
        Log.d(TAG, " requested orientation " + orientation);
        if (canRotate()) {
            setRequestedOrientation(orientation);
        }
    }

    protected boolean canRotate() {
        return true;
    }

    @Override // com.vungle.warren.ui.AdView
    public void playVideo(Uri uri, boolean startMuted) {
        this.videoView.setVisibility(0);
        this.videoView.setOnErrorListener(this);
        this.videoView.setVideoURI(uri);
        this.muted = startMuted;
        if (this.muted) {
            this.presenter.reportAction("mute", "true");
        }
        final Bitmap muteBitmap = ViewUtility.getBitmap(ViewUtility.Asset.mute, this);
        final Bitmap unMuteBitmap = ViewUtility.getBitmap(ViewUtility.Asset.unMute, this);
        Bitmap privacyBitmap = ViewUtility.getBitmap(ViewUtility.Asset.privacy, this);
        this.privacyOverlay.setImageBitmap(privacyBitmap);
        this.privacyOverlay.setVisibility(0);
        this.privacyOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.4
            public static void safedk_VungleActivity_startActivity_7e5fd1368991034e8ee75d8c2e375b23(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Lcom/vungle/warren/ui/VungleActivity;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, b.b);
                VungleCameraBridge.activityStartActivity(p0, p1);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent privacyIntent = new Intent("android.intent.action.VIEW", Uri.parse("https://vungle.com/privacy/"));
                safedk_VungleActivity_startActivity_7e5fd1368991034e8ee75d8c2e375b23(VungleActivity.this, privacyIntent);
            }
        });
        this.muteButton.setImageBitmap(this.muted ? muteBitmap : unMuteBitmap);
        final AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.muteButton.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VungleActivity.this.mediaPlayer != null) {
                    if (!VungleActivity.this.muted) {
                        VungleActivity.this.mediaPlayer.setVolume(0.0f, 0.0f);
                        VungleActivity.this.muted = true;
                        VungleActivity.this.presenter.reportAction("mute", "true");
                    } else {
                        int vol = audioManager.getStreamVolume(3);
                        int maxVol = audioManager.getStreamMaxVolume(3);
                        float currentVolume = vol / maxVol;
                        VungleActivity.this.mediaPlayer.setVolume(currentVolume, currentVolume);
                        VungleActivity.this.muted = false;
                        VungleActivity.this.presenter.reportAction("unmute", "false");
                    }
                    VungleActivity.this.muteButton.setImageBitmap(VungleActivity.this.muted ? muteBitmap : unMuteBitmap);
                }
            }
        });
        this.progressBar.setVisibility(0);
        this.progressBar.setMax(this.videoView.getDuration());
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VungleActivity.this.onBackPressed();
            }
        });
    }

    @Override // com.vungle.warren.ui.AdView
    public void showWebsite(String url) {
        Log.d(TAG, "loadJs: " + url);
        VungleNetworkBridge.webviewLoadUrl(this.webView, url);
        this.webView.setVisibility(0);
        if (this.videoView != null) {
            this.videoView.stopPlayback();
            this.handler.removeCallbacks(this.reportProgress);
            this.mediaPlayer = null;
        }
        this.videoView.setVisibility(4);
        this.progressBar.setVisibility(8);
        this.closeButton.setVisibility(8);
        this.muteButton.setVisibility(8);
        this.ctaOverlay.setVisibility(8);
    }

    @Override // com.vungle.warren.ui.AdView
    public String getWebsiteUrl() {
        return this.webView.getUrl();
    }

    @Override // com.vungle.warren.ui.AdView
    public void close() {
        runOnUiThread(new Runnable() { // from class: com.vungle.warren.ui.VungleActivity.7
            @Override // java.lang.Runnable
            public void run() {
                if (VungleActivity.this.videoView != null && VungleActivity.this.videoView.isPlaying()) {
                    VungleActivity.this.presenter.stopViewabilityTracker();
                }
                VungleActivity.this.webView.removeJavascriptInterface(Constants.JAVASCRIPT_INTERFACE_NAME);
                VungleNetworkBridge.webviewLoadUrl(VungleActivity.this.webView, "about:blank");
            }
        });
        finish();
    }

    @Override // com.vungle.warren.ui.AdView
    public void showCloseButton() {
        this.closeButton.setVisibility(0);
    }

    @Override // com.vungle.warren.ui.AdView
    public void showCTAOverlay(boolean clickEnabled, boolean enabled, final int size) {
        if (clickEnabled) {
            this.videoView.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    VungleActivity.this.ctaOverlay.setVisibility(0);
                    VungleActivity.this.ctaOverlay.setImageBitmap(ViewUtility.getBitmap(ViewUtility.Asset.cta, VungleActivity.this));
                    VungleActivity.this.ctaOverlay.setEnabled(true);
                }
            });
        } else {
            this.ctaOverlay.setVisibility(0);
            this.ctaOverlay.setImageBitmap(ViewUtility.getBitmap(enabled ? ViewUtility.Asset.cta : ViewUtility.Asset.ctaDisabled, this));
            this.ctaOverlay.setEnabled(enabled);
        }
        if (size == 100) {
            this.videoView.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    VungleActivity.this.presenter.reportAction("cta", "");
                    VungleActivity.this.presenter.handleAction("download");
                }
            });
        } else {
            final View parent = (View) this.ctaOverlay.getParent();
            ViewTreeObserver vto = this.ctaOverlay.getViewTreeObserver();
            vto.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.vungle.warren.ui.VungleActivity.10
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    VungleActivity.this.ctaOverlay.getViewTreeObserver().removeOnPreDrawListener(this);
                    final int finalHeight = VungleActivity.this.ctaOverlay.getMeasuredHeight();
                    final int finalWidth = VungleActivity.this.ctaOverlay.getMeasuredWidth();
                    parent.post(new Runnable() { // from class: com.vungle.warren.ui.VungleActivity.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Rect rect = new Rect();
                            VungleActivity.this.ctaOverlay.getHitRect(rect);
                            rect.top -= (finalHeight / 2) * size;
                            rect.left -= (finalWidth / 2) * size;
                            rect.bottom += (finalHeight / 2) * size;
                            rect.right += (finalWidth / 2) * size;
                            parent.setTouchDelegate(new TouchDelegate(rect, VungleActivity.this.ctaOverlay));
                        }
                    });
                    return true;
                }
            });
        }
        this.ctaOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VungleActivity.this.presenter.reportAction("cta", "");
                VungleActivity.this.presenter.handleAction("download");
            }
        });
    }

    @Override // com.vungle.warren.ui.AdView
    public void open(String url) {
        Log.v(TAG, "Opening " + url);
        try {
            Intent i = Intent.parseUri(url, 0);
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(i, 268435456);
            safedk_VungleActivity_startActivity_7e5fd1368991034e8ee75d8c2e375b23(this, i);
        } catch (Exception e) {
            Log.e(TAG, "Unable to start activity " + e.getLocalizedMessage());
        }
    }

    @Override // com.vungle.warren.ui.AdView
    public void showDialog(String dialogTitle, String dialogBody, String dialogContinue, String dialogClose, final DialogInterface.OnClickListener responseListener) {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(new ContextThemeWrapper(this, getApplicationInfo().theme));
        if (!TextUtils.isEmpty(dialogTitle)) {
            dialogBuilder.setTitle(dialogTitle);
        }
        if (!TextUtils.isEmpty(dialogBody)) {
            dialogBuilder.setMessage(dialogBody);
        }
        dialogBuilder.setPositiveButton(dialogContinue, new DialogInterface.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.12
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                VungleActivity.this.pendingPause = false;
                VungleActivity.this.dialog.dismiss();
                if (responseListener != null) {
                    responseListener.onClick(dialogInterface, i);
                }
            }
        });
        dialogBuilder.setNegativeButton(dialogClose, new DialogInterface.OnClickListener() { // from class: com.vungle.warren.ui.VungleActivity.13
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                VungleActivity.this.pendingPause = false;
                VungleActivity.this.dialog.dismiss();
                if (responseListener != null) {
                    responseListener.onClick(dialogInterface, i);
                }
            }
        });
        dialogBuilder.setCancelable(false);
        this.dialog = dialogBuilder.create();
        if (this.videoView.isPlaying() && this.mediaPlayer != null) {
            this.videoView.pause();
        } else {
            this.pendingPause = true;
        }
        this.videoView.pause();
        this.videoPosition = this.videoView.getCurrentPosition();
        this.dialog.show();
    }

    private void setupPlayerProgressBar() {
        this.reportProgress = new Runnable() { // from class: com.vungle.warren.ui.VungleActivity.14
            float duration = -2.0f;

            @Override // java.lang.Runnable
            public void run() {
                if (VungleActivity.this.mediaPlayer != null) {
                    try {
                        int position = VungleActivity.this.mediaPlayer.getCurrentPosition();
                        if (this.duration == -2.0f) {
                            this.duration = VungleActivity.this.mediaPlayer.getDuration();
                        }
                        VungleActivity.this.presenter.reportAction("video_viewed", String.format(Locale.ENGLISH, "%d", Integer.valueOf(position)));
                        int percent = (int) ((position / this.duration) * 100.0f);
                        VungleActivity.this.presenter.onProgressUpdate(percent);
                        VungleActivity.this.progressBar.setMax((int) this.duration);
                        VungleActivity.this.progressBar.setProgress(position);
                        VungleActivity.this.handler.postDelayed(this, 1000L);
                    } catch (IllegalStateException e) {
                        Log.v(VungleActivity.TAG, "IllegalStateException while reporting progress indicates activity was killed via SIGKILL.");
                    }
                }
            }
        };
        this.handler.post(this.reportProgress);
    }

    private void setImmersiveMode() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    protected void safedk_VungleActivity_onDestroy_d32b81807eb6197b1b72f0d3637f26be() {
        if (this.presenter != null) {
            this.presenter.stop(isChangingConfigurations(), true);
        }
        this.handler.removeCallbacksAndMessages(null);
        if (this.videoView != null && this.videoView.isPlaying()) {
            try {
                this.videoView.stopPlayback();
            } catch (Throwable t) {
                Log.w(TAG, "error on stopping player " + t);
            }
        }
        super.onDestroy();
    }
}
