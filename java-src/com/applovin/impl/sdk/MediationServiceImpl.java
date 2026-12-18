package com.applovin.impl.sdk;

import android.app.Activity;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;
import com.applovin.mediation.AppLovinMediationAdapterInfo;
import com.applovin.mediation.AppLovinMediationAdapterStats;
import com.applovin.mediation.AppLovinMediationAdapterStatus;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinMediationService;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class MediationServiceImpl implements AppLovinMediationService {
    public static final String TAG = "MediationServiceImpl";
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private final cr c;
    private final Object d = new Object();
    private long e = 0;
    private String f = null;

    MediationServiceImpl(AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
        this.c = new cr(appLovinSdkImpl);
    }

    private void a(int i, co coVar) {
        if (((Boolean) this.a.get(ee.dK)).booleanValue()) {
            a(NotificationCompat.CATEGORY_ERROR, i, coVar);
        }
    }

    private void a(co coVar, int i, g gVar) {
        gVar.b(coVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(co coVar, int i, AppLovinAdLoadListener appLovinAdLoadListener) {
        a(i, coVar);
        if (appLovinAdLoadListener != null) {
            if (appLovinAdLoadListener instanceof ax) {
                ((ax) appLovinAdLoadListener).a(coVar.t(), i);
            } else {
                appLovinAdLoadListener.failedToReceiveAd(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
    }

    private void a(String str, int i, co coVar) {
        try {
            this.a.getPostbackService().dispatchPostbackAsync(Uri.parse((String) this.a.get(ee.o)).buildUpon().appendQueryParameter("event", str).appendQueryParameter("ec", String.valueOf(i)).appendQueryParameter("clcode", coVar.n()).appendQueryParameter("an", coVar.c()).appendQueryParameter("ac", coVar.b()).build().toString(), null);
        } catch (Throwable th) {
            this.b.e(TAG, "Unable to create post-back URL for mediated '" + str + "'", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(co coVar) {
        if (((Boolean) this.a.get(ee.dI)).booleanValue()) {
            a("imp", 0, coVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(co coVar) {
        if (((Boolean) this.a.get(ee.dJ)).booleanValue()) {
            a("clk", 0, coVar);
        }
    }

    void a() {
        this.c.a();
    }

    void a(co coVar) {
        if (coVar == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        this.b.d(TAG, "Loading " + coVar + "...");
        ct ctVarA = this.c.a(coVar.c(), coVar.b(), coVar.e());
        if (ctVarA != null) {
            ctVarA.a(coVar);
        } else {
            this.b.w(TAG, "Failed to prepare" + coVar + ": adapter not loaded");
        }
    }

    void a(co coVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (coVar == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        this.b.d(TAG, "Loading " + coVar + "...");
        ct ctVarA = this.c.a(coVar.c(), coVar.b(), coVar.e());
        if (ctVarA != null) {
            ctVarA.a(coVar, new dc(this, System.currentTimeMillis(), ctVarA, coVar, appLovinAdLoadListener));
        } else {
            this.b.w(TAG, "Failed to load " + coVar + ": adapter not loaded");
            a(coVar, AppLovinErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED, appLovinAdLoadListener);
        }
    }

    @Override // com.applovin.sdk.AppLovinMediationService
    public Collection<AppLovinMediationAdapterInfo> getAdapterInfo() {
        Collection<String> collectionB = this.c.b();
        Collection<ct> collectionC = this.c.c();
        ArrayList arrayList = new ArrayList(collectionC.size());
        for (ct ctVar : collectionC) {
            String strA = ctVar.a();
            String strF = ctVar.f();
            String strE = ctVar.e();
            if (collectionB.contains(strF)) {
                arrayList.add(new AppLovinMediationAdapterInfo(strA, strF, strE, AppLovinMediationAdapterStatus.ERROR_LOAD));
            } else if (!ctVar.b()) {
                arrayList.add(new AppLovinMediationAdapterInfo(strA, strF, strE, AppLovinMediationAdapterStatus.ERROR_LOAD));
            } else if (ctVar.c()) {
                arrayList.add(new AppLovinMediationAdapterInfo(strA, strF, strE, AppLovinMediationAdapterStatus.READY, ctVar.d(), ctVar.g()));
            } else {
                arrayList.add(new AppLovinMediationAdapterInfo(strA, strF, strE, AppLovinMediationAdapterStatus.ERROR_NOT_READY));
            }
        }
        return arrayList;
    }

    @Override // com.applovin.sdk.AppLovinMediationService
    public AppLovinMediationAdapterStats getLastAdapterStats() {
        synchronized (this.d) {
            if (this.f == null) {
                return null;
            }
            return new AppLovinMediationAdapterStats(this.f, this.e);
        }
    }

    public void showAd(co coVar, String str, Activity activity, g gVar) {
        if (coVar == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        if (gVar == null) {
            throw new IllegalArgumentException("No listeners specified");
        }
        if (!coVar.a()) {
            a(coVar, AppLovinErrorCodes.MEDIATION_ADAPTER_RENDER_NOT_READY_AD, gVar);
            this.b.e(TAG, "Ad " + coVar + " was not ready when provided requestsed to show.");
            return;
        }
        ct ctVarA = this.c.a(coVar.c(), coVar.b(), coVar.e());
        if (ctVarA != null) {
            gVar.b(new dd(this, coVar));
            gVar.b(new de(this, coVar));
            ctVarA.a(coVar, activity, gVar);
        } else {
            a(coVar, AppLovinErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED_ON_RENDER, gVar);
            this.b.w(TAG, "Failed to show " + coVar + ": adapter not loaded");
            this.b.userError(TAG, "There may be an integration problem with the mediated '" + coVar.c() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        }
    }
}
