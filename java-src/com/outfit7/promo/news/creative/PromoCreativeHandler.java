package com.outfit7.promo.news.creative;

import com.outfit7.promo.news.creative.image.PromoCreativeImageHandler;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public class PromoCreativeHandler {
    protected final String TAG = getClass().getSimpleName();
    private PromoCreativeImageHandler backgroundImageHandler;
    private PromoCreativeData creativeData;
    private boolean firstCanceled;
    private Exception firstError;
    private boolean firstFinished;
    private boolean firstStarted;
    private PromoCreativeImageHandler overlayImageHandler;
    private boolean preparingRequested;
    private PromoCreativeImageHandler videoHandler;

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    public PromoCreativeHandler(PromoCreativeData data, PromoCreativeImageHandlerPool pool, String cacheDirPath) {
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(data, "data must not be null");
        this.creativeData = data;
        this.backgroundImageHandler = pool.getOrCreate(data.getBackgroundImageUrl(), cacheDirPath);
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(data.getOverlayImageUrl())) {
            this.overlayImageHandler = pool.getOrCreate(data.getOverlayImageUrl(), cacheDirPath);
        }
        if (this.creativeData.getVideoUrl() != null) {
            this.videoHandler = pool.getOrCreate(data.getVideoUrl(), cacheDirPath);
        }
    }

    public void prepareAsync(TaskFeedback feedback, boolean force) {
        synchronized (this) {
            if (canPrepare(force)) {
                prepare(feedback, force);
            } else if (feedback != null) {
                feedback.onStart();
                feedback.onCancel();
            }
        }
    }

    public boolean canPrepare(boolean force) {
        synchronized (this) {
            if (isReady()) {
                return false;
            }
            if (force) {
                return true;
            }
            if (isDone()) {
                return false;
            }
            return this.preparingRequested ? false : true;
        }
    }

    protected void prepare(final TaskFeedback feedback, boolean force) {
        this.preparingRequested = true;
        this.firstStarted = false;
        this.firstCanceled = false;
        this.firstFinished = false;
        this.firstError = null;
        TaskFeedback<byte[]> backgroundCallback = new TaskFeedback<byte[]>() { // from class: com.outfit7.promo.news.creative.PromoCreativeHandler.1
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
                com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Started preparing background image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getBackgroundImageUrl() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl());
                PromoCreativeHandler.this.checkStartedAndCallback(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
                com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Canceled preparing background image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getBackgroundImageUrl() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl());
                PromoCreativeHandler.this.checkCanceledAndCallback(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(byte[] result) {
                com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Finished preparing background image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getBackgroundImageUrl() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl());
                PromoCreativeHandler.this.checkFinishedAndCallback(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
                com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Error preparing background image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getBackgroundImageUrl() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl(), (Throwable) e);
                PromoCreativeHandler.this.checkErrorAndCallback(feedback, e);
            }
        };
        if (shouldUseVideo()) {
            TaskFeedback<byte[]> videoCallback = new TaskFeedback<byte[]>() { // from class: com.outfit7.promo.news.creative.PromoCreativeHandler.2
                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onStart() {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Started preparing video: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl());
                    PromoCreativeHandler.this.checkStartedAndCallback(feedback);
                }

                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onCancel() {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Canceled preparing video: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl());
                    PromoCreativeHandler.this.checkCanceledAndCallback(feedback);
                }

                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onFinish(byte[] result) {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Finished preparing video: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl());
                    PromoCreativeHandler.this.checkFinishedAndCallback(feedback);
                }

                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onError(Exception e) {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Error preparing video: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getVideoUrl(), (Throwable) e);
                    PromoCreativeHandler.this.checkErrorAndCallback(feedback, e);
                }
            };
            this.videoHandler.prepareAsync(videoCallback, force);
        }
        this.backgroundImageHandler.prepareAsync(backgroundCallback, force);
        if (shouldUseOverlayImage()) {
            TaskFeedback<byte[]> overlayCallback = new TaskFeedback<byte[]>() { // from class: com.outfit7.promo.news.creative.PromoCreativeHandler.3
                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onStart() {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Started preparing overlay image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getOverlayImageUrl());
                    PromoCreativeHandler.this.checkStartedAndCallback(feedback);
                }

                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onCancel() {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Canceled preparing overlay image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getOverlayImageUrl());
                    PromoCreativeHandler.this.checkCanceledAndCallback(feedback);
                }

                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onFinish(byte[] result) {
                    com.outfit7.funnetworks.util.Logger.debug(PromoCreativeHandler.this.TAG, "Finished preparing overlay image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getOverlayImageUrl());
                    PromoCreativeHandler.this.checkFinishedAndCallback(feedback);
                }

                @Override // com.outfit7.talkingfriends.task.TaskFeedback
                public void onError(Exception e) {
                    com.outfit7.funnetworks.util.Logger.warning(PromoCreativeHandler.this.TAG, "Error preparing overlay image: " + PromoCreativeHandler.this.creativeData.getId() + " - " + PromoCreativeHandler.this.creativeData.getOverlayImageUrl(), (Throwable) e);
                    PromoCreativeHandler.this.checkErrorAndCallback(feedback, e);
                }
            };
            this.overlayImageHandler.prepareAsync(overlayCallback, force);
        }
    }

    protected void checkStartedAndCallback(TaskFeedback feedback) {
        if (feedback != null) {
            if (!shouldUseOverlayImage()) {
                feedback.onStart();
                return;
            }
            synchronized (this) {
                if (!this.firstStarted) {
                    this.firstStarted = true;
                    feedback.onStart();
                }
            }
        }
    }

    protected void checkCanceledAndCallback(TaskFeedback feedback) {
        if (feedback != null) {
            if (!shouldUseOverlayImage() && !shouldUseVideo()) {
                feedback.onCancel();
                return;
            }
            synchronized (this) {
                if (!this.firstCanceled && !this.firstFinished && this.firstError == null) {
                    this.firstCanceled = true;
                } else if (this.firstError != null) {
                    feedback.onError(this.firstError);
                } else {
                    feedback.onCancel();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkFinishedAndCallback(TaskFeedback feedback) {
        if (feedback != null) {
            if (!shouldUseOverlayImage() && !shouldUseVideo()) {
                feedback.onFinish(null);
                return;
            }
            synchronized (this) {
                if (!this.firstCanceled && !this.firstFinished && this.firstError == null) {
                    this.firstFinished = true;
                } else if (this.firstError != null) {
                    feedback.onError(this.firstError);
                } else if (this.firstCanceled) {
                    feedback.onCancel();
                } else {
                    feedback.onFinish(null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkErrorAndCallback(TaskFeedback feedback, Exception error) {
        if (feedback != null) {
            if (!shouldUseOverlayImage() && !shouldUseVideo()) {
                feedback.onError(error);
                return;
            }
            synchronized (this) {
                if (!this.firstCanceled && !this.firstFinished && this.firstError == null) {
                    this.firstError = error;
                } else {
                    if (this.firstError != null) {
                        error = this.firstError;
                    }
                    feedback.onError(error);
                }
            }
        }
    }

    public String toString() {
        return String.format("[PromoCreativeHandler: CreativeData=%s, ShouldUseOverlayImage=%b, IsPreparing=%b, IsDone=%b, IsReady=%b]", this.creativeData, Boolean.valueOf(shouldUseOverlayImage()), Boolean.valueOf(isPreparing()), Boolean.valueOf(isDone()), Boolean.valueOf(isReady()));
    }

    public byte[] getBackgroundImageData() {
        return this.backgroundImageHandler.getImageData();
    }

    public byte[] getOverlayImageData() {
        if (shouldUseOverlayImage()) {
            return this.overlayImageHandler.getImageData();
        }
        return null;
    }

    public boolean shouldUseOverlayImage() {
        return this.overlayImageHandler != null;
    }

    public boolean shouldUseVideo() {
        return this.videoHandler != null;
    }

    public String getVideoUriString() {
        if (this.videoHandler == null || this.videoHandler.getCache() == null) {
            return null;
        }
        return this.videoHandler.getCache().getFilePath();
    }

    public boolean isPreparing() {
        boolean z;
        synchronized (this) {
            z = isDone() ? false : this.preparingRequested;
        }
        return z;
    }

    public boolean isDone() {
        boolean zIsDone = false;
        synchronized (this) {
            if (this.backgroundImageHandler.isDone()) {
                if (!shouldUseVideo() || this.videoHandler.isDone()) {
                    zIsDone = !shouldUseOverlayImage() ? true : this.overlayImageHandler.isDone();
                }
            }
        }
        return zIsDone;
    }

    public boolean isReady() {
        boolean zIsReady = false;
        synchronized (this) {
            if (this.backgroundImageHandler.isReady()) {
                if (!shouldUseVideo() || this.videoHandler.isReady()) {
                    zIsReady = !shouldUseOverlayImage() ? true : this.overlayImageHandler.isReady();
                }
            }
        }
        return zIsReady;
    }

    public PromoCreativeData getCreativeData() {
        return this.creativeData;
    }

    public PromoCreativeImageHandler getBackgroundImageHandler() {
        return this.backgroundImageHandler;
    }

    public PromoCreativeImageHandler getOverlayImageHandler() {
        return this.overlayImageHandler;
    }

    public PromoCreativeImageHandler getVideoHandler() {
        return this.videoHandler;
    }
}
