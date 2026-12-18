package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.mraid.view.BasicWebView;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TJSplitWebView extends RelativeLayout {
    private BasicWebView a;
    private double[] b;
    private double[] c;
    private String d;
    private String e;
    private HashSet f;
    private TJAdUnitJSBridge g;

    /* JADX WARN: Illegal instructions before constructor call */
    public TJSplitWebView(Context context, JSONObject layout, JSONArray exitHosts, TJAdUnitJSBridge bridge) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONArray;Lcom/tapjoy/TJAdUnitJSBridge;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, layout, exitHosts, bridge, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONArray;Lcom/tapjoy/TJAdUnitJSBridge;)V");
    }

    static /* synthetic */ String a(TJSplitWebView tJSplitWebView, String str) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->a(Lcom/tapjoy/TJSplitWebView;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->a(Lcom/tapjoy/TJSplitWebView;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_TJSplitWebView_a_d783cf7c7f78e9413e59419b70bd4a4b = safedk_TJSplitWebView_a_d783cf7c7f78e9413e59419b70bd4a4b(tJSplitWebView, str);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->a(Lcom/tapjoy/TJSplitWebView;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_TJSplitWebView_a_d783cf7c7f78e9413e59419b70bd4a4b;
    }

    static /* synthetic */ HashSet a(TJSplitWebView tJSplitWebView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->a(Lcom/tapjoy/TJSplitWebView;)Ljava/util/HashSet;");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return (HashSet) DexBridge.generateEmptyObject("Ljava/util/HashSet;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->a(Lcom/tapjoy/TJSplitWebView;)Ljava/util/HashSet;");
        HashSet hashSetSafedk_TJSplitWebView_a_c34a338fe726853ca4635e9a30ae0510 = safedk_TJSplitWebView_a_c34a338fe726853ca4635e9a30ae0510(tJSplitWebView);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->a(Lcom/tapjoy/TJSplitWebView;)Ljava/util/HashSet;");
        return hashSetSafedk_TJSplitWebView_a_c34a338fe726853ca4635e9a30ae0510;
    }

    private void a(int i, int i2) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->a(II)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->a(II)V");
            safedk_TJSplitWebView_a_f2e4499c0acb467536c3d0c45085971e(i, i2);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->a(II)V");
        }
    }

    static /* synthetic */ String b(TJSplitWebView tJSplitWebView) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->b(Lcom/tapjoy/TJSplitWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->b(Lcom/tapjoy/TJSplitWebView;)Ljava/lang/String;");
        String strSafedk_TJSplitWebView_b_4e42c290498b80c6f6d5eced0146723a = safedk_TJSplitWebView_b_4e42c290498b80c6f6d5eced0146723a(tJSplitWebView);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->b(Lcom/tapjoy/TJSplitWebView;)Ljava/lang/String;");
        return strSafedk_TJSplitWebView_b_4e42c290498b80c6f6d5eced0146723a;
    }

    protected final void a() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->a()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->a()V");
            safedk_TJSplitWebView_a_b2f12054ead9d49c8c2ca3ee46a343db();
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->a()V");
        }
    }

    public void applyLayoutOption(JSONObject layout) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->applyLayoutOption(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->applyLayoutOption(Lorg/json/JSONObject;)V");
            safedk_TJSplitWebView_applyLayoutOption_886aeb1b9e9af34462f201054db820d2(layout);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->applyLayoutOption(Lorg/json/JSONObject;)V");
        }
    }

    public String getLastUrl() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->getLastUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->getLastUrl()Ljava/lang/String;");
        String strSafedk_TJSplitWebView_getLastUrl_e04f5f4a252f6a8f83da23047645089c = safedk_TJSplitWebView_getLastUrl_e04f5f4a252f6a8f83da23047645089c();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->getLastUrl()Ljava/lang/String;");
        return strSafedk_TJSplitWebView_getLastUrl_e04f5f4a252f6a8f83da23047645089c;
    }

    public void loadUrl(String url) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->loadUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->loadUrl(Ljava/lang/String;)V");
            safedk_TJSplitWebView_loadUrl_027a606f3517cd23fc349d4ebbf903ae(url);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->loadUrl(Ljava/lang/String;)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->onMeasure(II)V");
            safedk_TJSplitWebView_onMeasure_dd5d5c3bb92d8df57d7929aa8bb7b245(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->onMeasure(II)V");
        }
    }

    public void setExitHosts(JSONArray array) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->setExitHosts(Lorg/json/JSONArray;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->setExitHosts(Lorg/json/JSONArray;)V");
            safedk_TJSplitWebView_setExitHosts_07216cc690e547da573f6bf288844bd7(array);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->setExitHosts(Lorg/json/JSONArray;)V");
        }
    }

    protected void setLayoutOption(JSONObject layout) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;->setLayoutOption(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJSplitWebView;->setLayoutOption(Lorg/json/JSONObject;)V");
            safedk_TJSplitWebView_setLayoutOption_9f59f902251655af961d25b505b40d78(layout);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJSplitWebView;->setLayoutOption(Lorg/json/JSONObject;)V");
        }
    }

    static HashSet safedk_TJSplitWebView_a_c34a338fe726853ca4635e9a30ae0510(TJSplitWebView p0) {
        return p0.f;
    }

    static String safedk_TJSplitWebView_a_d783cf7c7f78e9413e59419b70bd4a4b(TJSplitWebView p0, String p1) {
        p0.e = p1;
        return p1;
    }

    static String safedk_TJSplitWebView_b_4e42c290498b80c6f6d5eced0146723a(TJSplitWebView p0) {
        return p0.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TJSplitWebView(final Context p1, JSONObject p2, JSONArray p3, TJAdUnitJSBridge p4, StartTimeStats p5) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJSplitWebView;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONArray;Lcom/tapjoy/TJAdUnitJSBridge;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJSplitWebView;-><init>(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONArray;Lcom/tapjoy/TJAdUnitJSBridge;)V")) {
            return;
        }
        super(p1);
        this.b = new double[]{0.0d, 0.0d, 0.0d, 0.0d};
        this.c = new double[]{0.0d, 0.0d, 0.0d, 0.0d};
        this.g = p4;
        setLayoutOption(p2);
        setExitHosts(p3);
        this.a = new BasicWebView(p1);
        this.a.setBackgroundColor(-1);
        WebSettings settings = this.a.getSettings();
        if (settings != null) {
            settings.setUseWideViewPort(true);
        }
        this.a.setWebViewClient(new WebViewClient() { // from class: com.tapjoy.TJSplitWebView.1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p6) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p6 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p6, b.m);
                TapJoyCameraBridge.activityStartActivity(p0, p6);
            }

            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded(b.m, view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse(b.m, url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                TapjoyLog.d("TJSplitWebView", "shouldOverrideUrlLoading: " + url);
                Uri uri = Uri.parse(url);
                if (uri != null) {
                    String host = uri.getHost();
                    String scheme = uri.getScheme();
                    if (scheme != null && host != null && ((scheme.equals(Constants.HTTP) || scheme.equals("https")) && (TJSplitWebView.a(TJSplitWebView.this) == null || !TJSplitWebView.a(TJSplitWebView.this).contains(host)))) {
                        TJSplitWebView.a(TJSplitWebView.this, url);
                        return false;
                    }
                }
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(p1, new Intent("android.intent.action.VIEW", uri));
                    TJSplitWebView.this.a();
                } catch (Exception e) {
                    TapjoyLog.e("TJSplitWebView", e.getMessage());
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                TapjoyLog.d("TJSplitWebView", "onReceivedError: " + failingUrl + " firstUrl:" + TJSplitWebView.b(TJSplitWebView.this));
                if (failingUrl.equals(TJSplitWebView.b(TJSplitWebView.this))) {
                    TJSplitWebView.this.a();
                }
            }
        });
        BasicWebView basicWebView = this.a;
        if (basicWebView != null) {
            addView(basicWebView);
        }
    }

    public void safedk_TJSplitWebView_applyLayoutOption_886aeb1b9e9af34462f201054db820d2(JSONObject p0) {
        setLayoutOption(p0);
        a(getWidth(), getHeight());
    }

    public void safedk_TJSplitWebView_setExitHosts_07216cc690e547da573f6bf288844bd7(JSONArray p0) {
        if (p0 == null) {
            this.f = null;
            return;
        }
        this.f = new HashSet();
        for (int i = 0; i <= p0.length(); i++) {
            String strOptString = p0.optString(i);
            if (strOptString != null) {
                this.f.add(strOptString);
            }
        }
    }

    public void safedk_TJSplitWebView_loadUrl_027a606f3517cd23fc349d4ebbf903ae(String p0) {
        if (this.a != null) {
            this.d = p0;
            this.e = p0;
            TapJoyNetworkBridge.webviewLoadUrl(this.a, p0);
        }
    }

    public String safedk_TJSplitWebView_getLastUrl_e04f5f4a252f6a8f83da23047645089c() {
        return this.e;
    }

    protected void safedk_TJSplitWebView_a_b2f12054ead9d49c8c2ca3ee46a343db() {
        this.g.dismissSplitView(null, null);
    }

    protected void safedk_TJSplitWebView_setLayoutOption_9f59f902251655af961d25b505b40d78(JSONObject p0) {
        if (p0 != null) {
            JSONObject jSONObjectOptJSONObject = p0.optJSONObject("landscape");
            if (jSONObjectOptJSONObject != null) {
                this.c[0] = jSONObjectOptJSONObject.optDouble("width", 0.0d);
                this.c[1] = jSONObjectOptJSONObject.optDouble("height", 0.0d);
                this.c[2] = jSONObjectOptJSONObject.optDouble(TtmlNode.LEFT, 0.0d);
                this.c[3] = jSONObjectOptJSONObject.optDouble("top", 0.0d);
            }
            JSONObject jSONObjectOptJSONObject2 = p0.optJSONObject("portrait");
            if (jSONObjectOptJSONObject2 != null) {
                this.b[0] = jSONObjectOptJSONObject2.optDouble("width", 0.0d);
                this.b[1] = jSONObjectOptJSONObject2.optDouble("height", 0.0d);
                this.b[2] = jSONObjectOptJSONObject2.optDouble(TtmlNode.LEFT, 0.0d);
                this.b[3] = jSONObjectOptJSONObject2.optDouble("top", 0.0d);
            }
        }
    }

    private void safedk_TJSplitWebView_a_f2e4499c0acb467536c3d0c45085971e(int p0, int p1) {
        double[] dArr;
        if (p0 <= p1) {
            dArr = this.b;
        } else {
            dArr = this.c;
        }
        int i = (int) (((double) p0) * dArr[0]);
        int i2 = (int) (((double) p1) * dArr[1]);
        int i3 = (int) (((double) p0) * dArr[2]);
        int i4 = (int) (((double) p1) * dArr[3]);
        int i5 = (p0 - i) - i3;
        int i6 = (p1 - i2) - i4;
        if (i == 0 || i2 == 0) {
            this.a.setVisibility(4);
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
        layoutParams.setMargins(i3, i4, i5, i6);
        this.a.setLayoutParams(layoutParams);
        this.a.setVisibility(0);
    }

    protected void safedk_TJSplitWebView_onMeasure_dd5d5c3bb92d8df57d7929aa8bb7b245(int p0, int p1) {
        a(View.MeasureSpec.getSize(p0), View.MeasureSpec.getSize(p1));
        super.onMeasure(p0, p1);
    }
}
