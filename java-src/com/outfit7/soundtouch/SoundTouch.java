package com.outfit7.soundtouch;

/* JADX INFO: loaded from: classes.dex */
public class SoundTouch extends FIFOProcessor {
    private long swigCPtr;

    protected SoundTouch(long cPtr, boolean cMemoryOwn) {
        super(JSoundTouchJNI.SoundTouch_SWIGUpcast(cPtr), cMemoryOwn);
        this.swigCPtr = cPtr;
    }

    protected static long getCPtr(SoundTouch obj) {
        if (obj == null) {
            return 0L;
        }
        return obj.swigCPtr;
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    protected void finalize() {
        delete();
    }

    @Override // com.outfit7.soundtouch.FIFOProcessor, com.outfit7.soundtouch.FIFOSamplePipe
    public synchronized void delete() {
        if (this.swigCPtr != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                JSoundTouchJNI.delete_SoundTouch(this.swigCPtr);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public SoundTouch(int srate) {
        this(JSoundTouchJNI.new_SoundTouch(srate), true);
    }

    public static String getVersionString() {
        return JSoundTouchJNI.SoundTouch_getVersionString();
    }

    public static long getVersionId() {
        return JSoundTouchJNI.SoundTouch_getVersionId();
    }

    public void setRate(float newRate) {
        JSoundTouchJNI.SoundTouch_setRate(this.swigCPtr, this, newRate);
    }

    public void setTempo(float newTempo) {
        JSoundTouchJNI.SoundTouch_setTempo(this.swigCPtr, this, newTempo);
    }

    public void setRateChange(float newRate) {
        JSoundTouchJNI.SoundTouch_setRateChange(this.swigCPtr, this, newRate);
    }

    public void setTempoChange(float newTempo) {
        JSoundTouchJNI.SoundTouch_setTempoChange(this.swigCPtr, this, newTempo);
    }

    public void setPitch(float newPitch) {
        JSoundTouchJNI.SoundTouch_setPitch(this.swigCPtr, this, newPitch);
    }

    public void setPitchOctaves(float newPitch) {
        JSoundTouchJNI.SoundTouch_setPitchOctaves(this.swigCPtr, this, newPitch);
    }

    public void setPitchSemiTones(int newPitch) {
        JSoundTouchJNI.SoundTouch_setPitchSemiTones__SWIG_0(this.swigCPtr, this, newPitch);
    }

    public void setPitchSemiTones(float newPitch) {
        JSoundTouchJNI.SoundTouch_setPitchSemiTones__SWIG_1(this.swigCPtr, this, newPitch);
    }

    public void setChannels(long numChannels) {
        JSoundTouchJNI.SoundTouch_setChannels(this.swigCPtr, this, numChannels);
    }

    public void setSampleRate(long srate) {
        JSoundTouchJNI.SoundTouch_setSampleRate(this.swigCPtr, this, srate);
    }

    public void flush() {
        JSoundTouchJNI.SoundTouch_flush(this.swigCPtr, this);
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public void putSamples(SWIGTYPE_p_short samples, long numSamples) {
        JSoundTouchJNI.SoundTouch_putSamples(this.swigCPtr, this, SWIGTYPE_p_short.getCPtr(samples), numSamples);
    }

    @Override // com.outfit7.soundtouch.FIFOSamplePipe
    public void clear() {
        JSoundTouchJNI.SoundTouch_clear(this.swigCPtr, this);
    }

    public int setSetting(int settingId, int value) {
        return JSoundTouchJNI.SoundTouch_setSetting(this.swigCPtr, this, settingId, value);
    }

    public int getSetting(int settingId) {
        return JSoundTouchJNI.SoundTouch_getSetting(this.swigCPtr, this, settingId);
    }

    public long numUnprocessedSamples() {
        return JSoundTouchJNI.SoundTouch_numUnprocessedSamples(this.swigCPtr, this);
    }

    public static void setup(Object arg0) {
        JSoundTouchJNI.SoundTouch_setup(arg0);
    }
}
