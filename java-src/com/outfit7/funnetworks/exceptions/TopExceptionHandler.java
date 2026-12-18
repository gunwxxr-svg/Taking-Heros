package com.outfit7.funnetworks.exceptions;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.method.ScrollingMovementMethod;
import android.widget.TextView;
import android.widget.Toast;
import com.outfit7.funnetworks.AppConfig;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.springframework.util.FileCopyUtils;

/* JADX INFO: loaded from: classes.dex */
public class TopExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final String ANDROID_LOG_FILE = "o7logger";
    private static final String ANR_TRACE_FILE = "O7traces";
    private static final String ENGINE_LOG_FILE = "O7AppLog";
    static final String ERROR_OBJECT_FILE_PATH = "exception.errorObject";
    private static final String REPORT_TYPE_ANR = "anr";
    private static final String REPORT_TYPE_EXCEPTION = "exception";
    static final String REPORT_TYPE_NON_FATAL_EXCEPTION = "non_fatal";
    private static final String STACKTRACE_FILE = "O7stacktrace";
    private static final String STARLITE_PREFERENCES = "starlite_global.preferences";
    public static final String TAG = TopExceptionHandler.class.getName();
    protected final Context context;
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;
    private final OnTopExceptionCallback onTopExceptionCallback;
    private String predefinedMail;
    protected Activity activity = null;
    String appId = null;
    String pid = null;
    private final String pathToStackTraceFile = getPathToApplicationDir() + STACKTRACE_FILE + ".txt";
    private final String pathToAnrTraceFile = getPathToApplicationDir() + ANR_TRACE_FILE + ".txt";

    public static int safedk_FileCopyUtils_copy_e7c763edb8010c91b1bfc0cbc1e75c71(File p0, File p1) throws IOException {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/File;Ljava/io/File;)I");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/File;Ljava/io/File;)I");
        int iCopy = FileCopyUtils.copy(p0, p1);
        startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/File;Ljava/io/File;)I");
        return iCopy;
    }

    public static void safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(String p0, Writer p1) throws IOException {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
            FileCopyUtils.copy(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/lang/String;Ljava/io/Writer;)V");
        }
    }

    public TopExceptionHandler(OnTopExceptionCallback onTopExceptionCallback, Context ctx) {
        this.context = ctx;
        this.onTopExceptionCallback = onTopExceptionCallback;
        if (this.defaultExceptionHandler == null) {
            this.defaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable exception) {
        try {
            com.outfit7.funnetworks.util.Logger.error(TAG, exception.getMessage(), exception);
            exception.printStackTrace();
            handleException(exception);
        } catch (Throwable t) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Unable to report exception", t);
        } finally {
            this.defaultExceptionHandler.uncaughtException(thread, exception);
        }
    }

    public void handleException(Throwable exception) throws Throwable {
        SharedPreferences prefs = this.context.getSharedPreferences("prefs", 0);
        String sendAnr = prefs.getString(GridManager.SEND_ANR_REPORT_ENABLED, "true");
        String sendError = prefs.getString(GridManager.SEND_ERROR_REPORT_ENABLED, "true");
        this.onTopExceptionCallback.safelyCloseAndFinish();
        if (isAnrException(exception)) {
            if (Boolean.parseBoolean(sendAnr) || !AppConfig.RC) {
                writeStackTraceToFileAndSendIt(exception, this.pathToAnrTraceFile, getStackTraceAsString(false, exception));
                return;
            }
            return;
        }
        if (Boolean.parseBoolean(sendError) || !AppConfig.RC) {
            writeStackTraceToFileAndSendIt(exception, this.pathToStackTraceFile, getStackTraceAsString(true, exception));
        }
    }

    public void writeStackTraceToFileAndSendIt(String stackTrace) throws Throwable {
        writeStackTraceToFileAndSendIt(null, this.pathToStackTraceFile, stackTrace);
    }

    private void writeStackTraceToFileAndSendIt(Throwable exception, String path, String stackTrace) throws Throwable {
        Throwable th;
        ErrorObject errorObject = new ErrorObject(this.context, stackTrace.split("\\r?\\n"), this.appId, this.pid);
        String stackTrace2 = "Timestamp\t: " + new Date() + "\n\n" + stackTrace;
        FileOutputStream trace = null;
        try {
            try {
                FileOutputStream trace2 = new FileOutputStream(path);
                try {
                    trace2.write(stackTrace2.getBytes());
                    trace2.flush();
                    if (trace2 != null) {
                        try {
                            trace2.close();
                        } catch (IOException e) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close stream", (Throwable) e);
                        }
                    }
                    String path2 = getPathToApplicationDir() + ERROR_OBJECT_FILE_PATH;
                    saveErrorObject(errorObject);
                    startSendingService(path2, errorObject.ts, isAnrException(exception) ? REPORT_TYPE_ANR : REPORT_TYPE_EXCEPTION);
                } catch (Exception e2) {
                    e = e2;
                    trace = trace2;
                    com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to write stacktrace to file", (Throwable) e);
                    if (trace != null) {
                        try {
                            trace.close();
                        } catch (IOException e3) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close stream", (Throwable) e3);
                        }
                    }
                    String path3 = getPathToApplicationDir() + ERROR_OBJECT_FILE_PATH;
                    saveErrorObject(errorObject);
                    startSendingService(path3, errorObject.ts, isAnrException(exception) ? REPORT_TYPE_ANR : REPORT_TYPE_EXCEPTION);
                } catch (Throwable th2) {
                    th = th2;
                    trace = trace2;
                    if (trace != null) {
                        try {
                            trace.close();
                        } catch (IOException e4) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close stream", (Throwable) e4);
                        }
                    }
                    String path4 = getPathToApplicationDir() + ERROR_OBJECT_FILE_PATH;
                    saveErrorObject(errorObject);
                    startSendingService(path4, errorObject.ts, isAnrException(exception) ? REPORT_TYPE_ANR : REPORT_TYPE_EXCEPTION);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    void startSendingService(String filePath, long timeStamp, String reportType) {
        ExceptionSenderService.enqueueWork(filePath, reportType, AppConfig.BUILD_VENDOR, timeStamp, this.context);
    }

    String getStackTraceAsString(boolean fromException, Throwable exception) {
        StringWriter sw = new StringWriter();
        if (fromException) {
            exception.printStackTrace(new PrintWriter(sw));
        } else {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                sw.append((CharSequence) "Thread: ").append((CharSequence) entry.getKey().getName()).append((CharSequence) "\n");
                for (StackTraceElement el : entry.getValue()) {
                    sw.append((CharSequence) "\t").append((CharSequence) el.toString()).append((CharSequence) "\n");
                }
            }
        }
        return sw.toString();
    }

    public void continueSendingError(boolean allowed) {
        continueSendingError(allowed, null);
    }

    public void continueSendingError(boolean allowed, String stackTrace) {
        if (allowed) {
            String[] logsPathArray = null;
            File[] logsFileArray = new File(this.context.getExternalFilesDir(null).getAbsolutePath()).listFiles();
            if (logsFileArray != null && logsFileArray.length > 0) {
                Arrays.sort(logsFileArray, new Comparator<File>() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.1
                    @Override // java.util.Comparator
                    public int compare(File f1, File f2) {
                        return Long.valueOf(f2.lastModified()).compareTo(Long.valueOf(f1.lastModified()));
                    }
                });
                List<String> logsPathList = new ArrayList<>();
                for (File file : logsFileArray) {
                    if (file.getName().contains(ENGINE_LOG_FILE)) {
                        logsPathList.add(file.getAbsolutePath());
                    }
                    if (file.getName().contains(STARLITE_PREFERENCES)) {
                        logsPathList.add(file.getAbsolutePath());
                    }
                }
                if (logsPathList.size() > 3) {
                    logsPathList = logsPathList.subList(0, 3);
                }
                logsPathArray = (String[]) logsPathList.toArray(new String[logsPathList.size()]);
            }
            sendLogs(this.predefinedMail, "Error report: " + getApplicationName(this.activity) + " - " + Util.getVersionName(this.activity), stackTrace != null ? getDeviceDetails(this.context) + "\n\n\nStack Trace:\n" + stackTrace : getDeviceDetails(this.context), logsPathArray, 0);
            return;
        }
        Toast.makeText(this.activity, "No permission to send logs!", 1).show();
    }

    public void checkAndShowStackTrace(Activity activity) {
        if (activity != null) {
            this.activity = activity;
        }
        if (!AppConfig.RC) {
            File stackTraceFile = new File(this.pathToStackTraceFile);
            if (!stackTraceFile.exists()) {
                stackTraceFile = new File(this.pathToAnrTraceFile);
                if (!stackTraceFile.exists()) {
                    return;
                }
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(stackTraceFile));
                StringBuffer report = new StringBuffer();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        report.append(line).append("\n");
                    }
                }
                if (activity != null) {
                    showStackTraceDialog(report);
                }
                bufferedReader.close();
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error("==889==", "", (Throwable) e);
            }
        }
    }

    private void showStackTraceDialog(final StringBuffer report) {
        TextView textView = new TextView(this.activity);
        textView.setTextSize(10.0f);
        textView.setPadding(10, 10, 10, 10);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        textView.setHorizontallyScrolling(true);
        textView.setVerticalScrollBarEnabled(true);
        textView.setText(report.toString());
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this.activity);
        alertDialog.setView(textView);
        alertDialog.setCancelable(true);
        alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                dialog.dismiss();
            }
        });
        alertDialog.setPositiveButton("Send log", new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TopExceptionHandler.this.continueSendingError(true, report.toString());
                dialog.dismiss();
            }
        });
        alertDialog.setNegativeButton("Delete log", new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TopExceptionHandler.this.deleteStackTraceFile(TopExceptionHandler.REPORT_TYPE_EXCEPTION);
                TopExceptionHandler.this.deleteStackTraceFile(TopExceptionHandler.REPORT_TYPE_ANR);
                dialog.dismiss();
            }
        });
        alertDialog.setNeutralButton("Keep log", new DialogInterface.OnClickListener() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        alertDialog.show();
    }

    public void sendLogs(String recipientEmail, String subject, String body, String[] attachmentPaths, int requestCode) {
        String[] attachmentsArray;
        com.outfit7.funnetworks.util.Logger.debug(TAG, "#Logs: Sending logs");
        List<String> logsList = new ArrayList<>();
        List<String> sharedPrefsList = new ArrayList<>();
        addLogToListIfExists(logsList, getNativeLogsPaths());
        addLogToListIfExists(logsList, attachmentPaths);
        addLogToListIfExists(sharedPrefsList, getPreferencesPaths());
        File logDir = new File(Util.getExternalFilesDir(this.context).getAbsolutePath() + File.separator + "sendLogs");
        Util.deleteRecursive(logDir);
        logDir.mkdirs();
        ListIterator<String> iterator = logsList.listIterator();
        while (iterator.hasNext()) {
            String logPath = iterator.next();
            File logFile = new File(logPath);
            File outFile = new File(logDir, logFile.getName());
            try {
                safedk_FileCopyUtils_copy_e7c763edb8010c91b1bfc0cbc1e75c71(logFile, outFile);
                String outFileAbsolutePath = outFile.getAbsolutePath();
                iterator.set(outFileAbsolutePath);
                com.outfit7.funnetworks.util.Logger.verbose(TAG, "#Logs: Attaching file: %s", (Object) outFileAbsolutePath);
            } catch (IOException e) {
                iterator.remove();
                com.outfit7.funnetworks.util.Logger.warning(TAG, "#Logs: Couldn't copy file '%s' to file '%s", logFile, outFile, e);
            }
        }
        List<String> compressedList = new ArrayList<>();
        String zipFileLogs = logDir.getAbsolutePath() + File.separator + "logs.zip";
        if (Util.zipFiles((String[]) logsList.toArray(new String[0]), zipFileLogs)) {
            compressedList.add(zipFileLogs);
        }
        String zipFilePrefs = logDir.getAbsolutePath() + File.separator + "shared_prefs.zip";
        if (Util.zipFiles((String[]) sharedPrefsList.toArray(new String[0]), zipFilePrefs)) {
            compressedList.add(zipFilePrefs);
        }
        if (compressedList.isEmpty()) {
            attachmentsArray = (String[]) logsList.toArray(new String[0]);
        } else {
            attachmentsArray = (String[]) compressedList.toArray(new String[0]);
        }
        ActionUtils.sendEmailWithFileAttachments(this.activity, recipientEmail, subject, body, attachmentsArray, requestCode);
    }

    private void addLogToListIfExists(List<String> arrayList, String[] arrayLogPaths) {
        if (arrayLogPaths != null) {
            for (String logPath : arrayLogPaths) {
                File logFile = new File(logPath);
                if (!arrayList.contains(logPath) && logFile.exists()) {
                    if (logFile.isDirectory()) {
                        for (File f : logFile.listFiles()) {
                            arrayList.add(f.getAbsolutePath());
                        }
                    } else {
                        arrayList.add(logPath);
                    }
                } else {
                    com.outfit7.funnetworks.util.Logger.debug(TAG, "#Logs: No log file found or already in the list: %s", (Object) logPath);
                }
            }
        }
    }

    private String[] getNativeLogsPaths() throws Throwable {
        File androidLog = getLog(ANDROID_LOG_FILE);
        File stackTraceLog = new File(this.pathToStackTraceFile);
        File anrLog = new File(this.pathToAnrTraceFile);
        File gridFile = new File(getPathToApplicationDir(), "grid.json");
        String gridFileAbsolutePath = gridFile.getAbsolutePath();
        try {
            gridFile.getParentFile().mkdirs();
            String grid = Util.retrieveData(this.activity, GridManager.FILE_JSON_RESPONSE_UNITY);
            safedk_FileCopyUtils_copy_e87aec785851954f3de7e879ea5a36c9(grid, new FileWriter(gridFile));
            com.outfit7.funnetworks.util.Logger.verbose(TAG, "#Logs: Grid data written to file: %s", (Object) gridFileAbsolutePath);
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.warning(TAG, "#Logs: Couldn't copy grid data to file", (Throwable) e);
        }
        return new String[]{androidLog.getAbsolutePath(), stackTraceLog.getAbsolutePath(), anrLog.getAbsolutePath(), gridFileAbsolutePath};
    }

    private String[] getPreferencesPaths() {
        List<String> list = new ArrayList<>();
        File prefsFolder = new File("/data/data/" + this.activity.getPackageName() + "/shared_prefs/");
        list.add(prefsFolder.getAbsolutePath());
        File dir = new File(getPathToApplicationDir());
        if (dir.exists() && !dir.isFile()) {
            File[] preferencesFileArray = dir.listFiles(new FilenameFilter() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.6
                @Override // java.io.FilenameFilter
                public boolean accept(File dir2, String filename) {
                    return filename.endsWith(".preferences");
                }
            });
            for (File file : preferencesFileArray) {
                list.add(file.getAbsolutePath());
            }
        }
        return (String[]) list.toArray(new String[0]);
    }

    private File getLog(final String logPrefix) {
        File[] logs;
        int numOfFiles;
        File dir = new File(getPathToApplicationDir());
        File log = new File(getPathToApplicationDir(), logPrefix + ".txt");
        if (dir.exists() && !dir.isFile() && (numOfFiles = (logs = dir.listFiles(new FilenameFilter() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.7
            @Override // java.io.FilenameFilter
            public boolean accept(File dir2, String filename) {
                return filename.startsWith(logPrefix);
            }
        })).length) > 0) {
            if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "unsorted: %s", (Object) Arrays.toString(logs));
            }
            Arrays.sort(logs, new Comparator<File>() { // from class: com.outfit7.funnetworks.exceptions.TopExceptionHandler.8
                @Override // java.util.Comparator
                public int compare(File lhs, File rhs) {
                    return lhs.lastModified() <= rhs.lastModified() ? -1 : 1;
                }
            });
            if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "sorted: %s", (Object) Arrays.toString(logs));
            }
            return logs[numOfFiles - 1];
        }
        return log;
    }

    private boolean isAnrException(Throwable exception) {
        return (exception == null || exception.getCause() == null || !(exception.getCause() instanceof ANRException)) ? false : true;
    }

    String getPathToApplicationDir() {
        File dir = this.context.getExternalFilesDir(null);
        if (dir != null && dir.exists()) {
            String path = dir.getAbsolutePath();
            return path + (path.endsWith("/") ? "" : "/");
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteStackTraceFile(String reportType) {
        try {
            if (reportType.equals(REPORT_TYPE_EXCEPTION)) {
                new File(this.pathToStackTraceFile).delete();
            } else if (reportType.equals(REPORT_TYPE_ANR)) {
                new File(this.pathToAnrTraceFile).delete();
            }
        } catch (Exception e) {
        }
    }

    public void setPredefinedMail(String predefinedMail) {
        this.predefinedMail = predefinedMail;
    }

    private String getApplicationName(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int stringId = applicationInfo.labelRes;
        return stringId == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(stringId);
    }

    private String getDeviceDetails(Context context) {
        return "Platform: Android-" + AppConfig.GAME_EXPORT_TYPE + "\nAppBuild: " + Util.getVersionName(context) + "\nDevice/OS: " + Build.MANUFACTURER + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Build.MODEL + "/Android " + Build.VERSION.RELEASE + "\nUiD" + Util.getUDID(context, true) + "\n\nPlease provide short description!";
    }

    public void setCrashReportingAppId(String appId) {
        this.appId = appId;
    }

    public void setPlayerId(String pid) {
        this.pid = pid;
    }

    void saveErrorObject(ErrorObject errorObject) throws Throwable {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Saving error object");
        String filePath = getPathToApplicationDir() + ERROR_OBJECT_FILE_PATH;
        BufferedWriter writer = null;
        FileLock lock = null;
        FileOutputStream outputStream = null;
        try {
            try {
                String payload = Util.ObjToJSONString(errorObject);
                FileOutputStream outputStream2 = new FileOutputStream(filePath);
                try {
                    lock = outputStream2.getChannel().lock();
                    BufferedWriter writer2 = new BufferedWriter(new OutputStreamWriter(outputStream2));
                    try {
                        writer2.write(payload);
                        writer2.flush();
                        outputStream2.getFD().sync();
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock for exception file", (Throwable) e);
                            }
                        }
                        if (writer2 != null) {
                            try {
                                writer2.close();
                            } catch (IOException e2) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close writer for exception file", (Throwable) e2);
                            }
                        }
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e3) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close writer for exception file", (Throwable) e3);
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        outputStream = outputStream2;
                        writer = writer2;
                        com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to save exception", (Throwable) e);
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e5) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock for exception file", (Throwable) e5);
                            }
                        }
                        if (writer != null) {
                            try {
                                writer.close();
                            } catch (IOException e6) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close writer for exception file", (Throwable) e6);
                            }
                        }
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e7) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close writer for exception file", (Throwable) e7);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        outputStream = outputStream2;
                        writer = writer2;
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (IOException e8) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock for exception file", (Throwable) e8);
                            }
                        }
                        if (writer != null) {
                            try {
                                writer.close();
                            } catch (IOException e9) {
                                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close writer for exception file", (Throwable) e9);
                            }
                        }
                        if (outputStream == null) {
                            throw th;
                        }
                        try {
                            outputStream.close();
                            throw th;
                        } catch (IOException e10) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close writer for exception file", (Throwable) e10);
                            throw th;
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    outputStream = outputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = outputStream2;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static void deleteExceptionFile(String filePath) {
        FileLock lock = null;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                File file = new File(filePath);
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                try {
                    FileChannel channel = randomAccessFile2.getChannel();
                    lock = channel.lock();
                    if (!file.delete()) {
                        com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to delete file exception file");
                    }
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e);
                        }
                    }
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                            randomAccessFile = randomAccessFile2;
                        } catch (IOException e2) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e2);
                            randomAccessFile = randomAccessFile2;
                        }
                    } else {
                        randomAccessFile = randomAccessFile2;
                    }
                } catch (FileNotFoundException e3) {
                    randomAccessFile = randomAccessFile2;
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e4) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e4);
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e5) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e5);
                        }
                    }
                } catch (IOException e6) {
                    randomAccessFile = randomAccessFile2;
                    com.outfit7.funnetworks.util.Logger.warning("Unable to delete exception file");
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e7) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e7);
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e8) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e8);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (IOException e9) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to release lock", (Throwable) e9);
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e10) {
                            com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to close file", (Throwable) e10);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e11) {
        } catch (IOException e12) {
        }
    }
}
