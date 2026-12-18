package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.util.Log;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.scheduler.Scheduler;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DownloadService extends Service {
    public static final String ACTION_ADD = "com.google.android.exoplayer.downloadService.action.ADD";
    public static final String ACTION_INIT = "com.google.android.exoplayer.downloadService.action.INIT";
    private static final String ACTION_RESTART = "com.google.android.exoplayer.downloadService.action.RESTART";
    private static final String ACTION_START_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.START_DOWNLOADS";
    private static final String ACTION_STOP_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS";
    private static final boolean DEBUG = false;
    public static final long DEFAULT_FOREGROUND_NOTIFICATION_UPDATE_INTERVAL = 1000;
    public static final String KEY_DOWNLOAD_ACTION = "download_action";
    public static final String KEY_FOREGROUND = "foreground";
    private static final String TAG = "DownloadService";
    private static final HashMap<Class<? extends DownloadService>, RequirementsHelper> requirementsHelpers = null;

    @Nullable
    private final String channelId;

    @StringRes
    private final int channelName;
    private DownloadManager downloadManager;
    private DownloadManagerListener downloadManagerListener;
    private final ForegroundNotificationUpdater foregroundNotificationUpdater;
    private int lastStartId;
    private boolean startedInForeground;
    private boolean taskRemoved;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/offline/DownloadService;-><clinit>()V");
            safedk_DownloadService_clinit_56e3ffdd208b595c1ad42884f4452b10();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected DownloadService(int foregroundNotificationId) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(foregroundNotificationId, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected DownloadService(int foregroundNotificationId, long foregroundNotificationUpdateInterval) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(foregroundNotificationId, foregroundNotificationUpdateInterval, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJ)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected DownloadService(int foregroundNotificationId, long foregroundNotificationUpdateInterval, @Nullable String channelId, @StringRes int channelName) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJLjava/lang/String;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(foregroundNotificationId, foregroundNotificationUpdateInterval, channelId, channelName, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJLjava/lang/String;I)V");
    }

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static byte[] safedk_Intent_getByteArrayExtra_ed1b9be7ddf42eb19b312eb390031efb(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B");
        return p0 == null ? (byte[]) DexBridge.generateEmptyObject("[B") : p0.getByteArrayExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_bba28ad09a246b614504e98ddd36ce12(Intent p0, String p1, byte[] p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    protected abstract DownloadManager getDownloadManager();

    protected abstract Notification getForegroundNotification(DownloadManager.TaskState[] taskStateArr);

    @Nullable
    protected abstract Scheduler getScheduler();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/offline/DownloadService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_DownloadService_onBind_69c353597f60049a65c93337345204c1 = safedk_DownloadService_onBind_69c353597f60049a65c93337345204c1(intent);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_DownloadService_onBind_69c353597f60049a65c93337345204c1;
    }

    @Override // android.app.Service
    public void onCreate() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/offline/DownloadService;->onCreate()V");
            safedk_DownloadService_onCreate_82e1ef30939cd655093a14e8b5e231d2();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/offline/DownloadService;->onDestroy()V");
        safedk_DownloadService_onDestroy_a09acd64ebddc833c1c7c35a41e53597();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;->onDestroy()V");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;->onStartCommand(Landroid/content/Intent;II)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onStartCommand(intent, flags, startId);
            stopSelf();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/offline/DownloadService;->onStartCommand(Landroid/content/Intent;II)I");
        int iSafedk_DownloadService_onStartCommand_d8dc57745dfee89d5305a08ec9ab7b68 = safedk_DownloadService_onStartCommand_d8dc57745dfee89d5305a08ec9ab7b68(intent, flags, startId);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;->onStartCommand(Landroid/content/Intent;II)I");
        return iSafedk_DownloadService_onStartCommand_d8dc57745dfee89d5305a08ec9ab7b68;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;->onTaskRemoved(Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/offline/DownloadService;->onTaskRemoved(Landroid/content/Intent;)V");
            safedk_DownloadService_onTaskRemoved_bb343f3407544de80daa1d734fb3a1f0(rootIntent);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/offline/DownloadService;->onTaskRemoved(Landroid/content/Intent;)V");
        }
    }

    static void safedk_DownloadService_clinit_56e3ffdd208b595c1ad42884f4452b10() {
        requirementsHelpers = new HashMap<>();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private DownloadService(int p1, StartTimeStats p2) {
        this(p1, 1000L);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(I)V")) {
            this(p1, 1000L);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private DownloadService(int p1, long p2, StartTimeStats p4) {
        this(p1, p2, null, 0);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJ)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJ)V")) {
            this(p1, p2, null, 0);
        }
    }

    private DownloadService(int p1, long p2, String p4, int p5, StartTimeStats p6) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJLjava/lang/String;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/offline/DownloadService;-><init>(IJLjava/lang/String;I)V")) {
            this.foregroundNotificationUpdater = new ForegroundNotificationUpdater(p1, p2);
            this.channelId = p4;
            this.channelName = p5;
        }
    }

    public static Intent buildAddActionIntent(Context context, Class<? extends DownloadService> clazz, DownloadAction downloadAction, boolean foreground) {
        return safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(safedk_Intent_putExtra_bba28ad09a246b614504e98ddd36ce12(safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(new Intent(context, clazz), ACTION_ADD), KEY_DOWNLOAD_ACTION, downloadAction.toByteArray()), KEY_FOREGROUND, foreground);
    }

    public static void startWithAction(Context context, Class<? extends DownloadService> clazz, DownloadAction downloadAction, boolean foreground) {
        Intent intent = buildAddActionIntent(context, clazz, downloadAction, foreground);
        if (foreground) {
            Util.startForegroundService(context, intent);
        } else {
            safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent);
        }
    }

    public static void start(Context context, Class<? extends DownloadService> clazz) {
        safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(new Intent(context, clazz), ACTION_INIT));
    }

    public static void startForeground(Context context, Class<? extends DownloadService> clazz) {
        Intent intent = safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(new Intent(context, clazz), ACTION_INIT), KEY_FOREGROUND, true);
        Util.startForegroundService(context, intent);
    }

    public void safedk_DownloadService_onCreate_82e1ef30939cd655093a14e8b5e231d2() {
        logd("onCreate");
        if (this.channelId != null) {
            NotificationUtil.createNotificationChannel(this, this.channelId, this.channelName, 2);
        }
        this.downloadManager = getDownloadManager();
        this.downloadManagerListener = new DownloadManagerListener();
        this.downloadManager.addListener(this.downloadManagerListener);
    }

    public int safedk_DownloadService_onStartCommand_d8dc57745dfee89d5305a08ec9ab7b68(Intent p0, int p1, int p2) {
        byte b = 0;
        this.lastStartId = p2;
        this.taskRemoved = false;
        String intentAction = null;
        if (p0 != null) {
            intentAction = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p0);
            this.startedInForeground = (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(p0, KEY_FOREGROUND, false) || ACTION_RESTART.equals(intentAction)) | this.startedInForeground;
        }
        if (intentAction == null) {
            intentAction = ACTION_INIT;
        }
        logd("onStartCommand action: " + intentAction + " startId: " + p2);
        switch (intentAction.hashCode()) {
            case -871181424:
                b = !intentAction.equals(ACTION_RESTART) ? (byte) -1 : (byte) 1;
                break;
            case -382886238:
                b = !intentAction.equals(ACTION_ADD) ? (byte) -1 : (byte) 2;
                break;
            case -337334865:
                b = !intentAction.equals(ACTION_START_DOWNLOADS) ? (byte) -1 : (byte) 4;
                break;
            case 1015676687:
                if (!intentAction.equals(ACTION_INIT)) {
                    b = -1;
                }
                break;
            case 1286088717:
                b = !intentAction.equals(ACTION_STOP_DOWNLOADS) ? (byte) -1 : (byte) 3;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
                break;
            case 2:
                byte[] actionData = safedk_Intent_getByteArrayExtra_ed1b9be7ddf42eb19b312eb390031efb(p0, KEY_DOWNLOAD_ACTION);
                if (actionData == null) {
                    Log.e(TAG, "Ignoring ADD action with no action data");
                } else {
                    try {
                        this.downloadManager.handleAction(actionData);
                    } catch (IOException e) {
                        Log.e(TAG, "Failed to handle ADD action", e);
                    }
                }
                break;
            case 3:
                this.downloadManager.stopDownloads();
                break;
            case 4:
                this.downloadManager.startDownloads();
                break;
            default:
                Log.e(TAG, "Ignoring unrecognized action: " + intentAction);
                break;
        }
        maybeStartWatchingRequirements();
        if (this.downloadManager.isIdle()) {
            stop();
        }
        return 1;
    }

    public void safedk_DownloadService_onTaskRemoved_bb343f3407544de80daa1d734fb3a1f0(Intent p0) {
        logd("onTaskRemoved rootIntent: " + p0);
        this.taskRemoved = true;
    }

    public void safedk_DownloadService_onDestroy_a09acd64ebddc833c1c7c35a41e53597() {
        logd("onDestroy");
        this.foregroundNotificationUpdater.stopPeriodicUpdates();
        this.downloadManager.removeListener(this.downloadManagerListener);
        maybeStopWatchingRequirements();
    }

    @Nullable
    public IBinder safedk_DownloadService_onBind_69c353597f60049a65c93337345204c1(Intent p0) {
        return null;
    }

    protected Requirements getRequirements() {
        return new Requirements(1, false, false);
    }

    protected void onTaskStateChanged(DownloadManager.TaskState taskState) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeStartWatchingRequirements() {
        if (this.downloadManager.getDownloadCount() != 0) {
            Class<?> cls = getClass();
            if (requirementsHelpers.get(cls) == null) {
                RequirementsHelper requirementsHelper = new RequirementsHelper(this, getRequirements(), getScheduler(), cls);
                requirementsHelpers.put((Class<? extends DownloadService>) cls, requirementsHelper);
                requirementsHelper.start();
                logd("started watching requirements");
            }
        }
    }

    private void maybeStopWatchingRequirements() {
        RequirementsHelper requirementsHelper;
        if (this.downloadManager.getDownloadCount() <= 0 && (requirementsHelper = requirementsHelpers.remove(getClass())) != null) {
            requirementsHelper.stop();
            logd("stopped watching requirements");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop() {
        this.foregroundNotificationUpdater.stopPeriodicUpdates();
        if (this.startedInForeground && Util.SDK_INT >= 26) {
            this.foregroundNotificationUpdater.showNotificationIfNotAlready();
        }
        if (Util.SDK_INT < 28 && this.taskRemoved) {
            stopSelf();
            logd("stopSelf()");
        } else {
            boolean stopSelfResult = stopSelfResult(this.lastStartId);
            logd("stopSelf(" + this.lastStartId + ") result: " + stopSelfResult);
        }
    }

    private void logd(String message) {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class DownloadManagerListener implements DownloadManager.Listener {
        private DownloadManagerListener() {
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onInitialized(DownloadManager downloadManager) {
            DownloadService.this.maybeStartWatchingRequirements();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onTaskStateChanged(DownloadManager downloadManager, DownloadManager.TaskState taskState) {
            DownloadService.this.onTaskStateChanged(taskState);
            if (taskState.state == 1) {
                DownloadService.this.foregroundNotificationUpdater.startPeriodicUpdates();
            } else {
                DownloadService.this.foregroundNotificationUpdater.update();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public final void onIdle(DownloadManager downloadManager) {
            DownloadService.this.stop();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private final class ForegroundNotificationUpdater implements Runnable {
        private final Handler handler = new Handler(Looper.getMainLooper());
        private boolean notificationDisplayed;
        private final int notificationId;
        private boolean periodicUpdatesStarted;
        private final long updateInterval;

        public ForegroundNotificationUpdater(int notificationId, long updateInterval) {
            this.notificationId = notificationId;
            this.updateInterval = updateInterval;
        }

        public void startPeriodicUpdates() {
            this.periodicUpdatesStarted = true;
            update();
        }

        public void stopPeriodicUpdates() {
            this.periodicUpdatesStarted = false;
            this.handler.removeCallbacks(this);
        }

        public void update() {
            DownloadManager.TaskState[] taskStates = DownloadService.this.downloadManager.getAllTaskStates();
            DownloadService.this.startForeground(this.notificationId, DownloadService.this.getForegroundNotification(taskStates));
            this.notificationDisplayed = true;
            if (this.periodicUpdatesStarted) {
                this.handler.removeCallbacks(this);
                this.handler.postDelayed(this, this.updateInterval);
            }
        }

        public void showNotificationIfNotAlready() {
            if (!this.notificationDisplayed) {
                update();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            update();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class RequirementsHelper implements RequirementsWatcher.Listener {
        private final Context context;
        private final Requirements requirements;
        private final RequirementsWatcher requirementsWatcher;

        @Nullable
        private final Scheduler scheduler;
        private final Class<? extends DownloadService> serviceClass;

        public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
        }

        private RequirementsHelper(Context context, Requirements requirements, @Nullable Scheduler scheduler, Class<? extends DownloadService> serviceClass) {
            this.context = context;
            this.requirements = requirements;
            this.scheduler = scheduler;
            this.serviceClass = serviceClass;
            this.requirementsWatcher = new RequirementsWatcher(context, this, requirements);
        }

        public void start() {
            this.requirementsWatcher.start();
        }

        public void stop() {
            this.requirementsWatcher.stop();
            if (this.scheduler != null) {
                this.scheduler.cancel();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
        public void requirementsMet(RequirementsWatcher requirementsWatcher) {
            startServiceWithAction(DownloadService.ACTION_START_DOWNLOADS);
            if (this.scheduler != null) {
                this.scheduler.cancel();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
        public void requirementsNotMet(RequirementsWatcher requirementsWatcher) {
            startServiceWithAction(DownloadService.ACTION_STOP_DOWNLOADS);
            if (this.scheduler != null) {
                String servicePackage = this.context.getPackageName();
                boolean success = this.scheduler.schedule(this.requirements, servicePackage, DownloadService.ACTION_RESTART);
                if (!success) {
                    Log.e(DownloadService.TAG, "Scheduling downloads failed.");
                }
            }
        }

        private void startServiceWithAction(String action) {
            Intent intent = safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(new Intent(this.context, this.serviceClass), action), DownloadService.KEY_FOREGROUND, true);
            Util.startForegroundService(this.context, intent);
        }
    }
}
