package com.mintegral.msdk.video.js.b;

import android.content.res.Configuration;
import android.util.Base64;
import android.webkit.WebView;
import org.json.JSONObject;

/* JADX INFO: compiled from: JSActivityProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends a {
    private WebView a;
    private int b = 0;

    public g(WebView webView) {
        this.a = webView;
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final void a() {
        super.a();
        this.b = 1;
        com.mintegral.msdk.mtgjscommon.windvane.g.a();
        com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onSystemPause", "");
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final void b() {
        super.b();
        this.b = 0;
        com.mintegral.msdk.mtgjscommon.windvane.g.a();
        com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onSystemResume", "");
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final void c() {
        super.c();
        com.mintegral.msdk.mtgjscommon.windvane.g.a();
        com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onSystemDestory", "");
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final void a(Configuration configuration) {
        super.a(configuration);
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.mintegral.msdk.mtgjscommon.windvane.g.a();
            com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "orientation", strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final void d() {
        super.d();
        com.mintegral.msdk.mtgjscommon.windvane.g.a();
        com.mintegral.msdk.mtgjscommon.windvane.g.a(this.a, "onSystemBackPressed", "");
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final void a(int i) {
        super.a(i);
        this.b = i;
    }

    @Override // com.mintegral.msdk.video.js.b.a, com.mintegral.msdk.video.js.a
    public final int e() {
        return this.b;
    }
}
