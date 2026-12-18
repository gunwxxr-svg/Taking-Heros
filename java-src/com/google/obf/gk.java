package com.google.obf;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gk implements AdErrorEvent {
    private final AdError a;
    private final Object b;

    gk(AdError adError) {
        this.a = adError;
        this.b = null;
    }

    gk(AdError adError, Object obj) {
        this.a = adError;
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public AdError getError() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public Object getUserRequestContext() {
        return this.b;
    }
}
