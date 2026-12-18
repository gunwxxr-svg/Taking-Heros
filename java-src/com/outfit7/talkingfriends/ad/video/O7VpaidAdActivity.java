package com.outfit7.talkingfriends.ad.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.outfit7.ads.R;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.clips.S2SClips;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.util.List;
import o7.org.nexage.sourcekit.mraid.Assets;
import o7.org.nexage.sourcekit.vast.model.TRACKING_EVENTS_TYPE;
import o7.org.nexage.sourcekit.vast.model.VASTModel;

/* JADX INFO: loaded from: classes.dex */
public class O7VpaidAdActivity extends Activity implements Comm.O7VideoAdActivityInterface {
    private static final String TAG = Logger.createTag(O7VpaidAdActivity.class);
    private static final long delayBeforeFinishSeconds = 1;
    private boolean adResumed;
    private boolean appResumed;
    private ImageButton backButton;
    private ImageButton closeButton;
    private ImageButton forwardButton;
    private String hash;
    private LinearLayout navigationControlsLayout;
    private ProgressBar pb;
    private O7ProgressBar pbContainer;
    private ImageButton refreshButton;
    private RelativeLayout rootLayout;
    private boolean shouldDelayFinish;
    private int skippableAfterSeconds;
    private RelativeLayout vpaidLayout;
    private WebView wv;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private final C c = new C();

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class O7ProgressBar extends LinearLayout {
        ImageButton closeButton;
        int durationSeconds;
        boolean forceSkipEnabled;
        int h;
        LinearLayout progressBar;
        FrameLayout progressBarFrame;
        boolean stopped;
        int w;

        O7ProgressBar(int w, final int h) {
            super(O7VpaidAdActivity.this);
            this.w = w;
            this.h = h;
            RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(w, h);
            params.addRule(12);
            setLayoutParams(params);
            setBackgroundColor(-16777216);
            setOrientation(0);
            this.progressBarFrame = new FrameLayout(O7VpaidAdActivity.this);
            this.progressBarFrame.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int pbPadding = (int) (3.0f * displayMetrics.density);
            this.progressBarFrame.setPadding(pbPadding, pbPadding, pbPadding, pbPadding);
            this.progressBarFrame.setBackgroundColor(-13619152);
            this.progressBar = new LinearLayout(O7VpaidAdActivity.this);
            this.progressBar.setBackgroundColor(-16777216);
            this.closeButton = new ImageButton(O7VpaidAdActivity.this) { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.O7ProgressBar.1
                {
                    final PorterDuffColorFilter pressedColorFilter = new PorterDuffColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
                    setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.O7ProgressBar.1.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View v, MotionEvent event) {
                            if (event.getPointerId(0) != 0) {
                                return true;
                            }
                            int action = event.getAction();
                            int actionCode = action & 255;
                            switch (actionCode) {
                                case 0:
                                    ((ImageView) v).setColorFilter(pressedColorFilter);
                                    return false;
                                case 1:
                                    ((ImageView) v).setColorFilter((ColorFilter) null);
                                    return false;
                                case 2:
                                case 4:
                                default:
                                    return false;
                                case 3:
                                case 5:
                                    ((ImageView) v).setColorFilter((ColorFilter) null);
                                    return false;
                            }
                        }
                    });
                    LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(h, h);
                    Drawable d = getResources().getDrawable(R.drawable.vpaid_close);
                    setImageDrawable(d);
                    setLayoutParams(params2);
                    setScaleType(ImageView.ScaleType.FIT_XY);
                    setBackgroundColor(0);
                    setVisibility(0);
                    setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.O7ProgressBar.1.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                            O7VpaidAdActivity.this.close();
                        }
                    });
                    setId(hashCode());
                    setPadding(0, 0, 0, 0);
                }
            };
            FrameLayout.LayoutParams params2 = new FrameLayout.LayoutParams(w - h, h);
            params2.gravity = 17;
            this.progressBar.setLayoutParams(params2);
            int pbPadding2 = pbPadding * 2;
            this.progressBar.setPadding(pbPadding2, pbPadding2, pbPadding2, pbPadding2);
            FrameLayout frameLayout = this.progressBarFrame;
            LinearLayout linearLayout = this.progressBar;
            if (linearLayout != null) {
                frameLayout.addView(linearLayout);
            }
            View view = this.progressBarFrame;
            if (view != null) {
                addView(view);
            }
            View view2 = this.closeButton;
            if (view2 != null) {
                addView(view2);
            }
            this.closeButton.setVisibility(4);
            this.progressBarFrame.setVisibility(4);
        }

        void setupProgressBarMaybe(float durationSeconds) {
            int duration = (int) (0.5f + durationSeconds);
            if (this.durationSeconds != duration) {
                this.durationSeconds = duration;
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                int pbItemMargin = (int) (displayMetrics.density * 1.0f);
                if (this.progressBarFrame.getVisibility() == 4) {
                    this.progressBarFrame.setVisibility(0);
                }
                Logger.debug("==1234==", "setupProgressBarMaybe = %s", (Object) Integer.valueOf(duration));
                this.progressBar.removeAllViews();
                for (int i = duration; i > 0; i--) {
                    FrameLayout fl = new FrameLayout(O7VpaidAdActivity.this);
                    fl.setBackgroundColor(-9539986);
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -1);
                    params.setMargins(pbItemMargin, 0, pbItemMargin, 0);
                    params.weight = 1.0f;
                    fl.setLayoutParams(params);
                    LinearLayout linearLayout = this.progressBar;
                    if (fl != null) {
                        linearLayout.addView(fl);
                    }
                }
            }
        }

        void selectHilightedElts(float remaining) {
            for (int i = 0; i < this.durationSeconds; i++) {
                View v = this.progressBar.getChildAt(i);
                if (1.0f - (i / this.durationSeconds) > remaining) {
                    v.setBackgroundColor(-16777216);
                } else {
                    v.setBackgroundColor(-9539986);
                }
            }
        }

        void tick(final float durationSeconds, final float remainingTimeSeconds, final boolean isSkippable) {
            if (!this.stopped) {
                post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.O7ProgressBar.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (durationSeconds > 0.0f) {
                            O7ProgressBar.this.setupProgressBarMaybe(durationSeconds);
                        }
                        Logger.debug("==1234==", "tick, durationSeconds      =  %s", (Object) Float.valueOf(durationSeconds));
                        Logger.debug("==1234==", "      remainingTimeSeconds =  %s", (Object) Float.valueOf(remainingTimeSeconds));
                        Logger.debug("==1234==", "      isSkippable          =  %s", (Object) Boolean.valueOf(isSkippable));
                        float remaining = remainingTimeSeconds / durationSeconds;
                        if (remaining < 0.0f) {
                            remaining = 0.0f;
                        }
                        O7ProgressBar.this.selectHilightedElts(remaining);
                        if (remaining == 0.0f) {
                            O7ProgressBar.this.progressBarFrame.setVisibility(4);
                        } else if (remaining > 0.0f && O7ProgressBar.this.progressBarFrame.getVisibility() == 4) {
                            O7ProgressBar.this.progressBarFrame.setVisibility(0);
                        }
                        boolean canSkip = isSkippable;
                        if (O7VpaidAdActivity.this.skippableAfterSeconds > 0 && durationSeconds - remainingTimeSeconds > O7VpaidAdActivity.this.skippableAfterSeconds) {
                            canSkip = true;
                        }
                        if (!canSkip && !O7ProgressBar.this.forceSkipEnabled) {
                            O7ProgressBar.this.disableCloseBtn();
                        } else {
                            O7ProgressBar.this.enableCloseBtn();
                        }
                    }
                });
            }
        }

        void enableCloseBtn() {
            post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.O7ProgressBar.3
                @Override // java.lang.Runnable
                public void run() {
                    if (O7ProgressBar.this.closeButton.getVisibility() != 0) {
                        O7ProgressBar.this.closeButton.setVisibility(0);
                    }
                }
            });
        }

        void disableCloseBtn() {
            post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.O7ProgressBar.4
                @Override // java.lang.Runnable
                public void run() {
                    if (O7ProgressBar.this.closeButton.getVisibility() == 0) {
                        O7ProgressBar.this.closeButton.setVisibility(4);
                    }
                }
            });
        }

        void stop() {
            tick(-1.0f, 0.0f, true);
            this.stopped = true;
            enableCloseBtn();
        }

        boolean canClose() {
            return this.closeButton.getVisibility() == 0;
        }

        void forceSkipEnabled() {
            this.forceSkipEnabled = true;
            enableCloseBtn();
        }

        void forceSkipDisabled() {
            this.forceSkipEnabled = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableBusyIndicator() {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.1
            @Override // java.lang.Runnable
            public void run() {
                O7VpaidAdActivity.this.pb = new ProgressBar(O7VpaidAdActivity.this);
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
                params.addRule(13);
                O7VpaidAdActivity.this.pb.setLayoutParams(params);
                RelativeLayout relativeLayout = O7VpaidAdActivity.this.vpaidLayout;
                ProgressBar progressBar = O7VpaidAdActivity.this.pb;
                if (progressBar != null) {
                    relativeLayout.addView(progressBar);
                }
            }
        });
    }

    private void disableBusyIndicator() {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.2
            @Override // java.lang.Runnable
            public void run() {
                if (O7VpaidAdActivity.this.pb != null) {
                    O7VpaidAdActivity.this.vpaidLayout.removeView(O7VpaidAdActivity.this.pb);
                }
            }
        });
    }

    private static class C {
        String adParams;
        String mediaFile;
        float r;

        private C() {
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Logger.debug("==1610==", "onCreate = %s", (Object) savedInstanceState);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().addFlags(128);
        this.hash = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "adInstance");
        Logger.debug("==1610==", "hash = %s", (Object) this.hash);
        Comm.registerTarget(this.hash, this);
        if (Build.VERSION.SDK_INT < 19) {
            wontPlay();
            finish();
            return;
        }
        this.wv = setup();
        Comm.submitCall(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.3
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                O7VpaidAdActivity.this.c.adParams = ((S2SClips.LocalCommIF) comm).getAdParams();
                O7VpaidAdActivity.this.c.mediaFile = ((S2SClips.LocalCommIF) comm).getMediaFile();
                O7VpaidAdActivity.this.c.r = ((S2SClips.LocalCommIF) comm).getRatio();
                O7VpaidAdActivity.this.skippableAfterSeconds = ((S2SClips.LocalCommIF) comm).getSkippableAfterSeconds();
            }
        });
        setRequestedOrientation((this.c.r <= 0.1f || this.c.r >= 1.0f) ? 6 : 7);
        final LinearLayout linearRootLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        linearRootLayout.setLayoutParams(params);
        linearRootLayout.setOrientation(1);
        this.rootLayout = new RelativeLayout(this);
        RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-1, -1);
        this.rootLayout.setLayoutParams(params2);
        this.vpaidLayout = new RelativeLayout(this) { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.4
            {
                setBackgroundColor(-16777216);
            }

            @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int l, int t, int r, int b) {
                super.onLayout(changed, l, t, r, b);
                if (changed && O7VpaidAdActivity.this.wv.getParent() == null) {
                    post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                            int pbHeight = (int) (20.0f * displayMetrics.density);
                            int surfaceWidth = getWidth();
                            int surfaceHeight = getHeight() - pbHeight;
                            float surfaceAspect = (1.0f * surfaceWidth) / surfaceHeight;
                            if (O7VpaidAdActivity.this.c.r <= 0.1f) {
                                O7VpaidAdActivity.this.c.r = surfaceAspect;
                            }
                            Logger.debug("==1250==", "r             = %s", (Object) Float.valueOf(O7VpaidAdActivity.this.c.r));
                            Logger.debug("==1250==", "surfaceAspect = %s", (Object) Float.valueOf(surfaceAspect));
                            int hPad = 0;
                            int vPad = 0;
                            if (O7VpaidAdActivity.this.c.r > surfaceAspect) {
                                vPad = (int) ((surfaceHeight - (surfaceWidth / O7VpaidAdActivity.this.c.r)) / 2.0f);
                            } else {
                                hPad = (int) ((surfaceWidth - (surfaceHeight * O7VpaidAdActivity.this.c.r)) / 2.0f);
                            }
                            int newSurfaceWidth = surfaceWidth - (hPad * 2);
                            int newSurfaceHeight = surfaceHeight - (vPad * 2);
                            int hPad2 = hPad + ((int) ((newSurfaceWidth * 0.0f) / 2.0f));
                            int vPad2 = vPad + ((int) ((newSurfaceHeight * 0.0f) / 2.0f));
                            setPadding(hPad2, vPad2, hPad2, vPad2);
                            LinearLayout.LayoutParams params3 = new LinearLayout.LayoutParams(-1, -1, 1.0f);
                            O7VpaidAdActivity.this.wv.setLayoutParams(params3);
                            LinearLayout linearLayout = linearRootLayout;
                            WebView webView = O7VpaidAdActivity.this.wv;
                            if (webView != null) {
                                linearLayout.addView(webView);
                            }
                            O7VpaidAdActivity.this.wv.setVisibility(0);
                            O7VpaidAdActivity.this.navigationControlsLayout = O7VpaidAdActivity.this.setNavigationControls();
                            O7VpaidAdActivity.this.setButtonListeners();
                            LinearLayout linearLayout2 = linearRootLayout;
                            LinearLayout linearLayout3 = O7VpaidAdActivity.this.navigationControlsLayout;
                            if (linearLayout3 != null) {
                                linearLayout2.addView(linearLayout3);
                            }
                            O7VpaidAdActivity.this.navigationControlsLayout.setVisibility(8);
                            O7VpaidAdActivity.this.pbContainer = O7VpaidAdActivity.this.new O7ProgressBar(surfaceWidth - (hPad2 * 2), pbHeight);
                            LinearLayout linearLayout4 = linearRootLayout;
                            O7ProgressBar o7ProgressBar = O7VpaidAdActivity.this.pbContainer;
                            if (o7ProgressBar != null) {
                                linearLayout4.addView(o7ProgressBar);
                            }
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            LinearLayout linearLayout5 = linearRootLayout;
                            if (linearLayout5 != null) {
                                anonymousClass4.addView(linearLayout5);
                            }
                            O7VpaidAdActivity.this.setFingerprintBarcode(O7VpaidAdActivity.this.rootLayout);
                            O7VpaidAdActivity.this.enableBusyIndicator();
                        }
                    });
                }
            }
        };
        RelativeLayout.LayoutParams params3 = new RelativeLayout.LayoutParams(-1, -1);
        this.vpaidLayout.setLayoutParams(params3);
        RelativeLayout relativeLayout = this.rootLayout;
        RelativeLayout relativeLayout2 = this.vpaidLayout;
        if (relativeLayout2 != null) {
            relativeLayout.addView(relativeLayout2);
        }
        setFingerprintBarcode(this.rootLayout);
        setContentView(this.rootLayout);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Logger.debug("==1610==", "onDestroy");
        Logger.debug("==1610==", "hash = %s", (Object) this.hash);
        if (this.hash != null) {
            Comm.execJS(this.hash, "finish();");
            if (this.wv != null) {
                this.wv.destroy();
            }
            this.wv = null;
            Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.5
                @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
                public void run(Comm.CommIF comm) {
                    ((S2SClips.LocalCommIF) comm).runDelayedClosingRoutine();
                }
            });
        }
    }

    private void pauseOrResumeAdMaybe() {
        boolean hasFocus = hasWindowFocus();
        if (this.adResumed) {
            if (!hasFocus || !this.appResumed) {
                evalJS("o7Ad.onPause();");
                this.adResumed = false;
                return;
            }
            return;
        }
        if (hasFocus && this.appResumed) {
            evalJS("o7Ad.onResume();");
            this.adResumed = true;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.appResumed = true;
        pauseOrResumeAdMaybe();
        if (this.wv != null) {
            this.wv.onResume();
        }
        Util.enableImmersiveMode(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.appResumed = false;
        pauseOrResumeAdMaybe();
        if (this.wv != null) {
            this.wv.onPause();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        pauseOrResumeAdMaybe();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        WebBackForwardList bfList;
        if (this.wv != null && (bfList = this.wv.copyBackForwardList()) != null && bfList.getCurrentIndex() > 1 && this.wv.canGoBack()) {
            this.wv.goBack();
        } else if (this.pbContainer.canClose()) {
            super.onBackPressed();
        }
    }

    private WebView setup() {
        WebView wv = new WebView(getApplicationContext()) { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.6
            private boolean contentLoaded;
            private int oh;
            private int ow;

            {
                setBackgroundColor(-16777216);
            }

            @Override // android.widget.AbsoluteLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int l, int t, int r, int b) {
                super.onLayout(changed, l, t, r, b);
                Logger.debug("==800==", "l = %s", (Object) Integer.valueOf(l));
                Logger.debug("==800==", "r = %s", (Object) Integer.valueOf(r));
                Logger.debug("==800==", "t = %s", (Object) Integer.valueOf(t));
                Logger.debug("==800==", "b = %s", (Object) Integer.valueOf(b));
                Logger.debug("==800==", "c = %s", (Object) Boolean.valueOf(changed));
                if (changed) {
                    int w = r - l;
                    int h = b - t;
                    if (this.contentLoaded) {
                        return;
                    }
                    if (w != this.ow || h != this.oh) {
                        this.ow = w;
                        this.oh = h;
                        this.contentLoaded = true;
                        loadContent();
                    }
                }
            }

            private void loadContent() {
                try {
                    final String content = String.format(Util.loadRawResourceToString(R.raw.vpaidplayerhtml, O7VpaidAdActivity.this), O7VpaidAdActivity.this.c.mediaFile, O7VpaidAdActivity.this.c.adParams);
                    Logger.debug("==800==", "adParams = %s", (Object) O7VpaidAdActivity.this.c.adParams);
                    Logger.debug("==800==", "mediaFile = %s", (Object) O7VpaidAdActivity.this.c.mediaFile);
                    Logger.debug("==800==", "content = %s", (Object) content);
                    Logger.debug("==800==", "w = %s", (Object) Integer.valueOf(this.ow));
                    Logger.debug("==800==", "h = %s", (Object) Integer.valueOf(this.oh));
                    O7VpaidAdActivity.this.mainHandler.postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            loadDataWithBaseURL(null, content, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                            Logger.debug("==1234==", "loadDataWithBaseURL");
                        }
                    }, 0L);
                } catch (IOException e) {
                    Logger.debug("==800==", "", (Throwable) e);
                    O7VpaidAdActivity.this.finish();
                }
            }
        };
        wv.setScrollContainer(false);
        wv.setVerticalScrollBarEnabled(false);
        wv.setHorizontalScrollBarEnabled(false);
        wv.setScrollBarStyle(33554432);
        wv.setFocusableInTouchMode(false);
        wv.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                    case 1:
                        if (!v.hasFocus()) {
                            v.requestFocus();
                        }
                        break;
                }
                return false;
            }
        });
        wv.getSettings().setJavaScriptEnabled(true);
        wv.getSettings().setMediaPlaybackRequiresUserGesture(false);
        wv.setWebChromeClient(new MRAIDWebChromeClient());
        wv.setWebViewClient(new MRAIDWebViewClient());
        wv.addJavascriptInterface(this, "o7s2s");
        return wv;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class MRAIDWebChromeClient extends WebChromeClient {
        private MRAIDWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage cm) {
            if (cm == null || cm.message() == null) {
                return false;
            }
            Logger.debug(O7VpaidAdActivity.TAG, "JS console", (Object) (cm.message() + (cm.sourceId() == null ? "" : " at " + cm.sourceId()) + ":" + cm.lineNumber()));
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
            Logger.debug(O7VpaidAdActivity.TAG, "JS confirm", (Object) message);
            return handlePopups(result);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
            Logger.debug(O7VpaidAdActivity.TAG, "JS prompt", (Object) message);
            return handlePopups(result);
        }

        private boolean handlePopups(JsResult result) {
            result.cancel();
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class MRAIDWebViewClient extends WebViewClient {
        private MRAIDWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bmp) {
            Logger.debug("==800==", "onPageStarted = %s", (Object) url);
            super.onPageStarted(view, url, bmp);
            Drawable forwardDrawable = Assets.getDrawableFromBase64(O7VpaidAdActivity.this.getResources(), Assets.unrightarrow);
            O7VpaidAdActivity.this.forwardButton.setImageDrawable(forwardDrawable);
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "onPageStarted currentIndex = %s", (Object) Integer.valueOf(view.copyBackForwardList().getCurrentIndex()));
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Drawable backDrawable;
            Drawable forwardDrawable;
            Logger.debug("==800==", "onPageFinished = %s", (Object) url);
            super.onPageFinished(view, url);
            WebBackForwardList bfList = view.copyBackForwardList();
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "onPageFinished currentIndex = %s", (Object) Integer.valueOf(bfList.getCurrentIndex()));
            }
            if (bfList != null && bfList.getCurrentIndex() > 1 && view.canGoBack()) {
                backDrawable = Assets.getDrawableFromBase64(O7VpaidAdActivity.this.getResources(), Assets.leftarrow);
            } else {
                backDrawable = Assets.getDrawableFromBase64(O7VpaidAdActivity.this.getResources(), Assets.unleftarrow);
            }
            O7VpaidAdActivity.this.backButton.setImageDrawable(backDrawable);
            if (!view.canGoForward()) {
                forwardDrawable = Assets.getDrawableFromBase64(O7VpaidAdActivity.this.getResources(), Assets.unrightarrow);
            } else {
                forwardDrawable = Assets.getDrawableFromBase64(O7VpaidAdActivity.this.getResources(), Assets.rightarrow);
            }
            O7VpaidAdActivity.this.forwardButton.setImageDrawable(forwardDrawable);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            Logger.debug("==800==", "onReceivedError = %s", (Object) description);
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Logger.debug("==800==", "shouldOverrideUrlLoading = %s", (Object) url);
            return false;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            Logger.debug("==800==", "onLoadResource = %s", (Object) url);
        }
    }

    private void evalJS(final String js) {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.8
            @Override // java.lang.Runnable
            public void run() {
                if (O7VpaidAdActivity.this.wv != null) {
                    Logger.debug("==800==", "evalJS = %s", (Object) js);
                    try {
                        O7VpaidAdActivity.this.wv.loadUrl("javascript:" + js);
                    } catch (Throwable th) {
                    }
                }
            }
        });
    }

    @JavascriptInterface
    public void skip() {
        Comm.execJS(this.hash, "skip();");
        Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.9
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                Logger.debug("==1234==", "skip");
            }
        });
    }

    @JavascriptInterface
    public void closeAd() {
        close();
    }

    @JavascriptInterface
    public void impression() {
        Comm.execJS(this.hash, "impression();");
        Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.10
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                Logger.debug("==1234==", "impression");
                try {
                    VASTModel vastModel = comm.getVastPlayer().getVastModel();
                    List<String> urls = vastModel.getImpressions();
                    O7VideoAdActivity.fireUrls(urls);
                } catch (Exception e) {
                    Logger.debug("==1234==", "", (Throwable) e);
                }
            }
        });
    }

    @JavascriptInterface
    public void fireTrackingEvent(final String event) {
        Comm.execJS(this.hash, event + "();");
        Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.11
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                Logger.debug("==1234==", event);
                try {
                    VASTModel vastModel = comm.getVastPlayer().getVastModel();
                    List<String> urls = vastModel.getTrackingUrls().get(TRACKING_EVENTS_TYPE.valueOf(event));
                    O7VideoAdActivity.fireUrls(urls);
                } catch (Exception e) {
                    Logger.debug("==1234==", "", (Throwable) e);
                }
            }
        });
    }

    @JavascriptInterface
    public void clickTracking() {
        Comm.execJS(this.hash, "click();");
        Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.12
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                Logger.debug("==1234==", "clickTracking");
                try {
                    VASTModel vastModel = comm.getVastPlayer().getVastModel();
                    List<String> urls = vastModel.getVideoClicks().getClickTracking();
                    O7VideoAdActivity.fireUrls(urls);
                } catch (Exception e) {
                    Logger.debug("==1234==", "", (Throwable) e);
                }
            }
        });
    }

    @JavascriptInterface
    public void vpaidHandleClick() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.13
            @Override // java.lang.Runnable
            public void run() {
                O7VpaidAdActivity.this.pbContainer.setVisibility(8);
                O7VpaidAdActivity.this.pbContainer.stopped = true;
                O7VpaidAdActivity.this.navigationControlsLayout.setVisibility(0);
            }
        });
    }

    @JavascriptInterface
    public void error() {
        Comm.execJS(this.hash, "error();");
        Comm.submitCallAsync(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.14
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                Logger.debug("==1234==", "error");
                try {
                    VASTModel vastModel = comm.getVastPlayer().getVastModel();
                    List<String> urls = vastModel.getErrorUrl();
                    O7VideoAdActivity.fireUrls(urls);
                } catch (Exception e) {
                    Logger.debug("==1234==", "", (Throwable) e);
                }
            }
        });
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.15
            @Override // java.lang.Runnable
            public void run() {
                O7VpaidAdActivity.this.finish();
            }
        });
    }

    @JavascriptInterface
    public void handleClick(final String url) {
        Logger.debug("==1234==", "handleClick = %s", (Object) url);
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.16
            public static void safedk_O7VpaidAdActivity_startActivity_50159be69d15f11f1c10771270dc1d85(O7VpaidAdActivity p0, Intent p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/video/O7VpaidAdActivity;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Uri uri = Uri.parse(url);
                    Intent intent = new Intent("android.intent.action.VIEW", uri);
                    ResolveInfo resolvable = O7VpaidAdActivity.this.getPackageManager().resolveActivity(intent, 32);
                    if (resolvable != null) {
                        safedk_O7VpaidAdActivity_startActivity_50159be69d15f11f1c10771270dc1d85(O7VpaidAdActivity.this, intent);
                        O7VpaidAdActivity.this.finish();
                    }
                } catch (Exception e) {
                }
            }
        });
    }

    @JavascriptInterface
    public void tick(float durationSeconds, float remainingTimeSeconds, boolean isSkippable) {
        this.pbContainer.tick(durationSeconds, remainingTimeSeconds, isSkippable);
    }

    @JavascriptInterface
    public void stopped() {
        Logger.debug("==1234==", "stopped");
        Comm.execJS(this.hash, "stopped();");
        this.pbContainer.stop();
        finish();
    }

    @JavascriptInterface
    public boolean canPlay() {
        Logger.debug("==1234==", "canPlay");
        return this.adResumed;
    }

    @JavascriptInterface
    public void execJS(String js) {
        Logger.debug("==1234==", "execJS = %s", (Object) js);
        Comm.execJS(this.hash, js);
    }

    @JavascriptInterface
    public void enableCloseBtn() {
        Logger.debug("==1234==", "enableCloseBtn");
        this.pbContainer.forceSkipEnabled();
    }

    @JavascriptInterface
    public void disableCloseBtn() {
        Logger.debug("==1234==", "disableCloseBtn");
        this.pbContainer.forceSkipDisabled();
    }

    @JavascriptInterface
    public void disableProgressBar() {
        Logger.debug("==1234==", "disableProgressBar");
        this.pbContainer.stop();
    }

    @JavascriptInterface
    public void wontPlay() {
        Logger.debug("==1234==", "wontPlay");
        this.shouldDelayFinish = true;
        Comm.submitCall(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.17
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                ((S2SClips.LocalCommIF) comm).wontPlay();
            }
        });
    }

    @JavascriptInterface
    public void adStarted() {
        Logger.debug("==1234==", "adStarted");
        disableBusyIndicator();
        Comm.submitCall(this.hash, new Comm.CommRunnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.18
            @Override // com.outfit7.talkingfriends.ad.video.Comm.CommRunnable
            public void run(Comm.CommIF comm) {
                ((S2SClips.LocalCommIF) comm).adStarted();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFingerprintBarcode(RelativeLayout relativeLayout) {
        LinearLayout barCode;
        int fingerPrint = Comm.getFingerprint(this.hash);
        Logger.debug("==fingerprint==", "VPAIDfingerPrint = %s", (Object) Integer.valueOf(fingerPrint));
        if (fingerPrint != 0) {
            RelativeLayout barCodeContainer = new RelativeLayout(this);
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, 2);
            lp.addRule(10);
            barCodeContainer.setLayoutParams(lp);
            barCodeContainer.setBackgroundColor(-16777216);
            boolean useExtendedBarcode = Comm.getUseExtendedBarcode(this.hash);
            Logger.debug("==800==", "O7VpaidADActivity useExtendedBarcode = %s", (Object) Boolean.valueOf(useExtendedBarcode));
            if (useExtendedBarcode) {
                barCode = AdBarcodePainter.setupExtendedBarCode(this, fingerPrint, Comm.isRewarded(this.hash) ? 5 : 4, Comm.getPayload(this.hash), Comm.getTimestamp(this.hash));
                if (barCode != null) {
                }
                relativeLayout.addView(barCodeContainer);
            }
            barCode = AdBarcodePainter.setupShortBarCode(this, fingerPrint);
            barCodeContainer.addView(barCode);
            if (barCodeContainer == null) {
                return;
            }
            relativeLayout.addView(barCodeContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LinearLayout setNavigationControls() {
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int screenWidth = metrics.widthPixels;
        int screenHeight = metrics.heightPixels;
        LinearLayout buttonLayout = new LinearLayout(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        buttonLayout.setLayoutParams(params);
        buttonLayout.setOrientation(0);
        Drawable backgroundDrawable = Assets.getDrawableFromBase64(getResources(), Assets.bkgrnd);
        buttonLayout.setBackgroundDrawable(backgroundDrawable);
        if (getResources().getConfiguration().orientation != 1) {
            screenWidth = screenHeight;
        }
        int buttonWidth = screenWidth >>> 2;
        int buttonHeight = Math.min(buttonWidth >>> 1, screenHeight / 10);
        int padding = buttonHeight >>> 3;
        this.backButton = createButton(buttonWidth, buttonHeight, padding, Assets.unleftarrow);
        this.forwardButton = createButton(buttonWidth, buttonHeight, padding, Assets.unrightarrow);
        this.refreshButton = createButton(buttonWidth, buttonHeight, padding, Assets.refresh);
        this.closeButton = createButton(buttonWidth, buttonHeight, padding, Assets.mraidClose);
        ImageButton imageButton = this.backButton;
        if (imageButton != null) {
            buttonLayout.addView(imageButton);
        }
        ImageButton imageButton2 = this.forwardButton;
        if (imageButton2 != null) {
            buttonLayout.addView(imageButton2);
        }
        ImageButton imageButton3 = this.refreshButton;
        if (imageButton3 != null) {
            buttonLayout.addView(imageButton3);
        }
        ImageButton imageButton4 = this.closeButton;
        if (imageButton4 != null) {
            buttonLayout.addView(imageButton4);
        }
        return buttonLayout;
    }

    ImageButton createButton(int width, int height, int padding, String pngSrc) {
        ImageButton button = new ImageButton(this);
        Drawable drawable = Assets.getDrawableFromBase64(getResources(), pngSrc);
        button.setImageDrawable(drawable);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width, height);
        params.gravity = 16;
        button.setLayoutParams(params);
        button.setPadding(0, padding, 0, padding);
        button.setScaleType(ImageView.ScaleType.FIT_CENTER);
        button.setBackgroundColor(0);
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonListeners() {
        this.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.19
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VpaidAdActivity.this.onBackPressed();
            }
        });
        this.forwardButton.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.20
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (O7VpaidAdActivity.this.wv.canGoForward()) {
                    O7VpaidAdActivity.this.wv.goForward();
                }
            }
        });
        this.refreshButton.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.21
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VpaidAdActivity.this.wv.reload();
            }
        });
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.22
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                O7VpaidAdActivity.this.finish();
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void close() {
        this.mainHandler.postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.23
            @Override // java.lang.Runnable
            public void run() {
                O7VpaidAdActivity.this.finish();
            }
        }, this.shouldDelayFinish ? 1000L : 0L);
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableCloseButton() {
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableReplayButton() {
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void disableReplayButton() {
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableClick() {
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void enableMuteButton() {
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void disableMuteButton() {
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public Context getContext() {
        return this;
    }

    @Override // com.outfit7.talkingfriends.ad.video.Comm.O7VideoAdActivityInterface
    public void makeBlank() {
        this.mainHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.video.O7VpaidAdActivity.24
            @Override // java.lang.Runnable
            public void run() {
                O7VpaidAdActivity.this.rootLayout.setVisibility(8);
            }
        });
    }
}
