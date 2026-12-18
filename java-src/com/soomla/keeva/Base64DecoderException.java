package com.soomla.keeva;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class Base64DecoderException extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public Base64DecoderException() {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/Base64DecoderException;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/soomla/keeva/Base64DecoderException;-><init>()V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Base64DecoderException(String s) {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/Base64DecoderException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(s, startTimeStats);
        startTimeStats.stopMeasure("Lcom/soomla/keeva/Base64DecoderException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Base64DecoderException(StartTimeStats p1) {
        super("SafeDK: SDK com.soomla has been disabled");
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/Base64DecoderException;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/keeva/Base64DecoderException;-><init>()V")) {
            return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Base64DecoderException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.soomla has been disabled");
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/Base64DecoderException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/keeva/Base64DecoderException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
