package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class da {
    private final co a;
    private final AppLovinAdLoadListener b;
    private final AtomicBoolean c = new AtomicBoolean();

    da(co coVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        this.b = appLovinAdLoadListener;
        this.a = coVar;
    }
}
