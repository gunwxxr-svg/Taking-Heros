package com.tonyodev.fetch;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FetchFilesBridge;
import com.safedk.android.internal.partials.FetchThreadBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.exception.EnqueueException;
import com.tonyodev.fetch.request.RequestInfo;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class FetchService implements FetchConst {
    public static final int ACTION_CONCURRENT_DOWNLOADS_LIMIT = 321;
    public static final int ACTION_ENQUEUE = 310;
    public static final int ACTION_LOGGING = 320;
    public static final int ACTION_NETWORK = 314;
    public static final int ACTION_ON_UPDATE_INTERVAL = 323;
    public static final int ACTION_PAUSE = 311;
    public static final int ACTION_PRIORITY = 317;
    public static final int ACTION_PROCESS_PENDING = 315;
    public static final int ACTION_QUERY = 316;
    public static final int ACTION_REMOVE = 313;
    public static final int ACTION_REMOVE_ALL = 319;
    public static final int ACTION_REMOVE_REQUEST = 324;
    public static final int ACTION_REMOVE_REQUEST_ALL = 325;
    public static final int ACTION_RESUME = 312;
    public static final int ACTION_RETRY = 318;
    public static final String ACTION_TYPE = "com.tonyodev.fetch.action_type";
    public static final int ACTION_UPDATE_REQUEST_URL = 322;
    public static final String EVENT_ACTION_ENQUEUED = "com.tonyodev.fetch.event_action_enqueued";
    public static final String EVENT_ACTION_ENQUEUE_FAILED = "com.tonyodev.fetch.event_action_enqueue_failed";
    public static final String EVENT_ACTION_QUERY = "com.tonyodev.fetch.event_action_query";
    public static final String EVENT_ACTION_UPDATE = "com.tonyodev.fetch.event_action_update";
    public static final String EXTRA_CONCURRENT_DOWNLOADS_LIMIT = "com.tonyodev.fetch.extra_concurrent_download_limit";
    public static final String EXTRA_DOWNLOADED_BYTES = "com.tonyodev.fetch.extra_downloaded_bytes";
    public static final String EXTRA_ERROR = "com.tonyodev.fetch.extra_error";
    public static final String EXTRA_FILE_PATH = "com.tonyodev.fetch.extra_file_path";
    public static final String EXTRA_FILE_SIZE = "com.tonyodev.fetch.extra_file_size";
    public static final String EXTRA_HEADERS = "com.tonyodev.fetch.extra_headers";
    public static final String EXTRA_HEADER_NAME = "com.tonyodev.fetch.extra_header_name";
    public static final String EXTRA_HEADER_VALUE = "com.tonyodev.fetch.extra_header_value";
    public static final String EXTRA_ID = "com.tonyodev.fetch.extra_id";
    public static final String EXTRA_LOGGING_ID = "com.tonyodev.fetch.extra_logging_id";
    public static final String EXTRA_NETWORK_ID = "com.tonyodev.fetch.extra_network_id";
    public static final String EXTRA_ON_UPDATE_INTERVAL = "com.tonyodev.fetch.extra_on_update_interval";
    public static final String EXTRA_PRIORITY = "com.tonyodev.fetch.extra_priority";
    public static final String EXTRA_PROGRESS = "com.tonyodev.fetch.extra_progress";
    public static final String EXTRA_QUERY_ID = "com.tonyodev.fetch.extra_query_id";
    public static final String EXTRA_QUERY_RESULT = "com.tonyodev.fetch.extra_query_result";
    public static final String EXTRA_QUERY_TYPE = "com.tonyodev.fetch.extra_query_type";
    public static final String EXTRA_STATUS = "com.tonyodev.fetch.extra_status";
    public static final String EXTRA_URL = "com.tonyodev.fetch.extra_url";
    public static final int QUERY_ALL = 481;
    public static final int QUERY_BY_STATUS = 482;
    public static final int QUERY_SINGLE = 480;
    private static final String SHARED_PREFERENCES = "com.tonyodev.fetch.shared_preferences";
    private static FetchService fetchService;
    private final LocalBroadcastManager broadcastManager;
    private final Context context;
    private final DatabaseHelper databaseHelper;
    private int downloadsLimit;
    private boolean loggingEnabled;
    private long onUpdateInterval;
    private int preferredNetwork;
    private final SharedPreferences sharedPreferences;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final List<BroadcastReceiver> registeredReceivers = new ArrayList();
    private final ConcurrentHashMap<Long, FetchRunnable> activeDownloads = new ConcurrentHashMap<>();
    private volatile boolean runningTask = false;
    private volatile boolean shuttingDown = false;
    private final BroadcastReceiver doneReceiver = new AnonymousClass9(this);

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static boolean safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(LocalBroadcastManager p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/content/LocalBroadcastManager;->sendBroadcast(Landroid/content/Intent;)Z");
        if (p1 == null) {
            return false;
        }
        return p0.sendBroadcast(p1);
    }

    public static void sendToService(@NonNull Context context, @Nullable Bundle extras) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        if (extras == null) {
            extras = new Bundle();
        }
        getInstance(context).runAction(extras);
    }

    public static void processPendingRequests(@NonNull Context context) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ACTION_TYPE, ACTION_PROCESS_PENDING);
        getInstance(context).runAction(bundle);
    }

    public static FetchService getInstance(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        if (fetchService == null || fetchService.shuttingDown) {
            fetchService = new FetchService(context);
        }
        return fetchService;
    }

    @NonNull
    public static IntentFilter getEventEnqueuedFilter() {
        return new IntentFilter(EVENT_ACTION_ENQUEUED);
    }

    @NonNull
    public static IntentFilter getEventEnqueueFailedFilter() {
        return new IntentFilter(EVENT_ACTION_ENQUEUE_FAILED);
    }

    @NonNull
    public static IntentFilter getEventUpdateFilter() {
        return new IntentFilter(EVENT_ACTION_UPDATE);
    }

    @NonNull
    public static IntentFilter getEventQueryFilter() {
        return new IntentFilter(EVENT_ACTION_QUERY);
    }

    private FetchService(@NonNull Context context) {
        this.downloadsLimit = 1;
        this.loggingEnabled = true;
        this.onUpdateInterval = 2000L;
        this.preferredNetwork = 200;
        this.context = context.getApplicationContext();
        this.broadcastManager = LocalBroadcastManager.getInstance(context);
        this.sharedPreferences = this.context.getSharedPreferences(SHARED_PREFERENCES, 0);
        this.databaseHelper = DatabaseHelper.getInstance(context);
        this.broadcastManager.registerReceiver(this.doneReceiver, FetchRunnable.getDoneFilter());
        this.registeredReceivers.add(this.doneReceiver);
        this.downloadsLimit = getDownloadsLimit();
        this.preferredNetwork = getAllowedNetwork();
        this.loggingEnabled = isLoggingEnabled();
        this.onUpdateInterval = getOnUpdateInterval();
        this.databaseHelper.setLoggingEnabled(this.loggingEnabled);
        if (!this.executor.isShutdown()) {
            FetchThreadBridge.executorExecute(this.executor, new Runnable() { // from class: com.tonyodev.fetch.FetchService.1
                @Override // java.lang.Runnable
                public void run() {
                    FetchService.this.databaseHelper.clean();
                    FetchService.this.databaseHelper.verifyOK();
                }
            });
        }
    }

    public void runAction(@NonNull Bundle bundle) {
        if (bundle == null) {
            throw new IllegalArgumentException("Bundle cannot be null");
        }
        processAction(bundle);
    }

    public void shutdown() {
        this.shuttingDown = true;
        if (!this.executor.isShutdown()) {
            this.executor.shutdown();
        }
        interruptActiveDownloads();
        for (BroadcastReceiver registeredReceiver : this.registeredReceivers) {
            this.broadcastManager.unregisterReceiver(registeredReceiver);
        }
        this.registeredReceivers.clear();
    }

    private void processAction(final Bundle bundle) {
        try {
            if (!this.executor.isShutdown()) {
                FetchThreadBridge.executorExecute(this.executor, new Runnable() { // from class: com.tonyodev.fetch.FetchService.2
                    @Override // java.lang.Runnable
                    public void run() {
                        FetchService.this.databaseHelper.clean();
                        long id = bundle.getLong(FetchService.EXTRA_ID, -1L);
                        switch (bundle.getInt(FetchService.ACTION_TYPE, -1)) {
                            case FetchService.ACTION_ENQUEUE /* 310 */:
                                String url = bundle.getString(FetchService.EXTRA_URL);
                                String filePath = bundle.getString(FetchService.EXTRA_FILE_PATH);
                                ArrayList<Bundle> headers = bundle.getParcelableArrayList(FetchService.EXTRA_HEADERS);
                                int priority = bundle.getInt(FetchService.EXTRA_PRIORITY, 600);
                                FetchService.this.enqueue(url, filePath, headers, priority);
                                break;
                            case FetchService.ACTION_PAUSE /* 311 */:
                                FetchService.this.pause(id);
                                break;
                            case FetchService.ACTION_RESUME /* 312 */:
                                FetchService.this.resume(id);
                                break;
                            case FetchService.ACTION_REMOVE /* 313 */:
                                FetchService.this.remove(id);
                                break;
                            case FetchService.ACTION_NETWORK /* 314 */:
                                int network = bundle.getInt(FetchService.EXTRA_NETWORK_ID, 200);
                                FetchService.this.setAllowedNetwork(network);
                                break;
                            case FetchService.ACTION_PROCESS_PENDING /* 315 */:
                                FetchService.this.startDownload();
                                break;
                            case FetchService.ACTION_QUERY /* 316 */:
                                long queryId = bundle.getLong(FetchService.EXTRA_QUERY_ID, -1L);
                                int queryType = bundle.getInt(FetchService.EXTRA_QUERY_TYPE, FetchService.QUERY_ALL);
                                int status = bundle.getInt(FetchService.EXTRA_STATUS, -1);
                                FetchService.this.query(queryType, queryId, id, status);
                                break;
                            case FetchService.ACTION_PRIORITY /* 317 */:
                                int priority2 = bundle.getInt(FetchService.EXTRA_PRIORITY, 600);
                                FetchService.this.setRequestPriority(id, priority2);
                                break;
                            case FetchService.ACTION_RETRY /* 318 */:
                                FetchService.this.retry(id);
                                break;
                            case FetchService.ACTION_REMOVE_ALL /* 319 */:
                                FetchService.this.removeAll();
                                break;
                            case FetchService.ACTION_LOGGING /* 320 */:
                                boolean enabled = bundle.getBoolean(FetchService.EXTRA_LOGGING_ID, true);
                                FetchService.this.setLoggingEnabled(enabled);
                                break;
                            case FetchService.ACTION_CONCURRENT_DOWNLOADS_LIMIT /* 321 */:
                                int limit = bundle.getInt(FetchService.EXTRA_CONCURRENT_DOWNLOADS_LIMIT, 1);
                                FetchService.this.setDownloadsLimit(limit);
                                break;
                            case FetchService.ACTION_UPDATE_REQUEST_URL /* 322 */:
                                String url2 = bundle.getString(FetchService.EXTRA_URL);
                                FetchService.this.updateRequestUrl(id, url2);
                                break;
                            case FetchService.ACTION_ON_UPDATE_INTERVAL /* 323 */:
                                long interval = bundle.getLong(FetchService.EXTRA_ON_UPDATE_INTERVAL, 2000L);
                                FetchService.this.setOnUpdateInterval(interval);
                                break;
                            case FetchService.ACTION_REMOVE_REQUEST /* 324 */:
                                FetchService.this.removeRequest(id);
                                break;
                            case FetchService.ACTION_REMOVE_REQUEST_ALL /* 325 */:
                                FetchService.this.removeRequestAll();
                                break;
                            default:
                                FetchService.this.startDownload();
                                break;
                        }
                    }
                });
            }
        } catch (Exception e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startDownload() {
        if (!this.shuttingDown && !this.runningTask) {
            boolean networkAvailable = Utils.isNetworkAvailable(this.context);
            boolean onWiFi = Utils.isOnWiFi(this.context);
            if ((!networkAvailable || (this.preferredNetwork == 201 && !onWiFi)) && this.activeDownloads.size() > 0) {
                this.runningTask = true;
                interruptActiveDownloads();
                this.runningTask = false;
            } else if (networkAvailable && !this.runningTask && this.activeDownloads.size() < this.downloadsLimit && this.databaseHelper.hasPendingRequests()) {
                this.runningTask = true;
                try {
                    Cursor cursor = this.databaseHelper.getNextPendingRequest();
                    if (cursor != null && !cursor.isClosed() && cursor.getCount() > 0) {
                        RequestInfo requestInfo = Utils.cursorToRequestInfo(cursor, true, this.loggingEnabled);
                        FetchRunnable fetchRunnable = new FetchRunnable(this.context, requestInfo.getId(), requestInfo.getUrl(), requestInfo.getFilePath(), requestInfo.getHeaders(), requestInfo.getFileSize(), this.loggingEnabled, this.onUpdateInterval);
                        this.databaseHelper.updateStatus(requestInfo.getId(), FetchConst.STATUS_DOWNLOADING, -1);
                        this.activeDownloads.put(Long.valueOf(fetchRunnable.getId()), fetchRunnable);
                        FetchThreadBridge.threadStart(new Thread(fetchRunnable));
                    }
                } catch (Exception e) {
                    if (this.loggingEnabled) {
                        e.printStackTrace();
                    }
                }
                this.runningTask = false;
                if (this.activeDownloads.size() < this.downloadsLimit && this.databaseHelper.hasPendingRequests()) {
                    startDownload();
                }
            } else if (!this.runningTask && this.activeDownloads.size() == 0 && !this.databaseHelper.hasPendingRequests()) {
                this.shuttingDown = true;
                shutdown();
            }
        }
    }

    private void interruptActiveDownloads() {
        for (Long id : this.activeDownloads.keySet()) {
            FetchRunnable fetchRunnable = this.activeDownloads.get(id);
            if (fetchRunnable != null) {
                fetchRunnable.interrupt();
            }
        }
    }

    private void interruptActiveDownload(long id) {
        FetchRunnable fetchRunnable;
        if (this.activeDownloads.containsKey(Long.valueOf(id)) && (fetchRunnable = this.activeDownloads.get(Long.valueOf(id))) != null) {
            fetchRunnable.interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enqueue(String url, String filePath, ArrayList<Bundle> headers, int priority) {
        try {
            if (url == null || filePath == null) {
                throw new EnqueueException("Request was not properly formatted. url:" + url + ", filePath:" + filePath, FetchConst.ERROR_BAD_REQUEST);
            }
            if (headers == null) {
                headers = new ArrayList<>();
            }
            long id = Utils.generateRequestId();
            String headerString = Utils.bundleListToHeaderString(headers, this.loggingEnabled);
            long downloadedBytes = 0;
            File file = Utils.getFile(filePath);
            if (FetchFilesBridge.fileExists(file)) {
                downloadedBytes = FetchFilesBridge.fileLength(file);
            }
            boolean enqueued = this.databaseHelper.insert(id, url, filePath, FetchConst.STATUS_QUEUED, headerString, downloadedBytes, 0L, priority, -1);
            if (!enqueued) {
                throw new EnqueueException("could not enqueue request", FetchConst.ERROR_ENQUEUE_ERROR);
            }
            sendEnqueueEvent(EVENT_ACTION_ENQUEUED, id, url, filePath, FetchConst.STATUS_QUEUED, headers, priority, -1);
            startDownload();
        } catch (EnqueueException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
            sendEnqueueEvent(EVENT_ACTION_ENQUEUE_FAILED, -1L, url, filePath, -900, headers, priority, e.getErrorCode());
        } finally {
            startDownload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resume(long id) {
        if (!this.activeDownloads.containsKey(Long.valueOf(id))) {
            boolean resumed = this.databaseHelper.resume(id);
            if (resumed) {
                Cursor cursor = this.databaseHelper.get(id);
                RequestInfo requestInfo = Utils.cursorToRequestInfo(cursor, true, this.loggingEnabled);
                if (requestInfo != null) {
                    Utils.sendEventUpdate(this.broadcastManager, requestInfo.getId(), requestInfo.getStatus(), requestInfo.getProgress(), requestInfo.getDownloadedBytes(), requestInfo.getFileSize(), requestInfo.getError());
                }
            }
            startDownload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pause(long id) {
        if (this.activeDownloads.containsKey(Long.valueOf(id))) {
            this.runningTask = true;
            BroadcastReceiver broadcastReceiver = new AnonymousClass3(this, id);
            this.registeredReceivers.add(broadcastReceiver);
            this.broadcastManager.registerReceiver(broadcastReceiver, FetchRunnable.getDoneFilter());
            interruptActiveDownload(id);
            return;
        }
        pauseAction(id);
        startDownload();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass3 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;
        final /* synthetic */ long val$id;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass3(FetchService this$0, long j) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$3;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, j, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$3;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$3_onReceive_15162172ea45528b0966289bbf2ac72a(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass3(FetchService p1, long p2, StartTimeStats p4) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$3;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$3;-><init>(Lcom/tonyodev/fetch/FetchService;J)V")) {
                this.this$0 = p1;
                this.val$id = p2;
            } else {
                this.this$0 = p1;
                this.val$id = p2;
            }
        }

        public void safedk_FetchService$3_onReceive_15162172ea45528b0966289bbf2ac72a(Context p0, Intent p1) {
            if (FetchRunnable.getIdFromIntent(p1) == this.val$id) {
                this.this$0.pauseAction(this.val$id);
                this.this$0.broadcastManager.unregisterReceiver(this);
                this.this$0.registeredReceivers.remove(this);
                this.this$0.runningTask = false;
                this.this$0.startDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseAction(long id) {
        if (this.databaseHelper.pause(id)) {
            Cursor cursor = this.databaseHelper.get(id);
            RequestInfo requestInfo = Utils.cursorToRequestInfo(cursor, true, this.loggingEnabled);
            if (requestInfo != null) {
                Utils.sendEventUpdate(this.broadcastManager, requestInfo.getId(), requestInfo.getStatus(), requestInfo.getProgress(), requestInfo.getDownloadedBytes(), requestInfo.getFileSize(), requestInfo.getError());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void remove(long id) {
        if (this.activeDownloads.containsKey(Long.valueOf(id))) {
            this.runningTask = true;
            BroadcastReceiver broadcastReceiver = new AnonymousClass4(this, id);
            this.registeredReceivers.add(broadcastReceiver);
            this.broadcastManager.registerReceiver(broadcastReceiver, FetchRunnable.getDoneFilter());
            interruptActiveDownload(id);
            return;
        }
        removeAction(id);
        startDownload();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass4 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;
        final /* synthetic */ long val$id;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass4(FetchService this$0, long j) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$4;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, j, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$4;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$4_onReceive_b561d8f3412df7d32450ff5404f23e8c(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass4(FetchService p1, long p2, StartTimeStats p4) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$4;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$4;-><init>(Lcom/tonyodev/fetch/FetchService;J)V")) {
                this.this$0 = p1;
                this.val$id = p2;
            } else {
                this.this$0 = p1;
                this.val$id = p2;
            }
        }

        public void safedk_FetchService$4_onReceive_b561d8f3412df7d32450ff5404f23e8c(Context p0, Intent p1) {
            if (FetchRunnable.getIdFromIntent(p1) == this.val$id) {
                this.this$0.removeAction(this.val$id);
                this.this$0.broadcastManager.unregisterReceiver(this);
                this.this$0.registeredReceivers.remove(this);
                this.this$0.runningTask = false;
                this.this$0.startDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAction(long id) {
        Cursor cursor = this.databaseHelper.get(id);
        RequestInfo request = Utils.cursorToRequestInfo(cursor, true, this.loggingEnabled);
        if (request != null && this.databaseHelper.delete(id)) {
            Utils.deleteFile(request.getFilePath());
            Utils.sendEventUpdate(this.broadcastManager, id, FetchConst.STATUS_REMOVED, 0, 0L, 0L, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAll() {
        if (this.activeDownloads.size() > 0) {
            this.runningTask = true;
            BroadcastReceiver broadcastReceiver = new AnonymousClass5(this);
            this.registeredReceivers.add(broadcastReceiver);
            this.broadcastManager.registerReceiver(broadcastReceiver, FetchRunnable.getDoneFilter());
            interruptActiveDownloads();
            return;
        }
        removeAllAction();
        startDownload();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass5 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass5(FetchService this$0) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$5;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$5;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$5;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$5;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$5_onReceive_e432ba5b519591efd124029ad7c44adb(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$5;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass5(FetchService p1, StartTimeStats p2) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$5;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$5;-><init>(Lcom/tonyodev/fetch/FetchService;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_FetchService$5_onReceive_e432ba5b519591efd124029ad7c44adb(Context p0, Intent p1) {
            if (p1 != null) {
                long id = FetchRunnable.getIdFromIntent(p1);
                this.this$0.removeAction(id);
            }
            if (this.this$0.activeDownloads.size() == 0) {
                this.this$0.removeAllAction();
                this.this$0.broadcastManager.unregisterReceiver(this);
                this.this$0.registeredReceivers.remove(this);
                this.this$0.runningTask = false;
                this.this$0.startDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllAction() {
        Cursor cursor = this.databaseHelper.get();
        List<RequestInfo> requests = Utils.cursorToRequestInfoList(cursor, true, this.loggingEnabled);
        if (requests != null && this.databaseHelper.deleteAll()) {
            for (RequestInfo request : requests) {
                Utils.deleteFile(request.getFilePath());
                Utils.sendEventUpdate(this.broadcastManager, request.getId(), FetchConst.STATUS_REMOVED, 0, 0L, 0L, -1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequestAll() {
        if (this.activeDownloads.size() > 0) {
            this.runningTask = true;
            BroadcastReceiver broadcastReceiver = new AnonymousClass6(this);
            this.registeredReceivers.add(broadcastReceiver);
            this.broadcastManager.registerReceiver(broadcastReceiver, FetchRunnable.getDoneFilter());
            interruptActiveDownloads();
            return;
        }
        removeRequestAllAction();
        startDownload();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass6 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass6(FetchService this$0) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$6;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$6;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$6;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$6;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$6_onReceive_0b3e00e6a10df59656f87bf338076c84(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$6;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass6(FetchService p1, StartTimeStats p2) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$6;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$6;-><init>(Lcom/tonyodev/fetch/FetchService;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_FetchService$6_onReceive_0b3e00e6a10df59656f87bf338076c84(Context p0, Intent p1) {
            if (p1 != null) {
                long id = FetchRunnable.getIdFromIntent(p1);
                this.this$0.removeRequestAction(id);
            }
            if (this.this$0.activeDownloads.size() == 0) {
                this.this$0.removeRequestAllAction();
                this.this$0.broadcastManager.unregisterReceiver(this);
                this.this$0.registeredReceivers.remove(this);
                this.this$0.runningTask = false;
                this.this$0.startDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequestAllAction() {
        Cursor cursor = this.databaseHelper.get();
        List<RequestInfo> requests = Utils.cursorToRequestInfoList(cursor, true, this.loggingEnabled);
        if (requests != null && this.databaseHelper.deleteAll()) {
            for (RequestInfo request : requests) {
                Utils.sendEventUpdate(this.broadcastManager, request.getId(), FetchConst.STATUS_REMOVED, request.getProgress(), request.getDownloadedBytes(), request.getFileSize(), -1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequest(long id) {
        if (this.activeDownloads.containsKey(Long.valueOf(id))) {
            this.runningTask = true;
            BroadcastReceiver broadcastReceiver = new AnonymousClass7(this, id);
            this.registeredReceivers.add(broadcastReceiver);
            this.broadcastManager.registerReceiver(broadcastReceiver, FetchRunnable.getDoneFilter());
            interruptActiveDownload(id);
            return;
        }
        removeRequestAction(id);
        startDownload();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass7 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;
        final /* synthetic */ long val$id;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass7(FetchService this$0, long j) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$7;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, j, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$7;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$7;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$7;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$7_onReceive_e93092dba4e242282a90e89051299bfe(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$7;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass7(FetchService p1, long p2, StartTimeStats p4) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$7;-><init>(Lcom/tonyodev/fetch/FetchService;J)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$7;-><init>(Lcom/tonyodev/fetch/FetchService;J)V")) {
                this.this$0 = p1;
                this.val$id = p2;
            } else {
                this.this$0 = p1;
                this.val$id = p2;
            }
        }

        public void safedk_FetchService$7_onReceive_e93092dba4e242282a90e89051299bfe(Context p0, Intent p1) {
            if (FetchRunnable.getIdFromIntent(p1) == this.val$id) {
                this.this$0.removeRequestAction(this.val$id);
                this.this$0.broadcastManager.unregisterReceiver(this);
                this.this$0.registeredReceivers.remove(this);
                this.this$0.runningTask = false;
                this.this$0.startDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequestAction(long id) {
        Cursor cursor = this.databaseHelper.get(id);
        RequestInfo request = Utils.cursorToRequestInfo(cursor, true, this.loggingEnabled);
        if (request != null && this.databaseHelper.delete(id)) {
            Utils.sendEventUpdate(this.broadcastManager, id, FetchConst.STATUS_REMOVED, request.getProgress(), request.getDownloadedBytes(), request.getFileSize(), -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void query(int queryType, long queryId, long requestId, int status) {
        Cursor cursor;
        switch (queryType) {
            case 480:
                cursor = this.databaseHelper.get(requestId);
                break;
            case QUERY_ALL /* 481 */:
            default:
                cursor = this.databaseHelper.get();
                break;
            case QUERY_BY_STATUS /* 482 */:
                cursor = this.databaseHelper.getByStatus(status);
                break;
        }
        ArrayList<Bundle> queryResults = Utils.cursorToQueryResultList(cursor, true, this.loggingEnabled);
        sendEventQuery(queryId, queryResults);
        startDownload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestPriority(long id, int priority) {
        if (this.databaseHelper.setPriority(id, priority) && this.activeDownloads.size() > 0) {
            interruptActiveDownloads();
        }
        startDownload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowedNetwork(int networkType) {
        this.preferredNetwork = networkType;
        this.sharedPreferences.edit().putInt(EXTRA_NETWORK_ID, networkType).apply();
        if (this.activeDownloads.size() > 0) {
            interruptActiveDownloads();
        }
        startDownload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retry(long id) {
        if (!this.activeDownloads.containsKey(Long.valueOf(id))) {
            if (this.databaseHelper.retry(id)) {
                Cursor cursor = this.databaseHelper.get(id);
                RequestInfo requestInfo = Utils.cursorToRequestInfo(cursor, true, this.loggingEnabled);
                if (requestInfo != null) {
                    Utils.sendEventUpdate(this.broadcastManager, requestInfo.getId(), requestInfo.getStatus(), requestInfo.getProgress(), requestInfo.getDownloadedBytes(), requestInfo.getFileSize(), requestInfo.getError());
                }
            }
            startDownload();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRequestUrl(long id, String url) {
        if (this.activeDownloads.containsKey(Long.valueOf(id))) {
            this.runningTask = true;
            BroadcastReceiver broadcastReceiver = new AnonymousClass8(this, id, url);
            this.registeredReceivers.add(broadcastReceiver);
            this.broadcastManager.registerReceiver(broadcastReceiver, FetchRunnable.getDoneFilter());
            interruptActiveDownload(id);
            return;
        }
        updateRequestUrlAction(id, url);
        startDownload();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass8 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;
        final /* synthetic */ long val$id;
        final /* synthetic */ String val$url;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass8(FetchService this$0, long j, String str) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$8;-><init>(Lcom/tonyodev/fetch/FetchService;JLjava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, j, str, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$8;-><init>(Lcom/tonyodev/fetch/FetchService;JLjava/lang/String;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$8;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$8;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$8_onReceive_1261d776936bb709a12834dc08e03bbf(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$8;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass8(FetchService p1, long p2, String p4, StartTimeStats p5) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$8;-><init>(Lcom/tonyodev/fetch/FetchService;JLjava/lang/String;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$8;-><init>(Lcom/tonyodev/fetch/FetchService;JLjava/lang/String;)V")) {
                this.this$0 = p1;
                this.val$id = p2;
                this.val$url = p4;
            } else {
                this.this$0 = p1;
                this.val$id = p2;
                this.val$url = p4;
            }
        }

        public void safedk_FetchService$8_onReceive_1261d776936bb709a12834dc08e03bbf(Context p0, Intent p1) {
            if (FetchRunnable.getIdFromIntent(p1) == this.val$id) {
                this.this$0.updateRequestUrlAction(this.val$id, this.val$url);
                this.this$0.broadcastManager.unregisterReceiver(this);
                this.this$0.registeredReceivers.remove(this);
                this.this$0.runningTask = false;
                this.this$0.startDownload();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRequestUrlAction(long id, String url) {
        this.databaseHelper.updateUrl(id, url);
        this.databaseHelper.retry(id);
    }

    private int getAllowedNetwork() {
        return this.sharedPreferences.getInt(EXTRA_NETWORK_ID, 200);
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.FetchService$9, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass9 extends BroadcastReceiver {
        final /* synthetic */ FetchService this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass9(FetchService this$0) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$9;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$9;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$9;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/FetchService$9;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_FetchService$9_onReceive_7bb23c1a159c6a590d7286b083570fc7(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/FetchService$9;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass9(FetchService p1, StartTimeStats p2) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/FetchService$9;-><init>(Lcom/tonyodev/fetch/FetchService;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/FetchService$9;-><init>(Lcom/tonyodev/fetch/FetchService;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_FetchService$9_onReceive_7bb23c1a159c6a590d7286b083570fc7(Context p0, Intent p1) {
            if (p1 != null) {
                long id = FetchRunnable.getIdFromIntent(p1);
                if (this.this$0.activeDownloads.containsKey(Long.valueOf(id))) {
                    this.this$0.activeDownloads.remove(Long.valueOf(id));
                }
                this.this$0.startDownload();
            }
        }
    }

    private void sendEnqueueEvent(String action, long id, String url, String filePath, int status, ArrayList<Bundle> headers, int priority, int error) {
        Intent intent = new Intent(action);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, EXTRA_ID, id);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, EXTRA_STATUS, status);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, EXTRA_URL, url);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, EXTRA_FILE_PATH, filePath);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, EXTRA_HEADERS, headers);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, EXTRA_PROGRESS, 0);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, EXTRA_FILE_SIZE, 0L);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, EXTRA_ERROR, error);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, EXTRA_PRIORITY, priority);
        safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(this.broadcastManager, intent);
    }

    private void sendEventQuery(long queryId, ArrayList<Bundle> results) {
        Intent intent = new Intent(EVENT_ACTION_QUERY);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, EXTRA_QUERY_ID, queryId);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, EXTRA_QUERY_RESULT, results);
        safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(this.broadcastManager, intent);
    }

    private int getDownloadsLimit() {
        return this.sharedPreferences.getInt(EXTRA_CONCURRENT_DOWNLOADS_LIMIT, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDownloadsLimit(int limit) {
        if (limit < 1) {
            limit = 1;
        }
        this.downloadsLimit = limit;
        this.sharedPreferences.edit().putInt(EXTRA_CONCURRENT_DOWNLOADS_LIMIT, limit).apply();
        if (this.activeDownloads.size() > 0) {
            interruptActiveDownloads();
        }
        startDownload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoggingEnabled(boolean enabled) {
        this.loggingEnabled = enabled;
        this.sharedPreferences.edit().putBoolean(EXTRA_LOGGING_ID, enabled).apply();
        this.databaseHelper.setLoggingEnabled(this.loggingEnabled);
        startDownload();
    }

    private boolean isLoggingEnabled() {
        return this.sharedPreferences.getBoolean(EXTRA_LOGGING_ID, true);
    }

    static boolean isLoggingEnabled(Context context) {
        return context.getSharedPreferences(SHARED_PREFERENCES, 0).getBoolean(EXTRA_LOGGING_ID, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnUpdateInterval(long intervalMs) {
        this.onUpdateInterval = intervalMs;
        this.sharedPreferences.edit().putLong(EXTRA_ON_UPDATE_INTERVAL, intervalMs).apply();
        if (this.activeDownloads.size() > 0) {
            interruptActiveDownloads();
        }
        startDownload();
    }

    private long getOnUpdateInterval() {
        this.onUpdateInterval = this.sharedPreferences.getLong(EXTRA_ON_UPDATE_INTERVAL, 2000L);
        return this.onUpdateInterval;
    }
}
