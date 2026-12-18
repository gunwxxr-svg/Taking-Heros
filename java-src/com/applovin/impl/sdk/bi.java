package com.applovin.impl.sdk;

import android.content.Context;
import android.widget.Toast;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes4.dex */
public class bi {
    private final AppLovinSdkImpl a;
    private final String b;
    private final Context c;

    public bi(AppLovinSdkImpl appLovinSdkImpl, Context context, String str) {
        this.a = appLovinSdkImpl;
        this.b = str;
        this.c = context;
    }

    void a() {
        AppLovinSdkUtils.runOnUiThread(new bj(this));
    }

    void a(String str, Throwable th) {
        this.a.getLogger().userError("IncentivizedConfirmationManager", "Unable to show incentivized ad reward dialog. Have you defined com.applovin.adview.AppLovinConfirmationActivity in your manifest?", th);
        Toast.makeText(this.c, str, 1).show();
    }

    String b() {
        if (this.b.equals("accepted")) {
            return (String) this.a.get(ee.aa);
        }
        if (this.b.equals("quota_exceeded")) {
            return (String) this.a.get(ee.ab);
        }
        return this.b.equals("rejected") ? (String) this.a.get(ee.ac) : (String) this.a.get(ee.ad);
    }
}
