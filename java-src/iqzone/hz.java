package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: LogClickedJob.java */
/* JADX INFO: loaded from: classes4.dex */
public class hz extends ia implements Serializable {
    private static final long serialVersionUID = 8362766522617210967L;
    private final long a;
    private final fq b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final String g;

    public hz(fq type, int launchType, long time, int sequence, int adType, int PI, String CV) {
        this.f = PI;
        this.g = CV;
        this.c = sequence;
        this.b = type;
        this.a = time;
        this.d = adType;
        this.e = launchType;
    }

    public int a() {
        return this.f;
    }

    public String b() {
        return this.g;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.d;
    }

    public long e() {
        return this.a;
    }

    public fq f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }
}
