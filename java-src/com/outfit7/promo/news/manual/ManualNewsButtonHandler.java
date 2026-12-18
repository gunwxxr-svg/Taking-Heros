package com.outfit7.promo.news.manual;

import com.outfit7.promo.news.creative.image.PromoCreativeImageHandler;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes3.dex */
public class ManualNewsButtonHandler {
    protected final String TAG = getClass().getSimpleName();
    private PromoCreativeImageHandler buttonImageHandler;
    private ManualNewsCreativeData creativeData;

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public byte[] getButtonImageData() {
        return this.buttonImageHandler.getImageData();
    }

    public boolean isPreparing() {
        return this.buttonImageHandler.isPreparing();
    }

    public boolean isDone() {
        return this.buttonImageHandler.isDone();
    }

    public boolean isReady() {
        return this.buttonImageHandler.isReady();
    }

    public ManualNewsButtonHandler(ManualNewsCreativeData data, PromoCreativeImageHandlerPool pool, String cacheDirPath) {
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(data, "data must not be null");
        this.creativeData = data;
        this.buttonImageHandler = pool.getOrCreate(data.getButtonImageUrl(), cacheDirPath);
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
            return isDone() ? false : true;
        }
    }

    protected void prepare(final TaskFeedback feedback, boolean force) {
        TaskFeedback<byte[]> buttonCallback = new TaskFeedback<byte[]>() { // from class: com.outfit7.promo.news.manual.ManualNewsButtonHandler.1
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
                com.outfit7.funnetworks.util.Logger.debug(ManualNewsButtonHandler.this.TAG, "Started preparing button image: '%s' --- '%s'", ManualNewsButtonHandler.this.creativeData.getId(), ManualNewsButtonHandler.this.creativeData.getButtonImageUrl());
                ManualNewsButtonHandler.this.checkStartedAndCallback(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
                com.outfit7.funnetworks.util.Logger.debug(ManualNewsButtonHandler.this.TAG, "Canceled preparing button image: '%s' --- '%s'", ManualNewsButtonHandler.this.creativeData.getId(), ManualNewsButtonHandler.this.creativeData.getButtonImageUrl());
                ManualNewsButtonHandler.this.checkCanceledAndCallback(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(byte[] result) {
                com.outfit7.funnetworks.util.Logger.debug(ManualNewsButtonHandler.this.TAG, "Finished preparing button image: '%s' --- '%s'", ManualNewsButtonHandler.this.creativeData.getId(), ManualNewsButtonHandler.this.creativeData.getButtonImageUrl());
                ManualNewsButtonHandler.this.checkFinishedAndCallback(feedback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
                com.outfit7.funnetworks.util.Logger.warning(ManualNewsButtonHandler.this.TAG, "Error preparing button image: '%s' --- '%s'", ManualNewsButtonHandler.this.creativeData.getId(), ManualNewsButtonHandler.this.creativeData.getButtonImageUrl(), e);
                ManualNewsButtonHandler.this.checkErrorAndCallback(feedback, e);
            }
        };
        this.buttonImageHandler.prepareAsync(buttonCallback, force);
    }

    protected void checkStartedAndCallback(TaskFeedback feedback) {
        if (feedback != null) {
            feedback.onStart();
        }
    }

    protected void checkCanceledAndCallback(TaskFeedback feedback) {
        if (feedback != null) {
            feedback.onCancel();
        }
    }

    protected void checkFinishedAndCallback(TaskFeedback feedback) {
        if (feedback != null) {
            feedback.onFinish(null);
        }
    }

    protected void checkErrorAndCallback(TaskFeedback feedback, Exception error) {
        if (feedback != null) {
            feedback.onError(error);
        }
    }

    public String toString() {
        return String.format("[ManualNewsButtonHandler: CreativeData=%s, IsPreparing=%b, IsDone=%b, IsReady=%b]", this.creativeData, Boolean.valueOf(isPreparing()), Boolean.valueOf(isDone()), Boolean.valueOf(isReady()));
    }

    public ManualNewsCreativeData getCreativeData() {
        return this.creativeData;
    }

    public PromoCreativeImageHandler getButtonImageHandler() {
        return this.buttonImageHandler;
    }
}
