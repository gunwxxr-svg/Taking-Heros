package com.mintegral.msdk.mtgjscommon.windvane;

import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: WindVaneCallJs.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static g a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/g;-><clinit>()V");
            safedk_g_clinit_57c07880c6a41eedb66b611110ad7a6c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_57c07880c6a41eedb66b611110ad7a6c() {
        a = new g();
    }

    private g() {
    }

    public static g a() {
        return a;
    }

    public static void a(WebView webView, String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = String.format("javascript:window.WindVane.fireEvent('%s', '');", str);
        } else {
            str3 = String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, j.c(str2));
        }
        if (webView != null) {
            try {
                MintegralNetworkBridge.webviewLoadUrl(webView, str3);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(Object obj, String str) {
        String str2;
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = String.format("javascript:window.WindVane.onSuccess(%s,'');", aVar.g);
            } else {
                str2 = String.format("javascript:window.WindVane.onSuccess(%s,'%s');", aVar.g, j.c(str));
            }
            if (aVar.a != null) {
                try {
                    MintegralNetworkBridge.webviewLoadUrl(aVar.a, str2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void b(Object obj, String str) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.WindVane.onFailure(%s,'');", aVar.g);
            } else {
                str = j.c(str);
            }
            String str2 = String.format("javascript:window.WindVane.onFailure(%s,'%s');", aVar.g, str);
            if (aVar.a != null) {
                try {
                    MintegralNetworkBridge.webviewLoadUrl(aVar.a, str2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
