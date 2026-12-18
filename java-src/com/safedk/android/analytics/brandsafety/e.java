package com.safedk.android.analytics.brandsafety;

/* JADX INFO: loaded from: classes.dex */
public class e extends b {
    public boolean A;
    public long B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public String H;
    private boolean I;
    public String y;
    public String z;

    public e(String str, String str2, String str3, String str4, BrandSafetyUtils.AdType adType, String str5) {
        super(str, str2, adType);
        this.A = false;
        this.B = 0L;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = "";
        this.I = false;
        b(str3);
        this.j = str4;
        this.y = "";
        this.z = "";
    }

    public e(String str, String str2, String str3, String str4, String str5, BrandSafetyUtils.AdType adType, String str6, boolean z) {
        super(str, str2, adType);
        this.A = false;
        this.B = 0L;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = "";
        this.I = false;
        this.y = str3;
        this.z = str4;
        this.H = str5;
        this.I = z;
    }

    public boolean n() {
        return this.I;
    }

    public String toString() {
        return super.toString() + " isNative: " + this.I + " webView: " + this.y + " hash: " + b() + " sdk: " + e() + " url: " + g() + " isClicked: " + f() + " touch timestamp: " + this.B + " activity address: " + this.z + " filename: " + c() + " type: " + this.i;
    }

    public void a(long j) {
        this.B = j;
    }

    public String o() {
        return this.z;
    }
}
