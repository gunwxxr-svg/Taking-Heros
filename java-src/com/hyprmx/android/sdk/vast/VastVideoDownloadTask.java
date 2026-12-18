package com.hyprmx.android.sdk.vast;

import android.content.Context;
import android.os.AsyncTask;
import com.hyprmx.android.sdk.DiskLruCacheHelper;
import com.hyprmx.android.sdk.utility.HttpRequest;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public class VastVideoDownloadTask extends AsyncTask<Void, Void, Result> {
    public static List<VastVideoDownloadTask> vastVideoDownloadTaskList;
    private long a = 0;
    private long b;
    private Context c;
    private VastVideoDownloadTaskListener d;
    private final String e;
    public final String key;

    /* JADX INFO: loaded from: classes3.dex */
    public interface VastVideoDownloadTaskListener {
        void onVastVideoDownloadAlreadyCached(String str, long j);

        void onVastVideoDownloadFailure(String str, boolean z, boolean z2);

        void onVastVideoDownloadPostExecute();

        void onVastVideoDownloadSuccess(String str, long j, boolean z);
    }

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/vast/VastVideoDownloadTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/vast/VastVideoDownloadTask;-><clinit>()V");
            safedk_VastVideoDownloadTask_clinit_2f93318eba7b67e74b9183f9fc3a63e5();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/vast/VastVideoDownloadTask;-><clinit>()V");
        }
    }

    public static InputStream safedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f(ResponseBody p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
        InputStream inputStreamByteStream = p0.byteStream();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
        return inputStreamByteStream;
    }

    public static long safedk_ResponseBody_contentLength_237af338a0320b5f83234a4df25a4d8e(ResponseBody p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/ResponseBody;->contentLength()J");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ResponseBody;->contentLength()J");
        long jContentLength = p0.contentLength();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/ResponseBody;->contentLength()J");
        return jContentLength;
    }

    public static ResponseBody safedk_Response_body_708483bc5944fb9604194b2b86407e17(Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        ResponseBody responseBodyBody = p0.body();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        return responseBodyBody;
    }

    public static int safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->code()I");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->code()I");
        int iCode = p0.code();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->code()I");
        return iCode;
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(Result result) {
        Result result2 = result;
        vastVideoDownloadTaskList.remove(this);
        if (this.d == null || isCancelled()) {
            return;
        }
        if (result2 != null) {
            if (result2.putToDiskResult && !result2.removeFromDisk) {
                this.d.onVastVideoDownloadSuccess(this.key, this.a, result2.videoPlayable);
            } else {
                this.d.onVastVideoDownloadFailure(this.key, result2.removeFromDisk, result2.noRetry);
            }
        } else {
            this.d.onVastVideoDownloadAlreadyCached(this.key, this.a);
        }
        this.d.onVastVideoDownloadPostExecute();
    }

    static void safedk_VastVideoDownloadTask_clinit_2f93318eba7b67e74b9183f9fc3a63e5() {
        vastVideoDownloadTaskList = new ArrayList();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Result {
        public boolean noRetry;
        public boolean putToDiskResult;
        public boolean removeFromDisk;
        public boolean videoPlayable;

        public Result() {
        }

        public Result(boolean noRetry, boolean removeFromDisk) {
            this.noRetry = noRetry;
            this.removeFromDisk = removeFromDisk;
        }

        public Result(boolean putToDiskResult, boolean videoPlayable, boolean removeFromDisk) {
            this.putToDiskResult = putToDiskResult;
            this.videoPlayable = videoPlayable;
            this.removeFromDisk = removeFromDisk;
        }
    }

    public VastVideoDownloadTask(Context context, VastVideoDownloadTaskListener listener, String key, String videoUrl) {
        Utils.assertRunningOnMainThread();
        this.c = context;
        this.d = listener;
        this.key = key;
        this.e = videoUrl;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        vastVideoDownloadTaskList.add(this);
    }

    @Override // android.os.AsyncTask
    public Result doInBackground(Void... params) {
        boolean z;
        boolean z2 = false;
        if (this.e == null || isCancelled()) {
            return new Result();
        }
        HyprMXLog.d("Starting vast video download.");
        this.b = DiskLruCacheHelper.getLength(this.key);
        try {
            if (this.b > 0) {
                HyprMXLog.d("Resuming download from: " + this.b + " bytes...");
                z = true;
            } else {
                z = false;
            }
            Response responseExecuteWithHeader = HttpRequest.createGet(this.e).executeWithHeader("Range", "bytes=" + this.b + "-");
            if (responseExecuteWithHeader == null || safedk_Response_body_708483bc5944fb9604194b2b86407e17(responseExecuteWithHeader) == null) {
                HyprMXLog.e("Obtained null response from video url: " + this.e);
                return new Result();
            }
            if (400 <= safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(responseExecuteWithHeader) && safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(responseExecuteWithHeader) < 500) {
                String str = safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(responseExecuteWithHeader) + " response status code for video with url: " + this.e + "\nNo retries.";
                HyprMXLog.e(str);
                DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeVastCachingAssetError, str, 1);
                return new Result(false, true);
            }
            this.a = safedk_ResponseBody_contentLength_237af338a0320b5f83234a4df25a4d8e(safedk_Response_body_708483bc5944fb9604194b2b86407e17(responseExecuteWithHeader)) + this.b;
            long availableInternalMemorySpace = Utils.getAvailableInternalMemorySpace();
            if (this.a >= availableInternalMemorySpace) {
                DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeVastCachingAssetError, "Failed to cache vast video. Insufficient storage.\n free space left: " + availableInternalMemorySpace + ", video length: " + this.a + ", video url: " + this.e, 4);
                return new Result();
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(safedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f(safedk_Response_body_708483bc5944fb9604194b2b86407e17(responseExecuteWithHeader)));
            boolean zPutToDiskCache = DiskLruCacheHelper.putToDiskCache(this.key, bufferedInputStream, z);
            bufferedInputStream.close();
            if (isCancelled()) {
                return new Result();
            }
            boolean zIsVideoPlayable = isVideoPlayable(this.c, this.key);
            long length = DiskLruCacheHelper.getLength(this.key);
            if (zPutToDiskCache && length != this.a) {
                HyprMXLog.e("Incomplete Download. Downloaded: " + length + ". Expected: " + this.a + ".");
                z2 = true;
            }
            return new Result(zPutToDiskCache, zIsVideoPlayable, z2);
        } catch (Exception e) {
            HyprMXLog.e("Failed to cache video. url: " + this.e, e);
            return new Result();
        }
    }

    public static void cancelAllTasks() {
        Utils.assertRunningOnMainThread();
        Iterator<VastVideoDownloadTask> it = vastVideoDownloadTaskList.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
            it.remove();
        }
    }

    public static boolean isVideoPlayable(Context context, String key) {
        Utils.assertRunningOnBackgroundThread();
        if (Utils.isMediaSupported(DiskLruCacheHelper.getFilePathDiskCache(key, context))) {
            return true;
        }
        String str = "Video NOT playable with asset key: " + key;
        HyprMXLog.e(str);
        DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeVastCachingAssetError, str, 4);
        return false;
    }
}
