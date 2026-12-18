package com.outfit7.funnetworks.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.AppConfig;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes.dex */
public class Logger {
    private static final int TAG_CANONICAL_NAME_SPLIT_INDEX = 2;
    private static volatile boolean logToFile;
    public static String tag = "foo";
    private static int logLevel = 2;
    private static final WritableLogger writableLogger = new WritableLogger();

    public static int getLogLevel() {
        return logLevel;
    }

    public static boolean isVerboseEnabled() {
        return logLevel <= 2;
    }

    public static boolean isDebugEnabled() {
        return logLevel <= 3;
    }

    public static boolean isInfoEnabled() {
        return logLevel <= 4;
    }

    public static boolean isWarningEnabled() {
        return logLevel <= 5;
    }

    public static boolean isErrorEnabled() {
        return logLevel <= 6;
    }

    public static boolean shouldLogToFile() {
        return logToFile;
    }

    public static synchronized void toggleWritableLogger(Context context, boolean enabled) {
        synchronized (Logger.class) {
            try {
                if (enabled) {
                    writableLogger.init(context);
                } else {
                    logToFile = false;
                }
                writableLogger.disable(enabled ? false : true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static WritableLogger getWritableLogger() {
        return writableLogger;
    }

    public static void verbose(String message) {
        if (isVerboseEnabled()) {
            doLog(2, null, message, null);
        }
    }

    public static void verbose(String tag2, String message) {
        if (isVerboseEnabled()) {
            doLog(2, tag2, message, null);
        }
    }

    public static void verbose(String tag2, String message, Throwable e) {
        if (isVerboseEnabled()) {
            doLog(2, tag2, message, new Object[]{e});
        }
    }

    public static void verbose(String message, Object param) {
        if (isVerboseEnabled()) {
            doLog(2, null, message, new Object[]{param});
        }
    }

    public static void verbose(String message, Object param1, Object param2) {
        if (isVerboseEnabled()) {
            doLog(2, null, message, new Object[]{param1, param2});
        }
    }

    public static void verbose(String message, Object... params) {
        if (isVerboseEnabled()) {
            doLog(2, null, message, params);
        }
    }

    public static void verbose(String tag2, String message, Object param) {
        if (isVerboseEnabled()) {
            doLog(2, tag2, message, new Object[]{param});
        }
    }

    public static void verbose(String tag2, String message, Object param1, Object param2) {
        if (isVerboseEnabled()) {
            doLog(2, tag2, message, new Object[]{param1, param2});
        }
    }

    public static void verbose(String tag2, String message, Object... params) {
        if (isVerboseEnabled()) {
            doLog(2, tag2, message, params);
        }
    }

    public static void debug(String message) {
        if (isDebugEnabled()) {
            doLog(3, null, message, null);
        }
    }

    public static void debug(String tag2, String message) {
        if (isDebugEnabled()) {
            doLog(3, tag2, message, null);
        }
    }

    public static void debug(String tag2, String message, Throwable e) {
        if (isDebugEnabled()) {
            doLog(3, tag2, message, new Object[]{e});
        }
    }

    public static void debug(String message, Object param) {
        if (isDebugEnabled()) {
            doLog(3, null, message, new Object[]{param});
        }
    }

    public static void debug(String message, Object param1, Object param2) {
        if (isDebugEnabled()) {
            doLog(3, null, message, new Object[]{param1, param2});
        }
    }

    public static void debug(String message, Object... params) {
        if (isDebugEnabled()) {
            doLog(3, null, message, params);
        }
    }

    public static void debug(String tag2, String message, Object param) {
        if (isDebugEnabled()) {
            doLog(3, tag2, message, new Object[]{param});
        }
    }

    public static void debug(String tag2, String message, Object param1, Object param2) {
        if (isDebugEnabled()) {
            doLog(3, tag2, message, new Object[]{param1, param2});
        }
    }

    public static void debug(String tag2, String message, Object... params) {
        if (isDebugEnabled()) {
            doLog(3, tag2, message, params);
        }
    }

    public static void info(String message) {
        if (isInfoEnabled()) {
            doLog(4, null, message, null);
        }
    }

    public static void info(String tag2, String message) {
        if (isInfoEnabled()) {
            doLog(4, tag2, message, null);
        }
    }

    public static void info(String tag2, String message, Throwable e) {
        if (isInfoEnabled()) {
            doLog(4, tag2, message, new Object[]{e});
        }
    }

    public static void info(String message, Object param) {
        if (isInfoEnabled()) {
            doLog(4, null, message, new Object[]{param});
        }
    }

    public static void info(String message, Object param1, Object param2) {
        if (isInfoEnabled()) {
            doLog(4, null, message, new Object[]{param1, param2});
        }
    }

    public static void info(String message, Object... params) {
        if (isInfoEnabled()) {
            doLog(4, null, message, params);
        }
    }

    public static void info(String tag2, String message, Object param) {
        if (isInfoEnabled()) {
            doLog(4, tag2, message, new Object[]{param});
        }
    }

    public static void info(String tag2, String message, Object param1, Object param2) {
        if (isInfoEnabled()) {
            doLog(4, tag2, message, new Object[]{param1, param2});
        }
    }

    public static void info(String tag2, String message, Object... params) {
        if (isInfoEnabled()) {
            doLog(4, tag2, message, params);
        }
    }

    public static void warning(String message) {
        if (isWarningEnabled()) {
            doLog(5, null, message, null);
        }
    }

    public static void warning(String tag2, String message) {
        if (isWarningEnabled()) {
            doLog(5, tag2, message, null);
        }
    }

    public static void warning(String tag2, String message, Throwable e) {
        if (isWarningEnabled()) {
            doLog(5, tag2, message, new Object[]{e});
        }
    }

    public static void warning(String message, Object param) {
        if (isWarningEnabled()) {
            doLog(5, null, message, new Object[]{param});
        }
    }

    public static void warning(String message, Object param1, Object param2) {
        if (isWarningEnabled()) {
            doLog(5, null, message, new Object[]{param1, param2});
        }
    }

    public static void warning(String message, Object... params) {
        if (isWarningEnabled()) {
            doLog(5, null, message, params);
        }
    }

    public static void warning(String tag2, String message, Object param) {
        if (isWarningEnabled()) {
            doLog(5, tag2, message, new Object[]{param});
        }
    }

    public static void warning(String tag2, String message, Object param1, Object param2) {
        if (isWarningEnabled()) {
            doLog(5, tag2, message, new Object[]{param1, param2});
        }
    }

    public static void warning(String tag2, String message, Object... params) {
        if (isWarningEnabled()) {
            doLog(5, tag2, message, params);
        }
    }

    public static void error(String message) {
        if (isErrorEnabled()) {
            doLog(6, null, message, null);
        }
    }

    public static void error(String tag2, String message) {
        if (isErrorEnabled()) {
            doLog(6, tag2, message, null);
        }
    }

    public static void error(String tag2, String message, Throwable e) {
        if (isErrorEnabled()) {
            doLog(6, tag2, message, new Object[]{e});
        }
    }

    public static void error(String message, Object param) {
        if (isErrorEnabled()) {
            doLog(6, null, message, new Object[]{param});
        }
    }

    public static void error(String message, Object param1, Object param2) {
        if (isErrorEnabled()) {
            doLog(6, null, message, new Object[]{param1, param2});
        }
    }

    public static void error(String message, Object... params) {
        if (isErrorEnabled()) {
            doLog(6, null, message, params);
        }
    }

    public static void error(String tag2, String message, Object param) {
        if (isErrorEnabled()) {
            doLog(6, tag2, message, new Object[]{param});
        }
    }

    public static void error(String tag2, String message, Object param1, Object param2) {
        if (isErrorEnabled()) {
            doLog(6, tag2, message, new Object[]{param1, param2});
        }
    }

    public static void error(String tag2, String message, Object... params) {
        if (isErrorEnabled()) {
            doLog(6, tag2, message, params);
        }
    }

    private static void doLog(int level, String tag2, String message, Object[] params) {
        Throwable throwable = extractThrowable(params);
        if (throwable != null) {
            params = trimParams(params);
        }
        String formattedMsg = "";
        if (message != null && params != null) {
            formattedMsg = String.format(message, params);
        } else if (message != null) {
            formattedMsg = message;
        }
        String msgWithTrace = formatTrace(formattedMsg);
        String finalTag = tag2 != null ? tag2 : formatTag();
        if (throwable == null) {
            androidLog(level, finalTag, msgWithTrace);
        } else {
            androidLog(level, finalTag, msgWithTrace, throwable);
        }
        if (logToFile) {
            writeToFile(tag2, msgWithTrace, throwable);
        }
    }

    private static void androidLog(int level, String finalTag, String msgWithTrace) {
        switch (level) {
            case 2:
                Log.v(finalTag, msgWithTrace);
                break;
            case 3:
                Log.d(finalTag, msgWithTrace);
                break;
            case 4:
                Log.i(finalTag, msgWithTrace);
                break;
            case 5:
                Log.w(finalTag, msgWithTrace);
                break;
            case 6:
                Log.e(finalTag, msgWithTrace);
                break;
        }
    }

    private static void androidLog(int level, String finalTag, String msgWithTrace, Throwable throwable) {
        switch (level) {
            case 2:
                Log.v(finalTag, msgWithTrace, throwable);
                break;
            case 3:
                Log.d(finalTag, msgWithTrace, throwable);
                break;
            case 4:
                Log.i(finalTag, msgWithTrace, throwable);
                break;
            case 5:
                Log.w(finalTag, msgWithTrace, throwable);
                break;
            case 6:
                Log.e(finalTag, msgWithTrace, throwable);
                break;
        }
    }

    private static Throwable extractThrowable(Object[] params) {
        if (params == null || params.length == 0) {
            return null;
        }
        Object last = params[params.length - 1];
        if (last instanceof Throwable) {
            return (Throwable) last;
        }
        return null;
    }

    private static Object[] trimParams(Object[] params) {
        if (params == null || params.length == 0) {
            throw new IllegalArgumentException("params is null or empty");
        }
        Object[] trimmedParams = new Object[params.length - 1];
        System.arraycopy(params, 0, trimmedParams, 0, trimmedParams.length);
        return trimmedParams;
    }

    private static String formatTrace(String message) {
        return formatTrace(message, 4);
    }

    private static String formatTrace(String message, int level) {
        Throwable throwable = new Throwable();
        StackTraceElement traceElement = throwable.getStackTrace()[Math.min(level, throwable.getStackTrace().length - 1)];
        return "[(" + traceElement.getFileName() + ":" + traceElement.getLineNumber() + "): " + traceElement.getMethodName() + "()]: " + message;
    }

    private static String formatTag() {
        return formatTag(tag);
    }

    private static String formatTag(String tag2) {
        return tag2 + ": " + Thread.currentThread().getName();
    }

    public static String createTag(Class clazz) {
        return createTag(clazz, null);
    }

    public static String createTag(Class clazz, String coreTagName) {
        if (AppConfig.RC) {
            return "";
        }
        String canonicalName = clazz.getCanonicalName();
        StringBuilder finalTag = new StringBuilder();
        if (canonicalName != null) {
            String[] canonicalNameSplit = canonicalName.split("\\.");
            if (canonicalNameSplit.length >= 2) {
                finalTag.append(Constants.RequestParameters.LEFT_BRACKETS);
                if (coreTagName == null) {
                    coreTagName = canonicalNameSplit[2];
                }
                finalTag.append(coreTagName);
                finalTag.append("]:");
            }
            finalTag.append(canonicalNameSplit[canonicalNameSplit.length - 1]);
        }
        return finalTag.toString();
    }

    private static Throwable formatStackTrace(int depth) {
        Throwable throwable = new Throwable();
        StackTraceElement[] traceElements = throwable.getStackTrace();
        int lenght = Math.min(depth, traceElements.length - 2);
        StackTraceElement[] stackTraceElements = new StackTraceElement[lenght];
        for (int i = 0; i < lenght; i++) {
            stackTraceElements[i] = traceElements[i + 2];
        }
        throwable.setStackTrace(stackTraceElements);
        return throwable;
    }

    public static void writeToFile(String tag2, String message) {
        writeToFile(tag2, message, null);
    }

    public static void writeToFile(String tag2, String message, Throwable exception) {
        writableLogger.writeToFile(tag2, message, exception);
    }

    public static boolean removeLogFile(File file) {
        return file.delete();
    }

    public static void setGlobalLogLevelToVerbose() {
        logLevel = 2;
    }

    public static void setGlobalLogLevelToDebug() {
        logLevel = 3;
    }

    public static void setGlobalLogLevelToInfo() {
        logLevel = 4;
    }

    public static void setGlobalLogLevelToWarning() {
        logLevel = 5;
    }

    public static void setGlobalLogLevelToError() {
        logLevel = 6;
    }

    public static void setGlobalLogLevelToAssert() {
        logLevel = 7;
    }

    public static void disableLogging() {
        logLevel = 8;
    }

    static class WritableLogger {
        private static final String TAG = WritableLogger.class.getSimpleName();
        private File externalStorageDir;
        private Date mDate;
        private volatile boolean mDisabled;
        private Handler mHandler;
        private volatile int mInited = -1;
        private File mLogFile;
        private SimpleDateFormat mSimpleDateFormat;

        public static int safedk_FileCopyUtils_copy_e7c763edb8010c91b1bfc0cbc1e75c71(File p0, File p1) throws IOException {
            com.safedk.android.utils.Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/File;Ljava/io/File;)I");
            if (!DexBridge.isSDKEnabled("org.springframework")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/File;Ljava/io/File;)I");
            int iCopy = FileCopyUtils.copy(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/File;Ljava/io/File;)I");
            return iCopy;
        }

        WritableLogger() {
        }

        public synchronized void init(final Context context) {
            if (this.mInited != -1) {
                Logger.warning(TAG, "Init has already been called, returning...");
            } else {
                this.mInited = 0;
                Logger.debug(TAG, "Initing WritableLogger");
                startWorkerThread();
                this.mHandler.post(new Runnable() { // from class: com.outfit7.funnetworks.util.Logger.WritableLogger.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String state = Environment.getExternalStorageState();
                            if ("mounted".equals(state)) {
                                File externalFilesDir = WritableLogger.this.getExternalFilesDir(context);
                                WritableLogger.this.mLogFile = new File(externalFilesDir, "o7logger.txt");
                                WritableLogger.this.createLogFile();
                                WritableLogger.this.mSimpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.SSS");
                                WritableLogger.this.mDate = new Date();
                                boolean unused = Logger.logToFile = true;
                                WritableLogger.this.mInited = 1;
                                int versionCode = Util.getVersionCode(context);
                                String versionName = Util.getVersionName(context);
                                String deviceName = Util.getDeviceName();
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "\n", null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "######################################################################", null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "##### Clean App Start: " + WritableLogger.this.mDate, null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "##### Version code: " + versionCode, null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "##### Version name: " + versionName, null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "##### Device name: " + deviceName, null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "##### Android version: " + Build.VERSION.SDK_INT, null);
                                WritableLogger.this.writeToFile(WritableLogger.TAG, "######################################################################\n", null);
                                return;
                            }
                            throw new IllegalStateException("External storage not mounted. Returning...");
                        } catch (Exception e) {
                            Logger.error(WritableLogger.TAG, "", (Throwable) e);
                            WritableLogger.this.mInited = -1;
                            boolean unused2 = Logger.logToFile = false;
                            WritableLogger.this.disable(true);
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void createLogFile() throws IOException {
            if (!this.mLogFile.exists()) {
                this.mLogFile.createNewFile();
            }
            if (Logger.isDebugEnabled()) {
                Logger.debug(TAG, "Logfile created at location: %s", (Object) this.mLogFile.getAbsolutePath());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public File getExternalFilesDir(Context context) {
            while (true) {
                File dir = context.getExternalFilesDir(null);
                if (dir == null) {
                    Logger.error(TAG, "Could not get context.getExternalFilesDir(null). Retrying...");
                    try {
                        Thread.sleep(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    this.externalStorageDir = dir;
                    return dir;
                }
            }
        }

        private void startWorkerThread() {
            if (this.mHandler != null) {
                Logger.warning(TAG, "handler thread already created, returning");
                return;
            }
            HandlerThread handlerThread = new HandlerThread("WritableLogger", 10);
            handlerThread.start();
            this.mHandler = new Handler(handlerThread.getLooper());
        }

        public synchronized void writeToFile(final String tag, final String message, final Throwable exception) {
            if (this.mInited != 1) {
                Logger.error(TAG, "Did you call Logger.enableWritableLogger()");
            } else {
                this.mHandler.post(new Runnable() { // from class: com.outfit7.funnetworks.util.Logger.WritableLogger.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (WritableLogger.this.mDisabled) {
                                Logger.debug(WritableLogger.TAG, "WritableLogger was disabled");
                                return;
                            }
                            WritableLogger.this.checkFileSize();
                            WritableLogger.this.mDate.setTime(System.currentTimeMillis());
                            String exceptionMsg = exception == null ? "" : Log.getStackTraceString(exception);
                            BufferedWriter buf = new BufferedWriter(new FileWriter(WritableLogger.this.mLogFile, true));
                            buf.append((CharSequence) (WritableLogger.this.mSimpleDateFormat.format(WritableLogger.this.mDate) + "  " + tag + ": " + message + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + exceptionMsg));
                            buf.newLine();
                            buf.close();
                        } catch (Exception e) {
                            Logger.error(WritableLogger.TAG, "WriteToFile() Write to o7logger.txt failed, disabling", (Throwable) e);
                            WritableLogger.this.disable(true);
                            boolean unused = Logger.logToFile = false;
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void checkFileSize() {
            if (this.mLogFile.length() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID > 5120 && this.externalStorageDir != null) {
                try {
                    File logFileTemp = new File(this.externalStorageDir, "o7loggerTemp.txt");
                    logFileTemp.delete();
                    LineNumberReader lnr = new LineNumberReader(new FileReader(this.mLogFile));
                    lnr.skip(Long.MAX_VALUE);
                    lnr.close();
                    int nrOfLinesInFile = lnr.getLineNumber() + 1;
                    int lineCounter = 0;
                    BufferedReader reader = new BufferedReader(new FileReader(this.mLogFile));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(logFileTemp, true));
                    while (true) {
                        String currentLine = reader.readLine();
                        if (currentLine != null) {
                            if (lineCounter > nrOfLinesInFile / 2) {
                                writer.append((CharSequence) currentLine);
                                writer.newLine();
                            }
                            lineCounter++;
                        } else {
                            writer.close();
                            reader.close();
                            safedk_FileCopyUtils_copy_e7c763edb8010c91b1bfc0cbc1e75c71(logFileTemp, this.mLogFile);
                            return;
                        }
                    }
                } catch (FileNotFoundException e) {
                    Logger.debug(TAG, "checkFileSize exception", (Throwable) e);
                } catch (IOException e2) {
                    Logger.debug(TAG, "checkFileSize exception", (Throwable) e2);
                }
            }
        }

        public void disable(boolean disabled) {
            this.mDisabled = disabled;
        }

        public File getWritableLogFile() {
            return this.mLogFile;
        }
    }
}
