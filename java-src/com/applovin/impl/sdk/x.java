package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdUpdateListener;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
class x {
    final Object a;
    AppLovinAd b;
    long c;
    boolean d;
    private final Collection<AppLovinAdUpdateListener> e;
    private final Collection<AppLovinAdLoadListener> f;

    private x() {
        this.a = new Object();
        this.e = new HashSet();
        this.f = new HashSet();
    }

    /* synthetic */ x(t tVar) {
        this();
    }

    public String toString() {
        return "AdLoadState{loadedAd=" + this.b + ", loadedAdExpiration=" + this.c + ", isWaitingForAd=" + this.d + ", updateListeners=" + this.e + ", pendingAdListeners=" + this.f + '}';
    }
}
