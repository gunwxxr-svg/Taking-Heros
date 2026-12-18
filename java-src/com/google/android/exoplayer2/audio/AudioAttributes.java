package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.support.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class AudioAttributes {
    public static final AudioAttributes DEFAULT = null;
    private android.media.AudioAttributes audioAttributesV21;
    public final int contentType;
    public final int flags;
    public final int usage;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioAttributes;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/audio/AudioAttributes;-><clinit>()V");
            safedk_AudioAttributes_clinit_9b5a09633c85a2462b1ccb3c789d8c1a();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/audio/AudioAttributes;-><clinit>()V");
        }
    }

    static void safedk_AudioAttributes_clinit_9b5a09633c85a2462b1ccb3c789d8c1a() {
        DEFAULT = new Builder().build();
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Builder {
        private int contentType = 0;
        private int flags = 0;
        private int usage = 1;

        public Builder setContentType(int contentType) {
            this.contentType = contentType;
            return this;
        }

        public Builder setFlags(int flags) {
            this.flags = flags;
            return this;
        }

        public Builder setUsage(int usage) {
            this.usage = usage;
            return this;
        }

        public AudioAttributes build() {
            return new AudioAttributes(this.contentType, this.flags, this.usage);
        }
    }

    private AudioAttributes(int contentType, int flags, int usage) {
        this.contentType = contentType;
        this.flags = flags;
        this.usage = usage;
    }

    @TargetApi(21)
    android.media.AudioAttributes getAudioAttributesV21() {
        if (this.audioAttributesV21 == null) {
            this.audioAttributesV21 = new android.media.AudioAttributes.Builder().setContentType(this.contentType).setFlags(this.flags).setUsage(this.usage).build();
        }
        return this.audioAttributesV21;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioAttributes other = (AudioAttributes) obj;
        return this.contentType == other.contentType && this.flags == other.flags && this.usage == other.usage;
    }

    public int hashCode() {
        int result = this.contentType + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return (((result * 31) + this.flags) * 31) + this.usage;
    }
}
