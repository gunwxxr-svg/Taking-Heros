package com.badlogic.gdx.audio.io;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class VorbisDecoder extends Decoder {
    private final long handle;

    static {
        Logger.d("libGDX|SafeDK: Execution> Lcom/badlogic/gdx/audio/io/VorbisDecoder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.badlogic.gdx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.badlogic.gdx", "Lcom/badlogic/gdx/audio/io/VorbisDecoder;-><clinit>()V");
            safedk_VorbisDecoder_clinit_a83fb81b8f1b421878e36c881689c79f();
            startTimeStats.stopMeasure("Lcom/badlogic/gdx/audio/io/VorbisDecoder;-><clinit>()V");
        }
    }

    private static native void closeFile(long j);

    private static native float getLength(long j);

    private static native int getNumChannels(long j);

    private static native int getRate(long j);

    private static native long openFile(String str);

    private static native int readSamples(long j, short[] sArr, int i, int i2);

    private static native int skipSamples(long j, int i);

    static void safedk_VorbisDecoder_clinit_a83fb81b8f1b421878e36c881689c79f() {
        new SharedLibraryLoader().load("gdx-audio");
    }

    public VorbisDecoder(FileHandle file) {
        if (file.type() != Files.FileType.External && file.type() != Files.FileType.Absolute) {
            throw new IllegalArgumentException("File must be absolute or external!");
        }
        this.handle = openFile(file.file().getAbsolutePath());
        if (this.handle == 0) {
            throw new IllegalArgumentException("couldn't open file '" + file + "'");
        }
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public void dispose() {
        closeFile(this.handle);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public float getLength() {
        return getLength(this.handle);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int getChannels() {
        return getNumChannels(this.handle);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int getRate() {
        return getRate(this.handle);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int readSamples(short[] samples, int offset, int numSamples) {
        return readSamples(this.handle, samples, offset, numSamples);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int skipSamples(int numSamples) {
        return skipSamples(this.handle, numSamples);
    }
}
