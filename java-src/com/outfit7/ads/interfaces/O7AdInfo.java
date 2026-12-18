package com.outfit7.ads.interfaces;

/* JADX INFO: loaded from: classes3.dex */
public class O7AdInfo {
    private final O7AdType mAdType;
    private final O7AdapterInfo mAdapter;

    public O7AdInfo(O7AdType adType, O7AdapterInfo adapter) {
        this.mAdType = adType;
        this.mAdapter = adapter;
    }

    public O7AdType getAdType() {
        return this.mAdType;
    }

    public O7AdapterInfo getAdapter() {
        return this.mAdapter;
    }
}
