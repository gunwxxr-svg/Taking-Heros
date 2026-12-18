package com.hyprmx.android.sdk.api.data;

/* JADX INFO: loaded from: classes4.dex */
public final class TrackingPixel {
    public final String name;
    public final Integer offset;
    public final String url;

    public TrackingPixel(String name, String url) {
        this.name = name;
        this.url = url;
        this.offset = null;
    }

    public TrackingPixel(String name, String url, Integer offset) {
        this.name = name;
        this.url = url;
        this.offset = offset;
    }
}
