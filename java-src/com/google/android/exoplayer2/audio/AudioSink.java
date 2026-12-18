package com.google.android.exoplayer2.audio;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackParameters;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface AudioSink {
    public static final long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;

    public interface Listener {
        void onAudioSessionId(int i);

        void onPositionDiscontinuity();

        void onUnderrun(int i, long j, long j2);
    }

    void configure(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, int i6) throws ConfigurationException;

    void disableTunneling();

    void enableTunnelingV21(int i);

    long getCurrentPositionUs(boolean z);

    PlaybackParameters getPlaybackParameters();

    boolean handleBuffer(ByteBuffer byteBuffer, long j) throws WriteException, InitializationException;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEncodingSupported(int i);

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws WriteException;

    void release();

    void reset();

    void setAudioAttributes(AudioAttributes audioAttributes);

    void setAudioSessionId(int i);

    void setListener(Listener listener);

    PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters);

    void setVolume(float f);

    /* JADX INFO: loaded from: classes2.dex */
    public static final class ConfigurationException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public ConfigurationException(String message) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(message, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public ConfigurationException(Throwable cause) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(cause, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ConfigurationException(Throwable p1, StartTimeStats p2) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/Throwable;)V")) {
                super(p1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ConfigurationException(String p1, StartTimeStats p2) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;)V")) {
                super(p1);
            }
        }
    }

    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        /* JADX WARN: Illegal instructions before constructor call */
        public InitializationException(int audioTrackState, int sampleRate, int channelConfig, int bufferSize) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException;-><init>(IIII)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(audioTrackState, sampleRate, channelConfig, bufferSize, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException;-><init>(IIII)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private InitializationException(int p1, int p2, int p3, int p4, StartTimeStats p5) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException;-><init>(IIII)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/audio/AudioSink$InitializationException;-><init>(IIII)V")) {
            } else {
                super("AudioTrack init failed: " + p1 + ", Config(" + p2 + ", " + p3 + ", " + p4 + ")");
                this.audioTrackState = p1;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class WriteException extends Exception {
        public final int errorCode;

        /* JADX WARN: Illegal instructions before constructor call */
        public WriteException(int errorCode) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$WriteException;-><init>(I)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(errorCode, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/audio/AudioSink$WriteException;-><init>(I)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private WriteException(int p1, StartTimeStats p2) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/audio/AudioSink$WriteException;-><init>(I)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/audio/AudioSink$WriteException;-><init>(I)V")) {
            } else {
                super("AudioTrack write failed: " + p1);
                this.errorCode = p1;
            }
        }
    }
}
