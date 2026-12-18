package com.outfit7.fftw3;

/* JADX INFO: loaded from: classes2.dex */
public class JFFTW {
    public static void forward(SWIGTYPE_p_short arg0, int arg1, SWIGTYPE_p_short arg2, SWIGTYPE_p_float arg3) {
        JFFTWJNI.forward(SWIGTYPE_p_short.getCPtr(arg0), arg1, SWIGTYPE_p_short.getCPtr(arg2), SWIGTYPE_p_float.getCPtr(arg3));
    }

    public static void fft(SWIGTYPE_p_short arg0, int arg1, int arg2, int arg3, SWIGTYPE_p_short arg4, int arg5, SWIGTYPE_p_float arg6) {
        JFFTWJNI.fft(SWIGTYPE_p_short.getCPtr(arg0), arg1, arg2, arg3, SWIGTYPE_p_short.getCPtr(arg4), arg5, SWIGTYPE_p_float.getCPtr(arg6));
    }
}
