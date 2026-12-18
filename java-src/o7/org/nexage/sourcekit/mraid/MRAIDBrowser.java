package o7.org.nexage.sourcekit.mraid;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.support.v4.internal.view.SupportMenu;
import android.util.DisplayMetrics;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.ads.s2s.O7S2SAdType;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TJAdUnitConstants;
import com.tonyodev.fetch.FetchService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class MRAIDBrowser extends Activity {
    public static final String ADTYPE = "adtype";
    public static final String DEBUG_MODE = "debug_mode";
    public static final String FINGERPRINT = "fp";
    public static final String MANAGER_EXTRA = "extra_manager";
    public static final String PAYLOAD = "pld";
    public static final String SHOULD_USE_EXTENDED_BARCODE = "sunb";
    public static final String TIMESTAMP = "tmstp";
    public static final String URL_EXTRA = "extra_url";
    private static Handler downloadManagerIdsHandler;
    private int adType;
    private ImageButton backButton;
    private ImageButton closeButton;
    private long fingerPrint;
    private ImageButton forwardButton;
    private boolean isInDebugMode;
    private JSONResponse jsonResponse;
    private int payload;
    private ImageButton refreshButton;
    private RelativeLayout rootLayout;
    private ArrayList<String> supportedNativeFeatures;
    private long timestamp;
    private boolean useExtendedBarcode;
    private WebView webView;
    private static final String TAG = Logger.createTag(MRAIDBrowser.class, "MraidBrowser");
    public static boolean useDownloadManager = true;
    private static String DM_IDS_FILE = "o7.org.nexage.sourcekit.mraid.downloadIds";

    public static class DownloadIds implements NonObfuscatable {
        public Set<Long> ids = new HashSet();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class JSONResponse implements NonObfuscatable {
        public Ad ad = new Ad();

        /* JADX INFO: loaded from: classes2.dex */
        public static class Ad implements NonObfuscatable {
            public boolean useBannerFingerPrinting = false;
        }
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    static {
        HandlerThread ht = new HandlerThread("download-manager-ids");
        ht.start();
        downloadManagerIdsHandler = new Handler(ht.getLooper());
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup();
        getWindow().requestFeature(2);
        getWindow().setFeatureInt(2, -1);
        this.fingerPrint = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(getIntent(), "fp", 0L);
        this.payload = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), PAYLOAD, 0);
        this.timestamp = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(getIntent(), TIMESTAMP, 0L);
        this.useExtendedBarcode = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(getIntent(), SHOULD_USE_EXTENDED_BARCODE, true);
        this.adType = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), ADTYPE, O7S2SAdType.BANNER.getS2SAdType());
        this.isInDebugMode = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(getIntent(), DEBUG_MODE, false);
        if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()) != null) {
            this.supportedNativeFeatures = (ArrayList) safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()).getSerializable(MANAGER_EXTRA);
        }
        createUi();
        setButtonListeners();
        setContentView(this.rootLayout);
        Intent intent = getIntent();
        initializeWebView(intent);
        enableCookies();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0271  */
    /* JADX WARN: Code duplicated, block: B:42:0x0280  */
    /* JADX WARN: Code duplicated, block: B:44:0x02a8  */
    private void createUi() {
        LinearLayout barCode;
        RelativeLayout relativeLayout;
        View v;
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int screenWidth = metrics.widthPixels;
        int screenHeight = metrics.heightPixels;
        float density = metrics.density;
        int densityDpi = metrics.densityDpi;
        String msg = "screen " + screenWidth + "x" + screenHeight + ", density=" + density + ", densityDpi=" + density + " (";
        switch (densityDpi) {
            case 120:
                msg = msg + "DENSITY_LOW)";
                break;
            case GridNativeAdView.MIN_CELL_SIZE_IN_DP /* 160 */:
                msg = msg + "DENSITY_MEDIUM)";
                break;
            case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                msg = msg + "DENSITY_HIGH)";
                break;
            case FetchService.ACTION_LOGGING /* 320 */:
                msg = msg + "DENSITY_XHIGH)";
                break;
        }
        Logger.debug(TAG, msg);
        this.rootLayout = new RelativeLayout(this);
        this.rootLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.rootLayout.setPadding(0, 0, 0, 0);
        this.rootLayout.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        LinearLayout buttonLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -2);
        params.addRule(12);
        buttonLayout.setLayoutParams(params);
        buttonLayout.setOrientation(0);
        buttonLayout.setPadding(0, 0, 0, 0);
        Drawable backgroundDrawable = Assets.getDrawableFromBase64(getResources(), Assets.bkgrnd);
        buttonLayout.setBackgroundDrawable(backgroundDrawable);
        buttonLayout.setId(1);
        if (getResources().getConfiguration().orientation != 1) {
            screenHeight = screenWidth;
        }
        int buttonHeight = screenHeight / 16;
        Logger.debug(TAG, "button height %s", (Object) Integer.valueOf(buttonHeight));
        int padding = buttonHeight >>> 3;
        Logger.debug(TAG, "padding %s", (Object) Integer.valueOf(padding));
        this.backButton = createButton(buttonHeight, padding, Assets.unleftarrow);
        this.forwardButton = createButton(buttonHeight, padding, Assets.unrightarrow);
        this.refreshButton = createButton(buttonHeight, padding, Assets.refresh);
        this.closeButton = createButton(buttonHeight, padding, Assets.mraidClose);
        View view = this.backButton;
        if (view != null) {
            buttonLayout.addView(view);
        }
        View view2 = this.forwardButton;
        if (view2 != null) {
            buttonLayout.addView(view2);
        }
        View view3 = this.refreshButton;
        if (view3 != null) {
            buttonLayout.addView(view3);
        }
        View view4 = this.closeButton;
        if (view4 != null) {
            buttonLayout.addView(view4);
        }
        RelativeLayout relativeLayout2 = this.rootLayout;
        if (buttonLayout != null) {
            relativeLayout2.addView(buttonLayout);
        }
        this.webView = new WebView(this);
        RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(-1, -1);
        params2.addRule(2, buttonLayout.getId());
        this.webView.setLayoutParams(params2);
        RelativeLayout relativeLayout3 = this.rootLayout;
        WebView webView = this.webView;
        if (webView != null) {
            relativeLayout3.addView(webView);
        }
        if (this.jsonResponse.ad.useBannerFingerPrinting) {
            RelativeLayout barCodeContainer = new RelativeLayout(this);
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, 2);
            lp.addRule(10);
            lp.addRule(2, this.webView.getId());
            barCodeContainer.setLayoutParams(lp);
            barCodeContainer.setBackgroundColor(-16777216);
            Logger.debug("==800==", "MRAIDBrowser useExtendedBarcode = %s", (Object) Boolean.valueOf(this.useExtendedBarcode));
            if (this.useExtendedBarcode) {
                barCode = AdBarcodePainter.setupExtendedBarCode(this, this.fingerPrint, this.adType, this.payload, this.timestamp);
                if (barCode != null) {
                }
                relativeLayout = this.rootLayout;
                if (barCodeContainer != null) {
                    relativeLayout.addView(barCodeContainer);
                }
                if (this.adType == O7S2SAdType.INTERSTITIAL.getS2SAdType()) {
                    v = new View(this);
                    RelativeLayout.LayoutParams lp2 = new RelativeLayout.LayoutParams(4, 2);
                    lp2.addRule(9);
                    v.setLayoutParams(lp2);
                    v.setBackgroundColor(-1);
                    if (v != null) {
                        barCodeContainer.addView(v);
                    }
                }
                ((RelativeLayout.LayoutParams) buttonLayout.getLayoutParams()).addRule(12);
            }
            barCode = AdBarcodePainter.setupShortBarCode(this, this.fingerPrint);
            barCodeContainer.addView(barCode);
            relativeLayout = this.rootLayout;
            if (barCodeContainer != null) {
                relativeLayout.addView(barCodeContainer);
            }
            if (this.adType == O7S2SAdType.INTERSTITIAL.getS2SAdType()) {
                v = new View(this);
                RelativeLayout.LayoutParams lp3 = new RelativeLayout.LayoutParams(4, 2);
                lp3.addRule(9);
                v.setLayoutParams(lp3);
                v.setBackgroundColor(-1);
                if (v != null) {
                    barCodeContainer.addView(v);
                }
            }
            ((RelativeLayout.LayoutParams) buttonLayout.getLayoutParams()).addRule(12);
        }
    }

    ImageButton createButton(int height, int padding, String pngSrc) {
        ImageButton button = new ImageButton(this);
        Drawable drawable = Assets.getDrawableFromBase64(getResources(), pngSrc);
        button.setImageDrawable(drawable);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, height, 1.0f);
        params.gravity = 16;
        button.setLayoutParams(params);
        button.setPadding(0, padding, 0, padding);
        button.setScaleType(ImageView.ScaleType.FIT_CENTER);
        button.setBackgroundColor(0);
        return button;
    }

    /* JADX INFO: renamed from: o7.org.nexage.sourcekit.mraid.MRAIDBrowser$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class C1C {
        boolean isMyDownload;

        C1C() {
        }
    }

    public static boolean isMyDownload(final long id, final Context context) {
        final C1C c = new C1C();
        synchronized (c) {
            downloadManagerIdsHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DownloadIds ids = (DownloadIds) Util.JSONToObj(context, MRAIDBrowser.DM_IDS_FILE, DownloadIds.class);
                        if (ids.ids.contains(Long.valueOf(id))) {
                            c.isMyDownload = true;
                            ids.ids.remove(Long.valueOf(id));
                            Util.ObjToJSON(context, MRAIDBrowser.DM_IDS_FILE, ids);
                        }
                        synchronized (c) {
                            c.notify();
                        }
                    } catch (Throwable e) {
                        Logger.error("==800==", "", e);
                    }
                }
            });
            try {
                c.wait();
            } catch (InterruptedException e) {
            }
        }
        return c.isMyDownload;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void initializeWebView(Intent intent) {
        WebSettings webSettings = this.webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setUseWideViewPort(true);
        if (useDownloadManager) {
            this.webView.setDownloadListener(new DownloadListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.2
                /* JADX WARN: Type inference failed for: r8v13, types: [o7.org.nexage.sourcekit.mraid.MRAIDBrowser$2$1] */
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
                    try {
                        Logger.debug("==800==", "onDownloadStart = %s", (Object) url);
                        Uri uri = Uri.parse(url);
                        String host = uri.getHost();
                        String filename = URLUtil.guessFileName(url, contentDisposition, mimetype);
                        Logger.debug("==800==", "filename = %s", (Object) filename);
                        String status = Environment.getExternalStorageState();
                        if (status.equals("mounted")) {
                            final DownloadManager.Request request = new DownloadManager.Request(uri);
                            request.setMimeType(mimetype);
                            request.setDestinationInExternalFilesDir(MRAIDBrowser.this, Environment.DIRECTORY_DOWNLOADS, filename);
                            request.allowScanningByMediaScanner();
                            request.setDescription(host);
                            String cookies = CookieManager.getInstance().getCookie(url);
                            request.addRequestHeader("cookie", cookies);
                            request.addRequestHeader(Values.USER_AGENT, userAgent);
                            request.setNotificationVisibility(0);
                            final DownloadManager manager = (DownloadManager) MRAIDBrowser.this.getSystemService("download");
                            Logger.debug("==800==", "request = %s", (Object) request);
                            new Thread("MRAIDBrowser download") { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.2.1
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    try {
                                        long id = manager.enqueue(request);
                                        storeId(id);
                                    } catch (Throwable e) {
                                        Logger.error("==800==", "", e);
                                    }
                                }
                            }.start();
                        }
                    } catch (Throwable e) {
                        Logger.error("==800==", "", e);
                    }
                    MRAIDBrowser.this.finish();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void storeId(final long id) {
                    MRAIDBrowser.downloadManagerIdsHandler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                DownloadIds ids = (DownloadIds) Util.JSONToObj(MRAIDBrowser.this, MRAIDBrowser.DM_IDS_FILE, DownloadIds.class);
                                ids.ids.add(Long.valueOf(id));
                                Logger.debug("==819==", "ids = %s", (Object) ids.ids);
                                Util.ObjToJSON(MRAIDBrowser.this, MRAIDBrowser.DM_IDS_FILE, ids);
                            } catch (Throwable e) {
                                Logger.error("==800==", "", e);
                            }
                        }
                    });
                }
            });
        }
        this.webView.setWebViewClient(new WebViewClient() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.3
            public static void safedk_MRAIDBrowser_startActivity_6594e6eb31a90056645fc6b8528cacaa(MRAIDBrowser p0, Intent p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Lo7/org/nexage/sourcekit/mraid/MRAIDBrowser;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Activity a = (Activity) view.getContext();
                Toast.makeText(a, "MRAID error: " + description, 0).show();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url == null) {
                    return false;
                }
                Logger.debug("==800==", "shouldOverrideUrlLoading = %s", (Object) url);
                if (url.startsWith("http:") || url.startsWith("https:") || url.startsWith("javascript:")) {
                    return false;
                }
                try {
                    if (url.startsWith("tel:")) {
                        if (MRAIDBrowser.this.supportedNativeFeatures.contains(MRAIDNativeFeature.TEL)) {
                            safedk_MRAIDBrowser_startActivity_6594e6eb31a90056645fc6b8528cacaa(MRAIDBrowser.this, new Intent("android.intent.action.VIEW", Uri.parse(url)));
                        }
                    } else if (!url.startsWith("sms:") || MRAIDBrowser.this.supportedNativeFeatures.contains(MRAIDNativeFeature.SMS)) {
                        safedk_MRAIDBrowser_startActivity_6594e6eb31a90056645fc6b8528cacaa(MRAIDBrowser.this, new Intent("android.intent.action.VIEW", Uri.parse(url)));
                    }
                } catch (Exception e) {
                    Logger.error("==800==", "", (Throwable) e);
                }
                MRAIDBrowser.this.finish();
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                Drawable forwardDrawable = Assets.getDrawableFromBase64(MRAIDBrowser.this.getResources(), Assets.unrightarrow);
                MRAIDBrowser.this.forwardButton.setImageDrawable(forwardDrawable);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Drawable backDrawable;
                Drawable forwardDrawable;
                super.onPageFinished(view, url);
                if (!view.canGoBack()) {
                    backDrawable = Assets.getDrawableFromBase64(MRAIDBrowser.this.getResources(), Assets.unleftarrow);
                } else {
                    backDrawable = Assets.getDrawableFromBase64(MRAIDBrowser.this.getResources(), Assets.leftarrow);
                }
                MRAIDBrowser.this.backButton.setImageDrawable(backDrawable);
                if (!view.canGoForward()) {
                    forwardDrawable = Assets.getDrawableFromBase64(MRAIDBrowser.this.getResources(), Assets.unrightarrow);
                } else {
                    forwardDrawable = Assets.getDrawableFromBase64(MRAIDBrowser.this.getResources(), Assets.rightarrow);
                }
                MRAIDBrowser.this.forwardButton.setImageDrawable(forwardDrawable);
            }
        });
        this.webView.setWebChromeClient(new WebChromeClient() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int progress) {
                Activity a = (Activity) view.getContext();
                a.setTitle(TJAdUnitConstants.SPINNER_TITLE);
                a.setProgress(progress * 100);
                if (progress == 100) {
                    a.setTitle(view.getUrl());
                }
            }
        });
        this.webView.loadUrl(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "extra_url"));
    }

    private void setButtonListeners() {
        this.backButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (MRAIDBrowser.this.webView.canGoBack()) {
                    MRAIDBrowser.this.webView.goBack();
                }
            }
        });
        this.forwardButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (MRAIDBrowser.this.webView.canGoForward()) {
                    MRAIDBrowser.this.webView.goForward();
                }
            }
        });
        this.refreshButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                MRAIDBrowser.this.webView.reload();
            }
        });
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDBrowser.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                MRAIDBrowser.this.finish();
            }
        });
    }

    private void enableCookies() {
        CookieSyncManager.createInstance(this);
        CookieSyncManager.getInstance().startSync();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        CookieSyncManager.getInstance().stopSync();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        CookieSyncManager.getInstance().startSync();
    }

    private void setup() {
        try {
            this.jsonResponse = (JSONResponse) Util.JSONToObj(this, GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
            if (this.isInDebugMode) {
                this.jsonResponse.ad.useBannerFingerPrinting = true;
            }
        } catch (Exception e) {
            this.jsonResponse = new JSONResponse();
        }
    }
}
