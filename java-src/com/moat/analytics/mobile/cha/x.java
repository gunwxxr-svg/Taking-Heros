package com.moat.analytics.mobile.cha;

import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.moat.analytics.mobile.cha.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
final class x {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static final LinkedHashSet<String> f227 = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/x;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/x;-><clinit>()V");
            safedk_x_clinit_83c011929b9e84e3031bfc33aa443315();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/x;-><clinit>()V");
        }
    }

    x() {
    }

    static void safedk_x_clinit_83c011929b9e84e3031bfc33aa443315() {
        f227 = new LinkedHashSet<>();
    }

    @NonNull
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static Optional<WebView> m208(ViewGroup viewGroup, boolean z) {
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
                        a.m33(3, "WebViewHound", childAt, "Found WebView");
                        if (z || m209(String.valueOf(childAt.hashCode()))) {
                            if (webView == null) {
                                webView = (WebView) childAt;
                            } else {
                                a.m33(3, "WebViewHound", childAt, "Ambiguous ad container: multiple WebViews reside within it.");
                                a.m30("[ERROR] ", "WebAdTracker not created, ambiguous ad container: multiple WebViews reside within it");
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

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m209(String str) {
        try {
            boolean zAdd = f227.add(str);
            if (f227.size() > 50) {
                Iterator<String> it = f227.iterator();
                for (int i = 0; i < 25 && it.hasNext(); i++) {
                    it.next();
                    it.remove();
                }
            }
            a.m33(3, "WebViewHound", null, zAdd ? "Newly Found WebView" : "Already Found WebView");
            return zAdd;
        } catch (Exception e) {
            o.m153(e);
            return false;
        }
    }
}
