package com.unity3d.ads.log;

import android.util.Log;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceLog {
    private static boolean FORCE_DEBUG_LOG = false;
    public static final int LOGLEVEL_DEBUG = 8;
    private static final int LOGLEVEL_ERROR = 1;
    public static final int LOGLEVEL_INFO = 4;
    private static final int LOGLEVEL_WARNING = 2;
    private static boolean LOG_DEBUG = false;
    private static boolean LOG_ERROR = false;
    private static boolean LOG_INFO = false;
    private static boolean LOG_WARNING = false;
    private static final int MAX_DEBUG_MSG_LENGTH = 3072;
    private static final HashMap<UnityAdsLogLevel, DeviceLogLevel> _deviceLogLevel = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/log/DeviceLog;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/log/DeviceLog;-><clinit>()V");
            safedk_DeviceLog_clinit_42fda7a0dcf27765f8337f8f06dc9625();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/log/DeviceLog;-><clinit>()V");
        }
    }

    static void safedk_DeviceLog_clinit_42fda7a0dcf27765f8337f8f06dc9625() {
        LOG_ERROR = true;
        LOG_WARNING = true;
        LOG_INFO = true;
        LOG_DEBUG = true;
        FORCE_DEBUG_LOG = false;
        _deviceLogLevel = new HashMap<>();
        if (_deviceLogLevel.size() == 0) {
            _deviceLogLevel.put(UnityAdsLogLevel.INFO, new DeviceLogLevel("i"));
            _deviceLogLevel.put(UnityAdsLogLevel.DEBUG, new DeviceLogLevel("d"));
            _deviceLogLevel.put(UnityAdsLogLevel.WARNING, new DeviceLogLevel(i.WIDTH));
            _deviceLogLevel.put(UnityAdsLogLevel.ERROR, new DeviceLogLevel("e"));
        }
        File forceDebugMode = new File("/data/local/tmp/UnityAdsForceDebugMode");
        if (UnityAdsFilesBridge.fileExists(forceDebugMode)) {
            FORCE_DEBUG_LOG = true;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class UnityAdsLogLevel {
        private static final /* synthetic */ UnityAdsLogLevel[] $VALUES = null;
        public static final UnityAdsLogLevel DEBUG = null;
        public static final UnityAdsLogLevel ERROR = null;
        public static final UnityAdsLogLevel INFO = null;
        public static final UnityAdsLogLevel WARNING = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/log/DeviceLog$UnityAdsLogLevel;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/log/DeviceLog$UnityAdsLogLevel;-><clinit>()V");
            safedk_DeviceLog$UnityAdsLogLevel_clinit_82cee8a1f0ee951977b7f96784087879();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/log/DeviceLog$UnityAdsLogLevel;-><clinit>()V");
        }

        private UnityAdsLogLevel(String str, int i) {
            super(str, i);
        }

        public static UnityAdsLogLevel valueOf(String name) {
            return (UnityAdsLogLevel) Enum.valueOf(UnityAdsLogLevel.class, name);
        }

        public static UnityAdsLogLevel[] values() {
            return (UnityAdsLogLevel[]) $VALUES.clone();
        }

        static void safedk_DeviceLog$UnityAdsLogLevel_clinit_82cee8a1f0ee951977b7f96784087879() {
            INFO = new UnityAdsLogLevel("INFO", 0);
            DEBUG = new UnityAdsLogLevel("DEBUG", 1);
            WARNING = new UnityAdsLogLevel("WARNING", 2);
            ERROR = new UnityAdsLogLevel("ERROR", 3);
            $VALUES = new UnityAdsLogLevel[]{INFO, DEBUG, WARNING, ERROR};
        }
    }

    public static void setLogLevel(int newLevel) {
        if (newLevel >= 8) {
            LOG_ERROR = true;
            LOG_WARNING = true;
            LOG_INFO = true;
            LOG_DEBUG = true;
            return;
        }
        if (newLevel >= 4) {
            LOG_ERROR = true;
            LOG_WARNING = true;
            LOG_INFO = true;
            LOG_DEBUG = false;
            return;
        }
        if (newLevel >= 2) {
            LOG_ERROR = true;
            LOG_WARNING = true;
            LOG_INFO = false;
            LOG_DEBUG = false;
            return;
        }
        if (newLevel >= 1) {
            LOG_ERROR = true;
            LOG_WARNING = false;
            LOG_INFO = false;
            LOG_DEBUG = false;
            return;
        }
        LOG_ERROR = false;
        LOG_WARNING = false;
        LOG_INFO = false;
        LOG_DEBUG = false;
    }

    public static void entered() {
        debug("ENTERED METHOD");
    }

    public static void info(String message) {
        write(UnityAdsLogLevel.INFO, checkMessage(message));
    }

    public static void info(String format, Object... args) {
        info(String.format(format, args));
    }

    public static void debug(String message) {
        if (LOG_DEBUG || FORCE_DEBUG_LOG) {
            if (message.length() > MAX_DEBUG_MSG_LENGTH) {
                debug(message.substring(0, MAX_DEBUG_MSG_LENGTH));
                if (message.length() < 30720) {
                    debug(message.substring(MAX_DEBUG_MSG_LENGTH));
                    return;
                }
                return;
            }
            write(UnityAdsLogLevel.DEBUG, checkMessage(message));
        }
    }

    public static void debug(String format, Object... args) {
        debug(String.format(format, args));
    }

    public static void warning(String message) {
        write(UnityAdsLogLevel.WARNING, checkMessage(message));
    }

    public static void warning(String format, Object... args) {
        warning(String.format(format, args));
    }

    public static void error(String message) {
        write(UnityAdsLogLevel.ERROR, checkMessage(message));
    }

    public static void exception(String message, Exception exception) {
        String finalMessage = message != null ? "" + message : "";
        if (exception != null) {
            finalMessage = finalMessage + ": " + exception.getMessage();
        }
        if (exception != null && exception.getCause() != null) {
            finalMessage = finalMessage + ": " + exception.getCause().getMessage();
        }
        write(UnityAdsLogLevel.ERROR, finalMessage);
    }

    public static void error(String format, Object... args) {
        error(String.format(format, args));
    }

    private static void write(UnityAdsLogLevel level, String message) {
        boolean logThisMessage = true;
        switch (AnonymousClass1.$SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel[level.ordinal()]) {
            case 1:
                logThisMessage = LOG_INFO;
                break;
            case 2:
                logThisMessage = LOG_DEBUG;
                break;
            case 3:
                logThisMessage = LOG_WARNING;
                break;
            case 4:
                logThisMessage = LOG_ERROR;
                break;
        }
        if (FORCE_DEBUG_LOG) {
            logThisMessage = true;
        }
        if (logThisMessage) {
            DeviceLogEntry logEntry = createLogEntry(level, message);
            writeToLog(logEntry);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.log.DeviceLog$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/log/DeviceLog$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/log/DeviceLog$1;-><clinit>()V");
                safedk_DeviceLog$1_clinit_68800f58e4e891773a9304ed40babce0();
                startTimeStats.stopMeasure("Lcom/unity3d/ads/log/DeviceLog$1;-><clinit>()V");
            }
        }

        static void safedk_DeviceLog$1_clinit_68800f58e4e891773a9304ed40babce0() {
            $SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel = new int[UnityAdsLogLevel.values().length];
            try {
                $SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$unity3d$ads$log$DeviceLog$UnityAdsLogLevel[UnityAdsLogLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private static String checkMessage(String message) {
        if (message == null || message.length() == 0) {
            return "DO NOT USE EMPTY MESSAGES, use DeviceLog.entered() instead";
        }
        return message;
    }

    private static DeviceLogLevel getLogLevel(UnityAdsLogLevel logLevel) {
        return _deviceLogLevel.get(logLevel);
    }

    private static DeviceLogEntry createLogEntry(UnityAdsLogLevel level, String message) {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        DeviceLogLevel logLevel = getLogLevel(level);
        if (logLevel == null) {
            return null;
        }
        boolean markedIndex = false;
        int callerIndex = 0;
        while (callerIndex < stack.length) {
            StackTraceElement e = stack[callerIndex];
            if (e.getClassName().equals(DeviceLog.class.getName())) {
                markedIndex = true;
            }
            if (!e.getClassName().equals(DeviceLog.class.getName()) && markedIndex) {
                break;
            }
            callerIndex++;
        }
        StackTraceElement e2 = null;
        if (callerIndex < stack.length) {
            e2 = stack[callerIndex];
        }
        if (e2 == null) {
            return null;
        }
        DeviceLogEntry logEntry = new DeviceLogEntry(logLevel, message, e2);
        return logEntry;
    }

    private static void writeToLog(DeviceLogEntry logEntry) {
        Method receivingMethod = null;
        if (logEntry != null && logEntry.getLogLevel() != null) {
            try {
                receivingMethod = Log.class.getMethod(logEntry.getLogLevel().getReceivingMethodName(), String.class, String.class);
            } catch (Exception e) {
                Log.e("UnityAds", "Writing to log failed!", e);
            }
            if (receivingMethod != null) {
                try {
                    receivingMethod.invoke(null, logEntry.getLogLevel().getLogTag(), logEntry.getParsedMessage());
                } catch (Exception e2) {
                    Log.e("UnityAds", "Writing to log failed!", e2);
                }
            }
        }
    }
}
