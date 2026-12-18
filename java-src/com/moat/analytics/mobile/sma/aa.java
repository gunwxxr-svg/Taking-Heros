package com.moat.analytics.mobile.sma;

import android.support.annotation.Nullable;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
class aa extends b implements WebAdTracker {
    aa(@Nullable WebView webView) {
        super(webView, false, false);
        p.a(3, "WebAdTracker", this, "Initializing.");
        super.a(webView);
        p.a("[SUCCESS] ", a() + " created for " + e());
    }

    @Override // com.moat.analytics.mobile.sma.b
    String a() {
        return "WebAdTracker";
    }
}
