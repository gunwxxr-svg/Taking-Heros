package com.mopub.mobileads;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import android.widget.VideoView;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.AsyncTasks;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class VastVideoView extends VideoView {
    private static final int MAX_VIDEO_RETRIES = 1;
    private static final int VIDEO_VIEW_FILE_PERMISSION_ERROR = Integer.MIN_VALUE;

    @Nullable
    private VastVideoBlurLastVideoFrameTask mBlurLastVideoFrameTask;

    @Nullable
    private MediaMetadataRetriever mMediaMetadataRetriever;

    /* JADX WARN: Illegal instructions before constructor call */
    public VastVideoView(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoView;-><init>(Landroid/content/Context;)V");
    }

    @Nullable
    @VisibleForTesting
    @Deprecated
    VastVideoBlurLastVideoFrameTask getBlurLastVideoFrameTask() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;->getBlurLastVideoFrameTask()Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (VastVideoBlurLastVideoFrameTask) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoView;->getBlurLastVideoFrameTask()Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;");
        VastVideoBlurLastVideoFrameTask vastVideoBlurLastVideoFrameTaskSafedk_VastVideoView_getBlurLastVideoFrameTask_4c529077d0e82191664282b1b3b905b9 = safedk_VastVideoView_getBlurLastVideoFrameTask_4c529077d0e82191664282b1b3b905b9();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoView;->getBlurLastVideoFrameTask()Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;");
        return vastVideoBlurLastVideoFrameTaskSafedk_VastVideoView_getBlurLastVideoFrameTask_4c529077d0e82191664282b1b3b905b9;
    }

    public void onDestroy() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;->onDestroy()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoView;->onDestroy()V");
            safedk_VastVideoView_onDestroy_3b70c8024a374e58b4dd514009c20beb();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoView;->onDestroy()V");
        }
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void prepareBlurredLastVideoFrame(@NonNull ImageView blurredLastVideoFrameImageView, @NonNull String diskMediaFileUrl) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;->prepareBlurredLastVideoFrame(Landroid/widget/ImageView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoView;->prepareBlurredLastVideoFrame(Landroid/widget/ImageView;Ljava/lang/String;)V");
            safedk_VastVideoView_prepareBlurredLastVideoFrame_7039cb23584f54ab8428083fb2b48122(blurredLastVideoFrameImageView, diskMediaFileUrl);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoView;->prepareBlurredLastVideoFrame(Landroid/widget/ImageView;Ljava/lang/String;)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    void setBlurLastVideoFrameTask(@NonNull VastVideoBlurLastVideoFrameTask blurLastVideoFrameTask) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;->setBlurLastVideoFrameTask(Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoView;->setBlurLastVideoFrameTask(Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;)V");
            safedk_VastVideoView_setBlurLastVideoFrameTask_97bfd96a5d13a271e51f7d2aa0812f24(blurLastVideoFrameTask);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoView;->setBlurLastVideoFrameTask(Lcom/mopub/mobileads/VastVideoBlurLastVideoFrameTask;)V");
        }
    }

    @VisibleForTesting
    @Deprecated
    void setMediaMetadataRetriever(@NonNull MediaMetadataRetriever mediaMetadataRetriever) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;->setMediaMetadataRetriever(Landroid/media/MediaMetadataRetriever;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoView;->setMediaMetadataRetriever(Landroid/media/MediaMetadataRetriever;)V");
            safedk_VastVideoView_setMediaMetadataRetriever_49dc6b903759ae43dc09aa0a95845668(mediaMetadataRetriever);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoView;->setMediaMetadataRetriever(Landroid/media/MediaMetadataRetriever;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VastVideoView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VastVideoView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/VastVideoView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        Preconditions.checkNotNull(p1, "context cannot be null");
        this.mMediaMetadataRetriever = new MediaMetadataRetriever();
    }

    public void safedk_VastVideoView_prepareBlurredLastVideoFrame_7039cb23584f54ab8428083fb2b48122(ImageView p0, String p1) {
        if (this.mMediaMetadataRetriever != null) {
            this.mBlurLastVideoFrameTask = new VastVideoBlurLastVideoFrameTask(this.mMediaMetadataRetriever, p0, getDuration());
            try {
                AsyncTasks.safeExecuteOnExecutor(this.mBlurLastVideoFrameTask, p1);
            } catch (Exception e) {
                MoPubLog.d("Failed to blur last video frame", e);
            }
        }
    }

    public void safedk_VastVideoView_onDestroy_3b70c8024a374e58b4dd514009c20beb() {
        if (this.mBlurLastVideoFrameTask != null && this.mBlurLastVideoFrameTask.getStatus() != AsyncTask.Status.FINISHED) {
            this.mBlurLastVideoFrameTask.cancel(true);
        }
    }

    @VisibleForTesting
    @Deprecated
    void safedk_VastVideoView_setMediaMetadataRetriever_49dc6b903759ae43dc09aa0a95845668(MediaMetadataRetriever p0) {
        this.mMediaMetadataRetriever = p0;
    }

    @Nullable
    @VisibleForTesting
    @Deprecated
    VastVideoBlurLastVideoFrameTask safedk_VastVideoView_getBlurLastVideoFrameTask_4c529077d0e82191664282b1b3b905b9() {
        return this.mBlurLastVideoFrameTask;
    }

    @VisibleForTesting
    @Deprecated
    void safedk_VastVideoView_setBlurLastVideoFrameTask_97bfd96a5d13a271e51f7d2aa0812f24(VastVideoBlurLastVideoFrameTask p0) {
        this.mBlurLastVideoFrameTask = p0;
    }
}
