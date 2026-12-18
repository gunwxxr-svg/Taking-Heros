package com.applovin.impl.a;

import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    private String a;
    private String b;

    private k() {
    }

    public static k a(gj gjVar, k kVar, AppLovinSdk appLovinSdk) {
        k kVar2;
        if (gjVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (kVar != null) {
            kVar2 = kVar;
        } else {
            try {
                kVar2 = new k();
            } catch (Throwable th) {
                appLovinSdk.getLogger().e("VastSystemInfo", "Error occurred while initializing", th);
                return null;
            }
        }
        if (!gh.isValidString(kVar2.a)) {
            String strC = gjVar.c();
            if (gh.isValidString(strC)) {
                kVar2.a = strC;
            }
        }
        if (!gh.isValidString(kVar2.b)) {
            String str = gjVar.b().get("version");
            if (gh.isValidString(str)) {
                kVar2.b = str;
            }
        }
        return kVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.a == null ? kVar.a != null : !this.a.equals(kVar.a)) {
            return false;
        }
        if (this.b != null) {
            return this.b.equals(kVar.b);
        }
        return kVar.b == null;
    }

    public int hashCode() {
        return ((this.a != null ? this.a.hashCode() : 0) * 31) + (this.b != null ? this.b.hashCode() : 0);
    }

    public String toString() {
        return "VastSystemInfo{name='" + this.a + "', version='" + this.b + "'}";
    }
}
