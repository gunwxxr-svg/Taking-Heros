package com.outfit7.soundtouch;

/* JADX INFO: loaded from: classes4.dex */
public class ShortArray {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    protected ShortArray(long cPtr, boolean cMemoryOwn) {
        this.swigCMemOwn = cMemoryOwn;
        this.swigCPtr = cPtr;
    }

    protected static long getCPtr(ShortArray obj) {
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
                JSoundTouchJNI.delete_ShortArray(this.swigCPtr);
            }
            this.swigCPtr = 0L;
        }
    }

    public ShortArray(int nelements) {
        this(JSoundTouchJNI.new_ShortArray(nelements), true);
    }

    public short getitem(int index) {
        return JSoundTouchJNI.ShortArray_getitem(this.swigCPtr, this, index);
    }

    public void setitem(int index, short value) {
        JSoundTouchJNI.ShortArray_setitem(this.swigCPtr, this, index, value);
    }

    public SWIGTYPE_p_short cast() {
        long cPtr = JSoundTouchJNI.ShortArray_cast(this.swigCPtr, this);
        if (cPtr == 0) {
            return null;
        }
        return new SWIGTYPE_p_short(cPtr, false);
    }

    public static ShortArray frompointer(SWIGTYPE_p_short t) {
        long cPtr = JSoundTouchJNI.ShortArray_frompointer(SWIGTYPE_p_short.getCPtr(t));
        if (cPtr == 0) {
            return null;
        }
        return new ShortArray(cPtr, false);
    }
}
