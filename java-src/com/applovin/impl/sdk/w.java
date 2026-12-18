package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdUpdateListener;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class w implements AppLovinAdLoadListener {
    final /* synthetic */ AppLovinAdServiceImpl a;
    private final x b;

    private w(AppLovinAdServiceImpl appLovinAdServiceImpl, x xVar) {
        this.a = appLovinAdServiceImpl;
        this.b = xVar;
    }

    /* synthetic */ w(AppLovinAdServiceImpl appLovinAdServiceImpl, x xVar, t tVar) {
        this(appLovinAdServiceImpl, xVar);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        HashSet hashSet;
        HashSet hashSet2;
        p pVarT = ((s) appLovinAd).t();
        if (!(appLovinAd instanceof au) && pVarT.l()) {
            this.a.a.c().adReceived(appLovinAd);
            appLovinAd = new au(pVarT, this.a.a);
        }
        synchronized (this.b.a) {
            if (pVarT.i()) {
                long j = pVarT.j();
                if (j > 0) {
                    this.b.c = (j * 1000) + System.currentTimeMillis();
                } else if (j == 0) {
                    this.b.c = Long.MAX_VALUE;
                }
                this.b.b = appLovinAd;
            } else {
                this.b.b = null;
                this.b.c = 0L;
            }
            hashSet = new HashSet(this.b.f);
            this.b.f.clear();
            hashSet2 = new HashSet(this.b.e);
            this.b.d = false;
        }
        this.a.b(pVarT);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                ((AppLovinAdLoadListener) it.next()).adReceived(appLovinAd);
            } catch (Throwable th) {
                this.a.b.e("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
            }
        }
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            try {
                ((AppLovinAdUpdateListener) it2.next()).adUpdated(appLovinAd);
            } catch (Throwable th2) {
                this.a.b.e("AppLovinAdService", "Unable to notify listener about an updated loaded ad", th2);
            }
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        HashSet hashSet;
        synchronized (this.b.a) {
            hashSet = new HashSet(this.b.f);
            this.b.f.clear();
            this.b.d = false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                ((AppLovinAdLoadListener) it.next()).failedToReceiveAd(i);
            } catch (Throwable th) {
                this.a.b.e("AppLovinAdService", "Unable to notify listener about ad load failure", th);
            }
        }
    }
}
