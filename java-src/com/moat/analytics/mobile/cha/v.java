package com.moat.analytics.mobile.cha;

import android.support.annotation.Nullable;
import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
final class v extends d implements WebAdTracker {
    v(@Nullable ViewGroup viewGroup) {
        this(x.m208(viewGroup, false).orElse(null));
        if (viewGroup == null) {
            String str = "WebAdTracker initialization not successful, Target ViewGroup is null";
            a.m33(3, "WebAdTracker", this, str);
            a.m30("[ERROR] ", str);
            this.f53 = new o("Target ViewGroup is null");
        }
        if (this.f51 == null) {
            String str2 = "WebAdTracker initialization not successful, No WebView to track inside of ad container";
            a.m33(3, "WebAdTracker", this, str2);
            a.m30("[ERROR] ", str2);
            this.f53 = new o("No WebView to track inside of ad container");
        }
    }

    v(@Nullable WebView webView) {
        super(webView, false, false);
        a.m33(3, "WebAdTracker", this, "Initializing.");
        if (webView == null) {
            String str = "WebAdTracker initialization not successful, WebView is null";
            a.m33(3, "WebAdTracker", this, str);
            a.m30("[ERROR] ", str);
            this.f53 = new o("WebView is null");
            return;
        }
        try {
            super.m66(webView);
            a.m30("[SUCCESS] ", "WebAdTracker created for " + m59());
        } catch (o e) {
            this.f53 = e;
        }
    }

    @Override // com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ */
    final String mo63() {
        return "WebAdTracker";
    }
}
