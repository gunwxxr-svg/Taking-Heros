package com.applovin.impl.sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class dy {
    private final String a;
    private final Map<String, String> b;
    private final long c;
    private final String d;

    public dy(String str, Map<String, String> map, long j, String str2) {
        this.a = str;
        this.b = map;
        this.c = j;
        this.d = str2;
    }

    public String a() {
        return this.a;
    }

    public Map<String, String> b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        dy dyVar = (dy) obj;
        if (this.c != dyVar.c) {
            return false;
        }
        if (this.a != null) {
            if (!this.a.equals(dyVar.a)) {
                return false;
            }
        } else if (dyVar.a != null) {
            return false;
        }
        if (this.b != null) {
            if (!this.b.equals(dyVar.b)) {
                return false;
            }
        } else if (dyVar.b != null) {
            return false;
        }
        if (this.d == null ? dyVar.d != null : !this.d.equals(dyVar.d)) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        return (((((this.b != null ? this.b.hashCode() : 0) + ((this.a != null ? this.a.hashCode() : 0) * 31)) * 31) + ((int) (this.c ^ (this.c >>> 32)))) * 31) + (this.d != null ? this.d.hashCode() : 0);
    }

    public String toString() {
        return "SdkEvent{eventType='" + this.a + "', parameters=" + this.b + ", creationTsMillis=" + this.c + ", uniqueIdentifier='" + this.d + "'}";
    }
}
