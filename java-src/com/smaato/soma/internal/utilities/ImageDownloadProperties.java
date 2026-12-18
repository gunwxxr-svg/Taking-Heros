package com.smaato.soma.internal.utilities;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class ImageDownloadProperties {
    Context context;
    String url;

    public ImageDownloadProperties(String url, Context context) {
        this.url = url;
        this.context = context;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String url) {
        this.url = url;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void setContext(Context context) {
        this.context = context;
    }
}
