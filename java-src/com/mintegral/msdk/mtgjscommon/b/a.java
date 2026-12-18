package com.mintegral.msdk.mtgjscommon.b;

import android.webkit.WebView;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgjscommon.windvane.c;

/* JADX INFO: compiled from: DefaultWebViewListener.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements c {
    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public final void e() {
        h.a("WindVaneWebView", "onPageStarted");
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public final boolean a() {
        h.a("WindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public void a(WebView webView, int i, String str, String str2) {
        h.a("WindVaneWebView", "onReceivedError");
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public final void b() {
        h.a("WindVaneWebView", "onReceivedSslError");
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public void a(WebView webView, String str) {
        h.a("WindVaneWebView", "onPageFinished");
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public final void c() {
        h.a("WindVaneWebView", "onProgressChanged");
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
    public void d() {
    }
}
