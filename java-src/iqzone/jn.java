package iqzone;

/* JADX INFO: compiled from: StringXORer.java */
/* JADX INFO: loaded from: classes4.dex */
public class jn {
    public static String a(String s, String key) {
        return a(a(s.getBytes(), key.getBytes()));
    }

    public static byte[] a(byte[] a, byte[] key) {
        byte[] out = new byte[a.length];
        for (int i = 0; i < a.length; i++) {
            out[i] = (byte) (a[i] ^ key[i % key.length]);
        }
        return out;
    }

    public static String a(byte[] bytes) {
        return new String(lj.a(bytes)).replaceAll("\\s", "");
    }
}
