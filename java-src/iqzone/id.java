package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: LogRetrievedJob.java */
/* JADX INFO: loaded from: classes3.dex */
public class id extends ia implements Serializable {
    private static final long serialVersionUID = 3586287403391411082L;
    private final long a;
    private final fq b;
    private final int c;
    private final int d;
    private final int e;
    private final String f;
    private final String g;

    public id(fq type, long time, int sequence, int adType, int PI, String CV, String sourceID) {
        this.g = sourceID;
        this.e = PI;
        this.f = CV;
        this.c = sequence;
        this.b = type;
        this.a = time;
        this.d = adType;
    }

    public String a() {
        return this.g;
    }

    public int b() {
        return this.e;
    }

    public String c() {
        return this.f;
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
