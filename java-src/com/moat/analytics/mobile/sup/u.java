package com.moat.analytics.mobile.sup;

import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.moat.analytics.mobile.sup.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
final class u {

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static final LinkedHashSet<String> f653 = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/u;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/u;-><clinit>()V");
            safedk_u_clinit_b3ed6f5412c0a66ec0ab786049f77758();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/u;-><clinit>()V");
        }
    }

    u() {
    }

    static void safedk_u_clinit_b3ed6f5412c0a66ec0ab786049f77758() {
        f653 = new LinkedHashSet<>();
    }

    @NonNull
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Optional<WebView> m559(ViewGroup viewGroup, boolean z) {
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
                        a.AnonymousClass5.m408(3, "WebViewHound", childAt, "Found WebView");
                        if (z || m560(String.valueOf(childAt.hashCode()))) {
                            if (webView == null) {
                                webView = (WebView) childAt;
                            } else {
                                a.AnonymousClass5.m408(3, "WebViewHound", childAt, "Ambiguous ad container: multiple WebViews reside within it.");
                                a.AnonymousClass5.m407("[ERROR] ", "WebAdTracker not created, ambiguous ad container: multiple WebViews reside within it");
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

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static boolean m560(String str) {
        try {
            boolean zAdd = f653.add(str);
            if (f653.size() > 50) {
                Iterator<String> it = f653.iterator();
                for (int i = 0; i < 25 && it.hasNext(); i++) {
                    it.next();
                    it.remove();
                }
            }
            a.AnonymousClass5.m408(3, "WebViewHound", null, zAdd ? "Newly Found WebView" : "Already Found WebView");
            return zAdd;
        } catch (Exception e) {
            l.m495(e);
            return false;
        }
    }
}
