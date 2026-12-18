package com.safedk.android.analytics.brandsafety;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final String a = "image_hash";
    public static final String b = "sdk_package";
    public static final String c = "sdk_uid";
    public static final String d = "type";
    public static final String e = "response_code";
    public static final String f = "image_url";
    public static final String g = "text";
    public static final String h = "safedk_version";
    public BrandSafetyUtils.AdType i;
    protected String j;
    long k;
    String l;
    String m;
    String n;
    int o;
    String p;
    boolean q;
    String r;
    int s;
    boolean t;
    com.safedk.android.analytics.brandsafety.creatives.b.c u;
    boolean v;
    boolean w;
    boolean x;

    public b(String str, String str2, BrandSafetyUtils.AdType adType) {
        this(str, str2, null, adType);
    }

    public b(String str, String str2, String str3, BrandSafetyUtils.AdType adType) {
        this.m = null;
        this.n = null;
        this.o = 0;
        this.p = null;
        this.q = false;
        this.r = null;
        this.s = 0;
        this.t = false;
        this.u = null;
        this.v = false;
        this.w = false;
        this.x = false;
        this.m = str;
        this.p = str2;
        this.n = str3;
        this.k = System.currentTimeMillis();
        this.i = adType;
        this.l = UUID.randomUUID().toString();
    }

    public long a() {
        return this.k;
    }

    public String b() {
        return this.m;
    }

    public void a(String str) {
        this.m = str;
    }

    public String c() {
        return this.n;
    }

    public void b(String str) {
        this.n = str;
    }

    public int d() {
        return this.o;
    }

    public void a(int i) {
        this.o = i;
    }

    public String e() {
        return this.p;
    }

    public boolean f() {
        return this.q;
    }

    public void a(boolean z) {
        this.q = z;
    }

    public String g() {
        return this.r;
    }

    public void h() {
        this.t = true;
    }

    public boolean i() {
        return this.t;
    }

    public void a(String str, boolean z) {
        this.r = str;
        if (z) {
            a(true);
        }
    }

    public void a(com.safedk.android.analytics.brandsafety.creatives.b.c cVar) {
        this.u = cVar;
    }

    public com.safedk.android.analytics.brandsafety.creatives.b.c j() {
        return this.u;
    }

    public void b(boolean z) {
        this.v = z;
    }

    public void c(boolean z) {
        this.w = z;
    }

    public void d(boolean z) {
        this.x = z;
    }

    public String k() {
        return this.l;
    }

    public String l() {
        return this.j;
    }

    public void m() {
        List<String> listN;
        if (this.u != null && (listN = this.u.n()) != null && listN.size() != 0) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = listN.iterator();
            while (it.hasNext()) {
                sb.append(it.next()).append("\n");
            }
            this.j = sb.toString();
        }
    }
}
