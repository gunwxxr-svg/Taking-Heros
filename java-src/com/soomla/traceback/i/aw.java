package com.soomla.traceback.i;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.games.GamesStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaCameraBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.keeva.Base64;
import com.soomla.traceback.LocalEventManager;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.tonyodev.fetch.FetchService;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class aw {

    /* JADX INFO: renamed from: ʼॱ, reason: contains not printable characters */
    private static int f1030;

    /* JADX INFO: renamed from: ʽॱ, reason: contains not printable characters */
    private static char[] f1031;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private static int f1032;

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static long f1033;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final String f1034 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final String f1035 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final String f1036 = null;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final String f1037 = null;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static final String f1038 = null;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static final String f1039 = null;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f1040;

    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    private WeakReference<WebView> f1041;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private List<String> f1042;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private List<String> f1043;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private boolean f1044;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private Context f1045;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private String f1046;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private af f1047;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private boolean f1048;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private String f1049;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f1051;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private String f1052;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private boolean f1050 = true;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private Map<WebView, Boolean> f1053 = new WeakHashMap();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw;-><clinit>()V");
            safedk_aw_clinit_94e01ea927d72ef55269f340a6633ea1();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m835(aw awVar) {
        int i = f1032 + 69;
        f1030 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i2 = 38 / 0;
                break;
        }
        return awVar.f1044;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ List m836(aw awVar) {
        int i = f1032 + 87;
        f1030 = i % 128;
        switch (i % 2 != 0 ? '8' : 'V') {
            case 'V':
                return awVar.f1043;
            default:
                List<String> list = awVar.f1043;
                Object obj = null;
                super.hashCode();
                return list;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m837(aw awVar, JSONObject jSONObject) {
        JSONObject jSONObjectM849;
        int i = f1032 + 65;
        f1030 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                jSONObjectM849 = awVar.m849(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                jSONObjectM849 = awVar.m849(jSONObject);
                break;
        }
        int i2 = f1032 + 123;
        f1030 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObjectM849;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ String m841(aw awVar) {
        String str;
        int i = f1032 + 69;
        f1030 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                str = awVar.f1046;
                break;
            default:
                str = awVar.f1046;
                int i2 = 67 / 0;
                break;
        }
        int i3 = f1032 + 109;
        f1030 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ boolean m847(aw awVar) {
        boolean z;
        Object obj = null;
        int i = f1032 + 31;
        f1030 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                z = awVar.f1040;
                super.hashCode();
                break;
            default:
                z = awVar.f1040;
                break;
        }
        int i2 = f1032 + 43;
        f1030 = i2 % 128;
        switch (i2 % 2 != 0 ? '4' : 'Z') {
            case '4':
                super.hashCode();
            default:
                return z;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m848(String str) {
        int i = f1030 + 15;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObjectM838 = m838(str);
        int i2 = f1032 + 9;
        f1030 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObjectM838;
    }

    aw(Context context, af afVar, String str) {
        this.f1045 = context.getApplicationContext();
        this.f1047 = afVar;
        this.f1046 = str;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static JSONObject m838(String str) {
        try {
            switch (str.startsWith(m840(1, 1, (char) 0).intern()) ? (char) 0 : (char) 1) {
                case 0:
                    int i = f1032 + 37;
                    f1030 = i % 128;
                    if (i % 2 != 0) {
                    }
                    String strDecode = URLDecoder.decode(str.substring(1), m840(2, 5, (char) 26555).intern());
                    if (!TextUtils.isEmpty(strDecode)) {
                        return new JSONObject(strDecode);
                    }
                default:
                    JSONObject jSONObject = new JSONObject();
                    int i2 = f1032 + 13;
                    f1030 = i2 % 128;
                    switch (i2 % 2 != 0 ? '%' : (char) 21) {
                        case '%':
                            Object obj = null;
                            super.hashCode();
                            return jSONObject;
                        default:
                            return jSONObject;
                    }
            }
        } catch (Exception e) {
            LogUtils.LogError(m840(7, 22, (char) 63086).intern(), m840(29, 18, (char) 0).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m859(String str) {
        int i = f1032 + 85;
        f1030 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                this.f1052 = str;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                this.f1052 = str;
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final boolean m863() {
        int i = f1030 + 11;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
        boolean z = this.f1048;
        int i2 = f1032 + 51;
        f1030 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c A[PHI: r0
      0x001c: PHI (r0v38 boolean) = (r0v5 boolean), (r0v39 boolean) binds: [B:35:0x0076, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0012. Please report as an issue. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m857(WebView webView) {
        boolean z;
        boolean z2;
        WebView webView2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object[] objArr = null;
        if (webView != null) {
            int i = f1032 + 109;
            f1030 = i % 128;
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    z = this.f1048;
                    if (this.f1041 == null) {
                        webView2 = null;
                        z3 = z;
                    } else {
                        z2 = z;
                        webView2 = this.f1041.get();
                        z3 = z2;
                    }
                    break;
                default:
                    z = this.f1048;
                    WeakReference<WebView> weakReference = this.f1041;
                    int length = objArr.length;
                    if (weakReference != null) {
                        z2 = z;
                        webView2 = this.f1041.get();
                        z3 = z2;
                    } else {
                        webView2 = null;
                        z3 = z;
                    }
                    break;
            }
            if (webView2 != null) {
                int i2 = f1032 + 13;
                f1030 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        z4 = true;
                        break;
                    default:
                        z4 = true;
                        break;
                }
            } else {
                z4 = false;
            }
            if (!z4) {
                this.f1041 = new WeakReference<>(webView);
                int i3 = f1030 + 73;
                f1032 = i3 % 128;
                switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        z5 = true;
                        break;
                    default:
                        z5 = true;
                        break;
                }
            } else {
                z5 = z3;
            }
            if (z5) {
                switch (!this.f1053.containsKey(webView) ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        this.f1053.put(webView, Boolean.valueOf(m851(webView)));
                        if (this.f1051) {
                            m842(webView);
                        }
                        mo805(webView);
                        break;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x00b6. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean m851(WebView webView) {
        WebViewClient value;
        int i;
        switch (webView != null ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f1030 + 7;
                f1032 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                switch (Build.VERSION.SDK_INT >= 26 ? (char) 1 : (char) 0) {
                    default:
                        int i3 = f1032 + 27;
                        f1030 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        switch (this.f1047.m638() ? '\t' : (char) 19) {
                            case '\t':
                                value = webView.getWebViewClient();
                                break;
                        }
                        if (m852(value)) {
                            webView.setWebViewClient(new as(value, this.f1046) { // from class: com.soomla.traceback.i.aw.4

                                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                                private static int f1054;

                                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                                private static char[] f1055;

                                /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                                private static long f1056;

                                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                                private static int f1057;

                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                private boolean f1058 = false;

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private boolean f1059 = false;

                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private boolean f1061 = false;

                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private String f1060 = null;

                                static {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$4;-><clinit>()V");
                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$4;-><clinit>()V");
                                        safedk_aw$4_clinit_c9f44a6f413addfdd844a45d2a25df26();
                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$4;-><clinit>()V");
                                    }
                                }

                                public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                                    if (p1 == null) {
                                        return;
                                    }
                                    BrandSafetyUtils.detectAdClick(p1, "com.soomla");
                                    SoomlaCameraBridge.activityStartActivity(p0, p1);
                                }

                                public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
                                }

                                public static Intent safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(Intent p0) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSelector()Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.getSelector();
                                }

                                public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                                }

                                public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
                                }

                                static void safedk_aw$4_clinit_c9f44a6f413addfdd844a45d2a25df26() {
                                    f1054 = 0;
                                    f1057 = 1;
                                    f1056 = 4731054232704814729L;
                                    f1055 = new char[]{'S', 36550, 7517, 43990, 14952, 51436, 22294, 58856, 29741, 691, 37132, 8074, 44553, 15490, 52018, 23150, 59619, 30573, 1479, 37957, 8913, 45391, 63128, 30758, 60349, 23849, 52363, 15952, 41346, 4876, 33461, 62563, 26601, 59758, 22736, 51791, 15814, 44169, 7737, 33189, 62221, 25218, 54284, 18308, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 702, 37172, 8115, 44557, 15506, 51995, 23105, 59641, 30583, 1483, 37976, 8924, 45400, 16290, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 674, 37170, 8076, 44569, 15513, 51994, 23112, 59622, 30588, 1488, 37977, 8925, 45401, 16291, 52762, 23722, 60173, 31142, 2076, 38557, 9697, 46183, 17145, 53575, 24449, 60931, 31890, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 674, 37170, 8076, 44569, 15513, 51994, 23112, 59622, 30588, 1488, 37977, 8925, 45401, 16291, 52762, 23722, 60173, 31142, 2076, 38557, 9697, 46183, 17145, 53575, 24449, 60928, 31890, 24441, 53759, 17006, 62705, 25939, 38876, 2122, 47753, 11065, 23975, 52790, 16542, 61722, 25497, 37960, 1404, 47081, 10357, 23263, 52052, 32195, 61015, 24743, 37241, 898, 46123, 9917, 22332, 51639, 31452, 60244, 7619, 36477, 21942, 56115, 18602, 65120, 28560, 40214, 647, 45080, 8690, 22381, 50411, 18968, 64475, 26962, 40644, 4005, 48438, 8873, 20485, 49616, 30464, 58520, 27235, 39926, 2404, 48855, 11358, 24018, 49984, 28735, 57781, 5917, 33948, 2584, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 702, 37162, 8070, 44546, 15520, 51980, 23147, 59609, 30583, 1511, 37971, 8896, 45400, 16308, 52769, 23737, 60173, 31144, 2049, 38547, 9714, 46205, 17138, 53586, 1810, 35230, 6658, 44164, 15669, 53173, 20607, 58083, 29460, 's', 36605, 7536, 44024, 14917, 51400, 's', 36605, 7536, 44024, 14917, 51407, 's', 36605, 7536, 44024, 14917, 51404, 62045, 31955, 61278, 22998, 51307, 15072, ':', 's', 36605, 7536, 44024, 14917, 51401, 's', 36605, 7536, 44016, 14917, 51404, 41687, 11353, 49108, 2388, 39137, 27243, 's', 36605, 7536, 44016, 14917, 51406, 's', 36605, 7536, 44016, 14917, 51401, 55158, 23038, 51824, 'E', 36603, 7520, 44020, 14934, 51341, 22357, 58829, 29741, 688, 37166, 8074, 44546, 15506, 52062, 23140, 59644, 30576, 1473, 37952, 8852, 45399, 16309, 52768, 23734, 60251, 31178};
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public void onLoadResource(WebView view, String url) {
                                    super.onLoadResource(view, url);
                                    CreativeInfoManager.onResourceLoaded("com.soomla", view, url);
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public final void onPageFinished(WebView webView2, String str) {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                                    SoomlaNetworkBridge.webViewOnPageFinished(webView2, str);
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                                    safedk_aw$4_onPageFinished_63373e6a8cd5fc04f2af9e3d2545bead(webView2, str);
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                                    return CreativeInfoManager.onWebViewResponse("com.soomla", url, super.shouldInterceptRequest(view, url));
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                                    int i4 = f1057 + 77;
                                    f1054 = i4 % 128;
                                    if (i4 % 2 != 0) {
                                    }
                                    super.onPageStarted(webView2, str, bitmap);
                                    try {
                                        this.f1059 = true;
                                        aw.this.mo805(webView2);
                                        int i5 = f1057 + 19;
                                        f1054 = i5 % 128;
                                        switch (i5 % 2 == 0 ? (char) 0 : (char) 1) {
                                            case 0:
                                                break;
                                            default:
                                                Object[] objArr = null;
                                                int length = objArr.length;
                                                break;
                                        }
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(22, 22, (char) 63197).intern(), th, false);
                                    }
                                }

                                public void safedk_aw$4_onPageFinished_63373e6a8cd5fc04f2af9e3d2545bead(WebView p0, String p1) {
                                    super.onPageFinished(p0, p1);
                                    try {
                                        aw.this.mo805(p0);
                                        this.f1059 = false;
                                        this.f1058 = false;
                                        this.f1061 = true;
                                        switch (this.f1060 != null ? (char) 0 : (char) 1) {
                                            default:
                                                int i4 = f1054 + 67;
                                                f1057 = i4 % 128;
                                                if (i4 % 2 == 0) {
                                                }
                                                this.f1060 = p0.getOriginalUrl();
                                            case 0:
                                                int i5 = f1054 + 29;
                                                f1057 = i5 % 128;
                                                switch (i5 % 2 == 0 ? (char) 31 : 'C') {
                                                    case 'C':
                                                        break;
                                                    default:
                                                        Object obj = null;
                                                        super.hashCode();
                                                        break;
                                                }
                                                break;
                                        }
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(44, 23, (char) 0).intern(), th, false);
                                    }
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                                    boolean z;
                                    try {
                                        if (m866(webView2, str)) {
                                            int i4 = f1054 + 77;
                                            f1057 = i4 % 128;
                                            if (i4 % 2 == 0) {
                                                int i5 = 7 / 0;
                                                switch (getWrappedWebViewClient() instanceof as ? (char) 1 : (char) 0) {
                                                    case 0:
                                                        return true;
                                                }
                                            }
                                            if (!(getWrappedWebViewClient() instanceof as)) {
                                                return true;
                                            }
                                            return getWrappedWebViewClient().shouldOverrideUrlLoading(webView2, str);
                                        }
                                        m869(webView2, str);
                                        if (!m812()) {
                                            switch (!aw.m835(aw.this) ? '>' : 'N') {
                                                case '>':
                                                    break;
                                                default:
                                                    return m868(webView2, str);
                                            }
                                        }
                                        if (super.shouldOverrideUrlLoading(webView2, str)) {
                                            z = false;
                                        } else {
                                            int i6 = f1054 + 113;
                                            f1057 = i6 % 128;
                                            if (i6 % 2 == 0) {
                                            }
                                            int i7 = f1054 + 19;
                                            f1057 = i7 % 128;
                                            z = i7 % 2 == 0 ? true : true;
                                        }
                                        this.f1058 = z;
                                        return !z;
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(67, 36, (char) 0).intern(), th, false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
                                
                                    if (m866(r8, r0) != false) goto L7;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                @android.support.annotation.RequiresApi(api = 24)
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final boolean shouldOverrideUrlLoading(android.webkit.WebView r8, android.webkit.WebResourceRequest r9) {
                                    /*
                                        Method dump skipped, instruction units count: 236
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.aw.AnonymousClass4.shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
                                }

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private boolean m868(WebView webView2, String str) {
                                    try {
                                        Context context = webView2.getContext();
                                        this.f1058 = false;
                                        try {
                                            Intent uri = Intent.parseUri(str, 1);
                                            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(uri, m865(139, 33, (char) 24344).intern());
                                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(uri, null);
                                            Intent intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a = safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(uri);
                                            switch (intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a != null ? (char) 1 : (char) 0) {
                                                case 0:
                                                    break;
                                                default:
                                                    int i4 = f1057 + 109;
                                                    f1054 = i4 % 128;
                                                    switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
                                                        case 0:
                                                            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, m865(139, 33, (char) 24344).intern());
                                                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, null);
                                                            break;
                                                        default:
                                                            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, m865(8637, 60, (char) 24344).intern());
                                                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, null);
                                                            break;
                                                    }
                                                    break;
                                            }
                                            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(uri, m865(172, 34, (char) 21973).intern(), context.getPackageName());
                                            try {
                                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
                                                int i5 = f1054 + 113;
                                                f1057 = i5 % 128;
                                                if (i5 % 2 == 0) {
                                                }
                                                return true;
                                            } catch (ActivityNotFoundException e) {
                                                return false;
                                            }
                                        } catch (Exception e2) {
                                            return false;
                                        }
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(206, 33, (char) 0).intern(), th, false);
                                        return false;
                                    }
                                }

                                /* JADX WARN: Code duplicated, block: B:18:0x003d  */
                                /* JADX WARN: Code duplicated, block: B:25:0x005b  */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private void m869(WebView webView2, String str) {
                                    Object[] objArr = null;
                                    Object[] objArr2 = 0;
                                    switch (aw.m847(aw.this) ? (char) 1 : (char) 0) {
                                        case 1:
                                            int i4 = f1057 + 63;
                                            f1054 = i4 % 128;
                                            if (i4 % 2 != 0) {
                                            }
                                            if (!aw.this.m864()) {
                                                int i5 = f1057 + 125;
                                                f1054 = i5 % 128;
                                                switch (i5 % 2 != 0 ? '5' : '7') {
                                                    case '5':
                                                        String str2 = this.f1060;
                                                        int length = (objArr2 == true ? 1 : 0).length;
                                                        if (str2 == null) {
                                                            this.f1060 = webView2.getOriginalUrl();
                                                        }
                                                        break;
                                                    default:
                                                        if (this.f1060 == null) {
                                                            this.f1060 = webView2.getOriginalUrl();
                                                        }
                                                        break;
                                                }
                                            }
                                            if (aw.m836(aw.this) == null) {
                                                m867(webView2, str, m870(webView2));
                                                break;
                                            } else {
                                                switch (aw.m836(aw.this).isEmpty() ? (char) 1 : (char) 0) {
                                                    case 0:
                                                        Iterator it = aw.m836(aw.this).iterator();
                                                        do {
                                                            switch (it.hasNext() ? (char) 0 : (char) 1) {
                                                                case 0:
                                                                    int i6 = f1057 + 73;
                                                                    f1054 = i6 % 128;
                                                                    if (i6 % 2 != 0) {
                                                                    }
                                                                    break;
                                                                default:
                                                                    break;
                                                            }
                                                        } while (!str.startsWith((String) it.next()));
                                                        int i7 = f1054 + 75;
                                                        f1057 = i7 % 128;
                                                        if (i7 % 2 != 0) {
                                                            m867(webView2, str, m870(webView2));
                                                        } else {
                                                            m867(webView2, str, m870(webView2));
                                                            int length2 = objArr.length;
                                                        }
                                                        break;
                                                    default:
                                                        m867(webView2, str, m870(webView2));
                                                        break;
                                                }
                                            }
                                            break;
                                    }
                                    this.f1061 = true;
                                    this.f1059 = false;
                                }

                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private boolean m870(WebView webView2) {
                                    switch (!this.f1058 ? (char) 0 : (char) 1) {
                                        case 1:
                                            return true;
                                        default:
                                            int i4 = f1054 + 45;
                                            f1057 = i4 % 128;
                                            if (i4 % 2 == 0) {
                                            }
                                            if (this.f1059 && this.f1061) {
                                                return true;
                                            }
                                            if (webView2.getOriginalUrl() == null) {
                                                return false;
                                            }
                                            int i5 = f1054 + 103;
                                            f1057 = i5 % 128;
                                            if (i5 % 2 == 0) {
                                            }
                                            switch (this.f1060 != null ? (char) 0 : (char) 1) {
                                                case 0:
                                                    int i6 = f1054 + 3;
                                                    f1057 = i6 % 128;
                                                    if (i6 % 2 != 0) {
                                                        return !webView2.getOriginalUrl().equals(this.f1060);
                                                    }
                                                    int i7 = 46 / 0;
                                                    switch (!webView2.getOriginalUrl().equals(this.f1060) ? (char) 0 : (char) 1) {
                                                        case 1:
                                                            return false;
                                                        default:
                                                            return true;
                                                    }
                                                default:
                                                    return false;
                                            }
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:10:0x006e, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.AnonymousClass4.f1057 + 37;
                                    com.soomla.traceback.i.aw.AnonymousClass4.f1054 = r0 % 128;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:11:0x0078, code lost:
                                
                                    if ((r0 % 2) == 0) goto L15;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:12:0x007a, code lost:
                                
                                    r8.f1062.mo805(r9);
                                    r0 = null;
                                    r0 = r0.length;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
                                
                                    return true;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
                                
                                    r8.f1062.mo805(r9);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:17:0x0097, code lost:
                                
                                    if (r3.equals(m865(254, 6, 0).intern()) == false) goto L52;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
                                
                                    r0 = '%';
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
                                
                                    switch(r0) {
                                        case 18: goto L32;
                                        default: goto L20;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.AnonymousClass4.f1057 + 25;
                                    com.soomla.traceback.i.aw.AnonymousClass4.f1054 = r0 % 128;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:21:0x00a8, code lost:
                                
                                    if ((r0 % 2) == 0) goto L50;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:22:0x00aa, code lost:
                                
                                    r0 = 0;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:23:0x00ab, code lost:
                                
                                    switch(r0) {
                                        case 1: goto L27;
                                        default: goto L24;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
                                
                                    r8.f1060 = r9.getOriginalUrl();
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                    r2 = r8.f1062.mo800();
                                    r3 = null;
                                    super.hashCode();
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
                                
                                    if (r2 == false) goto L31;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
                                
                                    r8.f1062.m861(r0, r9, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:27:0x00ce, code lost:
                                
                                    r8.f1060 = r9.getOriginalUrl();
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:28:0x00de, code lost:
                                
                                    if (r8.f1062.mo800() == false) goto L30;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:29:0x00e0, code lost:
                                
                                    r2 = 1;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:30:0x00e1, code lost:
                                
                                    switch(r2) {
                                        case 1: goto L26;
                                        default: goto L31;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:31:0x00e4, code lost:
                                
                                    com.soomla.traceback.i.aw.m845(r8.f1062, r0, r9, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:33:0x00fc, code lost:
                                
                                    if (r3.equals(m865(260, 6, 0).intern()) == false) goto L53;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:34:0x00fe, code lost:
                                
                                    r0 = 'A';
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:35:0x0100, code lost:
                                
                                    switch(r0) {
                                        case 29: goto L40;
                                        default: goto L36;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:36:0x0103, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.AnonymousClass4.f1054 + 31;
                                    com.soomla.traceback.i.aw.AnonymousClass4.f1057 = r0 % 128;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:37:0x010d, code lost:
                                
                                    if ((r0 % 2) != 0) goto L39;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:38:0x010f, code lost:
                                
                                    com.soomla.traceback.i.aw.m846(r8.f1062, com.soomla.traceback.i.aw.m848(r4), r9, r8, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                    r0 = null;
                                    r0 = r0.length;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:39:0x0120, code lost:
                                
                                    com.soomla.traceback.i.aw.m846(r8.f1062, com.soomla.traceback.i.aw.m848(r4), r9, r8, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x0140, code lost:
                                
                                    if (r3.equals(m865(266, 6, 61998).intern()) == false) goto L43;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x0142, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                    r0.remove(com.soomla.traceback.i.bb.f1216);
                                    com.soomla.traceback.LocalEventManager.post(r9.getContext().getApplicationContext(), new java.lang.StringBuilder().append(com.soomla.traceback.i.bb.f1187).append(m865(272, 1, 0).intern()).append(com.soomla.traceback.i.aw.m841(r8.f1062)).toString(), com.soomla.traceback.i.aw.m837(r8.f1062, r0), r9, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x019e, code lost:
                                
                                    if (r3.equals(m865(273, 6, 0).intern()) == false) goto L13;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01a0, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                    com.soomla.traceback.i.bo.m979(r0.optString(m865(com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor.MODULE_VERSION, 6, 0).intern()), r0.optString(m865(285, 6, 41636).intern()), r0.optString(m865(291, 6, 0).intern()), r0.optString(m865(297, 6, 0).intern()));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01f6, code lost:
                                
                                    if (r10.startsWith(m865(9468, 7, 1907).intern()) != false) goto L8;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fa, code lost:
                                
                                    r0 = 1;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:52:0x0200, code lost:
                                
                                    r0 = 18;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:53:0x0204, code lost:
                                
                                    r0 = 29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
                                
                                    return false;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
                                
                                    if (r10.startsWith(m865(239, 9, 1907).intern()) != false) goto L8;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
                                
                                    r0 = r10.substring(r10.indexOf(m865(239, 9, 1907).intern()) + m865(239, 9, 1907).intern().length());
                                    r3 = r0.substring(0, r0.indexOf(63));
                                    r4 = r0.substring(r0.indexOf(63) + 1);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:9:0x006c, code lost:
                                
                                    if (r3.equals(m865(248, 6, 0).intern()) == false) goto L16;
                                 */
                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                private boolean m866(android.webkit.WebView r9, java.lang.String r10) {
                                    /*
                                        Method dump skipped, instruction units count: 550
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.aw.AnonymousClass4.m866(android.webkit.WebView, java.lang.String):boolean");
                                }

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private void m867(WebView webView2, String str, boolean z) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put(bb.f1192, str);
                                        jSONObject.put(bb.f1211, m865(303, 3, (char) 55041).intern());
                                        jSONObject.put(bb.f1228, webView2.getOriginalUrl());
                                        switch (z ? (char) 4 : 'W') {
                                            case 'W':
                                                break;
                                            default:
                                                int i4 = f1057 + 5;
                                                f1054 = i4 % 128;
                                                switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                                                    case 1:
                                                        jSONObject.put(bb.f1229, false);
                                                        break;
                                                    default:
                                                        jSONObject.put(bb.f1229, true);
                                                        break;
                                                }
                                                break;
                                        }
                                    } catch (JSONException e) {
                                        LogUtils.LogError(m865(0, 22, (char) 0).intern(), new StringBuilder().append(m865(306, 27, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
                                    }
                                    aw.m846(aw.this, jSONObject, webView2, this, aw.m839((View) webView2));
                                    int i5 = f1057 + 85;
                                    f1054 = i5 % 128;
                                    if (i5 % 2 != 0) {
                                    }
                                }

                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                private static String m865(int i4, int i5, char c) {
                                    int i6 = 0;
                                    int i7 = f1054 + 87;
                                    f1057 = i7 % 128;
                                    if (i7 % 2 == 0) {
                                    }
                                    char[] cArr = new char[i5];
                                    int i8 = f1054 + 119;
                                    f1057 = i8 % 128;
                                    switch (i8 % 2 == 0 ? (char) 0 : (char) 1) {
                                    }
                                    while (true) {
                                        switch (i6 < i5 ? (char) 0 : (char) 1) {
                                            case 0:
                                                cArr[i6] = (char) ((((long) f1055[i4 + i6]) ^ (((long) i6) * f1056)) ^ ((long) c));
                                                i6++;
                                                break;
                                            default:
                                                return new String(cArr);
                                        }
                                    }
                                }
                            });
                            i = f1032 + 73;
                            f1030 = i % 128;
                            switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                            }
                        }
                        return true;
                    case 0:
                        ObjectField<WebViewClient> objectFieldM1017 = bs.m1017(webView, this.f1047);
                        switch (objectFieldM1017 == null ? (char) 4 : '\r') {
                            case '\r':
                                value = objectFieldM1017.getValue();
                                break;
                            default:
                                int i4 = f1030 + 55;
                                f1032 = i4 % 128;
                                if (i4 % 2 == 0) {
                                }
                                bo.m979(m840(7, 22, (char) 63086).intern(), m840(47, 27, (char) 0).intern(), m840(74, 9, (char) 1246).intern(), null);
                                return false;
                        }
                        if (m852(value)) {
                            webView.setWebViewClient(new as(value, this.f1046) { // from class: com.soomla.traceback.i.aw.4

                                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                                private static int f1054;

                                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                                private static char[] f1055;

                                /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                                private static long f1056;

                                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                                private static int f1057;

                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                private boolean f1058 = false;

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private boolean f1059 = false;

                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private boolean f1061 = false;

                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private String f1060 = null;

                                static {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$4;-><clinit>()V");
                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$4;-><clinit>()V");
                                        safedk_aw$4_clinit_c9f44a6f413addfdd844a45d2a25df26();
                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$4;-><clinit>()V");
                                    }
                                }

                                public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                                    if (p1 == null) {
                                        return;
                                    }
                                    BrandSafetyUtils.detectAdClick(p1, "com.soomla");
                                    SoomlaCameraBridge.activityStartActivity(p0, p1);
                                }

                                public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
                                }

                                public static Intent safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(Intent p0) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSelector()Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.getSelector();
                                }

                                public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                                }

                                public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
                                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
                                }

                                static void safedk_aw$4_clinit_c9f44a6f413addfdd844a45d2a25df26() {
                                    f1054 = 0;
                                    f1057 = 1;
                                    f1056 = 4731054232704814729L;
                                    f1055 = new char[]{'S', 36550, 7517, 43990, 14952, 51436, 22294, 58856, 29741, 691, 37132, 8074, 44553, 15490, 52018, 23150, 59619, 30573, 1479, 37957, 8913, 45391, 63128, 30758, 60349, 23849, 52363, 15952, 41346, 4876, 33461, 62563, 26601, 59758, 22736, 51791, 15814, 44169, 7737, 33189, 62221, 25218, 54284, 18308, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 702, 37172, 8115, 44557, 15506, 51995, 23105, 59641, 30583, 1483, 37976, 8924, 45400, 16290, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 674, 37170, 8076, 44569, 15513, 51994, 23112, 59622, 30588, 1488, 37977, 8925, 45401, 16291, 52762, 23722, 60173, 31142, 2076, 38557, 9697, 46183, 17145, 53575, 24449, 60931, 31890, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 674, 37170, 8076, 44569, 15513, 51994, 23112, 59622, 30588, 1488, 37977, 8925, 45401, 16291, 52762, 23722, 60173, 31142, 2076, 38557, 9697, 46183, 17145, 53575, 24449, 60928, 31890, 24441, 53759, 17006, 62705, 25939, 38876, 2122, 47753, 11065, 23975, 52790, 16542, 61722, 25497, 37960, 1404, 47081, 10357, 23263, 52052, 32195, 61015, 24743, 37241, 898, 46123, 9917, 22332, 51639, 31452, 60244, 7619, 36477, 21942, 56115, 18602, 65120, 28560, 40214, 647, 45080, 8690, 22381, 50411, 18968, 64475, 26962, 40644, 4005, 48438, 8873, 20485, 49616, 30464, 58520, 27235, 39926, 2404, 48855, 11358, 24018, 49984, 28735, 57781, 5917, 33948, 2584, 'E', 36603, 7520, 44020, 14934, 51341, 22367, 58833, 29800, 702, 37162, 8070, 44546, 15520, 51980, 23147, 59609, 30583, 1511, 37971, 8896, 45400, 16308, 52769, 23737, 60173, 31144, 2049, 38547, 9714, 46205, 17138, 53586, 1810, 35230, 6658, 44164, 15669, 53173, 20607, 58083, 29460, 's', 36605, 7536, 44024, 14917, 51400, 's', 36605, 7536, 44024, 14917, 51407, 's', 36605, 7536, 44024, 14917, 51404, 62045, 31955, 61278, 22998, 51307, 15072, ':', 's', 36605, 7536, 44024, 14917, 51401, 's', 36605, 7536, 44016, 14917, 51404, 41687, 11353, 49108, 2388, 39137, 27243, 's', 36605, 7536, 44016, 14917, 51406, 's', 36605, 7536, 44016, 14917, 51401, 55158, 23038, 51824, 'E', 36603, 7520, 44020, 14934, 51341, 22357, 58829, 29741, 688, 37166, 8074, 44546, 15506, 52062, 23140, 59644, 30576, 1473, 37952, 8852, 45399, 16309, 52768, 23734, 60251, 31178};
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public void onLoadResource(WebView view, String url) {
                                    super.onLoadResource(view, url);
                                    CreativeInfoManager.onResourceLoaded("com.soomla", view, url);
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public final void onPageFinished(WebView webView2, String str) {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                                    SoomlaNetworkBridge.webViewOnPageFinished(webView2, str);
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                                    safedk_aw$4_onPageFinished_63373e6a8cd5fc04f2af9e3d2545bead(webView2, str);
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$4;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                                    return CreativeInfoManager.onWebViewResponse("com.soomla", url, super.shouldInterceptRequest(view, url));
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                                    int i5 = f1057 + 77;
                                    f1054 = i5 % 128;
                                    if (i5 % 2 != 0) {
                                    }
                                    super.onPageStarted(webView2, str, bitmap);
                                    try {
                                        this.f1059 = true;
                                        aw.this.mo805(webView2);
                                        int i6 = f1057 + 19;
                                        f1054 = i6 % 128;
                                        switch (i6 % 2 == 0 ? (char) 0 : (char) 1) {
                                            case 0:
                                                break;
                                            default:
                                                Object[] objArr = null;
                                                int length = objArr.length;
                                                break;
                                        }
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(22, 22, (char) 63197).intern(), th, false);
                                    }
                                }

                                public void safedk_aw$4_onPageFinished_63373e6a8cd5fc04f2af9e3d2545bead(WebView p0, String p1) {
                                    super.onPageFinished(p0, p1);
                                    try {
                                        aw.this.mo805(p0);
                                        this.f1059 = false;
                                        this.f1058 = false;
                                        this.f1061 = true;
                                        switch (this.f1060 != null ? (char) 0 : (char) 1) {
                                            default:
                                                int i5 = f1054 + 67;
                                                f1057 = i5 % 128;
                                                if (i5 % 2 == 0) {
                                                }
                                                this.f1060 = p0.getOriginalUrl();
                                            case 0:
                                                int i6 = f1054 + 29;
                                                f1057 = i6 % 128;
                                                switch (i6 % 2 == 0 ? (char) 31 : 'C') {
                                                    case 'C':
                                                        break;
                                                    default:
                                                        Object obj = null;
                                                        super.hashCode();
                                                        break;
                                                }
                                                break;
                                        }
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(44, 23, (char) 0).intern(), th, false);
                                    }
                                }

                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                                    boolean z;
                                    try {
                                        if (m866(webView2, str)) {
                                            int i5 = f1054 + 77;
                                            f1057 = i5 % 128;
                                            if (i5 % 2 == 0) {
                                                int i6 = 7 / 0;
                                                switch (getWrappedWebViewClient() instanceof as ? (char) 1 : (char) 0) {
                                                    case 0:
                                                        return true;
                                                }
                                            }
                                            if (!(getWrappedWebViewClient() instanceof as)) {
                                                return true;
                                            }
                                            return getWrappedWebViewClient().shouldOverrideUrlLoading(webView2, str);
                                        }
                                        m869(webView2, str);
                                        if (!m812()) {
                                            switch (!aw.m835(aw.this) ? '>' : 'N') {
                                                case '>':
                                                    break;
                                                default:
                                                    return m868(webView2, str);
                                            }
                                        }
                                        if (super.shouldOverrideUrlLoading(webView2, str)) {
                                            z = false;
                                        } else {
                                            int i7 = f1054 + 113;
                                            f1057 = i7 % 128;
                                            if (i7 % 2 == 0) {
                                            }
                                            int i8 = f1054 + 19;
                                            f1057 = i8 % 128;
                                            z = i8 % 2 == 0 ? true : true;
                                        }
                                        this.f1058 = z;
                                        return !z;
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(67, 36, (char) 0).intern(), th, false);
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
                                
                                    if (m866(r8, r0) != false) goto L7;
                                 */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.soomla.traceback.i.as, android.webkit.WebViewClient
                                @android.support.annotation.RequiresApi(api = 24)
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final boolean shouldOverrideUrlLoading(android.webkit.WebView r8, android.webkit.WebResourceRequest r9) {
                                    /*
                                        Method dump skipped, instruction units count: 236
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.aw.AnonymousClass4.shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
                                }

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private boolean m868(WebView webView2, String str) {
                                    try {
                                        Context context = webView2.getContext();
                                        this.f1058 = false;
                                        try {
                                            Intent uri = Intent.parseUri(str, 1);
                                            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(uri, m865(139, 33, (char) 24344).intern());
                                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(uri, null);
                                            Intent intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a = safedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a(uri);
                                            switch (intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a != null ? (char) 1 : (char) 0) {
                                                case 0:
                                                    break;
                                                default:
                                                    int i5 = f1057 + 109;
                                                    f1054 = i5 % 128;
                                                    switch (i5 % 2 != 0 ? (char) 1 : (char) 0) {
                                                        case 0:
                                                            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, m865(139, 33, (char) 24344).intern());
                                                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, null);
                                                            break;
                                                        default:
                                                            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, m865(8637, 60, (char) 24344).intern());
                                                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intentSafedk_Intent_getSelector_de1cf3b19d52eb7a24c294d456d9589a, null);
                                                            break;
                                                    }
                                                    break;
                                            }
                                            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(uri, m865(172, 34, (char) 21973).intern(), context.getPackageName());
                                            try {
                                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
                                                int i6 = f1054 + 113;
                                                f1057 = i6 % 128;
                                                if (i6 % 2 == 0) {
                                                }
                                                return true;
                                            } catch (ActivityNotFoundException e) {
                                                return false;
                                            }
                                        } catch (Exception e2) {
                                            return false;
                                        }
                                    } catch (Throwable th) {
                                        bo.m976(m865(0, 22, (char) 0).intern(), m865(206, 33, (char) 0).intern(), th, false);
                                        return false;
                                    }
                                }

                                /* JADX WARN: Code duplicated, block: B:18:0x003d  */
                                /* JADX WARN: Code duplicated, block: B:25:0x005b  */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private void m869(WebView webView2, String str) {
                                    Object[] objArr = null;
                                    Object[] objArr2 = 0;
                                    switch (aw.m847(aw.this) ? (char) 1 : (char) 0) {
                                        case 1:
                                            int i5 = f1057 + 63;
                                            f1054 = i5 % 128;
                                            if (i5 % 2 != 0) {
                                            }
                                            if (!aw.this.m864()) {
                                                int i6 = f1057 + 125;
                                                f1054 = i6 % 128;
                                                switch (i6 % 2 != 0 ? '5' : '7') {
                                                    case '5':
                                                        String str2 = this.f1060;
                                                        int length = (objArr2 == true ? 1 : 0).length;
                                                        if (str2 == null) {
                                                            this.f1060 = webView2.getOriginalUrl();
                                                        }
                                                        break;
                                                    default:
                                                        if (this.f1060 == null) {
                                                            this.f1060 = webView2.getOriginalUrl();
                                                        }
                                                        break;
                                                }
                                            }
                                            if (aw.m836(aw.this) == null) {
                                                m867(webView2, str, m870(webView2));
                                                break;
                                            } else {
                                                switch (aw.m836(aw.this).isEmpty() ? (char) 1 : (char) 0) {
                                                    case 0:
                                                        Iterator it = aw.m836(aw.this).iterator();
                                                        do {
                                                            switch (it.hasNext() ? (char) 0 : (char) 1) {
                                                                case 0:
                                                                    int i7 = f1057 + 73;
                                                                    f1054 = i7 % 128;
                                                                    if (i7 % 2 != 0) {
                                                                    }
                                                                    break;
                                                                default:
                                                                    break;
                                                            }
                                                        } while (!str.startsWith((String) it.next()));
                                                        int i8 = f1054 + 75;
                                                        f1057 = i8 % 128;
                                                        if (i8 % 2 != 0) {
                                                            m867(webView2, str, m870(webView2));
                                                        } else {
                                                            m867(webView2, str, m870(webView2));
                                                            int length2 = objArr.length;
                                                        }
                                                        break;
                                                    default:
                                                        m867(webView2, str, m870(webView2));
                                                        break;
                                                }
                                            }
                                            break;
                                    }
                                    this.f1061 = true;
                                    this.f1059 = false;
                                }

                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private boolean m870(WebView webView2) {
                                    switch (!this.f1058 ? (char) 0 : (char) 1) {
                                        case 1:
                                            return true;
                                        default:
                                            int i5 = f1054 + 45;
                                            f1057 = i5 % 128;
                                            if (i5 % 2 == 0) {
                                            }
                                            if (this.f1059 && this.f1061) {
                                                return true;
                                            }
                                            if (webView2.getOriginalUrl() == null) {
                                                return false;
                                            }
                                            int i6 = f1054 + 103;
                                            f1057 = i6 % 128;
                                            if (i6 % 2 == 0) {
                                            }
                                            switch (this.f1060 != null ? (char) 0 : (char) 1) {
                                                case 0:
                                                    int i7 = f1054 + 3;
                                                    f1057 = i7 % 128;
                                                    if (i7 % 2 != 0) {
                                                        return !webView2.getOriginalUrl().equals(this.f1060);
                                                    }
                                                    int i8 = 46 / 0;
                                                    switch (!webView2.getOriginalUrl().equals(this.f1060) ? (char) 0 : (char) 1) {
                                                        case 1:
                                                            return false;
                                                        default:
                                                            return true;
                                                    }
                                                default:
                                                    return false;
                                            }
                                    }
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:10:0x006e, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.AnonymousClass4.f1057 + 37;
                                    com.soomla.traceback.i.aw.AnonymousClass4.f1054 = r0 % 128;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:11:0x0078, code lost:
                                
                                    if ((r0 % 2) == 0) goto L15;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:12:0x007a, code lost:
                                
                                    r8.f1062.mo805(r9);
                                    r0 = null;
                                    r0 = r0.length;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:14:0x0082, code lost:
                                
                                    return true;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
                                
                                    r8.f1062.mo805(r9);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:17:0x0097, code lost:
                                
                                    if (r3.equals(m865(254, 6, 0).intern()) == false) goto L52;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
                                
                                    r0 = '%';
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
                                
                                    switch(r0) {
                                        case 18: goto L32;
                                        default: goto L20;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.AnonymousClass4.f1057 + 25;
                                    com.soomla.traceback.i.aw.AnonymousClass4.f1054 = r0 % 128;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:21:0x00a8, code lost:
                                
                                    if ((r0 % 2) == 0) goto L50;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:22:0x00aa, code lost:
                                
                                    r0 = 0;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:23:0x00ab, code lost:
                                
                                    switch(r0) {
                                        case 1: goto L27;
                                        default: goto L24;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
                                
                                    r8.f1060 = r9.getOriginalUrl();
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                    r2 = r8.f1062.mo800();
                                    r3 = null;
                                    super.hashCode();
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
                                
                                    if (r2 == false) goto L31;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:26:0x00c4, code lost:
                                
                                    r8.f1062.m861(r0, r9, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:27:0x00ce, code lost:
                                
                                    r8.f1060 = r9.getOriginalUrl();
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:28:0x00de, code lost:
                                
                                    if (r8.f1062.mo800() == false) goto L30;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:29:0x00e0, code lost:
                                
                                    r2 = 1;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:30:0x00e1, code lost:
                                
                                    switch(r2) {
                                        case 1: goto L26;
                                        default: goto L31;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:31:0x00e4, code lost:
                                
                                    com.soomla.traceback.i.aw.m845(r8.f1062, r0, r9, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:33:0x00fc, code lost:
                                
                                    if (r3.equals(m865(260, 6, 0).intern()) == false) goto L53;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:34:0x00fe, code lost:
                                
                                    r0 = 'A';
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:35:0x0100, code lost:
                                
                                    switch(r0) {
                                        case 29: goto L40;
                                        default: goto L36;
                                    };
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:36:0x0103, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.AnonymousClass4.f1054 + 31;
                                    com.soomla.traceback.i.aw.AnonymousClass4.f1057 = r0 % 128;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:37:0x010d, code lost:
                                
                                    if ((r0 % 2) != 0) goto L39;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:38:0x010f, code lost:
                                
                                    com.soomla.traceback.i.aw.m846(r8.f1062, com.soomla.traceback.i.aw.m848(r4), r9, r8, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                    r0 = null;
                                    r0 = r0.length;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:39:0x0120, code lost:
                                
                                    com.soomla.traceback.i.aw.m846(r8.f1062, com.soomla.traceback.i.aw.m848(r4), r9, r8, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:41:0x0140, code lost:
                                
                                    if (r3.equals(m865(266, 6, 61998).intern()) == false) goto L43;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:42:0x0142, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                    r0.remove(com.soomla.traceback.i.bb.f1216);
                                    com.soomla.traceback.LocalEventManager.post(r9.getContext().getApplicationContext(), new java.lang.StringBuilder().append(com.soomla.traceback.i.bb.f1187).append(m865(272, 1, 0).intern()).append(com.soomla.traceback.i.aw.m841(r8.f1062)).toString(), com.soomla.traceback.i.aw.m837(r8.f1062, r0), r9, com.soomla.traceback.i.aw.m839((android.view.View) r9));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:44:0x019e, code lost:
                                
                                    if (r3.equals(m865(273, 6, 0).intern()) == false) goto L13;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x01a0, code lost:
                                
                                    r0 = com.soomla.traceback.i.aw.m848(r4);
                                    com.soomla.traceback.i.bo.m979(r0.optString(m865(com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor.MODULE_VERSION, 6, 0).intern()), r0.optString(m865(285, 6, 41636).intern()), r0.optString(m865(291, 6, 0).intern()), r0.optString(m865(297, 6, 0).intern()));
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:48:0x01f6, code lost:
                                
                                    if (r10.startsWith(m865(9468, 7, 1907).intern()) != false) goto L8;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:50:0x01fa, code lost:
                                
                                    r0 = 1;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:52:0x0200, code lost:
                                
                                    r0 = 18;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:53:0x0204, code lost:
                                
                                    r0 = 29;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
                                
                                    return false;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
                                
                                    if (r10.startsWith(m865(239, 9, 1907).intern()) != false) goto L8;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
                                
                                    r0 = r10.substring(r10.indexOf(m865(239, 9, 1907).intern()) + m865(239, 9, 1907).intern().length());
                                    r3 = r0.substring(0, r0.indexOf(63));
                                    r4 = r0.substring(r0.indexOf(63) + 1);
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:9:0x006c, code lost:
                                
                                    if (r3.equals(m865(248, 6, 0).intern()) == false) goto L16;
                                 */
                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                private boolean m866(android.webkit.WebView r9, java.lang.String r10) {
                                    /*
                                        Method dump skipped, instruction units count: 550
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.aw.AnonymousClass4.m866(android.webkit.WebView, java.lang.String):boolean");
                                }

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private void m867(WebView webView2, String str, boolean z) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put(bb.f1192, str);
                                        jSONObject.put(bb.f1211, m865(303, 3, (char) 55041).intern());
                                        jSONObject.put(bb.f1228, webView2.getOriginalUrl());
                                        switch (z ? (char) 4 : 'W') {
                                            case 'W':
                                                break;
                                            default:
                                                int i5 = f1057 + 5;
                                                f1054 = i5 % 128;
                                                switch (i5 % 2 == 0 ? (char) 0 : (char) 1) {
                                                    case 1:
                                                        jSONObject.put(bb.f1229, false);
                                                        break;
                                                    default:
                                                        jSONObject.put(bb.f1229, true);
                                                        break;
                                                }
                                                break;
                                        }
                                    } catch (JSONException e) {
                                        LogUtils.LogError(m865(0, 22, (char) 0).intern(), new StringBuilder().append(m865(306, 27, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
                                    }
                                    aw.m846(aw.this, jSONObject, webView2, this, aw.m839((View) webView2));
                                    int i6 = f1057 + 85;
                                    f1054 = i6 % 128;
                                    if (i6 % 2 != 0) {
                                    }
                                }

                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                private static String m865(int i5, int i6, char c) {
                                    int i7 = 0;
                                    int i8 = f1054 + 87;
                                    f1057 = i8 % 128;
                                    if (i8 % 2 == 0) {
                                    }
                                    char[] cArr = new char[i6];
                                    int i9 = f1054 + 119;
                                    f1057 = i9 % 128;
                                    switch (i9 % 2 == 0 ? (char) 0 : (char) 1) {
                                    }
                                    while (true) {
                                        switch (i7 < i6 ? (char) 0 : (char) 1) {
                                            case 0:
                                                cArr[i7] = (char) ((((long) f1055[i5 + i7]) ^ (((long) i7) * f1056)) ^ ((long) c));
                                                i7++;
                                                break;
                                            default:
                                                return new String(cArr);
                                        }
                                    }
                                }
                            });
                            i = f1032 + 73;
                            f1030 = i % 128;
                            switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                            }
                        }
                        return true;
                }
            default:
                int i5 = f1032 + 95;
                f1030 = i5 % 128;
                switch (i5 % 2 != 0 ? 'a' : 'K') {
                    case 'K':
                        return false;
                    default:
                        int i6 = 59 / 0;
                        return false;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m842(WebView webView) {
        char c;
        WebChromeClient webChromeClient;
        ObjectField<WebChromeClient> objectFieldM1026;
        int i;
        Object obj = null;
        int i2 = f1032 + 89;
        f1030 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                super.hashCode();
                if (webView == null) {
                    return;
                }
                break;
            default:
                if (webView == null) {
                    return;
                }
                break;
        }
        int i3 = f1030 + 119;
        f1032 = i3 % 128;
        switch (i3 % 2 == 0 ? ' ' : (char) 11) {
            case 11:
                if (Build.VERSION.SDK_INT < 26) {
                    objectFieldM1026 = bs.m1026(webView, this.f1047);
                    if (objectFieldM1026 == null) {
                        i = f1030 + 99;
                        f1032 = i % 128;
                        if (i % 2 == 0) {
                        }
                        bo.m979(m840(7, 22, (char) 63086).intern(), m840(83, 29, (char) 0).intern(), m840(74, 9, (char) 1246).intern(), null);
                    } else {
                        webChromeClient = objectFieldM1026.getValue();
                    }
                    break;
                } else {
                    if (this.f1047.m641()) {
                        c = '*';
                    } else {
                        c = '\f';
                    }
                    switch (c) {
                        case '*':
                            webChromeClient = webView.getWebChromeClient();
                            break;
                        default:
                            objectFieldM1026 = bs.m1026(webView, this.f1047);
                            if (objectFieldM1026 == null) {
                                webChromeClient = objectFieldM1026.getValue();
                            } else {
                                i = f1030 + 99;
                                f1032 = i % 128;
                                if (i % 2 == 0) {
                                }
                                bo.m979(m840(7, 22, (char) 63086).intern(), m840(83, 29, (char) 0).intern(), m840(74, 9, (char) 1246).intern(), null);
                            }
                            break;
                    }
                }
                if (m844(webChromeClient)) {
                    webView.setWebChromeClient(new aq(webChromeClient, this.f1046) { // from class: com.soomla.traceback.i.aw.5

                        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                        private static int f1063;

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        private static int f1064;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static byte[] f1065;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int f1066;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static int f1067;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static int f1068;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                safedk_aw$5_clinit_26b5fc2b575224a870678623f74ee86e();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                            }
                        }

                        static void safedk_aw$5_clinit_26b5fc2b575224a870678623f74ee86e() {
                            f1063 = 0;
                            f1064 = 1;
                            f1068 = -1683312578;
                            f1067 = 23;
                            f1065 = new byte[]{-1, -55, -77, -59, -83, -67, -58, -39, -111, -50, -72, -49, -80, -71, -54, -13, -101, -79, -69, -70, -68, -72, 6, -83, -86, -73, -8, 90, -76, -73, -99, -65, -13, 107, -82, -102, 5, 103, -89, -77, -93, -63, -86, -95, -67, -15, 92, -79, -85, -82, -37, 18, -48, -49, -54, -34, -54, -10, -95, -47, -33, -60, -36, -55, -50, -13, -77, -48, 32, -124, -49, -50, -35, 23, 126, -38, 27, -118, -54, -42, -58, -30, -49, -52, -51, -42, 26, 127, -44, -50, -47, -2};
                            f1066 = -154501056;
                        }

                        @Override // com.soomla.traceback.i.aq, android.webkit.WebChromeClient
                        public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(bb.f1235, str2);
                                jSONObject.put(bb.f1153, bb.f1237);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put(bb.f1232, jSONObject);
                                aw.m843(aw.this, jSONObject2, webView2, this, aw.m839((View) webView2));
                            } catch (Exception e) {
                                bo.m976(m871((short) 68, 154501139, 1683312578, (byte) 0, -24).intern(), m871((short) 82, 154501125, 1683312600, (byte) 0, -24).intern(), e, false);
                            }
                            boolean zOnJsPrompt = super.onJsPrompt(webView2, str, str2, str3, jsPromptResult);
                            int i4 = f1064 + 117;
                            f1063 = i4 % 128;
                            if (i4 % 2 != 0) {
                            }
                            return zOnJsPrompt;
                        }

                        /* JADX WARN: Code duplicated, block: B:14:0x0026  */
                        @Override // com.soomla.traceback.i.aq, android.webkit.WebChromeClient
                        public final void onProgressChanged(WebView webView2, int i4) {
                            int i5;
                            int i6 = f1064 + 27;
                            f1063 = i6 % 128;
                            switch (i6 % 2 != 0 ? 'R' : '!') {
                                case 'R':
                                    if (i4 == 106) {
                                        i5 = f1064 + 51;
                                        f1063 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                        }
                                        try {
                                            aw.this.mo805(webView2);
                                        } catch (Exception e) {
                                            bo.m976(m871((short) 68, 154501139, 1683312578, (byte) 0, -24).intern(), m871((short) 47, 154501125, 1683312629, (byte) 0, -24).intern(), e, false);
                                        }
                                    }
                                    break;
                                default:
                                    switch (i4 == 100 ? (char) 26 : (char) 31) {
                                        case 26:
                                            i5 = f1064 + 51;
                                            f1063 = i5 % 128;
                                            if (i5 % 2 != 0) {
                                            }
                                            aw.this.mo805(webView2);
                                            break;
                                    }
                                    break;
                            }
                            super.onProgressChanged(webView2, i4);
                        }

                        /* JADX WARN: Code duplicated, block: B:25:0x005b A[PHI: r0
                          0x005b: PHI (r0v27 int) = (r0v13 int), (r0v30 int) binds: [B:42:0x00a7, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Code duplicated, block: B:38:0x0092  */
                        /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[PHI: r0
                          0x00a9: PHI (r0v14 int) = (r0v13 int), (r0v30 int) binds: [B:42:0x00a7, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static String m871(short s, int i4, int i5, byte b, int i6) {
                            boolean z;
                            int i7;
                            int i8;
                            int i9;
                            int i10;
                            int i11;
                            int i12;
                            short[] sArr = null;
                            StringBuilder sb = new StringBuilder();
                            int i13 = i6 + f1067;
                            switch (i13 == -1 ? (char) 1 : (char) 0) {
                                case 0:
                                    z = false;
                                    break;
                                default:
                                    int i14 = f1063 + 3;
                                    f1064 = i14 % 128;
                                    z = i14 % 2 != 0 ? true : true;
                                    break;
                            }
                            switch (z ? 'C' : '7') {
                                case '7':
                                    i7 = i13;
                                    break;
                                default:
                                    i7 = f1065 == null ? (short) (sArr[f1068 + i5] + f1067) : (byte) (f1065[f1068 + i5] + f1067);
                                    break;
                            }
                            switch (i7 > 0 ? (char) 0 : (char) 1) {
                                case 0:
                                    int i15 = f1063 + 91;
                                    f1064 = i15 % 128;
                                    if (i15 % 2 == 0) {
                                        i8 = ((i5 << i7) - 4) / f1068;
                                        if (z) {
                                            i10 = 1;
                                        } else {
                                            i9 = f1064 + 113;
                                            f1063 = i9 % 128;
                                            if (i9 % 2 != 0) {
                                                i10 = 0;
                                            } else {
                                                i10 = 0;
                                            }
                                        }
                                    } else {
                                        i8 = ((i5 + i7) - 2) + f1068;
                                        if (z) {
                                            i10 = 1;
                                        } else {
                                            i9 = f1064 + 113;
                                            f1063 = i9 % 128;
                                            if (i9 % 2 != 0) {
                                                i10 = 0;
                                            } else {
                                                i10 = 0;
                                            }
                                        }
                                    }
                                    int i16 = i8 + i10;
                                    char c2 = (char) (f1066 + i4);
                                    sb.append(c2);
                                    int i17 = i16;
                                    int i18 = 1;
                                    while (true) {
                                        switch (i18 < i7 ? (char) 0 : (char) 1) {
                                            case 0:
                                                switch (f1065 != null ? '=' : '0') {
                                                    case '=':
                                                        i11 = i17 - 1;
                                                        i12 = (byte) (f1065[i17] + s);
                                                        break;
                                                    default:
                                                        i11 = i17 - 1;
                                                        i12 = (short) (sArr[i17] + s);
                                                        break;
                                                }
                                                c2 = (char) (c2 + (i12 ^ b));
                                                sb.append(c2);
                                                i18++;
                                                i17 = i11;
                                                break;
                                            default:
                                                break;
                                        }
                                    }
                                    break;
                            }
                            return sb.toString();
                        }
                    });
                }
                break;
            default:
                switch (Build.VERSION.SDK_INT >= 68 ? (char) 1 : (char) 0) {
                    case 1:
                        if (this.f1047.m641()) {
                            c = '*';
                        } else {
                            c = '\f';
                        }
                        switch (c) {
                            case '*':
                                webChromeClient = webView.getWebChromeClient();
                                break;
                        }
                        if (m844(webChromeClient)) {
                            webView.setWebChromeClient(new aq(webChromeClient, this.f1046) { // from class: com.soomla.traceback.i.aw.5

                                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                                private static int f1063;

                                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                                private static int f1064;

                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                private static byte[] f1065;

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private static int f1066;

                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private static int f1067;

                                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                private static int f1068;

                                static {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                        safedk_aw$5_clinit_26b5fc2b575224a870678623f74ee86e();
                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                    }
                                }

                                static void safedk_aw$5_clinit_26b5fc2b575224a870678623f74ee86e() {
                                    f1063 = 0;
                                    f1064 = 1;
                                    f1068 = -1683312578;
                                    f1067 = 23;
                                    f1065 = new byte[]{-1, -55, -77, -59, -83, -67, -58, -39, -111, -50, -72, -49, -80, -71, -54, -13, -101, -79, -69, -70, -68, -72, 6, -83, -86, -73, -8, 90, -76, -73, -99, -65, -13, 107, -82, -102, 5, 103, -89, -77, -93, -63, -86, -95, -67, -15, 92, -79, -85, -82, -37, 18, -48, -49, -54, -34, -54, -10, -95, -47, -33, -60, -36, -55, -50, -13, -77, -48, 32, -124, -49, -50, -35, 23, 126, -38, 27, -118, -54, -42, -58, -30, -49, -52, -51, -42, 26, 127, -44, -50, -47, -2};
                                    f1066 = -154501056;
                                }

                                @Override // com.soomla.traceback.i.aq, android.webkit.WebChromeClient
                                public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put(bb.f1235, str2);
                                        jSONObject.put(bb.f1153, bb.f1237);
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put(bb.f1232, jSONObject);
                                        aw.m843(aw.this, jSONObject2, webView2, this, aw.m839((View) webView2));
                                    } catch (Exception e) {
                                        bo.m976(m871((short) 68, 154501139, 1683312578, (byte) 0, -24).intern(), m871((short) 82, 154501125, 1683312600, (byte) 0, -24).intern(), e, false);
                                    }
                                    boolean zOnJsPrompt = super.onJsPrompt(webView2, str, str2, str3, jsPromptResult);
                                    int i4 = f1064 + 117;
                                    f1063 = i4 % 128;
                                    if (i4 % 2 != 0) {
                                    }
                                    return zOnJsPrompt;
                                }

                                /* JADX WARN: Code duplicated, block: B:14:0x0026  */
                                @Override // com.soomla.traceback.i.aq, android.webkit.WebChromeClient
                                public final void onProgressChanged(WebView webView2, int i4) {
                                    int i5;
                                    int i6 = f1064 + 27;
                                    f1063 = i6 % 128;
                                    switch (i6 % 2 != 0 ? 'R' : '!') {
                                        case 'R':
                                            if (i4 == 106) {
                                                i5 = f1064 + 51;
                                                f1063 = i5 % 128;
                                                if (i5 % 2 != 0) {
                                                }
                                                try {
                                                    aw.this.mo805(webView2);
                                                } catch (Exception e) {
                                                    bo.m976(m871((short) 68, 154501139, 1683312578, (byte) 0, -24).intern(), m871((short) 47, 154501125, 1683312629, (byte) 0, -24).intern(), e, false);
                                                }
                                            }
                                            break;
                                        default:
                                            switch (i4 == 100 ? (char) 26 : (char) 31) {
                                                case 26:
                                                    i5 = f1064 + 51;
                                                    f1063 = i5 % 128;
                                                    if (i5 % 2 != 0) {
                                                    }
                                                    aw.this.mo805(webView2);
                                                    break;
                                            }
                                            break;
                                    }
                                    super.onProgressChanged(webView2, i4);
                                }

                                /* JADX WARN: Code duplicated, block: B:25:0x005b A[PHI: r0
                                  0x005b: PHI (r0v27 int) = (r0v13 int), (r0v30 int) binds: [B:42:0x00a7, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Code duplicated, block: B:38:0x0092  */
                                /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[PHI: r0
                                  0x00a9: PHI (r0v14 int) = (r0v13 int), (r0v30 int) binds: [B:42:0x00a7, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private static String m871(short s, int i4, int i5, byte b, int i6) {
                                    boolean z;
                                    int i7;
                                    int i8;
                                    int i9;
                                    int i10;
                                    int i11;
                                    int i12;
                                    short[] sArr = null;
                                    StringBuilder sb = new StringBuilder();
                                    int i13 = i6 + f1067;
                                    switch (i13 == -1 ? (char) 1 : (char) 0) {
                                        case 0:
                                            z = false;
                                            break;
                                        default:
                                            int i14 = f1063 + 3;
                                            f1064 = i14 % 128;
                                            z = i14 % 2 != 0 ? true : true;
                                            break;
                                    }
                                    switch (z ? 'C' : '7') {
                                        case '7':
                                            i7 = i13;
                                            break;
                                        default:
                                            i7 = f1065 == null ? (short) (sArr[f1068 + i5] + f1067) : (byte) (f1065[f1068 + i5] + f1067);
                                            break;
                                    }
                                    switch (i7 > 0 ? (char) 0 : (char) 1) {
                                        case 0:
                                            int i15 = f1063 + 91;
                                            f1064 = i15 % 128;
                                            if (i15 % 2 == 0) {
                                                i8 = ((i5 << i7) - 4) / f1068;
                                                if (z) {
                                                    i10 = 1;
                                                } else {
                                                    i9 = f1064 + 113;
                                                    f1063 = i9 % 128;
                                                    if (i9 % 2 != 0) {
                                                        i10 = 0;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                }
                                            } else {
                                                i8 = ((i5 + i7) - 2) + f1068;
                                                if (z) {
                                                    i10 = 1;
                                                } else {
                                                    i9 = f1064 + 113;
                                                    f1063 = i9 % 128;
                                                    if (i9 % 2 != 0) {
                                                        i10 = 0;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                }
                                            }
                                            int i16 = i8 + i10;
                                            char c2 = (char) (f1066 + i4);
                                            sb.append(c2);
                                            int i17 = i16;
                                            int i18 = 1;
                                            while (true) {
                                                switch (i18 < i7 ? (char) 0 : (char) 1) {
                                                    case 0:
                                                        switch (f1065 != null ? '=' : '0') {
                                                            case '=':
                                                                i11 = i17 - 1;
                                                                i12 = (byte) (f1065[i17] + s);
                                                                break;
                                                            default:
                                                                i11 = i17 - 1;
                                                                i12 = (short) (sArr[i17] + s);
                                                                break;
                                                        }
                                                        c2 = (char) (c2 + (i12 ^ b));
                                                        sb.append(c2);
                                                        i18++;
                                                        i17 = i11;
                                                        break;
                                                    default:
                                                        break;
                                                }
                                            }
                                            break;
                                    }
                                    return sb.toString();
                                }
                            });
                            break;
                        }
                    default:
                        objectFieldM1026 = bs.m1026(webView, this.f1047);
                        if (objectFieldM1026 == null) {
                            webChromeClient = objectFieldM1026.getValue();
                            if (m844(webChromeClient)) {
                                webView.setWebChromeClient(new aq(webChromeClient, this.f1046) { // from class: com.soomla.traceback.i.aw.5

                                    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                                    private static int f1063;

                                    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                                    private static int f1064;

                                    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                    private static byte[] f1065;

                                    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                    private static int f1066;

                                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                    private static int f1067;

                                    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                    private static int f1068;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                            safedk_aw$5_clinit_26b5fc2b575224a870678623f74ee86e();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/aw$5;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_aw$5_clinit_26b5fc2b575224a870678623f74ee86e() {
                                        f1063 = 0;
                                        f1064 = 1;
                                        f1068 = -1683312578;
                                        f1067 = 23;
                                        f1065 = new byte[]{-1, -55, -77, -59, -83, -67, -58, -39, -111, -50, -72, -49, -80, -71, -54, -13, -101, -79, -69, -70, -68, -72, 6, -83, -86, -73, -8, 90, -76, -73, -99, -65, -13, 107, -82, -102, 5, 103, -89, -77, -93, -63, -86, -95, -67, -15, 92, -79, -85, -82, -37, 18, -48, -49, -54, -34, -54, -10, -95, -47, -33, -60, -36, -55, -50, -13, -77, -48, 32, -124, -49, -50, -35, 23, 126, -38, 27, -118, -54, -42, -58, -30, -49, -52, -51, -42, 26, 127, -44, -50, -47, -2};
                                        f1066 = -154501056;
                                    }

                                    @Override // com.soomla.traceback.i.aq, android.webkit.WebChromeClient
                                    public final boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                                        try {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put(bb.f1235, str2);
                                            jSONObject.put(bb.f1153, bb.f1237);
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put(bb.f1232, jSONObject);
                                            aw.m843(aw.this, jSONObject2, webView2, this, aw.m839((View) webView2));
                                        } catch (Exception e) {
                                            bo.m976(m871((short) 68, 154501139, 1683312578, (byte) 0, -24).intern(), m871((short) 82, 154501125, 1683312600, (byte) 0, -24).intern(), e, false);
                                        }
                                        boolean zOnJsPrompt = super.onJsPrompt(webView2, str, str2, str3, jsPromptResult);
                                        int i4 = f1064 + 117;
                                        f1063 = i4 % 128;
                                        if (i4 % 2 != 0) {
                                        }
                                        return zOnJsPrompt;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
                                    @Override // com.soomla.traceback.i.aq, android.webkit.WebChromeClient
                                    public final void onProgressChanged(WebView webView2, int i4) {
                                        int i5;
                                        int i6 = f1064 + 27;
                                        f1063 = i6 % 128;
                                        switch (i6 % 2 != 0 ? 'R' : '!') {
                                            case 'R':
                                                if (i4 == 106) {
                                                    i5 = f1064 + 51;
                                                    f1063 = i5 % 128;
                                                    if (i5 % 2 != 0) {
                                                    }
                                                    try {
                                                        aw.this.mo805(webView2);
                                                    } catch (Exception e) {
                                                        bo.m976(m871((short) 68, 154501139, 1683312578, (byte) 0, -24).intern(), m871((short) 47, 154501125, 1683312629, (byte) 0, -24).intern(), e, false);
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (i4 == 100 ? (char) 26 : (char) 31) {
                                                    case 26:
                                                        i5 = f1064 + 51;
                                                        f1063 = i5 % 128;
                                                        if (i5 % 2 != 0) {
                                                        }
                                                        aw.this.mo805(webView2);
                                                        break;
                                                }
                                                break;
                                        }
                                        super.onProgressChanged(webView2, i4);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:25:0x005b A[PHI: r0
                                      0x005b: PHI (r0v27 int) = (r0v13 int), (r0v30 int) binds: [B:42:0x00a7, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                                    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
                                    /* JADX WARN: Code duplicated, block: B:43:0x00a9 A[PHI: r0
                                      0x00a9: PHI (r0v14 int) = (r0v13 int), (r0v30 int) binds: [B:42:0x00a7, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
                                    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
                                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                    private static String m871(short s, int i4, int i5, byte b, int i6) {
                                        boolean z;
                                        int i7;
                                        int i8;
                                        int i9;
                                        int i10;
                                        int i11;
                                        int i12;
                                        short[] sArr = null;
                                        StringBuilder sb = new StringBuilder();
                                        int i13 = i6 + f1067;
                                        switch (i13 == -1 ? (char) 1 : (char) 0) {
                                            case 0:
                                                z = false;
                                                break;
                                            default:
                                                int i14 = f1063 + 3;
                                                f1064 = i14 % 128;
                                                z = i14 % 2 != 0 ? true : true;
                                                break;
                                        }
                                        switch (z ? 'C' : '7') {
                                            case '7':
                                                i7 = i13;
                                                break;
                                            default:
                                                i7 = f1065 == null ? (short) (sArr[f1068 + i5] + f1067) : (byte) (f1065[f1068 + i5] + f1067);
                                                break;
                                        }
                                        switch (i7 > 0 ? (char) 0 : (char) 1) {
                                            case 0:
                                                int i15 = f1063 + 91;
                                                f1064 = i15 % 128;
                                                if (i15 % 2 == 0) {
                                                    i8 = ((i5 << i7) - 4) / f1068;
                                                    if (z) {
                                                        i10 = 1;
                                                    } else {
                                                        i9 = f1064 + 113;
                                                        f1063 = i9 % 128;
                                                        if (i9 % 2 != 0) {
                                                            i10 = 0;
                                                        } else {
                                                            i10 = 0;
                                                        }
                                                    }
                                                } else {
                                                    i8 = ((i5 + i7) - 2) + f1068;
                                                    if (z) {
                                                        i10 = 1;
                                                    } else {
                                                        i9 = f1064 + 113;
                                                        f1063 = i9 % 128;
                                                        if (i9 % 2 != 0) {
                                                            i10 = 0;
                                                        } else {
                                                            i10 = 0;
                                                        }
                                                    }
                                                }
                                                int i16 = i8 + i10;
                                                char c2 = (char) (f1066 + i4);
                                                sb.append(c2);
                                                int i17 = i16;
                                                int i18 = 1;
                                                while (true) {
                                                    switch (i18 < i7 ? (char) 0 : (char) 1) {
                                                        case 0:
                                                            switch (f1065 != null ? '=' : '0') {
                                                                case '=':
                                                                    i11 = i17 - 1;
                                                                    i12 = (byte) (f1065[i17] + s);
                                                                    break;
                                                                default:
                                                                    i11 = i17 - 1;
                                                                    i12 = (short) (sArr[i17] + s);
                                                                    break;
                                                            }
                                                            c2 = (char) (c2 + (i12 ^ b));
                                                            sb.append(c2);
                                                            i18++;
                                                            i17 = i11;
                                                            break;
                                                        default:
                                                            break;
                                                    }
                                                }
                                                break;
                                        }
                                        return sb.toString();
                                    }
                                });
                            }
                        } else {
                            i = f1030 + 99;
                            f1032 = i % 128;
                            if (i % 2 == 0) {
                            }
                            bo.m979(m840(7, 22, (char) 63086).intern(), m840(83, 29, (char) 0).intern(), m840(74, 9, (char) 1246).intern(), null);
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0001 for B:6:0x0007 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean m852(WebViewClient webViewClient) {
        WebViewClient wrappedWebViewClient = webViewClient;
        while (true) {
            switch (wrappedWebViewClient instanceof as ? '/' : (char) 20) {
                case 20:
                    int i = f1030 + 25;
                    f1032 = i % 128;
                    if (i % 2 == 0) {
                    }
                    return true;
                default:
                    int i2 = f1030 + 73;
                    f1032 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    as asVar = (as) wrappedWebViewClient;
                    switch (asVar.m811().equals(this.f1046) ? 'A' : 'C') {
                        case 'A':
                            return false;
                        default:
                            wrappedWebViewClient = asVar.getWrappedWebViewClient();
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean m844(WebChromeClient webChromeClient) {
        aq aqVar;
        WebChromeClient wrappedWebChromeClient = webChromeClient;
        while (true) {
            if (!(wrappedWebChromeClient instanceof aq)) {
                int i = f1032 + 23;
                f1030 = i % 128;
                if (i % 2 != 0) {
                }
                return true;
            }
            int i2 = f1032 + 121;
            f1030 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    aqVar = (aq) wrappedWebChromeClient;
                    switch (aqVar.m787().equals(this.f1046) ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            continue;
                            wrappedWebChromeClient = aqVar.getWrappedWebChromeClient();
                            break;
                    }
                    break;
                default:
                    aqVar = (aq) wrappedWebChromeClient;
                    int i3 = 48 / 0;
                    if (!aqVar.m787().equals(this.f1046)) {
                        wrappedWebChromeClient = aqVar.getWrappedWebChromeClient();
                    }
                    break;
            }
        }
        int i4 = f1030 + 19;
        f1032 = i4 % 128;
        if (i4 % 2 == 0) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    protected final WebView m862() {
        WebView webView = null;
        switch (this.f1041 == null ? '`' : '$') {
            case '$':
                webView = this.f1041.get();
                int i = f1030 + 53;
                f1032 = i % 128;
                if (i % 2 == 0) {
                }
                return webView;
            default:
                int i2 = f1030 + 21;
                f1032 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    default:
                        super.hashCode();
                    case 1:
                        return webView;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m856() {
        Object obj = null;
        Object[] objArr = 0;
        int i = f1030 + 25;
        f1032 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                this.f1041 = null;
                this.f1053.clear();
                break;
            default:
                this.f1041 = null;
                this.f1053.clear();
                int length = (objArr == true ? 1 : 0).length;
                break;
        }
        int i2 = f1030 + 83;
        f1032 = i2 % 128;
        switch (i2 % 2 == 0 ? 'N' : (char) 6) {
            case 6:
                break;
            default:
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    final boolean m864() {
        int i = f1032 + 109;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
        switch (!TextUtils.isEmpty(this.f1049) ? (char) 24 : (char) 2) {
            case 24:
                int i2 = f1030 + 63;
                f1032 = i2 % 128;
                return i2 % 2 != 0;
            default:
                int i3 = f1030 + 41;
                f1032 = i3 % 128;
                switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        return false;
                    default:
                        Object[] objArr = null;
                        int length = objArr.length;
                        return false;
                }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final boolean m853() {
        int i = f1032 + 63;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
        boolean z = this.f1040;
        int i2 = f1032 + 105;
        f1030 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 26 / 0;
            case 1:
                return z;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final boolean m854() {
        boolean z;
        int i = f1030 + 67;
        f1032 = i % 128;
        switch (i % 2 == 0 ? '3' : '4') {
            case '4':
                z = this.f1051;
                break;
            default:
                z = this.f1051;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1030 + 43;
        f1032 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˏ */
    protected void mo805(WebView webView) {
        Boolean bool = this.f1053.get(webView);
        switch (this.f1050 ? (char) 0 : (char) 1) {
            case 0:
                if (bool != null) {
                    int i = f1030 + 89;
                    f1032 = i % 128;
                    if (i % 2 == 0) {
                    }
                    switch (bool.booleanValue() ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            int i2 = f1030 + 55;
                            f1032 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            try {
                                if (mo802()) {
                                    return;
                                }
                                m850(webView, new StringBuilder().append(m840(2036, 11, (char) 15882).intern()).append(Base64.encode(new StringBuilder().append(m840(1928, 4, (char) 0).intern()).append(this.f1047.m622()).append(m840(1932, 12, (char) 0).intern()).append(this.f1047.m622()).append(m840(1944, 21, (char) 54941).intern()).append(mo803(new StringBuilder().append(m840(112, 658, (char) 52473).intern()).append(f1037).append(m840(770, 389, (char) 0).intern()).append(f1035).append(this.f1049).append(m840(1159, 2, (char) 0).intern()).append(f1036).append(m840(1161, 177, (char) 0).intern()).append(f1034).append(f1039).toString())).append(m840(1965, 71, (char) 2371).intern()).toString().getBytes())).append(m840(2047, 4, (char) 0).intern()).toString());
                                int i3 = f1030 + 5;
                                f1032 = i3 % 128;
                                if (i3 % 2 == 0) {
                                }
                                return;
                            } catch (Exception e) {
                                LogUtils.LogError(m840(7, 22, (char) 63086).intern(), new StringBuilder().append(m840(1338, 31, (char) 61065).intern()).append(e.getLocalizedMessage()).toString());
                            }
                            break;
                    }
                }
                break;
        }
        int i4 = f1032 + 51;
        f1030 = i4 % 128;
        if (i4 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ */
    protected boolean mo802() {
        int i = f1032 + 87;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
        int i2 = f1032 + 99;
        f1030 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                Object obj = null;
                super.hashCode();
            case 1:
                return false;
        }
    }

    /* JADX INFO: renamed from: ˋ */
    protected boolean mo800() {
        int i = f1030 + 103;
        f1032 = i % 128;
        switch (i % 2 == 0 ? '-' : 'S') {
            case '-':
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String m834() {
        String string = new StringBuilder().append(this.f1047.m622()).append(m840(1369, 3, (char) 0).intern()).append(m840(1372, 2, (char) 0).intern()).append(m840(1374, 1, (char) 63926).intern()).toString();
        int i = f1030 + 27;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
        return string;
    }

    /* JADX INFO: renamed from: ˏ */
    protected String mo803(String str) {
        String string = new StringBuilder().append(m840(1375, 415, (char) 0).intern()).append(this.f1047.m622()).append(m840(1790, 23, (char) 15545).intern()).append(new StringBuilder().append(m834()).append(str).toString()).append(m840(1813, 70, (char) 49535).intern()).append(m840(1883, 6, (char) 0).intern()).append(m840(1889, 2, (char) 40270).intern()).append(m840(1891, 6, (char) 56890).intern()).append(m840(1897, 31, (char) 0).intern()).toString();
        int i = f1032 + 37;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
        return string;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final String m855(String str) {
        String string = new StringBuilder().append(m834()).append(str).toString();
        int i = f1030 + 29;
        f1032 = i % 128;
        switch (i % 2 == 0 ? '>' : 'N') {
            case '>':
                Object obj = null;
                super.hashCode();
            default:
                return string;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x00a7. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static void m850(WebView webView, String str) {
        int i = f1030 + 121;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            Field declaredField = WebView.class.getDeclaredField(m840(2051, 9, (char) 0).intern());
            declaredField.setAccessible(true);
            Object obj = declaredField.get(webView);
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i2 = 0;
            while (true) {
                switch (i2 < length ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        int i3 = f1032 + 111;
                        f1030 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        Field field = declaredFields[i2];
                        if (!field.getType().getName().endsWith(m840(2060, 10, (char) 5412).intern())) {
                            i2++;
                            break;
                        } else {
                            int i4 = f1030 + 99;
                            f1032 = i4 % 128;
                            if (i4 % 2 == 0) {
                            }
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            Field declaredField2 = obj2.getClass().getDeclaredField(m840(2070, 12, (char) 0).intern());
                            declaredField2.setAccessible(true);
                            if (declaredField2.getBoolean(obj2)) {
                            }
                        }
                        break;
                }
                return;
            }
            int i5 = f1030 + 47;
            f1032 = i5 % 128;
            switch (i5 % 2 != 0 ? (char) 1 : (char) 0) {
            }
        } catch (Exception e) {
        }
        SoomlaNetworkBridge.webviewLoadUrl(webView, new StringBuilder().append(m840(2082, 11, (char) 18980).intern()).append(str).toString());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:6:0x0020 A[Catch: JSONException -> 0x004f, TRY_LEAVE, TryCatch #0 {JSONException -> 0x004f, blocks: (B:4:0x000d, B:6:0x0020, B:12:0x003b), top: B:21:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0037. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m849(JSONObject jSONObject) {
        int i;
        char c;
        int i2 = f1030 + 21;
        f1032 = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                jSONObject.put(bb.f1198, this.f1052);
                boolean zHas = jSONObject.has(bb.f1216);
                Object obj = null;
                super.hashCode();
                if (!zHas) {
                    jSONObject.put(bb.f1216, bt.m1070());
                }
            } else {
                jSONObject.put(bb.f1198, this.f1052);
                switch (!jSONObject.has(bb.f1216) ? (char) 1 : (char) 0) {
                    case 1:
                        jSONObject.put(bb.f1216, bt.m1070());
                    default:
                        i = f1030 + 69;
                        f1032 = i % 128;
                        if (i % 2 == 0) {
                            c = 'G';
                        } else {
                            c = '>';
                        }
                        switch (c) {
                        }
                        return jSONObject;
                }
            }
            i = f1030 + 69;
            f1032 = i % 128;
            if (i % 2 == 0) {
                c = 'G';
            } else {
                c = '>';
            }
            switch (c) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m840(7, 22, (char) 63086).intern(), new StringBuilder().append(m840(2093, 44, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ */
    protected void mo807(JSONObject jSONObject, WebView webView) {
        boolean z;
        int i = f1032 + 17;
        f1030 = i % 128;
        switch (i % 2 != 0 ? (char) 23 : '>') {
            case 23:
                Object obj = null;
                super.hashCode();
                if (webView == null) {
                    return;
                }
                break;
            default:
                if (webView == null) {
                    return;
                }
                break;
        }
        try {
            String str = bb.f1155;
            if (webView.getWindowToken() != null) {
                int i2 = f1032 + 61;
                f1030 = i2 % 128;
                switch (i2 % 2 != 0 ? 'G' : '7') {
                    case '7':
                        z = true;
                        break;
                    default:
                        z = true;
                        break;
                }
            } else {
                z = false;
            }
            jSONObject.put(str, z);
        } catch (JSONException e) {
        }
    }

    /* JADX INFO: renamed from: ˏ */
    protected void mo806(WebView webView, Object obj) {
        m861(new JSONObject(), webView, obj);
        int i = f1032 + 107;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected final void m861(JSONObject jSONObject, WebView webView, Object obj) {
        LogUtils.LogDebug(m840(7, 22, (char) 63086).intern(), m840(2137, 13, (char) 0).intern(), jSONObject);
        mo807(jSONObject, webView);
        LocalEventManager.post(this.f1045, new StringBuilder().append(bb.f1159).append(m840(2150, 1, (char) 25889).intern()).append(this.f1046).toString(), m849(jSONObject), webView, obj);
        int i = f1030 + 31;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final void m858(JSONObject jSONObject, WebView webView, Object obj) {
        LogUtils.LogDebug(m840(7, 22, (char) 63086).intern(), m840(2151, 17, (char) 36094).intern(), jSONObject);
        LocalEventManager.post(this.f1045, new StringBuilder().append(bb.f1164).append(m840(2150, 1, (char) 25889).intern()).append(this.f1046).toString(), m849(jSONObject), webView, obj);
        int i = f1030 + 91;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ */
    protected void mo809(WebView webView, Object obj) {
        LogUtils.LogDebug(m840(7, 22, (char) 63086).intern(), m840(2208, 9, (char) 11828).intern());
        LocalEventManager.post(this.f1045, new StringBuilder().append(bb.f1218).append(m840(2150, 1, (char) 25889).intern()).append(this.f1046).toString(), m849(new JSONObject()), webView, obj);
        int i = f1030 + 125;
        f1032 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object obj2 = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m860(String str, boolean z, boolean z2, List<String> list, List<String> list2, boolean z3, boolean z4, WebView webView, boolean z5) {
        String hexString;
        int i = f1030 + 45;
        f1032 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1049 = str;
        this.f1040 = z;
        this.f1051 = z2;
        this.f1043 = list;
        this.f1042 = list2;
        this.f1050 = z3;
        this.f1048 = z5;
        this.f1044 = z4;
        m857(webView);
        switch (webView != null ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f1032 + 93;
                f1030 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        hexString = Integer.toHexString(webView.hashCode());
                        Object obj = null;
                        super.hashCode();
                        break;
                    default:
                        hexString = Integer.toHexString(webView.hashCode());
                        break;
                }
                break;
            default:
                hexString = m840(0, 1, (char) 0).intern();
                break;
        }
        this.f1052 = hexString;
        int i3 = f1032 + 119;
        f1030 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ Activity m839(View view) {
        if (view != null) {
            while (true) {
                switch (view.getId() != 16908290 ? '5' : 'c') {
                    case '5':
                        int i = f1032 + 61;
                        f1030 = i % 128;
                        if (i % 2 != 0) {
                        }
                        if (view.getParent() instanceof View) {
                            View view2 = (View) view.getParent();
                            int i2 = f1030 + 111;
                            f1032 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            view = view2;
                        }
                        break;
                }
            }
            Context context = view.getContext();
            while (true) {
                switch (context instanceof ContextWrapper ? '7' : '-') {
                    case '7':
                        switch (context instanceof Activity ? (char) 0 : (char) 1) {
                            case 1:
                                context = ((ContextWrapper) context).getBaseContext();
                                break;
                            default:
                                int i3 = f1030 + 67;
                                f1032 = i3 % 128;
                                if (i3 % 2 == 0) {
                                }
                                return (Activity) context;
                        }
                        break;
                    default:
                        break;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m845(aw awVar, JSONObject jSONObject, WebView webView, Object obj) {
        jSONObject.remove(bb.f1216);
        LogUtils.LogDebug(m840(7, 22, (char) 63086).intern(), m840(2168, 19, (char) 0).intern(), jSONObject);
        LocalEventManager.post(awVar.f1045, new StringBuilder().append(bb.f1222).append(m840(2150, 1, (char) 25889).intern()).append(awVar.f1046).toString(), awVar.m849(jSONObject), webView, obj);
        int i = f1032 + 79;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m846(aw awVar, JSONObject jSONObject, WebView webView, Object obj, Object obj2) {
        LogUtils.LogDebug(m840(7, 22, (char) 63086).intern(), m840(2187, 11, (char) 0).intern(), jSONObject);
        LocalEventManager.post(awVar.f1045, new StringBuilder().append(bb.f1191).append(m840(2150, 1, (char) 25889).intern()).append(awVar.f1046).toString(), awVar.m849(jSONObject), webView, obj, obj2);
        int i = f1030 + 3;
        f1032 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m843(aw awVar, JSONObject jSONObject, WebView webView, Object obj, Object obj2) {
        LogUtils.LogDebug(m840(7, 22, (char) 63086).intern(), m840(2198, 10, (char) 0).intern(), jSONObject);
        LocalEventManager.post(awVar.f1045, new StringBuilder().append(bb.f1219).append(m840(2150, 1, (char) 25889).intern()).append(awVar.f1046).toString(), awVar.m849(jSONObject), webView, obj, obj2);
        int i = f1032 + 1;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
    }

    static void safedk_aw_clinit_94e01ea927d72ef55269f340a6633ea1() {
        f1030 = 0;
        f1032 = 1;
        f1033 = 1597562755241884876L;
        char[] cArr = new char[4680];
        ByteBuffer.wrap("\u00000\u0000&gî[#\u001eeÑò\u0094³ö=Êí\u008f¹@G\u0005\u0012ÙÓ\u009a\u0086_\u00ad\u0010kÕ ©ÀjÃ/\u009bàE¥\nyó:Ýÿ\u0096°Su$Iû\n \u0000E<¾yê¶\u000bóB/Ül¯©ñæ\u0014#X_\u0091\u009cªÙ÷\u0016|SL\u008f\u0095Ì´\tí\u0000E<¾yê¶\u000bóB/Ül¯©ñæ\u0014#X_\u0091\u009cªÙ÷\u0016|S\u007f\u008f\u0091Ì¢\tÚF1\u0083A¿\u0087üÿ9äv=³Eï\u0082,Ì\u0004\u008a8`}'²Ù÷\u008b+@hw\u00ad)âÕ\u0000E<¾yê¶\u000bóB/Ül¯©ñæ\u0014#X_\u0091\u009cªÙ÷\u0016|S\u007f\u008f\u0091Ì¢\tÏF0\u0083V¿\u009füÑ9ív\u0017³Lï\u0085,Ýiê¦$Ì\u008fðTµ\u0013z½?ºãq Se\u000b*øï°\u0093!P\u0000\u0015IÚÃ\u009f¤Cc\u0000ZÅ\u0001\u008aÈO²sg0mõ\u001fºÌ\u007f´#pàm¥]jÄ/\u0096Óv\u0090dUY\u001aÎßÁ\u0083=@i\u0005óÊÐ\u008f\u009f³9p<5çúÏ¿\u0088cH 4å\u00adª\u0084oÕ\u0013EÐ2\u0095êZ°\u001f\u009cÃH\u00807Eá\nïÏ\u009eó[°\u0000uð:¹ÿ\u009c£p`\r%øê¤®`S_\u0010\u0019Õ±\u009aò^h\u0003[À\u001b\u0085ÄJ¼\u000eh3\u001eð\\µ\u009azý>)ãe \u0018eË*«ît\u0093,P\u0018\u0015\u0087Ú\u0092\u009exC)\u0000\rÅÝ\u008aÜN-sr0¥õØº\u008b~k#4àì¥ØjÇ.MÓ4\u0090äUÞ\u001a\u009dÞU\u0083`@¹\u0005þÊÑ\u008eD³?pç5 ú\u0090¾LcK ÷å¿ª\u0098nX\u0013\u0004Ðß\u0095¦Yw\u001eUÃ\b\u0080ëEè\t1Î\u0006óI°\u0085uñ9dþ_£U`\u0089%¹éf®&S\u0004\u0010ÀÕ¼\u0099{^5\u0003SÀË\u0085\u008aIu\u000e43Pð\u0095µ\u009ay=>iã¥ \u0091eÍ)9î1\u0093îPÞ\u0015\u009cÙH\u009e4Cã\u0000ÍÅÛ\u0089CN2sí0¼õß¹L~)#åà¤¥\u0093iM.&Óù\u0090¤U\u0095\u0019QÞI\u0083ô@¯\u0004wÉP\u008e\u0000³üpü4:ù\u001d¾Ic\u0085 ñä-©\u0019n\u001c\u0013ÇÐ¯\u0094hY(\u001e\u0014Ã\u0083\u0080ªDg\t\"Î]ó\u0094°Åt69,þ\u001d£Ö`\u008d$\u007fé\"®¿S\u009e\u0010ÂÔ>\u0099u^ª\u0003\u009dÀ\u0087\u0084DI<\u000eè3\u0099ðÞ´\u0001yz>¶ãâ Ñd\u0006)yîø\u0093²P\u009a\u0014\u0012ÙE\u009e±Cí\u0000ÙÄ\u0015\u0089ANês 7kôU¹\u0002~î#ûçr¤Xi\u001d.ñÓ¸\u0097`T\\\u0019\u001aÞÔ\u0083©G!\u0004eÉ\u0017\u008eØ³·wv45ù\u0014¾Æc\u008b'9äd©YnÎ\u0013Á×y\u0094&Yæ\u001eÄÃ\u0080\u0087|D;\tõÎ\u0093ó\u008b·Jt59ôþ\u0097£\u0087gD$0éæ®³S\u0094\u0017nÔ1\u0099ü^\u00ad\u0003\u0099Ç\u0001\u0084\fI÷\u000e¿3\u0098÷X´\u0004y´>òâ%§LdA)¹îà\u00921W\r\u0014YÙ\u008c\u009eêB-\u0007\u0019ÄU\u0089ÜN r273ô\u0010¹ß~ù\"aç#¤4iÚ.©Ò~\u0097,T\u001d\u0019ÐÞ\u0085\u0082=Gt\u0004¥É×\u008e\u0098²ww64õùÔ¾\u0086bK'yä¤©\u0099n\u008e\u0012(×/\u0094ìY±\u001e\u0084Â_\u00877Dµ\tµÎ\u008fò\\·\u0000tª9°þÂ¢\\g\u0007$½éá\u00adqRH\u0017\u001dÔü\u0099º]g\u0002\u001dÇ:\u0084ÑI£\rd2W÷\u0012´\u008fy\u00ad={â*§\u0005dÂ)\u00adíl\u00921W\u0018\u0014\u0087Ù\u0096\u009deB,\u0007\u000bÄÁ\u0089\u0092MJr 7ñôÙ¹Í}8\"hç¡¤\u009ai\u008f-PÒ?\u0097îTÍ\u0019\u009cÝN\u00823G®\u0004ìÉÑ\u008dV²PwÆ4µù\u008f½@b\u000b'öäã©\u0089mG\u0012\u000e×é\u0094¦Xq\u001dHÂ\u001d\u0087üDû\brÍIò\b·×t¥8~ýn¢\u001cgÕ$µè)\u00adxRQ\u0017ËÔ¬\u0098{]\"\u0002\tÇÀ\u0084\u008aH\u007f\re2\n÷Á´\u0093x4=iâþ§¸dä(kí0\u0092õWÈ\u0014\u009bØK\u009dqBù\u0007ÑÄ\u009c\u0088RMsrà7«ô\u0095¸H}!\"Úç§¤ÕhZ-\u0011Òã\u0097äTÙ\u0018\bÝ\\\u0082 Gé\u000b5È\n\u008dd²äwî;|øT½\u000fb\u0085'ùëy¨@m\u0005\u0012Ä×²\u009boXe\u001d\"ÂÙ\u0087«K|\b/Í\u001aò\u0087·\u0095{c8\"ý\r¢Úg\u0095+dè9\u00adàR\u009f\u0017\u0084Ûw\u00986]í\u0002ÈÇ\u008d\u008b@H\"\r\u00ad2\u0098÷È»\u0001xz=ïâ°§\u009fkN(-íü\u0092®W\u0093\u001b\u000eØL\u009d±B¶\u0007ðËf\u0088\u0015Mïr 6kûV¸C}é\"§æn«Ih\u0006-ÑÒ¨\u0096}[\\\u0018[ÝÈ\u0082³Fj\u000b)È\u0004\u008dÉ²¼vf;aø@½\u0089b\u0083&dë#¨\u001amÁ\u0012\u0088Ör\u009b'X\u00ad\u001dÂÂ\u0099\u0086kK|\b¡ÍÆòà¶,{#8èýÍ¢\u0080fS+3è©\u00ad±R\u0099\u0016DÛ*\u0098»]¨\u0002\u0093ÆM\u008b\u0000Hé\r\u00822\u009fö\u001d»\u0012xé=»á,¦\u0011kL(¤íè\u0091!V\u0010\u001bXØ\u009e\u009dØAp\u0006\u0002Ë\b\u0000v<\u00adyê¶DóD/\u009el\u008d©ææ\u0012#C_\u008a\u009cäÙ\u00ad\u0016|SN\u008f\u0081Ì®\tïF,\u0083M¿\u009füÒ9 v'³Tï\u008e,Üið¦$ã0\u001fÈ\\Ç\u0099ôÖ.\u0013|O\u0090\u008cÝÉP\u0006hCg\u007f\u0094¼Îù\u001c60ss¯ðì\u0088)\u0007f4£nß¼\u001cÐY\u0015\u0096\u0015Ó(\u000f¯L\u0080\u0089LÆ\u0018\u0003r?±|î¹HöG3to®¬üé\u0010&UbÎ\u009fèÜ©\u0019@V\u000b\u0092\u0096Ï«\fþI9\u0086\u000fÂÏÿà<¬y1¶BòÐ/\u0094lü©-æP\"\u0089_×\u009câÙp\u0016oR\u009c\u008fÖÌä\t8F}\u0082Ä¿\u008düA9uv4²Çïß,\fi6¦yâ²\u001fÏ\\S\u0099iÖ,\u0012£O\u0084\u008cPÉ\u001c\u0006(B§\u007fÔ¼\u000eù\\6prµ¯®ìH)\tf ¢¿ßì\u001c\u0006YT\u0095\u0088Ò\u00ad\u000f¯L@\u0089\fÅ\u0085\u0002ä?õ|0¹[õ\u00912àoå¬>é\u0004%ØbÏ\u009füÜ6\u0019DU\u0098\u0092ÝÏ¤\fvI:\u0085ÈÂÇÿô<.y|µ\u0090òÕ/Rl;©`å\u0081\"Ï_\u0013\u009cmÙ0\u0015§R\u0088\u008fTÌ`\t,E«\u0082Ð¿\u0012üX9|u±²\u0092ïL,\u0005i$¥£âè\u001f\n\\P\u0099tÕ©\u0012¶O\u0017\u008cDÈ\u009d\u0005«Bÿ\u007f[¼\føØ5¹r°¯|ì^(\u0095e²¢¬ß+\u001cPX\u0092\u0095ØÒü\u000ftL\u001d\u0088ÌÅÃ\u0002¤?p|<¸ÈõÇ2ôo.¬sè\u0085%Ñb\\\u009frÜ4\u0018\u0093UØ\u0092\u001aÏ \fdH¨\u0085\u0084ÂTÿ`<,xøµ×ò\u0004/^lc¨µåÂ\"L_\u0002\u009c$Ø£\u0015èR\n\u008fPÌt\b¡E´\u0082D¿\u0010ûÜ8èuç²\u0014ïN+\u0093h¥¥óâ|\u001f\u0012[Ô\u0098³Õø\u0012:O@\u008b\u0084Èß\u0005¤Bt\u007f\u0000»Ìø\u00985÷r$¯~ë\u0083(Õeä¢lß\"\u001bÄXÃ\u0095\bÒ*\u000fpK\u0094\u0088ÉÅJ\u0002d?0{¡¸\u0093õT2`o\u007f«¬èÆ%\u0014bH\u009f(Ûé\u0018\u0080UK\u0092\u001eÏ#\u000bðH·\u0085HÂQÿn;¯x÷µ\u0000òU.©k\u009a¨Ýå#\"C^\u0095\u009b´Øÿ\u00152RM\u008e\u009aË´\b¤E\u0012\u0082w¾¿ûò8¦u'²Tî\u009e+Ñhê¥7âu\u001e\u008e[Í\u0098¨Õ?\u0012lN\u0086\u008bÔÈ\b\u0005aB=~Û»\u008cøX57rd®¾ëÎ(\u0015e%¢$Þÿ\u001b×X\u0004\u0095^Òk\u000eµKÄ\u0088KÅ\u0014\u0002$>£{è¸\nõP2tnå«£è\u0019%\u000b\u0000;<ì\u0000w<¥yö¶\u0000ó_/\u008blæ©õæ\u0004#H_½\u009c²Ùõ\u00162S\\\u008f¸Ì©\tÿF,\u0083A¿\u009eüÙ9úv|³\u0007ï\u008e,Ôiñ¦\"ã;\u001fÄ\\\u0094\u0099æÖ9\u0013vO\u0087\u008cÄÉ\u0015\u0006'Cz\u007fÈ¼ÉùQ6dsk¯üì\u0088)\u001df&£,ßð\u001cÀY\u001f\u0096_Ó}\u000f¹LÅ\u0089\u0002ÆL\u0003*?±|ÿ¹\u001cö]3vo©¬Ýé\b&Ub\u0091\u009f\u00adÜú\u0019\u0014V\u0002\u0092\u008cÏ¥\f÷I\u0012\u0086IÂ\u0099ÿ¥<¬ye¶\u0019òÍ/\u009cl¯©\u001dæf\"¾_ù\u009cÉÙ\u0015\u0016;RÁ\u008f\u0094Ìû\tlF8\u0082Ä¿\u0090ü\u000f9<vv²\u0081ïÍ,\u001bid¦-âü\u001f\u0089\\D\u0099{Ö{\u0012±OÊ\u008c\u0014ÉS\u0006\u007fBú\u007fÓ¼\tùL6Pr¹¯ñì\r)[fu¢¸ß°\u001cDYV\u0095\u0089Ò¦\u000f÷L\u0014\u0089EÅ\u0097\u0002ª?¸|u¹\bõ\u008f2àoÿ¬,éF%\u0091bÝ\u009fëÜt\u0019\u001dUÌ\u0092\u0099Ïµ\fkI<\u0085\u0095Â\u0098ÿ <yy(µÔò\u0099/Glh©4å\u009d\"\u008c_\u0005\u009chÙ0\u0015ýR\u0098\u008f]Ì{îÌÒ7\u0097cX\u0082\u001dËÁU\u0082(Gs\b\u0083ÍÀ±\u0012r97pø»½Æa]\"#çv¨ñmÙQ\u0016\u0012\u0015×v\u0098¸]Ë\u00013ÂX\u0087hH®\r¯ñA\u0000 <ñy¸\u0000!<üù\u008d\u0000v<\u00adyê¶DóC/\u0088lª©òæ\u0001#I_Ø\u009cùÙ°\u0016:S]\u008f\u009aÌ£\tøF1\u0083K¿\u009eü\u00949æv5³Mï\u0089,\u0094i¤¦=ão\u001f\u008f\\\u009d\u0099 Ö7\u00138OÄ\u008c\u0090É\n\u0006)Cf\u007fÀ¼Åù\u001e66sq¯±ìÍ)Tf}£,ß¼\u001cËY\u0013\u0096IÓe\u000f±LÎ\u0089\u0018Æ\u0016\u0003g?¢|ù¹\tö@3eo\u0089¬ôé\u0001&]b\u0099\u009f¦Üà\u0019HV\u000b\u0092\u0091Ï¢\fâI=\u0086EÂ\u0091ÿç<¥yc¶\u0004òÐ/\u009clá©2æR\"\u008d_Õ\u009cáÙ~\u0016kR\u0081\u008fÐÌô\t$F%\u0082Ô¿\u008bü\\9!vr²\u0092ïÍ,\u0015i!¦>â´\u001fÍ\\\u001d\u0099'Öd\u0012¬O\u0099\u008c@É\u0007\u0006(B½\u007fÆ¼\u001eùY6irµ¯²ì\u000e)Ffa¢¡ßý\u001c&Y_\u0095\u008eÒ¬\u000fñL\u0012\u0089\u0011ÅÈ\u0002ÿ?°||¹\bõ\u009d2¦o¬¬pé@%\u009fbß\u009fýÜ9\u0019EU\u0082\u0092ÌÏª\f2Is\u0085\u008cÂÍÿ©<lycµÄò\u0090/\\lh©4åÀ\"È_\u0017\u009c'Ùe\u0015±RÍ\u008f\u001aÌ4\t\"Eº\u0082Ë¿\u0014üE9&uµ²Ðï\u001c,]ij¥´âß\u001f\u0000\\]\u0099lÕ¨\u0012°O\r\u008cVÈ\u008e\u0005©Bù\u007f\u0005¼\u0005øÃ5är°¯|ì\b(Ôeà¢åß>\u001cVX\u0091\u0095ÑÒí\u000fzLS\u0088\u009eÅÛ\u0002¤?m|<¸ÏõÕ2äo/¬tè\u0086%ÛbF\u009fgÜ;\u0018ÇU\u008c\u0092SÏd\f~H½\u0085ÅÂ\u0011ÿ`<'xøµ\u0083òO/\u001bl(¨ÿå\u0080\"\u0001_K\u009ccØë\u0015¼RH\u008f\u0014Ì \bìE¸\u0082\u0013¿Yû\u00928¬uû²\u0017ï\u0002+\u008bh¡¥äâ\b\u001fA[\u0099\u0098¥Õã\u0012-OP\u008bØÈ\u009c\u0005îB!\u007fN»\u008føÌ5ír?¯rëÀ(\u009de ¢7ß8\u001b\u0080Xß\u0095\u001fÒ=\u000fyK\u0085\u0088ÂÅ\f\u0002j?r{³¸Ìõ\r2no~«½èÉ%\u001fbJ\u009fmÛ\u0097\u0018ÈU\u0005\u0092TÏ`\u000bøHõ\u0085\u000eÂFÿa;¡xýµMò\u000b.Ükµ¨¸å@\"\u0019^È\u009bôØ \u0015uR\u0013\u008eÔËà\b¬E%\u0082Y¾ËûÕ8îut²\bî\u0088+×hç¥%âq\u001e\u008d[Ú\u0098ôÕb\u0012zN\u008b\u008bÔÈ\u0005\u0005hB5~Ý»\u008cø\u001651r|®°ë\u0088(Ref¢,Þ¼\u001bËX\u0013\u0095IÒe\u000e±KÎ\u0088\u0018Å\u0016\u0002f>¿{ø¸\u0011õ\u001a2in¢«öè\u0001%Ba´\u009e\u009cÛÙ\u0018,U\f\u0091ÙÎù\u000b\u00adH|\u0085\u000fÁÓþé;¬x#µ-ñ\u0099.Úk¨¨|åT!\u0095^È\u009báØ?\u0015zQÈ<\u0099\u0000HE\u001c\u008aàÏ©\u0013bP\u0004\u0095CÚ½\u001fðc' \u0014åG*\u0080oõ³jðP5\u0015z\u009a¿½\u0083iÀ\f\u00058ÁvýÎ¸\u009aw;2*îï\u00adÄh\u008e'?â(\u009e\u008e]Ï\u0018\u009d×Z\u0092wNð\r¶Èú\u0087PB2~á=§ø\u0098·\\rq.òí£¨\u009fgj\"\u0015Þò\u009d¥X\u008b\u0017\u007fÒ\u000e\u008eèM»\bfÇY\u0082\u000e¾í}û8 ÷W²\u0000nÂ-³è,§\u0013bS\u001eÁÝ®\u0098aW \u0012\u0003ÎÂ\u008d°H}\u0007oÂRþ\u008f½\u0098x77kò_®\u0093mÇ(;çF£\u008a\u0000s<¸yú¶\u0002óQ/\u0099\u009df¡¥ÞIâ\u0082§Àh=-kñ£\u0000'<åy£¶mó9/\u0081lá©¯æ@#%_\u0085\u009cäÙó\u0016=S\\\u008f\u0097Ì¨\t¤F1\u0083C¿\u009eüÓ9úv1³DïÅ,\u0098iÿ¦Yãa\u001f\u0095\u0000v<\u00adyê¶D\u0000;<¥yþ¶Dó\u0018/\u0088l±©äæ\u0005#C_\u009e\u009cäÖ½êl¯8`Ä%\u008dùFº \u007fg0\u0099õÔ\u0089\u0003J0\u000fcÀ¤\u0085ÑYN\u001atß1\u0090¾U\u0099iM\t>5¯p¾¿Kú\u0000&Úe« ¾ïE*OV\u0093\u0095óÐª\u001foZ\u000e\u0086ØÅå\u0000çOt\u008a\t¶çõ\u009d0\u0081\u007fdº*æÁ%\u0091`¢¯pê+\u0016ÎU\u0093\u0090êß/\u001afF\u009a\u0085ÎÀ\u001f\u000f,J1vÖµ\u0081ðX?sz:¦ðå\u0085 \u0010o*ªoÖà\u0015ÇP\u0013\u009f\u0010Ú%\u0006ÃE\u0081\u0080eÏ\b\n\u000e6ýuµ°Nÿ\u0014:7fê¥¿à\u000f/Zk\u0084\u0096ö>o\u0002°Gó\u0088\u0002Í\u0012\u0011\u0097R¶\u0097ñØ\b\u001d\u000eaÐ\u0000\"<åy±¶_\u0000m<\u009cyê¶\u000bóF/\u0095l¬©ñæ\u0012\u0015e)\u009flÿ£/æz:¬y\u0089¼Þó06{\u0000m<\u0085yë¶ óU/\u008fl¼©ææ\u000f#U_\u009d\u009c JNv\u00893Êü!¹ge»&\u009eãÙ¬4i|\u0015æ\u0000E<¾yê¶\u000bóB/Ül«©ææ\u0005#M_\u008c\u009c\u00adÙþ\u0016;S\b\u008f\u0091Ì¶\téF6\u0083P¿ÐüÖ9ûv;³NïÌ,Ïií¦$ãt\u001fÈ\\Ã\u0099åÖ.\u0013NO\u008d\u008cÕÉ\u000b\u0006\u0000Cu\u007f\u0093¼ÄùB6d\u0000A<¨y¸¶\u0000óY/\u008fl¸©øæ\u0001#U_\u009d\u009c Ùªe\u001b\u008c©°Wõ\u0004:Ì\u007f§£gàA%Jjÿ¯¦Ór\u0010[U\r\u009aÊß³\u0003n@\u0004\u0000A<¨y¸¶\u0000óY/\u008fl¸©øæ\u0001#U_\u009d\u009c Ù°\u00169SP\u008f\u0080Ì²\tíFb\u0000A<¨y¸¶\u0007ó\\/\u0095l«©ÿæ\u0005#H_Â\u0000W<¯yû¶DóU/\u008al\u00ad©úæ\u0014#\u0016.u\u0012\u009cW\u008c\u00983Ýh\u0001§B\u008f\u0087ÅÈ0\u0000v<\u00adyê¶DóC/\u0088lª©àæ\u0014#\u0017_\u008e\u009c¥Ùâ\u0016|S\\\u008f\u0096Ì\u0083\tàF1\u0083G¿\u009bü\u009c9µvt³Fï\u0099,Öiç¦$ãu\u001f\u0087\\Ú\u0099¨Ö?\u0013lO\u0086\u008cÔÉ\b\u0006aC4\u007f\u009b¼\u008cùX6dsy¯ºì\u0088)\\f4£uß¨\u001cÁY\u001f\u0096ZÓ \u000f§LÔ\u0089\u000eÆ\\\u0003p?ù|¼¹Iö\t3=oì¬¿é\u000b&Rb\u0096\u009f\u00adÜ÷\u0019\u0014V\u000b\u0092ÑÏä\fëI|\u0086\bÂÔÿà<¬y+¶Pò\u0092/Ølü©tæ\u001d\"Ì_Ã\u009cùÙk\u0016<RÈ\u008f\u0094Ìý\tlF8\u0082Ä¿Ãü\b9*vp²\u0094ï\u0082p%Lô\t½Æ\u000f\u0083P_\u008e\u001cíÙÕ\u0096\u0004S]/\u0098ìé©¼fw#Jÿ\u0094¼±yÝ64óLÏ\u0090\u008c\u0091I¤\u0006jÃ\u0005\u009fÉ\\Î\u0019õÖ7\u0093}o\u0099,\u0091é¸¦ic:?Çü\u0092¹Yvf31\u000f\u0080ÌÇ\u0089\u001eF.\u0003qß¼\u009cøY#\u0016\fÓJ¯²lÌ)\u0005æV£c\u007f´<Ëù\u001d¶\u0015sKO\u0086\fÖÉ#\u0086\u001fCv\u001f½Üï\u0099\bV[\u0012\u009eï¤¬÷i\u001c&\u0001â\u008e¿µ|÷9=öY²Ø\u008fìL²\t}Æ\u0001\u0082\u009c_ß\u001c\u00adÙy\u0096VR\u009d/ßìõ©!f0\"ÍÿÊ¼¥yi6=òÁÏÂ\u008c\u0010I#\u0006uÂ\u008a\u009fÞ\\S\u0019\"Öy\u0092¼oÌ,\u0003é\u0011¦`b°?Äü\u001a¹Lvy2ù\u000fÖÌ\u001d\u0089_Fu\u0002¡ß°\u009cVY\u0011\u0016%Ò´¯½lAí\u0016ÑÝ\u0094\u009f[`\u001e4Âú\u0000!<ý\u0000;<ìy¸îØÒ\u0013\u0097QX¬\u001dúÁ6ì¯Ðh\u00950Z\u009f\u001fÌÃ\u0016\u0080$Eh\nÁÏ\u009f³\rpw\u0000v<\u00adyê¶DóD/\u009el\u009b©ñæ\u000e#H_½\u009c²Ùõ\u00162S\\\u008fÔÌý\t¬F>\u0083Q¿\u009eüß9üv=³Oï\u0082,\u0090i÷¦$ã~\u001f\u008c\\À\u0099©Öl\u0013cOÄ\u008c\u0090É\\\u0006!Cr\u007fÀ¼\u0084ù\f6=s`¯¹ìÇ)\u0012fh£\u007fß¬\u001cÆY\u0014\u0096HÓ!\u000fôL\u0081\u0089QÆ\u0005\u0003$?÷|ó¹\nö^3eo¯¬ìéC&\u0019bÜ\u009f³Ü´\u0019@V\f\u0092ØÏä\fãI(\u0086JÂ\u0090ÿ´<¬ye¶\u0004ò\u008b/Ál³©tæ\u0000\"Ì_Å\u009c¤Ùp\u0016<R\u0081\u008fÒÌ \tdF9\u0082\u0097¿Äü\u001e9,v`²Î\u0003ü?9z6µ\u0091ðÅ,\to=ªaåÆ \u008d\\O\u009fuÚ1\u0015ÒPÚ\u008cð°Fõo:\u008e\u007fÇ£Eàz%4j\u0097¯¿ÓN\u0010gU\"\u009a£ßÖ\u0003\r@p\u0085>Êû\u000f§3Np\u0006µ:ú«?Þc\u0000 Oås*úoë\u0093\u001fÐ\u0010\u0015#Zù\u009f«ÃG\u0000GE\u0096\u008a¿Ïäó\u00110\\u\u008fº¸ÿç#n`\u0011¥Àêø/¿Sj\u0090&Õõ\u001a¢_\u009c\u0083lÀ\u001a\u0005ËJ\u0080\u008f½³bð%5ËzË¿\u009dãH \u0000eýªÉîX\u0013kP1\u0095ÞÚ\u0095\u001eHCz\u0080!Åò\n×NPsc°9õë:\u0087~\u000e£Bàd%£j×\u0000s<¸yú¶\u0007óQ/\u009fàñÜ6\u0099nVÁ\u0013\u0092ÏH\u008czI6\u0006\u009fÃÁ¿S|)90öë³\u008co\u0002,bé8¦Øc\u009b_B\u001c\u000fÙ1\u0096ÇS\u0098\u000f^ÌN\u0089oF¦\u0003¾ÿ\\¼1y36ôóª¯wl\u0010)Ïæð£¶\u009f\r\u0000i<ªy¸¶LóD/\u0085l¸©ñæ\u000f#J_Ð\u009c°Ùò\u0016\u0015SE\u008f\u0084Ì\u0084\tíF,\u0083E¿Ùü\u009c9µvi³\u001dïÌ,\u009fiñ¦>ãx\u001f\u008d\\Ò\u0099éÖ\"\u0013}O\u0080\u008c\u0097ÉU\u0006hCo\u007fÀ¼\u008cù\u000e6%sb¯üìÜ)\u0016f\t£aß¨\u001càY\u0011\u0096HÓi\u000fôL\u009d\u0089LÆC\u0003y?ë|á¹\u001cöV3Io¡¬èé &Qb\u0088\u009f©ÜÏ\u0019G\u0000'<\u0091y¸¶Yó\u0010/\u0092l\u00ad©ãæ@#h_\u0099\u009c°Ùõ\u0016tS\u0001\u008fÚÌ§\téF,\u0083p¿\u0099üÑ9ív|³\tï×,Îiå¦\"ã<\u001f\u009b\\À\u0099âÖ%\u0013|O\u0090\u008c\u0090ÉA\u0006hC3\u007fÆ¼\u008bùX6os0¯¹ìÆ)\u0017f/£hß½\u001cñY\"\u0096uÓK\u000f»LÍ\u0089\u001cÆW\u0003j?µ|ò¹\u001cö\u001c3Jo\u009f¬×é*&\u001eb\u008f\u009f¼Üæ\u0019\tVB\u0092\u009fÏ\u00ad\föI%\u0086\u0000Â\u0080ÿ¢<Åy5¶Tò´/Ýlü©5æ\t\"Å_\u0083\u009còÙ1\u0016nRÈ\u008fÀÌâ\t\u0005Fu\u0082\u0094¿\u0090üA9hvr²\u0095ïÂ,\u001bi0¦yâ³\u001fÆ\\\\\u00993Öx\u0012ºOÀ\u008c\u0004ÉH\u0006!Bô\u007fÛ¼Lù\u0018\u0000s<¸yú¶\u0007óQ/\u009e@Þ|\u00199Aöî³½og,Ué\u0019¦ícü\u001f:Ü\u001d\u0099\u0014V\u009e\u0013¦Ïd\u008cWI\u0011\u0006ÎÃªÿ'¼6y\u00146Ùó\u008d¯|l,)\u0018æÆ£\u0090_e\u001ceÙY\u0096ÓS\u0094\u000fsÌ*\u0089ñFØ\u0003\u0082?wü}¹¨v\u009d3\u0092ï\u0005¬%iï&ðã\u0098\u009fQ\\u\u0019úÖ±\u0093\u0093OD\f=Éá\u0086èCÆ\u007f\t<\u0018ù½¶ísÉ/\u001cìZ\u0000t<®yÛ¶\bóY/\u009fl£©¼æ\u001b#\f\u0000 <öy¸¶\u0010óQ/\u009bl\u0080©ææ\u0005#J_Ö\u009c·Ùå\u0016>S[\u008f\u0080Ì²\tåF6\u0083C¿Øü\u008c9¤vt³mï\u008d,Ìiì¦~ãq\u001f\u0081\\Ú\u0099¨\u008cé°}õ<:Æ\u007f½£Kàh%7j\u008b¯\u0085ÓX\u0010oU2\u009aíß\u0085\u0003\u0018@,\u0085eÊ\u0094\u000fè3\u0015pYµmuBI\u0094\fÚÃ!\u00863Zê\u0019ËÜ\u0091\u0093%Vn*çé\u008f¬Éó.Ïõ\u008a²E\u001c\u0000\u001bÜÐ\u009fòZª\u0015YÐ\u0016¬\u0080o¡*èåb \u0005|Â?ûú µip\u0013LÆ\u000fÌÊ¤\u0085m@\u001f\u001c\u009dßÀ\u009a§U(\u0010dìÙ¯\u008ajø%<àa¼È\u007f\u0089:Cõ9°l\u008cÃOÔ\n\u0000Å<\u0080h\\ö\u001f\u0095ÚX\u0095mP&,îïÇª\beD -ü¬¿Øz]5\u0006ð|Ì \u008f°JQ\u0005\u000bÀv\u009cà_¡\u001a[Õ&\u0091Ålý/©ê\u0018¥Ia\u009d<¡ÿèº#u11\u008b\f±Ïô\u008a{E\\\u0001\u0088ÜÄ\u009fðZe\u0015\u001eÑ\u0094¬Èoý*|å%¡×|Â?¬úuµ2qÛL\u008d\u000fPÊ0\u00850AÄ\u001cÔßT\u009a}U/\u0011ªì\u0084¯Mjj%3áå¼\u0088\u007f\b:Eõm±±\u008cØO\u0013\n?Å>\u0081ä\\¥\u001f^Ú\u0007\u0095\u007fQ½,àïGªHf\u0084!°üì¿\u0018zT6ÒñùÌ¼\u008fqJ\u0002\u0006ÂÁ£\u009cô_ \u001a\\Ö\u0088\u0091\u0099lð/,êX¦\u0094a\u0089<ºÿ(ºlvÄ1\u008d\f¿Ï:\u008a(FÎ\u0001\u008dÜB\u009f9Zl\u0016ÃÑÔ¬\u0000o<*hæ¤¡Ð|Z?yú&¶ q\u0088LI\u000f\u0003Ê\u0018\u0086þA\u009d\u001cRß@\u009aaV¨\u0011 ìU¯\u000fj7&ðá¥¼i\u007f:;íöÓ±£\u008cUO\u0004\u000bÏÆò\u0081\u00ad\\j\u001f\u0004Û\u0084\u0096üQ±,cï\u0013«Ìf\u0081!\u0085ü^¿1{÷6\u008fñ±Ìx\u008f+KÞ\u0006\u0089Á¶\u009c`_h\u001bÈÖ\u0089\u0091Cl>/$ëÊ¦\u0091aF<5ÿa»¿vÐ1\f\f8Ït\u008b FÜ\u0001AÜ\u0002\u009fp[¤\u0016\u008cÑM¬\u0010o9+çæ¢¡\u0010|\u0018?:ûÕ¶¬qPL+\bÈËû\u0086¿A\u0018\u001cUØ\u009d\u009b¡Vè\u0011#ì\u0005¨Âkü&±áf¼\u0015xÆ;\u0081ö´±+\u008cXH\u0092\u000bÆÆü\u0081|\\&\u0018ñÛ\u0080\u0096´QW,,è×«\u009bf\u0004!-üq¸\u0098{Õ6\u0010ñ5Ìh\u0088ÿKÐ\u0006\fÁ8\u009ctX \u001bÜÖ\b\u0091D[íg!\"uí\u0089¨Ýt\u00117%òy½ßx\u0084\u0004AÇ|\u0082/Mÿ\bÞÔ\u0019\u0097-Ra\u001dµØÉä\u001d§\fbe-¹èÍ´\u0001wU2iýô¸·D\u0005\u0007QÂ9\u008døH¥\u0014L×\u0012\u0092×]¥\u0018\u00ad$Oç\"¢Ùmà(¾ôz·0rË=áøá\u0084(GT\u0002\u0080ÍÑ\u0088âTj\u0017\u0019ÒÓ\u009d\u009cX§dz'vâ\u008c\u00adÙh¶4!÷u²\u0089}Ý9\u0011Ä%\u0087yB\u008d\r\u0095ÉW\u0094JW1\u0012øÝ\u0086\u0099R¤Xg3\"ùíÉ©\u0000tQ7\u001eòí½\u008fyb\u0004\u0019Ç \u0082þMº\tpÔ\u000b\u0097!RÜ\u001dîÙ\tä]§\u0091b¥-ùé\r´\u001cw\u00952©ýý¹1DE\u0007\u0099Âä\u008d§I5\u0014A×É\u0092\u0088]µ\u0019|$\u0002çÇ¢Õm½)\u007fô\u0018·Ër\u009f=¢ùT\u0084'GÅ\u0002ÝÎ\f\u00898Td\u0017\u008dÒÆ\u009eFY}d/'øâ\u008b®^i*4h÷µ²\u0092~\u001d9QÄe\u0087¹BÍ\u000e\u0001ÉU\u0094iWé\u0012³Þl\u0099\u0017¤+gî\"\u0080î[©\u0011t\u00917¸òù¾vy\u0015\u0004×ÇÀ\u0082³Nw\t\nÔì\u0097ÿR\u00ad\u001eHÙRä\u009d§Ñbå.9éM´\u0081w\u00882éþ=¹qD\u0085\u0007ÙÂí\u008ehI3\u0014\u0089×Õ\u0093E^|\u0019)$Èç\u008e£Sn)))ôó·¬sW>kù.\u0084ÀG\u009b\u0003QÎQ\u0089xT¤\u0017ÐÓ\u0001\u009eRY&dÿ'»ã@®\u001ai94¦÷ü³\t~\u00069\u0091Ä¥\u0087ùC\r\u000eAÉ\u0095\u0094©Wý\u0013wÞ\n\u0099Ë¤\u00adgé#cî\b©ÏtÑ7¬ó9¾Py\u0081\u0004ÅÇò\u0083=N8\t\u0085ÔÅ\u0097íSu\u001e7Ùàä\u0093 Wcj.\féß´\u008dp\u001b3eþ8¹ÿD\u0082\u0000MÃe\u008ezIµ\u0014\u0080Ð\u0016\u0093Z^l\u0019¹$\u0096à\u0001£Uni)½ôñ°\u0005sY>mù¡\u0084õ@@\u0003\u001bÎ\u0091\u0089\u00adT\u00ad\u0010LÓ\u0006\u009eýYûd¸ wãK®Ðiã4¥ðp³\u0011~ò9\u0097Äí\u0080mC\u000f\u000eèÉ\u009b\u0094¯Pr\u0013\u0004Þ×\u0099\u0095¤\u0096`h#\bî\u0080©Ýu\f08óy¾\u009dyÈ\u0005\u0015Àr\u0083}N±\tÅÕ\u0019\u0090-Sa\u001eµÙÉå\u001d Qce.¹é\u009fµDp\u00013<þï¹¿E\u001e\u0000YÃm\u008e¡Iõ\u0015\tÐ]\u0093\u0091^¥\u0019ù%\rà\u001c£\u0095n©)ýõ1°Es\u0099>\u00adùá\u0085h@I\u0003\u009dÎÑ\u0089åU9\u0010MÓÜ\u009eÕYée= qã\u0085®Ùi¤5gðu³\u0081~\u0089:HÅu\u0080<CÂ\u000e\u0087Ê\u0015\u0095}P?\u0013ÒÞ\u0089\u009aP¥n`*#Àî\u009bªQuQ0xó¤¾Ðz\u0001\u0005RÀ&\u0083ÿN»\n@Õ\u001a\u00909S¦\u001eüÚ\tå\u0006 \u0091c¥.ùê\rµAp\u00953©þýºwE\n\u0000ËÃ\u00ad\u008eéJc\u0015\bÐÏ\u0093Ñ^¬\u001a9%Pà\u0081£Ånò*=õ8°\u0085sÅ>íúu\u00857@ê\u0003\u0091ÏX\u008afU2\u0010øÓ\u0093\u009fYZ'e1 ôã\u008b¯^jy5)ð®³É\u007fT:ZÅn\u0080°CÍ\u000fZÊU\u0095iP½\u0013ñß\u0005\u009aY¥m`¡#õï\tª\u0014u×0¥óñ¿Yz\u0000\u0005ÒÀÁ\u0083¯Ot\n\u0003Õ\u0097\u0090äS¯\u001fqÚ\fåÅ ¾c£/1ê\u0019µÃp¶3¥ÿtº2EÎ\u0000¬Ã¿\u008fmJ\u000e\u0015ÀÐ \u009c\u0018_%\u001ad%\u0090àÁ¬\u0005o *}õê°Å|\u0019?-úa\u0085µ@É\f\u001dÏQ\u008aeU¹\u0010ÍÜ\u0001\u0000 <ìy¸¶Dó\u0010/Ülè©´æ@#\f_Ø\u009cäÙù\u0016:S\b\u008fÜÌ´\tõF(\u0083A¿\u009füÚ9¨v ³Bï§,Ýiá¦ ã_\u001f\u0084\\ß\u0099 Öm\u0013%OÙ\u008c\u0090É[\u0006=Cz\u007f\u0084¼Éù\u001e6-s~¯¹ìÌ)Sf`£*ßþ\u001c\u0084Y\u0004\u0096^ÓC\u000f±LÅ\u0089\u001cÆ{\u0003h?»|¼¹Uö\t3 \u0000)<ìyã¶Dó\u0010/Ülè©´æ@#\f_Ø\u009cäÙ°\u0016|S\b\u008fÔÌà\t¬Fx\u0083V¿\u0095üÈ9ýv&³Nï×,\u0098i¤¦pã<\u001fÈ\\\u0094\u0099 Öl\u00138OÄ\u008c\u0090É\\\u00065C4\u007fÀ¼\u008cùX6ds0¯üì\u0088)Tf`£,ßø\u001c×Y\u0004\u0096^Ó|\u000f L\u0080\u0089QÆ\u0018\u0003s?¹|ò¹\fö[3woâ¬ëé\u0001&Db¨\u009f¡Üù\u0019\u0005VC\u0092\u008dÏ°\f¸I|\u0086NÂ\u0081ÿ®<ïy,¶Mò\u009f/Òl ©}æ\u0000\"\u0097_\u0098\u009c¤Ùp\u0016<RÈ\u008f\u0094Ì \tlF8\u0082Ä¿\u0090ü\\9hv4²ÀïBÓ\u0080\u0096ÆY!\u001cuÀ¹\u0083\u008dFÑ\t%Ìi°½s\u00816Õù\u0019¼m`ì#\u0089æÉ©\flqP¥\u0013éÖÄ\u0099\n\\e\u0000©Ãý\u0086ÁI\u0015\fYð\u00ad³ñvÅ9\tü] ¡c§&|éY¬\u0004\u0090÷S§\u0016&Ù\u0001\u009cU@\u0099\u0003íÆ1\u0089\u0005LI0\u009dóá¶5y$<Mà\u0091£åf))}ìAÐ\u0095\u0093ÙVp\u0019qÜE\u0080\u0089CÝ\u0006!Éu\u008däp\u008d3Ñö%¹i}½ \u0081[\u0088gC\"\u0001íþ¨ªtd7\u0013òR½»xö\u00043Ç\u0004\u0082\u001cMÎ\b½Ôk\u0097TR\u0000\u001d\u008dØ¬än§3b'-Æè¶´rw,2\nýß¸ÏD3\u0007)Â\u000e\u008dÙH\u0080\u0014k×\"\u0092è]Ý\u0018Ç$2çw¢øm\u009f(\u0098ôS·1rî=Úø\u0094\u0084\u0003Gb\u0002«Íæ\u0088ÂT\u0014\u0017{Òê\u009dïXßd\u001e'Wâ£\u00adæhÀ\u0000 <ìy¸¶DóM/Ülè©´æ@#^_\u009d\u009c°Ùå\u0016.SF\u008fÏÌà\t¬F%\u0083\u0004¿Ð\u0000s<¸yú¶\u0002óQ/\u009e\u0000(<¸yù¶\u0003ó\u001e/\u008cl©©ææ\u0005#B_\u008c\u009c\u0081Ùü\u00169SE\u008f\u0091Ì®\tøFq\u0083\u001f¿\u008dü\u00879þv5³RïÌ\u0000s<¸yú¶\u0002óQ/\u009f(_\u0014\u008eQÇ\u009e}Û:\u0007íDÔ\u0081\u009fÎv\u000b<wé´\u0093ñ\u008e>\n{w§ðä\u009f!Ó\u0000(<\u00ady¶¶\u0010óQ/\u008el¯©ñæ\u0014#\u0005_Ã\u009c¹Ù«\u0016*SI\u008f\u0086Ìà¡>\u009dõØ·\u0017OR\u001c\u008eÕ\u0000 <ñy¸¶\u0002óE/\u0092l«©àæ\t#C_\u0096\u009cìÙ¹\u0016|SS\u008fÔÌà\túF9\u0083V¿ÐüÝ9Äv=³Sï\u0098,\u0098i¹¦pãx\u001f\u0087\\×\u0099õÖ!\u0013}O\u008a\u008cÄÉR\u0006/Cq\u007f\u0094¼éù\u00146!s}¯¹ìÆ)\u0000f3£Nß¡\u001cðY\u0011\u0096[ÓF\u000fµLÍ\u0089\tÆ\u0010\u0003#?\u0091|»¹Aö\u000f3 oì¬þé\u000b&BbÜ\u009fàÜâ\u0019\u0001V^\u0092ØÏ\u00ad\f°Ia\u0086\bÂÄÿû<¬y1¶\u0004òÌ/\u009clé©\u0018æI\"\u009f_Ì\u009cªÙ<\u0016yR\u0086\u008fÓÌô\t$F#\u0082Ä¿ÙüW9cv=²Àï×,Xid¦0âü\u001fÉ\\8\u0099)Ö\u007f\u0012¬Oÿ\u008c\u0019Éa\u0006&Bµ\u007fÄ¼\bù}6rrµ¯òì\u001c)xfi¢¿ßì\u001c\u0001Y^\u0095\u0099Òº\u000f¼LG\u0089OÅ\u0094\u0002\u00ad?ó|7¹\u000fõØ2à\u0000,<ì\u0000)<÷y¸¶DóM/\u0081ló:þ\u00063Cu\u008cÅÉ\u008f\u0015DVz\u0093-ÜÁ\u0019ÔeO¦vã\",Ïi\u0088µGöx3.|Â¹\u009b\u0085UÆ\u001e\u0003;Lì\u0089\u0093ÕH\u0016FSu\u009cêÙ¥%_f\u0006£qì¶)î\u0000)<÷\u0000w<¥yö¶\u0000ó_/\u008blæ©õæ\u0004#H_½\u009c²Ùõ\u00162S\\\u008f¸Ì©\tÿF,\u0083A¿\u009eüÙ9úv|³\u0007ï\u008e,Ýiâ¦?ãn\u001f\u008d\\Á\u0099îÖ \u0013wO\u0085\u008cÔÉ[\u0006dC4\u007f\u0086¼Ùù\u00166'sd¯µìÇ)\u001afh£ißñ\u001c\u0084Y\u000b\u0096\u001cÓ(\u000f½LÆ\u0089LÆ\u0010\u0003p?©|ì¹\rö[3foì¬ëé\u0010&Rb\u009d\u009f©Ü÷\u0019@V\r\u0092ÅÏù\f°I{\u0086]Â\u009aÿ¤<éy>¶Mò\u009e/Ùlì©sæ\u0000\"Ê_\u009e\u009c¤Ù#\u0016hR\u008a\u008fÕÌá\t/F8\u0082Ù¿\u008dü\\9iv$²Éï\u008c,\u0003id¦0âü\u001f\u0088\\T\u00994Ön\u0012\u009bOÈ\u008c\u0019É_\u0006cBü\u007fÛ¼L\u0000 <öy¸¶Có_/\u009el½©þæ\u0013#\u000b_Ø\u009c¹Ù¹\u0016gS\b\u008fÔÌ½\tñFq\u0083\u001f".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 4680);
        f1031 = cArr;
        f1037 = new StringBuilder().append(m840(2217, 106, (char) 0).intern()).append(bb.f1216).append(m840(2323, 132, (char) 28677).intern()).append(m840(2455, 6, (char) 60773).intern()).append(m840(1369, 3, (char) 0).intern()).append(m840(2461, 2, (char) 0).intern()).append(m840(2463, 3, (char) 0).intern()).append(m840(1883, 6, (char) 0).intern()).append(m840(1889, 2, (char) 40270).intern()).append(m840(2466, 6, (char) 61099).intern()).append(m840(2472, 12, (char) 60552).intern()).toString();
        f1035 = new StringBuilder().append(m840(2484, 105, (char) 0).intern()).append(bb.f1216).append(m840(2589, 15, (char) 981).intern()).append(bb.f1216).append(m840(2604, 89, (char) 36055).intern()).append(m840(1883, 6, (char) 0).intern()).append(m840(1889, 2, (char) 40270).intern()).append(m840(2693, 6, (char) 0).intern()).append(m840(2699, 41, (char) 57558).intern()).toString();
        f1036 = new StringBuilder().append(m840(2740, 73, (char) 0).intern()).append(bb.f1216).append(m840(2813, 123, (char) 0).intern()).append(m840(1883, 6, (char) 0).intern()).append(m840(1889, 2, (char) 40270).intern()).append(m840(2936, 6, (char) 0).intern()).append(m840(2942, 67, (char) 16633).intern()).toString();
        f1038 = new StringBuilder().append(m840(3009, 10, (char) 0).intern()).append(bb.f1192).append(m840(3019, 33, (char) 0).intern()).append(1024).append(m840(3052, 23, (char) 36037).intern()).append(bb.f1211).append(m840(3075, 13, (char) 30050).intern()).toString();
        f1034 = new StringBuilder().append(m840(3088, FetchService.ACTION_ENQUEUE, (char) 62296).intern()).append(f1038).append(m840(3398, 538, (char) 23501).intern()).append(f1038).append(m840(3936, 65, (char) 0).intern()).append(m840(1372, 2, (char) 0).intern()).append(m840(GamesStatusCodes.STATUS_SNAPSHOT_CREATION_FAILED, 105, (char) 0).intern()).append(m840(1883, 6, (char) 0).intern()).append(m840(1889, 2, (char) 40270).intern()).append(m840(2466, 6, (char) 61099).intern()).append(m840(4106, 76, (char) 61285).intern()).append(m840(4182, 65, (char) 23547).intern()).append(m840(4247, 21, (char) 0).intern()).append(m840(4268, 6, (char) 0).intern()).append(m840(4274, 26, (char) 0).intern()).append(m840(4300, 6, (char) 0).intern()).append(m840(4306, 18, (char) 10367).intern()).append(m840(4268, 6, (char) 0).intern()).append(m840(4324, 17, (char) 0).intern()).append(m840(4341, 6, (char) 41293).intern()).append(m840(4347, 145, (char) 0).intern()).append(m840(4300, 6, (char) 0).intern()).append(m840(4492, 2, (char) 0).intern()).append(m840(2461, 2, (char) 0).intern()).append(m840(4494, 7, (char) 0).intern()).append(m840(4341, 6, (char) 41293).intern()).append(m840(4501, 35, (char) 15062).intern()).append(m840(4341, 6, (char) 41293).intern()).append(m840(4536, 2, (char) 0).intern()).toString();
        f1039 = new StringBuilder().append(m840(4538, 122, (char) 0).intern()).append(bb.f1211).append(m840(4660, 20, (char) 0).intern()).toString();
        int i = f1032 + 105;
        f1030 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0004 for B:5:0x0007 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m840(int i, int i2, char c) {
        int i3;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? (char) 0 : (char) 1) {
                case 0:
                    int i5 = f1032 + 119;
                    f1030 = i5 % 128;
                    switch (i5 % 2 != 0 ? (char) 26 : 'F') {
                        case 26:
                            cArr[i4] = (char) ((((long) f1031[i >>> i4]) + (((long) i4) - f1033)) - ((long) c));
                            i3 = i4 + 91;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f1031[i + i4]) ^ (((long) i4) * f1033)) ^ ((long) c));
                            i3 = i4 + 1;
                            break;
                    }
                    int i6 = f1030 + 107;
                    f1032 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    i4 = i3;
                    break;
            }
            return new String(cArr);
        }
    }
}
