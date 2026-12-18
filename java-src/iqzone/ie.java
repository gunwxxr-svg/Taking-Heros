package iqzone;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: LogSuitableJob.java */
/* JADX INFO: loaded from: classes3.dex */
public class ie extends ia implements Serializable {
    private static final long serialVersionUID = -2237687843845037813L;
    private final long a;
    private final int b;
    private final int c;
    private final List<Integer> d;

    public ie(int launchType, long time, int sequence, List<Integer> adTypePriority) {
        this.d = adTypePriority;
        this.b = sequence;
        this.a = time;
        this.c = launchType;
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

    public List<Integer> d() {
        return this.d;
    }
}
