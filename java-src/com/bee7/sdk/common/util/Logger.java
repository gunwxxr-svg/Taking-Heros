package com.bee7.sdk.common.util;

import android.util.Log;
import com.bee7.sdk.common.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.text.MessageFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class Logger implements NonObfuscatable {
    private static Level level;

    static {
        com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/Logger;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Logger;-><clinit>()V");
            safedk_Logger_clinit_0c0a30a77265f64f744838255876aff5();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Logger;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Level {
        private static final /* synthetic */ Level[] $VALUES = null;
        public static final Level DEBUG = null;
        public static final Level ERROR = null;
        public static final Level INFO = null;
        public static final Level WARN = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/Logger$Level;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Logger$Level;-><clinit>()V");
            safedk_Logger$Level_clinit_2d25c61b9cdc75b8549af8984f2bc1e7();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Logger$Level;-><clinit>()V");
        }

        private Level(String str, int i) {
            super(str, i);
        }

        public static Level valueOf(String name) {
            return (Level) Enum.valueOf(Level.class, name);
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }

        static void safedk_Logger$Level_clinit_2d25c61b9cdc75b8549af8984f2bc1e7() {
            DEBUG = new Level("DEBUG", 0);
            INFO = new Level("INFO", 1);
            WARN = new Level("WARN", 2);
            ERROR = new Level("ERROR", 3);
            $VALUES = new Level[]{DEBUG, INFO, WARN, ERROR};
        }
    }

    public static void debug(String tag, String format, Object... args) {
        log(tag, Level.DEBUG, null, format, args);
    }

    public static void debug(String tag, Throwable t, String format, Object... args) {
        log(tag, Level.DEBUG, t, format, args);
    }

    public static void info(String tag, String format, Object... args) {
        log(tag, Level.INFO, null, format, args);
    }

    public static void info(String tag, Throwable t, String format, Object... args) {
        log(tag, Level.INFO, t, format, args);
    }

    public static void warn(String tag, String format, Object... args) {
        log(tag, Level.WARN, null, format, args);
    }

    public static void warn(String tag, Throwable t, String format, Object... args) {
        log(tag, Level.WARN, t, format, args);
    }

    public static void error(String tag, String format, Object... args) {
        log(tag, Level.ERROR, null, format, args);
    }

    public static void error(String tag, Throwable t, String format, Object... args) {
        log(tag, Level.ERROR, t, format, args);
    }

    static void safedk_Logger_clinit_0c0a30a77265f64f744838255876aff5() {
        level = Level.INFO;
    }

    public static Level getLevel() {
        return level;
    }

    public static void setLevel(Level level2) {
        level = level2;
    }

    public static boolean isDebugLevel() {
        return getLevel() == Level.DEBUG;
    }

    public static boolean isInfoLevel() {
        return getLevel().ordinal() <= Level.INFO.ordinal();
    }

    public static boolean isWarnLevel() {
        return getLevel().ordinal() <= Level.WARN.ordinal();
    }

    private static void log(String tag, Level level2, Throwable t, String format, Object... args) {
        if (level2.ordinal() >= getLevel().ordinal()) {
            String msg = MessageFormat.format(format, args);
            switch (AnonymousClass1.$SwitchMap$com$bee7$sdk$common$util$Logger$Level[level2.ordinal()]) {
                case 1:
                    if (t != null) {
                        Log.d(tag, msg, t);
                    } else {
                        for (int i = 0; i <= msg.length() / 500; i++) {
                            int start = i * 500;
                            int end = (i + 1) * 500;
                            if (end > msg.length()) {
                                end = msg.length();
                            }
                            Log.v(tag, msg.substring(start, end));
                        }
                    }
                    break;
                case 2:
                    if (t != null) {
                        Log.i(tag, msg, t);
                    } else {
                        for (int i2 = 0; i2 <= msg.length() / 500; i2++) {
                            int start2 = i2 * 500;
                            int end2 = (i2 + 1) * 500;
                            if (end2 > msg.length()) {
                                end2 = msg.length();
                            }
                            Log.i(tag, msg.substring(start2, end2));
                        }
                    }
                    break;
                case 3:
                    if (t != null) {
                        Log.w(tag, msg, t);
                    } else {
                        for (int i3 = 0; i3 <= msg.length() / 500; i3++) {
                            int start3 = i3 * 500;
                            int end3 = (i3 + 1) * 500;
                            if (end3 > msg.length()) {
                                end3 = msg.length();
                            }
                            Log.w(tag, msg.substring(start3, end3));
                        }
                    }
                    break;
                case 4:
                    if (t != null) {
                        Log.e(tag, msg, t);
                    } else {
                        for (int i4 = 0; i4 <= msg.length() / 500; i4++) {
                            int start4 = i4 * 500;
                            int end4 = (i4 + 1) * 500;
                            if (end4 > msg.length()) {
                                end4 = msg.length();
                            }
                            Log.e(tag, msg.substring(start4, end4));
                        }
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.bee7.sdk.common.util.Logger$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$common$util$Logger$Level = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/util/Logger$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/util/Logger$1;-><clinit>()V");
                safedk_Logger$1_clinit_8692f8ab68043dde950b251723e20c06();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/common/util/Logger$1;-><clinit>()V");
            }
        }

        static void safedk_Logger$1_clinit_8692f8ab68043dde950b251723e20c06() {
            $SwitchMap$com$bee7$sdk$common$util$Logger$Level = new int[Level.values().length];
            try {
                $SwitchMap$com$bee7$sdk$common$util$Logger$Level[Level.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$util$Logger$Level[Level.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$util$Logger$Level[Level.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$util$Logger$Level[Level.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private Logger() {
    }
}
