package com.outfit7.engine.soundProcessing;

/* JADX INFO: loaded from: classes.dex */
public class SoundProcessingSettings {
    private int adaptivePitchFemale;
    private int adaptivePitchMale;
    private int soundTouchPitchSemiTones;
    private float soundTouchRateChange;
    private float soundTouchTempoChange;
    private boolean usePitchCorrection;

    public SoundProcessingSettings(int soundTouchPitchSemiTones, float soundTouchRateChange) {
        this(false, 0, 0, soundTouchPitchSemiTones, soundTouchRateChange, 0.0f);
    }

    public SoundProcessingSettings(boolean usePitchCorrection, int adaptivePitchMale, int adaptivePitchFemale, int soundTouchPitchSemiTones, float soundTouchRateChange, float soundTouchTempoChange) {
        this.usePitchCorrection = true;
        this.adaptivePitchMale = -4;
        this.adaptivePitchFemale = -8;
        this.soundTouchPitchSemiTones = 6;
        this.soundTouchRateChange = 15.0f;
        this.soundTouchTempoChange = 0.0f;
        this.usePitchCorrection = usePitchCorrection;
        this.adaptivePitchMale = adaptivePitchMale;
        this.adaptivePitchFemale = adaptivePitchFemale;
        this.soundTouchPitchSemiTones = soundTouchPitchSemiTones;
        this.soundTouchRateChange = soundTouchRateChange;
        this.soundTouchTempoChange = soundTouchTempoChange;
    }

    public int getAdaptivePitchMale() {
        return this.adaptivePitchMale;
    }

    public int getAdaptivePitchFemale() {
        return this.adaptivePitchFemale;
    }

    public int getSoundTouchPitchSemiTones() {
        return this.soundTouchPitchSemiTones;
    }

    public float getSoundTouchRateChange() {
        return this.soundTouchRateChange;
    }

    public boolean isUsePitchCorrection() {
        return this.usePitchCorrection;
    }

    public float getSoundTouchTempoChange() {
        return this.soundTouchTempoChange;
    }

    public void setSoundTouchTempoChange(float soundTouchTempoChange) {
        this.soundTouchTempoChange = soundTouchTempoChange;
    }
}
