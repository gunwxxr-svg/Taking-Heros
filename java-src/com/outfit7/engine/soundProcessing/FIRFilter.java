package com.outfit7.engine.soundProcessing;

/* JADX INFO: loaded from: classes3.dex */
public class FIRFilter {
    static float[] filter = {0.055801f, 0.008766f, 0.061551f, 0.012679f, -0.0f, -0.018314f, -0.131896f, -0.029803f, -0.353405f, 0.450783f, 0.450783f, -0.353405f, -0.029803f, -0.131896f, -0.018314f, -0.0f, 0.012679f, 0.061551f, 0.008766f, 0.055801f};
    static boolean useFilter = false;

    static short[] applyFilter(short[] inSamples) {
        if (useFilter) {
            float[] signal = new float[inSamples.length];
            for (int i = 0; i < inSamples.length; i++) {
                signal[i] = inSamples[i] / 32767.0f;
            }
            float[] result = new float[signal.length + filter.length + 1];
            for (int i2 = 0; i2 < signal.length; i2++) {
                for (int j = 0; j < filter.length; j++) {
                    int i3 = i2 + j;
                    result[i3] = result[i3] + (signal[i2] * filter[j]);
                }
            }
            short[] outSamples = new short[inSamples.length];
            for (int i4 = 0; i4 < inSamples.length; i4++) {
                long x = (long) (result[i4] * 32767.0f);
                outSamples[i4] = x < -32768 ? Short.MIN_VALUE : x > 32767 ? Short.MAX_VALUE : (short) x;
            }
            return outSamples;
        }
        return inSamples;
    }
}
