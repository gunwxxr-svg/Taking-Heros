package com.badlogic.gdx.audio.transform;

import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.google.android.gms.gcm.Task;
import com.outfit7.engine.sound.SuperstarSound;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class SoundTouch implements Disposable {
    public static int SETTING_AA_FILTER_LENGTH;
    public static int SETTING_NOMINAL_INPUT_SEQUENCE;
    public static int SETTING_NOMINAL_OUTPUT_SEQUENCE;
    public static int SETTING_OVERLAP_MS;
    public static int SETTING_SEEKWINDOW_MS;
    public static int SETTING_SEQUENCE_MS;
    public static int SETTING_USE_AA_FILTER;
    public static int SETTING_USE_QUICKSEEK;
    private final long addr;

    static {
        Logger.d("libGDX|SafeDK: Execution> Lcom/badlogic/gdx/audio/transform/SoundTouch;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.badlogic.gdx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.badlogic.gdx", "Lcom/badlogic/gdx/audio/transform/SoundTouch;-><clinit>()V");
            safedk_SoundTouch_clinit_f0bf0fba2196c68ed27ca6f0cbd1dbae();
            startTimeStats.stopMeasure("Lcom/badlogic/gdx/audio/transform/SoundTouch;-><clinit>()V");
        }
    }

    private native void clearJni(long j);

    private native void disposeJni(long j);

    private native void flushJni(long j);

    private native int getSettingJni(long j, int i);

    private native long newSoundTouchJni();

    private native int numSamplesJni(long j);

    private native int numUnprocessedSamplesJni(long j);

    private native void putSamplesJni(long j, short[] sArr, int i, int i2);

    private native int receiveSamplesJni(long j, short[] sArr, int i, int i2);

    private native void setChannelsJni(long j, int i);

    private native void setPitchJni(long j, float f);

    private native void setPitchOctavesJni(long j, float f);

    private native void setPitchSemiTonesJni(long j, float f);

    private native void setPitchSemiTonesJni(long j, int i);

    private native void setRateChangeJni(long j, float f);

    private native void setRateJni(long j, float f);

    private native void setSampleRateJni(long j, int i);

    private native boolean setSettingJni(long j, int i, int i2);

    private native void setTempoChange(long j, float f);

    private native void setTempoJni(long j, float f);

    static void safedk_SoundTouch_clinit_f0bf0fba2196c68ed27ca6f0cbd1dbae() {
        SETTING_USE_AA_FILTER = 0;
        SETTING_AA_FILTER_LENGTH = 1;
        SETTING_USE_QUICKSEEK = 2;
        SETTING_SEQUENCE_MS = 3;
        SETTING_SEEKWINDOW_MS = 4;
        SETTING_OVERLAP_MS = 5;
        SETTING_NOMINAL_INPUT_SEQUENCE = 6;
        SETTING_NOMINAL_OUTPUT_SEQUENCE = 7;
    }

    public SoundTouch() {
        new SharedLibraryLoader().load("gdx-audio");
        this.addr = newSoundTouchJni();
    }

    public void dispose() {
        disposeJni(this.addr);
    }

    public void setRate(float newRate) {
        setRateJni(this.addr, newRate);
    }

    public void setTempo(float newTempo) {
        setTempoJni(this.addr, newTempo);
    }

    public void setRateChange(float newRate) {
        setRateChangeJni(this.addr, newRate);
    }

    public void setTempoChange(float newTempo) {
        setTempoJni(this.addr, newTempo);
    }

    public void setPitch(float newPitch) {
        setPitchJni(this.addr, newPitch);
    }

    public void setPitchOctaves(float newPitch) {
        setPitchOctavesJni(this.addr, newPitch);
    }

    public void setPitchSemiTones(int newPitch) {
        setPitchSemiTonesJni(this.addr, newPitch);
    }

    public void setPitchSemiTones(float newPitch) {
        setPitchSemiTonesJni(this.addr, newPitch);
    }

    public void setChannels(int numChannels) {
        setChannelsJni(this.addr, numChannels);
    }

    public void setSampleRate(int srate) {
        setSampleRateJni(this.addr, srate);
    }

    public void flush() {
        flushJni(this.addr);
    }

    public void putSamples(short[] samples, int offset, int numSamples) {
        putSamplesJni(this.addr, samples, offset, numSamples);
    }

    public void clear() {
        clearJni(this.addr);
    }

    public boolean setSetting(int settingId, int value) {
        return setSettingJni(this.addr, settingId, value);
    }

    public int getSetting(int settingId) {
        return getSettingJni(this.addr, settingId);
    }

    public int numUnprocessedSamples() {
        return numUnprocessedSamplesJni(this.addr);
    }

    public int numSamples() {
        return numSamplesJni(this.addr);
    }

    public int receiveSamples(short[] samples, int offset, int maxSamples) {
        return receiveSamplesJni(this.addr, samples, offset, maxSamples);
    }

    public static void main(String[] args) {
        SoundTouch soundTouch = new SoundTouch();
        soundTouch.setSampleRate(SuperstarSound.DEFAULT_SAMPLE_RATE);
        soundTouch.setChannels(1);
        soundTouch.putSamples(new short[Task.EXTRAS_LIMIT_BYTES], 0, Task.EXTRAS_LIMIT_BYTES);
        System.out.println(soundTouch.numSamples());
        soundTouch.dispose();
    }
}
