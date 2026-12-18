package com.outfit7.talkingfriends.context;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.beans.BeansException;

/* JADX INFO: loaded from: classes2.dex */
public class BeanException extends BeansException {
    /* JADX WARN: Illegal instructions before constructor call */
    public BeanException(String msg) {
        Logger.d("SpringFramework|SafeDK: Execution> Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BeanException(String msg, Throwable cause) {
        Logger.d("SpringFramework|SafeDK: Execution> Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(msg, cause, startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BeanException(String p1, StartTimeStats p2) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BeanException(String p1, Throwable p2, StartTimeStats p3) {
        super("SafeDK: SDK org.springframework has been disabled");
        Logger.d("SpringFramework|SafeDK: Execution> Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.startMeasureIfSDKEnabled("org.springframework|Lcom/outfit7/talkingfriends/context/BeanException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V")) {
            super(p1, p2);
        }
    }
}
