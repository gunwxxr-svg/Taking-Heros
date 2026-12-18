package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class jq {
    public static <T> T[] a(T[] tArr, int i) {
        return (T[]) js.a(tArr, i);
    }

    static Object[] a(Object... objArr) {
        return b(objArr, objArr.length);
    }

    static Object[] b(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            a(objArr[i2], i2);
        }
        return objArr;
    }

    static Object a(Object obj, int i) {
        if (obj == null) {
            throw new NullPointerException(new StringBuilder(20).append("at index ").append(i).toString());
        }
        return obj;
    }
}
