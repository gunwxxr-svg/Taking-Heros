package iqzone;

/* JADX INFO: compiled from: BytesStringConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class ls implements lt<byte[], String> {
    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(byte[] old) throws lp {
        return new String(old);
    }

    @Override // iqzone.lt
    public byte[] a(String newVal) throws lp {
        return newVal.getBytes();
    }
}
