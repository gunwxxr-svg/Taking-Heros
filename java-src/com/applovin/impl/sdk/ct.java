package com.applovin.impl.sdk;

import android.app.Activity;
import com.applovin.mediation.AppLovinMediatedAdInfo;
import com.applovin.mediation.AppLovinMediationAdapter;
import com.applovin.mediation.AppLovinMediationAdapterConfig;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinLogger;
import com.ironsource.sdk.constants.Constants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class ct {
    private final String a;
    private final AppLovinMediationAdapter b;
    private final AppLovinSdkImpl c;
    private final AppLovinLogger d;
    private cq e;
    private final AtomicBoolean f;

    ct(String str, AppLovinMediationAdapter appLovinMediationAdapter, AppLovinSdkImpl appLovinSdkImpl) {
        if (str == null) {
            throw new IllegalArgumentException("No implementation name specified");
        }
        if (appLovinMediationAdapter == null) {
            throw new IllegalArgumentException("No implementation specified");
        }
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = str;
        this.b = appLovinMediationAdapter;
        this.c = appLovinSdkImpl;
        this.d = appLovinSdkImpl.getLogger();
        this.e = new cq(str, appLovinSdkImpl);
        this.f = new AtomicBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, da daVar) {
        if (!daVar.c.compareAndSet(false, true) || daVar.b == null) {
            return;
        }
        daVar.b.failedToReceiveAd(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinMediatedAdInfo appLovinMediatedAdInfo, da daVar) {
        if (!daVar.c.compareAndSet(false, true) || daVar.b == null) {
            return;
        }
        daVar.b.adReceived(new co(daVar.a, true, appLovinMediatedAdInfo));
    }

    private void a(String str, Runnable runnable) {
        if (runnable == null) {
            throw new IllegalArgumentException("No operation specified");
        }
        try {
            this.d.d("MediationAdapterWrapper", "Running implementation operation '" + str + "'...");
            runnable.run();
        } catch (Throwable th) {
            this.d.e("MediationAdapterWrapper", "Unable to implementation operation run " + str + ", marking " + this + " as disabled", th);
            a("fail_" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(co coVar) {
        Map<String, String> mapE = coVar.e();
        if (mapE != null) {
            this.e.b(mapE);
        }
    }

    public String a() {
        return this.a;
    }

    void a(co coVar) {
        if (coVar == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (!this.f.get()) {
            this.d.w("MediationAdapterWrapper", "Mediation implementation '" + f() + "' was disabled due to earlier failures. Preparing ads with this implementation is disabled.");
        } else if (this.b.isReady()) {
            a("ad_prepare", new cx(this, coVar));
        } else {
            this.d.userError("MediationAdapterWrapper", "Mediation implementation '" + f() + "' is not ready.");
        }
    }

    void a(co coVar, Activity activity, g gVar) {
        if (coVar == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (!coVar.a()) {
            throw new IllegalArgumentException("Mediated ad is not ready");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        if (gVar == null) {
            throw new IllegalArgumentException("No listeners specified");
        }
        a("ad_render", new cy(this, gVar, coVar, activity));
    }

    void a(co coVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (coVar == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (!this.f.get()) {
            this.d.userError("MediationAdapterWrapper", "Mediation implementation '" + f() + "' was disabled due to earlier failures. Loading ads with this implementation is disabled.");
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.MEDIATION_ADAPTER_DISABLED);
                return;
            }
            return;
        }
        if (this.b.isReady()) {
            a("ad_load", new cv(this, coVar, new da(coVar, appLovinAdLoadListener)));
            return;
        }
        this.d.userError("MediationAdapterWrapper", "Mediation implementation '" + f() + "' is not ready.");
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.MEDIATION_ADAPTER_READY_AD);
        }
    }

    void a(String str) {
        this.d.i("MediationAdapterWrapper", "Marking " + f() + " as disabled due to: " + str);
        this.f.set(false);
    }

    void a(Map<String, String> map) {
        a(com.my.target.m.at, new cu(this, map));
    }

    boolean b() {
        return this.f.get();
    }

    boolean c() {
        return b() && this.b.isReady();
    }

    AppLovinMediationAdapter d() {
        return this.b;
    }

    String e() {
        if (this.b != null) {
            try {
                return this.b.getVersion();
            } catch (Throwable th) {
                this.d.e("MediationAdapterWrapper", "Unable to get implementation version, marking " + this + " as disabled", th);
                a("fail_version");
            }
        }
        return null;
    }

    String f() {
        return this.b.getClass().getName();
    }

    AppLovinMediationAdapterConfig g() {
        return this.e;
    }

    public String toString() {
        return "[MediationAdapterWrapper implementation: " + f() + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
