package com.mintegral.msdk.mtgjscommon.windvane;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: WindVaneApiManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private static HashMap<String, Class> a;
    private Context b;
    private WindVaneWebView c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/f;-><clinit>()V");
            safedk_f_clinit_e2091147bb383740c49185b017cb5b19();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_e2091147bb383740c49185b017cb5b19() {
        a = new HashMap<>();
    }

    public f(Context context, WindVaneWebView windVaneWebView) {
        this.b = context;
        this.c = windVaneWebView;
        a(MvBridge.class);
        try {
            a(Class.forName("com.mintegral.msdk.offerwall.jscommon.OfferWall"));
        } catch (ClassNotFoundException e) {
        }
        try {
            a(Class.forName("com.mintegral.msdk.interstitial.jscommon.interstitial"));
        } catch (ClassNotFoundException e2) {
        }
        try {
            a(Class.forName("com.mintegral.msdk.video.js.bridge.RewardJs"));
        } catch (ClassNotFoundException e3) {
        }
        try {
            a(Class.forName("com.mintegral.msdk.video.js.bridge.VideoBridge"));
        } catch (ClassNotFoundException e4) {
        }
        try {
            a(Class.forName("com.mintegral.msdk.mtgjscommon.authority.jscommon.PrivateAuthorityJSBridge"));
        } catch (ClassNotFoundException e5) {
        }
    }

    public final void a(Context context) {
        this.b = context;
    }

    private static Object a(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = a.get(str);
        if (cls != null) {
            try {
                if (i.class.isAssignableFrom(cls)) {
                    i iVar = (i) cls.newInstance();
                    iVar.initialize(context, windVaneWebView);
                    return iVar;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static void a(Class cls) {
        if (a == null) {
            a = new HashMap<>();
        }
        a.put(cls.getSimpleName(), cls);
    }

    public final Object a(String str) {
        if (a == null) {
            a = new HashMap<>();
        }
        return a(str, this.c, this.b);
    }
}
