package com.appnext.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextCameraBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ResultActivity extends Activity {
    private Intent lj;
    private WebView o;

    /* JADX WARN: Illegal instructions before constructor call */
    public ResultActivity() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/ResultActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/core/ResultActivity;-><init>()V");
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSelector()Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.getSelector();
    }

    public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static void safedk_ResultActivity_startActivity_3261c45f9c43598143b0a010673910fe(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/appnext/core/ResultActivity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.appnext");
        AppNextCameraBridge.activityStartActivity(p0, p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.appnext");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(@Nullable Bundle bundle) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/ResultActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/ResultActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_ResultActivity_onCreate_098240e0dc0ef5ab81ec5cd59b0e5f34(bundle);
            startTimeStats.stopMeasure("Lcom/appnext/core/ResultActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private ResultActivity(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/ResultActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/core/ResultActivity;-><init>()V")) {
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void safedk_ResultActivity_onCreate_098240e0dc0ef5ab81ec5cd59b0e5f34(Bundle p0) {
        Intent intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a;
        requestWindowFeature(1);
        super.onCreate(p0);
        LinearLayout linearLayout = new LinearLayout(this);
        setContentView(linearLayout);
        linearLayout.setOrientation(1);
        this.o = new WebView(getApplicationContext());
        this.o.getSettings().setTextZoom(100);
        this.o.getSettings().setJavaScriptEnabled(true);
        this.o.getSettings().setAllowFileAccess(true);
        this.o.getSettings().setAppCacheEnabled(true);
        this.o.getSettings().setDomStorageEnabled(true);
        this.o.getSettings().setDatabaseEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            this.o.getSettings().setMixedContentMode(0);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            this.o.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.o.setLayerType(2, null);
        } else {
            this.o.setLayerType(1, null);
        }
        this.o.setWebViewClient(new WebViewClient() { // from class: com.appnext.core.ResultActivity.1
            public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
                return p1 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p1.getData();
            }

            public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
                return p1 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p1.getExtras();
            }

            public static String safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getPackage()Ljava/lang/String;");
                return p1 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p1.getPackage();
            }

            public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p1, ComponentName p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
                return p1 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p1.setComponent(p2);
            }

            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p1, Uri p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p1 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p1.setData(p2);
            }

            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.appnext", view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.appnext", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                String string;
                if (str == null) {
                    return false;
                }
                g.X("result page url " + str);
                if (str.startsWith(Constants.HTTP)) {
                    if (ResultActivity.this.hasNewResolver(safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(ResultActivity.this.aJ(str), null))) {
                        ResultActivity.this.openLink(str);
                    } else {
                        AppNextNetworkBridge.webviewLoadUrl(webView, str);
                    }
                    return true;
                }
                if (str.startsWith("intent://")) {
                    try {
                        Intent uri = Intent.parseUri(str, 1);
                        if (ResultActivity.this.getPackageManager().resolveActivity(uri, 65536) != null) {
                            ResultActivity.this.openLink(safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(uri).toString());
                            return true;
                        }
                        if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri) != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).containsKey("browser_fallback_url") && !safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("browser_fallback_url").equals("")) {
                            string = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("browser_fallback_url");
                        } else {
                            if (!safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).containsKey("market_referrer") || safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("market_referrer").equals("")) {
                                return true;
                            }
                            string = "market://details?id=" + safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(uri) + "&referrer=" + safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("market_referrer");
                        }
                        ResultActivity.this.openLink(string);
                        return true;
                    } catch (Throwable th) {
                        g.c(th);
                        return false;
                    }
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
                try {
                    if (ResultActivity.this.getPackageManager().queryIntentActivities(intent, 0).size() <= 0) {
                        return false;
                    }
                    ResultActivity.this.openLink(str);
                    return true;
                } catch (Throwable th2) {
                    g.c(th2);
                    return false;
                }
            }
        });
        WebView webView = this.o;
        if (webView != null) {
            linearLayout.addView(webView);
        }
        this.o.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        ((LinearLayout.LayoutParams) this.o.getLayoutParams()).weight = 1.0f;
        try {
            String string = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()).getString("url");
            safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()).getString("title");
            g.X("loading result page " + string);
            this.lj = safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(new Intent(aJ(string)), null);
            if (Build.VERSION.SDK_INT >= 15 && (intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a = safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(this.lj)) != null) {
                safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, null);
            }
            AppNextNetworkBridge.webviewLoadUrl(this.o, string);
        } catch (Throwable th) {
            g.c(th);
            finish();
        }
    }

    private static List b(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            arrayList.add(new ComponentName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
        }
        return arrayList;
    }

    public final boolean hasNewResolver(Intent intent) {
        if (this.lj == null) {
            return intent != null;
        }
        if (intent == null) {
            return false;
        }
        List listB = b(this, intent);
        HashSet hashSet = new HashSet();
        hashSet.addAll(b(this, this.lj));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((ComponentName) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent aJ(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
        return intent;
    }

    private void di() {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openLink(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        safedk_ResultActivity_startActivity_3261c45f9c43598143b0a010673910fe(this, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            if (this.o != null && this.o.canGoBack()) {
                this.o.goBack();
            } else {
                super.onBackPressed();
            }
        } catch (Throwable th) {
            g.c(th);
            finish();
        }
    }
}
