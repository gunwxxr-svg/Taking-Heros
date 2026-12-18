package com.applovin.mediation;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinMediatedAdInfo {
    private final Map<String, Object> a;

    public AppLovinMediatedAdInfo(Map<String, Object> map) {
        this.a = map;
    }

    public boolean containsKey(String str) {
        if (this.a != null) {
            return this.a.containsKey(str);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppLovinMediatedAdInfo)) {
            return false;
        }
        AppLovinMediatedAdInfo appLovinMediatedAdInfo = (AppLovinMediatedAdInfo) obj;
        if (this.a != null) {
            return this.a.equals(appLovinMediatedAdInfo.a);
        }
        return appLovinMediatedAdInfo.a == null;
    }

    public Object get(String str) {
        if (this.a != null) {
            return this.a.get(str);
        }
        return null;
    }

    public int hashCode() {
        if (this.a != null) {
            return this.a.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "AppLovinMediatedAdInfo{adInfo=" + this.a + "}";
    }
}
