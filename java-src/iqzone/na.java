package iqzone;

/* JADX INFO: compiled from: SequentialIDProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class na implements mz<Long> {
    private long a;

    @Override // iqzone.mz
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long b() throws lp {
        long j = this.a;
        this.a = 1 + j;
        return Long.valueOf(j);
    }
}
