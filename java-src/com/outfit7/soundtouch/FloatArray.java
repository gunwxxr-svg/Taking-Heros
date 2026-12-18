package com.outfit7.soundtouch;

/* JADX INFO: loaded from: classes3.dex */
public class FloatArray {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    protected FloatArray(long cPtr, boolean cMemoryOwn) {
        this.swigCMemOwn = cMemoryOwn;
        this.swigCPtr = cPtr;
    }

    protected static long getCPtr(FloatArray obj) {
        if (obj == null) {
            return 0L;
        }
        return obj.swigCPtr;
    }

    protected void finalize() {
        delete();
    }

    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                JSoundTouchJNI.delete_FloatArray(this.swigCPtr);
            }
            this.swigCPtr = 0L;
        }
    }

    public FloatArray(int nelements) {
        this(JSoundTouchJNI.new_FloatArray(nelements), true);
    }

    public float getitem(int index) {
        return JSoundTouchJNI.FloatArray_getitem(this.swigCPtr, this, index);
    }

    public void setitem(int index, float value) {
        JSoundTouchJNI.FloatArray_setitem(this.swigCPtr, this, index, value);
    }

    public SWIGTYPE_p_float cast() {
        long cPtr = JSoundTouchJNI.FloatArray_cast(this.swigCPtr, this);
        if (cPtr == 0) {
            return null;
        }
        return new SWIGTYPE_p_float(cPtr, false);
    }

    public static FloatArray frompointer(SWIGTYPE_p_float t) {
        long cPtr = JSoundTouchJNI.FloatArray_frompointer(SWIGTYPE_p_float.getCPtr(t));
        if (cPtr == 0) {
            return null;
        }
        return new FloatArray(cPtr, false);
    }
}
