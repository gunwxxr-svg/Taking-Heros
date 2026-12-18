package com.tonyodev.fetch;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.NonNull;
import android.support.v4.content.LocalBroadcastManager;
import com.applovin.sdk.AppLovinErrorCodes;
import com.outfit7.talkingtom.food.buy.FoodBuyState;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FetchFilesBridge;
import com.safedk.android.internal.partials.FetchNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tonyodev.fetch.exception.DownloadInterruptedException;
import com.tonyodev.fetch.request.Header;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class FetchRunnable implements Runnable {
    private static final String ACTION_DONE = "com.tonyodev.fetch.action_done";
    private static final String EXTRA_ID = "com.tonyodev.fetch.extra_id";
    private final LocalBroadcastManager broadcastManager;
    private final Context context;
    private final DatabaseHelper databaseHelper;
    private long downloadedBytes;
    private final String filePath;
    private long fileSize;
    private final List<Header> headers;
    private HttpURLConnection httpURLConnection;
    private final long id;
    private BufferedInputStream input;
    private volatile boolean interrupted = false;
    private final boolean loggingEnabled;
    private final long onUpdateInterval;
    private RandomAccessFile output;
    private int progress;
    private final String url;

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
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

    @NonNull
    static IntentFilter getDoneFilter() {
        return new IntentFilter(ACTION_DONE);
    }

    FetchRunnable(@NonNull Context context, long id, @NonNull String url, @NonNull String filePath, @NonNull List<Header> headers, long fileSize, boolean loggingEnabled, long onUpdateInterval) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        if (url == null) {
            throw new NullPointerException("Url cannot be null");
        }
        if (filePath == null) {
            throw new NullPointerException("FilePath cannot be null");
        }
        if (headers == null) {
            this.headers = new ArrayList();
        } else {
            this.headers = headers;
        }
        this.id = id;
        this.url = url;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.context = context.getApplicationContext();
        this.broadcastManager = LocalBroadcastManager.getInstance(this.context);
        this.databaseHelper = DatabaseHelper.getInstance(this.context);
        this.loggingEnabled = loggingEnabled;
        this.onUpdateInterval = onUpdateInterval;
        this.databaseHelper.setLoggingEnabled(loggingEnabled);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                setHttpConnectionPrefs();
                Utils.createFileOrThrow(this.filePath);
                this.downloadedBytes = Utils.getFileSize(this.filePath);
                this.progress = Utils.getProgress(this.downloadedBytes, this.fileSize);
                this.databaseHelper.updateFileBytes(this.id, this.downloadedBytes, this.fileSize);
                this.httpURLConnection.setRequestProperty("Range", "bytes=" + this.downloadedBytes + "-");
                if (isInterrupted()) {
                    throw new DownloadInterruptedException("DIE", -118);
                }
                FetchNetworkBridge.urlConnectionConnect(this.httpURLConnection);
                int responseCode = FetchNetworkBridge.httpUrlConnectionGetResponseCode(this.httpURLConnection);
                if (isResponseOk(responseCode)) {
                    if (isInterrupted()) {
                        throw new DownloadInterruptedException("DIE", -118);
                    }
                    if (this.fileSize < 1) {
                        setContentLength();
                        this.databaseHelper.updateFileBytes(this.id, this.downloadedBytes, this.fileSize);
                        this.progress = Utils.getProgress(this.downloadedBytes, this.fileSize);
                    }
                    this.output = FetchFilesBridge.randomAccessFileCtor(this.filePath, "rw");
                    if (responseCode == 206) {
                        this.output.seek(this.downloadedBytes);
                    } else {
                        this.output.seek(0L);
                    }
                    this.input = new BufferedInputStream(FetchNetworkBridge.urlConnectionGetInputStream(this.httpURLConnection));
                    writeToFileAndPost();
                    this.databaseHelper.updateFileBytes(this.id, this.downloadedBytes, this.fileSize);
                    if (isInterrupted()) {
                        throw new DownloadInterruptedException("DIE", -118);
                    }
                    if (this.downloadedBytes >= this.fileSize && !isInterrupted()) {
                        if (this.fileSize < 1) {
                            this.fileSize = Utils.getFileSize(this.filePath);
                            this.databaseHelper.updateFileBytes(this.id, this.downloadedBytes, this.fileSize);
                            this.progress = Utils.getProgress(this.downloadedBytes, this.fileSize);
                        } else {
                            this.progress = Utils.getProgress(this.downloadedBytes, this.fileSize);
                        }
                        boolean updated = this.databaseHelper.updateStatus(this.id, FetchConst.STATUS_DONE, -1);
                        if (updated) {
                            Utils.sendEventUpdate(this.broadcastManager, this.id, FetchConst.STATUS_DONE, this.progress, this.downloadedBytes, this.fileSize, -1);
                        }
                    }
                    release();
                    broadcastDone();
                    return;
                }
                throw new IllegalStateException("SSRV:" + responseCode);
            } catch (Exception exception) {
                if (this.loggingEnabled) {
                    exception.printStackTrace();
                }
                int error = ErrorUtils.getCode(exception.getMessage());
                if (canRetry(error)) {
                    boolean updated2 = this.databaseHelper.updateStatus(this.id, FetchConst.STATUS_QUEUED, -1);
                    if (updated2) {
                        Utils.sendEventUpdate(this.broadcastManager, this.id, FetchConst.STATUS_QUEUED, this.progress, this.downloadedBytes, this.fileSize, -1);
                    }
                } else {
                    boolean updated3 = this.databaseHelper.updateStatus(this.id, FetchConst.STATUS_ERROR, error);
                    if (updated3) {
                        Utils.sendEventUpdate(this.broadcastManager, this.id, FetchConst.STATUS_ERROR, this.progress, this.downloadedBytes, this.fileSize, error);
                    }
                }
                release();
                broadcastDone();
            }
        } catch (Throwable th) {
            release();
            broadcastDone();
            throw th;
        }
    }

    private void setHttpConnectionPrefs() throws IOException {
        URL httpUrl = new URL(this.url);
        this.httpURLConnection = (HttpURLConnection) FetchNetworkBridge.urlOpenConnection(httpUrl);
        this.httpURLConnection.setRequestMethod(Values.GET);
        this.httpURLConnection.setReadTimeout(FoodBuyState.LOADING_CLIP_TIMEOUT);
        this.httpURLConnection.setConnectTimeout(15000);
        this.httpURLConnection.setUseCaches(false);
        this.httpURLConnection.setDefaultUseCaches(false);
        this.httpURLConnection.setInstanceFollowRedirects(true);
        this.httpURLConnection.setDoInput(true);
        for (Header header : this.headers) {
            this.httpURLConnection.addRequestProperty(header.getHeader(), header.getValue());
        }
    }

    private boolean isResponseOk(int responseCode) {
        switch (responseCode) {
            case 200:
            case 202:
            case 206:
                return true;
            default:
                return false;
        }
    }

    private void setContentLength() {
        try {
            this.fileSize = this.downloadedBytes + Long.valueOf(this.httpURLConnection.getHeaderField("Content-Length")).longValue();
        } catch (Exception e) {
            this.fileSize = -1L;
        }
    }

    private void writeToFileAndPost() throws IOException {
        byte[] buffer = new byte[1024];
        long startTime = System.nanoTime();
        while (true) {
            int read = this.input.read(buffer, 0, 1024);
            if (read != -1 && !isInterrupted()) {
                this.output.write(buffer, 0, read);
                this.downloadedBytes += (long) read;
                long stopTime = System.nanoTime();
                if (Utils.hasIntervalElapsed(startTime, stopTime, this.onUpdateInterval) && !isInterrupted()) {
                    this.progress = Utils.getProgress(this.downloadedBytes, this.fileSize);
                    Utils.sendEventUpdate(this.broadcastManager, this.id, FetchConst.STATUS_DOWNLOADING, this.progress, this.downloadedBytes, this.fileSize, -1);
                    this.databaseHelper.updateFileBytes(this.id, this.downloadedBytes, this.fileSize);
                    startTime = System.nanoTime();
                }
            } else {
                return;
            }
        }
    }

    private boolean canRetry(int error) {
        if (!Utils.isNetworkAvailable(this.context)) {
            return true;
        }
        switch (error) {
            case -118:
            case FetchConst.ERROR_CONNECTION_TIMEOUT /* -104 */:
            case AppLovinErrorCodes.NO_NETWORK /* -103 */:
                return true;
            default:
                return false;
        }
    }

    private void release() {
        try {
            if (this.input != null) {
                this.input.close();
            }
        } catch (IOException e) {
            if (this.loggingEnabled) {
                e.printStackTrace();
            }
        }
        try {
            if (this.output != null) {
                this.output.close();
            }
        } catch (IOException e2) {
            if (this.loggingEnabled) {
                e2.printStackTrace();
            }
        }
        if (this.httpURLConnection != null) {
            FetchNetworkBridge.httpUrlConnectionDisconnect(this.httpURLConnection);
        }
    }

    private void broadcastDone() {
        Intent intent = new Intent(ACTION_DONE);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, "com.tonyodev.fetch.extra_id", this.id);
        safedk_LocalBroadcastManager_sendBroadcast_c3ce5c9ab2f76b5594114e40653d0d3b(this.broadcastManager, intent);
    }

    private boolean isInterrupted() {
        return this.interrupted;
    }

    synchronized void interrupt() {
        this.interrupted = true;
    }

    synchronized long getId() {
        return this.id;
    }

    static long getIdFromIntent(Intent intent) {
        if (intent == null) {
            return -1L;
        }
        return safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, "com.tonyodev.fetch.extra_id", -1L);
    }
}
