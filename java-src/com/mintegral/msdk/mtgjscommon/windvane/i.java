package com.mintegral.msdk.mtgjscommon.windvane;

import android.content.Context;

/* JADX INFO: compiled from: WindVanePlugin.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    protected Context mContext;
    protected WindVaneWebView mWebView;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.mContext = context;
        this.mWebView = windVaneWebView;
    }
}
