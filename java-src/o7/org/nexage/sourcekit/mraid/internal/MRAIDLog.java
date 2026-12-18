package o7.org.nexage.sourcekit.mraid.internal;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MRAIDLog {
    private static final String TAG = Logger.createTag(MRAIDLog.class, "MRAID");
    private static LOG_LEVEL LEVEL = LOG_LEVEL.error;

    public enum LOG_LEVEL {
        verbose(1),
        debug(2),
        info(3),
        warning(4),
        error(5),
        none(6);

        private int value;

        LOG_LEVEL(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static void d(String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.debug.getValue()) {
            Logger.debug(TAG, msg);
        }
    }

    public static void e(String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.error.getValue()) {
            Logger.error(TAG, msg);
        }
    }

    public static void i(String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.info.getValue()) {
            Logger.info(TAG, msg);
        }
    }

    public static void v(String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.verbose.getValue()) {
            Logger.verbose(TAG, msg);
        }
    }

    public static void w(String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.warning.getValue()) {
            Logger.warning(TAG, msg);
        }
    }

    public static void d(String subTag, String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.debug.getValue()) {
            Logger.debug(TAG, Constants.RequestParameters.LEFT_BRACKETS + subTag + "] " + msg);
        }
    }

    public static void e(String subTag, String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.error.getValue()) {
            Logger.error(TAG, Constants.RequestParameters.LEFT_BRACKETS + subTag + "] " + msg);
        }
    }

    public static void i(String subTag, String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.info.getValue()) {
            Logger.info(TAG, Constants.RequestParameters.LEFT_BRACKETS + subTag + "] " + msg);
        }
    }

    public static void v(String subTag, String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.verbose.getValue()) {
            Logger.verbose(TAG, Constants.RequestParameters.LEFT_BRACKETS + subTag + "] " + msg);
        }
    }

    public static void w(String subTag, String msg) {
        if (LEVEL.getValue() <= LOG_LEVEL.warning.getValue()) {
            Logger.warning(TAG, Constants.RequestParameters.LEFT_BRACKETS + subTag + "] " + msg);
        }
    }

    public static void setLoggingLevel(LOG_LEVEL logLevel) {
        Logger.info(TAG, "Changing logging level from :%s. To:%s", LEVEL, logLevel);
        LEVEL = logLevel;
    }

    public static LOG_LEVEL getLoggingLevel() {
        return LEVEL;
    }
}
