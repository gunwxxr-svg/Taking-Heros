package com.google.obf;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ki {
    private static final ThreadLocal<Set<kk>> a = new ThreadLocal<>();
    private final int b;
    private int c;

    static Set<kk> a() {
        return a.get();
    }

    static boolean a(Object obj) {
        Set<kk> setA = a();
        return setA != null && setA.contains(new kk(obj));
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(java.lang.Object r6, java.lang.Class<?> r7, com.google.obf.ki r8, boolean r9, java.lang.String[] r10) {
        /*
            boolean r0 = a(r6)
            if (r0 == 0) goto L7
        L6:
            return
        L7:
            c(r6)     // Catch: java.lang.Throwable -> L5f
            java.lang.reflect.Field[] r1 = r7.getDeclaredFields()     // Catch: java.lang.Throwable -> L5f
            r0 = 1
            java.lang.reflect.AccessibleObject.setAccessible(r1, r0)     // Catch: java.lang.Throwable -> L5f
            int r2 = r1.length     // Catch: java.lang.Throwable -> L5f
            r0 = 0
        L14:
            if (r0 >= r2) goto L64
            r3 = r1[r0]     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = r3.getName()     // Catch: java.lang.Throwable -> L5f
            boolean r4 = com.google.obf.kc.b(r10, r4)     // Catch: java.lang.Throwable -> L5f
            if (r4 != 0) goto L53
            java.lang.String r4 = r3.getName()     // Catch: java.lang.Throwable -> L5f
            java.lang.String r5 = "$"
            boolean r4 = r4.contains(r5)     // Catch: java.lang.Throwable -> L5f
            if (r4 != 0) goto L53
            if (r9 != 0) goto L3a
            int r4 = r3.getModifiers()     // Catch: java.lang.Throwable -> L5f
            boolean r4 = java.lang.reflect.Modifier.isTransient(r4)     // Catch: java.lang.Throwable -> L5f
            if (r4 != 0) goto L53
        L3a:
            int r4 = r3.getModifiers()     // Catch: java.lang.Throwable -> L5f
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)     // Catch: java.lang.Throwable -> L5f
            if (r4 != 0) goto L53
            java.lang.Class<com.google.obf.kj> r4 = com.google.obf.kj.class
            boolean r4 = r3.isAnnotationPresent(r4)     // Catch: java.lang.Throwable -> L5f
            if (r4 != 0) goto L53
            java.lang.Object r3 = r3.get(r6)     // Catch: java.lang.IllegalAccessException -> L56 java.lang.Throwable -> L5f
            r8.b(r3)     // Catch: java.lang.IllegalAccessException -> L56 java.lang.Throwable -> L5f
        L53:
            int r0 = r0 + 1
            goto L14
        L56:
            r0 = move-exception
            java.lang.InternalError r0 = new java.lang.InternalError     // Catch: java.lang.Throwable -> L5f
            java.lang.String r1 = "Unexpected IllegalAccessException"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L5f
            throw r0     // Catch: java.lang.Throwable -> L5f
        L5f:
            r0 = move-exception
            d(r6)
            throw r0
        L64:
            d(r6)
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.obf.ki.a(java.lang.Object, java.lang.Class, com.google.obf.ki, boolean, java.lang.String[]):void");
    }

    public static <T> int a(int i, int i2, T t, boolean z, Class<? super T> cls, String... strArr) {
        ke.a(t != null, "The object to build a hash code for must not be null", new Object[0]);
        ki kiVar = new ki(i, i2);
        Class<?> superclass = t.getClass();
        a(t, superclass, kiVar, z, strArr);
        while (superclass.getSuperclass() != null && superclass != cls) {
            superclass = superclass.getSuperclass();
            a(t, superclass, kiVar, z, strArr);
        }
        return kiVar.b();
    }

    public static int a(Object obj, String... strArr) {
        return a(17, 37, obj, false, null, strArr);
    }

    private static void c(Object obj) {
        Set<kk> setA = a();
        if (setA == null) {
            setA = new HashSet<>();
            a.set(setA);
        }
        setA.add(new kk(obj));
    }

    private static void d(Object obj) {
        Set<kk> setA = a();
        if (setA != null) {
            setA.remove(new kk(obj));
            if (setA.isEmpty()) {
                a.remove();
            }
        }
    }

    public ki() {
        this.c = 0;
        this.b = 37;
        this.c = 17;
    }

    public ki(int i, int i2) {
        this.c = 0;
        ke.a(i % 2 != 0, "HashCodeBuilder requires an odd initial value", new Object[0]);
        ke.a(i2 % 2 != 0, "HashCodeBuilder requires an odd multiplier", new Object[0]);
        this.b = i2;
        this.c = i;
    }

    public ki a(boolean z) {
        this.c = (z ? 0 : 1) + (this.b * this.c);
        return this;
    }

    public ki a(boolean[] zArr) {
        if (zArr == null) {
            this.c *= this.b;
        } else {
            for (boolean z : zArr) {
                a(z);
            }
        }
        return this;
    }

    public ki a(byte b) {
        this.c = (this.c * this.b) + b;
        return this;
    }

    public ki a(byte[] bArr) {
        if (bArr == null) {
            this.c *= this.b;
        } else {
            for (byte b : bArr) {
                a(b);
            }
        }
        return this;
    }

    public ki a(char c) {
        this.c = (this.c * this.b) + c;
        return this;
    }

    public ki a(char[] cArr) {
        if (cArr == null) {
            this.c *= this.b;
        } else {
            for (char c : cArr) {
                a(c);
            }
        }
        return this;
    }

    public ki a(double d) {
        return a(Double.doubleToLongBits(d));
    }

    public ki a(double[] dArr) {
        if (dArr == null) {
            this.c *= this.b;
        } else {
            for (double d : dArr) {
                a(d);
            }
        }
        return this;
    }

    public ki a(float f) {
        this.c = (this.c * this.b) + Float.floatToIntBits(f);
        return this;
    }

    public ki a(float[] fArr) {
        if (fArr == null) {
            this.c *= this.b;
        } else {
            for (float f : fArr) {
                a(f);
            }
        }
        return this;
    }

    public ki a(int i) {
        this.c = (this.c * this.b) + i;
        return this;
    }

    public ki a(int[] iArr) {
        if (iArr == null) {
            this.c *= this.b;
        } else {
            for (int i : iArr) {
                a(i);
            }
        }
        return this;
    }

    public ki a(long j) {
        this.c = (this.c * this.b) + ((int) ((j >> 32) ^ j));
        return this;
    }

    public ki a(long[] jArr) {
        if (jArr == null) {
            this.c *= this.b;
        } else {
            for (long j : jArr) {
                a(j);
            }
        }
        return this;
    }

    public ki b(Object obj) {
        if (obj == null) {
            this.c *= this.b;
        } else if (obj.getClass().isArray()) {
            e(obj);
        } else {
            this.c = (this.c * this.b) + obj.hashCode();
        }
        return this;
    }

    private void e(Object obj) {
        if (obj instanceof long[]) {
            a((long[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            a((int[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            a((short[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            a((char[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            a((byte[]) obj);
            return;
        }
        if (obj instanceof double[]) {
            a((double[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            a((float[]) obj);
        } else if (obj instanceof boolean[]) {
            a((boolean[]) obj);
        } else {
            a((Object[]) obj);
        }
    }

    public ki a(Object[] objArr) {
        if (objArr == null) {
            this.c *= this.b;
        } else {
            for (Object obj : objArr) {
                b(obj);
            }
        }
        return this;
    }

    public ki a(short s) {
        this.c = (this.c * this.b) + s;
        return this;
    }

    public ki a(short[] sArr) {
        if (sArr == null) {
            this.c *= this.b;
        } else {
            for (short s : sArr) {
                a(s);
            }
        }
        return this;
    }

    public int b() {
        return this.c;
    }

    public int hashCode() {
        return b();
    }
}
