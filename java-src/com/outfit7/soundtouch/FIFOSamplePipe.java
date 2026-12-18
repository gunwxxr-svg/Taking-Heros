package com.outfit7.soundtouch;

/* JADX INFO: loaded from: classes4.dex */
public class FIFOSamplePipe {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    protected FIFOSamplePipe(long cPtr, boolean cMemoryOwn) {
        this.swigCMemOwn = cMemoryOwn;
        this.swigCPtr = cPtr;
    }

    protected static long getCPtr(FIFOSamplePipe obj) {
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
                JSoundTouchJNI.delete_FIFOSamplePipe(this.swigCPtr);
            }
            this.swigCPtr = 0L;
        }
    }

    public void putSamples(SWIGTYPE_p_short samples, long numSamples) {
        JSoundTouchJNI.FIFOSamplePipe_putSamples(this.swigCPtr, this, SWIGTYPE_p_short.getCPtr(samples), numSamples);
    }

    public void moveSamples(FIFOSamplePipe other) {
        JSoundTouchJNI.FIFOSamplePipe_moveSamples(this.swigCPtr, this, getCPtr(other), other);
    }

    public long receiveSamples(SWIGTYPE_p_short output, long maxSamples) {
        return JSoundTouchJNI.FIFOSamplePipe_receiveSamples__SWIG_0(this.swigCPtr, this, SWIGTYPE_p_short.getCPtr(output), maxSamples);
    }

    public long receiveSamples(long maxSamples) {
        return JSoundTouchJNI.FIFOSamplePipe_receiveSamples__SWIG_1(this.swigCPtr, this, maxSamples);
    }

    public long numSamples() {
        return JSoundTouchJNI.FIFOSamplePipe_numSamples(this.swigCPtr, this);
    }

    public int isEmpty() {
        return JSoundTouchJNI.FIFOSamplePipe_isEmpty(this.swigCPtr, this);
    }

    public void clear() {
        JSoundTouchJNI.FIFOSamplePipe_clear(this.swigCPtr, this);
    }
}
