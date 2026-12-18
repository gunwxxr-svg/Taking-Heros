package com.applovin.impl.sdk;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.AdViewControllerImpl;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdUpdateListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinAdServiceImpl implements AppLovinAdService {
    public static String URI_LOAD_URL;
    public static String URI_NO_OP;
    public static String URI_SKIP_AD;
    public static String URI_TRACK_CLICK_IMMEDIATELY;
    private final AppLovinSdkImpl a;
    private final AppLovinLogger b;
    private Handler c;
    private final Map<p, x> d;
    private final Object e = new Object();

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;-><clinit>()V");
            safedk_AppLovinAdServiceImpl_clinit_6363a264c37452d5c2a2e845db6d7652();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;-><clinit>()V");
        }
    }

    AppLovinAdServiceImpl(AppLovinSdkImpl appLovinSdkImpl) {
        t tVar = null;
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
        this.c = new Handler(Looper.getMainLooper());
        this.d = new HashMap(8);
        this.d.put(p.c(appLovinSdkImpl), new x(tVar));
        this.d.put(p.d(appLovinSdkImpl), new x(tVar));
        this.d.put(p.e(appLovinSdkImpl), new x(tVar));
        this.d.put(p.f(appLovinSdkImpl), new x(tVar));
        this.d.put(p.g(appLovinSdkImpl), new x(tVar));
        this.d.put(p.h(appLovinSdkImpl), new x(tVar));
        this.d.put(p.i(appLovinSdkImpl), new x(tVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public x a(p pVar) {
        x xVar;
        synchronized (this.e) {
            xVar = this.d.get(pVar);
            if (xVar == null) {
                xVar = new x(null);
                this.d.put(pVar, xVar);
            }
        }
        return xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri, ar arVar, AppLovinAdView appLovinAdView, AdViewControllerImpl adViewControllerImpl) {
        if (appLovinAdView == null) {
            this.b.e("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
            return;
        }
        adViewControllerImpl.removeClickTrackingOverlay();
        expireAdLoadState(arVar);
        if (AppLovinSdkUtils.openUri(appLovinAdView.getContext(), uri, this.a)) {
            bz.c(adViewControllerImpl.getAdViewEventListener(), arVar, appLovinAdView, this.a);
        }
        adViewControllerImpl.dismissInterstitialIfRequired();
    }

    private void a(ar arVar, String str) {
        String strB = arVar.b(str);
        if (AppLovinSdkUtils.isValidString(strB)) {
            this.a.getPersistentPostbackManager().a(strB, (Map<String, String>) null);
        }
    }

    private void a(eb ebVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (!aj.a(this.a.getApplicationContext(), this.a) && !((Boolean) this.a.get(ee.cF)).booleanValue()) {
            this.b.userError("AppLovinAdService", "Failing ad load due to no internet connection.");
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.NO_NETWORK);
        } else {
            this.a.f();
            this.b.i("AppLovinAdService", "Loading ad using '" + ebVar.getClass().getSimpleName() + "'...");
            this.a.getTaskManager().a(ebVar, fi.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p pVar, w wVar) {
        AppLovinAd appLovinAd = (AppLovinAd) this.a.c().e(pVar);
        if (appLovinAd != null) {
            this.b.d("AppLovinAdService", "Using pre-loaded ad: " + appLovinAd + " for " + pVar);
            wVar.adReceived(appLovinAd);
        } else {
            a(new fb(pVar, wVar, this.a), wVar);
        }
        if (pVar.l() && appLovinAd == null) {
            return;
        }
        if (pVar.m()) {
            this.a.c().j(pVar);
        } else {
            if (appLovinAd == null || pVar.h() <= 0) {
                return;
            }
            this.a.c().j(pVar);
        }
    }

    private void a(p pVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinAd appLovinAd;
        if (pVar == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        if (!aj.a(this.a.getApplicationContext(), this.a) && !((Boolean) this.a.get(ee.cF)).booleanValue()) {
            this.b.userError("AppLovinAdService", "Failing ad load due to no internet connection.");
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.NO_NETWORK);
            return;
        }
        if (((Boolean) this.a.get(ee.cZ)).booleanValue() && !pVar.m() && this.a.getZoneManager().a() && !this.a.getZoneManager().a(pVar)) {
            this.b.userError("AppLovinAdService", "Failed to load ad for zone (" + pVar.a() + "). Please check that the zone has been added to your AppLovin account.");
            appLovinAdLoadListener.failedToReceiveAd(-7);
            return;
        }
        this.a.getLogger().d("AppLovinAdService", "Loading next ad of zone {" + pVar + "}...");
        x xVarA = a(pVar);
        synchronized (xVarA.a) {
            boolean z = System.currentTimeMillis() > xVarA.c;
            if (xVarA.b == null || z) {
                xVarA.f.add(appLovinAdLoadListener);
                if (xVarA.d) {
                    this.b.d("AppLovinAdService", "Already waiting on an ad load...");
                    appLovinAd = null;
                } else {
                    this.b.d("AppLovinAdService", "Loading next ad...");
                    xVarA.d = true;
                    w wVar = new w(this, xVarA, null);
                    if (!pVar.k()) {
                        this.b.d("AppLovinAdService", "Task merge not necessary.");
                        a(pVar, wVar);
                    } else if (this.a.c().a(pVar, wVar)) {
                        this.b.d("AppLovinAdService", "Attaching load listener to initial preload task...");
                    } else {
                        this.b.d("AppLovinAdService", "Skipped attach of initial preload callback.");
                        a(pVar, wVar);
                    }
                    appLovinAd = null;
                }
            } else {
                appLovinAd = xVarA.b;
            }
        }
        if (appLovinAd != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        return ((PowerManager) this.a.getApplicationContext().getSystemService("power")).isScreenOn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(p pVar) {
        long j = pVar.j();
        if (j > 0) {
            this.a.getTaskManager().a(new y(this, pVar, null), fi.a, (j + 2) * 1000);
        }
    }

    static void safedk_AppLovinAdServiceImpl_clinit_6363a264c37452d5c2a2e845db6d7652() {
        URI_NO_OP = "/adservice/no_op";
        URI_TRACK_CLICK_IMMEDIATELY = "/adservice/track_click_now";
        URI_SKIP_AD = "/adservice/skip";
        URI_LOAD_URL = "/adservice/load_url";
    }

    void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        a(p.h(this.a), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void addAdUpdateListener(AppLovinAdUpdateListener appLovinAdUpdateListener) {
        addAdUpdateListener(appLovinAdUpdateListener, AppLovinAdSize.BANNER);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void addAdUpdateListener(AppLovinAdUpdateListener appLovinAdUpdateListener, AppLovinAdSize appLovinAdSize) {
        if (appLovinAdUpdateListener == null) {
            throw new IllegalArgumentException("No ad listener specified");
        }
        if (appLovinAdSize == null) {
            throw new IllegalArgumentException("No ad size specified");
        }
        p pVarA = p.a(appLovinAdSize, AppLovinAdType.REGULAR, q.b, this.a);
        x xVarA = a(pVarA);
        boolean z = false;
        synchronized (xVarA.a) {
            if (xVarA.c > 0 && !xVarA.e.contains(appLovinAdUpdateListener)) {
                xVarA.e.add(appLovinAdUpdateListener);
                z = true;
                this.b.d("AppLovinAdService", "Added update listener: " + appLovinAdUpdateListener);
            }
        }
        if (z) {
            this.a.getTaskManager().a(new y(this, pVarA, null), fi.a);
        }
    }

    void b(AppLovinAdLoadListener appLovinAdLoadListener) {
        a(p.i(this.a), appLovinAdLoadListener);
    }

    public AppLovinAd dequeueAd(p pVar) {
        AppLovinAd appLovinAd = (AppLovinAd) this.a.c().d(pVar);
        this.b.d("AppLovinAdService", "Dequeued ad: " + appLovinAd + " for zone: " + pVar + "...");
        return appLovinAd;
    }

    public void expireAdLoadState(AppLovinAd appLovinAd) {
        if (appLovinAd == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (!(appLovinAd instanceof s)) {
            throw new IllegalArgumentException("Unknown ad type specified: " + appLovinAd.getClass().getName());
        }
        x xVarA = a(((s) appLovinAd).t());
        synchronized (xVarA.a) {
            xVarA.b = null;
            xVarA.c = 0L;
        }
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        ab abVarA;
        try {
            abVarA = this.a.getDataCollector().a(((Integer) this.a.get(ee.ds)).intValue());
        } catch (Throwable th) {
            this.b.e("AppLovinAdService", "Encountered error while generating bid token", th);
            abVarA = null;
        }
        if (abVarA == null) {
            return "";
        }
        if (TextUtils.isEmpty(abVarA.a())) {
            this.b.e("AppLovinAdService", "Failed to generate bid token");
        } else {
            this.b.d("AppLovinAdService", "Generated bid token: " + abVarA);
        }
        if (!abVarA.b()) {
            this.b.userError("AppLovinAdService", "Bid token generated too early in session - please initialize the SDK first. Not doing so can negatively impact your eCPMs!");
        }
        return abVarA.a();
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public boolean hasPreloadedAd(AppLovinAdSize appLovinAdSize) {
        return this.a.c().h(p.a(appLovinAdSize, AppLovinAdType.REGULAR, q.b, this.a));
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public boolean hasPreloadedAdForZoneId(String str) {
        if (TextUtils.isEmpty(str)) {
            this.b.userError("AppLovinAdService", "Unable to check if ad is preloaded - invalid zone id");
            return false;
        }
        return this.a.c().h(p.a(str, this.a));
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        a(p.a(appLovinAdSize, AppLovinAdType.REGULAR, q.b, this.a), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        String strTrim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(strTrim)) {
            this.b.userError("AppLovinAdService", "Invalid ad token specified");
            appLovinAdLoadListener.failedToReceiveAd(-8);
            return;
        }
        n nVar = new n(strTrim, this.a);
        if (nVar.b() == o.b) {
            this.b.d("AppLovinAdService", "Loading next ad for token: " + nVar);
            a(new fe(nVar, appLovinAdLoadListener, this.a), appLovinAdLoadListener);
            return;
        }
        if (nVar.b() != o.c) {
            this.b.userError("AppLovinAdService", "Invalid ad token specified: " + nVar);
            appLovinAdLoadListener.failedToReceiveAd(-8);
            return;
        }
        JSONObject jSONObjectD = nVar.d();
        if (jSONObjectD == null) {
            this.b.e("AppLovinAdService", "Unable to retrieve ad response JSON from token: " + nVar);
            appLovinAdLoadListener.failedToReceiveAd(-8);
        } else if (by.a(jSONObjectD, CampaignUnit.JSON_KEY_ADS, new JSONArray(), this.a).length() > 0) {
            this.b.d("AppLovinAdService", "Rendering ad for token: " + nVar);
            a(new fn(jSONObjectD, gh.a(jSONObjectD, this.a), m.g, appLovinAdLoadListener, this.a), appLovinAdLoadListener);
        } else {
            this.b.e("AppLovinAdService", "No ad returned from the server for token: " + nVar);
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.NO_FILL);
        }
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No zone id specified");
        }
        this.b.d("AppLovinAdService", "Loading next ad of zone {" + str + "}");
        a(p.a(str, this.a), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneIds(List<String> list, AppLovinAdLoadListener appLovinAdLoadListener) {
        List<String> listA = ad.a(list);
        if (listA == null || listA.isEmpty()) {
            this.b.userError("AppLovinAdService", "No zones were provided");
            appLovinAdLoadListener.failedToReceiveAd(-7);
        } else {
            this.b.d("AppLovinAdService", "Loading next ad for zones: " + listA);
            a(new fa(listA, appLovinAdLoadListener, this.a), appLovinAdLoadListener);
        }
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextMediatedAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        a(p.g(this.a), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void preloadAd(AppLovinAdSize appLovinAdSize) {
        this.a.f();
        this.a.c().j(p.a(appLovinAdSize, AppLovinAdType.REGULAR, q.b, this.a));
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void preloadAdForZoneId(String str) {
        if (TextUtils.isEmpty(str)) {
            this.b.userError("AppLovinAdService", "Unable to preload ad for invalid zone identifier");
            return;
        }
        p pVarA = p.a(str, this.a);
        this.a.c().i(pVarA);
        this.a.c().j(pVarA);
    }

    public void preloadAds(p pVar) {
        this.a.c().i(pVar);
        int iH = pVar.h();
        if (iH == 0 && this.a.c().b(pVar)) {
            iH = 1;
        }
        this.a.c().b(pVar, iH);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void removeAdUpdateListener(AppLovinAdUpdateListener appLovinAdUpdateListener, AppLovinAdSize appLovinAdSize) {
        if (appLovinAdSize == null) {
            throw new IllegalArgumentException("No ad size specified");
        }
        if (appLovinAdUpdateListener == null) {
            return;
        }
        x xVarA = a(p.a(appLovinAdSize, AppLovinAdType.REGULAR, q.b, this.a));
        synchronized (xVarA.a) {
            if (xVarA.e.contains(appLovinAdUpdateListener)) {
                xVarA.e.remove(appLovinAdUpdateListener);
                this.b.d("AppLovinAdService", "Removed update listener: " + appLovinAdUpdateListener);
            }
        }
    }

    public void trackAndLaunchClick(ar arVar, String str, AppLovinAdView appLovinAdView, AdViewControllerImpl adViewControllerImpl, Uri uri) {
        a(arVar, str);
        a(uri, arVar, appLovinAdView, adViewControllerImpl);
    }

    public void trackAndLaunchForegroundClick(ar arVar, String str, AppLovinAdView appLovinAdView, AdViewControllerImpl adViewControllerImpl, Uri uri) {
        if (arVar == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        this.b.d("AppLovinAdService", "Tracking foreground click on an ad...");
        this.a.getPostbackService().dispatchPostbackAsync(arVar.b(str), null, null, ((Integer) this.a.get(ee.bX)).intValue(), ((Integer) this.a.get(ee.bY)).intValue(), ((Integer) this.a.get(ee.bZ)).intValue(), new t(this, adViewControllerImpl, uri, arVar, appLovinAdView));
    }

    public void trackAndLaunchVideoClick(ar arVar, String str, AppLovinAdView appLovinAdView, Uri uri) {
        a(arVar, str);
        AppLovinSdkUtils.openUri(appLovinAdView.getContext(), uri, this.a);
    }
}
