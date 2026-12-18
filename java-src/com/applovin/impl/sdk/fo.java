package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdk;
import com.mopub.common.FullAdType;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class fo extends eb implements AppLovinAdLoadListener {
    final /* synthetic */ fn a;
    private final JSONArray b;
    private final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fo(fn fnVar, int i, JSONArray jSONArray) {
        super("TaskProcessNextWaterfallAd", fnVar.d);
        this.a = fnVar;
        if (jSONArray == null) {
            throw new IllegalArgumentException("No ad objects array specified");
        }
        if (i < 0 || i >= jSONArray.length()) {
            throw new IllegalArgumentException("Invalid ad index specified: " + i);
        }
        this.b = jSONArray;
        this.h = i;
    }

    private void a(int i) throws JSONException {
        if ("adapter".equals(b(i))) {
            this.d.getTaskManager().a(new fm(this.b.getJSONObject(i), this.a.a, this.d), fi.b);
        }
    }

    private String b(int i) {
        if (i < 0 || i >= this.b.length()) {
            return "undefined";
        }
        try {
            return by.a(this.b.getJSONObject(i), "type", "undefined", this.d);
        } catch (JSONException e) {
            this.e.e(this.c, "Unable to parse next ad from the ad response");
            return "undefined";
        }
    }

    private void b() throws JSONException {
        JSONObject jSONObject = this.b.getJSONObject(this.h);
        String strB = b(this.h);
        if (AppLovinSdk.URI_SCHEME.equalsIgnoreCase(strB)) {
            this.e.d(this.c, "Starting task for AppLovin ad...");
            this.d.getTaskManager().a(new ft(jSONObject, this.a.a, this.a.h, this, this.d));
        } else if (FullAdType.VAST.equalsIgnoreCase(strB)) {
            this.e.d(this.c, "Starting task for VAST ad...");
            this.d.getTaskManager().a(fp.a(jSONObject, this.a.a, this.a.h, this, this.d));
        } else if ("adapter".equalsIgnoreCase(strB)) {
            this.e.d(this.c, "Starting task for adapter ad...");
            this.d.getTaskManager().a(new fg(jSONObject, this.a.a, this.d, this));
        } else {
            this.e.w(this.c, "Unable to process ad of unknown type: " + strB);
            failedToReceiveAd(-800);
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        this.a.a(appLovinAd);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        if (this.h >= this.b.length() - 1) {
            this.a.b();
        } else {
            this.e.i(this.c, "Attempting to load next ad (" + this.h + ") after failure...");
            this.d.getTaskManager().a(new fo(this.a, this.h + 1, this.b), fi.b);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.h == 0) {
                int iIntValue = ((Integer) this.d.get(ee.dF)).intValue();
                for (int i = 1; i <= iIntValue && i < this.b.length(); i++) {
                    a(i);
                }
            } else {
                int iIntValue2 = ((Integer) this.d.get(ee.dF)).intValue() + this.h;
                if (iIntValue2 < this.b.length()) {
                    a(iIntValue2);
                }
            }
            b();
        } catch (Throwable th) {
            this.e.e(this.c, "Encountered error while processing ad number " + this.h, th);
            this.a.b();
        }
    }
}
