package tv.superawesome.lib.savideoplayer;

import android.app.Activity;
import android.app.Fragment;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SuperAwesomeFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class SAVideoPlayer extends Fragment {
    private SAVideoPlayerClickInterface clickListener;
    private SAMediaController controller;
    private int current;
    private int duration;
    private SAVideoPlayerEventInterface eventListener;
    private boolean is15sHandled;
    private boolean is2SHandled;
    private boolean isCompleteHandled;
    private boolean isErrorHandled;
    private boolean isFirstQuartileHandled;
    private boolean isMidpointHandled;
    private boolean isStartHandled;
    private boolean isThirdQuartileHandled;
    private int mCurrentSeekPos;
    private MediaPlayer mediaPlayer;
    private int oldHeight;
    private int oldWidth;
    private boolean shouldShowSmallClickButton;
    private FrameLayout videoHolder;
    private VideoView videoView;

    /* JADX WARN: Illegal instructions before constructor call */
    public SAVideoPlayer() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;-><init>()V");
    }

    static /* synthetic */ boolean access$000(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$000(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$000(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.isCompleteHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$000(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$002(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$002(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$002(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.isCompleteHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$002(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ MediaPlayer access$100(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$100(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$100(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayer = x0.mediaPlayer;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$100(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/media/MediaPlayer;");
        return mediaPlayer;
    }

    static /* synthetic */ boolean access$1000(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1000(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1000(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.is15sHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1000(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$1002(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1002(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1002(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.is15sHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1002(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ MediaPlayer access$102(SAVideoPlayer x0, MediaPlayer x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$102(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$102(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayer = x0.mediaPlayer = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$102(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        return mediaPlayer;
    }

    static /* synthetic */ SAMediaController access$1100(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1100(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Ltv/superawesome/lib/savideoplayer/SAMediaController;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (SAMediaController) DexBridge.generateEmptyObject("Ltv/superawesome/lib/savideoplayer/SAMediaController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1100(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Ltv/superawesome/lib/savideoplayer/SAMediaController;");
        SAMediaController sAMediaController = x0.controller;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1100(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Ltv/superawesome/lib/savideoplayer/SAMediaController;");
        return sAMediaController;
    }

    static /* synthetic */ FrameLayout access$1200(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1200(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1200(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/widget/FrameLayout;");
        FrameLayout frameLayout = x0.videoHolder;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1200(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/widget/FrameLayout;");
        return frameLayout;
    }

    static /* synthetic */ FrameLayout.LayoutParams access$1300(SAVideoPlayer x0, float x1, float x2, float x3, float x4) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1300(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;FFFF)Landroid/widget/FrameLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (FrameLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/FrameLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1300(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;FFFF)Landroid/widget/FrameLayout$LayoutParams;");
        FrameLayout.LayoutParams videoViewLayoutParams = x0.getVideoViewLayoutParams(x1, x2, x3, x4);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1300(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;FFFF)Landroid/widget/FrameLayout$LayoutParams;");
        return videoViewLayoutParams;
    }

    static /* synthetic */ VideoView access$1400(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1400(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/widget/VideoView;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new VideoView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1400(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/widget/VideoView;");
        VideoView videoView = x0.videoView;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1400(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Landroid/widget/VideoView;");
        return videoView;
    }

    static /* synthetic */ int access$1500(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1500(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1500(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        int i = x0.mCurrentSeekPos;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1500(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        return i;
    }

    static /* synthetic */ int access$1502(SAVideoPlayer x0, int x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1502(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1502(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        int i = x0.mCurrentSeekPos = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1502(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        return i;
    }

    static /* synthetic */ int access$1600(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1600(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1600(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        int i = x0.oldWidth;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1600(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        return i;
    }

    static /* synthetic */ int access$1602(SAVideoPlayer x0, int x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1602(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1602(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        int i = x0.oldWidth = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1602(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        return i;
    }

    static /* synthetic */ int access$1700(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1700(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1700(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        int i = x0.oldHeight;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1700(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        return i;
    }

    static /* synthetic */ int access$1702(SAVideoPlayer x0, int x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1702(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1702(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        int i = x0.oldHeight = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1702(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        return i;
    }

    static /* synthetic */ boolean access$1800(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1800(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1800(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.isErrorHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1800(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$1802(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1802(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1802(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.isErrorHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$1802(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ int access$200(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$200(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$200(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        int i = x0.current;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$200(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        return i;
    }

    static /* synthetic */ int access$202(SAVideoPlayer x0, int x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$202(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$202(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        int i = x0.current = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$202(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        return i;
    }

    static /* synthetic */ int access$300(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$300(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$300(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        int i = x0.duration;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$300(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)I");
        return i;
    }

    static /* synthetic */ int access$302(SAVideoPlayer x0, int x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$302(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$302(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        int i = x0.duration = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$302(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;I)I");
        return i;
    }

    static /* synthetic */ boolean access$400(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$400(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$400(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.isStartHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$400(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$402(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$402(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$402(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.isStartHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$402(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ SAVideoPlayerEventInterface access$500(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$500(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEventInterface;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$500(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEventInterface;");
        SAVideoPlayerEventInterface sAVideoPlayerEventInterface = x0.eventListener;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$500(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEventInterface;");
        return sAVideoPlayerEventInterface;
    }

    static /* synthetic */ boolean access$600(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$600(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$600(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.is2SHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$600(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$602(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$602(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$602(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.is2SHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$602(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$700(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$700(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$700(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.isFirstQuartileHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$700(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$702(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$702(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$702(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.isFirstQuartileHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$702(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$800(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$800(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$800(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.isMidpointHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$800(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$802(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$802(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$802(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.isMidpointHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$802(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$900(SAVideoPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$900(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$900(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        boolean z = x0.isThirdQuartileHandled;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$900(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;)Z");
        return z;
    }

    static /* synthetic */ boolean access$902(SAVideoPlayer x0, boolean x1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$902(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$902(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        boolean z = x0.isThirdQuartileHandled = x1;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->access$902(Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;Z)Z");
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FrameLayout.LayoutParams getVideoViewLayoutParams(float sourceW, float sourceH, float boundingW, float boundingH) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoViewLayoutParams(FFFF)Landroid/widget/FrameLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (FrameLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/FrameLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoViewLayoutParams(FFFF)Landroid/widget/FrameLayout$LayoutParams;");
        FrameLayout.LayoutParams layoutParamsSafedk_SAVideoPlayer_getVideoViewLayoutParams_a639e52df49334427344f6247dc4a433 = safedk_SAVideoPlayer_getVideoViewLayoutParams_a639e52df49334427344f6247dc4a433(sourceW, sourceH, boundingW, boundingH);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoViewLayoutParams(FFFF)Landroid/widget/FrameLayout$LayoutParams;");
        return layoutParamsSafedk_SAVideoPlayer_getVideoViewLayoutParams_a639e52df49334427344f6247dc4a433;
    }

    public void close() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->close()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->close()V");
            safedk_SAVideoPlayer_close_d2279389bbdcdecb10390c993923d9ca();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->close()V");
        }
    }

    public MediaPlayer getMediaPlayer() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getMediaPlayer()Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getMediaPlayer()Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_SAVideoPlayer_getMediaPlayer_ca2221e3476112c33834992e3af3c24b = safedk_SAVideoPlayer_getMediaPlayer_ca2221e3476112c33834992e3af3c24b();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getMediaPlayer()Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_SAVideoPlayer_getMediaPlayer_ca2221e3476112c33834992e3af3c24b;
    }

    public FrameLayout getVideoHolder() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoHolder()Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoHolder()Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_SAVideoPlayer_getVideoHolder_1b842d5b1899a0e3a1bb4b5f266e5d68 = safedk_SAVideoPlayer_getVideoHolder_1b842d5b1899a0e3a1bb4b5f266e5d68();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoHolder()Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_SAVideoPlayer_getVideoHolder_1b842d5b1899a0e3a1bb4b5f266e5d68;
    }

    public VideoView getVideoPlayer() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoPlayer()Landroid/widget/VideoView;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new VideoView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoPlayer()Landroid/widget/VideoView;");
        VideoView videoViewSafedk_SAVideoPlayer_getVideoPlayer_27b8d194019750dbdf5cd36582edffc8 = safedk_SAVideoPlayer_getVideoPlayer_27b8d194019750dbdf5cd36582edffc8();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->getVideoPlayer()Landroid/widget/VideoView;");
        return videoViewSafedk_SAVideoPlayer_getVideoPlayer_27b8d194019750dbdf5cd36582edffc8;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onCreate(savedInstanceState);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->onCreate(Landroid/os/Bundle;)V");
        safedk_SAVideoPlayer_onCreate_9a69a5c8f4c3e80506fda9be3cb4e746(savedInstanceState);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_SAVideoPlayer_onCreateView_3bef1eed3e073bfd742ac914009050c1 = safedk_SAVideoPlayer_onCreateView_3bef1eed3e073bfd742ac914009050c1(inflater, container, savedInstanceState);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_SAVideoPlayer_onCreateView_3bef1eed3e073bfd742ac914009050c1;
    }

    @Deprecated
    public void pausePlayer() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->pausePlayer()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->pausePlayer()V");
            safedk_SAVideoPlayer_pausePlayer_8a01db88d4979ef3b922cab7e83d936a();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->pausePlayer()V");
        }
    }

    public void play(String path) throws Exception {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->play(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->play(Ljava/lang/String;)V");
            safedk_SAVideoPlayer_play_d8f0931154cb606be2fc07c7d54f4319(path);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->play(Ljava/lang/String;)V");
        }
    }

    @Deprecated
    public void resumePlayer() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->resumePlayer()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->resumePlayer()V");
            safedk_SAVideoPlayer_resumePlayer_ea9a80e39abb00b90d8c9220a44e36df();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->resumePlayer()V");
        }
    }

    public void setClickListener(SAVideoPlayerClickInterface listener) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setClickListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerClickInterface;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setClickListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerClickInterface;)V");
            safedk_SAVideoPlayer_setClickListener_93591a79fbe9cac7b7c696d9e7f594ca(listener);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setClickListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerClickInterface;)V");
        }
    }

    public void setEventListener(SAVideoPlayerEventInterface listener) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setEventListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEventInterface;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setEventListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEventInterface;)V");
            safedk_SAVideoPlayer_setEventListener_7d05bbaa018ac7eac75925bcdf0f6c55(listener);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setEventListener(Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEventInterface;)V");
        }
    }

    public void setShouldShowSmallClickButton(boolean value) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setShouldShowSmallClickButton(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setShouldShowSmallClickButton(Z)V");
            safedk_SAVideoPlayer_setShouldShowSmallClickButton_1a78b89adb5602b9cf7aa06046347837(value);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;->setShouldShowSmallClickButton(Z)V");
        }
    }

    private SAVideoPlayer(StartTimeStats p1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/savideoplayer/SAVideoPlayer;-><init>()V")) {
            this.controller = null;
            this.videoHolder = null;
            this.videoView = null;
            this.mediaPlayer = null;
            this.oldWidth = 0;
            this.oldHeight = 0;
            this.shouldShowSmallClickButton = false;
            this.mCurrentSeekPos = 0;
            this.isStartHandled = false;
            this.is2SHandled = false;
            this.isFirstQuartileHandled = false;
            this.isMidpointHandled = false;
            this.isThirdQuartileHandled = false;
            this.isCompleteHandled = false;
            this.is15sHandled = false;
            this.isErrorHandled = false;
            this.current = 0;
            this.duration = 0;
            this.eventListener = null;
            this.clickListener = null;
            this.eventListener = new SAVideoPlayerEventInterface() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.1
                @Override // tv.superawesome.lib.savideoplayer.SAVideoPlayerEventInterface
                public void saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent event, int time, int duration) {
                }
            };
            this.clickListener = new SAVideoPlayerClickInterface() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                }
            };
        }
    }

    public void safedk_SAVideoPlayer_onCreate_9a69a5c8f4c3e80506fda9be3cb4e746(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
        if (this != null) {
            setRetainInstance(true);
        }
        Log.d("SuperAwesome", "SAVideoPlayer - On Create");
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.3
            @Override // java.lang.Runnable
            public void run() {
                if (!SAVideoPlayer.access$000(SAVideoPlayer.this)) {
                    if (SAVideoPlayer.access$100(SAVideoPlayer.this) != null) {
                        SAVideoPlayer.access$202(SAVideoPlayer.this, SAVideoPlayer.access$100(SAVideoPlayer.this).getCurrentPosition());
                        SAVideoPlayer.access$302(SAVideoPlayer.this, SAVideoPlayer.access$100(SAVideoPlayer.this).getDuration());
                        if (SAVideoPlayer.access$200(SAVideoPlayer.this) >= 1 && !SAVideoPlayer.access$400(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$402(SAVideoPlayer.this, true);
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_Start, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                        if (SAVideoPlayer.access$200(SAVideoPlayer.this) >= 2000 && !SAVideoPlayer.access$600(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$602(SAVideoPlayer.this, true);
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_2s, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                        if (SAVideoPlayer.access$200(SAVideoPlayer.this) >= SAVideoPlayer.access$300(SAVideoPlayer.this) / 4 && !SAVideoPlayer.access$700(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$702(SAVideoPlayer.this, true);
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_1_4, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                        if (SAVideoPlayer.access$200(SAVideoPlayer.this) >= SAVideoPlayer.access$300(SAVideoPlayer.this) / 2 && !SAVideoPlayer.access$800(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$802(SAVideoPlayer.this, true);
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_1_2, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                        if (SAVideoPlayer.access$200(SAVideoPlayer.this) >= (SAVideoPlayer.access$300(SAVideoPlayer.this) * 3) / 4 && !SAVideoPlayer.access$900(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$902(SAVideoPlayer.this, true);
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_3_4, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                        if (SAVideoPlayer.access$200(SAVideoPlayer.this) >= 15000 && !SAVideoPlayer.access$1000(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$1002(SAVideoPlayer.this, true);
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_15s, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                        if (SAVideoPlayer.access$1100(SAVideoPlayer.this) != null) {
                            int remaining = (SAVideoPlayer.access$300(SAVideoPlayer.this) - SAVideoPlayer.access$200(SAVideoPlayer.this)) / 1000;
                            SAVideoPlayer.access$1100(SAVideoPlayer.this).setChronographText("Ad: " + remaining);
                        }
                    }
                    handler.postDelayed(this, 500L);
                }
            }
        }, 500L);
    }

    public View safedk_SAVideoPlayer_onCreateView_3bef1eed3e073bfd742ac914009050c1(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Log.d("SuperAwesome", "SAVideoPlayer - On Create View");
        if (this.videoHolder == null) {
            this.videoHolder = new FrameLayout(getActivity());
            this.videoHolder.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.videoHolder.setBackgroundColor(-16777216);
            this.videoView = new VideoView(getActivity());
            this.videoView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.4
                @Override // android.view.SurfaceHolder.Callback
                public void surfaceCreated(SurfaceHolder holder) {
                    Log.d("SuperAwesome", "Video View - Surface Created with Media Player " + SAVideoPlayer.access$100(SAVideoPlayer.this));
                    if (SAVideoPlayer.access$100(SAVideoPlayer.this) != null) {
                        SAVideoPlayer.access$100(SAVideoPlayer.this).setDisplay(holder);
                        try {
                            SAVideoPlayer.access$100(SAVideoPlayer.this).prepare();
                            Log.d("SuperAwesome", "Video View - Set holder for Media Player and started Preparing");
                        } catch (Exception e) {
                            Log.w("SuperAwesome", "Non fatal exception happened whilst preparing the media player " + e.getMessage());
                        }
                        int mpWidth = SAVideoPlayer.access$100(SAVideoPlayer.this).getVideoWidth();
                        int mpHeight = SAVideoPlayer.access$100(SAVideoPlayer.this).getVideoHeight();
                        int cWidth = SAVideoPlayer.access$1200(SAVideoPlayer.this).getMeasuredWidth();
                        int cHeight = SAVideoPlayer.access$1200(SAVideoPlayer.this).getMeasuredHeight();
                        SAVideoPlayer.access$1400(SAVideoPlayer.this).setLayoutParams(SAVideoPlayer.access$1300(SAVideoPlayer.this, mpWidth, mpHeight, cWidth, cHeight));
                        Log.d("SuperAwesome", "Container " + cWidth + ", " + cHeight);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
                    Log.d("SuperAwesome", "Video View - Surface changed");
                }

                @Override // android.view.SurfaceHolder.Callback
                public void surfaceDestroyed(SurfaceHolder holder) {
                    Log.d("SuperAwesome", "Video View - Surface destroyed with Media Player " + SAVideoPlayer.access$100(SAVideoPlayer.this));
                    if (SAVideoPlayer.access$100(SAVideoPlayer.this) != null) {
                        SAVideoPlayer.access$1502(SAVideoPlayer.this, SAVideoPlayer.access$100(SAVideoPlayer.this).getCurrentPosition());
                        SAVideoPlayer.access$100(SAVideoPlayer.this).stop();
                    }
                }
            });
            FrameLayout frameLayout = this.videoHolder;
            VideoView videoView = this.videoView;
            if (videoView != null) {
                frameLayout.addView(videoView);
            }
            this.videoHolder.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.5
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int newWidth = SAVideoPlayer.access$1200(SAVideoPlayer.this).getMeasuredWidth();
                    int newHeight = SAVideoPlayer.access$1200(SAVideoPlayer.this).getMeasuredHeight();
                    if ((newWidth != SAVideoPlayer.access$1600(SAVideoPlayer.this) || newHeight != SAVideoPlayer.access$1700(SAVideoPlayer.this)) && SAVideoPlayer.access$100(SAVideoPlayer.this) != null) {
                        SAVideoPlayer.access$1602(SAVideoPlayer.this, newWidth);
                        SAVideoPlayer.access$1702(SAVideoPlayer.this, newHeight);
                        int mpWidth = SAVideoPlayer.access$100(SAVideoPlayer.this).getVideoWidth();
                        int mpHeight = SAVideoPlayer.access$100(SAVideoPlayer.this).getVideoHeight();
                        int cWidth = SAVideoPlayer.access$1200(SAVideoPlayer.this).getMeasuredWidth();
                        int cHeight = SAVideoPlayer.access$1200(SAVideoPlayer.this).getMeasuredHeight();
                        SAVideoPlayer.access$1400(SAVideoPlayer.this).setLayoutParams(SAVideoPlayer.access$1300(SAVideoPlayer.this, mpWidth, mpHeight, cWidth, cHeight));
                    }
                }
            });
            this.controller = new SAMediaController(getActivity());
            this.controller.setShouldShowSmallClickButton(this.shouldShowSmallClickButton);
            this.controller.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.controller.initialize();
            this.controller.setClickListener(this.clickListener);
            FrameLayout frameLayout2 = this.videoHolder;
            SAMediaController sAMediaController = this.controller;
            if (sAMediaController != null) {
                frameLayout2.addView(sAMediaController);
            }
            this.eventListener.saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_Prepared, this.current, this.duration);
        } else {
            p1.removeView(this.videoHolder);
        }
        return this.videoHolder;
    }

    public void safedk_SAVideoPlayer_play_d8f0931154cb606be2fc07c7d54f4319(String p0) throws Exception {
        Activity current = getActivity();
        if (current == null) {
            this.eventListener.saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_Error, this.current, this.duration);
            throw new Exception("Fragment not prepared yet! Await the 'Video_Prepared' event in order to play.");
        }
        File file = new File(current.getFilesDir(), p0);
        if (SuperAwesomeFilesBridge.fileExists(file)) {
            String videoURL = file.toString();
            this.mediaPlayer = new MediaPlayer();
            this.mediaPlayer.setDataSource(current, Uri.parse(videoURL));
            this.mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.6
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mp) {
                    Log.d("SuperAwesome", "Media Player - Prepared");
                    mp.start();
                    if (SAVideoPlayer.access$1500(SAVideoPlayer.this) != 0) {
                        mp.seekTo(SAVideoPlayer.access$1500(SAVideoPlayer.this));
                        mp.start();
                    }
                }
            });
            this.mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.7
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    Log.d("SuperAwesome", "Media Player - Error");
                    if (!SAVideoPlayer.access$1800(SAVideoPlayer.this)) {
                        SAVideoPlayer.access$1802(SAVideoPlayer.this, true);
                        SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_Error, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        return false;
                    }
                    return false;
                }
            });
            this.mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: tv.superawesome.lib.savideoplayer.SAVideoPlayer.8
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mp) {
                    Log.d("SuperAwesome", "Media Player - Completed");
                    SAVideoPlayer.access$1200(SAVideoPlayer.this).removeView(SAVideoPlayer.access$1400(SAVideoPlayer.this));
                    SAVideoPlayer.access$1200(SAVideoPlayer.this).removeView(SAVideoPlayer.access$1100(SAVideoPlayer.this));
                    mp.stop();
                    mp.setDisplay(null);
                    mp.release();
                    SAVideoPlayer.access$102(SAVideoPlayer.this, null);
                    if (!SAVideoPlayer.access$000(SAVideoPlayer.this)) {
                        SAVideoPlayer.access$002(SAVideoPlayer.this, true);
                        if (!SAVideoPlayer.access$1800(SAVideoPlayer.this)) {
                            SAVideoPlayer.access$500(SAVideoPlayer.this).saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_End, SAVideoPlayer.access$200(SAVideoPlayer.this), SAVideoPlayer.access$300(SAVideoPlayer.this));
                        }
                    }
                }
            });
            return;
        }
        this.eventListener.saVideoPlayerDidReceiveEvent(SAVideoPlayerEvent.Video_Error, this.current, this.duration);
        throw new Exception("File " + p0 + " does not exist on disk. Will not play!");
    }

    public void safedk_SAVideoPlayer_setShouldShowSmallClickButton_1a78b89adb5602b9cf7aa06046347837(boolean p0) {
        this.shouldShowSmallClickButton = p0;
    }

    public void safedk_SAVideoPlayer_setEventListener_7d05bbaa018ac7eac75925bcdf0f6c55(SAVideoPlayerEventInterface p0) {
        if (p0 == null) {
            p0 = this.eventListener;
        }
        this.eventListener = p0;
    }

    public void safedk_SAVideoPlayer_setClickListener_93591a79fbe9cac7b7c696d9e7f594ca(SAVideoPlayerClickInterface p0) {
        if (p0 == null) {
            p0 = this.clickListener;
        }
        this.clickListener = p0;
    }

    @Deprecated
    public void safedk_SAVideoPlayer_pausePlayer_8a01db88d4979ef3b922cab7e83d936a() {
        if (!this.isCompleteHandled && !this.isErrorHandled) {
            this.mediaPlayer.pause();
        }
    }

    @Deprecated
    public void safedk_SAVideoPlayer_resumePlayer_ea9a80e39abb00b90d8c9220a44e36df() {
        if (!this.isCompleteHandled && !this.isErrorHandled) {
            this.mediaPlayer.start();
        }
    }

    public void safedk_SAVideoPlayer_close_d2279389bbdcdecb10390c993923d9ca() {
        Log.d("SuperAwesome", "SAVideoPlayer - Close!");
        this.isCompleteHandled = true;
        this.videoHolder.removeView(this.videoView);
        this.videoHolder.removeView(this.controller);
        if (this.mediaPlayer != null) {
            this.mediaPlayer.stop();
            this.mediaPlayer.setDisplay(null);
            this.mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }

    public VideoView safedk_SAVideoPlayer_getVideoPlayer_27b8d194019750dbdf5cd36582edffc8() {
        return this.videoView;
    }

    public MediaPlayer safedk_SAVideoPlayer_getMediaPlayer_ca2221e3476112c33834992e3af3c24b() {
        return this.mediaPlayer;
    }

    public FrameLayout safedk_SAVideoPlayer_getVideoHolder_1b842d5b1899a0e3a1bb4b5f266e5d68() {
        return this.videoHolder;
    }

    private FrameLayout.LayoutParams safedk_SAVideoPlayer_getVideoViewLayoutParams_a639e52df49334427344f6247dc4a433(float p0, float p1, float p2, float p3) {
        float H;
        float W;
        float Y;
        float X;
        float sourceRatio = p0 / p1;
        float boundingRatio = p2 / p3;
        if (sourceRatio > boundingRatio) {
            W = p2;
            H = W / sourceRatio;
            X = 0.0f;
            Y = (p3 - H) / 2.0f;
        } else {
            H = p3;
            W = sourceRatio * H;
            Y = 0.0f;
            X = (p2 - W) / 2.0f;
        }
        FrameLayout.LayoutParams returnParams = new FrameLayout.LayoutParams((int) W, (int) H);
        returnParams.setMargins((int) X, (int) Y, 0, 0);
        return returnParams;
    }
}
