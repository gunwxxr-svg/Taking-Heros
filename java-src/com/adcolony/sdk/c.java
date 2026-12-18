package com.adcolony.sdk;

import android.R;
import android.content.Context;
import android.support.annotation.FloatRange;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.VideoView;
import com.integralads.avid.library.adcolony.session.AvidManagedVideoAdSession;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class c extends FrameLayout {
    private AvidManagedVideoAdSession A;
    boolean a;
    boolean b;
    Context c;
    VideoView d;
    private HashMap<Integer, ax> e;
    private HashMap<Integer, au> f;
    private HashMap<Integer, u> g;
    private HashMap<Integer, ay> h;
    private HashMap<Integer, h> i;
    private HashMap<Integer, r> j;
    private HashMap<Integer, w> k;
    private HashMap<Integer, Boolean> l;
    private HashMap<Integer, View> m;
    private int n;
    private int o;
    private int p;
    private int q;
    private String r;
    private float s;
    private double t;
    private long u;
    private ArrayList<ah> v;
    private ArrayList<String> w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    c(Context context, String str) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
    }

    static /* synthetic */ double a(c cVar, double d) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;D)D");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;D)D");
        double dSafedk_c_a_725778316387b1d895c533e3d6e747bf = safedk_c_a_725778316387b1d895c533e3d6e747bf(cVar, d);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;D)D");
        return dSafedk_c_a_725778316387b1d895c533e3d6e747bf;
    }

    static /* synthetic */ float a(c cVar, float f) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;F)F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;F)F");
        float fSafedk_c_a_c7582b815a2ed1dea5d62d1872c40cf8 = safedk_c_a_c7582b815a2ed1dea5d62d1872c40cf8(cVar, f);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;F)F");
        return fSafedk_c_a_c7582b815a2ed1dea5d62d1872c40cf8;
    }

    static /* synthetic */ long a(c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;)J");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;)J");
        long jSafedk_c_a_699a2ce32e16303d1f2c55cd45892b62 = safedk_c_a_699a2ce32e16303d1f2c55cd45892b62(cVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;)J");
        return jSafedk_c_a_699a2ce32e16303d1f2c55cd45892b62;
    }

    static /* synthetic */ long a(c cVar, long j) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;J)J");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;J)J");
        long jSafedk_c_a_62aff3c385e87427a22afef8674e0d9f = safedk_c_a_62aff3c385e87427a22afef8674e0d9f(cVar, j);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;J)J");
        return jSafedk_c_a_62aff3c385e87427a22afef8674e0d9f;
    }

    private void a(@FloatRange(from = 0.0d, to = 100.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) double d) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(FD)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(FD)V");
            safedk_c_a_f8c14d38ca30728ec35ddf159b4d43ce(f, d);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(FD)V");
        }
    }

    static /* synthetic */ void a(c cVar, float f, double d) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;FD)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;FD)V");
            safedk_c_a_cf330af89fcd5628a05268885966e994(cVar, f, d);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/c;FD)V");
        }
    }

    static /* synthetic */ float b(c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->b(Lcom/adcolony/sdk/c;)F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->b(Lcom/adcolony/sdk/c;)F");
        float fSafedk_c_b_963170a038ea3aecbfd287429b95e506 = safedk_c_b_963170a038ea3aecbfd287429b95e506(cVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->b(Lcom/adcolony/sdk/c;)F");
        return fSafedk_c_b_963170a038ea3aecbfd287429b95e506;
    }

    static /* synthetic */ double c(c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->c(Lcom/adcolony/sdk/c;)D");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->c(Lcom/adcolony/sdk/c;)D");
        double dSafedk_c_c_615c829eb12e282ab3fb5c7c3b6a6600 = safedk_c_c_615c829eb12e282ab3fb5c7c3b6a6600(cVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->c(Lcom/adcolony/sdk/c;)D");
        return dSafedk_c_c_615c829eb12e282ab3fb5c7c3b6a6600;
    }

    private void d(boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->d(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->d(Z)V");
            safedk_c_d_ab2e577cde532d6b1a847789c0910431(z);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->d(Z)V");
        }
    }

    public static void safedk_AvidManagedVideoAdSession_registerFriendlyObstruction_fef153250d284fa9299d3efb71bc63f8(AvidManagedVideoAdSession p0, View p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
            p0.registerFriendlyObstruction(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
        }
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a()V");
            safedk_c_a_d2d56bb731aa95ad867928285012a622();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a()V");
        }
    }

    void a(int i) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(I)V");
            safedk_c_a_813a3c5d70d46227b18d4fd382b4466b(i);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(I)V");
        }
    }

    void a(View view) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Landroid/view/View;)V");
            safedk_c_a_8c0039da61812ac114ab97532f35ba26(view);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Landroid/view/View;)V");
        }
    }

    void a(AvidManagedVideoAdSession avidManagedVideoAdSession) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;)V");
            safedk_c_a_06006de1d80182eb134d8eb0b9a41c57(avidManagedVideoAdSession);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;)V");
        }
    }

    void a(Map map) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Ljava/util/Map;)V");
            safedk_c_a_0916f1e27c9f8cb481667d8b08cf3930(map);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Ljava/util/Map;)V");
        }
    }

    void a(boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Z)V");
            safedk_c_a_694112c1556eaf181411b7943d1fbd45(z);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Z)V");
        }
    }

    boolean a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_a_e99270e975a62ee04dbfead2698bb030 = safedk_c_a_e99270e975a62ee04dbfead2698bb030(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->a(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_a_e99270e975a62ee04dbfead2698bb030;
    }

    String b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->b()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->b()Ljava/lang/String;");
        String strSafedk_c_b_1ae71d31d6a1b4f2c9b2a5add1a86237 = safedk_c_b_1ae71d31d6a1b4f2c9b2a5add1a86237();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->b()Ljava/lang/String;");
        return strSafedk_c_b_1ae71d31d6a1b4f2c9b2a5add1a86237;
    }

    void b(int i) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->b(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->b(I)V");
            safedk_c_b_bc5d8c373387c80a3cba1b44a67fb107(i);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->b(I)V");
        }
    }

    void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->b(Lcom/adcolony/sdk/af;)V");
            safedk_c_b_a1ec525addde8e11741654cc30e3cfbb(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    void b(boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->b(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->b(Z)V");
            safedk_c_b_bfe14d98ea558d5264616548cf74f2ac(z);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->b(Z)V");
        }
    }

    int c() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->c()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->c()I");
        int iSafedk_c_c_690a313581c00ea577f9af0f5968ce42 = safedk_c_c_690a313581c00ea577f9af0f5968ce42();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->c()I");
        return iSafedk_c_c_690a313581c00ea577f9af0f5968ce42;
    }

    h c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->c(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/h;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (h) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/h;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->c(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/h;");
        h hVarSafedk_c_c_fe8bf02d4c9a628075f63c4824fa774e = safedk_c_c_fe8bf02d4c9a628075f63c4824fa774e(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->c(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/h;");
        return hVarSafedk_c_c_fe8bf02d4c9a628075f63c4824fa774e;
    }

    void c(boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->c(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->c(Z)V");
            safedk_c_c_b83329c3ae0c3f160a7a9fd50b81f625(z);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->c(Z)V");
        }
    }

    int d() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->d()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->d()I");
        int iSafedk_c_d_adb35f9648c01c68f03682fcf696e926 = safedk_c_d_adb35f9648c01c68f03682fcf696e926();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->d()I");
        return iSafedk_c_d_adb35f9648c01c68f03682fcf696e926;
    }

    boolean d(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->d(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->d(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_d_ba3241bffced1cf9f148c5901018743f = safedk_c_d_ba3241bffced1cf9f148c5901018743f(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->d(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_d_ba3241bffced1cf9f148c5901018743f;
    }

    w e(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->e(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/w;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (w) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/w;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->e(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/w;");
        w wVarSafedk_c_e_a0b1f2a805a30a2739f1f080254687a2 = safedk_c_e_a0b1f2a805a30a2739f1f080254687a2(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->e(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/w;");
        return wVarSafedk_c_e_a0b1f2a805a30a2739f1f080254687a2;
    }

    HashMap<Integer, ax> e() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->e()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->e()Ljava/util/HashMap;");
        HashMap<Integer, ax> mapSafedk_c_e_dbf02b7fec26830a5b5c33436d900e05 = safedk_c_e_dbf02b7fec26830a5b5c33436d900e05();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->e()Ljava/util/HashMap;");
        return mapSafedk_c_e_dbf02b7fec26830a5b5c33436d900e05;
    }

    HashMap<Integer, au> f() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->f()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->f()Ljava/util/HashMap;");
        HashMap<Integer, au> mapSafedk_c_f_0165a544963a0e263bd03419b6305416 = safedk_c_f_0165a544963a0e263bd03419b6305416();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->f()Ljava/util/HashMap;");
        return mapSafedk_c_f_0165a544963a0e263bd03419b6305416;
    }

    boolean f(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->f(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->f(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_f_b1e4c838c13c0344b78d82547b240c80 = safedk_c_f_b1e4c838c13c0344b78d82547b240c80(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->f(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_f_b1e4c838c13c0344b78d82547b240c80;
    }

    ax g(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->g(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/ax;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (ax) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/ax;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->g(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/ax;");
        ax axVarSafedk_c_g_8d3ea6aa795682af3f19bc324c8a3744 = safedk_c_g_8d3ea6aa795682af3f19bc324c8a3744(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->g(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/ax;");
        return axVarSafedk_c_g_8d3ea6aa795682af3f19bc324c8a3744;
    }

    HashMap<Integer, u> g() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->g()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->g()Ljava/util/HashMap;");
        HashMap<Integer, u> mapSafedk_c_g_fe7d049a45a4a941c0f8548383739a6a = safedk_c_g_fe7d049a45a4a941c0f8548383739a6a();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->g()Ljava/util/HashMap;");
        return mapSafedk_c_g_fe7d049a45a4a941c0f8548383739a6a;
    }

    HashMap<Integer, ay> h() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->h()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->h()Ljava/util/HashMap;");
        HashMap<Integer, ay> mapSafedk_c_h_972f45faa8937078c02123ead49bcee2 = safedk_c_h_972f45faa8937078c02123ead49bcee2();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->h()Ljava/util/HashMap;");
        return mapSafedk_c_h_972f45faa8937078c02123ead49bcee2;
    }

    boolean h(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->h(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->h(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_h_259154d039b114e661283fdeb382b7f9 = safedk_c_h_259154d039b114e661283fdeb382b7f9(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->h(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_h_259154d039b114e661283fdeb382b7f9;
    }

    ay i(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->i(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/ay;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (ay) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/ay;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->i(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/ay;");
        ay ayVarSafedk_c_i_7a65a9f816547fb580b89ab836ddcb2c = safedk_c_i_7a65a9f816547fb580b89ab836ddcb2c(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->i(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/ay;");
        return ayVarSafedk_c_i_7a65a9f816547fb580b89ab836ddcb2c;
    }

    HashMap<Integer, h> i() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->i()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->i()Ljava/util/HashMap;");
        HashMap<Integer, h> mapSafedk_c_i_7cd77150426cec676f5846d2468c5479 = safedk_c_i_7cd77150426cec676f5846d2468c5479();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->i()Ljava/util/HashMap;");
        return mapSafedk_c_i_7cd77150426cec676f5846d2468c5479;
    }

    HashMap<Integer, r> j() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->j()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->j()Ljava/util/HashMap;");
        HashMap<Integer, r> mapSafedk_c_j_ef0e113976b7b5e228d2d69cb0f18c04 = safedk_c_j_ef0e113976b7b5e228d2d69cb0f18c04();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->j()Ljava/util/HashMap;");
        return mapSafedk_c_j_ef0e113976b7b5e228d2d69cb0f18c04;
    }

    boolean j(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->j(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->j(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_j_feaf1ec2bfb467da28f9b9f124b90cb6 = safedk_c_j_feaf1ec2bfb467da28f9b9f124b90cb6(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->j(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_j_feaf1ec2bfb467da28f9b9f124b90cb6;
    }

    View k(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->k(Lcom/adcolony/sdk/af;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->k(Lcom/adcolony/sdk/af;)Landroid/view/View;");
        View viewSafedk_c_k_bfffeb985d97390f48e4ee7c3bec6aa1 = safedk_c_k_bfffeb985d97390f48e4ee7c3bec6aa1(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->k(Lcom/adcolony/sdk/af;)Landroid/view/View;");
        return viewSafedk_c_k_bfffeb985d97390f48e4ee7c3bec6aa1;
    }

    HashMap<Integer, w> k() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->k()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->k()Ljava/util/HashMap;");
        HashMap<Integer, w> mapSafedk_c_k_191094b2173b93f92f12a1191e23dedf = safedk_c_k_191094b2173b93f92f12a1191e23dedf();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->k()Ljava/util/HashMap;");
        return mapSafedk_c_k_191094b2173b93f92f12a1191e23dedf;
    }

    HashMap<Integer, Boolean> l() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->l()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->l()Ljava/util/HashMap;");
        HashMap<Integer, Boolean> mapSafedk_c_l_8f01eb3be7e793e064b48ce540d7610b = safedk_c_l_8f01eb3be7e793e064b48ce540d7610b();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->l()Ljava/util/HashMap;");
        return mapSafedk_c_l_8f01eb3be7e793e064b48ce540d7610b;
    }

    boolean l(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->l(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->l(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_l_e5cff2db541ad32c4f5d1f23bf28fe6d = safedk_c_l_e5cff2db541ad32c4f5d1f23bf28fe6d(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->l(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_l_e5cff2db541ad32c4f5d1f23bf28fe6d;
    }

    u m(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->m(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/u;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (u) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/u;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->m(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/u;");
        u uVarSafedk_c_m_2930c5cf85f50b02e2348c351e0cc4c4 = safedk_c_m_2930c5cf85f50b02e2348c351e0cc4c4(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->m(Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/u;");
        return uVarSafedk_c_m_2930c5cf85f50b02e2348c351e0cc4c4;
    }

    HashMap<Integer, View> m() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->m()Ljava/util/HashMap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (HashMap) DexBridge.generateEmptyObject("Ljava/util/HashMap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->m()Ljava/util/HashMap;");
        HashMap<Integer, View> mapSafedk_c_m_5ea0a4df6d96927e17b7a3d886e276ec = safedk_c_m_5ea0a4df6d96927e17b7a3d886e276ec();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->m()Ljava/util/HashMap;");
        return mapSafedk_c_m_5ea0a4df6d96927e17b7a3d886e276ec;
    }

    ArrayList<ah> n() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->n()Ljava/util/ArrayList;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->n()Ljava/util/ArrayList;");
        ArrayList<ah> arrayListSafedk_c_n_cadd30ac045b3a23f0dce4cfc7169af2 = safedk_c_n_cadd30ac045b3a23f0dce4cfc7169af2();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->n()Ljava/util/ArrayList;");
        return arrayListSafedk_c_n_cadd30ac045b3a23f0dce4cfc7169af2;
    }

    boolean n(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->n(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->n(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_c_n_029485fd89973840bdaab72f0aa5ac28 = safedk_c_n_029485fd89973840bdaab72f0aa5ac28(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->n(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_c_n_029485fd89973840bdaab72f0aa5ac28;
    }

    ArrayList<String> o() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->o()Ljava/util/ArrayList;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->o()Ljava/util/ArrayList;");
        ArrayList<String> arrayListSafedk_c_o_7d60c0d133475d922cce599a057df79a = safedk_c_o_7d60c0d133475d922cce599a057df79a();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->o()Ljava/util/ArrayList;");
        return arrayListSafedk_c_o_7d60c0d133475d922cce599a057df79a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onInterceptTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_c_onInterceptTouchEvent_890fdcb33ba7b46aabec504a3959e2ea = safedk_c_onInterceptTouchEvent_890fdcb33ba7b46aabec504a3959e2ea(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_c_onInterceptTouchEvent_890fdcb33ba7b46aabec504a3959e2ea;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_c_onTouchEvent_b183d0e59798eed14ce644b13220e221 = safedk_c_onTouchEvent_b183d0e59798eed14ce644b13220e221(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_c_onTouchEvent_b183d0e59798eed14ce644b13220e221;
    }

    int p() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->p()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->p()I");
        int iSafedk_c_p_6d7b4c68c4e9a43c04ecacd7533b108e = safedk_c_p_6d7b4c68c4e9a43c04ecacd7533b108e();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->p()I");
        return iSafedk_c_p_6d7b4c68c4e9a43c04ecacd7533b108e;
    }

    int q() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->q()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->q()I");
        int iSafedk_c_q_9b31573d112da204aea6bb118f74c0f9 = safedk_c_q_9b31573d112da204aea6bb118f74c0f9();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->q()I");
        return iSafedk_c_q_9b31573d112da204aea6bb118f74c0f9;
    }

    boolean r() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->r()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->r()Z");
        boolean zSafedk_c_r_f10783b7163430f3df1da35454b4204a = safedk_c_r_f10783b7163430f3df1da35454b4204a();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->r()Z");
        return zSafedk_c_r_f10783b7163430f3df1da35454b4204a;
    }

    boolean s() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->s()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->s()Z");
        boolean zSafedk_c_s_9c6cb537a06760a1bcc3279113e6a713 = safedk_c_s_9c6cb537a06760a1bcc3279113e6a713();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->s()Z");
        return zSafedk_c_s_9c6cb537a06760a1bcc3279113e6a713;
    }

    boolean t() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;->t()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/c;->t()Z");
        boolean zSafedk_c_t_e60d6ca102ef92d4da31763d8e7de170 = safedk_c_t_e60d6ca102ef92d4da31763d8e7de170();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/c;->t()Z");
        return zSafedk_c_t_e60d6ca102ef92d4da31763d8e7de170;
    }

    static long safedk_c_a_62aff3c385e87427a22afef8674e0d9f(c p0, long p1) {
        p0.u = p1;
        return p1;
    }

    static long safedk_c_a_699a2ce32e16303d1f2c55cd45892b62(c p0) {
        return p0.u;
    }

    static double safedk_c_a_725778316387b1d895c533e3d6e747bf(c p0, double p1) {
        p0.t = p1;
        return p1;
    }

    static float safedk_c_a_c7582b815a2ed1dea5d62d1872c40cf8(c p0, float p1) {
        p0.s = p1;
        return p1;
    }

    static void safedk_c_a_cf330af89fcd5628a05268885966e994(c p0, float p1, double p2) {
        p0.a(p1, p2);
    }

    static float safedk_c_b_963170a038ea3aecbfd287429b95e506(c p0) {
        return p0.s;
    }

    static double safedk_c_c_615c829eb12e282ab3fb5c7c3b6a6600(c p0) {
        return p0.t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, String p2, StartTimeStats p3) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.s = 0.0f;
        this.t = 0.0d;
        this.u = 0L;
        this.c = p1;
        this.r = p2;
        setBackgroundColor(-16777216);
    }

    boolean safedk_c_a_e99270e975a62ee04dbfead2698bb030(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "container_id") == this.p && y.b(jSONObjectC, "ad_session_id").equals(this.r);
    }

    void safedk_c_b_a1ec525addde8e11741654cc30e3cfbb(af p0) {
        int iR;
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new HashMap<>();
        this.k = new HashMap<>();
        this.l = new HashMap<>();
        this.m = new HashMap<>();
        this.v = new ArrayList<>();
        this.w = new ArrayList<>();
        JSONObject jSONObjectC = p0.c();
        this.p = y.c(jSONObjectC, "id");
        this.n = y.c(jSONObjectC, "width");
        this.o = y.c(jSONObjectC, "height");
        this.q = y.c(jSONObjectC, "module_id");
        this.b = y.d(jSONObjectC, "viewability_enabled");
        this.x = this.p == 1;
        l lVarA = a.a();
        if (this.n == 0 && this.o == 0) {
            this.n = lVarA.c.q();
            if (lVarA.d().getMultiWindowEnabled()) {
                iR = lVarA.c.r() - aw.b(a.c());
            } else {
                iR = lVarA.c.r();
            }
            this.o = iR;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(this.n, this.o));
        }
        this.v.add(a.a("VideoView.create", new ah() { // from class: com.adcolony.sdk.c.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.a(c.this.g(afVar));
                }
            }
        }, true));
        this.v.add(a.a("VideoView.destroy", new ah() { // from class: com.adcolony.sdk.c.7
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.h(afVar);
                }
            }
        }, true));
        this.v.add(a.a("WebView.create", new ah() { // from class: com.adcolony.sdk.c.8
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.a(c.this.i(afVar));
                }
            }
        }, true));
        this.v.add(a.a("WebView.destroy", new ah() { // from class: com.adcolony.sdk.c.9
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.j(afVar);
                }
            }
        }, true));
        this.v.add(a.a("RenderView.create", new ah() { // from class: com.adcolony.sdk.c.10
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.a(c.this.m(afVar));
                }
            }
        }, true));
        this.v.add(a.a("RenderView.destroy", new ah() { // from class: com.adcolony.sdk.c.11
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.n(afVar);
                }
            }
        }, true));
        this.v.add(a.a("TextView.create", new ah() { // from class: com.adcolony.sdk.c.12
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.a(c.this.k(afVar));
                }
            }
        }, true));
        this.v.add(a.a("TextView.destroy", new ah() { // from class: com.adcolony.sdk.c.13
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.l(afVar);
                }
            }
        }, true));
        this.v.add(a.a("ImageView.create", new ah() { // from class: com.adcolony.sdk.c.14
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.a(c.this.e(afVar));
                }
            }
        }, true));
        this.v.add(a.a("ImageView.destroy", new ah() { // from class: com.adcolony.sdk.c.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.f(afVar);
                }
            }
        }, true));
        this.v.add(a.a("ColorView.create", new ah() { // from class: com.adcolony.sdk.c.3
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.a(c.this.c(afVar));
                }
            }
        }, true));
        this.v.add(a.a("ColorView.destroy", new ah() { // from class: com.adcolony.sdk.c.4
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (c.this.a(afVar)) {
                    c.this.d(afVar);
                }
            }
        }, true));
        this.w.add("VideoView.create");
        this.w.add("VideoView.destroy");
        this.w.add("WebView.create");
        this.w.add("WebView.destroy");
        this.w.add("RenderView.create");
        this.w.add("RenderView.destroy");
        this.w.add("TextView.create");
        this.w.add("TextView.destroy");
        this.w.add("ImageView.create");
        this.w.add("ImageView.destroy");
        this.w.add("ColorView.create");
        this.w.add("ColorView.destroy");
        this.d = new VideoView(this.c);
        this.d.setVisibility(8);
        VideoView videoView = this.d;
        if (videoView != null) {
            addView(videoView);
        }
        if (this.b) {
            d(y.d(p0.c(), "advanced_viewability"));
        }
    }

    public boolean safedk_c_onInterceptTouchEvent_890fdcb33ba7b46aabec504a3959e2ea(MotionEvent p0) {
        return false;
    }

    public boolean safedk_c_onTouchEvent_b183d0e59798eed14ce644b13220e221(MotionEvent p0) {
        int action = p0.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        l lVarA = a.a();
        d dVarM = lVarA.m();
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "view_id", -1);
        y.a(jSONObjectA, "ad_session_id", this.r);
        y.b(jSONObjectA, "container_x", x);
        y.b(jSONObjectA, "container_y", y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.p);
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.q, jSONObjectA).b();
                break;
            case 1:
                if (!this.x) {
                    lVarA.a(dVarM.f().get(this.r));
                }
                new af("AdContainer.on_touch_ended", this.q, jSONObjectA).b();
                break;
            case 2:
                new af("AdContainer.on_touch_moved", this.q, jSONObjectA).b();
                break;
            case 3:
                new af("AdContainer.on_touch_cancelled", this.q, jSONObjectA).b();
                break;
            case 5:
                int action2 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "container_y", (int) p0.getY(action2));
                y.b(jSONObjectA, "view_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action2));
                new af("AdContainer.on_touch_began", this.q, jSONObjectA).b();
                break;
            case 6:
                int action3 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "container_y", (int) p0.getY(action3));
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                y.b(jSONObjectA, "x", (int) p0.getX(action3));
                y.b(jSONObjectA, "y", (int) p0.getY(action3));
                if (!this.x) {
                    lVarA.a(dVarM.f().get(this.r));
                }
                new af("AdContainer.on_touch_ended", this.q, jSONObjectA).b();
                break;
        }
        return true;
    }

    h safedk_c_c_fe8bf02d4c9a628075f63c4824fa774e(af p0) {
        int iC = y.c(p0.c(), "id");
        h hVar = new h(this.c, p0, iC, this);
        hVar.a();
        this.i.put(Integer.valueOf(iC), hVar);
        this.m.put(Integer.valueOf(iC), hVar);
        return hVar;
    }

    boolean safedk_c_d_ba3241bffced1cf9f148c5901018743f(af p0) {
        int iC = y.c(p0.c(), "id");
        View viewRemove = this.m.remove(Integer.valueOf(iC));
        h hVarRemove = this.i.remove(Integer.valueOf(iC));
        if (viewRemove == null || hVarRemove == null) {
            a.a().m().a(p0.d(), "" + iC);
            return false;
        }
        removeView(hVarRemove);
        return true;
    }

    w safedk_c_e_a0b1f2a805a30a2739f1f080254687a2(af p0) {
        int iC = y.c(p0.c(), "id");
        w wVar = new w(this.c, p0, iC, this);
        wVar.a();
        this.k.put(Integer.valueOf(iC), wVar);
        this.m.put(Integer.valueOf(iC), wVar);
        return wVar;
    }

    boolean safedk_c_f_b1e4c838c13c0344b78d82547b240c80(af p0) {
        int iC = y.c(p0.c(), "id");
        View viewRemove = this.m.remove(Integer.valueOf(iC));
        w wVarRemove = this.k.remove(Integer.valueOf(iC));
        if (viewRemove == null || wVarRemove == null) {
            a.a().m().a(p0.d(), "" + iC);
            return false;
        }
        removeView(wVarRemove);
        return true;
    }

    ax safedk_c_g_8d3ea6aa795682af3f19bc324c8a3744(af p0) {
        int iC = y.c(p0.c(), "id");
        ax axVar = new ax(this.c, p0, iC, this);
        axVar.b();
        this.e.put(Integer.valueOf(iC), axVar);
        this.m.put(Integer.valueOf(iC), axVar);
        return axVar;
    }

    boolean safedk_c_h_259154d039b114e661283fdeb382b7f9(af p0) {
        int iC = y.c(p0.c(), "id");
        View viewRemove = this.m.remove(Integer.valueOf(iC));
        ax axVarRemove = this.e.remove(Integer.valueOf(iC));
        if (viewRemove == null || axVarRemove == null) {
            a.a().m().a(p0.d(), "" + iC);
            return false;
        }
        if (axVarRemove.h()) {
            axVarRemove.d();
        }
        axVarRemove.a();
        removeView(axVarRemove);
        return true;
    }

    ay safedk_c_i_7a65a9f816547fb580b89ab836ddcb2c(af p0) {
        ay ayVar;
        JSONObject jSONObjectC = p0.c();
        int iC = y.c(jSONObjectC, "id");
        boolean zD = y.d(jSONObjectC, "is_module");
        l lVarA = a.a();
        if (zD) {
            ayVar = lVarA.x().get(Integer.valueOf(y.c(jSONObjectC, "module_id")));
            if (ayVar == null) {
                new aa.a().a("Module WebView created with invalid id").a(aa.g);
                return null;
            }
            ayVar.a(p0, iC, this);
        } else {
            ayVar = new ay(this.c, p0, iC, lVarA.q().d(), this);
        }
        this.h.put(Integer.valueOf(iC), ayVar);
        this.m.put(Integer.valueOf(iC), ayVar);
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "module_id", ayVar.a());
        p0.a(jSONObjectA).b();
        return ayVar;
    }

    boolean safedk_c_j_feaf1ec2bfb467da28f9b9f124b90cb6(af p0) {
        int iC = y.c(p0.c(), "id");
        l lVarA = a.a();
        View viewRemove = this.m.remove(Integer.valueOf(iC));
        ay ayVarRemove = this.h.remove(Integer.valueOf(iC));
        if (ayVarRemove == null || viewRemove == null) {
            lVarA.m().a(p0.d(), "" + iC);
            return false;
        }
        lVarA.q().a(ayVarRemove.a());
        removeView(ayVarRemove);
        return true;
    }

    View safedk_c_k_bfffeb985d97390f48e4ee7c3bec6aa1(af p0) {
        JSONObject jSONObjectC = p0.c();
        int iC = y.c(jSONObjectC, "id");
        if (y.d(jSONObjectC, "editable")) {
            r rVar = new r(this.c, p0, iC, this);
            rVar.a();
            this.j.put(Integer.valueOf(iC), rVar);
            this.m.put(Integer.valueOf(iC), rVar);
            this.l.put(Integer.valueOf(iC), true);
            return rVar;
        }
        if (!y.d(jSONObjectC, "button")) {
            au auVar = new au(this.c, p0, iC, this);
            auVar.a();
            this.f.put(Integer.valueOf(iC), auVar);
            this.m.put(Integer.valueOf(iC), auVar);
            this.l.put(Integer.valueOf(iC), false);
            return auVar;
        }
        au auVar2 = new au(this.c, R.style.Widget.DeviceDefault.Button, p0, iC, this);
        auVar2.a();
        this.f.put(Integer.valueOf(iC), auVar2);
        this.m.put(Integer.valueOf(iC), auVar2);
        this.l.put(Integer.valueOf(iC), false);
        return auVar2;
    }

    boolean safedk_c_l_e5cff2db541ad32c4f5d1f23bf28fe6d(af p0) {
        au auVarRemove;
        int iC = y.c(p0.c(), "id");
        View viewRemove = this.m.remove(Integer.valueOf(iC));
        if (this.l.remove(Integer.valueOf(this.p)).booleanValue()) {
            auVarRemove = this.j.remove(Integer.valueOf(iC));
        } else {
            auVarRemove = this.f.remove(Integer.valueOf(iC));
        }
        if (viewRemove == null || auVarRemove == null) {
            a.a().m().a(p0.d(), "" + iC);
            return false;
        }
        removeView(auVarRemove);
        return true;
    }

    u safedk_c_m_2930c5cf85f50b02e2348c351e0cc4c4(af p0) {
        int iC = y.c(p0.c(), "id");
        u uVar = new u(this.c, p0, iC, this);
        uVar.a();
        this.g.put(Integer.valueOf(iC), uVar);
        this.m.put(Integer.valueOf(iC), uVar);
        return uVar;
    }

    boolean safedk_c_n_029485fd89973840bdaab72f0aa5ac28(af p0) {
        int iC = y.c(p0.c(), "id");
        View viewRemove = this.m.remove(Integer.valueOf(iC));
        u uVarRemove = this.g.remove(Integer.valueOf(iC));
        if (viewRemove == null || uVarRemove == null) {
            a.a().m().a(p0.d(), "" + iC);
            return false;
        }
        uVarRemove.b();
        removeView(uVarRemove);
        return true;
    }

    private void safedk_c_d_ab2e577cde532d6b1a847789c0910431(final boolean p0) {
        final Runnable runnable = new Runnable() { // from class: com.adcolony.sdk.c.5
            @Override // java.lang.Runnable
            public void run() {
                if (c.a(c.this) == 0) {
                    c.a(c.this, System.currentTimeMillis());
                }
                float fA = be.a((View) c.this.getParent(), a.c(), true, p0, true);
                double dB = aw.b(aw.a((Context) a.c()));
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c.a(c.this) + 200 < jCurrentTimeMillis) {
                    c.a(c.this, jCurrentTimeMillis);
                    if (c.b(c.this) != fA || c.c(c.this) != dB) {
                        c.a(c.this, fA, dB);
                    }
                    c.a(c.this, fA);
                    c.a(c.this, dB);
                }
            }
        };
        AdColonyThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.adcolony.sdk.c.6
            @Override // java.lang.Runnable
            public void run() {
                while (!c.this.a) {
                    aw.a(runnable);
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                    }
                }
            }
        }));
    }

    private void safedk_c_a_f8c14d38ca30728ec35ddf159b4d43ce(float p0, double p1) {
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "id", this.p);
        y.a(jSONObjectA, "ad_session_id", this.r);
        y.a(jSONObjectA, "exposure", p0);
        y.a(jSONObjectA, "volume", p1);
        new af("AdContainer.on_exposure_change", this.q, jSONObjectA).b();
    }

    void safedk_c_a_d2d56bb731aa95ad867928285012a622() {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.r);
        new af("AdSession.on_error", this.q, jSONObjectA).b();
    }

    String safedk_c_b_1ae71d31d6a1b4f2c9b2a5add1a86237() {
        return this.r;
    }

    int safedk_c_c_690a313581c00ea577f9af0f5968ce42() {
        return this.q;
    }

    int safedk_c_d_adb35f9648c01c68f03682fcf696e926() {
        return this.p;
    }

    HashMap<Integer, ax> safedk_c_e_dbf02b7fec26830a5b5c33436d900e05() {
        return this.e;
    }

    HashMap<Integer, au> safedk_c_f_0165a544963a0e263bd03419b6305416() {
        return this.f;
    }

    HashMap<Integer, u> safedk_c_g_fe7d049a45a4a941c0f8548383739a6a() {
        return this.g;
    }

    HashMap<Integer, ay> safedk_c_h_972f45faa8937078c02123ead49bcee2() {
        return this.h;
    }

    HashMap<Integer, h> safedk_c_i_7cd77150426cec676f5846d2468c5479() {
        return this.i;
    }

    HashMap<Integer, r> safedk_c_j_ef0e113976b7b5e228d2d69cb0f18c04() {
        return this.j;
    }

    HashMap<Integer, w> safedk_c_k_191094b2173b93f92f12a1191e23dedf() {
        return this.k;
    }

    HashMap<Integer, Boolean> safedk_c_l_8f01eb3be7e793e064b48ce540d7610b() {
        return this.l;
    }

    HashMap<Integer, View> safedk_c_m_5ea0a4df6d96927e17b7a3d886e276ec() {
        return this.m;
    }

    ArrayList<ah> safedk_c_n_cadd30ac045b3a23f0dce4cfc7169af2() {
        return this.v;
    }

    ArrayList<String> safedk_c_o_7d60c0d133475d922cce599a057df79a() {
        return this.w;
    }

    int safedk_c_p_6d7b4c68c4e9a43c04ecacd7533b108e() {
        return this.o;
    }

    void safedk_c_a_813a3c5d70d46227b18d4fd382b4466b(int p0) {
        this.o = p0;
    }

    int safedk_c_q_9b31573d112da204aea6bb118f74c0f9() {
        return this.n;
    }

    void safedk_c_b_bc5d8c373387c80a3cba1b44a67fb107(int p0) {
        this.n = p0;
    }

    boolean safedk_c_r_f10783b7163430f3df1da35454b4204a() {
        return this.x;
    }

    void safedk_c_a_694112c1556eaf181411b7943d1fbd45(boolean p0) {
        this.x = p0;
    }

    boolean safedk_c_s_9c6cb537a06760a1bcc3279113e6a713() {
        return this.z;
    }

    void safedk_c_b_bfe14d98ea558d5264616548cf74f2ac(boolean p0) {
        this.z = p0;
    }

    boolean safedk_c_t_e60d6ca102ef92d4da31763d8e7de170() {
        return this.y;
    }

    void safedk_c_c_b83329c3ae0c3f160a7a9fd50b81f625(boolean p0) {
        this.y = p0;
    }

    void safedk_c_a_06006de1d80182eb134d8eb0b9a41c57(AvidManagedVideoAdSession p0) {
        this.A = p0;
        a(this.m);
    }

    void safedk_c_a_0916f1e27c9f8cb481667d8b08cf3930(Map p0) {
        if (this.A != null && p0 != null) {
            Iterator it = p0.entrySet().iterator();
            while (it.hasNext()) {
                safedk_AvidManagedVideoAdSession_registerFriendlyObstruction_fef153250d284fa9299d3efb71bc63f8(this.A, (View) ((Map.Entry) it.next()).getValue());
            }
        }
    }

    void safedk_c_a_8c0039da61812ac114ab97532f35ba26(View p0) {
        if (this.A != null && p0 != null) {
            safedk_AvidManagedVideoAdSession_registerFriendlyObstruction_fef153250d284fa9299d3efb71bc63f8(this.A, p0);
        }
    }
}
