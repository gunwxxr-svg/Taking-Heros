package com.badlogic.gdx.audio.analysis;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class AudioTools {
    static {
        Logger.d("libGDX|SafeDK: Execution> Lcom/badlogic/gdx/audio/analysis/AudioTools;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.badlogic.gdx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.badlogic.gdx", "Lcom/badlogic/gdx/audio/analysis/AudioTools;-><clinit>()V");
            safedk_AudioTools_clinit_5e67538983c24c49939121f9d82c25f1();
            startTimeStats.stopMeasure("Lcom/badlogic/gdx/audio/analysis/AudioTools;-><clinit>()V");
        }
    }

    public static native void convertToFloat(ShortBuffer shortBuffer, FloatBuffer floatBuffer, int i);

    public static native void convertToMonoFloat(FloatBuffer floatBuffer, FloatBuffer floatBuffer2, int i);

    public static native void convertToMonoShort(ShortBuffer shortBuffer, ShortBuffer shortBuffer2, int i);

    public static native void convertToShort(FloatBuffer floatBuffer, ShortBuffer shortBuffer, int i);

    public static native float spectralFlux(FloatBuffer floatBuffer, FloatBuffer floatBuffer2, int i);

    static void safedk_AudioTools_clinit_5e67538983c24c49939121f9d82c25f1() {
        new SharedLibraryLoader().load("gdx-audio");
    }

    public static FloatBuffer allocateFloatBuffer(int numSamples, int numChannels) {
        ByteBuffer b = ByteBuffer.allocateDirect(numSamples * numChannels * 4);
        b.order(ByteOrder.nativeOrder());
        return b.asFloatBuffer();
    }

    public static ShortBuffer allocateShortBuffer(int numSamples, int numChannels) {
        ByteBuffer b = ByteBuffer.allocateDirect(numSamples * numChannels * 2);
        b.order(ByteOrder.nativeOrder());
        return b.asShortBuffer();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.badlogic.gdx.utils.GdxRuntimeException */
    public static void toShort(byte[] src, int offsetSrc, short[] dst, int offsetDst, int numBytes) throws GdxRuntimeException {
        if (numBytes % 2 != 0) {
            throw new GdxRuntimeException("bytes must be even (2 bytes 16-bit PCM expected)");
        }
        int ii = offsetDst;
        int i = offsetSrc;
        while (i < numBytes) {
            int i2 = i + 1;
            int b1 = src[i] & 255;
            i = i2 + 1;
            int b2 = src[i2] & 255;
            dst[ii] = (short) ((b2 << 8) | b1);
            ii++;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.badlogic.gdx.utils.GdxRuntimeException */
    public static void toFloat(byte[] src, int offsetSrc, float[] dst, int offsetDst, int numBytes) throws GdxRuntimeException {
        if (numBytes % 2 != 0) {
            throw new GdxRuntimeException("bytes must be even (2 bytes 16-bit PCM expected)");
        }
        int ii = offsetDst;
        int i = offsetSrc;
        while (i < numBytes) {
            int i2 = i + 1;
            int b1 = src[i] & 255;
            i = i2 + 1;
            int b2 = src[i2] & 255;
            dst[ii] = ((short) ((b2 << 8) | b1)) * 3.051851E-5f;
            ii++;
        }
    }

    public static void toFloat(short[] src, int offsetSrc, float[] dst, int offsetDst, int numBytes) {
        int i = offsetSrc;
        int ii = offsetDst;
        while (i < numBytes) {
            dst[i] = src[ii] * 3.051851E-5f;
            i++;
            ii++;
        }
    }

    public static short[] generate(int samplingRate, int frequency, int numSamples) {
        short[] samples = new short[numSamples];
        float increment = (6.2831855f * frequency) / samplingRate;
        float angle = 0.0f;
        for (int i = 0; i < numSamples; i++) {
            samples[i] = (short) (Math.sin(angle) * 32767.0d);
            angle += increment;
        }
        return samples;
    }

    public static short[] generate(int samplingRate, int frequency, float length) {
        int numSamples = (int) (samplingRate * length);
        return generate(samplingRate, frequency, numSamples);
    }

    public static float[] generateFloat(int samplingRate, int frequency, int numSamples) {
        float[] samples = new float[numSamples];
        float increment = (6.2831855f * frequency) / samplingRate;
        float angle = 0.0f;
        for (int i = 0; i < numSamples; i++) {
            samples[i] = (float) Math.sin(angle);
            angle += increment;
        }
        return samples;
    }

    public static float[] generateFloat(int samplingRate, int frequency, float length) {
        int numSamples = (int) (samplingRate * length);
        return generateFloat(samplingRate, frequency, numSamples);
    }
}
