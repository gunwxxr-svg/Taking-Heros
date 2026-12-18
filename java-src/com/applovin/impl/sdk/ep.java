package com.applovin.impl.sdk;

import android.net.Uri;
import com.applovin.sdk.AppLovinAdLoadListener;

/* JADX INFO: loaded from: classes2.dex */
public class ep extends en {
    private final l a;
    private boolean b;

    public ep(l lVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskCacheAppLovinAd", lVar, appLovinAdLoadListener, appLovinSdkImpl);
        this.a = lVar;
    }

    private void d() {
        this.e.d(this.c, "Caching HTML resources...");
        this.a.a(b(this.a.a(), this.a.P()));
        this.e.d(this.c, "Finish caching non-video resources for ad #" + this.a.getAdIdNumber());
        this.e.d(this.c, "Ad updated with cachedHTML = " + this.a.a());
    }

    private void e() {
        Uri uriA = a(this.a.e());
        if (uriA != null) {
            this.a.c();
            this.a.a(uriA);
        }
    }

    public void a(boolean z) {
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.b()) {
            this.e.d(this.c, "Begin caching for streaming ad #" + this.a.getAdIdNumber() + "...");
            b();
            if (this.b) {
                this.e.d(this.c, "Calling back ad load immediately");
                c();
            }
            d();
            if (!this.b) {
                this.e.d(this.c, "Calling back ad load AFTER caching endcard");
                c();
            }
            e();
        } else {
            this.e.d(this.c, "Begin processing for non-streaming ad #" + this.a.getAdIdNumber() + "...");
            b();
            d();
            e();
            this.e.d(this.c, "Caching finished. Calling back ad load success...");
            c();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a.l();
        f.a(this.a, this.d);
        f.a(jCurrentTimeMillis, this.a, this.d);
        a(this.a);
    }
}
