package com.badlogic.gdx.audio.io;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class Mpg123Decoder extends Decoder {
    public final long handle;

    static {
        Logger.d("libGDX|SafeDK: Execution> Lcom/badlogic/gdx/audio/io/Mpg123Decoder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.badlogic.gdx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.badlogic.gdx", "Lcom/badlogic/gdx/audio/io/Mpg123Decoder;-><clinit>()V");
            safedk_Mpg123Decoder_clinit_ecf0ac425db98acab8dd1ea69849ae22();
            startTimeStats.stopMeasure("Lcom/badlogic/gdx/audio/io/Mpg123Decoder;-><clinit>()V");
        }
    }

    private native void closeFile(long j);

    private native float getLength(long j);

    private native int getNumChannels(long j);

    private native int getRate(long j);

    private native long openFile(String str);

    private native int readSamples(long j, short[] sArr, int i, int i2);

    private native int skipSamples(long j, int i);

    static void safedk_Mpg123Decoder_clinit_ecf0ac425db98acab8dd1ea69849ae22() {
        new SharedLibraryLoader().load("gdx-audio");
    }

    public Mpg123Decoder(FileHandle file) {
        if (file.type() != Files.FileType.External && file.type() != Files.FileType.Absolute) {
            throw new IllegalArgumentException("File must be absolute or external!");
        }
        this.handle = openFile(file.file().getAbsolutePath());
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int readSamples(short[] samples, int offset, int numSamples) {
        int read = readSamples(this.handle, samples, offset, numSamples);
        return read;
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public int skipSamples(int numSamples) {
        return skipSamples(this.handle, numSamples);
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
    public float getLength() {
        return getLength(this.handle);
    }

    @Override // com.badlogic.gdx.audio.io.Decoder
    public void dispose() {
        closeFile(this.handle);
    }
}
