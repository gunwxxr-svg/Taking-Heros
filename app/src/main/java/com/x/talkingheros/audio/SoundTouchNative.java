package com.x.talkingheros.audio;

/**
 * JNI wrapper over open-source SoundTouch C++ (arm64-v8a + armeabi-v7a).
 */
public final class SoundTouchNative implements AutoCloseable {

    static {
        System.loadLibrary("soundtouch_jni");
    }

    private long handle;

    public SoundTouchNative(int sampleRate, int channels) {
        this.handle = nativeCreate(sampleRate, channels);
    }

    public synchronized void setPitchSemiTones(float semiTones) {
        if (handle != 0) nativeSetPitchSemiTones(handle, semiTones);
    }

    public synchronized void setRateChange(float ratePercent) {
        if (handle != 0) nativeSetRateChange(handle, ratePercent);
    }

    public synchronized void setTempoChange(float tempoPercent) {
        if (handle != 0) nativeSetTempoChange(handle, tempoPercent);
    }

    public synchronized void clear() {
        if (handle != 0) nativeClear(handle);
    }

    public synchronized void putSamples(short[] samples, int numSamples) {
        if (handle != 0 && samples != null && numSamples > 0) {
            nativePutSamples(handle, samples, numSamples);
        }
    }

    public synchronized void flush() {
        if (handle != 0) nativeFlush(handle);
    }

    public synchronized int receiveSamples(short[] outBuffer, int maxSamples) {
        if (handle == 0 || outBuffer == null || maxSamples <= 0) return 0;
        return nativeReceiveSamples(handle, outBuffer, maxSamples);
    }

    @Override
    public synchronized void close() {
        if (handle != 0) {
            nativeDestroy(handle);
            handle = 0;
        }
    }

    private static native long nativeCreate(int sampleRate, int channels);
    private static native void nativeDestroy(long handle);
    private static native void nativeSetPitchSemiTones(long handle, float semiTones);
    private static native void nativeSetRateChange(long handle, float ratePercent);
    private static native void nativeSetTempoChange(long handle, float tempoPercent);
    private static native void nativeClear(long handle);
    private static native void nativePutSamples(long handle, short[] samples, int numSamples);
    private static native void nativeFlush(long handle);
    private static native int nativeReceiveSamples(long handle, short[] outBuffer, int maxSamples);
}
