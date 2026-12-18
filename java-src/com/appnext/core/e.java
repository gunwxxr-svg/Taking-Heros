package com.appnext.core;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.my.target.az;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static final long ld = 8000;
    private static final long le = 15000;

    @SuppressLint({"StaticFieldLeak"})
    private static e lm;
    private Context context;
    private WebView lf;
    private WebView lg;
    private Intent lj;
    private Handler handler = new Handler(Looper.getMainLooper());
    private final ArrayList<b> lk = new ArrayList<>();
    private int ll = 0;
    private a lh = new a() { // from class: com.appnext.core.e.1
        @Override // com.appnext.core.e.a
        public void onMarket(String str) {
            if (e.this.lk.size() != 0) {
                if (((b) e.this.lk.get(0)).lh != null) {
                    ((b) e.this.lk.get(0)).lh.onMarket(str);
                }
                try {
                    String str2 = "https://admin.appnext.com/tools/navtac.html?bid=" + ((b) e.this.lk.get(0)).lt + "&guid=" + g.p("admin.appnext.com", "applink") + "&url=" + URLEncoder.encode(str, "UTF-8");
                    if (e.this.lg == null) {
                        e.this.lg = new WebView(e.this.context);
                        e.this.lg.getSettings().setJavaScriptEnabled(true);
                        e.this.lg.getSettings().setDomStorageEnabled(true);
                        if (Build.VERSION.SDK_INT >= 21) {
                            e.this.lg.getSettings().setMixedContentMode(0);
                        }
                        e.this.lg.setWebViewClient(new WebViewClient() { // from class: com.appnext.core.e.1.1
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
                            public boolean shouldOverrideUrlLoading(WebView webView, String str3) {
                                if (str3 == null || str3.contains("about:blank")) {
                                    return false;
                                }
                                AppNextNetworkBridge.webviewLoadUrl(webView, str3);
                                return true;
                            }
                        });
                    }
                    AppNextNetworkBridge.webviewLoadUrl(e.this.lg, "about:blank");
                    AppNextNetworkBridge.webviewLoadUrl(e.this.lg, str2);
                    if (e.this.handler != null) {
                        e.this.handler.removeCallbacksAndMessages(null);
                    }
                    e.this.cX();
                } catch (UnsupportedEncodingException e) {
                    e.this.cX();
                }
            }
        }

        @Override // com.appnext.core.e.a
        public void error(String str) {
            if (e.this.lk.size() != 0) {
                if (((b) e.this.lk.get(0)).lh != null) {
                    ((b) e.this.lk.get(0)).lh.error(str);
                }
                e.this.cX();
            }
        }
    };
    private Runnable li = new Runnable() { // from class: com.appnext.core.e.2
        @Override // java.lang.Runnable
        public void run() {
            if (e.this.lh == null || e.this.lf == null) {
                e.this.cX();
            } else {
                e.this.lh.error(e.this.lf.getUrl());
                e.this.lf.stopLoading();
            }
        }
    };

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void error(String str);

        void onMarket(String str);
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

    /* JADX INFO: loaded from: classes3.dex */
    private class b {
        String bW;
        a lh;
        String lt;
        long lu;

        b(String str, String str2, a aVar, long j) {
            this.bW = str;
            this.lh = aVar;
            this.lt = str2;
            this.lu = j;
        }
    }

    public static e s(Context context) {
        if (lm == null) {
            lm = new e(context);
        }
        return lm;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private e(Context context) {
        this.context = context.getApplicationContext();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        destroy();
    }

    public void a(String str, String str2, a aVar) {
        a(str, str2, aVar, ld);
    }

    public void a(String str, String str2, a aVar, long j) {
        synchronized (this.lk) {
            if (this.context != null) {
                if (str != null) {
                    Iterator<b> it = this.lk.iterator();
                    while (it.hasNext()) {
                        if (it.next().bW.equals(str)) {
                            return;
                        }
                    }
                    if (str.endsWith("&ox=0")) {
                        this.lk.add(new b(str, str2, aVar, j));
                    } else {
                        this.ll = 0;
                        if (this.lk.size() > 0 && !this.lk.get(0).bW.endsWith("&ox=0")) {
                            this.lk.remove(0);
                        }
                        this.lk.add(0, new b(str, str2, aVar, j));
                    }
                }
                if (this.lk.size() > 0 && this.ll != 1) {
                    this.ll = 1;
                    a(this.lk.get(0));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cX() {
        this.ll = 0;
        if (this.lk.size() != 0) {
            this.lk.get(0).lh = null;
            this.lk.remove(0);
            a(null, null, null);
        }
    }

    public void destroy() {
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void a(b bVar) {
        Intent intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a;
        try {
            this.handler.removeCallbacksAndMessages(null);
            if (this.lf == null) {
                this.lf = new WebView(this.context);
                this.lf.getSettings().setJavaScriptEnabled(true);
                this.lf.getSettings().setDomStorageEnabled(true);
                if (Build.VERSION.SDK_INT >= 21) {
                    this.lf.getSettings().setMixedContentMode(0);
                }
                this.lf.setWebViewClient(new WebViewClient() { // from class: com.appnext.core.e.3
                    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
                        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
                    }

                    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
                        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
                    }

                    public static String safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(Intent p0) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getPackage()Ljava/lang/String;");
                        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getPackage();
                    }

                    public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
                    }

                    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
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
                        g.X("redirect url: " + str);
                        if (str.startsWith("https://play.google.com/store/apps/")) {
                            str = str.replace("https://play.google.com/store/apps/", "market://");
                        }
                        if (str.contains("about:blank")) {
                            return false;
                        }
                        if (str.startsWith("http://") || str.startsWith("https://")) {
                            if (e.this.hasNewResolver(safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(e.this.aJ(str), null))) {
                                e.this.handler.removeCallbacksAndMessages(null);
                                if (e.this.lh != null) {
                                    e.this.lh.onMarket(str);
                                }
                                e.this.handler.removeCallbacks(e.this.li);
                                return true;
                            }
                            AppNextNetworkBridge.webviewLoadUrl(webView, str);
                            return true;
                        }
                        if (str.startsWith("intent://")) {
                            try {
                                Intent uri = Intent.parseUri(str, 1);
                                if (e.this.context.getPackageManager().resolveActivity(uri, 65536) != null) {
                                    e.this.handler.removeCallbacksAndMessages(null);
                                    if (e.this.lh != null) {
                                        e.this.lh.onMarket(safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(uri).toString());
                                    }
                                    e.this.handler.removeCallbacks(e.this.li);
                                    return true;
                                }
                                if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri) != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).containsKey("browser_fallback_url") && !safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("browser_fallback_url").equals("")) {
                                    string = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("browser_fallback_url");
                                } else {
                                    if (!safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).containsKey("market_referrer") || safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("market_referrer").equals("")) {
                                        e.this.handler.removeCallbacksAndMessages(null);
                                        if (e.this.lh != null) {
                                            e.this.lh.error(str);
                                        }
                                        return true;
                                    }
                                    string = "market://details?id=" + safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(uri) + "&referrer=" + safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(uri).getString("market_referrer");
                                }
                                e.this.handler.removeCallbacksAndMessages(null);
                                if (e.this.lh != null) {
                                    e.this.lh.onMarket(string);
                                }
                                return true;
                            } catch (Throwable th) {
                                g.c(th);
                                return false;
                            }
                        }
                        Intent intent = new Intent("android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
                        try {
                            if (e.this.context.getPackageManager().queryIntentActivities(intent, 0).size() > 0) {
                                e.this.handler.removeCallbacksAndMessages(null);
                                if (e.this.lh != null) {
                                    e.this.lh.onMarket(str);
                                }
                                e.this.handler.removeCallbacks(e.this.li);
                                return true;
                            }
                            AppNextNetworkBridge.webviewLoadUrl(webView, str);
                            return false;
                        } catch (Throwable th2) {
                            g.c(th2);
                            return false;
                        }
                    }
                });
            }
            this.lf.stopLoading();
            AppNextNetworkBridge.webviewLoadUrl(this.lf, "about:blank");
            this.lj = safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(new Intent(aJ(bVar.bW)), null);
            if (Build.VERSION.SDK_INT >= 15 && (intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a = safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(this.lj)) != null) {
                safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, null);
            }
            AppNextNetworkBridge.webviewLoadUrl(this.lf, bVar.bW);
            g.X("appurl: " + bVar.bW);
            this.handler.postDelayed(this.li, bVar.bW.endsWith("&ox=0") ? 15000L : bVar.lu);
        } catch (Throwable th) {
            if (this.lh != null) {
                this.lh.error(bVar.bW);
            }
            cX();
        }
    }

    public void e(final AppnextAd appnextAd) {
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.e.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    g.a(appnextAd.getImpressionURL(), (HashMap<String, String>) null);
                } catch (Throwable th) {
                }
            }
        }));
    }

    public void a(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.e.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HashMap map = new HashMap();
                    map.put(TapjoyConstants.TJC_GUID, str);
                    map.put(az.b.eg, str2);
                    map.put("placementId", str3);
                    map.put("vid", str4);
                    map.put("url", str5);
                    g.a("https://admin.appnext.com/AdminService.asmx/" + str6, (HashMap<String, String>) map);
                } catch (Throwable th) {
                }
            }
        }));
    }

    private List b(Context context, Intent intent) {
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
        List listB = b(this.context, intent);
        HashSet hashSet = new HashSet();
        hashSet.addAll(b(this.context, this.lj));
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
}
