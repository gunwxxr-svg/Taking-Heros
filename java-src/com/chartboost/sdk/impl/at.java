package com.chartboost.sdk.impl;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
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
public class at extends SurfaceView implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, SurfaceHolder.Callback, av.a {
    private final String a;
    private Uri b;
    private Map<String, String> c;
    private int d;
    private int e;
    private int f;
    private SurfaceHolder g;
    private MediaPlayer h;
    private int i;
    private int j;
    private int k;
    private int l;
    private MediaPlayer.OnCompletionListener m;
    private MediaPlayer.OnPreparedListener n;
    private int o;
    private MediaPlayer.OnErrorListener p;
    private int q;

    /* JADX WARN: Illegal instructions before constructor call */
    public at(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;-><init>(Landroid/content/Context;)V");
    }

    private void a(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(Z)V");
            safedk_at_a_683260719b9659b635711a927a05c543(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(Z)V");
        }
    }

    private void f() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->f()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->f()V");
            safedk_at_f_b1b5af4969657fa479c61bae7f3ef1d5();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->f()V");
        }
    }

    private void g() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->g()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->g()V");
            safedk_at_g_b655e05b933a06c1cc735878b801b87e();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->g()V");
        }
    }

    private boolean h() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->h()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->h()Z");
        boolean zSafedk_at_h_51b3354e00c1800fe8012bc4fccd7e7d = safedk_at_h_51b3354e00c1800fe8012bc4fccd7e7d();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->h()Z");
        return zSafedk_at_h_51b3354e00c1800fe8012bc4fccd7e7d;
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
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a()V");
            safedk_at_a_23c9ecddbb7c531739475e0ee3849499();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a()V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(I)V");
            safedk_at_a_7fba48e477141d2c924bd22657260dc3(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(I)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(int i, int i2) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(II)V");
            safedk_at_a_2574376620ba5ea78312a68d586b3b39(i, i2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(II)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(MediaPlayer.OnCompletionListener onCompletionListener) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnCompletionListener;)V");
            safedk_at_a_3f64d5fe1914dd94e6e252a36b78310c(onCompletionListener);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(MediaPlayer.OnErrorListener onErrorListener) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnErrorListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnErrorListener;)V");
            safedk_at_a_55ee86a5040ddcf414456a7fd25041e8(onErrorListener);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnErrorListener;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(MediaPlayer.OnPreparedListener onPreparedListener) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnPreparedListener;)V");
            safedk_at_a_7fab02e5507455f619225ac3f23cd30c(onPreparedListener);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void a(Uri uri) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(Landroid/net/Uri;)V");
            safedk_at_a_f333340840ccac4cacd126f686bad8f5(uri);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(Landroid/net/Uri;)V");
        }
    }

    public void a(Uri uri, Map<String, String> map) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->a(Landroid/net/Uri;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->a(Landroid/net/Uri;Ljava/util/Map;)V");
            safedk_at_a_60725e2c446f1fc7b0ea94af70be1a7d(uri, map);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->a(Landroid/net/Uri;Ljava/util/Map;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public void b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->b()V");
            safedk_at_b_392ffb0dcb7b4d216c9d130464f6d20f();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->b()V");
        }
    }

    @Override // com.chartboost.sdk.impl.av.a
    public int c() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->c()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->c()I");
        int iSafedk_at_c_887661fd88a0e0bb998f93e75cf998c6 = safedk_at_c_887661fd88a0e0bb998f93e75cf998c6();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->c()I");
        return iSafedk_at_c_887661fd88a0e0bb998f93e75cf998c6;
    }

    @Override // com.chartboost.sdk.impl.av.a
    public int d() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->d()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->d()I");
        int iSafedk_at_d_d07c7e340a390b60e41849adb841e565 = safedk_at_d_d07c7e340a390b60e41849adb841e565();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->d()I");
        return iSafedk_at_d_d07c7e340a390b60e41849adb841e565;
    }

    @Override // com.chartboost.sdk.impl.av.a
    public boolean e() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->e()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->e()Z");
        boolean zSafedk_at_e_b68e276664953b6f9166346b062208de = safedk_at_e_b68e276664953b6f9166346b062208de();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->e()Z");
        return zSafedk_at_e_b68e276664953b6f9166346b062208de;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mp, int percent) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
            safedk_at_onBufferingUpdate_0424ff9cdd397ebf9521b40fd4563560(mp, percent);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->onBufferingUpdate(Landroid/media/MediaPlayer;I)V");
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_at_onCompletion_484a4e7b9ad6e4973f977d679217aa8c(mp);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int framework_err, int impl_err) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_at_onError_408c9ef2676d22a40b470a021dcc4d2b = safedk_at_onError_408c9ef2676d22a40b470a021dcc4d2b(mp, framework_err, impl_err);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_at_onError_408c9ef2676d22a40b470a021dcc4d2b;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->onMeasure(II)V");
            safedk_at_onMeasure_b6af7ecc1107a2eda08394aba3095c4b(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->onMeasure(II)V");
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_at_onPrepared_1d1035a8a4b688006700b620db8cf871(mp);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mp, int width, int height) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
            safedk_at_onVideoSizeChanged_108d2fd072a4215ac8f5dc9e3e3633d8(mp, width, height);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->onVideoSizeChanged(Landroid/media/MediaPlayer;II)V");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int w, int h) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->surfaceChanged(Landroid/view/SurfaceHolder;III)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->surfaceChanged(Landroid/view/SurfaceHolder;III)V");
            safedk_at_surfaceChanged_16303b54109ed44f0902265bc1f3dfd3(holder, format, w, h);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->surfaceChanged(Landroid/view/SurfaceHolder;III)V");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->surfaceCreated(Landroid/view/SurfaceHolder;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->surfaceCreated(Landroid/view/SurfaceHolder;)V");
            safedk_at_surfaceCreated_654b51dcf781e6ba447030ee0fcf29ea(holder);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->surfaceCreated(Landroid/view/SurfaceHolder;)V");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;->surfaceDestroyed(Landroid/view/SurfaceHolder;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/at;->surfaceDestroyed(Landroid/view/SurfaceHolder;)V");
            safedk_at_surfaceDestroyed_bbee5eb6565192e694455de8ff862815(holder);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/at;->surfaceDestroyed(Landroid/view/SurfaceHolder;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private at(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/at;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/at;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = "VideoSurfaceView";
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = null;
        f();
    }

    protected void safedk_at_onMeasure_b6af7ecc1107a2eda08394aba3095c4b(int p0, int p1) {
        int iMin;
        int defaultSize = getDefaultSize(0, p0);
        int defaultSize2 = getDefaultSize(0, p1);
        if (this.i <= 0 || this.j <= 0) {
            iMin = defaultSize2;
        } else {
            iMin = Math.min(defaultSize2, Math.round((this.j / this.i) * defaultSize));
            defaultSize = Math.min(defaultSize, Math.round(defaultSize2 * (this.i / this.j)));
        }
        setMeasuredDimension(defaultSize, iMin);
    }

    private void safedk_at_f_b1b5af4969657fa479c61bae7f3ef1d5() {
        this.i = 0;
        this.j = 0;
        getHolder().addCallback(this);
        getHolder().setType(3);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.e = 0;
        this.f = 0;
    }

    public void safedk_at_a_f333340840ccac4cacd126f686bad8f5(Uri p0) {
        a(p0, (Map<String, String>) null);
    }

    public void safedk_at_a_60725e2c446f1fc7b0ea94af70be1a7d(Uri p0, Map<String, String> map) {
        this.b = p0;
        this.c = map;
        this.q = 0;
        g();
        requestLayout();
        invalidate();
    }

    private void safedk_at_g_b655e05b933a06c1cc735878b801b87e() {
        if (this.b != null && this.g != null) {
            Intent intent = new Intent("com.android.music.musicservicecommand");
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, TJAdUnitConstants.String.COMMAND, "pause");
            safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(getContext(), intent);
            a(false);
            try {
                this.h = new MediaPlayer();
                this.h.setOnPreparedListener(this);
                this.h.setOnVideoSizeChangedListener(this);
                this.d = -1;
                this.h.setOnCompletionListener(this);
                this.h.setOnErrorListener(this);
                this.h.setOnBufferingUpdateListener(this);
                this.o = 0;
                this.h.setDisplay(this.g);
                this.h.setAudioStreamType(3);
                this.h.setScreenOnWhilePlaying(true);
                FileInputStream fileInputStreamFileInputStreamCtor = ChartboostFilesBridge.fileInputStreamCtor(new File(this.b.toString()));
                this.h.setDataSource(fileInputStreamFileInputStreamCtor.getFD());
                fileInputStreamFileInputStreamCtor.close();
                this.h.prepareAsync();
                this.e = 1;
            } catch (IOException e) {
                CBLogging.c("VideoSurfaceView", "Unable to open content: " + this.b, e);
                this.e = -1;
                this.f = -1;
                onError(this.h, 1, 0);
            } catch (IllegalArgumentException e2) {
                CBLogging.c("VideoSurfaceView", "Unable to open content: " + this.b, e2);
                this.e = -1;
                this.f = -1;
                onError(this.h, 1, 0);
            }
        }
    }

    public void safedk_at_onVideoSizeChanged_108d2fd072a4215ac8f5dc9e3e3633d8(MediaPlayer p0, int p1, int p2) {
        this.i = p0.getVideoWidth();
        this.j = p0.getVideoHeight();
        if (this.i != 0 && this.j != 0) {
            getHolder().setFixedSize(this.i, this.j);
        }
    }

    public void safedk_at_onPrepared_1d1035a8a4b688006700b620db8cf871(MediaPlayer p0) {
        this.e = 2;
        this.i = p0.getVideoWidth();
        this.j = p0.getVideoHeight();
        if (this.n != null) {
            this.n.onPrepared(this.h);
        }
        int i = this.q;
        if (i != 0) {
            a(i);
        }
        if (this.i != 0 && this.j != 0) {
            getHolder().setFixedSize(this.i, this.j);
            if (this.k == this.i && this.l == this.j && this.f == 3) {
                a();
                return;
            }
            return;
        }
        if (this.f == 3) {
            a();
        }
    }

    public void safedk_at_onCompletion_484a4e7b9ad6e4973f977d679217aa8c(MediaPlayer p0) {
        this.f = 5;
        if (this.e != 5) {
            this.e = 5;
            if (this.m != null) {
                this.m.onCompletion(this.h);
            }
        }
    }

    public boolean safedk_at_onError_408c9ef2676d22a40b470a021dcc4d2b(MediaPlayer p0, int p1, int p2) {
        CBLogging.a("VideoSurfaceView", "Error: " + p1 + "," + p2);
        this.e = -1;
        this.f = -1;
        if (this.p == null || this.p.onError(this.h, p1, p2)) {
        }
        return true;
    }

    public void safedk_at_onBufferingUpdate_0424ff9cdd397ebf9521b40fd4563560(MediaPlayer p0, int p1) {
        this.o = p1;
    }

    public void safedk_at_a_7fab02e5507455f619225ac3f23cd30c(MediaPlayer.OnPreparedListener p0) {
        this.n = p0;
    }

    public void safedk_at_a_3f64d5fe1914dd94e6e252a36b78310c(MediaPlayer.OnCompletionListener p0) {
        this.m = p0;
    }

    public void safedk_at_a_55ee86a5040ddcf414456a7fd25041e8(MediaPlayer.OnErrorListener p0) {
        this.p = p0;
    }

    public void safedk_at_surfaceChanged_16303b54109ed44f0902265bc1f3dfd3(SurfaceHolder p0, int p1, int p2, int p3) {
        this.k = p2;
        this.l = p3;
        boolean z = this.f == 3;
        boolean z2 = this.i == p2 && this.j == p3;
        if (this.h != null && z && z2) {
            if (this.q != 0) {
                a(this.q);
            }
            a();
        }
    }

    public void safedk_at_surfaceCreated_654b51dcf781e6ba447030ee0fcf29ea(SurfaceHolder p0) {
        this.g = p0;
        g();
    }

    public void safedk_at_surfaceDestroyed_bbee5eb6565192e694455de8ff862815(SurfaceHolder p0) {
        this.g = null;
        a(true);
    }

    private void safedk_at_a_683260719b9659b635711a927a05c543(boolean p0) {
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

    public void safedk_at_a_23c9ecddbb7c531739475e0ee3849499() {
        if (h()) {
            this.h.start();
            this.e = 3;
        }
        this.f = 3;
    }

    public void safedk_at_b_392ffb0dcb7b4d216c9d130464f6d20f() {
        if (h() && this.h.isPlaying()) {
            this.h.pause();
            this.e = 4;
        }
        this.f = 4;
    }

    public int safedk_at_c_887661fd88a0e0bb998f93e75cf998c6() {
        if (h()) {
            if (this.d > 0) {
                return this.d;
            }
            this.d = this.h.getDuration();
            return this.d;
        }
        this.d = -1;
        return this.d;
    }

    public int safedk_at_d_d07c7e340a390b60e41849adb841e565() {
        if (h()) {
            return this.h.getCurrentPosition();
        }
        return 0;
    }

    public void safedk_at_a_7fba48e477141d2c924bd22657260dc3(int p0) {
        if (h()) {
            this.h.seekTo(p0);
            this.q = 0;
        } else {
            this.q = p0;
        }
    }

    public boolean safedk_at_e_b68e276664953b6f9166346b062208de() {
        return h() && this.h.isPlaying();
    }

    private boolean safedk_at_h_51b3354e00c1800fe8012bc4fccd7e7d() {
        return (this.h == null || this.e == -1 || this.e == 0 || this.e == 1) ? false : true;
    }

    public void safedk_at_a_2574376620ba5ea78312a68d586b3b39(int p0, int p1) {
    }
}
