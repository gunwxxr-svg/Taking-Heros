package com.outfit7.funnetworks.ui.videogallery.webview;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.outfit7.funnetworks.util.ActionUtils;

/* JADX INFO: loaded from: classes.dex */
public class O7WebViewClient extends WebViewClient {
    private static final String INDEX_URL = "play.html";
    private Context context;

    O7WebViewClient(Context context) {
        this.context = context;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        if (url.startsWith("o7urlhttp://")) {
            ActionUtils.openByUri((Activity) this.context, Uri.parse(url.replace("o7urlhttp://", "http://")));
        } else {
            if (url.contains(INDEX_URL)) {
                return false;
            }
            view.loadUrl(url);
        }
        return true;
    }
}
