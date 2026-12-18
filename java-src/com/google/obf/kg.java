package com.google.obf;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class kg {
    private static final ThreadLocal<Set<km<kk, kk>>> a = new ThreadLocal<>();
    private boolean b = true;
    private boolean c = false;
    private boolean d = false;
    private Class<?> e = null;
    private String[] f = null;

    static Set<km<kk, kk>> a() {
        return a.get();
    }

    static km<kk, kk> a(Object obj, Object obj2) {
        return km.b(new kk(obj), new kk(obj2));
    }

    static boolean b(Object obj, Object obj2) {
        Set<km<kk, kk>> setA = a();
        km<kk, kk> kmVarA = a(obj, obj2);
        return setA != null && (setA.contains(kmVarA) || setA.contains(km.b(kmVarA.a(), kmVarA.b())));
    }

    private static void e(Object obj, Object obj2) {
        Set<km<kk, kk>> setA = a();
        if (setA == null) {
            setA = new HashSet<>();
            a.set(setA);
        }
        setA.add(a(obj, obj2));
    }

    private static void f(Object obj, Object obj2) {
        Set<km<kk, kk>> setA = a();
        if (setA != null) {
            setA.remove(a(obj, obj2));
            if (setA.isEmpty()) {
                a.remove();
            }
        }
    }

    public kg a(boolean z) {
        this.c = z;
        return this;
    }

    public kg b(boolean z) {
        this.d = z;
        return this;
    }

    public kg a(Class<?> cls) {
        this.e = cls;
        return this;
    }

    public kg a(String... strArr) {
        this.f = strArr;
        return this;
    }

    public static boolean a(Object obj, Object obj2, String... strArr) {
        return a(obj, obj2, false, null, strArr);
    }

    public static boolean a(Object obj, Object obj2, boolean z, Class<?> cls, String... strArr) {
        return a(obj, obj2, z, cls, false, strArr);
    }

    public static boolean a(Object obj, Object obj2, boolean z, Class<?> cls, boolean z2, String... strArr) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return new kg().a(strArr).a(cls).a(z).b(z2).c(obj, obj2).b();
    }

    public kg c(Object obj, Object obj2) {
        if (this.b && obj != obj2) {
            if (obj == null || obj2 == null) {
                this.b = false;
            } else {
                Class<?> cls = obj.getClass();
                Class<?> superclass = obj2.getClass();
                if (cls.isInstance(obj2)) {
                    if (superclass.isInstance(obj)) {
                        superclass = cls;
                    }
                } else if (superclass.isInstance(obj)) {
                    if (!cls.isInstance(obj2)) {
                        superclass = cls;
                    }
                } else {
                    this.b = false;
                }
                try {
                    if (superclass.isArray()) {
                        d(obj, obj2);
                    } else {
                        a(obj, obj2, superclass);
                        while (superclass.getSuperclass() != null && superclass != this.e) {
                            superclass = superclass.getSuperclass();
                            a(obj, obj2, superclass);
                        }
                    }
                } catch (IllegalArgumentException e) {
                    this.b = false;
                }
            }
        }
        return this;
    }

    private void a(Object obj, Object obj2, Class<?> cls) {
        if (!b(obj, obj2)) {
            try {
                e(obj, obj2);
                Field[] declaredFields = cls.getDeclaredFields();
                AccessibleObject.setAccessible(declaredFields, true);
                for (int i = 0; i < declaredFields.length && this.b; i++) {
                    Field field = declaredFields[i];
                    if (!kc.b(this.f, field.getName()) && !field.getName().contains("$") && ((this.c || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()) && !field.isAnnotationPresent(kh.class))) {
                        try {
                            d(field.get(obj), field.get(obj2));
                        } catch (IllegalAccessException e) {
                            throw new InternalError("Unexpected IllegalAccessException");
                        }
                    }
                }
                f(obj, obj2);
            } catch (Throwable th) {
                f(obj, obj2);
                throw th;
            }
        }
    }

    public kg d(Object obj, Object obj2) {
        if (this.b && obj != obj2) {
            if (obj == null || obj2 == null) {
                c(false);
            } else {
                Class<?> cls = obj.getClass();
                if (!cls.isArray()) {
                    if (this.d && !kd.a(cls)) {
                        c(obj, obj2);
                    } else {
                        this.b = obj.equals(obj2);
                    }
                } else {
                    g(obj, obj2);
                }
            }
        }
        return this;
    }

    private void g(Object obj, Object obj2) {
        if (obj.getClass() != obj2.getClass()) {
            c(false);
            return;
        }
        if (obj instanceof long[]) {
            a((long[]) obj, (long[]) obj2);
            return;
        }
        if (obj instanceof int[]) {
            a((int[]) obj, (int[]) obj2);
            return;
        }
        if (obj instanceof short[]) {
            a((short[]) obj, (short[]) obj2);
            return;
        }
        if (obj instanceof char[]) {
            a((char[]) obj, (char[]) obj2);
            return;
        }
        if (obj instanceof byte[]) {
            a((byte[]) obj, (byte[]) obj2);
            return;
        }
        if (obj instanceof double[]) {
            a((double[]) obj, (double[]) obj2);
            return;
        }
        if (obj instanceof float[]) {
            a((float[]) obj, (float[]) obj2);
        } else if (obj instanceof boolean[]) {
            a((boolean[]) obj, (boolean[]) obj2);
        } else {
            a((Object[]) obj, (Object[]) obj2);
        }
    }

    public kg a(long j, long j2) {
        if (this.b) {
            this.b = j == j2;
        }
        return this;
    }

    public kg a(int i, int i2) {
        if (this.b) {
            this.b = i == i2;
        }
        return this;
    }

    public kg a(short s, short s2) {
        if (this.b) {
            this.b = s == s2;
        }
        return this;
    }

    public kg a(char c, char c2) {
        if (this.b) {
            this.b = c == c2;
        }
        return this;
    }

    public kg a(byte b, byte b2) {
        if (this.b) {
            this.b = b == b2;
        }
        return this;
    }

    public kg a(double d, double d2) {
        return !this.b ? this : a(Double.doubleToLongBits(d), Double.doubleToLongBits(d2));
    }

    public kg a(float f, float f2) {
        return !this.b ? this : a(Float.floatToIntBits(f), Float.floatToIntBits(f2));
    }

    public kg a(boolean z, boolean z2) {
        if (this.b) {
            this.b = z == z2;
        }
        return this;
    }

    public kg a(Object[] objArr, Object[] objArr2) {
        if (this.b && objArr != objArr2) {
            if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < objArr.length && this.b; i++) {
                    d(objArr[i], objArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(long[] jArr, long[] jArr2) {
        if (this.b && jArr != jArr2) {
            if (jArr == null || jArr2 == null || jArr.length != jArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < jArr.length && this.b; i++) {
                    a(jArr[i], jArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(int[] iArr, int[] iArr2) {
        if (this.b && iArr != iArr2) {
            if (iArr == null || iArr2 == null || iArr.length != iArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < iArr.length && this.b; i++) {
                    a(iArr[i], iArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(short[] sArr, short[] sArr2) {
        if (this.b && sArr != sArr2) {
            if (sArr == null || sArr2 == null || sArr.length != sArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < sArr.length && this.b; i++) {
                    a(sArr[i], sArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(char[] cArr, char[] cArr2) {
        if (this.b && cArr != cArr2) {
            if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < cArr.length && this.b; i++) {
                    a(cArr[i], cArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(byte[] bArr, byte[] bArr2) {
        if (this.b && bArr != bArr2) {
            if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < bArr.length && this.b; i++) {
                    a(bArr[i], bArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(double[] dArr, double[] dArr2) {
        if (this.b && dArr != dArr2) {
            if (dArr == null || dArr2 == null || dArr.length != dArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < dArr.length && this.b; i++) {
                    a(dArr[i], dArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(float[] fArr, float[] fArr2) {
        if (this.b && fArr != fArr2) {
            if (fArr == null || fArr2 == null || fArr.length != fArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < fArr.length && this.b; i++) {
                    a(fArr[i], fArr2[i]);
                }
            }
        }
        return this;
    }

    public kg a(boolean[] zArr, boolean[] zArr2) {
        if (this.b && zArr != zArr2) {
            if (zArr == null || zArr2 == null || zArr.length != zArr2.length) {
                c(false);
            } else {
                for (int i = 0; i < zArr.length && this.b; i++) {
                    a(zArr[i], zArr2[i]);
                }
            }
        }
        return this;
    }

    public boolean b() {
        return this.b;
    }

    protected void c(boolean z) {
        this.b = z;
    }
}
