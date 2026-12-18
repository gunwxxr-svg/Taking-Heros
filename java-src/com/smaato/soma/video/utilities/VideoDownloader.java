package com.smaato.soma.video.utilities;

import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class VideoDownloader {
    private static final int MAX_VIDEO_SIZE = 26214400;
    static String TAG;
    private static final Deque<WeakReference<VideoDownloaderTask>> sDownloaderTasks = null;

    /* JADX INFO: loaded from: classes4.dex */
    public interface VideoDownloaderListener {
        void onComplete(boolean z);
    }

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/utilities/VideoDownloader;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/utilities/VideoDownloader;-><clinit>()V");
            safedk_VideoDownloader_clinit_fa05e9f73910a4f2966a2c1805415bbf();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/utilities/VideoDownloader;-><clinit>()V");
        }
    }

    static void safedk_VideoDownloader_clinit_fa05e9f73910a4f2966a2c1805415bbf() {
        sDownloaderTasks = new ArrayDeque();
        TAG = "VideoDownloader";
    }

    private VideoDownloader() {
    }

    public static void cache(@Nullable String url, @NonNull VideoDownloaderListener listener) {
        if (url == null || listener == null) {
            Debugger.showLog(new LogMessage(TAG, TAG + "VideoDownloader attempted to cache video with null url.", 1, DebugCategory.DEBUG));
            listener.onComplete(false);
        } else {
            VideoDownloaderTask videoDownloaderTask = new VideoDownloaderTask(listener);
            try {
                SmaatoAsyncTasks.safeExecuteOnExecutor(videoDownloaderTask, url);
            } catch (Exception e) {
                listener.onComplete(false);
            }
        }
    }

    public static void cancelAllDownloaderTasks() {
        for (WeakReference<VideoDownloaderTask> weakDownloaderTask : sDownloaderTasks) {
            cancelOneTask(weakDownloaderTask);
        }
        sDownloaderTasks.clear();
    }

    public static void cancelLastDownloadTask() {
        if (!sDownloaderTasks.isEmpty()) {
            cancelOneTask(sDownloaderTasks.peekLast());
            sDownloaderTasks.removeLast();
        }
    }

    private static boolean cancelOneTask(@Nullable WeakReference<VideoDownloaderTask> weakDownloaderTask) {
        VideoDownloaderTask downloaderTask;
        if (weakDownloaderTask == null || (downloaderTask = weakDownloaderTask.get()) == null) {
            return false;
        }
        return downloaderTask.cancel(true);
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class VideoDownloaderTask extends AsyncTask<String, Void, Boolean> {

        @NonNull
        private final VideoDownloaderListener mListener;

        @NonNull
        private final WeakReference<VideoDownloaderTask> mWeakSelf = new WeakReference<>(this);

        VideoDownloaderTask(@NonNull VideoDownloaderListener listener) {
            this.mListener = listener;
            VideoDownloader.sDownloaderTasks.add(this.mWeakSelf);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(String... params) throws Throwable {
            boolean zValueOf;
            if (params == null || params.length == 0 || params[0] == null) {
                Debugger.showLog(new LogMessage(VideoDownloader.TAG, VideoDownloader.TAG + "VideoDownloader task tried to execute null or empty url.", 1, DebugCategory.DEBUG));
                return false;
            }
            String videoUrl = params[0];
            HttpURLConnection urlConnection = null;
            InputStream inputStream = null;
            try {
                try {
                    urlConnection = SmaatoHttpUrlConnection.getHttpUrlConnection(videoUrl);
                    InputStream inputStream2 = new BufferedInputStream(SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(urlConnection));
                    try {
                        int statusCode = SmaatoSOMASDKNetworkBridge.httpUrlConnectionGetResponseCode(urlConnection);
                        if (statusCode < 200 || statusCode >= 300) {
                            Debugger.showLog(new LogMessage(VideoDownloader.TAG, VideoDownloader.TAG + "VideoDownloader encountered unexpected statusCode:", 1, DebugCategory.DEBUG));
                            zValueOf = false;
                            Streams.closeStream(inputStream2);
                            if (urlConnection != null) {
                                SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                            }
                        } else {
                            int contentLength = urlConnection.getContentLength();
                            if (contentLength > VideoDownloader.MAX_VIDEO_SIZE) {
                                Debugger.showLog(new LogMessage(VideoDownloader.TAG, VideoDownloader.TAG + "VideoDownloader encountered video larger than disk cap.", 1, DebugCategory.DEBUG));
                                zValueOf = false;
                                Streams.closeStream(inputStream2);
                                if (urlConnection != null) {
                                    SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                                }
                            } else {
                                boolean diskPutResult = DiskCacheService.putToDiskCache(videoUrl, inputStream2);
                                zValueOf = Boolean.valueOf(diskPutResult);
                                Streams.closeStream(inputStream2);
                                if (urlConnection != null) {
                                    SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                                }
                            }
                        }
                        return zValueOf;
                    } catch (Exception e) {
                        inputStream = inputStream2;
                        Debugger.showLog(new LogMessage(VideoDownloader.TAG, VideoDownloader.TAG + "VideoDownloader task threw an internal exception.", 1, DebugCategory.DEBUG));
                        Streams.closeStream(inputStream);
                        if (urlConnection == null) {
                            return false;
                        }
                        SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        Streams.closeStream(inputStream);
                        if (urlConnection != null) {
                            SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean success) {
            if (!isCancelled()) {
                VideoDownloader.sDownloaderTasks.remove(this.mWeakSelf);
                if (success == null) {
                    this.mListener.onComplete(false);
                    return;
                } else {
                    this.mListener.onComplete(success.booleanValue());
                    return;
                }
            }
            onCancelled();
        }

        @Override // android.os.AsyncTask
        protected void onCancelled() {
            Debugger.showLog(new LogMessage(VideoDownloader.TAG, VideoDownloader.TAG + "VideoDownloader task was cancelled.", 1, DebugCategory.DEBUG));
            VideoDownloader.sDownloaderTasks.remove(this.mWeakSelf);
            this.mListener.onComplete(false);
        }
    }

    @Deprecated
    public static Deque<WeakReference<VideoDownloaderTask>> getDownloaderTasks() {
        return sDownloaderTasks;
    }

    @Deprecated
    public static void clearDownloaderTasks() {
        sDownloaderTasks.clear();
    }
}
