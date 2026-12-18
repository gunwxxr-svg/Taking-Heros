package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class fr extends fp {
    private final JSONObject a;

    fr(com.applovin.impl.a.g gVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super(gVar, appLovinAdLoadListener, appLovinSdkImpl);
        if (appLovinAdLoadListener == null) {
            throw new IllegalArgumentException("No callback specified.");
        }
        this.a = gVar.c();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.d(this.c, "Processing SDK JSON response...");
        String strA = by.a(this.a, "xml", (String) null, this.d);
        if (!gh.isValidString(strA)) {
            this.e.e(this.c, "No VAST response received.");
            a(com.applovin.impl.a.h.f);
        } else {
            if (strA.length() >= ((Integer) this.d.get(ee.dx)).intValue()) {
                this.e.e(this.c, "VAST response is over max length");
                a(com.applovin.impl.a.h.b);
                return;
            }
            try {
                a(gk.a(strA, this.d));
            } catch (Throwable th) {
                this.e.e(this.c, "Unable to parse VAST response", th);
                a(com.applovin.impl.a.h.b);
            }
        }
    }
}
