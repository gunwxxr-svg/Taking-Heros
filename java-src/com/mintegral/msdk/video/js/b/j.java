package com.mintegral.msdk.video.js.b;

import android.util.Base64;
import android.webkit.WebView;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.video.module.MintegralVideoView;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSNotifyProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends d {
    private WebView a;

    public j(WebView webView) {
        this.a = webView;
    }

    @Override // com.mintegral.msdk.video.js.b.d, com.mintegral.msdk.video.js.e
    public final void a(int i) {
        super.a(i);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.mintegral.msdk.mtgjscommon.windvane.g.a();
            com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onVideoStatusNotify", strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mintegral.msdk.video.js.b.d, com.mintegral.msdk.video.js.e
    public final void a(int i, String str) {
        super.a(i, str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            jSONObject.put("pt", str);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.mintegral.msdk.mtgjscommon.windvane.g.a();
            com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onJSClick", strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mintegral.msdk.video.js.b.d, com.mintegral.msdk.video.js.e
    public final void a(MintegralVideoView.a aVar) {
        super.a(aVar);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", a(aVar.a, aVar.b));
            jSONObject.put("time", String.valueOf(aVar.a));
            jSONObject.put("duration", String.valueOf(aVar.b));
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.mintegral.msdk.mtgjscommon.windvane.g.a();
            com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onVideoProgressNotify", strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String a(int i, int i2) {
        if (i2 != 0) {
            try {
                return new StringBuilder().append(com.mintegral.msdk.base.utils.l.a(Double.valueOf(i / i2))).toString();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return String.valueOf(i2);
    }

    @Override // com.mintegral.msdk.video.js.b.d, com.mintegral.msdk.video.js.e
    public final void a() {
        super.a();
        com.mintegral.msdk.mtgjscommon.windvane.g.a();
        com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "webviewshow", "");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    @Override // com.mintegral.msdk.video.js.b.d, com.mintegral.msdk.video.js.e
    public final void a(int i, int i2, int i3, int i4) {
        String str;
        super.a(i, i2, i3, i4);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (i == 2) {
                if (i2 != 1) {
                    str = "landscape";
                } else {
                    str = "portrait";
                }
            } else if (i2 == 2) {
                str = "landscape";
            } else {
                str = "portrait";
            }
            jSONObject2.put("orientation", str);
            jSONObject2.put("screen_width", i3);
            jSONObject2.put("screen_height", i4);
            jSONObject.put("data", jSONObject2);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.mintegral.msdk.mtgjscommon.windvane.g.a();
            com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "showDataInfo", strEncodeToString);
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }
}
