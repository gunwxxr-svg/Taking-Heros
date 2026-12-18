package com.badlogic.gdx.audio.analysis;

import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.SharedLibraryLoader;

/* JADX INFO: loaded from: classes4.dex */
public class KissFFT implements Disposable {
    private final long addr;

    private static native long create(int i);

    private static native void destroy(long j);

    private static native void getImagPart(long j, short[] sArr);

    private static native void getRealPart(long j, short[] sArr);

    private static native void spectrum(long j, short[] sArr, float[] fArr);

    public KissFFT(int numSamples) {
        new SharedLibraryLoader().load("gdx-audio");
        this.addr = create(numSamples);
    }

    public void spectrum(short[] samples, float[] spectrum) {
        spectrum(this.addr, samples, spectrum);
    }

    public void dispose() {
        destroy(this.addr);
    }

    public void getRealPart(short[] real) {
        getRealPart(this.addr, real);
    }

    public void getImagPart(short[] imag) {
        getImagPart(this.addr, imag);
    }
}
