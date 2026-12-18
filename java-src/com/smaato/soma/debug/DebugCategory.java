package com.smaato.soma.debug;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugCategory {
    private static final /* synthetic */ DebugCategory[] $VALUES = null;
    public static final DebugCategory DEBUG = null;
    public static final DebugCategory ERROR = null;
    public static final DebugCategory EXCEPTION = null;
    public static final DebugCategory INFO = null;
    public static final DebugCategory VERVOSE = null;
    public static final DebugCategory WARNING = null;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/debug/DebugCategory;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/debug/DebugCategory;-><clinit>()V");
        safedk_DebugCategory_clinit_ec51887f1b8bd8e6740ba50d6f9336a4();
        startTimeStats.stopMeasure("Lcom/smaato/soma/debug/DebugCategory;-><clinit>()V");
    }

    private DebugCategory(String str, int i) {
        super(str, i);
    }

    public static DebugCategory valueOf(String name) {
        return (DebugCategory) Enum.valueOf(DebugCategory.class, name);
    }

    public static DebugCategory[] values() {
        return (DebugCategory[]) $VALUES.clone();
    }

    static void safedk_DebugCategory_clinit_ec51887f1b8bd8e6740ba50d6f9336a4() {
        DEBUG = new DebugCategory("DEBUG", 0);
        ERROR = new DebugCategory("ERROR", 1);
        INFO = new DebugCategory("INFO", 2);
        VERVOSE = new DebugCategory("VERVOSE", 3);
        WARNING = new DebugCategory("WARNING", 4);
        EXCEPTION = new DebugCategory("EXCEPTION", 5);
        $VALUES = new DebugCategory[]{DEBUG, ERROR, INFO, VERVOSE, WARNING, EXCEPTION};
    }
}
