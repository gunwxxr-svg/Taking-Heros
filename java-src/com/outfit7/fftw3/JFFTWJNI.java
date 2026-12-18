package com.outfit7.fftw3;

/* JADX INFO: loaded from: classes4.dex */
public class JFFTWJNI {
    public static final native long FloatArray_cast(long j, FloatArray floatArray);

    public static final native long FloatArray_frompointer(long j);

    public static final native float FloatArray_getitem(long j, FloatArray floatArray, int i);

    public static final native void FloatArray_setitem(long j, FloatArray floatArray, int i, float f);

    public static final native long ShortArray_cast(long j, ShortArray shortArray);

    public static final native long ShortArray_frompointer(long j);

    public static final native short ShortArray_getitem(long j, ShortArray shortArray, int i);

    public static final native void ShortArray_setitem(long j, ShortArray shortArray, int i, short s);

    public static final native void delete_FloatArray(long j);

    public static final native void delete_ShortArray(long j);

    public static final native void fft(long j, int i, int i2, int i3, long j2, int i4, long j3);

    public static final native void forward(long j, int i, long j2, long j3);

    public static final native long new_FloatArray(int i);

    public static final native long new_ShortArray(int i);
}
