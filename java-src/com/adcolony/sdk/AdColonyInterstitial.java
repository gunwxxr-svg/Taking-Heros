package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.AdColonyCameraBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdColonyInterstitial {
    public static final int ADCOLONY_IAP_ENGAGEMENT_END_CARD = 0;
    public static final int ADCOLONY_IAP_ENGAGEMENT_OVERLAY = 1;
    private AdColonyInterstitialListener a;
    private c b;
    private AdColonyAdOptions c;
    private g d;
    private int e;
    private String f;
    private String g;
    private String h;
    private int i;
    private String j;
    private boolean k;
    private boolean l;
    private boolean m;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.f);
        AdColonyCameraBridge.activityStartActivity(p0, p1);
    }

    AdColonyInterstitial(String adSessionId, AdColonyInterstitialListener listener, String zoneId) {
        this.a = listener;
        this.j = zoneId;
        this.f = adSessionId;
    }

    public boolean show() {
        if (!a.b()) {
            return false;
        }
        l lVarA = a.a();
        if (this.l) {
            new aa.a().a("This ad object has already been shown. Please request a new ad ").a("via AdColony.requestInterstitial.").a(aa.e);
            return false;
        }
        if (this.k) {
            new aa.a().a("This ad object has expired. Please request a new ad via AdColony").a(".requestInterstitial.").a(aa.e);
            return false;
        }
        if (lVarA.w()) {
            new aa.a().a("Can not show ad while an interstitial is already active.").a(aa.e);
            return false;
        }
        if (a(lVarA.f().get(this.j))) {
            new aa.a().a("Skipping show()").a(aa.d);
            return false;
        }
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "zone_id", this.j);
        y.b(jSONObjectA, "type", 0);
        y.a(jSONObjectA, "id", this.f);
        if (this.c != null) {
            y.a(jSONObjectA, "pre_popup", this.c.a);
            y.a(jSONObjectA, "post_popup", this.c.b);
        }
        AdColonyZone adColonyZone = lVarA.f().get(this.j);
        if (adColonyZone != null && adColonyZone.isRewarded() && lVarA.i() == null) {
            new aa.a().a("Rewarded ad: show() called with no reward listener set.").a(aa.e);
        }
        new af("AdSession.launch_ad_unit", 1, jSONObjectA).b();
        return true;
    }

    boolean a(AdColonyZone adColonyZone) {
        if (adColonyZone == null) {
            return true;
        }
        if (adColonyZone.getPlayFrequency() <= 1) {
            return false;
        }
        if (adColonyZone.b() == 0) {
            adColonyZone.a(adColonyZone.getPlayFrequency() - 1);
            return false;
        }
        adColonyZone.a(adColonyZone.b() - 1);
        return true;
    }

    public boolean cancel() {
        Activity activityC;
        if (this.b == null || ((activityC = a.c()) != null && !(activityC instanceof AdColonyInterstitialActivity))) {
            return false;
        }
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.b.b());
        new af("AdSession.on_request_close", this.b.c(), jSONObjectA).b();
        return true;
    }

    public AdColonyInterstitialListener getListener() {
        return this.a;
    }

    public void setListener(@NonNull AdColonyInterstitialListener listener) {
        this.a = listener;
    }

    public String getZoneID() {
        return this.j;
    }

    public boolean isExpired() {
        return this.k || this.l;
    }

    public boolean destroy() {
        a.a().m().c().remove(this.f);
        return true;
    }

    boolean a() {
        Activity activityC = a.c();
        if (activityC == null || !a.b()) {
            return false;
        }
        a.a().c(true);
        a.a().a(this.b);
        a.a().a(this);
        new aa.a().a("Launching fullscreen Activity via AdColonyInterstitial's launch ").a("method.").a(aa.b);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activityC, new Intent(activityC, (Class<?>) AdColonyInterstitialActivity.class));
        this.l = true;
        return true;
    }

    void a(JSONObject jSONObject) {
        if (jSONObject.length() > 0) {
            this.d = new g(jSONObject);
        }
    }

    void a(c cVar) {
        this.b = cVar;
    }

    void a(boolean z) {
        this.k = z;
    }

    void a(AdColonyAdOptions adColonyAdOptions) {
        this.c = adColonyAdOptions;
    }

    void a(int i) {
        this.i = i;
    }

    void b(int i) {
        this.e = i;
    }

    String b() {
        return this.g == null ? "" : this.g;
    }

    void a(String str) {
        this.g = str;
    }

    String c() {
        return this.h == null ? "" : this.h;
    }

    void b(String str) {
        this.h = str;
    }

    c d() {
        return this.b;
    }

    int e() {
        return this.e;
    }

    String f() {
        return this.f;
    }

    void b(boolean z) {
        this.m = z;
    }

    boolean g() {
        return this.d != null;
    }

    g h() {
        return this.d;
    }

    boolean i() {
        return this.m;
    }
}
