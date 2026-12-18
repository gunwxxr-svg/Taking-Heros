package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final Uri uri;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnrecognizedInputFormatException(String message, Uri uri) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/UnrecognizedInputFormatException;-><init>(Ljava/lang/String;Landroid/net/Uri;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(message, uri, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/UnrecognizedInputFormatException;-><init>(Ljava/lang/String;Landroid/net/Uri;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private UnrecognizedInputFormatException(String p1, Uri p2, StartTimeStats p3) {
        super("SafeDK: SDK com.google.android.exoplayer has been disabled");
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/UnrecognizedInputFormatException;-><init>(Ljava/lang/String;Landroid/net/Uri;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/source/UnrecognizedInputFormatException;-><init>(Ljava/lang/String;Landroid/net/Uri;)V")) {
        } else {
            super(p1);
            this.uri = p2;
        }
    }
}
