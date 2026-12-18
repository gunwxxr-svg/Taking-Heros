package com.unity3d.ads.adunit;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.api.AdUnit;
import com.unity3d.ads.api.VideoPlayer;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.ViewUtilities;
import com.unity3d.ads.video.VideoPlayerView;
import com.unity3d.ads.webplayer.WebPlayer;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AdUnitActivity extends Activity {
    public static final String EXTRA_ACTIVITY_ID = "activityId";
    public static final String EXTRA_KEEP_SCREEN_ON = "keepScreenOn";
    public static final String EXTRA_KEY_EVENT_LIST = "keyEvents";
    public static final String EXTRA_ORIENTATION = "orientation";
    public static final String EXTRA_SYSTEM_UI_VISIBILITY = "systemUiVisibility";
    public static final String EXTRA_VIEWS = "views";
    private int _activityId;
    boolean _keepScreenOn;
    private ArrayList<Integer> _keyEventList;
    protected AdUnitRelativeLayout _layout;
    private int _orientation;
    private int _systemUiVisibility;
    private RelativeLayout _videoContainer;
    private String[] _views;
    private WebPlayer _webPlayer;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdUnitActivity() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitActivity;-><init>()V");
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static ArrayList safedk_Intent_getIntegerArrayListExtra_d9297128b81f86e0cddff518d30a28eb(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntegerArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;");
        return p0 == null ? (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;") : p0.getIntegerArrayListExtra(p1);
    }

    public static String[] safedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;");
        return p0 == null ? (String[]) DexBridge.generateEmptyObject("[Ljava/lang/String;") : p0.getStringArrayExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.unity3d.ads");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AdUnitActivity_onCreate_c8ac36d2ddedbb4ae384aa8b80f5facb(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitActivity;->onDestroy()V");
        safedk_AdUnitActivity_onDestroy_a341afd95aec3adeb7aa7433b1341039();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitActivity;->onDestroy()V");
    }

    private AdUnitActivity(StartTimeStats p1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/adunit/AdUnitActivity;-><init>()V")) {
            this._orientation = -1;
        }
    }

    protected void safedk_AdUnitActivity_onCreate_c8ac36d2ddedbb4ae384aa8b80f5facb(Bundle p0) {
        AdUnitEvent event;
        super.onCreate(p0);
        if (WebViewApp.getCurrentApp() == null) {
            DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onCreate");
            finish();
            return;
        }
        AdUnit.setAdUnitActivity(this);
        createLayout();
        ViewUtilities.removeViewFromParent(this._layout);
        addContentView(this._layout, this._layout.getLayoutParams());
        if (p0 == null) {
            this._views = safedk_Intent_getStringArrayExtra_9817543439f9e58be2bf9cf43f4c5d66(getIntent(), "views");
            this._keyEventList = safedk_Intent_getIntegerArrayListExtra_d9297128b81f86e0cddff518d30a28eb(getIntent(), EXTRA_KEY_EVENT_LIST);
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), "orientation")) {
                this._orientation = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), "orientation", -1);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), EXTRA_SYSTEM_UI_VISIBILITY)) {
                this._systemUiVisibility = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), EXTRA_SYSTEM_UI_VISIBILITY, 0);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), EXTRA_ACTIVITY_ID)) {
                this._activityId = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), EXTRA_ACTIVITY_ID, -1);
            }
            event = AdUnitEvent.ON_CREATE;
        } else {
            this._views = p0.getStringArray("views");
            this._orientation = p0.getInt("orientation", -1);
            this._systemUiVisibility = p0.getInt(EXTRA_SYSTEM_UI_VISIBILITY, 0);
            this._keyEventList = p0.getIntegerArrayList(EXTRA_KEY_EVENT_LIST);
            this._keepScreenOn = p0.getBoolean(EXTRA_KEEP_SCREEN_ON);
            this._activityId = p0.getInt(EXTRA_ACTIVITY_ID, -1);
            setKeepScreenOn(this._keepScreenOn);
            event = AdUnitEvent.ON_RESTORE;
        }
        setOrientation(this._orientation);
        setSystemUiVisibility(this._systemUiVisibility);
        if (this._views != null) {
            if (Arrays.asList(this._views).contains("videoplayer")) {
                createVideoPlayer();
            }
            if (Arrays.asList(this._views).contains("webplayer")) {
                createWebPlayer();
            }
        }
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, event, Integer.valueOf(this._activityId));
    }

    public AdUnitRelativeLayout getLayout() {
        return this._layout;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (WebViewApp.getCurrentApp() == null) {
            if (!isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onStart");
                finish();
                return;
            }
            return;
        }
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_START, Integer.valueOf(this._activityId));
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        if (WebViewApp.getCurrentApp() == null) {
            if (!isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onStop");
                finish();
                return;
            }
            return;
        }
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_STOP, Integer.valueOf(this._activityId));
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (WebViewApp.getCurrentApp() == null) {
            if (!isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onResume");
                finish();
                return;
            }
            return;
        }
        setViews(this._views);
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_RESUME, Integer.valueOf(this._activityId));
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (WebViewApp.getCurrentApp() == null) {
            if (!isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onPause");
                finish();
                return;
            }
            return;
        }
        if (isFinishing()) {
            ViewUtilities.removeViewFromParent(WebViewApp.getCurrentApp().getWebView());
        }
        destroyVideoPlayer();
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_PAUSE, Boolean.valueOf(isFinishing()), Integer.valueOf(this._activityId));
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("orientation", this._orientation);
        outState.putInt(EXTRA_SYSTEM_UI_VISIBILITY, this._systemUiVisibility);
        outState.putIntegerArrayList(EXTRA_KEY_EVENT_LIST, this._keyEventList);
        outState.putBoolean(EXTRA_KEEP_SCREEN_ON, this._keepScreenOn);
        outState.putStringArray("views", this._views);
        outState.putInt(EXTRA_ACTIVITY_ID, this._activityId);
    }

    protected void safedk_AdUnitActivity_onDestroy_a341afd95aec3adeb7aa7433b1341039() {
        super.onDestroy();
        if (WebViewApp.getCurrentApp() == null) {
            if (!isFinishing()) {
                DeviceLog.error("Unity Ads web app is null, closing Unity Ads activity from onDestroy");
                finish();
                return;
            }
            return;
        }
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_DESTROY, Boolean.valueOf(isFinishing()), Integer.valueOf(this._activityId));
        if (AdUnit.getCurrentAdUnitActivityId() == this._activityId) {
            AdUnit.setAdUnitActivity(null);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (this._keyEventList == null || !this._keyEventList.contains(Integer.valueOf(keyCode))) {
            return false;
        }
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.KEY_DOWN, Integer.valueOf(keyCode), Long.valueOf(event.getEventTime()), Long.valueOf(event.getDownTime()), Integer.valueOf(event.getRepeatCount()), Integer.valueOf(this._activityId));
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_FOCUS_GAINED, Integer.valueOf(this._activityId));
        } else {
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.ADUNIT, AdUnitEvent.ON_FOCUS_LOST, Integer.valueOf(this._activityId));
        }
        super.onWindowFocusChanged(hasFocus);
    }

    public WebPlayer getWebPlayer() {
        return this._webPlayer;
    }

    public void setViewFrame(String view, int x, int y, int width, int height) {
        View targetView = null;
        if (view.equals("adunit")) {
            FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(width, height);
            params.setMargins(x, y, 0, 0);
            this._layout.setLayoutParams(params);
        } else if (view.equals("videoplayer")) {
            targetView = this._videoContainer;
        } else if (view.equals(Constants.ParametersKeys.WEB_VIEW)) {
            targetView = WebViewApp.getCurrentApp().getWebView();
        } else if (view.equals("webplayer")) {
            targetView = this._webPlayer;
        }
        if (targetView != null) {
            RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(width, height);
            params2.setMargins(x, y, 0, 0);
            targetView.setLayoutParams(params2);
        }
    }

    public Map<String, Integer> getViewFrame(String view) {
        View targetView = null;
        if (view.equals("adunit")) {
            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) this._layout.getLayoutParams();
            HashMap<String, Integer> map = new HashMap<>();
            map.put("x", Integer.valueOf(params.leftMargin));
            map.put("y", Integer.valueOf(params.topMargin));
            map.put("width", Integer.valueOf(this._layout.getWidth()));
            map.put("height", Integer.valueOf(this._layout.getHeight()));
            return map;
        }
        if (view.equals("videoplayer")) {
            targetView = this._videoContainer;
        } else if (view.equals(Constants.ParametersKeys.WEB_VIEW)) {
            targetView = WebViewApp.getCurrentApp().getWebView();
        }
        if (targetView != null) {
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) targetView.getLayoutParams();
            HashMap<String, Integer> map2 = new HashMap<>();
            map2.put("x", Integer.valueOf(params2.leftMargin));
            map2.put("y", Integer.valueOf(params2.topMargin));
            map2.put("width", Integer.valueOf(targetView.getWidth()));
            map2.put("height", Integer.valueOf(targetView.getHeight()));
            return map2;
        }
        return null;
    }

    public void setViews(String[] views) {
        String[] actualViews;
        if (views == null) {
            actualViews = new String[0];
        } else {
            actualViews = views;
        }
        Collection<?> newViews = new ArrayList<>(Arrays.asList(actualViews));
        if (this._views == null) {
            this._views = new String[0];
        }
        ArrayList<String> removedViews = new ArrayList<>(Arrays.asList(this._views));
        removedViews.removeAll(newViews);
        Iterator<String> it = removedViews.iterator();
        while (it.hasNext()) {
            switch (it.next()) {
                case "videoplayer":
                    destroyVideoPlayer();
                    break;
                case "webview":
                    ViewUtilities.removeViewFromParent(WebViewApp.getCurrentApp().getWebView());
                    break;
                case "webplayer":
                    destroyWebPlayer();
                    break;
            }
        }
        this._views = actualViews;
        for (String view : actualViews) {
            if (view != null) {
                if (view.equals("videoplayer")) {
                    createVideoPlayer();
                    handleViewPlacement(this._videoContainer);
                } else if (view.equals(Constants.ParametersKeys.WEB_VIEW)) {
                    if (WebViewApp.getCurrentApp() != null) {
                        handleViewPlacement(WebViewApp.getCurrentApp().getWebView());
                    } else {
                        DeviceLog.error("WebApp IS NULL!");
                        throw new NullPointerException();
                    }
                } else if (view.equals("webplayer")) {
                    createWebPlayer();
                    handleViewPlacement(this._webPlayer);
                }
            }
        }
    }

    private void handleViewPlacement(View view) {
        if (view.getParent() != null && view.getParent().equals(this._layout)) {
            this._layout.bringChildToFront(view);
            return;
        }
        ViewUtilities.removeViewFromParent(view);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(13);
        params.setMargins(0, 0, 0, 0);
        view.setPadding(0, 0, 0, 0);
        AdUnitRelativeLayout adUnitRelativeLayout = this._layout;
        if (view != null) {
            adUnitRelativeLayout.addView(view, params);
        }
    }

    public String[] getViews() {
        return this._views;
    }

    public void setOrientation(int orientation) {
        this._orientation = orientation;
        setRequestedOrientation(orientation);
    }

    public boolean setKeepScreenOn(boolean keepScreenOn) {
        this._keepScreenOn = keepScreenOn;
        if (getWindow() == null) {
            return false;
        }
        if (keepScreenOn) {
            getWindow().addFlags(128);
        } else {
            getWindow().clearFlags(128);
        }
        return true;
    }

    public boolean setSystemUiVisibility(int flags) {
        this._systemUiVisibility = flags;
        if (Build.VERSION.SDK_INT < 11) {
            return false;
        }
        try {
            getWindow().getDecorView().setSystemUiVisibility(flags);
            return true;
        } catch (Exception e) {
            DeviceLog.exception("Error while setting SystemUIVisibility", e);
            return false;
        }
    }

    public void setKeyEventList(ArrayList<Integer> keyevents) {
        this._keyEventList = keyevents;
    }

    protected void createLayout() {
        if (this._layout == null) {
            this._layout = new AdUnitRelativeLayout(this);
            this._layout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            ViewUtilities.setBackground(this._layout, new ColorDrawable(-16777216));
        }
    }

    private void createWebPlayer() {
        if (this._webPlayer == null) {
            this._webPlayer = new WebPlayer(this, com.unity3d.ads.api.WebPlayer.getWebSettings(), com.unity3d.ads.api.WebPlayer.getWebPlayerSettings());
            this._webPlayer.setEventSettings(com.unity3d.ads.api.WebPlayer.getWebPlayerEventSettings());
        }
    }

    private void destroyWebPlayer() {
        if (this._webPlayer != null) {
            ViewUtilities.removeViewFromParent(this._webPlayer);
        }
        this._webPlayer = null;
    }

    private void createVideoPlayer() {
        if (this._videoContainer == null) {
            this._videoContainer = new RelativeLayout(this);
        }
        if (VideoPlayer.getVideoPlayerView() == null) {
            VideoPlayer.setVideoPlayerView(new VideoPlayerView(this));
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
            params.addRule(13);
            VideoPlayer.getVideoPlayerView().setLayoutParams(params);
            RelativeLayout relativeLayout = this._videoContainer;
            VideoPlayerView videoPlayerView = VideoPlayer.getVideoPlayerView();
            if (videoPlayerView != null) {
                relativeLayout.addView(videoPlayerView);
            }
        }
    }

    private void destroyVideoPlayer() {
        if (VideoPlayer.getVideoPlayerView() != null) {
            VideoPlayer.getVideoPlayerView().stopVideoProgressTimer();
            VideoPlayer.getVideoPlayerView().stopPlayback();
            ViewUtilities.removeViewFromParent(VideoPlayer.getVideoPlayerView());
        }
        VideoPlayer.setVideoPlayerView(null);
        if (this._videoContainer != null) {
            ViewUtilities.removeViewFromParent(this._videoContainer);
            this._videoContainer = null;
        }
    }
}
