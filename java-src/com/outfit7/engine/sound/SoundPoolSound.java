package com.outfit7.engine.sound;

import android.media.SoundPool;

/* JADX INFO: loaded from: classes2.dex */
public class SoundPoolSound extends Speech {
    private int id;
    private SoundPool sp;
    private int streamID;

    public SoundPoolSound(int id, SoundPool sp) {
        this.id = id;
        this.sp = sp;
    }

    @Override // com.outfit7.engine.sound.Sound
    public SoundPoolSound newInstance() {
        return new SoundPoolSound(this.id, this.sp);
    }

    @Override // com.outfit7.engine.sound.Sound
    public synchronized void play() {
        this.streamID = this.sp.play(this.id, 1.0f, 1.0f, 1, 0, 1.0f);
    }

    @Override // com.outfit7.engine.sound.Sound
    public void stopPlaying() {
        if (this.streamID != 0) {
            this.sp.stop(this.streamID);
        }
    }
}
