package com.google.android.gms.games;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.games.video.CaptureState;
import com.google.android.gms.games.video.VideoCapabilities;
import com.google.android.gms.games.video.Videos;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class VideosClient extends com.google.android.gms.internal.games.zzu {
    public static final int CAPTURE_OVERLAY_STATE_CAPTURE_STARTED = 2;
    public static final int CAPTURE_OVERLAY_STATE_CAPTURE_STOPPED = 3;
    public static final int CAPTURE_OVERLAY_STATE_DISMISSED = 4;
    public static final int CAPTURE_OVERLAY_STATE_SHOWN = 1;
    private static final PendingResultUtil.ResultConverter<Videos.CaptureAvailableResult, Boolean> zzex = null;
    private static final PendingResultUtil.ResultConverter<Videos.CaptureStateResult, CaptureState> zzey = null;
    private static final PendingResultUtil.ResultConverter<Videos.CaptureCapabilitiesResult, VideoCapabilities> zzez = null;

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnCaptureOverlayStateListener extends Videos.CaptureOverlayStateListener {
        @Override // com.google.android.gms.games.video.Videos.CaptureOverlayStateListener
        void onCaptureOverlayStateChanged(int i);
    }

    static {
        Logger.d("PlayGamesServices|SafeDK: Execution> Lcom/google/android/gms/games/VideosClient;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.games", "Lcom/google/android/gms/games/VideosClient;-><clinit>()V");
        safedk_VideosClient_clinit_aa30ba7f50ca6b27f692c0b843387d17();
        startTimeStats.stopMeasure("Lcom/google/android/gms/games/VideosClient;-><clinit>()V");
    }

    VideosClient(@NonNull Activity activity, @NonNull Games.GamesOptions gamesOptions) {
        super(activity, gamesOptions);
    }

    VideosClient(@NonNull Context context, @NonNull Games.GamesOptions gamesOptions) {
        super(context, gamesOptions);
    }

    static void safedk_VideosClient_clinit_aa30ba7f50ca6b27f692c0b843387d17() {
        zzex = new zzda();
        zzey = new zzdb();
        zzez = new zzdc();
    }

    public Task<VideoCapabilities> getCaptureCapabilities() {
        return com.google.android.gms.games.internal.zzi.toTask(Games.Videos.getCaptureCapabilities(asGoogleApiClient()), zzez);
    }

    public Task<Intent> getCaptureOverlayIntent() {
        return doRead(new zzcw(this));
    }

    public Task<CaptureState> getCaptureState() {
        return com.google.android.gms.games.internal.zzi.toTask(Games.Videos.getCaptureState(asGoogleApiClient()), zzey);
    }

    public Task<Boolean> isCaptureAvailable(int i) {
        return com.google.android.gms.games.internal.zzi.toTask(Games.Videos.isCaptureAvailable(asGoogleApiClient(), i), zzex);
    }

    public Task<Boolean> isCaptureSupported() {
        return doRead(new zzcx(this));
    }

    public Task<Void> registerOnCaptureOverlayStateChangedListener(@NonNull OnCaptureOverlayStateListener onCaptureOverlayStateListener) {
        ListenerHolder<L> listenerHolderRegisterListener = registerListener(onCaptureOverlayStateListener, OnCaptureOverlayStateListener.class.getSimpleName());
        return doRegisterEventListener(new zzcy(this, listenerHolderRegisterListener, listenerHolderRegisterListener), new zzcz(this, listenerHolderRegisterListener.getListenerKey()));
    }

    public Task<Boolean> unregisterOnCaptureOverlayStateChangedListener(@NonNull OnCaptureOverlayStateListener onCaptureOverlayStateListener) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(onCaptureOverlayStateListener, OnCaptureOverlayStateListener.class.getSimpleName()));
    }
}
