package com.inmobi.ads;

import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.support.annotation.Nullable;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(15)
public class NativeVideoView extends TextureView implements MediaController.MediaPlayerControl {
    private static final String m = null;
    private MediaPlayer.OnInfoListener A;
    private MediaPlayer.OnBufferingUpdateListener B;
    private MediaPlayer.OnErrorListener C;
    Uri a;
    Map<String, String> b;
    ar c;
    int d;
    int e;
    int f;
    d g;

    @Nullable
    Handler h;
    boolean i;
    MediaPlayer.OnVideoSizeChangedListener j;
    MediaPlayer.OnPreparedListener k;
    final TextureView.SurfaceTextureListener l;
    private Surface n;
    private int o;
    private int p;
    private c q;
    private b r;
    private a s;
    private boolean t;
    private NativeVideoController u;
    private int v;
    private boolean w;
    private boolean x;
    private boolean y;
    private MediaPlayer.OnCompletionListener z;

    interface a {
        void a(int i);
    }

    interface b {
        void a(int i);
    }

    interface c {
        void a(int i);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;-><clinit>()V");
            safedk_NativeVideoView_clinit_b407b86b740d12430354fa551b318ee2();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeVideoView(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ int a(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;)I");
        int iSafedk_NativeVideoView_a_2486ce5ae13dbcfb241679820ace242b = safedk_NativeVideoView_a_2486ce5ae13dbcfb241679820ace242b(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;)I");
        return iSafedk_NativeVideoView_a_2486ce5ae13dbcfb241679820ace242b;
    }

