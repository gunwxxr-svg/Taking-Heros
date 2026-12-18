package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ay extends WebView implements ai {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private JSONArray t;
    private JSONObject u;
    private c v;
    private af w;

    /* JADX WARN: Illegal instructions before constructor call */
    ay(Context context, int i, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;IZ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;IZ)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    ay(Context context, af afVar, int i, int i2, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, i2, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V");
    }

    static /* synthetic */ c a(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;)Lcom/adcolony/sdk/c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (c) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;)Lcom/adcolony/sdk/c;");
        c cVarSafedk_ay_a_7a7081726edf587e256a01ea3ef65a70 = safedk_ay_a_7a7081726edf587e256a01ea3ef65a70(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;)Lcom/adcolony/sdk/c;");
        return cVarSafedk_ay_a_7a7081726edf587e256a01ea3ef65a70;
    }

    static /* synthetic */ JSONArray a(ay ayVar, JSONArray jSONArray) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;Lorg/json/JSONArray;)Lorg/json/JSONArray;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (JSONArray) DexBridge.generateEmptyObject("Lorg/json/JSONArray;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;Lorg/json/JSONArray;)Lorg/json/JSONArray;");
        JSONArray jSONArraySafedk_ay_a_66580d5ad2fd73d9a6589844f645499c = safedk_ay_a_66580d5ad2fd73d9a6589844f645499c(ayVar, jSONArray);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;Lorg/json/JSONArray;)Lorg/json/JSONArray;");
        return jSONArraySafedk_ay_a_66580d5ad2fd73d9a6589844f645499c;
    }

    static /* synthetic */ boolean a(ay ayVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;Z)Z");
        boolean zSafedk_ay_a_21d13962da7998aa1c2582f6492d4a67 = safedk_ay_a_21d13962da7998aa1c2582f6492d4a67(ayVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/ay;Z)Z");
        return zSafedk_ay_a_21d13962da7998aa1c2582f6492d4a67;
    }

    private boolean a(Exception exc) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Ljava/lang/Exception;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Ljava/lang/Exception;)Z");
        boolean zSafedk_ay_a_51d1cf7682e891722ae636e10eb32b4f = safedk_ay_a_51d1cf7682e891722ae636e10eb32b4f(exc);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Ljava/lang/Exception;)Z");
        return zSafedk_ay_a_51d1cf7682e891722ae636e10eb32b4f;
    }

    static /* synthetic */ int b(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/ay;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/ay;)I");
        int iSafedk_ay_b_0630652c12538b00b34c5011ce091810 = safedk_ay_b_0630652c12538b00b34c5011ce091810(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/ay;)I");
        return iSafedk_ay_b_0630652c12538b00b34c5011ce091810;
    }

    private void b(Exception exc) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->b(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->b(Ljava/lang/Exception;)V");
            safedk_ay_b_8b714f3ff64ff2894298850edec59d53(exc);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->b(Ljava/lang/Exception;)V");
        }
    }

    static /* synthetic */ boolean b(ay ayVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/ay;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/ay;Z)Z");
        boolean zSafedk_ay_b_c8c443f1a2ac152619d17a1107ef6380 = safedk_ay_b_c8c443f1a2ac152619d17a1107ef6380(ayVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/ay;Z)Z");
        return zSafedk_ay_b_c8c443f1a2ac152619d17a1107ef6380;
    }

    static /* synthetic */ String c(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->c(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->c(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        String strSafedk_ay_c_c6a8aa49c5efdd84fd30ce30e2c318cd = safedk_ay_c_c6a8aa49c5efdd84fd30ce30e2c318cd(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->c(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        return strSafedk_ay_c_c6a8aa49c5efdd84fd30ce30e2c318cd;
    }

    static /* synthetic */ String d(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->d(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->d(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        String strSafedk_ay_d_55602bd8cca23b97cf224622527d6270 = safedk_ay_d_55602bd8cca23b97cf224622527d6270(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->d(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        return strSafedk_ay_d_55602bd8cca23b97cf224622527d6270;
    }

    static /* synthetic */ String e(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->e(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->e(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        String strSafedk_ay_e_175f434e08a716d3d8d37b760a33e718 = safedk_ay_e_175f434e08a716d3d8d37b760a33e718(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->e(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        return strSafedk_ay_e_175f434e08a716d3d8d37b760a33e718;
    }

    static /* synthetic */ JSONArray f(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->f(Lcom/adcolony/sdk/ay;)Lorg/json/JSONArray;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (JSONArray) DexBridge.generateEmptyObject("Lorg/json/JSONArray;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->f(Lcom/adcolony/sdk/ay;)Lorg/json/JSONArray;");
        JSONArray jSONArraySafedk_ay_f_9da6620710ae6a4552555c92950770bc = safedk_ay_f_9da6620710ae6a4552555c92950770bc(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->f(Lcom/adcolony/sdk/ay;)Lorg/json/JSONArray;");
        return jSONArraySafedk_ay_f_9da6620710ae6a4552555c92950770bc;
    }

    static /* synthetic */ boolean g(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->g(Lcom/adcolony/sdk/ay;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->g(Lcom/adcolony/sdk/ay;)Z");
        boolean zSafedk_ay_g_d0318b269f8cc0f65e39ed004f4e153c = safedk_ay_g_d0318b269f8cc0f65e39ed004f4e153c(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->g(Lcom/adcolony/sdk/ay;)Z");
        return zSafedk_ay_g_d0318b269f8cc0f65e39ed004f4e153c;
    }

    static /* synthetic */ int h(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->h(Lcom/adcolony/sdk/ay;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->h(Lcom/adcolony/sdk/ay;)I");
        int iSafedk_ay_h_1feebb2c3741ed39ab82b487eb1f64e9 = safedk_ay_h_1feebb2c3741ed39ab82b487eb1f64e9(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->h(Lcom/adcolony/sdk/ay;)I");
        return iSafedk_ay_h_1feebb2c3741ed39ab82b487eb1f64e9;
    }

    static /* synthetic */ boolean i(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->i(Lcom/adcolony/sdk/ay;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->i(Lcom/adcolony/sdk/ay;)Z");
        boolean zSafedk_ay_i_b4adf6a4478139632aa0a2c99a95db7c = safedk_ay_i_b4adf6a4478139632aa0a2c99a95db7c(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->i(Lcom/adcolony/sdk/ay;)Z");
        return zSafedk_ay_i_b4adf6a4478139632aa0a2c99a95db7c;
    }

    static /* synthetic */ boolean j(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->j(Lcom/adcolony/sdk/ay;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->j(Lcom/adcolony/sdk/ay;)Z");
        boolean zSafedk_ay_j_591f6f0b8d9777c6e71e6b3ab214e9a5 = safedk_ay_j_591f6f0b8d9777c6e71e6b3ab214e9a5(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->j(Lcom/adcolony/sdk/ay;)Z");
        return zSafedk_ay_j_591f6f0b8d9777c6e71e6b3ab214e9a5;
    }

    static /* synthetic */ String k(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->k(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->k(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        String strSafedk_ay_k_9d1af4041f582cd9b267cc82401cc2bc = safedk_ay_k_9d1af4041f582cd9b267cc82401cc2bc(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->k(Lcom/adcolony/sdk/ay;)Ljava/lang/String;");
        return strSafedk_ay_k_9d1af4041f582cd9b267cc82401cc2bc;
    }

    static /* synthetic */ boolean l(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->l(Lcom/adcolony/sdk/ay;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->l(Lcom/adcolony/sdk/ay;)Z");
        boolean zSafedk_ay_l_6362544332a3634144e31d1e396ca8e4 = safedk_ay_l_6362544332a3634144e31d1e396ca8e4(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->l(Lcom/adcolony/sdk/ay;)Z");
        return zSafedk_ay_l_6362544332a3634144e31d1e396ca8e4;
    }

    static /* synthetic */ JSONObject m(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->m(Lcom/adcolony/sdk/ay;)Lorg/json/JSONObject;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (JSONObject) DexBridge.generateEmptyObject("Lorg/json/JSONObject;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->m(Lcom/adcolony/sdk/ay;)Lorg/json/JSONObject;");
        JSONObject jSONObjectSafedk_ay_m_9233b65b4f0b07b42e018256cedcf244 = safedk_ay_m_9233b65b4f0b07b42e018256cedcf244(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->m(Lcom/adcolony/sdk/ay;)Lorg/json/JSONObject;");
        return jSONObjectSafedk_ay_m_9233b65b4f0b07b42e018256cedcf244;
    }

    static /* synthetic */ af n(ay ayVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->n(Lcom/adcolony/sdk/ay;)Lcom/adcolony/sdk/af;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->n(Lcom/adcolony/sdk/ay;)Lcom/adcolony/sdk/af;");
        af afVarSafedk_ay_n_95c1cbb389e83c8cb472f6cfe885b33b = safedk_ay_n_95c1cbb389e83c8cb472f6cfe885b33b(ayVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->n(Lcom/adcolony/sdk/ay;)Lcom/adcolony/sdk/af;");
        return afVarSafedk_ay_n_95c1cbb389e83c8cb472f6cfe885b33b;
    }

    @Override // com.adcolony.sdk.ai
    public int a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a()I");
        int iSafedk_ay_a_82116d4c14def115899bec9a39d1dd76 = safedk_ay_a_82116d4c14def115899bec9a39d1dd76();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a()I");
        return iSafedk_ay_a_82116d4c14def115899bec9a39d1dd76;
    }

    void a(af afVar, int i, int i2, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V");
            safedk_ay_a_09a6e8aff0226356d5cd5913a3a83eb8(afVar, i, i2, cVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V");
        }
    }

    void a(af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
            safedk_ay_a_68913e3382c7ba71f12490339ddeaeeb(afVar, i, cVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        }
    }

    void a(String str) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Ljava/lang/String;)V");
            safedk_ay_a_4ad5a0f2cd6a08263fc22ab2aeeefb8f(str);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Ljava/lang/String;)V");
        }
    }

    @Override // com.adcolony.sdk.ai
    public void a(JSONObject jSONObject) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lorg/json/JSONObject;)V");
            safedk_ay_a_a4942a11e17a96f7072bb67c98e60ab0(jSONObject);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lorg/json/JSONObject;)V");
        }
    }

    void a(boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Z)V");
            safedk_ay_a_1bb16fb64adc765d9a23a26125ee7f9b(z);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Z)V");
        }
    }

    void a(boolean z, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(ZLcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(ZLcom/adcolony/sdk/af;)V");
            safedk_ay_a_5958a85f29a7226ae93dbc3aebc08b61(z, afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(ZLcom/adcolony/sdk/af;)V");
        }
    }

    boolean a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ay_a_49562628f35de45d882482a901558d1c = safedk_ay_a_49562628f35de45d882482a901558d1c(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->a(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ay_a_49562628f35de45d882482a901558d1c;
    }

    @Override // com.adcolony.sdk.ai
    public void b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->b()V");
            safedk_ay_b_a822e0d5f47c2fcdef445273fd720f45();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->b()V");
        }
    }

    void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/af;)V");
            safedk_ay_b_39cfd1f258343f9de85c18d23f911c20(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    @Override // com.adcolony.sdk.ai
    public void c() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->c()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->c()V");
            safedk_ay_c_5b140403c4a645ba1efc0c26a46d95fa();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->c()V");
        }
    }

    void c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->c(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->c(Lcom/adcolony/sdk/af;)V");
            safedk_ay_c_a2681401d258247ef0b5bfd091ba1348(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->c(Lcom/adcolony/sdk/af;)V");
        }
    }

    void d() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->d()V");
            safedk_ay_d_dda11bcd7156e888bf0f474acdac49e4();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->d()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.f);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    void e() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->e()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->e()V");
            safedk_ay_e_b2fb88e969287613f43568da939ee2c0();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->e()V");
        }
    }

    void f() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->f()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->f()V");
            safedk_ay_f_91758c68cbb68b21e0326a4a91bd7bb2();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->f()V");
        }
    }

    boolean g() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->g()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->g()Z");
        boolean zSafedk_ay_g_1d5c287f07f0d30065712a9dd85c61c6 = safedk_ay_g_1d5c287f07f0d30065712a9dd85c61c6();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->g()Z");
        return zSafedk_ay_g_1d5c287f07f0d30065712a9dd85c61c6;
    }

    boolean h() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;->h()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay;->h()Z");
        boolean zSafedk_ay_h_57eb56e8d7bab0b423a5e4b689f10e99 = safedk_ay_h_57eb56e8d7bab0b423a5e4b689f10e99();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay;->h()Z");
        return zSafedk_ay_h_57eb56e8d7bab0b423a5e4b689f10e99;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static boolean safedk_ay_a_21d13962da7998aa1c2582f6492d4a67(ay p0, boolean p1) {
        p0.r = p1;
        return p1;
    }

    static JSONArray safedk_ay_a_66580d5ad2fd73d9a6589844f645499c(ay p0, JSONArray p1) {
        p0.t = p1;
        return p1;
    }

    static c safedk_ay_a_7a7081726edf587e256a01ea3ef65a70(ay p0) {
        return p0.v;
    }

    static int safedk_ay_b_0630652c12538b00b34c5011ce091810(ay p0) {
        return p0.h;
    }

    static boolean safedk_ay_b_c8c443f1a2ac152619d17a1107ef6380(ay p0, boolean p1) {
        p0.q = p1;
        return p1;
    }

    static String safedk_ay_c_c6a8aa49c5efdd84fd30ce30e2c318cd(ay p0) {
        return p0.e;
    }

    static String safedk_ay_d_55602bd8cca23b97cf224622527d6270(ay p0) {
        return p0.a;
    }

    static String safedk_ay_e_175f434e08a716d3d8d37b760a33e718(ay p0) {
        return p0.f;
    }

    static JSONArray safedk_ay_f_9da6620710ae6a4552555c92950770bc(ay p0) {
        return p0.t;
    }

    static boolean safedk_ay_g_d0318b269f8cc0f65e39ed004f4e153c(ay p0) {
        return p0.n;
    }

    static int safedk_ay_h_1feebb2c3741ed39ab82b487eb1f64e9(ay p0) {
        return p0.m;
    }

    static boolean safedk_ay_i_b4adf6a4478139632aa0a2c99a95db7c(ay p0) {
        return p0.o;
    }

    static boolean safedk_ay_j_591f6f0b8d9777c6e71e6b3ab214e9a5(ay p0) {
        return p0.q;
    }

    static String safedk_ay_k_9d1af4041f582cd9b267cc82401cc2bc(ay p0) {
        return p0.d;
    }

    static boolean safedk_ay_l_6362544332a3634144e31d1e396ca8e4(ay p0) {
        return p0.r;
    }

    static JSONObject safedk_ay_m_9233b65b4f0b07b42e018256cedcf244(ay p0) {
        return p0.u;
    }

    static af safedk_ay_n_95c1cbb389e83c8cb472f6cfe885b33b(ay p0) {
        return p0.w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ay(Context p1, af p2, int p3, int p4, c p5, StartTimeStats p6) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;IILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1);
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        this.t = y.b();
        this.u = y.a();
        this.w = p2;
        a(p2, p3, p4, p5);
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ay(Context p1, int p2, boolean p3, StartTimeStats p4) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;IZ)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/ay;-><init>(Landroid/content/Context;IZ)V")) {
            return;
        }
        super(p1);
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        this.t = y.b();
        this.u = y.a();
        this.m = p2;
        this.p = p3;
    }

    void safedk_ay_a_4ad5a0f2cd6a08263fc22ab2aeeefb8f(String p0) {
        if (this.s) {
            new aa.a().a("Ignoring call to execute_js as WebView has been destroyed.").a(aa.b);
        } else if (Build.VERSION.SDK_INT >= 19) {
            evaluateJavascript(p0, null);
        } else {
            AdColonyNetworkBridge.webviewLoadUrl(this, "javascript:" + p0);
        }
    }

    public int safedk_ay_a_82116d4c14def115899bec9a39d1dd76() {
        return this.m;
    }

    boolean safedk_ay_a_49562628f35de45d882482a901558d1c(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.h && y.c(jSONObjectC, "container_id") == this.v.d() && y.b(jSONObjectC, "ad_session_id").equals(this.v.b());
    }

    void safedk_ay_d_dda11bcd7156e888bf0f474acdac49e4() {
        a(false, (af) null);
    }

    void safedk_ay_a_5958a85f29a7226ae93dbc3aebc08b61(boolean p0, af p1) {
        a aVar;
        if (this.w == null) {
            this.w = p1;
        }
        final JSONObject jSONObjectC = this.w.c();
        this.o = p0;
        this.p = y.d(jSONObjectC, "is_display_module");
        if (p0) {
            String strB = y.b(jSONObjectC, "filepath");
            this.b = strB;
            this.a = "file://" + strB;
            this.u = y.f(jSONObjectC, TJAdUnitConstants.String.VIDEO_INFO);
            this.n = true;
        }
        setFocusable(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        if (Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
        setWebChromeClient(new WebChromeClient() { // from class: com.adcolony.sdk.ay.1
            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                new aa.a().a("JS Alert: ").a(message).a(aa.d);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage cm) {
                Activity activityC;
                if (cm.messageLevel() == ConsoleMessage.MessageLevel.WARNING) {
                    new aa.a().a("onConsoleMessage: ").a(cm.message()).a(aa.f);
                } else if (cm.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                    if ((cm.message().contains("ADC3_update is not defined") || cm.message().contains("NativeLayer.dispatch_messages is not a function")) && (activityC = com.adcolony.sdk.a.c()) != null && (activityC instanceof b)) {
                        af afVar = new af("AdSession.finish_fullscreen_ad", 0);
                        y.b(jSONObjectC, "status", 1);
                        new aa.a().a("Unable to communicate with ad, closing. Please ").a("ensure that you have added an exception for our ").a("Javascript interface in your ProGuard ").a("configuration and that you do not have a faulty ").a("proxy enabled on your device.").a(aa.g);
                        ((b) activityC).a(afVar);
                    }
                    new aa.a().a("onConsoleMessage: ").a(cm.message()).a(aa.h);
                }
                return true;
            }
        });
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(true);
        settings.setGeolocationEnabled(true);
        settings.setUseWideViewPort(true);
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            aVar = new a() { // from class: com.adcolony.sdk.ay.2
                @Override // com.adcolony.sdk.ay.a, android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.f, view, url);
                }

                @Override // com.adcolony.sdk.ay.a, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.f, url, super.shouldInterceptRequest(view, url));
                }

                @Override // android.webkit.WebViewClient
                public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                    if (ay.a(ay.this) != null) {
                        JSONObject jSONObjectA = y.a();
                        y.b(jSONObjectA, "id", ay.b(ay.this));
                        y.a(jSONObjectA, "ad_session_id", ay.c(ay.this));
                        y.b(jSONObjectA, "container_id", ay.a(ay.this).d());
                        y.b(jSONObjectA, "code", error.getErrorCode());
                        y.a(jSONObjectA, "error", error.getDescription().toString());
                        y.a(jSONObjectA, "url", ay.d(ay.this));
                        new af("WebView.on_error", ay.a(ay.this).c(), jSONObjectA).b();
                    }
                    new aa.a().a("onReceivedError: ").a(error.getDescription().toString()).a(aa.h);
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                    if (!request.getUrl().toString().endsWith("mraid.js")) {
                        return null;
                    }
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(ay.e(ay.this).getBytes("UTF-8"));
                        ay.a(ay.this, true);
                        return new WebResourceResponse("text/javascript", "UTF-8", byteArrayInputStream);
                    } catch (UnsupportedEncodingException e) {
                        new aa.a().a("UTF-8 not supported.").a(aa.h);
                        return null;
                    }
                }
            };
        } else if (Build.VERSION.SDK_INT >= 21) {
            aVar = new a() { // from class: com.adcolony.sdk.ay.3
                @Override // com.adcolony.sdk.ay.a, android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.f, view, url);
                }

                @Override // com.adcolony.sdk.ay.a, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.f, url, super.shouldInterceptRequest(view, url));
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                    if (!request.getUrl().toString().endsWith("mraid.js")) {
                        return null;
                    }
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(ay.e(ay.this).getBytes("UTF-8"));
                        ay.a(ay.this, true);
                        return new WebResourceResponse("text/javascript", "UTF-8", byteArrayInputStream);
                    } catch (UnsupportedEncodingException e) {
                        new aa.a().a("UTF-8 not supported.").a(aa.h);
                        return null;
                    }
                }
            };
        } else {
            aVar = new a();
        }
        addJavascriptInterface(new Object() { // from class: com.adcolony.sdk.ay.4
            @JavascriptInterface
            public void dispatch_messages(String json_messages) {
                JSONArray jSONArrayB = y.b(json_messages);
                if (jSONArrayB == null) {
                    new aa.a().a("[INTERNAL] ADCJSON parse error in dispatch_messages ").a("javascript interface function").a(aa.g);
                    return;
                }
                for (int i = 0; i < jSONArrayB.length(); i++) {
                    com.adcolony.sdk.a.a().q().a(y.d(jSONArrayB, i));
                }
            }
        }, "NativeLayer");
        setWebViewClient(aVar);
        if (this.p) {
            try {
                FileInputStream fileInputStreamFileInputStreamCtor = AdColonyFilesBridge.fileInputStreamCtor(this.b);
                StringBuilder sb = new StringBuilder(fileInputStreamFileInputStreamCtor.available());
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStreamFileInputStreamCtor.read(bArr, 0, 1024);
                    if (i < 0) {
                        break;
                    } else {
                        sb.append(new String(bArr, 0, i));
                    }
                }
                AdColonyNetworkBridge.webviewLoadDataWithBaseURL(this, this.a, sb.toString().replaceFirst("var\\s*ADC_DEVICE_INFO\\s*=\\s*null\\s*;", "var ADC_DEVICE_INFO = " + y.b(y.f(jSONObjectC, TJAdUnitConstants.String.VIDEO_INFO), TtmlNode.TAG_METADATA) + ";\n"), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, null);
            } catch (IOException e) {
                a(e);
                return;
            } catch (IllegalArgumentException e2) {
                a(e2);
                return;
            } catch (IndexOutOfBoundsException e3) {
                a(e3);
                return;
            }
        } else if (this.a.startsWith(Constants.HTTP) || this.a.startsWith("file")) {
            AdColonyNetworkBridge.webviewLoadUrl(this, this.a);
        } else {
            AdColonyNetworkBridge.webviewLoadDataWithBaseURL(this, this.d.equals("") ? "data" : this.d, p0 ? y.b(jSONObjectC, "data") : this.a, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null, null);
        }
        if (!p0) {
            e();
            f();
        }
        if (p0 || this.n) {
            com.adcolony.sdk.a.a().q().a(this);
        }
        if (!this.c.equals("")) {
            a(this.c);
        }
    }

    private boolean safedk_ay_a_51d1cf7682e891722ae636e10eb32b4f(Exception p0) {
        AdColonyInterstitialListener listener;
        new aa.a().a(p0.getClass().toString()).a(" during metadata injection w/ metadata = ").a(y.b(this.u, TtmlNode.TAG_METADATA)).a(aa.h);
        AdColonyInterstitial adColonyInterstitialRemove = com.adcolony.sdk.a.a().m().c().remove(y.b(this.u, "ad_session_id"));
        if (adColonyInterstitialRemove != null && (listener = adColonyInterstitialRemove.getListener()) != null) {
            listener.onExpiring(adColonyInterstitialRemove);
            adColonyInterstitialRemove.a(true);
            return true;
        }
        return false;
    }

    private void safedk_ay_b_8b714f3ff64ff2894298850edec59d53(Exception p0) {
        new aa.a().a(p0.getClass().toString()).a(" during metadata injection w/ metadata = ").a(y.b(this.u, TtmlNode.TAG_METADATA)).a(aa.h);
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.e);
        new af("AdSession.on_error", this.v.c(), jSONObjectA).b();
    }

    void safedk_ay_e_b2fb88e969287613f43568da939ee2c0() {
        this.v.n().add(com.adcolony.sdk.a.a("WebView.set_visible", new ah() { // from class: com.adcolony.sdk.ay.5
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ay.this.a(afVar)) {
                    ay.this.c(afVar);
                }
            }
        }, true));
        this.v.n().add(com.adcolony.sdk.a.a("WebView.set_bounds", new ah() { // from class: com.adcolony.sdk.ay.6
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ay.this.a(afVar)) {
                    ay.this.b(afVar);
                }
            }
        }, true));
        this.v.n().add(com.adcolony.sdk.a.a("WebView.execute_js", new ah() { // from class: com.adcolony.sdk.ay.7
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ay.this.a(afVar)) {
                    ay.this.a(y.b(afVar.c(), "custom_js"));
                }
            }
        }, true));
        this.v.o().add("WebView.set_visible");
        this.v.o().add("WebView.set_bounds");
        this.v.o().add("WebView.execute_js");
    }

    void safedk_ay_f_91758c68cbb68b21e0326a4a91bd7bb2() {
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.k, this.l);
        layoutParams.setMargins(this.i, this.j, 0, 0);
        layoutParams.gravity = 0;
        c cVar = this.v;
        if (this != null) {
            cVar.addView(this, layoutParams);
        }
    }

    void safedk_ay_a_68913e3382c7ba71f12490339ddeaeeb(af p0, int p1, c p2) {
        a(p0, p1, -1, p2);
        f();
    }

    void safedk_ay_a_09a6e8aff0226356d5cd5913a3a83eb8(af p0, int p1, int p2, c p3) {
        JSONObject jSONObjectC = p0.c();
        this.a = y.b(jSONObjectC, "url");
        if (this.a.equals("")) {
            this.a = y.b(jSONObjectC, "data");
        }
        this.d = y.b(jSONObjectC, "base_url");
        this.c = y.b(jSONObjectC, "custom_js");
        this.e = y.b(jSONObjectC, "ad_session_id");
        this.u = y.f(jSONObjectC, TJAdUnitConstants.String.VIDEO_INFO);
        this.g = y.b(jSONObjectC, "mraid_filepath");
        if (!this.p) {
            try {
                this.f = com.adcolony.sdk.a.a().j().a(this.g, false).toString();
                this.f = this.f.replaceFirst("bridge.os_name\\s*=\\s*\"\"\\s*;", "bridge.os_name = \"\";\nvar ADC_DEVICE_INFO = " + this.u.toString() + ";\n");
            } catch (IOException e) {
                b(e);
            } catch (IllegalArgumentException e2) {
                b(e2);
            } catch (IndexOutOfBoundsException e3) {
                b(e3);
            }
        }
        this.h = p1;
        this.v = p3;
        if (p2 >= 0) {
            this.m = p2;
        } else {
            e();
        }
        this.k = y.c(jSONObjectC, "width");
        this.l = y.c(jSONObjectC, "height");
        this.i = y.c(jSONObjectC, "x");
        this.j = y.c(jSONObjectC, "y");
        this.n = y.d(jSONObjectC, "enable_messages") || this.o;
    }

    void safedk_ay_b_39cfd1f258343f9de85c18d23f911c20(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.i = y.c(jSONObjectC, "x");
        this.j = y.c(jSONObjectC, "y");
        this.k = y.c(jSONObjectC, "width");
        this.l = y.c(jSONObjectC, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.i, this.j, 0, 0);
        layoutParams.width = this.k;
        layoutParams.height = this.l;
        setLayoutParams(layoutParams);
        if (this.o) {
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "success", true);
            y.b(jSONObjectA, "id", this.m);
            p0.a(jSONObjectA).b();
        }
    }

    void safedk_ay_c_a2681401d258247ef0b5bfd091ba1348(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
        if (this.o) {
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "success", true);
            y.b(jSONObjectA, "id", this.m);
            p0.a(jSONObjectA).b();
        }
    }

    public void safedk_ay_a_a4942a11e17a96f7072bb67c98e60ab0(JSONObject p0) {
        synchronized (this.t) {
            this.t.put(p0);
        }
    }

    public void safedk_ay_b_a822e0d5f47c2fcdef445273fd720f45() {
    }

    public void safedk_ay_c_5b140403c4a645ba1efc0c26a46d95fa() {
        if (com.adcolony.sdk.a.d() && this.q) {
            aw.a(new Runnable() { // from class: com.adcolony.sdk.ay.8
                @Override // java.lang.Runnable
                public void run() {
                    String string = "";
                    synchronized (ay.f(ay.this)) {
                        if (ay.f(ay.this).length() > 0) {
                            if (ay.g(ay.this)) {
                                string = ay.f(ay.this).toString();
                            }
                            ay.a(ay.this, y.b());
                        }
                    }
                    if (ay.g(ay.this)) {
                        ay.this.a("NativeLayer.dispatch_messages(ADC3_update(" + string + "));");
                    }
                }
            });
        }
    }

    private class a extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay$a;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                super.onLoadResource(view, url);
                return;
            }
            CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.f, view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay$a;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_ay$a_onLoadResource_392b66a92ffa3ee5b3fe078718fdaa34(view, url);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay$a;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            AdColonyNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_ay$a_onPageFinished_744a56b6ff5d526b82982105209ae786(view, url);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay$a;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ay$a;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ay$a;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            WebResourceResponse webResourceResponseSafedk_ay$a_shouldInterceptRequest_3b34abbe14cbceea267c50eeace077ba = safedk_ay$a_shouldInterceptRequest_3b34abbe14cbceea267c50eeace077ba(view, url);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ay$a;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.f, url, webResourceResponseSafedk_ay$a_shouldInterceptRequest_3b34abbe14cbceea267c50eeace077ba);
        }

        private a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return false;
        }

        public void safedk_ay$a_onLoadResource_392b66a92ffa3ee5b3fe078718fdaa34(WebView p0, String p1) {
            if (p1.equals(ay.d(ay.this))) {
                ay.this.a("if (typeof(CN) != 'undefined' && CN.div) {\n  if (typeof(cn_dispatch_on_touch_begin) != 'undefined') CN.div.removeEventListener('mousedown',  cn_dispatch_on_touch_begin, true);\n  if (typeof(cn_dispatch_on_touch_end) != 'undefined')   CN.div.removeEventListener('mouseup',  cn_dispatch_on_touch_end, true);\n  if (typeof(cn_dispatch_on_touch_move) != 'undefined')  CN.div.removeEventListener('mousemove',  cn_dispatch_on_touch_move, true);\n}\n");
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            ay.b(ay.this, false);
            ay.a(ay.this, false);
            new aa.a().a("onPageStarted with URL = ").a(url).a(aa.d);
        }

        public void safedk_ay$a_onPageFinished_744a56b6ff5d526b82982105209ae786(WebView p0, String p1) {
            JSONObject jSONObjectA = y.a();
            y.b(jSONObjectA, "id", ay.b(ay.this));
            y.a(jSONObjectA, "url", p1);
            new aa.a().a("onPageFinished called with URL = ").a(p1).a(aa.b);
            if (ay.a(ay.this) == null) {
                new af("WebView.on_load", ay.h(ay.this), jSONObjectA).b();
            } else {
                y.a(jSONObjectA, "ad_session_id", ay.c(ay.this));
                y.b(jSONObjectA, "container_id", ay.a(ay.this).d());
                new af("WebView.on_load", ay.a(ay.this).c(), jSONObjectA).b();
            }
            if ((ay.g(ay.this) || ay.i(ay.this)) && !ay.j(ay.this) && (p1.startsWith("data") || p1.startsWith("file") || p1.equals(ay.k(ay.this)) || ay.l(ay.this))) {
                new aa.a().a("WebView data loaded - executing ADC3_init").a(aa.b);
                new aa.a().a("==============================================================").a(aa.b);
                new aa.a().a("ADC3_init(").a(ay.h(ay.this)).a(",").a(ay.m(ay.this).toString()).a(");").a(aa.b);
                new aa.a().a("==============================================================").a(aa.b);
                ay.this.a("ADC3_init(" + ay.h(ay.this) + "," + ay.m(ay.this).toString() + ");");
                ay.b(ay.this, true);
            }
            if (ay.i(ay.this)) {
                JSONObject jSONObjectA2 = y.a();
                y.a(jSONObjectA2, "success", true);
                y.b(jSONObjectA2, "id", ay.h(ay.this));
                ay.n(ay.this).a(jSONObjectA2).b();
            }
        }

        public WebResourceResponse safedk_ay$a_shouldInterceptRequest_3b34abbe14cbceea267c50eeace077ba(WebView p0, String p1) {
            if (Build.VERSION.SDK_INT >= 21 || !p1.endsWith("mraid.js")) {
                return null;
            }
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(ay.e(ay.this).getBytes("UTF-8"));
                ay.a(ay.this, true);
                return new WebResourceResponse("text/javascript", "UTF-8", byteArrayInputStream);
            } catch (UnsupportedEncodingException e) {
                new aa.a().a("UTF-8 not supported.").a(aa.h);
                return null;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int error, String description, String url) {
            if (Build.VERSION.SDK_INT < 23) {
                JSONObject jSONObjectA = y.a();
                y.b(jSONObjectA, "id", ay.b(ay.this));
                y.a(jSONObjectA, "ad_session_id", ay.c(ay.this));
                y.b(jSONObjectA, "container_id", ay.a(ay.this).d());
                y.b(jSONObjectA, "code", error);
                y.a(jSONObjectA, "error", description);
                y.a(jSONObjectA, "url", url);
                new af("WebView.on_error", ay.a(ay.this).c(), jSONObjectA).b();
            }
        }
    }

    boolean safedk_ay_g_1d5c287f07f0d30065712a9dd85c61c6() {
        return this.p;
    }

    boolean safedk_ay_h_57eb56e8d7bab0b423a5e4b689f10e99() {
        return this.s;
    }

    void safedk_ay_a_1bb16fb64adc765d9a23a26125ee7f9b(boolean p0) {
        this.s = p0;
    }
}
