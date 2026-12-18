package iqzone;

/* JADX INFO: compiled from: ByteSizeConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class lr implements lt<byte[], Integer> {
    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer b(byte[] old) throws lp {
        return Integer.valueOf(old.length);
    }

    @Override // iqzone.lt
    public byte[] a(Integer newVal) throws lp {
        throw new RuntimeException("<ByteSizeConverter><1>, This should never happen");
    }
}
