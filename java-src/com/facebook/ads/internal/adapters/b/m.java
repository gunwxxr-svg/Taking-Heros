package com.facebook.ads.internal.adapters.b;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class m implements Serializable {
    private static final long serialVersionUID = 351643298236575728L;
    private final String a;
    private final String b;
    private final String c;
    private final String d;

    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        private String a;
        private String b;
        private String c;
        private String d;

        a a(String str) {
            this.a = str;
            return this;
        }

        m a() {
            return new m(this);
        }

        a b(String str) {
            this.b = str;
            return this;
        }

        a c(String str) {
            this.c = str;
            return this;
        }

        a d(String str) {
            this.d = str;
            return this;
        }
    }

    private m(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }
}
