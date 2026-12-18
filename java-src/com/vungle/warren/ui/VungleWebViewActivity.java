package com.vungle.warren.ui;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleCameraBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.download.APKDirectDownloadManager;
import com.vungle.warren.locale.LocaleString;
import com.vungle.warren.utility.ViewUtility;

/* JADX INFO: loaded from: classes2.dex */
public class VungleWebViewActivity extends Activity {
    public static final String INTENT_URL = "intent_url";
    public static final String TAG = "VungleWebViewActivity";
    private String url;
    private WebView wvMain;

    /* JADX WARN: Illegal instructions before constructor call */
    public VungleWebViewActivity() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleWebViewActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleWebViewActivity;-><init>()V");
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.b);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleWebViewActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.b)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleWebViewActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_VungleWebViewActivity_onCreate_13539d18aa3902a1b8bf40ffdf9f7b3c(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleWebViewActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private VungleWebViewActivity(StartTimeStats p1) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleWebViewActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/ui/VungleWebViewActivity;-><init>()V")) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x008e  */
    protected void safedk_VungleWebViewActivity_onCreate_13539d18aa3902a1b8bf40ffdf9f7b3c(Bundle p0) {
        super.onCreate(p0);
        requestWindowFeature(1);
        getWindow().setFlags(16777216, 16777216);
        Resources resources = getResources();
        RelativeLayout relativeLayout = new RelativeLayout(this);
        ViewGroup.LayoutParams matchParentLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout.setLayoutParams(matchParentLayoutParams);
        int actionbarHeight = (int) TypedValue.applyDimension(1, 42.0f, resources.getDisplayMetrics());
        RelativeLayout relativeLayout2 = new RelativeLayout(this);
        ViewGroup.LayoutParams actionbarParams = new RelativeLayout.LayoutParams(-1, actionbarHeight);
        relativeLayout2.setBackgroundColor(getResources().getColor(R.color.background_dark));
        relativeLayout2.setLayoutParams(actionbarParams);
        int imageViewDimension = (int) TypedValue.applyDimension(1, 24.0f, resources.getDisplayMetrics());
        int imageViewMargin = (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics());
        ImageView ivClose = new ImageView(this);
        ivClose.setImageBitmap(ViewUtility.getBitmap(ViewUtility.Asset.close, this));
        RelativeLayout.LayoutParams ivCloseLayoutParams = new RelativeLayout.LayoutParams(imageViewDimension, imageViewDimension);
        ivCloseLayoutParams.addRule(11);
        ivCloseLayoutParams.setMargins(imageViewMargin, imageViewMargin, imageViewMargin, imageViewMargin);
        ivClose.setLayoutParams(ivCloseLayoutParams);
        if (ivClose != null) {
            relativeLayout2.addView(ivClose);
            if (relativeLayout2 != null) {
                relativeLayout.addView(relativeLayout2, actionbarParams);
            }
        } else {
            relativeLayout.addView(relativeLayout2, actionbarParams);
        }
        this.wvMain = new WebView(this);
        this.wvMain.setLayoutParams(matchParentLayoutParams);
        RelativeLayout.LayoutParams webviewLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
        webviewLayoutParams.setMargins(0, actionbarHeight, 0, 0);
        View view = this.wvMain;
        if (view != null) {
            relativeLayout.addView(view, webviewLayoutParams);
        }
        setContentView(relativeLayout, matchParentLayoutParams);
        ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.vungle.warren.ui.VungleWebViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VungleWebViewActivity.this.finish();
            }
        });
        if (getIntent() != null) {
            this.url = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), INTENT_URL);
            configWebview();
            loadURL();
        } else {
            Log.e(TAG, "No url passed.");
            finish();
        }
    }

    private void loadURL() {
        try {
            VungleNetworkBridge.webviewLoadUrl(this.wvMain, this.url);
        } catch (Exception e) {
            Log.e(TAG, e.getMessage());
            finish();
        }
    }

    @TargetApi(16)
    private void configWebview() {
        WebSettings settings = this.wvMain.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
        settings.setAppCacheMaxSize(8388608L);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setCacheMode(2);
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setDefaultTextEncodingName(AudienceNetworkActivity.WEBVIEW_ENCODING);
        this.wvMain.setWebViewClient(new WebViewClient() { // from class: com.vungle.warren.ui.VungleWebViewActivity.2
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded(b.b, view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse(b.b, url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                VungleNetworkBridge.webviewLoadUrl(VungleWebViewActivity.this.wvMain, url);
                return true;
            }
        });
        this.wvMain.setDownloadListener(new DownloadListener() { // from class: com.vungle.warren.ui.VungleWebViewActivity.3
            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
            }

            public static void safedk_VungleWebViewActivity_startActivity_40a1e15c5d647a1884deb14807fc0f59(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Lcom/vungle/warren/ui/VungleWebViewActivity;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, b.b);
                VungleCameraBridge.activityStartActivity(p0, p1);
            }

            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String s, String s1, String s2, String s3, long l) {
                if (APKDirectDownloadManager.isApkUrl(s)) {
                    Toast.makeText(VungleWebViewActivity.this, LocaleString.getLocaleText(1), 1).show();
                    APKDirectDownloadManager.download(s);
                } else {
                    Intent i = new Intent("android.intent.action.VIEW");
                    safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(s));
                    safedk_VungleWebViewActivity_startActivity_40a1e15c5d647a1884deb14807fc0f59(VungleWebViewActivity.this, i);
                }
            }
        });
        this.wvMain.setLayerType(1, null);
    }
}
