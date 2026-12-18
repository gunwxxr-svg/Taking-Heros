package com.outfit7.jpeg2avi;

/* JADX INFO: loaded from: classes3.dex */
public class AviAudio {
    int bits;
    int channels;
    int samplesPerSecond;

    public AviAudio() {
    }

    public AviAudio(int channels, int bits, int samplesPerSecond) {
        this.channels = channels;
        this.bits = bits;
        this.samplesPerSecond = samplesPerSecond;
    }

    public int getChannels() {
        return this.channels;
    }

    public void setChannels(int channels) {
        this.channels = channels;
    }

    public int getBits() {
        return this.bits;
    }

    public void setBits(int bits) {
        this.bits = bits;
    }

    public int getSamplesPerSecond() {
        return this.samplesPerSecond;
    }

    public void setSamplesPerSecond(int samplesPerSecond) {
        this.samplesPerSecond = samplesPerSecond;
    }
}
