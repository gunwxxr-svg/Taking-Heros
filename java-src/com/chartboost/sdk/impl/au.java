package com.chartboost.sdk.impl;

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import com.chartboost.sdk.Libraries.CBLogging;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class au extends TextureView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener, av.a {
    private final String a;
    private Uri b;
    private Map<String, String> c;
    private int d;
    private int e;
    private int f;
    private Surface g;
    private MediaPlayer h;
    private int i;
    private int j;
    private MediaPlayer.OnCompletionListener k;
    private MediaPlayer.OnPreparedListener l;
    private int m;
    private MediaPlayer.OnErrorListener n;
    private int o;

    /* JADX WARN: Illegal instructions before constructor call */
    public au(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;-><init>(Landroid/content/Context;)V");
    }

    private void a(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(Z)V");
            safedk_au_a_06414ff62fe8760f583e901d0670f5d4(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(Z)V");
        }
    }

    private void f() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->f()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->f()V");
            safedk_au_f_66f7418fadec351114f0a6937bfb6446();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->f()V");
        }
    }

    private void g() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->g()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->g()V");
            safedk_au_g_fb122eeaaeac2144f9aec189d9561b99();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->g()V");
        }
    }

    private void h() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->h()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->h()V");
            safedk_au_h_40b431056a8c78fa3cf87c2b29c2f68f();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->h()V");
        }
    }

    private boolean i() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->i()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->i()Z");
        boolean zSafedk_au_i_d84bdfec8404adceef00a5156bd49824 = safedk_au_i_d84bdfec8404adceef00a5156bd49824();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->i()Z");
        return zSafedk_au_i_d84bdfec8404adceef00a5156bd49824;
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a()V");
            safedk_au_a_e0d973ae9eaf12420ecb0a5bba867c42();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a()V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(I)V");
            safedk_au_a_f02c50674ac8a7805b4744c3e4b4b025(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(I)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(int i, int i2) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(II)V");
            safedk_au_a_5c118113d4a744bd063f45f3da52aafc(i, i2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(II)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(MediaPlayer.OnCompletionListener onCompletionListener) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnCompletionListener;)V");
            safedk_au_a_d087c6727077ebbbfbd49903d8c13753(onCompletionListener);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(MediaPlayer.OnErrorListener onErrorListener) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnErrorListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnErrorListener;)V");
            safedk_au_a_27d4ee94e042e7487eb5539c13e254c1(onErrorListener);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnErrorListener;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(MediaPlayer.OnPreparedListener onPreparedListener) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnPreparedListener;)V");
            safedk_au_a_705cba53cb244163003efe894bca344a(onPreparedListener);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(Uri uri) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(Landroid/net/Uri;)V");
            safedk_au_a_3858ae82deb1509c6bec899e43d514ef(uri);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(Landroid/net/Uri;)V");
        }
    }

    public void a(Uri uri, Map<String, String> map) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->a(Landroid/net/Uri;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->a(Landroid/net/Uri;Ljava/util/Map;)V");
            safedk_au_a_5d876114d8633758e74ae392ce5699b0(uri, map);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->a(Landroid/net/Uri;Ljava/util/Map;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->b()V");
            safedk_au_b_ae7ef2f8bc6f823faed71dc7ad0890ba();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->b()V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public int c() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->c()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->c()I");
        int iSafedk_au_c_b011480e091d3c2c2563d39bb228e993 = safedk_au_c_b011480e091d3c2c2563d39bb228e993();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->c()I");
        return iSafedk_au_c_b011480e091d3c2c2563d39bb228e993;
    }

    @Override // com.chartboost.sdk.impl.av.a
    public int d() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->d()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->d()I");
        int iSafedk_au_d_3555768d24c99d40e48e50a361d2f249 = safedk_au_d_3555768d24c99d40e48e50a361d2f249();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->d()I");
        return iSafedk_au_d_3555768d24c99d40e48e50a361d2f249;
    }

    @Override // com.chartboost.sdk.impl.av.a
    public boolean e() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->e()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->e()Z");
        boolean zSafedk_au_e_4c6bc054e6bae4328b0c597c969f3620 = safedk_au_e_4c6bc054e6bae4328b0c597c969f3620();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->e()Z");
        return zSafedk_au_e_4c6bc054e6bae4328b0c597c969f3620;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mp, int percent) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
            safedk_au_onBufferingUpdate_bf6114f5890ec65b857d58cb93a4d559(mp, percent);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_au_onCompletion_5aac59b90b060de50d11d0df7a657e50(mp);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int framework_err, int impl_err) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_au_onError_db3df037a58565c00667208e0717c0d2 = safedk_au_onError_db3df037a58565c00667208e0717c0d2(mp, framework_err, impl_err);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_au_onError_db3df037a58565c00667208e0717c0d2;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_au_onPrepared_09183844579f23080d551c7661643b73(mp);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int w, int h) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
            safedk_au_onSurfaceTextureAvailable_574da110df89a7453f1463a83c2f2478(surface, w, h);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        boolean zSafedk_au_onSurfaceTextureDestroyed_6b8937e208d00707b0bac954221de0d2 = safedk_au_onSurfaceTextureDestroyed_6b8937e208d00707b0bac954221de0d2(surface);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        return zSafedk_au_onSurfaceTextureDestroyed_6b8937e208d00707b0bac954221de0d2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int w, int h) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
            safedk_au_onSurfaceTextureSizeChanged_b4724a24b6a1918a812f853a0e91360a(surface, w, h);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
            safedk_au_onSurfaceTextureUpdated_93841062618a1a0f02f3e50b34757de2(surface);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mp, int width, int height) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/au;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
            safedk_au_onVideoSizeChanged_3ab71c489c703de2210dac8e5f46ac08(mp, width, height);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/au;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private au(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/au;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/au;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = "VideoTextureView";
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = null;
        f();
    }

    private void safedk_au_f_66f7418fadec351114f0a6937bfb6446() {
        this.i = 0;
        this.j = 0;
        setSurfaceTextureListener(this);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.e = 0;
        this.f = 0;
    }

    public void safedk_au_a_3858ae82deb1509c6bec899e43d514ef(Uri p0) {
        a(p0, (Map<String, String>) null);
    }

    public void safedk_au_a_5c118113d4a744bd063f45f3da52aafc(int p0, int p1) {
        if (this.i != 0 && this.j != 0 && p0 != 0 && p1 != 0) {
            float fMin = Math.min(p0 / this.i, p1 / this.j);
            float f = this.i * fMin;
            float f2 = fMin * this.j;
            Matrix matrix = new Matrix();
            matrix.setScale(f / p0, f2 / p1, p0 / 2.0f, p1 / 2.0f);
            setTransform(matrix);
        }
    }

    public void safedk_au_a_5d876114d8633758e74ae392ce5699b0(Uri p0, Map<String, String> map) {
        this.b = p0;
        this.c = map;
        this.o = 0;
        g();
        requestLayout();
        invalidate();
    }

    private void safedk_au_g_fb122eeaaeac2144f9aec189d9561b99() {
        if (this.b != null && this.g != null) {
            Intent intent = new Intent("com.android.music.musicservicecommand");
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, TJAdUnitConstants.String.COMMAND, "pause");
            safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(getContext(), intent);
            a(false);
            h();
            try {
                this.h = new MediaPlayer();
                this.h.setOnPreparedListener(this);
                this.h.setOnVideoSizeChangedListener(this);
                this.d = -1;
                this.h.setOnCompletionListener(this);
                this.h.setOnErrorListener(this);
                this.h.setOnBufferingUpdateListener(this);
                this.m = 0;
                FileInputStream fileInputStreamFileInputStreamCtor = ChartboostFilesBridge.fileInputStreamCtor(new File(this.b.toString()));
                this.h.setDataSource(fileInputStreamFileInputStreamCtor.getFD());
                fileInputStreamFileInputStreamCtor.close();
                this.h.setSurface(this.g);
                this.h.setAudioStreamType(3);
                this.h.setScreenOnWhilePlaying(true);
                this.h.prepareAsync();
                this.e = 1;
            } catch (IOException e) {
                CBLogging.c("VideoTextureView", "Unable to open content: " + this.b, e);
                this.e = -1;
                this.f = -1;
                onError(this.h, 1, 0);
            } catch (IllegalArgumentException e2) {
                CBLogging.c("VideoTextureView", "Unable to open content: " + this.b, e2);
                this.e = -1;
                this.f = -1;
                onError(this.h, 1, 0);
            }
        }
    }

    private void safedk_au_h_40b431056a8c78fa3cf87c2b29c2f68f() {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.b.toString());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(19);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
            this.j = Integer.parseInt(strExtractMetadata);
            this.i = Integer.parseInt(strExtractMetadata2);
        } catch (Exception e) {
            CBLogging.c("play video", "read size error", e);
        }
    }

    public void safedk_au_onVideoSizeChanged_3ab71c489c703de2210dac8e5f46ac08(MediaPlayer p0, int p1, int p2) {
        this.i = p0.getVideoWidth();
        this.j = p0.getVideoHeight();
        if (this.i != 0 && this.j != 0) {
            a(getWidth(), getHeight());
        }
    }

    public void safedk_au_onPrepared_09183844579f23080d551c7661643b73(MediaPlayer p0) {
        this.e = 2;
        this.i = p0.getVideoWidth();
        this.j = p0.getVideoHeight();
        if (this.l != null) {
            this.l.onPrepared(this.h);
        }
        int i = this.o;
        if (i != 0) {
            a(i);
        }
        if (this.f == 3) {
            a();
        }
    }

    public void safedk_au_onCompletion_5aac59b90b060de50d11d0df7a657e50(MediaPlayer p0) {
        this.f = 5;
        if (this.e != 5) {
            this.e = 5;
            if (this.k != null) {
                this.k.onCompletion(this.h);
            }
        }
    }

    public boolean safedk_au_onError_db3df037a58565c00667208e0717c0d2(MediaPlayer p0, int p1, int p2) {
        CBLogging.a("VideoTextureView", "Error: " + p1 + "," + p2);
        if (p1 == 100) {
            g();
        } else {
            this.e = -1;
            this.f = -1;
            if (this.n == null || this.n.onError(this.h, p1, p2)) {
            }
        }
        return true;
    }

    public void safedk_au_onBufferingUpdate_bf6114f5890ec65b857d58cb93a4d559(MediaPlayer p0, int p1) {
        this.m = p1;
    }

    public void safedk_au_a_705cba53cb244163003efe894bca344a(MediaPlayer.OnPreparedListener p0) {
        this.l = p0;
    }

    public void safedk_au_a_d087c6727077ebbbfbd49903d8c13753(MediaPlayer.OnCompletionListener p0) {
        this.k = p0;
    }

    public void safedk_au_a_27d4ee94e042e7487eb5539c13e254c1(MediaPlayer.OnErrorListener p0) {
        this.n = p0;
    }

    private void safedk_au_a_06414ff62fe8760f583e901d0670f5d4(boolean p0) {
        if (this.h != null) {
            this.h.reset();
            this.h.release();
            this.h = null;
            this.e = 0;
            if (p0) {
                this.f = 0;
            }
        }
    }

    public void safedk_au_a_e0d973ae9eaf12420ecb0a5bba867c42() {
        if (i()) {
            this.h.start();
            this.e = 3;
        }
        this.f = 3;
    }

    public void safedk_au_b_ae7ef2f8bc6f823faed71dc7ad0890ba() {
        if (i() && this.h.isPlaying()) {
            this.h.pause();
            this.e = 4;
        }
        this.f = 4;
    }

    public int safedk_au_c_b011480e091d3c2c2563d39bb228e993() {
        if (i()) {
            if (this.d > 0) {
                return this.d;
            }
            this.d = this.h.getDuration();
            return this.d;
        }
        this.d = -1;
        return this.d;
    }

    public int safedk_au_d_3555768d24c99d40e48e50a361d2f249() {
        if (i()) {
            return this.h.getCurrentPosition();
        }
        return 0;
    }

    public void safedk_au_a_f02c50674ac8a7805b4744c3e4b4b025(int p0) {
        if (i()) {
            this.h.seekTo(p0);
            this.o = 0;
        } else {
            this.o = p0;
        }
    }

    public boolean safedk_au_e_4c6bc054e6bae4328b0c597c969f3620() {
        return i() && this.h.isPlaying();
    }

    private boolean safedk_au_i_d84bdfec8404adceef00a5156bd49824() {
        return (this.h == null || this.e == -1 || this.e == 0 || this.e == 1) ? false : true;
    }

    public void safedk_au_onSurfaceTextureAvailable_574da110df89a7453f1463a83c2f2478(SurfaceTexture p0, int p1, int p2) {
        this.g = new Surface(p0);
        g();
    }

    public boolean safedk_au_onSurfaceTextureDestroyed_6b8937e208d00707b0bac954221de0d2(SurfaceTexture p0) {
        this.g = null;
        a(true);
        return true;
    }

    public void safedk_au_onSurfaceTextureSizeChanged_b4724a24b6a1918a812f853a0e91360a(SurfaceTexture p0, int p1, int p2) {
        boolean z = this.f == 3;
        if (this.h != null && z) {
            if (this.o != 0) {
                a(this.o);
            }
            a();
        }
    }

    public void safedk_au_onSurfaceTextureUpdated_93841062618a1a0f02f3e50b34757de2(SurfaceTexture p0) {
    }
}
