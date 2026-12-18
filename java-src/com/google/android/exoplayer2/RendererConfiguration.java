package com.google.android.exoplayer2;

import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class RendererConfiguration {
    public static final RendererConfiguration DEFAULT = null;
    public final int tunnelingAudioSessionId;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/RendererConfiguration;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/RendererConfiguration;-><clinit>()V");
            safedk_RendererConfiguration_clinit_afaa9c45f1e5eee046b045ecdb2cd4bc();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/RendererConfiguration;-><clinit>()V");
        }
    }

    static void safedk_RendererConfiguration_clinit_afaa9c45f1e5eee046b045ecdb2cd4bc() {
        DEFAULT = new RendererConfiguration(0);
    }

    public RendererConfiguration(int tunnelingAudioSessionId) {
        this.tunnelingAudioSessionId = tunnelingAudioSessionId;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RendererConfiguration other = (RendererConfiguration) obj;
        return this.tunnelingAudioSessionId == other.tunnelingAudioSessionId;
    }

    public int hashCode() {
        return this.tunnelingAudioSessionId;
    }
}
