package com.applovin.impl.sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class du {
    private int a;
    private String b;
    private String c;
    private Map<String, String> d;

    du(String str, Map<String, String> map, int i, String str2) {
        this.a = i;
        this.d = map;
        this.b = str;
        this.c = str2;
    }

    public int a() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public Map<String, String> d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        du duVar = (du) obj;
        if (this.a != duVar.a) {
            return false;
        }
        if (this.b == null ? duVar.b != null : !this.b.equals(duVar.b)) {
            return false;
        }
        if (this.c == null ? duVar.c != null : !this.c.equals(duVar.c)) {
            return false;
        }
        if (this.d != null) {
            if (this.d.equals(duVar.d)) {
                return true;
            }
        } else if (duVar.d == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.c != null ? this.c.hashCode() : 0) + (((this.b != null ? this.b.hashCode() : 0) + (this.a * 31)) * 31)) * 31) + (this.d != null ? this.d.hashCode() : 0);
    }

    public String toString() {
        return "PostbackRequest{attemptNumber=" + this.a + ", targetUrl='" + this.b + "', backupUrl='" + this.c + "', requestBody=" + this.d + '}';
    }
}
