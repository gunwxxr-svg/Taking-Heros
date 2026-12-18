package iqzone;

/* JADX INFO: compiled from: StopWatch.java */
/* JADX INFO: loaded from: classes4.dex */
public class nf {
    private long a;
    private long b;

    public nf() {
        b();
    }

    public void a() {
        if (this.a > 0) {
            throw new IllegalStateException("<StopWatch><1>You have already started the StopWatch!");
        }
        this.a = System.currentTimeMillis();
    }

    public void b() {
        this.a = -1L;
        this.b = -1L;
    }

    public long c() {
        if (this.a < 0) {
            throw new IllegalStateException("<StopWatch><3>You must start the StopWatch to get a time!");
        }
        if (this.b < 0) {
            long returnVal = System.currentTimeMillis() - this.a;
            return returnVal;
        }
        long returnVal2 = this.b - this.a;
        return returnVal2;
    }
}
