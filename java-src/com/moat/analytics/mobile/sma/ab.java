package com.moat.analytics.mobile.sma;

import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
class ab {
    ab() {
    }

    @NonNull
    static com.moat.analytics.mobile.sma.a.b.a<WebView> a(ViewGroup viewGroup) {
        if (viewGroup instanceof WebView) {
            return com.moat.analytics.mobile.sma.a.b.a.a((WebView) viewGroup);
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(viewGroup);
        int i = 0;
        WebView webView = null;
        while (!linkedList.isEmpty() && i < 100) {
            int i2 = i + 1;
            ViewGroup viewGroup2 = (ViewGroup) linkedList.poll();
            int childCount = viewGroup2.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup2.getChildAt(i3);
                if (childAt instanceof WebView) {
                    if (webView != null) {
                        p.a(3, "WebViewHound", childAt, "Ambiguous ad container: multiple WebViews reside within it.");
                        p.a("[ERROR] ", "WebAdTracker not created, ambiguous ad container: multiple WebViews reside within it");
                        webView = null;
                        break;
                    }
                    webView = (WebView) childAt;
                }
                if (childAt instanceof ViewGroup) {
                    linkedList.add((ViewGroup) childAt);
                }
            }
            i = i2;
        }
        return com.moat.analytics.mobile.sma.a.b.a.b(webView);
    }
}