    static /* synthetic */ int a(NativeVideoView nativeVideoView, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;I)I");
        int iSafedk_NativeVideoView_a_7d97465eaedbfeceed30671cf7e87013 = safedk_NativeVideoView_a_7d97465eaedbfeceed30671cf7e87013(nativeVideoView, i);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;I)I");
        return iSafedk_NativeVideoView_a_7d97465eaedbfeceed30671cf7e87013;
    }

    static /* synthetic */ Surface a(NativeVideoView nativeVideoView, Surface surface) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;Landroid/view/Surface;)Landroid/view/Surface;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Surface) DexBridge.generateEmptyObject("Landroid/view/Surface;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;Landroid/view/Surface;)Landroid/view/Surface;");
        Surface surfaceSafedk_NativeVideoView_a_8751e93f2b3c0e1b33b8ca00de2283d4 = safedk_NativeVideoView_a_8751e93f2b3c0e1b33b8ca00de2283d4(nativeVideoView, surface);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;Landroid/view/Surface;)Landroid/view/Surface;");
        return surfaceSafedk_NativeVideoView_a_8751e93f2b3c0e1b33b8ca00de2283d4;
    }

    static /* synthetic */ boolean a(NativeVideoView nativeVideoView, boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;Z)Z");
        boolean zSafedk_NativeVideoView_a_9335d06ba7c199e4ad2fcae78d2b09f9 = safedk_NativeVideoView_a_9335d06ba7c199e4ad2fcae78d2b09f9(nativeVideoView, z);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a(Lcom/inmobi/ads/NativeVideoView;Z)Z");
        return zSafedk_NativeVideoView_a_9335d06ba7c199e4ad2fcae78d2b09f9;
    }

    static /* synthetic */ int b(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;)I");
        int iSafedk_NativeVideoView_b_052621289f4aa584ed58d2d2db4bc4b2 = safedk_NativeVideoView_b_052621289f4aa584ed58d2d2db4bc4b2(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;)I");
        return iSafedk_NativeVideoView_b_052621289f4aa584ed58d2d2db4bc4b2;
    }

    static /* synthetic */ int b(NativeVideoView nativeVideoView, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;I)I");
        int iSafedk_NativeVideoView_b_1c09ca1e1416b53f977287a097a38bca = safedk_NativeVideoView_b_1c09ca1e1416b53f977287a097a38bca(nativeVideoView, i);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;I)I");
        return iSafedk_NativeVideoView_b_1c09ca1e1416b53f977287a097a38bca;
    }

    static /* synthetic */ boolean b(NativeVideoView nativeVideoView, boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;Z)Z");
        boolean zSafedk_NativeVideoView_b_1d69550d87fc10b00b54b4f740e78d94 = safedk_NativeVideoView_b_1d69550d87fc10b00b54b4f740e78d94(nativeVideoView, z);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->b(Lcom/inmobi/ads/NativeVideoView;Z)Z");
        return zSafedk_NativeVideoView_b_1d69550d87fc10b00b54b4f740e78d94;
    }

    static /* synthetic */ int c(NativeVideoView nativeVideoView, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->c(Lcom/inmobi/ads/NativeVideoView;I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->c(Lcom/inmobi/ads/NativeVideoView;I)I");
        int iSafedk_NativeVideoView_c_3d40c883885acb106da423326c2e4a3b = safedk_NativeVideoView_c_3d40c883885acb106da423326c2e4a3b(nativeVideoView, i);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->c(Lcom/inmobi/ads/NativeVideoView;I)I");
        return iSafedk_NativeVideoView_c_3d40c883885acb106da423326c2e4a3b;
    }

    static /* synthetic */ ar c(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->c(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/ar;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (ar) DexBridge.generateEmptyObject("Lcom/inmobi/ads/ar;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->c(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/ar;");
        ar arVarSafedk_NativeVideoView_c_fa757a5894c215635d71a3d2e05c6e89 = safedk_NativeVideoView_c_fa757a5894c215635d71a3d2e05c6e89(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->c(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/ar;");
        return arVarSafedk_NativeVideoView_c_fa757a5894c215635d71a3d2e05c6e89;
    }

    static /* synthetic */ boolean d(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->d(Lcom/inmobi/ads/NativeVideoView;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->d(Lcom/inmobi/ads/NativeVideoView;)Z");
        boolean zSafedk_NativeVideoView_d_f1d6a0bfd162548a88a39f81fb884126 = safedk_NativeVideoView_d_f1d6a0bfd162548a88a39f81fb884126(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->d(Lcom/inmobi/ads/NativeVideoView;)Z");
        return zSafedk_NativeVideoView_d_f1d6a0bfd162548a88a39f81fb884126;
    }

    static /* synthetic */ NativeVideoController e(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->e(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/NativeVideoController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (NativeVideoController) DexBridge.generateEmptyObject("Lcom/inmobi/ads/NativeVideoController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->e(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/NativeVideoController;");
        NativeVideoController nativeVideoControllerSafedk_NativeVideoView_e_ae6097eedfc344cbfd29a00625daff1a = safedk_NativeVideoView_e_ae6097eedfc344cbfd29a00625daff1a(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->e(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/NativeVideoController;");
        return nativeVideoControllerSafedk_NativeVideoView_e_ae6097eedfc344cbfd29a00625daff1a;
    }

    static /* synthetic */ String f() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->f()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->f()Ljava/lang/String;");
        String strSafedk_NativeVideoView_f_5b6e57a9bd49da7035d921d52dbafa33 = safedk_NativeVideoView_f_5b6e57a9bd49da7035d921d52dbafa33();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->f()Ljava/lang/String;");
        return strSafedk_NativeVideoView_f_5b6e57a9bd49da7035d921d52dbafa33;
    }

    static /* synthetic */ void f(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->f(Lcom/inmobi/ads/NativeVideoView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->f(Lcom/inmobi/ads/NativeVideoView;)V");
            safedk_NativeVideoView_f_db3a271e8d224051c858298e3c0a42df(nativeVideoView);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->f(Lcom/inmobi/ads/NativeVideoView;)V");
        }
    }

    static /* synthetic */ a g(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->g(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/NativeVideoView$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->g(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/NativeVideoView$a;");
        a aVarSafedk_NativeVideoView_g_cc94f65a11090b25957cec1915f08b66 = safedk_NativeVideoView_g_cc94f65a11090b25957cec1915f08b66(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->g(Lcom/inmobi/ads/NativeVideoView;)Lcom/inmobi/ads/NativeVideoView$a;");
        return aVarSafedk_NativeVideoView_g_cc94f65a11090b25957cec1915f08b66;
    }

    private void g() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->g()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->g()V");
            safedk_NativeVideoView_g_c6c5b8411cc34b35f134466f52594b0d();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->g()V");
        }
    }

    private void h() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->h()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->h()V");
            safedk_NativeVideoView_h_ab7a5fe486c2c6c5ed4df06a5a7a1c1d();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->h()V");
        }
    }

    static /* synthetic */ void h(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->h(Lcom/inmobi/ads/NativeVideoView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->h(Lcom/inmobi/ads/NativeVideoView;)V");
            safedk_NativeVideoView_h_19a5b9d6ec568c815fd3b333bc889ed9(nativeVideoView);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->h(Lcom/inmobi/ads/NativeVideoView;)V");
        }
    }

    static /* synthetic */ void i(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->i(Lcom/inmobi/ads/NativeVideoView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->i(Lcom/inmobi/ads/NativeVideoView;)V");
            safedk_NativeVideoView_i_f8801e3df8bd5931c21a1fc5b6f6a569(nativeVideoView);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->i(Lcom/inmobi/ads/NativeVideoView;)V");
        }
    }

    static /* synthetic */ Surface j(NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->j(Lcom/inmobi/ads/NativeVideoView;)Landroid/view/Surface;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Surface) DexBridge.generateEmptyObject("Landroid/view/Surface;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->j(Lcom/inmobi/ads/NativeVideoView;)Landroid/view/Surface;");
        Surface surfaceSafedk_NativeVideoView_j_ec57124a482bc5e5bf41f69d4531b680 = safedk_NativeVideoView_j_ec57124a482bc5e5bf41f69d4531b680(nativeVideoView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->j(Lcom/inmobi/ads/NativeVideoView;)Landroid/view/Surface;");
        return surfaceSafedk_NativeVideoView_j_ec57124a482bc5e5bf41f69d4531b680;
    }

    public final void a() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a()V");
            safedk_NativeVideoView_a_f6d24c1d12799efb893333f93b710b07();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a()V");
        }
    }

    final void a(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a(I)V");
            safedk_NativeVideoView_a_f92c6984fe0752e904f31761851336a4(i);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a(I)V");
        }
    }

    final void a(int i, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->a(II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->a(II)V");
            safedk_NativeVideoView_a_62d398c59a868c315b86837a9704a7da(i, i2);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->a(II)V");
        }
    }

    final boolean b() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->b()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->b()Z");
        boolean zSafedk_NativeVideoView_b_ea518c8aaeebd2b731b34fc48963da9c = safedk_NativeVideoView_b_ea518c8aaeebd2b731b34fc48963da9c();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->b()Z");
        return zSafedk_NativeVideoView_b_ea518c8aaeebd2b731b34fc48963da9c;
    }

    final void c() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->c()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->c()V");
            safedk_NativeVideoView_c_3d176dd9149fa2b3bf8a7a3183846972();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->c()V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->canPause()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->canPause()Z");
        boolean zSafedk_NativeVideoView_canPause_ab337a99230dd0427c43c0381cac4ae4 = safedk_NativeVideoView_canPause_ab337a99230dd0427c43c0381cac4ae4();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->canPause()Z");
        return zSafedk_NativeVideoView_canPause_ab337a99230dd0427c43c0381cac4ae4;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->canSeekBackward()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->canSeekBackward()Z");
        boolean zSafedk_NativeVideoView_canSeekBackward_93697282476e1527928b6164f2b0e6be = safedk_NativeVideoView_canSeekBackward_93697282476e1527928b6164f2b0e6be();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->canSeekBackward()Z");
        return zSafedk_NativeVideoView_canSeekBackward_93697282476e1527928b6164f2b0e6be;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->canSeekForward()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->canSeekForward()Z");
        boolean zSafedk_NativeVideoView_canSeekForward_7f30c64cd68db6b34ce203bc6862e078 = safedk_NativeVideoView_canSeekForward_7f30c64cd68db6b34ce203bc6862e078();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->canSeekForward()Z");
        return zSafedk_NativeVideoView_canSeekForward_7f30c64cd68db6b34ce203bc6862e078;
    }

    public final void d() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->d()V");
            safedk_NativeVideoView_d_92e2ffe09cf94821f52a3d70f452f629();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->d()V");
        }
    }

    public final void e() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->e()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->e()V");
            safedk_NativeVideoView_e_715f5f46b98c88e5a71e035f55a8e764();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->e()V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getAudioSessionId()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getAudioSessionId()I");
        int iSafedk_NativeVideoView_getAudioSessionId_46735fee426f47704007d5e320358968 = safedk_NativeVideoView_getAudioSessionId_46735fee426f47704007d5e320358968();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getAudioSessionId()I");
        return iSafedk_NativeVideoView_getAudioSessionId_46735fee426f47704007d5e320358968;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getBufferPercentage()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getBufferPercentage()I");
        int iSafedk_NativeVideoView_getBufferPercentage_41c8eb622974abbdded3e57aaa9b994c = safedk_NativeVideoView_getBufferPercentage_41c8eb622974abbdded3e57aaa9b994c();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getBufferPercentage()I");
        return iSafedk_NativeVideoView_getBufferPercentage_41c8eb622974abbdded3e57aaa9b994c;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getCurrentPosition()I");
        int iSafedk_NativeVideoView_getCurrentPosition_ad743d5d741c81ea81354ed1d789254d = safedk_NativeVideoView_getCurrentPosition_ad743d5d741c81ea81354ed1d789254d();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getCurrentPosition()I");
        return iSafedk_NativeVideoView_getCurrentPosition_ad743d5d741c81ea81354ed1d789254d;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getDuration()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getDuration()I");
        int iSafedk_NativeVideoView_getDuration_71d87606ae6c3f18fa09e5ca7a45977a = safedk_NativeVideoView_getDuration_71d87606ae6c3f18fa09e5ca7a45977a();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getDuration()I");
        return iSafedk_NativeVideoView_getDuration_71d87606ae6c3f18fa09e5ca7a45977a;
    }

    @Nullable
    NativeVideoController getMediaController() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getMediaController()Lcom/inmobi/ads/NativeVideoController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (NativeVideoController) DexBridge.generateEmptyObject("Lcom/inmobi/ads/NativeVideoController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getMediaController()Lcom/inmobi/ads/NativeVideoController;");
        NativeVideoController nativeVideoControllerSafedk_NativeVideoView_getMediaController_a0ba78e37bd67fae59e2c38c5bc81e4e = safedk_NativeVideoView_getMediaController_a0ba78e37bd67fae59e2c38c5bc81e4e();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getMediaController()Lcom/inmobi/ads/NativeVideoController;");
        return nativeVideoControllerSafedk_NativeVideoView_getMediaController_a0ba78e37bd67fae59e2c38c5bc81e4e;
    }

    public ar getMediaPlayer() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getMediaPlayer()Lcom/inmobi/ads/ar;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (ar) DexBridge.generateEmptyObject("Lcom/inmobi/ads/ar;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getMediaPlayer()Lcom/inmobi/ads/ar;");
        ar arVarSafedk_NativeVideoView_getMediaPlayer_43ad064b4eaada6f8c68f61fd96ab197 = safedk_NativeVideoView_getMediaPlayer_43ad064b4eaada6f8c68f61fd96ab197();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getMediaPlayer()Lcom/inmobi/ads/ar;");
        return arVarSafedk_NativeVideoView_getMediaPlayer_43ad064b4eaada6f8c68f61fd96ab197;
    }

    public b getPlaybackEventListener() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getPlaybackEventListener()Lcom/inmobi/ads/NativeVideoView$b;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getPlaybackEventListener()Lcom/inmobi/ads/NativeVideoView$b;");
        b bVarSafedk_NativeVideoView_getPlaybackEventListener_05cc0279e014ea5bb1dba8cb2ece5434 = safedk_NativeVideoView_getPlaybackEventListener_05cc0279e014ea5bb1dba8cb2ece5434();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getPlaybackEventListener()Lcom/inmobi/ads/NativeVideoView$b;");
        return bVarSafedk_NativeVideoView_getPlaybackEventListener_05cc0279e014ea5bb1dba8cb2ece5434;
    }

    public c getQuartileCompletedListener() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getQuartileCompletedListener()Lcom/inmobi/ads/NativeVideoView$c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getQuartileCompletedListener()Lcom/inmobi/ads/NativeVideoView$c;");
        c cVarSafedk_NativeVideoView_getQuartileCompletedListener_272fc1009c97af58d9d1c686e9b229f0 = safedk_NativeVideoView_getQuartileCompletedListener_272fc1009c97af58d9d1c686e9b229f0();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getQuartileCompletedListener()Lcom/inmobi/ads/NativeVideoView$c;");
        return cVarSafedk_NativeVideoView_getQuartileCompletedListener_272fc1009c97af58d9d1c686e9b229f0;
    }

    public int getState() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getState()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getState()I");
        int iSafedk_NativeVideoView_getState_2f032fee9a117d0bb2d63ff1a26964c1 = safedk_NativeVideoView_getState_2f032fee9a117d0bb2d63ff1a26964c1();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getState()I");
        return iSafedk_NativeVideoView_getState_2f032fee9a117d0bb2d63ff1a26964c1;
    }

    public int getVolume() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->getVolume()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->getVolume()I");
        int iSafedk_NativeVideoView_getVolume_07c4d90395e64b8c4efd4668d82bb1fe = safedk_NativeVideoView_getVolume_07c4d90395e64b8c4efd4668d82bb1fe();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->getVolume()I");
        return iSafedk_NativeVideoView_getVolume_07c4d90395e64b8c4efd4668d82bb1fe;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->isPlaying()Z");
        boolean zSafedk_NativeVideoView_isPlaying_8b5fed286ea8c5528def9acfa6abfeb8 = safedk_NativeVideoView_isPlaying_8b5fed286ea8c5528def9acfa6abfeb8();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->isPlaying()Z");
        return zSafedk_NativeVideoView_isPlaying_8b5fed286ea8c5528def9acfa6abfeb8;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->onMeasure(II)V");
            safedk_NativeVideoView_onMeasure_2840e1c8223de48e9923d99acd911b66(i, i2);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->onMeasure(II)V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->pause()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->pause()V");
            safedk_NativeVideoView_pause_81bf054e65d0449ee44a6a49cbd89e4e();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->pause()V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->seekTo(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->seekTo(I)V");
            safedk_NativeVideoView_seekTo_f2f06dda8c85451564ecc31af4bfde5b(i);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->seekTo(I)V");
        }
    }

    public void setIsLockScreen(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setIsLockScreen(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setIsLockScreen(Z)V");
            safedk_NativeVideoView_setIsLockScreen_1530784c83966af87f09d909a8e70d0c(z);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setIsLockScreen(Z)V");
        }
    }

    public void setMediaController(NativeVideoController nativeVideoController) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setMediaController(Lcom/inmobi/ads/NativeVideoController;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setMediaController(Lcom/inmobi/ads/NativeVideoController;)V");
            safedk_NativeVideoView_setMediaController_9d877a86a69d89d38c697d7c3d441d6e(nativeVideoController);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setMediaController(Lcom/inmobi/ads/NativeVideoController;)V");
        }
    }

    public void setMediaErrorListener(a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setMediaErrorListener(Lcom/inmobi/ads/NativeVideoView$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setMediaErrorListener(Lcom/inmobi/ads/NativeVideoView$a;)V");
            safedk_NativeVideoView_setMediaErrorListener_2b338786384858c5333849d8f2b18f9b(aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setMediaErrorListener(Lcom/inmobi/ads/NativeVideoView$a;)V");
        }
    }

    public void setPlaybackEventListener(b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setPlaybackEventListener(Lcom/inmobi/ads/NativeVideoView$b;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setPlaybackEventListener(Lcom/inmobi/ads/NativeVideoView$b;)V");
            safedk_NativeVideoView_setPlaybackEventListener_87dd562e852075a978531e8a59d50d8b(bVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setPlaybackEventListener(Lcom/inmobi/ads/NativeVideoView$b;)V");
        }
    }

    public void setQuartileCompletedListener(c cVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setQuartileCompletedListener(Lcom/inmobi/ads/NativeVideoView$c;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setQuartileCompletedListener(Lcom/inmobi/ads/NativeVideoView$c;)V");
            safedk_NativeVideoView_setQuartileCompletedListener_8bc022431297e02cfa032d37091ef9fb(cVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setQuartileCompletedListener(Lcom/inmobi/ads/NativeVideoView$c;)V");
        }
    }

    public void setVideoPath(String str) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setVideoPath(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setVideoPath(Ljava/lang/String;)V");
            safedk_NativeVideoView_setVideoPath_56b8bbb906fc97eaf89c8e0fe69d4ebd(str);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setVideoPath(Ljava/lang/String;)V");
        }
    }

    public void setVideoURI(Uri uri) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setVideoURI(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setVideoURI(Landroid/net/Uri;)V");
            safedk_NativeVideoView_setVideoURI_1bdb1598ca36134314923bfe74498639(uri);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setVideoURI(Landroid/net/Uri;)V");
        }
    }

    public void setVideoURI(Uri uri, Map<String, String> map) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->setVideoURI(Landroid/net/Uri;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->setVideoURI(Landroid/net/Uri;Ljava/util/Map;)V");
            safedk_NativeVideoView_setVideoURI_dd21b3b0356eea47b18e5200031156f7(uri, map);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->setVideoURI(Landroid/net/Uri;Ljava/util/Map;)V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    @TargetApi(20)
    public void start() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;->start()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoView;->start()V");
            safedk_NativeVideoView_start_3c704f207f6d2d713882f45fc3acab29();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoView;->start()V");
        }
    }

    static int safedk_NativeVideoView_a_2486ce5ae13dbcfb241679820ace242b(NativeVideoView p0) {
        return p0.e;
    }

    static int safedk_NativeVideoView_a_7d97465eaedbfeceed30671cf7e87013(NativeVideoView p0, int p1) {
        p0.e = p1;
        return p1;
    }

    static Surface safedk_NativeVideoView_a_8751e93f2b3c0e1b33b8ca00de2283d4(NativeVideoView p0, Surface p1) {
        p0.n = p1;
        return p1;
    }

    static boolean safedk_NativeVideoView_a_9335d06ba7c199e4ad2fcae78d2b09f9(NativeVideoView p0, boolean p1) {
        p0.w = p1;
        return p1;
    }

    static int safedk_NativeVideoView_b_052621289f4aa584ed58d2d2db4bc4b2(NativeVideoView p0) {
        return p0.f;
    }

    static int safedk_NativeVideoView_b_1c09ca1e1416b53f977287a097a38bca(NativeVideoView p0, int p1) {
        p0.f = p1;
        return p1;
    }

    static boolean safedk_NativeVideoView_b_1d69550d87fc10b00b54b4f740e78d94(NativeVideoView p0, boolean p1) {
        p0.x = p1;
        return p1;
    }

    static int safedk_NativeVideoView_c_3d40c883885acb106da423326c2e4a3b(NativeVideoView p0, int p1) {
        p0.v = p1;
        return p1;
    }

    static ar safedk_NativeVideoView_c_fa757a5894c215635d71a3d2e05c6e89(NativeVideoView p0) {
        return p0.c;
    }

    static boolean safedk_NativeVideoView_d_f1d6a0bfd162548a88a39f81fb884126(NativeVideoView p0) {
        p0.y = true;
        return true;
    }

    static NativeVideoController safedk_NativeVideoView_e_ae6097eedfc344cbfd29a00625daff1a(NativeVideoView p0) {
        return p0.u;
    }

    static String safedk_NativeVideoView_f_5b6e57a9bd49da7035d921d52dbafa33() {
        return m;
    }

    static a safedk_NativeVideoView_g_cc94f65a11090b25957cec1915f08b66(NativeVideoView p0) {
        return p0.s;
    }

    static void safedk_NativeVideoView_i_f8801e3df8bd5931c21a1fc5b6f6a569(NativeVideoView p0) {
        p0.g();
    }

    static Surface safedk_NativeVideoView_j_ec57124a482bc5e5bf41f69d4531b680(NativeVideoView p0) {
        return p0.n;
    }

    static void safedk_NativeVideoView_clinit_b407b86b740d12430354fa551b318ee2() {
        m = NativeVideoView.class.getSimpleName();
    }

    static final class d extends Handler {
        private final WeakReference<NativeVideoView> a;

        d(NativeVideoView nativeVideoView) {
            this.a = new WeakReference<>(nativeVideoView);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            NativeVideoView nativeVideoView = this.a.get();
            if (nativeVideoView != null) {
                switch (message.what) {
                    case 1:
                        int duration = nativeVideoView.getDuration();
                        int currentPosition = nativeVideoView.getCurrentPosition();
                        if (duration != -1 && currentPosition != 0) {
                            bb bbVar = (bb) nativeVideoView.getTag();
                            if (!((Boolean) bbVar.v.get("didCompleteQ1")).booleanValue() && (currentPosition * 4) - duration >= 0) {
                                bbVar.v.put("didCompleteQ1", true);
                                nativeVideoView.getQuartileCompletedListener().a(0);
                            }
                            if (!((Boolean) bbVar.v.get("didCompleteQ2")).booleanValue() && (currentPosition * 2) - duration >= 0) {
                                bbVar.v.put("didCompleteQ2", true);
                                nativeVideoView.getQuartileCompletedListener().a(1);
                            }
                            if (!((Boolean) bbVar.v.get("didCompleteQ3")).booleanValue() && (currentPosition * 4) - (duration * 3) >= 0) {
                                bbVar.v.put("didCompleteQ3", true);
                                nativeVideoView.getQuartileCompletedListener().a(2);
                            }
                            boolean zBooleanValue = ((Boolean) bbVar.v.get("didQ4Fire")).booleanValue();
                            if ((currentPosition / duration) * 100.0f > bbVar.E && !zBooleanValue) {
                                nativeVideoView.getPlaybackEventListener().a(5);
                            }
                        }
                        sendEmptyMessageDelayed(1, 1000L);
                        break;
                }
            }
            super.handleMessage(message);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeVideoView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeVideoView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.n = null;
        this.c = null;
        this.p = 0;
        this.j = new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.inmobi.ads.NativeVideoView.1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                NativeVideoView.a(NativeVideoView.this, mediaPlayer.getVideoWidth());
                NativeVideoView.b(NativeVideoView.this, mediaPlayer.getVideoHeight());
                if (NativeVideoView.a(NativeVideoView.this) != 0 && NativeVideoView.b(NativeVideoView.this) != 0) {
                    NativeVideoView.this.requestLayout();
                }
            }
        };
        this.k = new MediaPlayer.OnPreparedListener() { // from class: com.inmobi.ads.NativeVideoView.2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                if (NativeVideoView.c(NativeVideoView.this) == null) {
                    return;
                }
                NativeVideoView.c(NativeVideoView.this).a = 2;
                NativeVideoView.a(NativeVideoView.this, NativeVideoView.b(NativeVideoView.this, NativeVideoView.d(NativeVideoView.this)));
                if (NativeVideoView.e(NativeVideoView.this) != null) {
                    NativeVideoView.e(NativeVideoView.this).setEnabled(true);
                }
                NativeVideoView.a(NativeVideoView.this, mediaPlayer.getVideoWidth());
                NativeVideoView.b(NativeVideoView.this, mediaPlayer.getVideoHeight());
                bb bbVar = (bb) NativeVideoView.this.getTag();
                if (bbVar != null && ((Boolean) bbVar.v.get("didCompleteQ4")).booleanValue()) {
                    NativeVideoView.this.a(8, 0);
                    if (((AdContainer.RenderingProperties.PlacementType) bbVar.v.get("placementType")) == AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN) {
                        return;
                    }
                }
                if (NativeVideoView.this.getPlaybackEventListener() != null) {
                    NativeVideoView.this.getPlaybackEventListener().a(0);
                }
                int iIntValue = (bbVar == null || ((Boolean) bbVar.v.get("didCompleteQ4")).booleanValue()) ? 0 : ((Integer) bbVar.v.get("seekPosition")).intValue();
                if (NativeVideoView.a(NativeVideoView.this) != 0 && NativeVideoView.b(NativeVideoView.this) != 0) {
                    if (3 == NativeVideoView.c(NativeVideoView.this).b) {
                        if (bbVar != null && ((Boolean) bbVar.v.get("isFullScreen")).booleanValue()) {
                            NativeVideoView.this.start();
                        }
                        if (NativeVideoView.e(NativeVideoView.this) == null) {
                            return;
                        }
                        NativeVideoView.e(NativeVideoView.this).a();
                        return;
                    }
                    if (!NativeVideoView.this.isPlaying()) {
                        if ((iIntValue != 0 || NativeVideoView.this.getCurrentPosition() > 0) && NativeVideoView.e(NativeVideoView.this) != null) {
                            NativeVideoView.e(NativeVideoView.this).a();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (3 == NativeVideoView.c(NativeVideoView.this).b && bbVar != null && ((Boolean) bbVar.v.get("isFullScreen")).booleanValue()) {
                    NativeVideoView.this.start();
                }
            }
        };
        this.z = new MediaPlayer.OnCompletionListener() { // from class: com.inmobi.ads.NativeVideoView.3
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                try {
                    NativeVideoView.f(NativeVideoView.this);
                } catch (Exception e) {
                    NativeVideoView.f();
                    new StringBuilder("SDK encountered unexpected error in handling the media playback complete event; ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        };
        this.A = new MediaPlayer.OnInfoListener() { // from class: com.inmobi.ads.NativeVideoView.4
            @Override // android.media.MediaPlayer.OnInfoListener
            @TargetApi(17)
            public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                if (Build.VERSION.SDK_INT >= 17 && 3 == i) {
                    NativeVideoView.this.a(8, 8);
                    return true;
                }
                return true;
            }
        };
        this.B = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.inmobi.ads.NativeVideoView.5
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
                NativeVideoView.c(NativeVideoView.this, i);
            }
        };
        this.C = new MediaPlayer.OnErrorListener() { // from class: com.inmobi.ads.NativeVideoView.6
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                NativeVideoView.f();
                new StringBuilder("Media Play Error ").append(i).append(",").append(i2);
                if (NativeVideoView.g(NativeVideoView.this) != null) {
                    NativeVideoView.g(NativeVideoView.this).a(i);
                }
                if (NativeVideoView.c(NativeVideoView.this) != null) {
                    NativeVideoView.c(NativeVideoView.this).a = -1;
                    NativeVideoView.c(NativeVideoView.this).b = -1;
                }
                if (NativeVideoView.e(NativeVideoView.this) != null) {
                    NativeVideoView.e(NativeVideoView.this).b();
                }
                NativeVideoView.h(NativeVideoView.this);
                return true;
            }
        };
        this.l = new TextureView.SurfaceTextureListener() { // from class: com.inmobi.ads.NativeVideoView.7
            @Override // android.view.TextureView.SurfaceTextureListener
            @TargetApi(16)
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                NativeVideoView.a(NativeVideoView.this, new Surface(surfaceTexture));
                NativeVideoView.i(NativeVideoView.this);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                int iIntValue;
                boolean z = NativeVideoView.c(NativeVideoView.this) != null && NativeVideoView.c(NativeVideoView.this).b == 3;
                boolean z2 = i > 0 && i2 > 0;
                if (NativeVideoView.c(NativeVideoView.this) != null && z && z2) {
                    if (NativeVideoView.this.getTag() != null && (iIntValue = ((Integer) ((bb) NativeVideoView.this.getTag()).v.get("seekPosition")).intValue()) != 0) {
                        NativeVideoView.this.a(iIntValue);
                    }
                    NativeVideoView.this.start();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (NativeVideoView.j(NativeVideoView.this) != null) {
                    NativeVideoView.j(NativeVideoView.this).release();
                    NativeVideoView.a(NativeVideoView.this, (Surface) null);
                }
                if (NativeVideoView.e(NativeVideoView.this) != null) {
                    NativeVideoView.e(NativeVideoView.this).b();
                }
                NativeVideoView.this.c();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        requestLayout();
        invalidate();
    }

    public ar safedk_NativeVideoView_getMediaPlayer_43ad064b4eaada6f8c68f61fd96ab197() {
        return this.c;
    }

    public void safedk_NativeVideoView_a_f6d24c1d12799efb893333f93b710b07() {
        if (this.n != null) {
            this.n.release();
            this.n = null;
        }
        c();
    }

    public int safedk_NativeVideoView_getState_2f032fee9a117d0bb2d63ff1a26964c1() {
        if (this.c != null) {
            return this.c.a;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[PHI: r0 r1
      0x0068: PHI (r0v5 int) = (r0v4 int), (r0v4 int), (r0v9 int), (r0v9 int), (r0v7 int), (r0v7 int) binds: [B:4:0x0012, B:6:0x0016, B:32:0x0078, B:33:0x007a, B:25:0x0064, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r1v2 int) = (r1v1 int), (r1v1 int), (r1v4 int), (r1v4 int), (r1v11 int), (r1v11 int) binds: [B:4:0x0012, B:6:0x0016, B:32:0x0078, B:33:0x007a, B:25:0x0064, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    protected void safedk_NativeVideoView_onMeasure_2840e1c8223de48e9923d99acd911b66(int p0, int p1) {
        int size;
        try {
            int defaultSize = getDefaultSize(this.e, p0);
            int defaultSize2 = getDefaultSize(this.f, p1);
            if (this.e <= 0 || this.f <= 0) {
                size = defaultSize;
            } else {
                int mode = View.MeasureSpec.getMode(p0);
                size = View.MeasureSpec.getSize(p0);
                int mode2 = View.MeasureSpec.getMode(p1);
                defaultSize2 = View.MeasureSpec.getSize(p1);
                if (mode == 1073741824 && mode2 == 1073741824) {
                    if (this.e * defaultSize2 < this.f * size) {
                        defaultSize2 = (this.f * size) / this.e;
                    } else if (this.e * defaultSize2 > this.f * size) {
                        size = (this.e * defaultSize2) / this.f;
                    }
                } else if (mode == 1073741824) {
                    int i = (this.f * size) / this.e;
                    if (mode2 != Integer.MIN_VALUE || i <= defaultSize2) {
                        defaultSize2 = i;
                    }
                } else if (mode2 == 1073741824) {
                    defaultSize = (this.e * defaultSize2) / this.f;
                    if (mode != Integer.MIN_VALUE || defaultSize <= size) {
                        size = defaultSize;
                    }
                } else {
                    defaultSize = this.e;
                    int i2 = this.f;
                    if (mode2 != Integer.MIN_VALUE || i2 <= defaultSize2) {
                        defaultSize2 = i2;
                    } else {
                        defaultSize = (this.e * defaultSize2) / this.f;
                    }
                    if (mode != Integer.MIN_VALUE || defaultSize <= size) {
                        size = defaultSize;
                    } else {
                        defaultSize2 = (this.f * size) / this.e;
                    }
                }
            }
            setMeasuredDimension(size, defaultSize2);
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in handling the onMeasure event; ").append(e.getMessage());
        }
    }

    @Nullable
    NativeVideoController safedk_NativeVideoView_getMediaController_a0ba78e37bd67fae59e2c38c5bc81e4e() {
        return this.u;
    }

    boolean safedk_NativeVideoView_b_ea518c8aaeebd2b731b34fc48963da9c() {
        return (this.c == null || this.c.a == -1 || this.c.a == 0 || this.c.a == 1) ? false : true;
    }

    public void safedk_NativeVideoView_setIsLockScreen_1530784c83966af87f09d909a8e70d0c(boolean p0) {
        this.t = p0;
    }

    @TargetApi(20)
    public void safedk_NativeVideoView_start_3c704f207f6d2d713882f45fc3acab29() {
        PowerManager powerManager = (PowerManager) getContext().getSystemService("power");
        boolean zInKeyguardRestrictedInputMode = ((KeyguardManager) getContext().getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        boolean zIsScreenOn = Build.VERSION.SDK_INT < 20 ? powerManager.isScreenOn() : powerManager.isInteractive();
        boolean zB = b();
        bb bbVar = (bb) getTag();
        boolean z = bbVar == null || ((Boolean) bbVar.v.get("shouldAutoPlay")).booleanValue();
        if (zB && !z) {
            a(8, 0);
        }
        if (zB && zIsScreenOn && !this.c.isPlaying() && z && (this.t || !zInKeyguardRestrictedInputMode)) {
            int iIntValue = (bbVar == null || ((Boolean) bbVar.v.get("didCompleteQ4")).booleanValue()) ? 0 : ((Integer) bbVar.v.get("seekPosition")).intValue();
            d();
            a(iIntValue);
            this.c.start();
            this.c.a = 3;
            a(8, 8);
            if (bbVar != null) {
                bbVar.v.put("didCompleteQ4", false);
                if (bbVar.a()) {
                    e();
                }
                if (((Boolean) bbVar.v.get("didPause")).booleanValue()) {
                    getPlaybackEventListener().a(3);
                    bbVar.v.put("didPause", false);
                } else {
                    getPlaybackEventListener().a(1);
                }
                if (this.g != null && !this.g.hasMessages(1)) {
                    this.g.sendEmptyMessage(1);
                }
            }
            if (this.u != null) {
                this.u.a();
            }
        }
        if (this.c == null) {
            return;
        }
        this.c.b = 3;
    }

    public void safedk_NativeVideoView_pause_81bf054e65d0449ee44a6a49cbd89e4e() {
        if (b() && this.c.isPlaying()) {
            this.c.pause();
            this.c.a = 4;
            if (getTag() != null) {
                bb bbVar = (bb) getTag();
                bbVar.v.put("didPause", true);
                bbVar.v.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            getPlaybackEventListener().a(2);
        }
        if (this.c != null) {
            this.c.b = 4;
        }
        this.i = false;
    }

    public int safedk_NativeVideoView_getDuration_71d87606ae6c3f18fa09e5ca7a45977a() {
        if (b()) {
            return this.c.getDuration();
        }
        return -1;
    }

    public int safedk_NativeVideoView_getCurrentPosition_ad743d5d741c81ea81354ed1d789254d() {
        if (b()) {
            return this.c.getCurrentPosition();
        }
        return 0;
    }

    void safedk_NativeVideoView_a_f92c6984fe0752e904f31761851336a4(int p0) {
        if (b()) {
            this.c.seekTo(p0);
        }
    }

    public void safedk_NativeVideoView_seekTo_f2f06dda8c85451564ecc31af4bfde5b(int p0) {
    }

    public boolean safedk_NativeVideoView_isPlaying_8b5fed286ea8c5528def9acfa6abfeb8() {
        return b() && this.c.isPlaying();
    }

    public int safedk_NativeVideoView_getBufferPercentage_41c8eb622974abbdded3e57aaa9b994c() {
        if (this.c != null) {
            return this.v;
        }
        return 0;
    }

    public boolean safedk_NativeVideoView_canPause_ab337a99230dd0427c43c0381cac4ae4() {
        return this.w;
    }

    public boolean safedk_NativeVideoView_canSeekBackward_93697282476e1527928b6164f2b0e6be() {
        return this.x;
    }

    public boolean safedk_NativeVideoView_canSeekForward_7f30c64cd68db6b34ce203bc6862e078() {
        return this.y;
    }

    public int safedk_NativeVideoView_getAudioSessionId_46735fee426f47704007d5e320358968() {
        if (this.d == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.d = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.d;
    }

    public void safedk_NativeVideoView_setVideoPath_56b8bbb906fc97eaf89c8e0fe69d4ebd(String p0) {
        setVideoURI(Uri.parse(p0));
    }

    public void safedk_NativeVideoView_setVideoURI_1bdb1598ca36134314923bfe74498639(Uri p0) {
        setVideoURI(p0, null);
    }

    public void safedk_NativeVideoView_setVideoURI_dd21b3b0356eea47b18e5200031156f7(Uri p0, Map<String, String> map) {
        this.a = p0;
        this.b = map;
        g();
        requestLayout();
        invalidate();
    }

    private void safedk_NativeVideoView_g_c6c5b8411cc34b35f134466f52594b0d() {
        if (this.a != null && this.n != null) {
            if (this.c == null) {
                bb bbVar = (bb) getTag();
                this.c = AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == (bbVar != null ? (AdContainer.RenderingProperties.PlacementType) bbVar.v.get("placementType") : AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN) ? new ar() : ar.a();
                if (this.d != 0) {
                    this.c.setAudioSessionId(this.d);
                } else {
                    this.d = this.c.getAudioSessionId();
                }
                try {
                    this.c.setDataSource(getContext().getApplicationContext(), this.a, this.b);
                } catch (IOException e) {
                    this.c.a = -1;
                    this.c.b = -1;
                    return;
                }
            }
            try {
                bb bbVar2 = (bb) getTag();
                this.c.setOnPreparedListener(this.k);
                this.c.setOnVideoSizeChangedListener(this.j);
                this.c.setOnCompletionListener(this.z);
                this.c.setOnErrorListener(this.C);
                this.c.setOnInfoListener(this.A);
                this.c.setOnBufferingUpdateListener(this.B);
                this.c.setSurface(this.n);
                if (Build.VERSION.SDK_INT >= 26) {
                    this.c.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build());
                } else {
                    this.c.setAudioStreamType(3);
                }
                this.c.prepareAsync();
                this.v = 0;
                this.c.a = 1;
                h();
                if (bbVar2 != null) {
                    if (((Boolean) bbVar2.v.get("shouldAutoPlay")).booleanValue()) {
                        this.c.b = 3;
                    }
                    if (((Boolean) bbVar2.v.get("didCompleteQ4")).booleanValue()) {
                        a(8, 0);
                        return;
                    }
                }
                a(0, 0);
            } catch (Exception e2) {
                this.c.a = -1;
                this.c.b = -1;
                this.C.onError(this.c, 1, 0);
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            }
        }
    }

    void safedk_NativeVideoView_c_3d176dd9149fa2b3bf8a7a3183846972() {
        if (this.c != null) {
            if (this.g != null) {
                this.g.removeMessages(1);
            }
            if (getTag() != null) {
                ((bb) getTag()).v.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            this.c.a = 0;
            this.c.b = 0;
            this.c.reset();
            this.c.setOnPreparedListener(null);
            this.c.setOnVideoSizeChangedListener(null);
            this.c.setOnCompletionListener(null);
            this.c.setOnErrorListener(null);
            this.c.setOnInfoListener(null);
            this.c.setOnBufferingUpdateListener(null);
            if (getTag() != null) {
                if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == ((bb) getTag()).v.get("placementType")) {
                    this.c.b();
                }
            } else {
                this.c.b();
            }
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
            this.c = null;
        }
    }

    public void safedk_NativeVideoView_d_92e2ffe09cf94821f52a3d70f452f629() {
        if (this.c != null) {
            this.o = 0;
            this.c.setVolume(0.0f, 0.0f);
            if (getTag() != null) {
                ((bb) getTag()).v.put("currentMediaVolume", 0);
            }
        }
    }

    public void safedk_NativeVideoView_e_715f5f46b98c88e5a71e035f55a8e764() {
        if (this.c != null) {
            this.o = 1;
            this.c.setVolume(1.0f, 1.0f);
            if (getTag() != null) {
                ((bb) getTag()).v.put("currentMediaVolume", 15);
            }
        }
    }

    public int safedk_NativeVideoView_getVolume_07c4d90395e64b8c4efd4668d82bb1fe() {
        if (b()) {
            return this.o;
        }
        return -1;
    }

    private void safedk_NativeVideoView_h_ab7a5fe486c2c6c5ed4df06a5a7a1c1d() {
        if (this.c != null && this.u != null) {
            this.u.setMediaPlayer(this);
            this.u.setEnabled(b());
            this.u.a();
        }
    }

    void safedk_NativeVideoView_a_62d398c59a868c315b86837a9704a7da(int p0, int p1) {
        if (this.c != null) {
            ProgressBar progressBar = ((NativeVideoWrapper) getParent()).getProgressBar();
            ImageView poster = ((NativeVideoWrapper) getParent()).getPoster();
            progressBar.setVisibility(p0);
            poster.setVisibility(p1);
        }
    }

    public void safedk_NativeVideoView_setMediaController_9d877a86a69d89d38c697d7c3d441d6e(NativeVideoController p0) {
        if (p0 != null) {
            this.u = p0;
            h();
        }
    }

    public c safedk_NativeVideoView_getQuartileCompletedListener_272fc1009c97af58d9d1c686e9b229f0() {
        return this.q;
    }

    public void safedk_NativeVideoView_setQuartileCompletedListener_8bc022431297e02cfa032d37091ef9fb(c p0) {
        this.q = p0;
    }

    public b safedk_NativeVideoView_getPlaybackEventListener_05cc0279e014ea5bb1dba8cb2ece5434() {
        return this.r;
    }

    public void safedk_NativeVideoView_setPlaybackEventListener_87dd562e852075a978531e8a59d50d8b(b p0) {
        this.r = p0;
    }

    public void safedk_NativeVideoView_setMediaErrorListener_2b338786384858c5333849d8f2b18f9b(a p0) {
        this.s = p0;
    }

    static void safedk_NativeVideoView_f_db3a271e8d224051c858298e3c0a42df(NativeVideoView p0) {
        if (p0.c != null) {
            p0.c.a = 5;
            p0.c.b = 5;
        }
        if (p0.u != null) {
            p0.u.b();
        }
        if (p0.g != null) {
            p0.g.removeMessages(1);
        }
        if (p0.getTag() != null) {
            bb bbVar = (bb) p0.getTag();
            if (!((Boolean) bbVar.v.get("didCompleteQ4")).booleanValue()) {
                bbVar.v.put("didCompleteQ4", true);
                if (p0.getQuartileCompletedListener() != null) {
                    p0.getQuartileCompletedListener().a(3);
                }
            }
            bbVar.v.put("didSignalVideoCompleted", true);
            if (bbVar != null) {
                bbVar.v.put("didCompleteQ1", false);
                bbVar.v.put("didCompleteQ2", false);
                bbVar.v.put("didCompleteQ3", false);
                bbVar.v.put("didPause", false);
                bbVar.v.put("didStartPlaying", false);
                bbVar.v.put("didQ4Fire", false);
            }
            if (bbVar.C) {
                p0.start();
            } else if (((Boolean) bbVar.v.get("isFullScreen")).booleanValue()) {
                p0.a(8, 0);
            }
        }
    }

    static void safedk_NativeVideoView_h_19a5b9d6ec568c815fd3b333bc889ed9(NativeVideoView p0) {
        try {
            if (p0.a != null) {
                String string = p0.a.toString();
                com.inmobi.ads.cache.d.a();
                com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
                List<ContentValues> listA = bVarA.a("asset", com.inmobi.ads.cache.d.a, "disk_uri=? ", new String[]{string}, null, null, "created_ts DESC ", "1");
                bVarA.b();
                com.inmobi.ads.cache.a aVarA = listA.isEmpty() ? null : com.inmobi.ads.cache.d.a(listA.get(0));
                com.inmobi.ads.cache.a.C0094a c0094a = new com.inmobi.ads.cache.a.C0094a();
                if (aVarA != null) {
                    com.inmobi.ads.cache.a aVarA2 = c0094a.a(aVarA.d, 0, 0L).a();
                    com.inmobi.ads.cache.d.a();
                    com.inmobi.ads.cache.d.b(aVarA2);
                }
            }
        } catch (Exception e) {
        }
    }
}
