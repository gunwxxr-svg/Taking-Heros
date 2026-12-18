package com.appnext.core;

/* JADX INFO: loaded from: classes3.dex */
public class ECPM {
    private String banner;
    private float ecpm;
    private float ppr;

    public ECPM(float f, float f2, String str) {
        this.ecpm = f;
        this.ppr = f2;
        this.banner = str;
    }

    public float getEcpm() {
        return this.ecpm;
    }

    protected void c(float f) {
        this.ecpm = f;
    }

    public float getPpr() {
        return this.ppr;
    }

    protected void d(float f) {
        this.ppr = f;
    }

    public String getBanner() {
        return this.banner;
    }

    protected void aS(String str) {
        this.banner = str;
    }
}
