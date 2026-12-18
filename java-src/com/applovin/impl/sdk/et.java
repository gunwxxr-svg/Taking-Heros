package com.applovin.impl.sdk;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class et extends en {
    private final com.applovin.impl.a.a a;

    public et(com.applovin.impl.a.a aVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskCacheVastAd", aVar, appLovinAdLoadListener, appLovinSdkImpl);
        this.a = aVar;
    }

    private void d() {
        if (!this.a.a(this.d)) {
            this.e.d(this.c, "Companion ad caching disabled. Skipping...");
            return;
        }
        com.applovin.impl.a.f fVarE = this.a.e();
        if (fVarE == null) {
            this.e.d(this.c, "No companion ad provided. Skipping...");
            return;
        }
        com.applovin.impl.a.i iVarB = fVarE.b();
        if (iVarB == null) {
            this.e.e(this.c, "Failed to retrieve non-video resources from companion ad. Skipping...");
            return;
        }
        try {
            Uri uriB = iVarB.b();
            String string = uriB != null ? uriB.toString() : "";
            String strC = iVarB.c();
            if (!URLUtil.isValidUrl(string) && !gh.isValidString(strC)) {
                this.e.w(this.c, "Companion ad does not have any resources attached. Skipping...");
                return;
            }
            if (iVarB.a() == com.applovin.impl.a.j.b) {
                this.e.d(this.c, "Caching static companion ad at " + string + "...");
                List<String> listH = this.a.h();
                Uri uriB2 = b(string, listH, (listH == null || listH.isEmpty()) ? false : true);
                if (uriB2 != null) {
                    iVarB.a(uriB2);
                    return;
                } else {
                    this.e.e(this.c, "Failed to cache static companion ad");
                    return;
                }
            }
            if (iVarB.a() != com.applovin.impl.a.j.d) {
                if (iVarB.a() == com.applovin.impl.a.j.c) {
                    this.e.d(this.c, "Skip caching of iFrame resource...");
                }
            } else {
                if (!gh.isValidString(string)) {
                    this.e.d(this.c, "Caching provided HTML for companion ad. No fetch required. HTML: " + strC);
                    iVarB.a(b(strC, this.a.h()));
                    return;
                }
                this.e.d(this.c, "Begin caching HTML companion ad. Fetching from " + string + "...");
                String strC2 = c(string);
                if (!gh.isValidString(strC2)) {
                    this.e.e(this.c, "Unable to load companion ad resources from " + string);
                } else {
                    this.e.d(this.c, "HTML fetched. Caching HTML now...");
                    iVarB.a(b(strC2, this.a.h()));
                }
            }
        } catch (Throwable th) {
            this.e.e(this.c, "Failed to cache companion ad", th);
        }
    }

    private void e() {
        com.applovin.impl.a.r rVarC;
        Uri uriB;
        if (!this.a.b(this.d)) {
            this.e.d(this.c, "Video caching disabled. Skipping...");
            return;
        }
        if (this.a.a() == null || (rVarC = this.a.c()) == null || (uriB = rVarC.b()) == null) {
            return;
        }
        List<String> listH = this.a.h();
        Uri uriA = a(uriB.toString(), listH, (listH == null || listH.isEmpty()) ? false : true);
        if (uriA == null) {
            this.e.e(this.c, "Failed to cache video file: " + rVarC);
        } else {
            this.e.d(this.c, "Video file successfully cached into: " + uriA);
            rVarC.a(uriA);
        }
    }

    private void f() {
        String strJ;
        if (this.a.k() != null) {
            this.e.d(this.c, "Begin caching HTML template. Fetching from " + this.a.k() + "...");
            strJ = a(this.a.k().toString(), this.a.P());
        } else {
            strJ = this.a.j();
        }
        if (!gh.isValidString(strJ)) {
            this.e.d(this.c, "Unable to load HTML template");
        } else {
            this.a.c(b(strJ, this.a.P()));
            this.e.d(this.c, "Finish caching HTML template " + this.a.j() + " for ad #" + this.a.getAdIdNumber());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.d(this.c, "Begin caching for VAST ad #" + this.a.getAdIdNumber() + "...");
        b();
        d();
        e();
        f();
        c();
        this.e.d(this.c, "Finished caching VAST ad #" + this.a.getAdIdNumber());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a.l();
        f.a(this.a, this.d);
        f.a(jCurrentTimeMillis, this.a, this.d);
        a(this.a);
    }
}
