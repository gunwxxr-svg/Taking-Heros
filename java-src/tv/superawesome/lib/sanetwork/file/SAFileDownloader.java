package tv.superawesome.lib.sanetwork.file;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.safedk.android.internal.partials.SuperAwesomeFilesBridge;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.internal.partials.SuperAwesomeThreadBridge;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class SAFileDownloader {
    private static final String PREFERENCES = "MyPreferences";
    private Context context;
    private Executor executor;
    private boolean isDebug;
    private int timeout;

    public SAFileDownloader(Context context) {
        this.context = null;
        this.timeout = 15000;
        this.isDebug = false;
        this.executor = null;
        this.context = context;
        this.executor = Executors.newSingleThreadExecutor();
    }

    public SAFileDownloader(Context context, Executor executor, boolean isDebug, int timeout) {
        this.context = null;
        this.timeout = 15000;
        this.isDebug = false;
        this.executor = null;
        this.context = context;
        this.executor = executor;
        this.isDebug = isDebug;
        this.timeout = timeout;
    }

    public void downloadFileFrom(String url, SAFileDownloaderInterface listener1) {
        final SAFileDownloaderInterface listener = listener1 != null ? listener1 : new SAFileDownloaderInterface() { // from class: tv.superawesome.lib.sanetwork.file.SAFileDownloader.1
            @Override // tv.superawesome.lib.sanetwork.file.SAFileDownloaderInterface
            public void saDidDownloadFile(boolean success, String key, String filePath) {
            }
        };
        if (this.context == null) {
            listener.saDidDownloadFile(false, null, null);
            return;
        }
        final SAFileItem currentItem = new SAFileItem(url);
        try {
            File file = new File(this.context.getFilesDir(), currentItem.getFileName());
            if (SuperAwesomeFilesBridge.fileExists(file)) {
                sendBack(listener, true, currentItem.getKey(), currentItem.getFilePath());
                return;
            }
        } catch (Exception e) {
        }
        SuperAwesomeThreadBridge.executorExecute(this.executor, new Runnable() { // from class: tv.superawesome.lib.sanetwork.file.SAFileDownloader.2
            /* JADX WARN: Code duplicated, block: B:21:0x00b7 A[Catch: IOException -> 0x0142, TRY_LEAVE, TryCatch #1 {IOException -> 0x0142, blocks: (B:19:0x00b2, B:21:0x00b7), top: B:31:0x00b2 }] */
            @Override // java.lang.Runnable
            public void run() {
                boolean success = true;
                InputStream input = null;
                OutputStream output = null;
                HttpURLConnection connection = null;
                try {
                    connection = (HttpURLConnection) SuperAwesomeNetworkBridge.urlOpenConnection(currentItem.getUrl());
                    connection.setReadTimeout(SAFileDownloader.this.timeout);
                    connection.setConnectTimeout(SAFileDownloader.this.timeout);
                    SuperAwesomeNetworkBridge.urlConnectionConnect(connection);
                    int statusCode = SuperAwesomeNetworkBridge.httpUrlConnectionGetResponseCode(connection);
                    if (statusCode == 200) {
                        input = SuperAwesomeNetworkBridge.urlConnectionGetInputStream(connection);
                        output = SuperAwesomeFilesBridge.contextOpenFileOutput(SAFileDownloader.this.context, currentItem.getFilePath(), 0);
                        int file_size = connection.getContentLength();
                        byte[] data = new byte[4096];
                        long total = 0;
                        while (true) {
                            int count = input.read(data);
                            if (count == -1) {
                                break;
                            }
                            total += (long) count;
                            int percent = (int) ((total / file_size) * 100.0f);
                            if (!SAFileDownloader.this.isDebug && percent % 25 == 0) {
                                Log.d("SuperAwesome", "Have written " + percent + "% of file");
                            }
                            output.write(data, 0, count);
                        }
                    } else {
                        return;
                    }
                } catch (Exception e2) {
                    success = false;
                }
                if (output != null) {
                    try {
                        output.close();
                        if (input != null) {
                            input.close();
                        }
                    } catch (IOException e3) {
                    }
                } else if (input != null) {
                    input.close();
                }
                if (connection != null) {
                    SuperAwesomeNetworkBridge.httpUrlConnectionDisconnect(connection);
                }
                if (success) {
                    SharedPreferences preferences = SAFileDownloader.this.context.getSharedPreferences(SAFileDownloader.PREFERENCES, 0);
                    preferences.edit().putString(currentItem.getKey(), currentItem.getFilePath()).commit();
                    SAFileDownloader.this.sendBack(listener, true, currentItem.getKey(), currentItem.getFilePath());
                    return;
                }
                SAFileDownloader.this.sendBack(listener, false, null, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBack(final SAFileDownloaderInterface listener, final boolean success, final String key, final String diskUrl) {
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: tv.superawesome.lib.sanetwork.file.SAFileDownloader.3
                @Override // java.lang.Runnable
                public void run() {
                    if (listener != null) {
                        listener.saDidDownloadFile(success, key, diskUrl);
                    }
                }
            });
        } catch (Exception e) {
            if (listener != null) {
                listener.saDidDownloadFile(success, key, diskUrl);
            }
        }
    }

    public static void cleanup(Context context) {
        if (context != null) {
            SharedPreferences preferences = context.getSharedPreferences(PREFERENCES, 0);
            for (String key : preferences.getAll().keySet()) {
                try {
                    String filename = preferences.getString(key, null);
                    if (filename != null) {
                        String str = context.getFilesDir() + "/" + filename;
                        File file = new File(context.getFilesDir(), filename);
                        if (SuperAwesomeFilesBridge.fileExists(file)) {
                            boolean hasBeenDeleted = SuperAwesomeFilesBridge.fileDelete(file);
                            Log.d("SuperAwesome", "Have deleted " + filename + " ==> " + hasBeenDeleted);
                        }
                        preferences.edit().remove(key).commit();
                    }
                } catch (ClassCastException e) {
                }
            }
            preferences.edit().commit();
        }
    }
}
