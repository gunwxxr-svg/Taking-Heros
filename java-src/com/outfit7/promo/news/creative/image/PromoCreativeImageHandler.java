package com.outfit7.promo.news.creative.image;

import android.os.Looper;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.promo.news.OnNewsPreparer;
import com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes3.dex */
public class PromoCreativeImageHandler {
    protected PromoCreativeImageCache cache;
    protected final String cacheDirPath;
    protected final PromoCreativeImageCachePool cachePool;
    protected volatile boolean done;
    protected PromoCreativeImageDownloader downloader;
    protected byte[] imageData;
    protected volatile boolean preparing;
    protected final String url;
    protected final String TAG = getClass().getSimpleName();
    private final List<OnNewsPreparer> callbacks = new ArrayList();
    private final List<TaskFeedback<byte[]>> canceledFeedback = new ArrayList();

    public static void safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(String p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
            Assert.hasText(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public PromoCreativeImageHandler(PromoCreativeImageCachePool cachePool, String cacheDirPath, String url) {
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(cachePool, "cachePool must not be null");
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(cacheDirPath, "cacheDirPath must not be empty");
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(url, "url must not be empty");
        this.cachePool = cachePool;
        this.cacheDirPath = cacheDirPath;
        this.url = url;
    }

    public void prepareAsync(TaskFeedback<byte[]> feedback, boolean force) {
        final TaskFeedback<byte[]> feedbackWrapper;
        com.outfit7.funnetworks.util.Logger.verbose(this.TAG, "PrepareAsync - force= '%s' - '%s'", Boolean.valueOf(force), this);
        boolean cancel = false;
        synchronized (this) {
            if (this.preparing || (!force && this.done)) {
                cancel = true;
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, String.format("Won't prepare - preparing=%b, done=%b, force=%b - %s", Boolean.valueOf(this.preparing), Boolean.valueOf(this.done), Boolean.valueOf(force), this));
            } else {
                this.preparing = true;
                this.done = false;
            }
        }
        if (feedback != null) {
            feedback.onStart();
        }
        if (Looper.myLooper() != null) {
            feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        } else {
            feedbackWrapper = feedback;
        }
        if (cancel) {
            if (feedback != null) {
                feedback.onCancel();
            }
            synchronized (this.canceledFeedback) {
                this.canceledFeedback.add(feedbackWrapper);
            }
            return;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.outfit7.promo.news.creative.image.PromoCreativeImageHandler.1
            @Override // java.lang.Runnable
            public void run() {
                PromoCreativeImageHandler.this.prepare(feedbackWrapper);
            }
        });
        thread.start();
    }

