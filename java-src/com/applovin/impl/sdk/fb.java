package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class fb extends eb {
    private final p a;
    private final AppLovinAdLoadListener b;
    private boolean h;

    fb(p pVar, AppLovinAdLoadListener appLovinAdLoadListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("FetchNextAd", appLovinSdkImpl);
        this.h = false;
        this.a = pVar;
        this.b = appLovinAdLoadListener;
    }

    private void a(ba baVar) {
        if (System.currentTimeMillis() - baVar.b("ad_session_start") > TimeUnit.MINUTES.toMillis(((Integer) this.d.get(ee.z)).intValue())) {
            baVar.b("ad_session_start", System.currentTimeMillis());
            baVar.c("ad_imp_session");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.e.e(this.c, "Unable to fetch " + this.a + " ad: server returned " + i);
        try {
            a(i);
        } catch (Throwable th) {
            this.e.userError(this.c, "Unable process a failure to recieve an ad", th);
        }
        aj.b(i, this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        aj.a(jSONObject, this.d);
        this.d.i();
        eb ebVarA = a(jSONObject);
        if (((Boolean) this.d.get(ee.cC)).booleanValue()) {
            this.d.getTaskManager().a(ebVarA);
        } else {
            this.d.getTaskManager().a(ebVarA, fi.a);
        }
        aj.b(jSONObject, this.d);
    }

    protected eb a(JSONObject jSONObject) {
        return new fn(jSONObject, this.a, c(), this.b, this.d);
    }

    protected String a(Map<String, String> map) {
        return aj.b("3.0/ad", map, this.d);
    }

    protected void a(int i) {
        if (this.b != null) {
            if (this.b instanceof ax) {
                ((ax) this.b).a(this.a, i);
            } else {
                this.b.failedToReceiveAd(i);
            }
        }
    }

    void a(boolean z) {
        this.h = z;
    }

    protected String b(Map<String, String> map) {
        return aj.d("3.0/ad", map, this.d);
    }

    Map<String, String> b() {
        HashMap map = new HashMap(1);
        map.put("zone_id", gh.c(this.a.a()));
        return map;
    }

    protected m c() {
        return this.a.m() ? m.b : m.c;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.h) {
            this.e.d(this.c, "Preloading next ad of zone: " + this.a);
        } else {
            this.e.d(this.c, "Fetching next ad of zone: " + this.a);
        }
        ba baVarA = this.d.a();
        baVarA.a("ad_req");
        a(baVarA);
        try {
            fc fcVar = new fc(this, Values.GET, new JSONObject(), "RepeatFetchNextAd", this.d);
            Map<String, String> mapA = this.d.getDataCollector().a(b(), this.h, false);
            fcVar.a(a(mapA));
            fcVar.b(b(mapA));
            fcVar.b(((Integer) this.d.get(ee.x)).intValue());
            fcVar.c(((Integer) this.d.get(ee.k)).intValue());
            fcVar.a(ee.n);
            fcVar.b(ee.r);
            fcVar.run();
        } catch (Throwable th) {
            this.e.e(this.c, "Unable to fetch ad " + this.a, th);
            b(0);
        }
    }
}
