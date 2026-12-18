package iqzone;

import java.io.Serializable;

/* JADX INFO: compiled from: LogRequestedJob.java */
/* JADX INFO: loaded from: classes4.dex */
public class ic extends ia implements Serializable {
    private static final long serialVersionUID = 5431486822367755843L;
    private final long a;
    private final int b;
    private final int c;

    public ic(long time, int sequence, int launchType) {
        this.c = launchType;
        this.b = sequence;
        this.a = time;
    }

    public int a() {
        return this.c;
    }

    public long b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }
}
