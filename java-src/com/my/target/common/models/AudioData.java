package com.my.target.common.models;

import android.support.annotation.NonNull;
import com.my.target.ag;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioData extends ag<String> {
    private int bitrate;

    @NonNull
    public static AudioData newAudioData(@NonNull String audioUrl) {
        return new AudioData(audioUrl);
    }

    private AudioData(@NonNull String audioUrl) {
        super(audioUrl);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public void setBitrate(int bitrate) {
        this.bitrate = bitrate;
    }
}
