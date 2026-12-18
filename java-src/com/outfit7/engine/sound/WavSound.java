package com.outfit7.engine.sound;

import com.outfit7.talkingfriends.TalkingFriendsApplication;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class WavSound extends Speech {
    private int refCnt;
    private ShortBuffer soundData;

    public WavSound(short[] sound) {
        if (sound != null) {
            this.speech = sound;
            this.nSamples = sound.length;
        }
    }

    public WavSound(ShortBuffer b) {
        this.soundData = b;
    }

    public WavSound(WavSound rhs) {
        this.soundData = rhs.soundData;
        this.speech = rhs.speech;
        this.nSamples = rhs.nSamples;
    }

    @Override // com.outfit7.engine.sound.Sound
    public synchronized void play() {
        loadSound();
        super.play();
        unloadSound();
    }

    @Override // com.outfit7.engine.sound.Sound
    public Sound adjustSamples(int skip) {
        this.adjustedSampleOffset = (TalkingFriendsApplication.sRate * skip) / 10;
        return this;
    }

    @Override // com.outfit7.engine.sound.Sound
    public synchronized short[] getSound() {
        short[] sound;
        loadSound();
        if (this.speech == null) {
            sound = new short[TalkingFriendsApplication.sRate / 10];
        } else {
            try {
                sound = super.getSound();
                unloadSound();
            } catch (Throwable th) {
                unloadSound();
                throw th;
            }
        }
        return sound;
    }

    private synchronized void unloadSound() {
        if (this.refCnt <= 0) {
            this.speech = null;
        }
    }

    synchronized void loadSound() {
        if (this.speech == null && this.soundData != null) {
            synchronized (this.soundData) {
                this.soundData.rewind();
                this.nSamples = this.soundData.capacity();
                this.speech = new short[this.nSamples];
                this.soundData.get(this.speech);
            }
        }
    }

    @Override // com.outfit7.engine.sound.Sound
    public synchronized void incRefCnt() {
        this.refCnt++;
    }

    @Override // com.outfit7.engine.sound.Sound
    public synchronized void decRefCnt() {
        this.refCnt--;
        unloadSound();
    }

    @Override // com.outfit7.engine.sound.Sound
    public WavSound newInstance() {
        return new WavSound(this);
    }

    @Override // com.outfit7.engine.sound.Sound
    public short[] getSoundSamples() {
        incRefCnt();
        try {
            loadSound();
            short[] samples = this.speech;
            return samples;
        } finally {
            decRefCnt();
        }
    }
}
