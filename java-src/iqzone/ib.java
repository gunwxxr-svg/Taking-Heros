package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: LogImpressionJob.java */
/* JADX INFO: loaded from: classes4.dex */
public class ib extends ia implements Serializable {
    private static final long serialVersionUID = 8188010184547701963L;
    private final long a;
    private final fq b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final String g;
    private final String h;

    public ib(fq type, int launchType, long time, int sequence, int adType, int PI, String CV, String sourceID) {
        this.h = sourceID;
        this.f = PI;
        this.g = CV;
        this.c = sequence;
        this.b = type;
        this.a = time;
        this.d = adType;
        this.e = launchType;
    }

    public String a() {
        return this.h;
    }

    public int b() {
        return this.f;
    }

    public String c() {
        return this.g;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.d;
    }

    public long f() {
        return this.a;
    }

    public fq g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }
}
