package iqzone;

import java.io.Serializable;

/* JADX INFO: renamed from: iqzone.if, reason: invalid class name */
/* JADX INFO: compiled from: LogTimeoutJob.java */
/* JADX INFO: loaded from: classes3.dex */
public class Cif extends ia implements Serializable {
    private static final long serialVersionUID = 4182295053944077565L;
    private final long a;
    private final fq b;
    private final int c;
    private final int d;
    private final int e;
    private final String f;

    public Cif(fq type, long time, int sequence, int adType, int PI, String CV) {
        this.e = PI;
        this.f = CV;
        this.c = sequence;
        this.b = type;
        this.a = time;
        this.d = adType;
    }

    public int a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public int c() {
        return this.d;
    }

    public long d() {
        return this.a;
    }

    public fq e() {
        return this.b;
    }

    public int f() {
        return this.c;
    }
}
