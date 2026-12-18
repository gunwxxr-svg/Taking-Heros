package com.mopub.mobileads;

import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.CacheService;
import com.mopub.common.MoPubHttpUrlConnection;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.AsyncTasks;
import com.mopub.common.util.Streams;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class VideoDownloader {
    private static final int MAX_VIDEO_SIZE = 26214400;
    private static final Deque<WeakReference<VideoDownloaderTask>> sDownloaderTasks = null;

    /* JADX INFO: loaded from: classes2.dex */
    interface VideoDownloaderListener {
        void onComplete(boolean z);
    }

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VideoDownloader;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VideoDownloader;-><clinit>()V");
            safedk_VideoDownloader_clinit_02e9ad39a2001cf2041530f1718878e5();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VideoDownloader;-><clinit>()V");
        }
    }

    static void safedk_VideoDownloader_clinit_02e9ad39a2001cf2041530f1718878e5() {
        sDownloaderTasks = new ArrayDeque();
    }

    private VideoDownloader() {
    }

    public static void cache(@Nullable String url, @NonNull VideoDownloaderListener listener) {
        Preconditions.checkNotNull(listener);
        if (url == null) {
            MoPubLog.d("VideoDownloader attempted to cache video with null url.");
            listener.onComplete(false);
        } else {
            VideoDownloaderTask videoDownloaderTask = new VideoDownloaderTask(listener);
            try {
                AsyncTasks.safeExecuteOnExecutor(videoDownloaderTask, url);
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
    @VisibleForTesting
    static class VideoDownloaderTask extends AsyncTask<String, Void, Boolean> {

        @NonNull
        private final VideoDownloaderListener mListener;

        @NonNull
        private final WeakReference<VideoDownloaderTask> mWeakSelf = new WeakReference<>(this);

        @VisibleForTesting
        VideoDownloaderTask(@NonNull VideoDownloaderListener listener) {
            this.mListener = listener;
            VideoDownloader.sDownloaderTasks.add(this.mWeakSelf);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(String... params) throws Throwable {
            boolean zValueOf;
            if (params == null || params.length == 0 || params[0] == null) {
                MoPubLog.d("VideoDownloader task tried to execute null or empty url.");
                return false;
            }
            String videoUrl = params[0];
            HttpURLConnection urlConnection = null;
            InputStream inputStream = null;
            try {
                try {
                    urlConnection = MoPubHttpUrlConnection.getHttpUrlConnection(videoUrl);
                    InputStream inputStream2 = new BufferedInputStream(MoPubNetworkBridge.urlConnectionGetInputStream(urlConnection));
                    try {
                        int statusCode = MoPubNetworkBridge.httpUrlConnectionGetResponseCode(urlConnection);
                        if (statusCode < 200 || statusCode >= 300) {
                            MoPubLog.d("VideoDownloader encountered unexpected statusCode: " + statusCode);
                            zValueOf = false;
                            Streams.closeStream(inputStream2);
                            if (urlConnection != null) {
                                MoPubNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                            }
                        } else {
                            int contentLength = urlConnection.getContentLength();
                            if (contentLength > VideoDownloader.MAX_VIDEO_SIZE) {
                                MoPubLog.d(String.format("VideoDownloader encountered video larger than disk cap. (%d bytes / %d maximum).", Integer.valueOf(contentLength), Integer.valueOf(VideoDownloader.MAX_VIDEO_SIZE)));
                                zValueOf = false;
                                Streams.closeStream(inputStream2);
                                if (urlConnection != null) {
                                    MoPubNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                                }
                            } else {
                                boolean diskPutResult = CacheService.putToDiskCache(videoUrl, inputStream2);
                                zValueOf = Boolean.valueOf(diskPutResult);
                                Streams.closeStream(inputStream2);
                                if (urlConnection != null) {
                                    MoPubNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                                }
                            }
                        }
                        return zValueOf;
                    } catch (Exception e) {
                        e = e;
                        inputStream = inputStream2;
                        MoPubLog.d("VideoDownloader task threw an internal exception.", e);
                        Streams.closeStream(inputStream);
                        if (urlConnection == null) {
                            return false;
                        }
                        MoPubNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        Streams.closeStream(inputStream);
                        if (urlConnection != null) {
                            MoPubNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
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
            MoPubLog.d("VideoDownloader task was cancelled.");
            VideoDownloader.sDownloaderTasks.remove(this.mWeakSelf);
            this.mListener.onComplete(false);
        }
    }

    @VisibleForTesting
    @Deprecated
    public static Deque<WeakReference<VideoDownloaderTask>> getDownloaderTasks() {
        return sDownloaderTasks;
    }

    @VisibleForTesting
    @Deprecated
    public static void clearDownloaderTasks() {
        sDownloaderTasks.clear();
    }
}
