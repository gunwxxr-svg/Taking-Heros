package com.google.obf;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hm {
    private final long a;
    private final hj.a b;

    hm(long j, hj.a aVar) {
        this.a = j;
        this.b = aVar;
    }

    public long a() {
        return this.a;
    }

    public hj.a b() {
        return this.b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + this.b.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            hm hmVar = (hm) obj;
            return this.a == hmVar.a && this.b == hmVar.b;
        }
        return false;
    }

    public String toString() {
        long j = this.a;
        String strValueOf = String.valueOf(this.b);
        return new StringBuilder(String.valueOf(strValueOf).length() + 68).append("NativeBridgeConfig [adTimeUpdateMs=").append(j).append(", adUiStyle=").append(strValueOf).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
