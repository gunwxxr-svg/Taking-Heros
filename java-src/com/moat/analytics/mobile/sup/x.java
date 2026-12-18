package com.moat.analytics.mobile.sup;

import android.support.annotation.Nullable;
import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
final class x extends e implements WebAdTracker {
    x(@Nullable ViewGroup viewGroup) {
        this(u.m559(viewGroup, false).orElse(null));
        if (viewGroup == null) {
            String strConcat = "WebAdTracker initialization not successful, ".concat(String.valueOf("Target ViewGroup is null"));
            a.AnonymousClass5.m408(3, "WebAdTracker", this, strConcat);
            a.AnonymousClass5.m407("[ERROR] ", strConcat);
            this.f497 = new l("Target ViewGroup is null");
        }
        if (this.f501 == null) {
            String strConcat2 = "WebAdTracker initialization not successful, ".concat(String.valueOf("No WebView to track inside of ad container"));
            a.AnonymousClass5.m408(3, "WebAdTracker", this, strConcat2);
            a.AnonymousClass5.m407("[ERROR] ", strConcat2);
            this.f497 = new l("No WebView to track inside of ad container");
        }
    }

    x(@Nullable WebView webView) {
        super(webView, false, false);
        a.AnonymousClass5.m408(3, "WebAdTracker", this, "Initializing.");
        if (webView == null) {
            String strConcat = "WebAdTracker initialization not successful, ".concat(String.valueOf("WebView is null"));
            a.AnonymousClass5.m408(3, "WebAdTracker", this, strConcat);
            a.AnonymousClass5.m407("[ERROR] ", strConcat);
            this.f497 = new l("WebView is null");
            return;
        }
        try {
            super.m428(webView);
            a.AnonymousClass5.m407("[SUCCESS] ", new StringBuilder("WebAdTracker created for ").append(m432()).toString());
        } catch (l e) {
            this.f497 = e;
        }
    }

    @Override // com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˏ */
    final String mo430() {
        return "WebAdTracker";
    }
}
