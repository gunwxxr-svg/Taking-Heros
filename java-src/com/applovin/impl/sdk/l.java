package com.applovin.impl.sdk;

import android.net.Uri;
import com.applovin.sdk.AppLovinSdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends ar {
    public l(JSONObject jSONObject, JSONObject jSONObject2, m mVar, AppLovinSdkImpl appLovinSdkImpl) {
        super(jSONObject, jSONObject2, mVar, appLovinSdkImpl);
    }

    private String ar() {
        return by.a(this.a, "stream_url", "", this.c);
    }

    public String a() {
        return by.a(this.a, "html", (String) null, this.c);
    }

    /* JADX WARN: Bottom block not found for handler: Throwable -> 0x0014 */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.net.Uri r5) {
        /*
            r4 = this;
            java.lang.Object r1 = r4.e     // Catch: java.lang.Throwable -> L14
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L14
            org.json.JSONObject r0 = r4.a     // Catch: java.lang.Throwable -> L11
            java.lang.String r2 = "video"
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L11
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
        L10:
            return
        L11:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
            throw r0     // Catch: java.lang.Throwable -> L14
        L14:
            r0 = move-exception
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.l.a(android.net.Uri):void");
    }

    public void a(String str) {
        try {
            synchronized (this.e) {
                this.a.put("html", str);
            }
        } catch (Throwable th) {
        }
    }

    @Override // com.applovin.impl.sdk.ar
    public boolean b() {
        return this.a.has("stream_url");
    }

    public void c() {
        synchronized (this.e) {
            this.a.remove("stream_url");
        }
    }

    @Override // com.applovin.impl.sdk.ar
    public Uri d() {
        String strAr = ar();
        if (gh.isValidString(strAr)) {
            return Uri.parse(strAr);
        }
        String strE = e();
        if (gh.isValidString(strE)) {
            return Uri.parse(strE);
        }
        return null;
    }

    public String e() {
        return by.a(this.a, "video", "", this.c);
    }

    @Override // com.applovin.impl.sdk.ar, com.applovin.impl.sdk.s
    public boolean f() {
        return d() != null;
    }

    @Override // com.applovin.impl.sdk.ar
    public Uri g() {
        String strA = by.a(this.a, "click_url", "", this.c);
        if (gh.isValidString(strA)) {
            return Uri.parse(strA);
        }
        return null;
    }

    public float h() {
        return by.a(this.a, "mraid_close_delay_graphic", 0.0f, (AppLovinSdk) this.c);
    }

    public boolean i() {
        return by.a(this.a, "close_button_graphic_hidden", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
    }

    public boolean j() {
        if (this.a.has("close_button_expandable_hidden")) {
            return by.a(this.a, "close_button_expandable_hidden", (Boolean) false, (AppLovinSdk) this.c).booleanValue();
        }
        return true;
    }

    public com.applovin.impl.adview.al k() {
        return a(by.a(this.a, "expandable_style", com.applovin.impl.adview.al.c.ordinal(), (AppLovinSdk) this.c));
    }
}
