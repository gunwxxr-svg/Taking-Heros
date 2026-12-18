package com.safedk.android.analytics.a;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private StackTraceElement a;
    private String b;
    private String c;
    private int d;

    public g(StackTraceElement stackTraceElement, String str) {
        this.a = stackTraceElement;
        this.b = str;
    }

    public g(StackTraceElement stackTraceElement) {
        this.a = stackTraceElement;
        this.b = "application";
    }

    public StackTraceElement a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public void a(int i) {
        this.d = i;
    }
}
