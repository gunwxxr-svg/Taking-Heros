package com.moat.analytics.mobile.iro;

import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.moat.analytics.mobile.iro.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static LinkedHashSet<String> f428;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/v;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/v;-><clinit>()V");
            safedk_v_clinit_e4ff795f26821a9b9c6f2abdd4fcddf1();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/v;-><clinit>()V");
        }
    }

    v() {
    }

    static void safedk_v_clinit_e4ff795f26821a9b9c6f2abdd4fcddf1() {
        f428 = new LinkedHashSet<>();
    }

    @NonNull
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static Optional<WebView> m380(ViewGroup viewGroup, boolean z) {
        try {
            if (viewGroup == null) {
                return Optional.empty();
            }
            if (viewGroup instanceof WebView) {
                return Optional.of((WebView) viewGroup);
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(viewGroup);
            int i = 0;
            WebView webView = null;
            while (!linkedList.isEmpty() && i < 100) {
                i++;
                ViewGroup viewGroup2 = (ViewGroup) linkedList.poll();
                int childCount = viewGroup2.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup2.getChildAt(i2);
                    if (childAt instanceof WebView) {
                        b.m225(3, "WebViewHound", childAt, "Found WebView");
                        if (z || m381(String.valueOf(childAt.hashCode()))) {
                            if (webView == null) {
                                webView = (WebView) childAt;
                            } else {
                                b.m225(3, "WebViewHound", childAt, "Ambiguous ad container: multiple WebViews reside within it.");
                                b.m223("[ERROR] ", "WebAdTracker not created, ambiguous ad container: multiple WebViews reside within it");
                                webView = null;
                                break;
                            }
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        linkedList.add((ViewGroup) childAt);
                    }
                }
            }
            return Optional.ofNullable(webView);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static boolean m381(String str) {
        try {
            boolean zAdd = f428.add(str);
            if (f428.size() > 50) {
                Iterator<String> it = f428.iterator();
                for (int i = 0; i < 25 && it.hasNext(); i++) {
                    it.next();
                    it.remove();
                }
            }
            b.m225(3, "WebViewHound", null, zAdd ? "Newly Found WebView" : "Already Found WebView");
            return zAdd;
        } catch (Exception e) {
            o.m337(e);
            return false;
        }
    }
}
