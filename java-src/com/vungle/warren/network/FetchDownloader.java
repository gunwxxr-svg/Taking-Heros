package com.vungle.warren.network;

import android.content.Context;
import android.support.annotation.NonNull;
import android.util.Log;
import android.util.Pair;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tonyodev.fetch.BuildConfig;
import com.tonyodev.fetch.Fetch;
import com.tonyodev.fetch.listener.FetchListener;
import com.tonyodev.fetch.request.Request;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.utility.FileUtility;
import com.vungle.warren.utility.UnzipUtility;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class FetchDownloader implements Downloader, FetchListener {
    private static final String DOWNLOADS_FOLDER = "downloads_vungle";
    private static final String TAG = null;
    private Context context;
    private int downloadCount = 0;
    protected Fetch fetch;
    protected HashMap<Long, Pair<Downloader.Listener, File>> operations;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/network/FetchDownloader;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/network/FetchDownloader;-><clinit>()V");
            safedk_FetchDownloader_clinit_4e1df8345ea75b004e890e89119d29a4();
            startTimeStats.stopMeasure("Lcom/vungle/warren/network/FetchDownloader;-><clinit>()V");
        }
    }

    public static void safedk_Fetch$Settings_apply_b079bac4cb8dcf1ce950522f0b2d2eb2(Fetch.Settings p0) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch$Settings;->apply()V");
        if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch$Settings;->apply()V");
            p0.apply();
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$Settings;->apply()V");
        }
    }

    public static Fetch.Settings safedk_Fetch$Settings_enableLogging_72c404f93d2e5bb7a06ca3a2b5a75ff1(Fetch.Settings p0, boolean p1) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch$Settings;->enableLogging(Z)Lcom/tonyodev/fetch/Fetch$Settings;");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch$Settings;->enableLogging(Z)Lcom/tonyodev/fetch/Fetch$Settings;");
        Fetch.Settings settingsEnableLogging = p0.enableLogging(p1);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$Settings;->enableLogging(Z)Lcom/tonyodev/fetch/Fetch$Settings;");
        return settingsEnableLogging;
    }

    public static Fetch.Settings safedk_Fetch$Settings_init_0afebe2b7aaebbe62bdf0b51784d7826(Context p0) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch$Settings;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch$Settings;-><init>(Landroid/content/Context;)V");
        Fetch.Settings settings = new Fetch.Settings(p0);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch$Settings;-><init>(Landroid/content/Context;)V");
        return settings;
    }

    public static void safedk_Fetch_addFetchListener_4d79c8a49dd4eb3ceac23dc09cb93cd0(Fetch p0, FetchListener p1) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->addFetchListener(Lcom/tonyodev/fetch/listener/FetchListener;)V");
        if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->addFetchListener(Lcom/tonyodev/fetch/listener/FetchListener;)V");
            p0.addFetchListener(p1);
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->addFetchListener(Lcom/tonyodev/fetch/listener/FetchListener;)V");
        }
    }

    public static long safedk_Fetch_enqueue_f56762c3fbc8b294b1a53140f8ce821b(Fetch p0, Request p1) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->enqueue(Lcom/tonyodev/fetch/request/Request;)J");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->enqueue(Lcom/tonyodev/fetch/request/Request;)J");
        long jEnqueue = p0.enqueue(p1);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->enqueue(Lcom/tonyodev/fetch/request/Request;)J");
        return jEnqueue;
    }

    public static File safedk_Fetch_getDownloadedFile_7c15879853651283070786d3f63e1fb4(Fetch p0, long p1) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->getDownloadedFile(J)Ljava/io/File;");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return (File) DexBridge.generateEmptyObject("Ljava/io/File;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->getDownloadedFile(J)Ljava/io/File;");
        File downloadedFile = p0.getDownloadedFile(p1);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->getDownloadedFile(J)Ljava/io/File;");
        return downloadedFile;
    }

    public static Fetch safedk_Fetch_getInstance_b0dc2b56d83a6086488451f89600bc2f(Context p0) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->getInstance(Landroid/content/Context;)Lcom/tonyodev/fetch/Fetch;");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->getInstance(Landroid/content/Context;)Lcom/tonyodev/fetch/Fetch;");
        Fetch fetch = Fetch.getInstance(p0);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->getInstance(Landroid/content/Context;)Lcom/tonyodev/fetch/Fetch;");
        return fetch;
    }

    public static boolean safedk_Fetch_isValid_22da1f4204b6a44f96210bd41bd23b98(Fetch p0) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->isValid()Z");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->isValid()Z");
        boolean zIsValid = p0.isValid();
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->isValid()Z");
        return zIsValid;
    }

    public static void safedk_Fetch_release_65510bd8211bfbe3a5edcf96a1149269(Fetch p0) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->release()V");
        if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->release()V");
            p0.release();
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->release()V");
        }
    }

    public static void safedk_Fetch_removeAll_be821183bd81a87c6d98eed31558e435(Fetch p0) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/Fetch;->removeAll()V");
        if (DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/Fetch;->removeAll()V");
            p0.removeAll();
            startTimeStats.stopMeasure("Lcom/tonyodev/fetch/Fetch;->removeAll()V");
        }
    }

    public static Request safedk_Request_init_308ff27e8dd8f3be1483bb0b7aa2c566(String p0, String p1, String p2) {
        Logger.d("Fetch|SafeDK: Call> Lcom/tonyodev/fetch/request/Request;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled(BuildConfig.APPLICATION_ID)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(BuildConfig.APPLICATION_ID, "Lcom/tonyodev/fetch/request/Request;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        Request request = new Request(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/tonyodev/fetch/request/Request;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        return request;
    }

    static void safedk_FetchDownloader_clinit_4e1df8345ea75b004e890e89119d29a4() {
        TAG = FetchDownloader.class.getSimpleName();
    }

    public FetchDownloader(Context context) {
        this.fetch = safedk_Fetch_getInstance_b0dc2b56d83a6086488451f89600bc2f(context);
        safedk_Fetch_addFetchListener_4d79c8a49dd4eb3ceac23dc09cb93cd0(this.fetch, this);
        safedk_Fetch_removeAll_be821183bd81a87c6d98eed31558e435(this.fetch);
        this.operations = new HashMap<>();
        this.context = context;
        safedk_Fetch$Settings_apply_b079bac4cb8dcf1ce950522f0b2d2eb2(safedk_Fetch$Settings_enableLogging_72c404f93d2e5bb7a06ca3a2b5a75ff1(safedk_Fetch$Settings_init_0afebe2b7aaebbe62bdf0b51784d7826(context), true));
    }

    @Override // com.vungle.warren.network.Downloader
    public boolean download(@NonNull String url, @NonNull File destination, @NonNull Downloader.Listener listener) throws IllegalStateException, IOException, IllegalArgumentException {
        if (VungleFilesBridge.fileExists(destination)) {
            try {
                if (!VungleFilesBridge.fileDelete(destination)) {
                    throw new IOException("Failed to delete file at " + destination.getAbsolutePath());
                }
            } catch (SecurityException secErr) {
                throw new IOException(secErr);
            }
        }
        if (!safedk_Fetch_isValid_22da1f4204b6a44f96210bd41bd23b98(this.fetch)) {
            if (this.context != null) {
                this.fetch = safedk_Fetch_getInstance_b0dc2b56d83a6086488451f89600bc2f(this.context);
                safedk_Fetch_addFetchListener_4d79c8a49dd4eb3ceac23dc09cb93cd0(this.fetch, this);
            } else {
                throw new IllegalStateException("Context is null, application is no longer running");
            }
        }
        String strFileGetPath = VungleFilesBridge.fileGetPath(downloadFolder());
        StringBuilder sbAppend = new StringBuilder().append(VungleFilesBridge.fileGetName(destination)).append(" (");
        int i = this.downloadCount;
        this.downloadCount = i + 1;
        Request request = safedk_Request_init_308ff27e8dd8f3be1483bb0b7aa2c566(url, strFileGetPath, sbAppend.append(i).append(")").toString());
        long downloadID = safedk_Fetch_enqueue_f56762c3fbc8b294b1a53140f8ce821b(this.fetch, request);
        this.operations.put(Long.valueOf(downloadID), new Pair<>(listener, destination));
        return true;
    }

    private File downloadFolder() {
        File cacheDir = this.context.getCacheDir();
        return new File(VungleFilesBridge.fileGetPath(cacheDir) + File.separator + DOWNLOADS_FOLDER);
    }

    @Override // com.tonyodev.fetch.listener.FetchListener
    public void onUpdate(long id, int status, int progress, long downloadedBytes, long fileSize, int error) throws Throwable {
        Log.d("FetchDownloader", String.format(Locale.ENGLISH, "%s: %d%% completed, %d/%d , error: %d", Long.valueOf(id), Integer.valueOf(progress), Long.valueOf(downloadedBytes), Long.valueOf(fileSize), Integer.valueOf(error)));
        if (this.operations.containsKey(Long.valueOf(id))) {
            Downloader.Listener processor = (Downloader.Listener) this.operations.get(Long.valueOf(id)).first;
            File dest = (File) this.operations.get(Long.valueOf(id)).second;
            if (processor != null && dest != null) {
                processor.onProgress(progress);
                if (error != -1) {
                    Log.e(TAG, "error: " + error);
                    processor.onError(new IOException("Error downloading !!!"));
                }
                if (progress == 100) {
                    File downloaded = safedk_Fetch_getDownloadedFile_7c15879853651283070786d3f63e1fb4(this.fetch, id);
                    if (downloaded == null) {
                        processor.onError(new IOException("Downloaded file not found!"));
                        return;
                    }
                    File parent = dest.getParentFile();
                    if (!VungleFilesBridge.fileExists(parent)) {
                        VungleFilesBridge.fileMkdir(parent);
                    }
                    if (VungleFilesBridge.fileRenameTo(downloaded, dest)) {
                        if (VungleFilesBridge.fileGetName(dest).equals("postroll")) {
                            File unzip = new File(dest.getParent() + File.separator + Advertisement.POSTROLL_UNZIP);
                            try {
                                UnzipUtility.unzip(VungleFilesBridge.fileGetPath(dest), VungleFilesBridge.fileGetPath(unzip));
                            } catch (IOException e) {
                                Log.e(TAG, "Error on unzipping assets", e);
                            }
                            try {
                                FileUtility.delete(dest);
                            } catch (IOException e2) {
                                Log.e(TAG, "Error on deleting zip assets archive", e2);
                            }
                        }
                        processor.onComplete(dest.getParentFile());
                        this.operations.remove(Long.valueOf(id));
                    } else {
                        processor.onError(new IOException("Error processing file to destination directory!"));
                    }
                    if (this.operations.isEmpty()) {
                        safedk_Fetch_release_65510bd8211bfbe3a5edcf96a1149269(this.fetch);
                    }
                }
            }
        }
    }

    @Override // com.vungle.warren.network.Downloader
    public void pause() {
    }

    @Override // com.vungle.warren.network.Downloader
    public void resume() {
    }
}
