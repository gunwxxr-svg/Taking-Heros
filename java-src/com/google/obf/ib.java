package com.google.obf;

import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ib {
    private final ViewGroup a;
    private final WebView b;

    public ib(hk hkVar, ViewGroup viewGroup) {
        this.a = viewGroup;
        this.b = hkVar.b();
    }

    public void a() {
        ViewGroup viewGroup = (ViewGroup) this.b.getParent();
        if (viewGroup != null) {
            this.b.setVisibility(4);
            viewGroup.removeView(this.b);
        }
        ViewGroup viewGroup2 = this.a;
        WebView webView = this.b;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        if (webView != null) {
            viewGroup2.addView(webView, layoutParams);
        }
        this.b.setVisibility(0);
    }

    public void b() {
        this.b.setVisibility(4);
    }

    public void c() {
        b();
        this.a.removeView(this.b);
    }
}
