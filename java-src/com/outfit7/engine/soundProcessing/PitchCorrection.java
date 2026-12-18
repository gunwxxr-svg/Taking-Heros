package com.outfit7.engine.soundProcessing;

import com.outfit7.soundtouch.ShortArray;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PitchCorrection {
    private boolean alreadyDone;
    private int pitchSemiTones;
    private int sampleSize;
    private int soundLength;
    private List<Integer> soundLengths;
    private SoundProcessing soundProcessing;
    private List<short[]> sounds;
    private boolean usePitchCorrection;

    public PitchCorrection(SoundProcessing soundProcessing) {
        this.usePitchCorrection = true;
        this.soundProcessing = soundProcessing;
        this.pitchSemiTones = soundProcessing.getSoundProcessingSettings().getAdaptivePitchMale();
        this.usePitchCorrection = soundProcessing.getSoundProcessingSettings().isUsePitchCorrection();
    }

    public void reset() {
        this.sounds = new LinkedList();
        this.soundLengths = new LinkedList();
        this.soundLength = 0;
        this.sampleSize = this.soundProcessing.sampleRate / 2;
        this.alreadyDone = false;
    }

    public boolean handlePitchCorrection(short[] sound, int soundLength) {
        if (this.alreadyDone || !this.usePitchCorrection) {
            return false;
        }
        short[] inSamples = new short[soundLength];
        System.arraycopy(sound, 0, inSamples, 0, soundLength);
        this.sounds.add(inSamples);
        this.soundLengths.add(Integer.valueOf(soundLength));
        this.soundLength += soundLength;
        if (this.soundLength < this.sampleSize) {
            return true;
        }
        this.alreadyDone = true;
        short[] sa = new short[this.soundLength];
        int offset = 0;
        for (int i = 0; i < this.sounds.size(); i++) {
            System.arraycopy(this.sounds.get(i), 0, sa, offset, this.soundLengths.get(i).intValue());
            offset += this.soundLengths.get(i).intValue();
        }
        int freq = findF0(sa, sa.length);
        int pitch = this.soundProcessing.getSoundProcessingSettings().getAdaptivePitchMale();
        if (freq > 300) {
            pitch = this.soundProcessing.getSoundProcessingSettings().getAdaptivePitchFemale();
        }
        if (this.pitchSemiTones != pitch) {
            this.pitchSemiTones = pitch;
            this.soundProcessing.mSoundTouch.setPitchSemiTones(pitch);
        }
        ShortArray b = new ShortArray(sa.length);
        for (int j = 0; j < sa.length; j++) {
            b.setitem(j, sa[j]);
        }
        this.soundProcessing.mSoundTouch.putSamples(b.cast(), sa.length);
        this.soundProcessing.updateOrigSnd(sa, sa.length);
        b.delete();
        return true;
    }

    private int findF0(short[] samples, int nSamples) {
        int dMin = this.soundProcessing.sampleRate / 400;
        int dMax = this.soundProcessing.sampleRate / 80;
        float mina = -1.0f;
        int mind = 0;
        for (int d = dMax; d > dMin; d--) {
            float a = 0.0f;
            for (int x = 0; x < nSamples - d; x++) {
                int u = samples[x] - samples[x + d];
                if (u < 0) {
                    u = -u;
                }
                a += u;
            }
            float a2 = a / (nSamples - d);
            if (a2 < mina || mina < 0.0f) {
                mina = a2;
                mind = d;
            }
        }
        if (mind <= 0) {
            return 0;
        }
        int f0 = this.soundProcessing.sampleRate / mind;
        return f0;
    }

    public boolean isUsePitchCorrection() {
        return this.usePitchCorrection;
    }

    public void setUsePitchCorrection(boolean usePitchCorrection) {
        this.usePitchCorrection = usePitchCorrection;
    }
}
