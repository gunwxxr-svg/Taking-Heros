package com.moat.analytics.mobile.inm;

import android.support.annotation.Nullable;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
class aa extends b implements WebAdTracker {
    aa(@Nullable WebView webView) {
        super(webView, false, false);
        p.a(3, "WebAdTracker", this, "In initialization method.");
        super.a(webView);
        p.a("[SUCCESS] ", a() + " created for " + e());
    }

    @Override // com.moat.analytics.mobile.inm.b
    String a() {
        return "WebAdTracker";
    }
}
