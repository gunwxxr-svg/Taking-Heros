package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ExoPlaybackException extends Exception {
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    public final int rendererIndex;
    public final int type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ExoPlaybackException(int type, String message, Throwable cause, int rendererIndex) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(type, message, cause, rendererIndex, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;I)V");
    }

    public static ExoPlaybackException createForRenderer(Exception cause, int rendererIndex) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;I)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (ExoPlaybackException) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/ExoPlaybackException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;I)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        ExoPlaybackException exoPlaybackExceptionSafedk_ExoPlaybackException_createForRenderer_681a5e69e28aa5bb1a6b2465f3f9911f = safedk_ExoPlaybackException_createForRenderer_681a5e69e28aa5bb1a6b2465f3f9911f(cause, rendererIndex);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;->createForRenderer(Ljava/lang/Exception;I)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        return exoPlaybackExceptionSafedk_ExoPlaybackException_createForRenderer_681a5e69e28aa5bb1a6b2465f3f9911f;
    }

    public static ExoPlaybackException createForSource(IOException cause) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;->createForSource(Ljava/io/IOException;)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (ExoPlaybackException) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/ExoPlaybackException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlaybackException;->createForSource(Ljava/io/IOException;)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        ExoPlaybackException exoPlaybackExceptionSafedk_ExoPlaybackException_createForSource_4b590148ec13611f2077d14931f1971d = safedk_ExoPlaybackException_createForSource_4b590148ec13611f2077d14931f1971d(cause);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;->createForSource(Ljava/io/IOException;)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        return exoPlaybackExceptionSafedk_ExoPlaybackException_createForSource_4b590148ec13611f2077d14931f1971d;
    }

    static ExoPlaybackException createForUnexpected(RuntimeException cause) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;->createForUnexpected(Ljava/lang/RuntimeException;)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (ExoPlaybackException) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/ExoPlaybackException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlaybackException;->createForUnexpected(Ljava/lang/RuntimeException;)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        ExoPlaybackException exoPlaybackExceptionSafedk_ExoPlaybackException_createForUnexpected_c5bcabaeb27278abc4c71d9c5c908e2f = safedk_ExoPlaybackException_createForUnexpected_c5bcabaeb27278abc4c71d9c5c908e2f(cause);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;->createForUnexpected(Ljava/lang/RuntimeException;)Lcom/google/android/exoplayer2/ExoPlaybackException;");
        return exoPlaybackExceptionSafedk_ExoPlaybackException_createForUnexpected_c5bcabaeb27278abc4c71d9c5c908e2f;
    }

    public Exception getRendererException() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;->getRendererException()Ljava/lang/Exception;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (Exception) DexBridge.generateEmptyObject("Ljava/lang/Exception;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlaybackException;->getRendererException()Ljava/lang/Exception;");
        Exception excSafedk_ExoPlaybackException_getRendererException_6fa3f0b7837d1cc95c5386f3159d490b = safedk_ExoPlaybackException_getRendererException_6fa3f0b7837d1cc95c5386f3159d490b();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;->getRendererException()Ljava/lang/Exception;");
        return excSafedk_ExoPlaybackException_getRendererException_6fa3f0b7837d1cc95c5386f3159d490b;
    }

    public IOException getSourceException() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;->getSourceException()Ljava/io/IOException;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (IOException) DexBridge.generateEmptyObject("Ljava/io/IOException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlaybackException;->getSourceException()Ljava/io/IOException;");
        IOException iOExceptionSafedk_ExoPlaybackException_getSourceException_7a2033ee38774da48d1a481ec2278788 = safedk_ExoPlaybackException_getSourceException_7a2033ee38774da48d1a481ec2278788();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;->getSourceException()Ljava/io/IOException;");
        return iOExceptionSafedk_ExoPlaybackException_getSourceException_7a2033ee38774da48d1a481ec2278788;
    }

    public RuntimeException getUnexpectedException() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;->getUnexpectedException()Ljava/lang/RuntimeException;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (RuntimeException) DexBridge.generateEmptyObject("Ljava/lang/RuntimeException;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ExoPlaybackException;->getUnexpectedException()Ljava/lang/RuntimeException;");
        RuntimeException runtimeExceptionSafedk_ExoPlaybackException_getUnexpectedException_8981350ec90420f1c6a52429d76ff72e = safedk_ExoPlaybackException_getUnexpectedException_8981350ec90420f1c6a52429d76ff72e();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ExoPlaybackException;->getUnexpectedException()Ljava/lang/RuntimeException;");
        return runtimeExceptionSafedk_ExoPlaybackException_getUnexpectedException_8981350ec90420f1c6a52429d76ff72e;
    }

    public static ExoPlaybackException safedk_ExoPlaybackException_createForRenderer_681a5e69e28aa5bb1a6b2465f3f9911f(Exception p0, int p1) {
        return new ExoPlaybackException(1, null, p0, p1);
    }

    public static ExoPlaybackException safedk_ExoPlaybackException_createForSource_4b590148ec13611f2077d14931f1971d(IOException p0) {
        return new ExoPlaybackException(0, null, p0, -1);
    }

    static ExoPlaybackException safedk_ExoPlaybackException_createForUnexpected_c5bcabaeb27278abc4c71d9c5c908e2f(RuntimeException p0) {
        return new ExoPlaybackException(2, null, p0, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ExoPlaybackException(int p1, String p2, Throwable p3, int p4, StartTimeStats p5) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ExoPlaybackException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ExoPlaybackException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;I)V")) {
            return;
        }
        super(p2, p3);
        this.type = p1;
        this.rendererIndex = p4;
    }

    public IOException safedk_ExoPlaybackException_getSourceException_7a2033ee38774da48d1a481ec2278788() {
        Assertions.checkState(this.type == 0);
        return (IOException) getCause();
    }

    public Exception safedk_ExoPlaybackException_getRendererException_6fa3f0b7837d1cc95c5386f3159d490b() {
        Assertions.checkState(this.type == 1);
        return (Exception) getCause();
    }

    public RuntimeException safedk_ExoPlaybackException_getUnexpectedException_8981350ec90420f1c6a52429d76ff72e() {
        Assertions.checkState(this.type == 2);
        return (RuntimeException) getCause();
    }
}
