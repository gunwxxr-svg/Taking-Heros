package com.smaato.soma.bannerutilities;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoChromeDelegate {
    void onProgressChanged(WebView webView, int i);

    void onRedirection(boolean z);

    void onTitleReceived(String str);
}
