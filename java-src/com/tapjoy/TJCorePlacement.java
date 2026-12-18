package com.tapjoy;

import android.content.Context;
import android.os.SystemClock;
import com.mopub.common.AdType;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.cg;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.d;
import com.tapjoy.internal.ee;
import com.tapjoy.internal.el;
import com.tapjoy.internal.ep;
import com.tapjoy.internal.et;
import com.tapjoy.internal.ex;
import com.tapjoy.internal.ey;
import com.tapjoy.internal.ez;
import com.tapjoy.internal.fd;
import com.tapjoy.internal.fh;
import com.tapjoy.internal.fk;
import com.tapjoy.internal.fx;
import com.tapjoy.internal.fy;
import com.tapjoy.internal.gb;
import com.tapjoy.internal.gg;
import com.tapjoy.internal.gi;
import com.tapjoy.internal.gj;
import com.tapjoy.internal.gk;
import com.tapjoy.internal.hl;
import com.tapjoy.internal.y;
import com.vungle.warren.ui.VungleActivity;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TJCorePlacement {
    static final String a = null;
    TJPlacementData c;
    String d;
    long e;
    TJAdUnit g;
    boolean j;
    String n;
    String o;
    String p;
    String q;
    private Map s;
    private ep t;
    private Map r = new HashMap();
    final ez f = new ez();
    boolean h = false;
    private boolean u = false;
    private hl v = null;
    gi i = null;
    private volatile boolean w = false;
    volatile boolean k = false;
    volatile boolean l = false;
    volatile boolean m = false;
    private TJAdUnit.TJAdUnitWebViewListener x = new TJAdUnit.TJAdUnitWebViewListener() { // from class: com.tapjoy.TJCorePlacement.1
        @Override // com.tapjoy.TJAdUnit.TJAdUnitWebViewListener
        public final void onContentReady() {
            TJCorePlacement.this.c();
        }

        @Override // com.tapjoy.TJAdUnit.TJAdUnitWebViewListener
        public final void onClosed() {
            if (TJCorePlacement.this.h) {
                TJPlacementManager.decrementPlacementCacheCount();
                TJCorePlacement.c(TJCorePlacement.this);
            }
            if (TJCorePlacement.this.u) {
                TJPlacementManager.decrementPlacementPreRenderCount();
                TJCorePlacement.this.u = false;
            }
        }
    };
    private TJAdUnit.TJAdUnitVideoListener y = new TJAdUnit.TJAdUnitVideoListener() { // from class: com.tapjoy.TJCorePlacement.2
        @Override // com.tapjoy.TJAdUnit.TJAdUnitVideoListener
        public final void onVideoStart() {
            TJPlacement tJPlacementA = TJCorePlacement.this.a("SHOW");
            if (tJPlacementA != null && tJPlacementA.getVideoListener() != null) {
                tJPlacementA.getVideoListener().onVideoStart(tJPlacementA);
            }
        }

        @Override // com.tapjoy.TJAdUnit.TJAdUnitVideoListener
        public final void onVideoCompleted() {
            TJPlacement tJPlacementA = TJCorePlacement.this.a("SHOW");
            if (tJPlacementA != null && tJPlacementA.getVideoListener() != null) {
                tJPlacementA.getVideoListener().onVideoComplete(tJPlacementA);
            }
        }

        @Override // com.tapjoy.TJAdUnit.TJAdUnitVideoListener
        public final void onVideoError(String errorMessage) {
            TJPlacement tJPlacementA = TJCorePlacement.this.a("SHOW");
            if (tJPlacementA != null && tJPlacementA.getVideoListener() != null) {
                tJPlacementA.getVideoListener().onVideoError(tJPlacementA, errorMessage);
            }
        }
    };
    Context b = d.c();

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCorePlacement;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCorePlacement;-><clinit>()V");
            safedk_TJCorePlacement_clinit_8bb33c2bc7208f7b46b06762fc8d2057();
            startTimeStats.stopMeasure("Lcom/tapjoy/TJCorePlacement;-><clinit>()V");
        }
    }

    static /* synthetic */ boolean c(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.h = false;
        return false;
    }

    static /* synthetic */ boolean l(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.w = false;
        return false;
    }

    static void safedk_TJCorePlacement_clinit_8bb33c2bc7208f7b46b06762fc8d2057() {
        a = TJCorePlacement.class.getSimpleName();
    }

    TJCorePlacement(String placementName, String placementKey) {
        if (this.b == null) {
            TapjoyLog.d(a, "getVisibleActivity() is NULL. Activity can be explicitly set via `Tapjoy.setActivity(Activity)`");
        }
        this.c = new TJPlacementData(placementKey, getPlacementContentUrl());
        this.c.setPlacementName(placementName);
        this.d = UUID.randomUUID().toString();
        this.g = new TJAdUnit();
        this.g.setWebViewListener(this.x);
        this.g.setVideoListener(this.y);
    }

    final synchronized void a() {
        String url = this.c.getUrl();
        if (ct.c(url)) {
            url = getPlacementContentUrl();
            if (ct.c(url)) {
                fh.b("TJPlacement.requestContent").a("TJPlacement is missing APP_ID").c();
                a(TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(0, "TJPlacement is missing APP_ID"));
            } else {
                this.c.updateUrl(url);
                TapjoyLog.d(a, "sendContentRequest -- URL: " + url + " name: " + this.c.getPlacementName());
                a(url, (Map) null);
            }
        } else {
            TapjoyLog.d(a, "sendContentRequest -- URL: " + url + " name: " + this.c.getPlacementName());
            a(url, (Map) null);
        }
    }

    final synchronized void a(final String str, Map map) {
        String strA = null;
        synchronized (this) {
            if (this.w) {
                TapjoyLog.i(a, "Placement " + this.c.getPlacementName() + " is already requesting content");
                fh.b("TJPlacement.requestContent").b("already doing").c();
            } else {
                this.c.resetPlacementRequestData();
                ez ezVar = this.f;
                ezVar.b = null;
                ezVar.d = null;
                ezVar.a = null;
                this.g.resetContentLoadState();
                this.w = false;
                this.k = false;
                this.l = false;
                this.m = false;
                this.i = null;
                this.v = null;
                this.w = true;
                final TJPlacement tJPlacementA = a("REQUEST");
                this.s = TapjoyConnectCore.getGenericURLParams();
                this.s.putAll(TapjoyConnectCore.getTimeStampAndVerifierParams());
                TapjoyUtil.safePut(this.s, TJAdUnitConstants.PARAM_PLACEMENT_NAME, this.c.getPlacementName(), true);
                TapjoyUtil.safePut(this.s, TJAdUnitConstants.PARAM_PLACEMENT_PRELOAD, "true", true);
                TapjoyUtil.safePut(this.s, "debug", Boolean.toString(fy.a), true);
                gb gbVarA = gb.a();
                Map map2 = this.s;
                if (gbVarA.b != null) {
                    gk gkVar = gbVarA.b;
                    gkVar.b();
                    strA = gkVar.b.a();
                }
                TapjoyUtil.safePut(map2, TJAdUnitConstants.PARAM_ACTION_ID_EXCLUSION, strA, true);
                TapjoyUtil.safePut(this.s, TJAdUnitConstants.PARAM_PLACEMENT_BY_SDK, String.valueOf(this.j), true);
                TapjoyUtil.safePut(this.s, TJAdUnitConstants.PARAM_PUSH_ID, tJPlacementA.pushId, true);
                TapjoyUtil.safePut(this.s, TapjoyConstants.TJC_MEDIATION_SOURCE, this.n, true);
                TapjoyUtil.safePut(this.s, TapjoyConstants.TJC_ADAPTER_VERSION, this.o, true);
                if (map != null) {
                    this.s.putAll(map);
                }
                final el elVar = new el(fd.b().c("placement_request_content_retry_timeout"));
                final fk fkVarD = fd.b().d("placement_request_content_retry_backoff");
                final fh.a aVarD = fh.d("TJPlacement.requestContent");
                TapJoyThreadBridge.threadStart(new Thread() { // from class: com.tapjoy.TJCorePlacement.3
                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        fh.a("TJPlacement.requestContent", aVarD);
                        int i = 0;
                        while (!a()) {
                            i++;
                            TJCorePlacement.this.s.put(TapjoyConstants.TJC_RETRY, Integer.toString(i));
                            if (i == 1) {
                                aVarD.a("retry_timeout", Long.valueOf(elVar.b));
                            }
                            aVarD.a("retry_count", i);
                        }
                    }

                    private boolean a() {
                        TapjoyLog.i(TJCorePlacement.a, "Sending content request for placement " + TJCorePlacement.f(TJCorePlacement.this));
                        TJCorePlacement tJCorePlacement = TJCorePlacement.this;
                        gb gbVarA2 = gb.a();
                        String strF = TJCorePlacement.f(TJCorePlacement.this);
                        Context context = TJCorePlacement.this.b;
                        gj gjVar = gbVarA2.a;
                        ee eeVarA = gjVar.a.a(false);
                        tJCorePlacement.v = new hl(gjVar.a, eeVarA.d, eeVarA.e, eeVarA.f, strF, context);
                        TapjoyHttpURLResponse responseFromURL = new TapjoyURLConnection().getResponseFromURL(str, (Map) null, (Map) null, TJCorePlacement.this.s);
                        TJCorePlacement.this.c.setHttpStatusCode(responseFromURL.statusCode);
                        TJCorePlacement.this.c.setHttpResponse(responseFromURL.response);
                        if (!responseFromURL.getHeaderFieldAsString(TapjoyConstants.TAPJOY_PRERENDER_HEADER).equals("0")) {
                            TJCorePlacement.this.c.setPrerenderingRequested(true);
                        }
                        String headerFieldAsString = responseFromURL.getHeaderFieldAsString(TapjoyConstants.TAPJOY_DEBUG_HEADER);
                        if (headerFieldAsString != null) {
                            TapjoyLog.v(TJCorePlacement.a, "Tapjoy-Server-Debug: " + headerFieldAsString);
                        }
                        if (responseFromURL.expires <= 0) {
                            TJCorePlacement.this.e = 0L;
                        } else {
                            long jB = responseFromURL.expires - (responseFromURL.date > 0 ? responseFromURL.date : y.b());
                            if (jB > 0) {
                                TJCorePlacement.this.e = jB + SystemClock.elapsedRealtime();
                            }
                        }
                        if (responseFromURL != null && tJPlacementA.getListener() != null) {
                            switch (responseFromURL.statusCode) {
                                case 0:
                                    if (elVar.a(fkVarD.e)) {
                                        fh.b("TJPlacement.requestContent").a("network error").a("retry_timeout", Long.valueOf(elVar.b)).c();
                                        TJCorePlacement.this.a(tJPlacementA, TapjoyErrorMessage.ErrorType.NETWORK_ERROR, new TJError(responseFromURL.statusCode, responseFromURL.response));
                                    } else {
                                        fk fkVar = fkVarD;
                                        long j = fkVar.e;
                                        long j2 = (long) (fkVar.e * fkVar.d);
                                        if (j2 < fkVar.b) {
                                            j2 = fkVar.b;
                                        } else if (j2 > fkVar.c) {
                                            j2 = fkVar.c;
                                        }
                                        fkVar.e = j2;
                                        if (j > 0) {
                                            synchronized (fkVar) {
                                                try {
                                                    fkVar.wait(j);
                                                    break;
                                                } catch (InterruptedException e) {
                                                }
                                                break;
                                            }
                                        }
                                        return false;
                                    }
                                    break;
                                case 200:
                                    TJCorePlacement.i(TJCorePlacement.this);
                                    String headerFieldAsString2 = responseFromURL.getHeaderFieldAsString("Content-Type");
                                    if (!ct.c(headerFieldAsString2) && headerFieldAsString2.contains(AdType.STATIC_NATIVE)) {
                                        if (responseFromURL.getHeaderFieldAsString(TapjoyConstants.TAPJOY_DISABLE_PRELOAD_HEADER).equals("1")) {
                                            try {
                                                TJCorePlacement.a(TJCorePlacement.this, responseFromURL.response);
                                                fh.b("TJPlacement.requestContent").a("content_type", AppleConstantsExtended.kEventSmsOpenedAd).c();
                                                TJCorePlacement.this.f.a = TJCorePlacement.this.t;
                                                TJCorePlacement.k(TJCorePlacement.this);
                                                TJCorePlacement.this.c();
                                            } catch (TapjoyException e2) {
                                                String str2 = e2.getMessage() + " for placement " + TJCorePlacement.f(TJCorePlacement.this);
                                                fh.b("TJPlacement.requestContent").a("server error").c();
                                                TJCorePlacement.this.a(tJPlacementA, TapjoyErrorMessage.ErrorType.SERVER_ERROR, new TJError(responseFromURL.statusCode, str2));
                                            }
                                        } else if (TJCorePlacement.this.b(responseFromURL.response)) {
                                            fh.b("TJPlacement.requestContent").a("content_type", "mm").c();
                                            TJCorePlacement.k(TJCorePlacement.this);
                                            TJCorePlacement.this.c();
                                        } else {
                                            fh.b("TJPlacement.requestContent").a("asset error").c();
                                            TJCorePlacement.this.a(tJPlacementA, TapjoyErrorMessage.ErrorType.SERVER_ERROR, new TJError(responseFromURL.statusCode, responseFromURL.response));
                                        }
                                    } else {
                                        fh.b("TJPlacement.requestContent").a("content_type", AppleConstantsExtended.kEventSmsOpenedAd).c();
                                        TJCorePlacement.this.f.a = TJCorePlacement.this.t;
                                        TJCorePlacement.k(TJCorePlacement.this);
                                        final TJCorePlacement tJCorePlacement2 = TJCorePlacement.this;
                                        final TJCacheListener tJCacheListener = new TJCacheListener() { // from class: com.tapjoy.TJCorePlacement.3.1
                                            @Override // com.tapjoy.TJCacheListener
                                            public final void onCachingComplete(int status) {
                                                TJCorePlacement.this.u = TJCorePlacement.this.getAdUnit().preload(TJCorePlacement.this.c, TJCorePlacement.this.b);
                                            }
                                        };
                                        TapjoyLog.i(TJCorePlacement.a, "Checking if there is content to cache for placement " + tJCorePlacement2.c.getPlacementName());
                                        String headerFieldAsString3 = responseFromURL.getHeaderFieldAsString(TapjoyConstants.TAPJOY_CACHE_HEADER);
                                        try {
                                            if (!TJPlacementManager.canCachePlacement()) {
                                                TapjoyLog.i(TJCorePlacement.a, "Placement caching limit reached. No content will be cached for placement " + tJCorePlacement2.c.getPlacementName());
                                                tJCacheListener.onCachingComplete(2);
                                            } else {
                                                JSONArray jSONArray = new JSONArray(headerFieldAsString3);
                                                if (jSONArray.length() > 0) {
                                                    TapjoyLog.i(TJCorePlacement.a, "Begin caching content for placement " + tJCorePlacement2.c.getPlacementName());
                                                    TJPlacementManager.incrementPlacementCacheCount();
                                                    tJCorePlacement2.h = true;
                                                    TapjoyCache.getInstance().cacheAssetGroup(jSONArray, new TJCacheListener() { // from class: com.tapjoy.TJCorePlacement.6
                                                        @Override // com.tapjoy.TJCacheListener
                                                        public final void onCachingComplete(int status) {
                                                            tJCacheListener.onCachingComplete(status);
                                                        }
                                                    });
                                                } else {
                                                    tJCacheListener.onCachingComplete(1);
                                                }
                                            }
                                        } catch (JSONException e3) {
                                            tJCacheListener.onCachingComplete(2);
                                        }
                                    }
                                    break;
                                default:
                                    fh.b("TJPlacement.requestContent").a("content_type", "none").a("code", Integer.valueOf(responseFromURL.statusCode)).c();
                                    TJCorePlacement.this.a(tJPlacementA);
                                    break;
                            }
                        }
                        TJCorePlacement.l(TJCorePlacement.this);
                        return true;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        try {
            hl.a aVar = (hl.a) this.v.a(URI.create(this.c.getUrl()), new ByteArrayInputStream(str.getBytes()));
            this.i = aVar.a;
            aVar.a.b();
            if (!aVar.a.c()) {
                TapjoyLog.e(a, "Failed to load fiverocks placement");
                return false;
            }
            et eyVar = null;
            if (this.i instanceof gg) {
                eyVar = new ex(this.c.getPlacementName(), this.c.getPlacementType(), this.t);
            } else if (this.i instanceof fx) {
                eyVar = new ey(this.c.getPlacementName(), this.c.getPlacementType(), this.t);
            }
            this.f.a = eyVar;
            return true;
        } catch (cg e) {
            TapjoyLog.e(a, e.toString());
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            TapjoyLog.e(a, e2.toString());
            e2.printStackTrace();
            return false;
        }
    }

    public Context getContext() {
        return this.b;
    }

    public void setContext(Context activityContext) {
        this.b = activityContext;
    }

    public TJAdUnit getAdUnit() {
        return this.g;
    }

    public TJPlacementData getPlacementData() {
        return this.c;
    }

    public boolean isContentReady() {
        return this.m;
    }

    public boolean isContentAvailable() {
        return this.l;
    }

    public String getPlacementContentUrl() {
        String appID = TapjoyConnectCore.getAppID();
        return !ct.c(appID) ? TapjoyConnectCore.getPlacementURL() + "v1/apps/" + appID + "/content?" : "";
    }

    final String b() {
        if (this.i != null) {
            return "mm";
        }
        if (this.l) {
            return AppleConstantsExtended.kEventSmsOpenedAd;
        }
        return "none";
    }

    final void a(String str, TJPlacement tJPlacement) {
        synchronized (this.r) {
            this.r.put(str, tJPlacement);
            if (tJPlacement != null) {
                TapjoyLog.d(a, "Setting " + str + " placement: " + tJPlacement.getGUID());
            }
        }
    }

    final TJPlacement a(String str) {
        TJPlacement tJPlacement;
        synchronized (this.r) {
            tJPlacement = (TJPlacement) this.r.get(str);
            if (tJPlacement != null) {
                TapjoyLog.d(a, "Returning " + str + " placement: " + tJPlacement.getGUID());
            }
        }
        return tJPlacement;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(TJPlacement tJPlacement) {
        ez ezVar = this.f;
        String placementName = this.c.getPlacementName();
        String placementType = this.c.getPlacementType();
        String strB = b();
        ezVar.c = 0;
        ezVar.b = fh.e("PlacementContent.funnel").a().a(VungleActivity.PLACEMENT_EXTRA, placementName).a("placement_type", placementType).a("content_type", strB).a("state", Integer.valueOf(ezVar.c));
        ezVar.b.c();
        if (!"none".equals(strB)) {
            ezVar.e = fh.e("PlacementContent.ready").a().a(VungleActivity.PLACEMENT_EXTRA, placementName).a("placement_type", placementType).a("content_type", strB);
        }
        if (tJPlacement != null && tJPlacement.getListener() != null) {
            TapjoyLog.i(a, "Content request delivered successfully for placement " + this.c.getPlacementName() + ", contentAvailable: " + isContentAvailable() + ", mediationAgent: " + this.p);
            tJPlacement.getListener().onRequestSuccess(tJPlacement);
        }
    }

    final void a(TapjoyErrorMessage.ErrorType errorType, TJError tJError) {
        a(a("REQUEST"), errorType, tJError);
    }

    final void a(TJPlacement tJPlacement, TapjoyErrorMessage.ErrorType errorType, TJError tJError) {
        TapjoyLog.e(a, new TapjoyErrorMessage(errorType, "Content request failed for placement " + this.c.getPlacementName() + "; Reason= " + tJError.message));
        if (tJPlacement != null && tJPlacement.getListener() != null) {
            tJPlacement.getListener().onRequestFailure(tJPlacement, tJError);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        if (!this.k) {
            this.m = true;
            TapjoyLog.i(a, "Content is ready for placement " + this.c.getPlacementName());
            if (this.g.isPrerendered()) {
                ez ezVar = this.f;
                fh.a aVar = ezVar.b;
                if (aVar != null) {
                    aVar.a("prerendered", (Object) true);
                }
                fh.a aVar2 = ezVar.e;
                if (aVar2 != null) {
                    aVar2.a("prerendered", (Object) true);
                }
            }
            ez ezVar2 = this.f;
            fh.a aVar3 = ezVar2.e;
            if (aVar3 != null) {
                ezVar2.e = null;
                aVar3.b().c();
            }
            TJPlacement tJPlacementA = a("REQUEST");
            if (tJPlacementA != null && tJPlacementA.getListener() != null) {
                tJPlacementA.getListener().onContentReady(tJPlacementA);
                this.k = true;
            }
        }
    }

    static /* synthetic */ String f(TJCorePlacement tJCorePlacement) {
        return tJCorePlacement.c.getPlacementName();
    }

    static /* synthetic */ void i(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.t = new ep(tJCorePlacement.c.getPlacementName(), tJCorePlacement.c.getPlacementType());
        tJCorePlacement.g.setAdContentTracker(tJCorePlacement.t);
    }

    static /* synthetic */ void a(TJCorePlacement tJCorePlacement, String str) throws TapjoyException {
        if (str != null) {
            try {
                TapjoyLog.d(a, "Disable preload flag is set for placement " + tJCorePlacement.c.getPlacementName());
                tJCorePlacement.c.setRedirectURL(new JSONObject(str).getString(TapjoyConstants.TJC_REDIRECT_URL));
                tJCorePlacement.c.setPreloadDisabled(true);
                tJCorePlacement.c.setHasProgressSpinner(true);
                TapjoyLog.d(a, "redirect_url:" + tJCorePlacement.c.getRedirectURL());
                return;
            } catch (JSONException e) {
                throw new TapjoyException("TJPlacement request failed, malformed server response");
            }
        }
        throw new TapjoyException("TJPlacement request failed due to null response");
    }

    static /* synthetic */ void k(TJCorePlacement tJCorePlacement) {
        tJCorePlacement.l = true;
        tJCorePlacement.a(tJCorePlacement.a("REQUEST"));
    }
}
