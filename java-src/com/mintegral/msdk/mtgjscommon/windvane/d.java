package com.mintegral.msdk.mtgjscommon.windvane;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MVCallJs.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private static d a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/d;-><clinit>()V");
            safedk_d_clinit_070f589d9a310006d7474ad4f888a314();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_070f589d9a310006d7474ad4f888a314() {
        a = new d();
    }

    private d() {
    }

    public static d a() {
        return a;
    }

    public static void a(Object obj, String str, String str2) {
        String str3;
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (TextUtils.isEmpty(str2)) {
                str3 = String.format("javascript:window.MvBridge.fireEvent('%s', '');", str);
            } else {
                str3 = String.format("javascript:window.MvBridge.fireEvent('%s','%s');", str, j.c(str2));
            }
            if (aVar.a != null) {
                try {
                    MintegralNetworkBridge.webviewLoadUrl(aVar.a, str3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void a(Object obj, String str) {
        String str2;
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = String.format("javascript:window.OfferWall.onSuccess(%s,'');", aVar.g);
            } else {
                str2 = String.format("javascript:window.OfferWall.onSuccess(%s,'%s');", aVar.g, j.c(str));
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
                String.format("javascript:window.MvBridge.onFailure(%s,'');", aVar.g);
            } else {
                str = j.c(str);
            }
            String str2 = String.format("javascript:window.MvBridge.onFailure(%s,'%s');", aVar.g, str);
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
