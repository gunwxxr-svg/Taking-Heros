package com.outfit7.soundtouch;

/* JADX INFO: loaded from: classes4.dex */
public class JSoundTouch implements JSoundTouchConstants {
    public static SWIGTYPE_p_nasalizer_t nasalizer_create(int samplerate) {
        long cPtr = JSoundTouchJNI.nasalizer_create(samplerate);
        if (cPtr == 0) {
            return null;
        }
        return new SWIGTYPE_p_nasalizer_t(cPtr, false);
    }

    public static void nasalizer_destroy(SWIGTYPE_p_nasalizer_t obj) {
        JSoundTouchJNI.nasalizer_destroy(SWIGTYPE_p_nasalizer_t.getCPtr(obj));
    }

    public static void nasalizer_setWindowSize(SWIGTYPE_p_nasalizer_t nasal, int windowSize) {
        JSoundTouchJNI.nasalizer_setWindowSize(SWIGTYPE_p_nasalizer_t.getCPtr(nasal), windowSize);
    }

    public static void nasalizer_setLPCOrder(SWIGTYPE_p_nasalizer_t nasal, int lpcOrder) {
        JSoundTouchJNI.nasalizer_setLPCOrder(SWIGTYPE_p_nasalizer_t.getCPtr(nasal), lpcOrder);
    }

    public static void nasalizer_setBypassThresh(SWIGTYPE_p_nasalizer_t nasal, int bypassThresh) {
        JSoundTouchJNI.nasalizer_setBypassThresh(SWIGTYPE_p_nasalizer_t.getCPtr(nasal), bypassThresh);
    }

    public static void nasalizer_setRootFindingIter(SWIGTYPE_p_nasalizer_t nasal, int maxiter) {
        JSoundTouchJNI.nasalizer_setRootFindingIter(SWIGTYPE_p_nasalizer_t.getCPtr(nasal), maxiter);
    }

    public static void nasal_process(SWIGTYPE_p_nasalizer_t obj, SWIGTYPE_p_float in, SWIGTYPE_p_float out, int n) {
        JSoundTouchJNI.nasal_process(SWIGTYPE_p_nasalizer_t.getCPtr(obj), SWIGTYPE_p_float.getCPtr(in), SWIGTYPE_p_float.getCPtr(out), n);
    }

    public static void init() {
        JSoundTouchJNI.init();
    }
}
