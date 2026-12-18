package com.outfit7.engine.sound;

import com.outfit7.superstars.SuperstarsSoundGenerator;
import com.outfit7.util.MultiLineDebugText;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class SuperstarSound extends Sound {
    public static final int DEFAULT_SAMPLE_RATE = 44100;
    private static final String TAG = SuperstarSound.class.getName();
    public static final Lock playLock = new ReentrantLock();
    public int beepIndex;
    private int playBeepAtEnd = Integer.MIN_VALUE;

    public SuperstarSound(short[] samples) {
        this.nSamples = samples.length;
        this.speech = samples;
    }

    @Override // com.outfit7.engine.sound.Sound
    protected void setSamplingRate() {
        this.sRate = DEFAULT_SAMPLE_RATE;
    }

    @Override // com.outfit7.engine.sound.Sound
    public Sound adjustSamples() {
        return this;
    }

    @Override // com.outfit7.engine.sound.Sound
    public Sound adjustSamples(int skip) {
        return adjustSamples();
    }

    public synchronized boolean isPlaying() {
        return this.nPlay > 0;
    }

    public void play(int beepIndex) {
        this.beepIndex = beepIndex;
        MultiLineDebugText.setDebugText("Started: #" + beepIndex);
        super.play();
    }

    @Override // com.outfit7.engine.sound.Sound
    public void stopPlaying() {
        MultiLineDebugText.setDebugText("Stopped: #" + this.beepIndex);
        super.stopPlaying();
        if (this.playBeepAtEnd != Integer.MIN_VALUE) {
            SuperstarsSoundGenerator.getInstance().playSound(SuperstarsSoundGenerator.ALL_DOLLS_DOMINANT_BEEP_ID);
        }
    }

    public void appendBeep(int beep) {
        this.playBeepAtEnd = beep;
    }
}