    protected void prepare(TaskFeedback<byte[]> feedback) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Preparing started... '%s'", (Object) this);
        callOnPrepareStart();
        boolean prepared = tryPrepareFromCache(feedback);
        if (!prepared) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Cache not valid, downloading... '%s'", (Object) this);
            startDownloading(feedback);
        }
    }

    protected boolean tryPrepareFromCache(TaskFeedback<byte[]> feedback) {
        try {
            byte[] data = getCache().readData();
            if (data == null) {
                com.outfit7.funnetworks.util.Logger.debug(this.TAG, "No cache: '%s' - '%s'", getCache().getFilePath(), this);
                return false;
            }
            if (data.length == 0) {
                com.outfit7.funnetworks.util.Logger.warning(this.TAG, "Got zero data from cache: '%s' - '%s' ", getCache().getFilePath(), this);
                callOnZeroCacheReadError();
                return false;
            }
            handleFinish(feedback, data, true);
            return true;
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "Cannot read data from cache: '%s' - '%s'", getCache().getFilePath(), this, e);
            callOnCacheReadError(e);
            return false;
        }
    }

    protected void startDownloading(final TaskFeedback<byte[]> feedback) {
        TaskFeedback<byte[]> callback = new TaskFeedback<byte[]>() { // from class: com.outfit7.promo.news.creative.image.PromoCreativeImageHandler.2
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
                PromoCreativeImageHandler.this.handleDownloadStart(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
                PromoCreativeImageHandler.this.handleDownloadCancel(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(byte[] bytes) {
                PromoCreativeImageHandler.this.handleDownloadFinish(feedback, bytes);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
                PromoCreativeImageHandler.this.handleDownloadError(feedback, e);
            }
        };
        getDownloader().downloadDataAsync(callback);
    }

    protected void handleFinish(TaskFeedback<byte[]> feedback, byte[] data, boolean fromCache) {
        setDone(data);
        if (fromCache) {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, String.format("Preparing finished. Got data (%d B) from cache %s - %s", Integer.valueOf(data.length), getCache().getFilePath(), this));
        } else {
            com.outfit7.funnetworks.util.Logger.debug(this.TAG, String.format("Preparing finished. Downloaded data (%d B) & cached to %s - %s", Integer.valueOf(data.length), getCache().getFilePath(), this));
        }
        callOnPrepareFinish(fromCache);
        if (feedback != null) {
            feedback.onFinish(data);
        }
        if (this.canceledFeedback != null && !this.canceledFeedback.isEmpty()) {
            List<TaskFeedback<byte[]>> feedbackCopy = copyListOfFeedback();
            for (TaskFeedback<byte[]> copy : feedbackCopy) {
                copy.onFinish(data);
            }
        }
    }

    protected void handleDownloadStart(TaskFeedback<byte[]> feedback) {
        callOnDownloadStart();
    }

    protected void handleDownloadCancel(TaskFeedback<byte[]> feedback) {
        setDone(null);
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Preparing canceled. Downloading from: '%s' - '%s'", this.url, this);
        if (feedback != null) {
            feedback.onCancel();
        }
    }

    protected void handleDownloadFinish(TaskFeedback<byte[]> feedback, byte[] data) {
        if (data.length == 0) {
            Exception error = new Exception("Downloaded zero data");
            handleDownloadError(feedback, error);
            return;
        }
        try {
            getCache().writeData(data);
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, String.format("Cannot write data (%d B) to cache %s - %s ", Integer.valueOf(data.length), getCache().getFilePath(), this), (Throwable) e);
            callOnCacheWriteError(this, data.length, e);
        }
        handleFinish(feedback, data, false);
    }

    protected void handleDownloadError(TaskFeedback<byte[]> feedback, Exception error) {
        setDone(null);
        com.outfit7.funnetworks.util.Logger.warning(this.TAG, "Preparing error. Downloading from: '%s' - '%s'", this.url, this, error);
        callOnDownloadError(error);
        if (feedback != null) {
            feedback.onError(error);
        }
    }

    protected void setDone(byte[] data) {
        synchronized (this) {
            this.imageData = data;
            this.preparing = false;
            this.done = true;
        }
    }

    public PromoCreativeImageCache getCache() {
        if (this.cache == null) {
            String fileName = Util.SHA1(this.url);
            String combinedPath = new File(this.cacheDirPath, fileName).getPath();
            this.cache = this.cachePool.getOrCreate(combinedPath);
        }
        return this.cache;
    }

    public PromoCreativeImageDownloader getDownloader() {
        if (this.downloader == null) {
            this.downloader = new PromoCreativeImageDownloader(this.url);
        }
        return this.downloader;
    }

    public boolean isPreparing() {
        return this.preparing;
    }

    public boolean isDone() {
        return this.done;
    }

    public boolean isReady() {
        return this.imageData != null;
    }

    public String toString() {
        return String.format("[PromoCreativeImageHandler: url=%s, FilePath=%s, IsPreparing=%b, IsDone=%b, IsReady=%b]", this.url, getCache().getFilePath(), Boolean.valueOf(this.preparing), Boolean.valueOf(this.done), Boolean.valueOf(isReady()));
    }

    public byte[] getImageData() {
        return this.imageData;
    }

    public void addCreativeHandlerCallback(OnNewsPreparer callback) {
        synchronized (this.callbacks) {
            this.callbacks.add(callback);
        }
    }

    public void removeCreativeDataParserCallback(OnNewsPreparer callback) {
        synchronized (this.callbacks) {
            this.callbacks.remove(callback);
        }
    }

    private ArrayList<OnNewsPreparer> copyListOfCallbacks() {
        ArrayList<OnNewsPreparer> callbacksCopy = new ArrayList<>();
        synchronized (this.callbacks) {
            callbacksCopy.addAll(this.callbacks);
        }
        return callbacksCopy;
    }

    private ArrayList<TaskFeedback<byte[]>> copyListOfFeedback() {
        ArrayList<TaskFeedback<byte[]>> feedbackCopy = new ArrayList<>();
        synchronized (this.canceledFeedback) {
            feedbackCopy.addAll(this.canceledFeedback);
        }
        return feedbackCopy;
    }

    private void callOnPrepareStart() {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onPrepareStart(this);
        }
    }

    private void callOnPrepareFinish(boolean fromCache) {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onPrepareFinish(this, fromCache);
        }
    }

    private void callOnCacheReadError(Exception e) {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onCacheReadError(this, e);
        }
    }

    private void callOnZeroCacheReadError() {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onZeroCacheReadError(this);
        }
    }

    private void callOnCacheWriteError(PromoCreativeImageHandler handler, int dataLength, Exception e) {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onCacheWriteError(handler, dataLength, e);
        }
    }

    private void callOnDownloadStart() {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onDownloadStart(this);
        }
    }

    private void callOnDownloadError(Exception e) {
        ArrayList<OnNewsPreparer> callbacksCopy = copyListOfCallbacks();
        for (OnNewsPreparer callback : callbacksCopy) {
            callback.onDownloadError(this, e);
        }
    }
}
