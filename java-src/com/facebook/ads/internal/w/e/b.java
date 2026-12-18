package com.facebook.ads.internal.w.e;

import android.text.TextUtils;
import android.webkit.WebView;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static String a() {
        String urlPrefix = AdInternalSettings.getUrlPrefix();
        return TextUtils.isEmpty(urlPrefix) ? "https://www.facebook.com/" : String.format(Locale.US, "https://www.%s.facebook.com", urlPrefix);
    }

    public static void a(WebView webView) {
        FacebookAudienceNetworkNetworkBridge.webviewLoadUrl(webView, "about:blank");
        webView.clearCache(true);
    }
}
