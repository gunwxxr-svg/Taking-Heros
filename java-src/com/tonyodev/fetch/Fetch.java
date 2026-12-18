package com.tonyodev.fetch;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FetchFilesBridge;
import com.safedk.android.internal.partials.FetchThreadBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.callback.FetchCall;
import com.tonyodev.fetch.callback.FetchTask;
import com.tonyodev.fetch.exception.EnqueueException;
import com.tonyodev.fetch.listener.FetchListener;
import com.tonyodev.fetch.request.Request;
import com.tonyodev.fetch.request.RequestInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Fetch implements FetchConst {
    private static final FetchCallRunnable.Callback callsCallback = null;
    private static final ConcurrentMap<Request, FetchCallRunnable> callsMap = null;
    private static final Handler mainHandler = null;
    private final LocalBroadcastManager broadcastManager;
    private final Context context;
    private final DatabaseHelper dbHelper;
    private final List<FetchListener> listeners = new ArrayList();
    private volatile boolean isReleased = false;
    private final BroadcastReceiver updateReceiver = new AnonymousClass4(this);
    private final BroadcastReceiver networkReceiver = new AnonymousClass5(this);

    static {
        Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch;-><clinit>()V");
        if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;-><clinit>()V");
            safedk_Fetch_clinit_d2cf3e7efe9df70d098fa3043f680339();
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;-><clinit>()V");
        }
    }

    static void safedk_Fetch_clinit_d2cf3e7efe9df70d098fa3043f680339() {
        mainHandler = new Handler(Looper.getMainLooper());
        callsMap = new ConcurrentHashMap();
        callsCallback = new FetchCallRunnable.Callback() { // from class: com.tonyodev.fetch.Fetch.1
            @Override // com.tonyodev.fetch.FetchCallRunnable.Callback
            public void onDone(Request request) {
                Fetch.callsMap.remove(request);
            }
        };
    }

    private Fetch(Context context) {
        this.context = context.getApplicationContext();
        this.broadcastManager = LocalBroadcastManager.getInstance(this.context);
        this.dbHelper = DatabaseHelper.getInstance(this.context);
        this.dbHelper.setLoggingEnabled(isLoggingEnabled());
        this.broadcastManager.registerReceiver(this.updateReceiver, FetchService.getEventUpdateFilter());
        this.context.registerReceiver(this.networkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        startService(this.context);
    }

    public static void startService(@NonNull Context context) {
        FetchService.processPendingRequests(context);
    }

    public static Fetch getInstance(@NonNull Context context) {
        return newInstance(context);
    }

    public static Fetch newInstance(@NonNull Context context) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        return new Fetch(context);
    }

    public static void call(@NonNull Request request, @NonNull FetchCall<String> fetchCall) {
        if (request == null) {
            throw new NullPointerException("Request cannot be null");
        }
        if (fetchCall == null) {
            throw new NullPointerException("FetchCall cannot be null");
        }
        if (!callsMap.containsKey(request)) {
            FetchCallRunnable callRunnable = new FetchCallRunnable(request, fetchCall, callsCallback);
            callsMap.put(request, callRunnable);
            FetchThreadBridge.threadStart(new Thread(callRunnable));
        }
    }

    public static void cancelCall(@NonNull Request request) {
        FetchCallRunnable fetchCallRunnable;
        if (request != null && callsMap.containsKey(request) && (fetchCallRunnable = callsMap.get(request)) != null) {
            fetchCallRunnable.interrupt();
        }
    }

    public void release() {
        if (!isReleased()) {
            setReleased(true);
            this.listeners.clear();
            this.broadcastManager.unregisterReceiver(this.updateReceiver);
            this.context.unregisterReceiver(this.networkReceiver);
        }
    }

    public void addFetchListener(@NonNull FetchListener fetchListener) {
        Utils.throwIfNotUsable(this);
        if (fetchListener == null) {
            throw new NullPointerException("fetchListener cannot be null");
        }
        if (!this.listeners.contains(fetchListener)) {
            this.listeners.add(fetchListener);
        }
    }

    public void removeFetchListener(@NonNull FetchListener fetchListener) {
        Utils.throwIfNotUsable(this);
        if (fetchListener != null) {
            this.listeners.remove(fetchListener);
        }
    }

    public void removeFetchListeners() {
        Utils.throwIfNotUsable(this);
        this.listeners.clear();
    }

    public long enqueue(@NonNull Request request) {
        Utils.throwIfNotUsable(this);
        if (request == null) {
            throw new NullPointerException("Request cannot be null");
        }
        long id = Utils.generateRequestId();
        try {
            String url = request.getUrl();
            String filePath = request.getFilePath();
            int priority = request.getPriority();
            String headers = Utils.headerListToString(request.getHeaders(), isLoggingEnabled());
            long downloadedBytes = 0;
            File file = Utils.getFile(filePath);
            if (FetchFilesBridge.fileExists(file)) {
                downloadedBytes = FetchFilesBridge.fileLength(file);
            }
            boolean enqueued = this.dbHelper.insert(id, url, filePath, FetchConst.STATUS_QUEUED, headers, downloadedBytes, 0L, priority, -1);
            if (!enqueued) {
                throw new EnqueueException("could not insert request", FetchConst.ERROR_ENQUEUE_ERROR);
            }
            startService(this.context);
            return id;
        } catch (EnqueueException e) {
            if (isLoggingEnabled()) {
                e.printStackTrace();
            }
            return -1L;
        }
    }

    @NonNull
    public List<Long> enqueue(@NonNull List<Request> requests) {
        Utils.throwIfNotUsable(this);
        if (requests == null) {
            throw new NullPointerException("Request list cannot be null");
        }
        if (requests.size() < 1) {
            return new ArrayList(0);
        }
        List<Long> ids = new ArrayList<>(requests.size());
        new ArrayList();
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.dbHelper.getInsertStatementOpen());
            for (Request request : requests) {
                long id = -1;
                if (request != null) {
                    id = Utils.generateRequestId();
                    String url = request.getUrl();
                    String filePath = request.getFilePath();
                    String headers = Utils.headerListToString(request.getHeaders(), isLoggingEnabled());
                    int priority = request.getPriority();
                    long downloadedBytes = 0;
                    File file = Utils.getFile(filePath);
                    if (FetchFilesBridge.fileExists(file)) {
                        downloadedBytes = FetchFilesBridge.fileLength(file);
                    }
                    String statement = this.dbHelper.getRowInsertStatement(id, url, filePath, FetchConst.STATUS_QUEUED, headers, downloadedBytes, 0L, priority, -1);
                    stringBuilder.append(statement).append(", ");
                }
                ids.add(Long.valueOf(id));
            }
            stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length()).append(this.dbHelper.getInsertStatementClose());
            boolean inserted = this.dbHelper.insert(stringBuilder.toString());
            if (!inserted) {
                throw new EnqueueException("could not insert requests", FetchConst.ERROR_ENQUEUE_ERROR);
            }
            startService(this.context);
            return ids;
        } catch (EnqueueException e) {
            if (isLoggingEnabled()) {
                e.printStackTrace();
            }
            ids.clear();
            for (int i = 0; i < requests.size(); i++) {
                ids.add(-1L);
            }
            return ids;
        }
    }

    public void remove(long id) {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_REMOVE);
        extras.putLong(FetchService.EXTRA_ID, id);
        FetchService.sendToService(this.context, extras);
    }

    public void removeAll() {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_REMOVE_ALL);
        FetchService.sendToService(this.context, extras);
    }

    public void removeRequest(long id) {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_REMOVE_REQUEST);
        extras.putLong(FetchService.EXTRA_ID, id);
        FetchService.sendToService(this.context, extras);
    }

    public void removeRequests() {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_REMOVE_REQUEST_ALL);
        FetchService.sendToService(this.context, extras);
    }

    public void pause(long id) {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_PAUSE);
        extras.putLong(FetchService.EXTRA_ID, id);
        FetchService.sendToService(this.context, extras);
    }

    public void resume(long id) {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_RESUME);
        extras.putLong(FetchService.EXTRA_ID, id);
        FetchService.sendToService(this.context, extras);
    }

    public void setAllowedNetwork(int networkType) {
        Utils.throwIfNotUsable(this);
        new Settings(this.context).setAllowedNetwork(networkType).apply();
    }

    public void setPriority(long id, int priority) {
        Utils.throwIfNotUsable(this);
        int priorityType = 600;
        if (priority == 601) {
            priorityType = 601;
        }
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_PRIORITY);
        extras.putLong(FetchService.EXTRA_ID, id);
        extras.putInt(FetchService.EXTRA_PRIORITY, priorityType);
        FetchService.sendToService(this.context, extras);
    }

    public void retry(long id) {
        Utils.throwIfNotUsable(this);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_RETRY);
        extras.putLong(FetchService.EXTRA_ID, id);
        FetchService.sendToService(this.context, extras);
    }

    @Nullable
    public synchronized RequestInfo get(long id) {
        Cursor cursor;
        Utils.throwIfNotUsable(this);
        cursor = this.dbHelper.get(id);
        return Utils.cursorToRequestInfo(cursor, true, isLoggingEnabled());
    }

    @NonNull
    public synchronized List<RequestInfo> get() {
        Cursor cursor;
        Utils.throwIfNotUsable(this);
        cursor = this.dbHelper.get();
        return Utils.cursorToRequestInfoList(cursor, true, isLoggingEnabled());
    }

    @NonNull
    public synchronized List<RequestInfo> get(long... ids) {
        List<RequestInfo> listCursorToRequestInfoList;
        Utils.throwIfNotUsable(this);
        if (ids == null) {
            listCursorToRequestInfoList = new ArrayList<>();
        } else {
            Cursor cursor = this.dbHelper.get(ids);
            listCursorToRequestInfoList = Utils.cursorToRequestInfoList(cursor, true, isLoggingEnabled());
        }
        return listCursorToRequestInfoList;
    }

    @NonNull
    public synchronized List<RequestInfo> getByStatus(int status) {
        Cursor cursor;
        Utils.throwIfNotUsable(this);
        Utils.throwIfInvalidStatus(status);
        cursor = this.dbHelper.getByStatus(status);
        return Utils.cursorToRequestInfoList(cursor, true, isLoggingEnabled());
    }

    @Nullable
    public synchronized RequestInfo get(@NonNull Request request) {
        Cursor cursor;
        Utils.throwIfNotUsable(this);
        if (request == null) {
            throw new NullPointerException("Request cannot be null.");
        }
        cursor = this.dbHelper.getByUrlAndFilePath(request.getUrl(), request.getFilePath());
        return Utils.cursorToRequestInfo(cursor, true, isLoggingEnabled());
    }

    @Nullable
    public synchronized File getDownloadedFile(long id) {
        File file;
        Utils.throwIfNotUsable(this);
        Cursor cursor = this.dbHelper.get(id);
        RequestInfo requestInfo = Utils.cursorToRequestInfo(cursor, true, isLoggingEnabled());
        if (requestInfo == null || requestInfo.getStatus() != 903) {
            file = null;
        } else {
            file = Utils.getFile(requestInfo.getFilePath());
            if (!FetchFilesBridge.fileExists(file)) {
                file = null;
            }
        }
        return file;
    }

    @Nullable
    public synchronized String getFilePath(long id) {
        RequestInfo requestInfo;
        Utils.throwIfNotUsable(this);
        Cursor cursor = this.dbHelper.get(id);
        requestInfo = Utils.cursorToRequestInfo(cursor, true, isLoggingEnabled());
        return requestInfo == null ? null : requestInfo.getFilePath();
    }

    public long addCompletedDownload(@NonNull String filePath) {
        Utils.throwIfNotUsable(this);
        if (filePath == null) {
            throw new NullPointerException("File path cannot be null");
        }
        try {
            if (!Utils.fileExist(filePath)) {
                throw new EnqueueException("File does not exist at filePath: " + filePath, -102);
            }
            long id = Utils.generateRequestId();
            File file = Utils.getFile(filePath);
            String url = Uri.fromFile(file).toString();
            String headers = Utils.headerListToString(null, isLoggingEnabled());
            long fileSize = FetchFilesBridge.fileLength(file);
            boolean inserted = this.dbHelper.insert(id, url, filePath, FetchConst.STATUS_DONE, headers, fileSize, fileSize, 600, -1);
            if (!inserted) {
                throw new EnqueueException("could not insert request:" + filePath, FetchConst.ERROR_ENQUEUE_ERROR);
            }
            return id;
        } catch (EnqueueException e) {
            if (isLoggingEnabled()) {
                e.printStackTrace();
            }
            return -1L;
        }
    }

    @NonNull
    public List<Long> addCompletedDownloads(@NonNull List<String> filePaths) {
        Utils.throwIfNotUsable(this);
        if (filePaths == null) {
            throw new NullPointerException("Request list cannot be null");
        }
        if (filePaths.size() < 1) {
            return new ArrayList(0);
        }
        List<Long> ids = new ArrayList<>(filePaths.size());
        new ArrayList();
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.dbHelper.getInsertStatementOpen());
            for (String path : filePaths) {
                long id = -1;
                if (path != null) {
                    File file = Utils.getFile(path);
                    if (!FetchFilesBridge.fileExists(file)) {
                        break;
                    }
                    id = Utils.generateRequestId();
                    String url = Uri.fromFile(file).toString();
                    String headers = Utils.headerListToString(null, isLoggingEnabled());
                    long downloadedBytes = FetchFilesBridge.fileLength(file);
                    String statement = this.dbHelper.getRowInsertStatement(id, url, path, FetchConst.STATUS_DONE, headers, downloadedBytes, downloadedBytes, 600, -1);
                    stringBuilder.append(statement).append(",");
                }
                ids.add(Long.valueOf(id));
            }
            stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length()).append(this.dbHelper.getInsertStatementClose());
            boolean inserted = this.dbHelper.insert(stringBuilder.toString());
            if (!inserted) {
                throw new EnqueueException("could not insert requests", FetchConst.ERROR_ENQUEUE_ERROR);
            }
            return ids;
        } catch (EnqueueException e) {
            if (isLoggingEnabled()) {
                e.printStackTrace();
            }
            ids.clear();
            for (int i = 0; i < filePaths.size(); i++) {
                ids.add(-1L);
            }
            return ids;
        }
    }

    public void runOnBackgroundThread(@NonNull final FetchTask fetchTask) {
        Utils.throwIfNotUsable(this);
        Utils.throwIfFetchTaskNull(fetchTask);
        FetchThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.tonyodev.fetch.Fetch.2
            @Override // java.lang.Runnable
            public void run() {
                Fetch fetch = Fetch.newInstance(Fetch.this.context);
                fetchTask.onProcess(fetch);
                fetch.release();
            }
        }));
    }

    public void runOnMainThread(@NonNull final FetchTask fetchTask) {
        Utils.throwIfNotUsable(this);
        Utils.throwIfFetchTaskNull(fetchTask);
        mainHandler.post(new Runnable() { // from class: com.tonyodev.fetch.Fetch.3
            @Override // java.lang.Runnable
            public void run() {
                Fetch fetch = Fetch.newInstance(Fetch.this.context);
                fetchTask.onProcess(fetch);
                fetch.release();
            }
        });
    }

    public synchronized boolean contains(@NonNull Request request) {
        Cursor cursor;
        Utils.throwIfNotUsable(this);
        if (request == null) {
            throw new NullPointerException("Request cannot be null.");
        }
        cursor = this.dbHelper.getByUrlAndFilePath(request.getUrl(), request.getFilePath());
        return Utils.containsRequest(cursor, true);
    }

    public boolean isValid() {
        return !isReleased();
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.Fetch$4, reason: invalid class name */
    class AnonymousClass4 extends BroadcastReceiver {
        private long downloadedBytes;
        private int error;
        private long fileSize;
        private long id;
        private int progress;
        private int status;
        final /* synthetic */ Fetch this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass4(Fetch this$0) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch$4;-><init>(Lcom/tonyodev/fetch/Fetch;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$4;-><init>(Lcom/tonyodev/fetch/Fetch;)V");
        }

        public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
            if (p0 == null) {
                return 0;
            }
            return p0.getIntExtra(p1, p2);
        }

        public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
            if (p0 == null) {
                return 0L;
            }
            return p0.getLongExtra(p1, p2);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_Fetch$4_onReceive_057f95fdc5da49b3d1e758f2a8c014d5(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass4(Fetch p1, StartTimeStats p2) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch$4;-><init>(Lcom/tonyodev/fetch/Fetch;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/Fetch$4;-><init>(Lcom/tonyodev/fetch/Fetch;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_Fetch$4_onReceive_057f95fdc5da49b3d1e758f2a8c014d5(Context p0, Intent p1) {
            if (p1 != null) {
                this.id = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(p1, FetchService.EXTRA_ID, -1L);
                this.status = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, FetchService.EXTRA_STATUS, -1);
                this.progress = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, FetchService.EXTRA_PROGRESS, -1);
                this.downloadedBytes = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(p1, FetchService.EXTRA_DOWNLOADED_BYTES, -1L);
                this.fileSize = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(p1, FetchService.EXTRA_FILE_SIZE, -1L);
                this.error = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, FetchService.EXTRA_ERROR, -1);
                try {
                    Iterator<FetchListener> listenerIterator = this.this$0.getListenerIterator();
                    while (listenerIterator.hasNext()) {
                        FetchListener listener = listenerIterator.next();
                        listener.onUpdate(this.id, this.status, this.progress, this.downloadedBytes, this.fileSize, this.error);
                    }
                } catch (Exception e) {
                    if (this.this$0.isLoggingEnabled()) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tonyodev.fetch.Fetch$5, reason: invalid class name */
    class AnonymousClass5 extends BroadcastReceiver {
        final /* synthetic */ Fetch this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass5(Fetch this$0) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch$5;-><init>(Lcom/tonyodev/fetch/Fetch;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$5;-><init>(Lcom/tonyodev/fetch/Fetch;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch$5;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch$5;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_Fetch$5_onReceive_bc479874a61d4dc8f3421f2df7bcb859(context, intent);
                startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$5;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass5(Fetch p1, StartTimeStats p2) {
            Logger.d("Fetch|SafeDK: Execution> Lcom/tonyodev/fetch/Fetch$5;-><init>(Lcom/tonyodev/fetch/Fetch;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tonyodev.fetch|Lcom/tonyodev/fetch/Fetch$5;-><init>(Lcom/tonyodev/fetch/Fetch;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_Fetch$5_onReceive_bc479874a61d4dc8f3421f2df7bcb859(Context p0, Intent p1) {
            FetchService.processPendingRequests(p0);
        }
    }

    boolean isReleased() {
        return this.isReleased;
    }

    private void setReleased(boolean released) {
        this.isReleased = released;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLoggingEnabled() {
        return FetchService.isLoggingEnabled(this.context);
    }

    public void enableLogging(boolean enabled) {
        Utils.throwIfNotUsable(this);
        new Settings(this.context).enableLogging(enabled).apply();
    }

    public void setConcurrentDownloadsLimit(int limit) {
        Utils.throwIfNotUsable(this);
        new Settings(this.context).setConcurrentDownloadsLimit(limit).apply();
    }

    public void setOnUpdateInterval(long intervalMs) {
        Utils.throwIfNotUsable(this);
        new Settings(this.context).setOnUpdateInterval(intervalMs).apply();
    }

    public void updateUrlForRequest(long id, @Nullable String url) {
        Utils.throwIfNotUsable(this);
        if (url == null) {
            throw new NullPointerException("Url cannot be null");
        }
        Utils.throwIfInvalidUrl(url);
        Bundle extras = new Bundle();
        extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_UPDATE_REQUEST_URL);
        extras.putLong(FetchService.EXTRA_ID, id);
        extras.putString(FetchService.EXTRA_URL, url);
        FetchService.sendToService(this.context, extras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator<FetchListener> getListenerIterator() {
        return this.listeners.iterator();
    }

    public static class Settings {
        private final Context context;
        private final List<Bundle> settings = new ArrayList();

        public Settings(@NonNull Context context) {
            if (context == null) {
                throw new NullPointerException("Context cannot be null");
            }
            this.context = context;
        }

        public Settings enableLogging(boolean enabled) {
            Bundle extras = new Bundle();
            extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_LOGGING);
            extras.putBoolean(FetchService.EXTRA_LOGGING_ID, enabled);
            this.settings.add(extras);
            return this;
        }

        public Settings setAllowedNetwork(int networkType) {
            int type = 200;
            if (networkType == 201) {
                type = FetchConst.NETWORK_WIFI;
            }
            Bundle extras = new Bundle();
            extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_NETWORK);
            extras.putInt(FetchService.EXTRA_NETWORK_ID, type);
            this.settings.add(extras);
            return this;
        }

        public Settings setConcurrentDownloadsLimit(int limit) {
            Bundle extras = new Bundle();
            extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_CONCURRENT_DOWNLOADS_LIMIT);
            extras.putInt(FetchService.EXTRA_CONCURRENT_DOWNLOADS_LIMIT, limit);
            this.settings.add(extras);
            return this;
        }

        public Settings setOnUpdateInterval(long intervalMs) {
            Bundle extras = new Bundle();
            extras.putInt(FetchService.ACTION_TYPE, FetchService.ACTION_ON_UPDATE_INTERVAL);
            extras.putLong(FetchService.EXTRA_ON_UPDATE_INTERVAL, intervalMs);
            this.settings.add(extras);
            return this;
        }

        public void apply() {
            for (Bundle setting : this.settings) {
                FetchService.sendToService(this.context, setting);
            }
        }
    }
}
