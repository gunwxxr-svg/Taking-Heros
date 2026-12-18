package com.moat.analytics.mobile.iro;

import android.support.annotation.Nullable;
import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
final class x extends c implements WebAdTracker {
    x(@Nullable ViewGroup viewGroup) {
        this(v.m380(viewGroup, false).orElse(null));
        if (viewGroup == null) {
            String str = "WebAdTracker initialization not successful, Target ViewGroup is null";
            b.m225(3, "WebAdTracker", this, str);
            b.m223("[ERROR] ", str);
            this.f262 = new o("Target ViewGroup is null");
        }
        if (this.f266 == null) {
            String str2 = "WebAdTracker initialization not successful, No WebView to track inside of ad container";
            b.m225(3, "WebAdTracker", this, str2);
            b.m223("[ERROR] ", str2);
            this.f262 = new o("No WebView to track inside of ad container");
        }
    }

    x(@Nullable WebView webView) {
        super(webView, false, false);
        b.m225(3, "WebAdTracker", this, "Initializing.");
        if (webView == null) {
            String str = "WebAdTracker initialization not successful, WebView is null";
            b.m225(3, "WebAdTracker", this, str);
            b.m223("[ERROR] ", str);
            this.f262 = new o("WebView is null");
            return;
        }
        try {
            super.m235(webView);
            b.m223("[SUCCESS] ", "WebAdTracker created for " + m232());
        } catch (o e) {
            this.f262 = e;
        }
    }

    @Override // com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˊ */
    final String mo233() {
        return "WebAdTracker";
    }
}
