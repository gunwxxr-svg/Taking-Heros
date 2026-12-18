package com.applovin.impl.adview;

import android.app.Activity;
import android.net.Uri;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.gh;

/* JADX INFO: loaded from: classes3.dex */
class b implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    b(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.s == null && (this.a.p instanceof com.applovin.impl.sdk.l) && this.a.l != null) {
            com.applovin.impl.sdk.l lVar = (com.applovin.impl.sdk.l) this.a.p;
            Object objA = this.a.a;
            if (!(objA instanceof Activity)) {
                objA = gh.a(this.a.l, this.a.c);
            }
            if (!(objA instanceof Activity)) {
                this.a.e.userError("AppLovinAdView", "Unable to expand ad. No Activity found.");
                Uri uriG = lVar.g();
                ei eiVar = new ei(this.a.c);
                if (uriG != null && eiVar.ah()) {
                    this.a.d.trackAndLaunchClick(lVar, this.a.h, this.a.getParentView(), this.a, uriG);
                    if (this.a.i != null) {
                        this.a.i.b();
                    }
                }
                this.a.l.a("javascript:al_onFailedExpand();");
                return;
            }
            if (this.a.b != null) {
                this.a.b.removeView(this.a.l);
            }
            this.a.s = new ar(lVar, this.a.h, this.a.l, (Activity) objA, this.a.c);
            this.a.s.setOnDismissListener(new c(this));
            this.a.s.show();
            com.applovin.impl.sdk.bz.a(this.a.B, this.a.p, (AppLovinAdView) this.a.b, this.a.c);
            if (this.a.i != null) {
                this.a.i.d();
            }
        }
    }
}
