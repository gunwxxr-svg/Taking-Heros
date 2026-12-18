package com.ironsource.mediationsdk.logger;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class IronSourceLogger {
    int mDebugLevel;
    private String mLoggerName;

    public abstract void log(IronSourceTag ironSourceTag, String str, int i);

    public abstract void logException(IronSourceTag ironSourceTag, String str, Throwable th);

    IronSourceLogger(String loggerName) {
        this.mLoggerName = loggerName;
        this.mDebugLevel = 0;
    }

    IronSourceLogger(String loggerName, int debugLevel) {
        this.mLoggerName = loggerName;
        this.mDebugLevel = debugLevel;
    }

    String getLoggerName() {
        return this.mLoggerName;
    }

    int getDebugLevel() {
        return this.mDebugLevel;
    }

    public void setDebugLevel(int debugLevel) {
        this.mDebugLevel = debugLevel;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof IronSourceLogger)) {
            return false;
        }
        IronSourceLogger otherLogger = (IronSourceLogger) other;
        return this.mLoggerName != null && this.mLoggerName.equals(otherLogger.mLoggerName);
    }

    public class IronSourceLogLevel {
        public static final int ERROR = 3;
        public static final int INFO = 1;
        public static final int VERBOSE = 0;
        public static final int WARNING = 2;

        public IronSourceLogLevel() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class IronSourceTag {
        private static final /* synthetic */ IronSourceTag[] $VALUES = null;
        public static final IronSourceTag ADAPTER_API = null;
        public static final IronSourceTag ADAPTER_CALLBACK = null;
        public static final IronSourceTag API = null;
        public static final IronSourceTag CALLBACK = null;
        public static final IronSourceTag EVENT = null;
        public static final IronSourceTag INTERNAL = null;
        public static final IronSourceTag NATIVE = null;
        public static final IronSourceTag NETWORK = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;-><clinit>()V");
            safedk_IronSourceLogger$IronSourceTag_clinit_4d90ded6527ee9e5b3e2a0c383380ba6();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/logger/IronSourceLogger$IronSourceTag;-><clinit>()V");
        }

        private IronSourceTag(String str, int i) {
            super(str, i);
        }

        public static IronSourceTag valueOf(String name) {
            return (IronSourceTag) Enum.valueOf(IronSourceTag.class, name);
        }

        public static IronSourceTag[] values() {
            return (IronSourceTag[]) $VALUES.clone();
        }

        static void safedk_IronSourceLogger$IronSourceTag_clinit_4d90ded6527ee9e5b3e2a0c383380ba6() {
            API = new IronSourceTag("API", 0);
            ADAPTER_API = new IronSourceTag("ADAPTER_API", 1);
            CALLBACK = new IronSourceTag("CALLBACK", 2);
            ADAPTER_CALLBACK = new IronSourceTag("ADAPTER_CALLBACK", 3);
            NETWORK = new IronSourceTag("NETWORK", 4);
            INTERNAL = new IronSourceTag("INTERNAL", 5);
            NATIVE = new IronSourceTag("NATIVE", 6);
            EVENT = new IronSourceTag("EVENT", 7);
            $VALUES = new IronSourceTag[]{API, ADAPTER_API, CALLBACK, ADAPTER_CALLBACK, NETWORK, INTERNAL, NATIVE, EVENT};
        }
    }
}
