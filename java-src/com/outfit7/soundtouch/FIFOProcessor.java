package com.outfit7.soundtouch;

/* JADX INFO: loaded from: classes2.dex */
public class FIFOProcessor extends FIFOSamplePipe {
    private long swigCPtr;

    protected FIFOProcessor(long cPtr, boolean cMemoryOwn) {
        super(JSoundTouchJNI.FIFOProcessor_SWIGUpcast(cPtr), cMemoryOwn);
        this.swigCPtr = cPtr;
    }

    protected static long getCPtr(FIFOProcessor obj) {
        if (obj == null) {
            return 0L;
        }
        return obj.swigCPtr;
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                throw new UnsupportedOperationException("C++ destructor does not have public access");
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public long receiveSamples(SWIGTYPE_p_short outBuffer, long maxSamples) {
        return JSoundTouchJNI.FIFOProcessor_receiveSamples__SWIG_0(this.swigCPtr, this, SWIGTYPE_p_short.getCPtr(outBuffer), maxSamples);
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public long receiveSamples(long maxSamples) {
        return JSoundTouchJNI.FIFOProcessor_receiveSamples__SWIG_1(this.swigCPtr, this, maxSamples);
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public long numSamples() {
        return JSoundTouchJNI.FIFOProcessor_numSamples(this.swigCPtr, this);
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public int isEmpty() {
        return JSoundTouchJNI.FIFOProcessor_isEmpty(this.swigCPtr, this);
    }
}
