package com.inmobi.rendering.mraid;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.MediaController;
import android.widget.VideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public final class MediaRenderView extends VideoView implements Application.ActivityLifecycleCallbacks, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    private static final String l = null;
    public CustomMediaController a;
    public Bitmap b;
    public ViewGroup c;
    public a d;
    int e;
    boolean f;
    public String g;
    public String h;
    boolean i;
    int j;
    int k;
    private boolean m;
    private MediaPlayer n;
    private WeakReference<Activity> o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void a(MediaRenderView mediaRenderView);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;-><clinit>()V");
            safedk_MediaRenderView_clinit_76937dc9deda8fe5fb50f980e804bbf9();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaRenderView(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;-><init>(Landroid/app/Activity;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;-><init>(Landroid/app/Activity;)V");
    }

    static /* synthetic */ CustomMediaController a(MediaRenderView mediaRenderView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Lcom/inmobi/rendering/mraid/MediaRenderView;)Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (CustomMediaController) DexBridge.generateEmptyObject("Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Lcom/inmobi/rendering/mraid/MediaRenderView;)Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        CustomMediaController customMediaControllerSafedk_MediaRenderView_a_d5ad2d2f2095d2d008ab9680e8c536d9 = safedk_MediaRenderView_a_d5ad2d2f2095d2d008ab9680e8c536d9(mediaRenderView);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Lcom/inmobi/rendering/mraid/MediaRenderView;)Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        return customMediaControllerSafedk_MediaRenderView_a_d5ad2d2f2095d2d008ab9680e8c536d9;
    }

    static /* synthetic */ CustomMediaController a(MediaRenderView mediaRenderView, CustomMediaController customMediaController) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Lcom/inmobi/rendering/mraid/MediaRenderView;Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;)Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (CustomMediaController) DexBridge.generateEmptyObject("Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Lcom/inmobi/rendering/mraid/MediaRenderView;Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;)Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        CustomMediaController customMediaControllerSafedk_MediaRenderView_a_a87fbd5f24d486560c7dd76ea2130937 = safedk_MediaRenderView_a_a87fbd5f24d486560c7dd76ea2130937(mediaRenderView, customMediaController);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Lcom/inmobi/rendering/mraid/MediaRenderView;Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;)Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;");
        return customMediaControllerSafedk_MediaRenderView_a_a87fbd5f24d486560c7dd76ea2130937;
    }

    public static String a(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_MediaRenderView_a_c71561868986c42615319da1cf848c10 = safedk_MediaRenderView_a_c71561868986c42615319da1cf848c10(str);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->a(Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_MediaRenderView_a_c71561868986c42615319da1cf848c10;
    }

    public static Bitmap b(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        Bitmap bitmapSafedk_MediaRenderView_b_87ed6f14111774e82fee17d8438208e2 = safedk_MediaRenderView_b_87ed6f14111774e82fee17d8438208e2(str);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->b(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        return bitmapSafedk_MediaRenderView_b_87ed6f14111774e82fee17d8438208e2;
    }

    static /* synthetic */ String b() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->b()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->b()Ljava/lang/String;");
        String strSafedk_MediaRenderView_b_030f39fc6687022bfbb10977e8dec2a8 = safedk_MediaRenderView_b_030f39fc6687022bfbb10977e8dec2a8();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->b()Ljava/lang/String;");
        return strSafedk_MediaRenderView_b_030f39fc6687022bfbb10977e8dec2a8;
    }

    public final void a() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->a()V");
            safedk_MediaRenderView_a_1710e708dfceea67cb460fd3e1c7c84a();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->a()V");
        }
    }

    public final ViewGroup getViewContainer() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->getViewContainer()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->getViewContainer()Landroid/view/ViewGroup;");
        ViewGroup viewGroupSafedk_MediaRenderView_getViewContainer_164917d954b2520527ce52a54a6dc254 = safedk_MediaRenderView_getViewContainer_164917d954b2520527ce52a54a6dc254();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->getViewContainer()Landroid/view/ViewGroup;");
        return viewGroupSafedk_MediaRenderView_getViewContainer_164917d954b2520527ce52a54a6dc254;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_MediaRenderView_onActivityCreated_a94dee45dc3ba5367f778389e8727717(activity, bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_MediaRenderView_onActivityDestroyed_b19ca3665cc01511841491d67a258f83(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_MediaRenderView_onActivityPaused_d816621b29e817f8f70977ca952625af(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_MediaRenderView_onActivityResumed_f93d723a6c5cdb7a8f6992b188868c50(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_MediaRenderView_onActivitySaveInstanceState_a13ebfba1fa3ada903c17bea16f18700(activity, bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_MediaRenderView_onActivityStarted_7f7b83228440a20645b87ffe2c16c761(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_MediaRenderView_onActivityStopped_973d36c631eb272a3947648e02ed806c(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_MediaRenderView_onCompletion_8b3d384e04cd59ee2a99b0faf1782b2d(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_MediaRenderView_onError_35b7c1ac648db79712f5e5c1ec222357 = safedk_MediaRenderView_onError_35b7c1ac648db79712f5e5c1ec222357(mediaPlayer, i, i2);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_MediaRenderView_onError_35b7c1ac648db79712f5e5c1ec222357;
    }

    @Override // android.widget.VideoView, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onLayout(ZIIII)V");
        safedk_MediaRenderView_onLayout_ab2b2c7480c9c7f49dfb435725f7ba13(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onLayout(ZIIII)V");
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_MediaRenderView_onPrepared_747677bf0daec4f56bccb52f609fd3d3(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.View
    @TargetApi(16)
    protected final void onVisibilityChanged(@NonNull View view, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_MediaRenderView_onVisibilityChanged_2aeab7aed874bc10ad22f0fc8b6c37b2(view, i);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @Override // android.view.SurfaceView, android.view.View
    protected final void onWindowVisibilityChanged(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->onWindowVisibilityChanged(I)V");
        safedk_MediaRenderView_onWindowVisibilityChanged_b465621dd0b331b05de27592d9697f66(i);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->onWindowVisibilityChanged(I)V");
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->pause()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.pause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->pause()V");
        safedk_MediaRenderView_pause_1e290df17c609ad7ca801eac6a162891();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->pause()V");
    }

    public final void setListener(a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->setListener(Lcom/inmobi/rendering/mraid/MediaRenderView$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->setListener(Lcom/inmobi/rendering/mraid/MediaRenderView$a;)V");
            safedk_MediaRenderView_setListener_4bc0b4d99efb36726d4be96948ec14ae(aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->setListener(Lcom/inmobi/rendering/mraid/MediaRenderView$a;)V");
        }
    }

    public final void setPlaybackData(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->setPlaybackData(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->setPlaybackData(Ljava/lang/String;)V");
            safedk_MediaRenderView_setPlaybackData_fbe69396e4060513e37fff6ef0e942e1(str);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->setPlaybackData(Ljava/lang/String;)V");
        }
    }

    public final void setViewContainer(ViewGroup viewGroup) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->setViewContainer(Landroid/view/ViewGroup;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->setViewContainer(Landroid/view/ViewGroup;)V");
            safedk_MediaRenderView_setViewContainer_f96a47fc314346e5b0cd3844e83d9faf(viewGroup);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->setViewContainer(Landroid/view/ViewGroup;)V");
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public final void start() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;->start()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.start();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView;->start()V");
        safedk_MediaRenderView_start_cbec587387baf9e89199c443e7e5f8db();
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView;->start()V");
    }

    static CustomMediaController safedk_MediaRenderView_a_a87fbd5f24d486560c7dd76ea2130937(MediaRenderView p0, CustomMediaController p1) {
        p0.a = p1;
        return p1;
    }

    static CustomMediaController safedk_MediaRenderView_a_d5ad2d2f2095d2d008ab9680e8c536d9(MediaRenderView p0) {
        return p0.a;
    }

    static String safedk_MediaRenderView_b_030f39fc6687022bfbb10977e8dec2a8() {
        return l;
    }

    static void safedk_MediaRenderView_clinit_76937dc9deda8fe5fb50f980e804bbf9() {
        l = MediaRenderView.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaRenderView(Activity p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView;-><init>(Landroid/app/Activity;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/mraid/MediaRenderView;-><init>(Landroid/app/Activity;)V")) {
            return;
        }
        super(p1);
        this.m = false;
        setZOrderOnTop(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setDrawingCacheEnabled(true);
        this.e = 100;
        this.j = -1;
        this.k = 0;
        this.f = false;
        this.o = new WeakReference<>(p1);
        Application application = p1.getApplication();
        if (this != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    protected void safedk_MediaRenderView_onWindowVisibilityChanged_b465621dd0b331b05de27592d9697f66(int p0) {
        super.onWindowVisibilityChanged(p0);
        new StringBuilder(">>> onWindowVisibilityChanged (").append(p0).append(")");
    }

    protected void safedk_MediaRenderView_onLayout_ab2b2c7480c9c7f49dfb435725f7ba13(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        getHolder().setSizeFromLayout();
    }

    @TargetApi(16)
    protected void safedk_MediaRenderView_onVisibilityChanged_2aeab7aed874bc10ad22f0fc8b6c37b2(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        new StringBuilder(">>> onVisibilityChanged (").append(p1).append(")");
        if (p1 == 0) {
            if (Build.VERSION.SDK_INT >= 16) {
                Context contextB = com.inmobi.commons.a.a.b();
                if (contextB != null) {
                    setBackground(new BitmapDrawable(contextB.getResources(), this.b));
                    return;
                }
                return;
            }
            setBackgroundDrawable(new BitmapDrawable(this.b));
        }
    }

    public void safedk_MediaRenderView_onCompletion_8b3d384e04cd59ee2a99b0faf1782b2d(MediaPlayer p0) {
    }

    public boolean safedk_MediaRenderView_onError_35b7c1ac648db79712f5e5c1ec222357(MediaPlayer p0, int p1, int p2) {
        new StringBuilder(">>> onError (").append(p1).append(", ").append(p2).append(")");
        a();
        return false;
    }

    public void safedk_MediaRenderView_onPrepared_747677bf0daec4f56bccb52f609fd3d3(MediaPlayer p0) {
        this.n = p0;
        p0.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.inmobi.rendering.mraid.MediaRenderView.1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                MediaRenderView.b();
                if (MediaRenderView.a(MediaRenderView.this) == null) {
                    MediaRenderView.a(MediaRenderView.this, new CustomMediaController(MediaRenderView.this.getContext()));
                    MediaRenderView.a(MediaRenderView.this).setAnchorView(MediaRenderView.this);
                    MediaRenderView.this.setMediaController(MediaRenderView.a(MediaRenderView.this));
                    MediaRenderView.this.requestLayout();
                    MediaRenderView.this.requestFocus();
                }
            }
        });
        int i = this.k;
        if (i < getDuration()) {
            this.k = i;
            seekTo(i);
        }
        this.i = true;
        this.d.a();
        start();
    }

    public void safedk_MediaRenderView_setPlaybackData_fbe69396e4060513e37fff6ef0e942e1(String p0) {
        this.h = a(p0);
        this.g = "anonymous";
        if (this.b == null) {
            this.b = Bitmap.createBitmap(24, 24, Bitmap.Config.ARGB_8888);
            this.b = b(this.h);
        }
    }

    public void safedk_MediaRenderView_start_cbec587387baf9e89199c443e7e5f8db() {
        if (!this.m) {
            super.start();
        }
    }

    public void safedk_MediaRenderView_pause_1e290df17c609ad7ca801eac6a162891() {
        super.pause();
    }

    public void safedk_MediaRenderView_a_1710e708dfceea67cb460fd3e1c7c84a() {
        stopPlayback();
        if (this.c != null) {
            ViewGroup viewGroup = (ViewGroup) this.c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.c);
            }
            ViewGroup viewGroup2 = (ViewGroup) getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this);
            }
            setBackgroundColor(0);
            this.c = null;
        }
        super.setMediaController(null);
        this.a = null;
        if (this.d != null) {
            this.d.a(this);
        }
    }

    public ViewGroup safedk_MediaRenderView_getViewContainer_164917d954b2520527ce52a54a6dc254() {
        return this.c;
    }

    public void safedk_MediaRenderView_setViewContainer_f96a47fc314346e5b0cd3844e83d9faf(ViewGroup p0) {
        this.c = p0;
    }

    public void safedk_MediaRenderView_setListener_4bc0b4d99efb36726d4be96948ec14ae(a p0) {
        this.d = p0;
    }

    public static String safedk_MediaRenderView_a_c71561868986c42615319da1cf848c10(String p0) {
        byte[] bytes = p0.getBytes();
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            if ((b & 128) <= 0) {
                sb.append((char) b);
            } else {
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
                sb.append("%").append(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]}));
            }
        }
        try {
            return new String(sb.toString().getBytes(), "ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            return "";
        }
    }

    public static Bitmap safedk_MediaRenderView_b_87ed6f14111774e82fee17d8438208e2(String p0) {
        try {
            return (Bitmap) Class.forName("android.media.ThumbnailUtils").getDeclaredMethod("createVideoThumbnail", String.class, Integer.TYPE).invoke(null, p0, 1);
        } catch (ClassNotFoundException e) {
            return null;
        } catch (IllegalAccessException e2) {
            return null;
        } catch (NoSuchMethodException e3) {
            return null;
        } catch (InvocationTargetException e4) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: loaded from: classes3.dex */
    public static class CustomMediaController extends MediaController {
        /* JADX WARN: Illegal instructions before constructor call */
        public CustomMediaController(Context context) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;-><init>(Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;-><init>(Landroid/content/Context;)V");
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.widget.MediaController
        public final void show(int i) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;->show(I)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                super.show(i);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;->show(I)V");
            safedk_MediaRenderView$CustomMediaController_show_42fba21dc979c57f7348fe4f3b9de564(i);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;->show(I)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private CustomMediaController(Context p1, StartTimeStats p2) {
            super(p1);
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;-><init>(Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/mraid/MediaRenderView$CustomMediaController;-><init>(Landroid/content/Context;)V")) {
                super(p1);
            }
        }

        public void safedk_MediaRenderView$CustomMediaController_show_42fba21dc979c57f7348fe4f3b9de564(int p0) {
            super.show(p0);
            if (Build.VERSION.SDK_INT < 19) {
                try {
                    Field declaredField = MediaController.class.getDeclaredField("mAnchor");
                    declaredField.setAccessible(true);
                    View view = (View) declaredField.get(this);
                    Field declaredField2 = MediaController.class.getDeclaredField("mDecor");
                    declaredField2.setAccessible(true);
                    View view2 = (View) declaredField2.get(this);
                    Field declaredField3 = MediaController.class.getDeclaredField("mDecorLayoutParams");
                    declaredField3.setAccessible(true);
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) declaredField3.get(this);
                    Field declaredField4 = MediaController.class.getDeclaredField("mWindowManager");
                    declaredField4.setAccessible(true);
                    WindowManager windowManager = (WindowManager) declaredField4.get(this);
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    view2.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(view.getHeight(), Integer.MIN_VALUE));
                    view2.setPadding(0, 0, 0, 0);
                    layoutParams.verticalMargin = 0.0f;
                    layoutParams.horizontalMargin = 0.0f;
                    layoutParams.width = view.getWidth();
                    layoutParams.gravity = 8388659;
                    layoutParams.x = iArr[0];
                    layoutParams.y = (view.getHeight() + iArr[1]) - view2.getMeasuredHeight();
                    windowManager.updateViewLayout(view2, layoutParams);
                } catch (Exception e) {
                }
            }
        }
    }

    public void safedk_MediaRenderView_onActivityCreated_a94dee45dc3ba5367f778389e8727717(Activity p0, Bundle p1) {
    }

    public void safedk_MediaRenderView_onActivityStarted_7f7b83228440a20645b87ffe2c16c761(Activity p0) {
        if (this.o.get() != null && this.o.get().equals(p0)) {
            this.m = false;
            start();
        }
    }

    public void safedk_MediaRenderView_onActivityResumed_f93d723a6c5cdb7a8f6992b188868c50(Activity p0) {
    }

    public void safedk_MediaRenderView_onActivityPaused_d816621b29e817f8f70977ca952625af(Activity p0) {
    }

    public void safedk_MediaRenderView_onActivityStopped_973d36c631eb272a3947648e02ed806c(Activity p0) {
        Activity activity = this.o.get();
        if (activity != null && activity.equals(p0)) {
            this.m = true;
            if (getCurrentPosition() != 0) {
                this.k = getCurrentPosition();
            }
            pause();
        }
    }

    public void safedk_MediaRenderView_onActivitySaveInstanceState_a13ebfba1fa3ada903c17bea16f18700(Activity p0, Bundle p1) {
    }

    public void safedk_MediaRenderView_onActivityDestroyed_b19ca3665cc01511841491d67a258f83(Activity p0) {
        p0.getApplication().unregisterActivityLifecycleCallbacks(this);
    }
}
