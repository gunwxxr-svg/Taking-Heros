package com.inmobi.ads;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: NativeWebViewAsset.java */
/* JADX INFO: loaded from: classes.dex */
public final class bc extends ag {
    boolean A;
    boolean B;
    String z;

    bc(String str, String str2, ah ahVar, String str3, boolean z) {
        super(str, str2, "WEBVIEW", ahVar);
        this.A = false;
        this.B = false;
        this.e = str3;
        this.B = z;
    }

    static String c(@NonNull String str) {
        switch (str.trim()) {
            case "url":
                return "URL";
            case "html":
                return "HTML";
            case "reference_iframe":
                return "REF_IFRAME";
            case "reference_html":
                return "REF_HTML";
            default:
                return "UNKNOWN";
        }
    }
}
