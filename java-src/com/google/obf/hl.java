package com.google.obf;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"SetJavaScriptEnabled", "NewApi"})
public class hl {
    private final a a;
    private final WebView b;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a(hj hjVar);
    }

    public hl(Context context, a aVar) {
        this(new WebView(context), aVar);
    }

    public hl(WebView webView, a aVar) {
        this.a = aVar;
        this.b = webView;
        this.b.setBackgroundColor(0);
        if (Build.VERSION.SDK_INT == 15) {
            this.b.setLayerType(1, null);
        }
        if (Build.VERSION.SDK_INT > 19) {
            webView.getSettings().setMixedContentMode(0);
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.google.obf.hl.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (!str.startsWith("gmsg://")) {
                    return false;
                }
                hl.this.b(str);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                String strValueOf = String.valueOf(str);
                hl.c(strValueOf.length() != 0 ? "Started ".concat(strValueOf) : new String("Started "));
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                String strValueOf = String.valueOf(str);
                hl.c(strValueOf.length() != 0 ? "Finished ".concat(strValueOf) : new String("Finished "));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, int i, String str, String str2) {
                hl.c(new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length()).append("Error: ").append(i).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(str).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(str2).toString());
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        ic.a(webView.getSettings());
    }

    public WebView a() {
        return this.b;
    }

    public void a(String str) {
        this.b.loadUrl(str);
    }

    @TargetApi(19)
    public void a(hj hjVar) {
        String strE = hjVar.e();
        a(true, hjVar, strE);
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this.b.evaluateJavascript(strE, null);
                return;
            } catch (IllegalStateException e) {
                this.b.loadUrl(strE);
                return;
            }
        }
        this.b.loadUrl(strE);
    }

    protected void b(String str) {
        try {
            hj hjVarA = hj.a(str);
            a(false, hjVarA, str);
            this.a.a(hjVarA);
        } catch (IllegalArgumentException e) {
            String strValueOf = String.valueOf(str);
            Log.w("IMASDK", strValueOf.length() != 0 ? "Invalid internal message, ignoring. Please make sure the Google IMA SDK library is up to date. Message: ".concat(strValueOf) : new String("Invalid internal message, ignoring. Please make sure the Google IMA SDK library is up to date. Message: "));
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(str);
            Log.e("IMASDK", strValueOf2.length() != 0 ? "An internal error occured parsing message from javascript.  Message to be parsed: ".concat(strValueOf2) : new String("An internal error occured parsing message from javascript.  Message to be parsed: "), e2);
        }
    }

    static final void a(boolean z, hj hjVar, String str) {
        String str2 = z ? "Sending javascript msg: " : "Received msg: ";
        if (hg.a.a(hg.a.VERBOSE)) {
            String strValueOf = String.valueOf(hjVar);
            Log.d("IMASDK", new StringBuilder(String.valueOf(str2).length() + 7 + String.valueOf(strValueOf).length() + String.valueOf(str).length()).append(str2).append(strValueOf).append("; URL: ").append(str).toString());
        } else if (hg.a.a(hg.a.ABRIDGED)) {
            String strName = hjVar.a().name();
            String strName2 = hjVar.b().name();
            Log.d("IMASDK", new StringBuilder(String.valueOf(str2).length() + 17 + String.valueOf(strName).length() + String.valueOf(strName2).length()).append(str2).append("Channel: ").append(strName).append("; type: ").append(strName2).toString());
        }
    }

    static final void c(String str) {
        if (hg.a.a(hg.a.LIFECYCLE)) {
            Log.d("IMASDK", str);
        }
    }
}
