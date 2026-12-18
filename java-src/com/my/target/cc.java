package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import com.my.target.common.models.VideoData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: VideoTextureView.java */
/* JADX INFO: loaded from: classes4.dex */
public class cc extends TextureView {
    protected static final int jo = 200;
    private static final int jp = 10000;
    private int jA;

    @Nullable
    private a jq;

    @Nullable
    private MediaPlayer jr;
    private float js;
    private boolean jt;
    private int ju;
    private int jv;
    private int jw;

    @Nullable
    private Bitmap jx;

    @Nullable
    private VideoData jy;

    @Nullable
    private Surface jz;

    @Nullable
    private Uri uri;

    /* JADX INFO: compiled from: VideoTextureView.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void L(String str);

        void b(float f, float f2);

        void bq();

        void br();

        void bs();

        void bt();

        void bu();

        void bv();

        void e(float f);
    }

    /* JADX INFO: compiled from: VideoTextureView.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        public static final int IDLE = 0;
        public static final int STOPPED = 5;
        public static final int jB = 1;
        public static final int jC = 2;
        public static final int jD = 3;
        public static final int jE = 4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cc(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cc;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ int a(cc ccVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Lcom/my/target/cc;)I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Lcom/my/target/cc;)I");
        int iSafedk_cc_a_fede9e6d66adb68cb22a9876ac5886ad = safedk_cc_a_fede9e6d66adb68cb22a9876ac5886ad(ccVar);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Lcom/my/target/cc;)I");
        return iSafedk_cc_a_fede9e6d66adb68cb22a9876ac5886ad;
    }

    static /* synthetic */ int a(cc ccVar, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Lcom/my/target/cc;I)I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Lcom/my/target/cc;I)I");
        int iSafedk_cc_a_db8338104ef6749a02f61071c9160c67 = safedk_cc_a_db8338104ef6749a02f61071c9160c67(ccVar, i);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Lcom/my/target/cc;I)I");
        return iSafedk_cc_a_db8338104ef6749a02f61071c9160c67;
    }

    static /* synthetic */ MediaPlayer a(cc ccVar, MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Lcom/my/target/cc;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Lcom/my/target/cc;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_cc_a_3dc14eeb970dd5027520de09948c86bf = safedk_cc_a_3dc14eeb970dd5027520de09948c86bf(ccVar, mediaPlayer);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Lcom/my/target/cc;Landroid/media/MediaPlayer;)Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_cc_a_3dc14eeb970dd5027520de09948c86bf;
    }

    static /* synthetic */ Surface a(cc ccVar, Surface surface) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Lcom/my/target/cc;Landroid/view/Surface;)Landroid/view/Surface;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Surface) DexBridge.generateEmptyObject("Landroid/view/Surface;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Lcom/my/target/cc;Landroid/view/Surface;)Landroid/view/Surface;");
        Surface surfaceSafedk_cc_a_0a7d0251955a9e57993f327cd4031717 = safedk_cc_a_0a7d0251955a9e57993f327cd4031717(ccVar, surface);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Lcom/my/target/cc;Landroid/view/Surface;)Landroid/view/Surface;");
        return surfaceSafedk_cc_a_0a7d0251955a9e57993f327cd4031717;
    }

    static /* synthetic */ MediaPlayer b(cc ccVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->b(Lcom/my/target/cc;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->b(Lcom/my/target/cc;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_cc_b_6b3209480cb8ae7e1d280a1e01be6725 = safedk_cc_b_6b3209480cb8ae7e1d280a1e01be6725(ccVar);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->b(Lcom/my/target/cc;)Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_cc_b_6b3209480cb8ae7e1d280a1e01be6725;
    }

    private void b(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->b(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->b(Landroid/media/MediaPlayer;)V");
            safedk_cc_b_add6497fcccf105247e97365f8770e2c(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->b(Landroid/media/MediaPlayer;)V");
        }
    }

    private void bo() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bo()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bo()V");
            safedk_cc_bo_099e8b687d33e4b523c0cfff15b186fe();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bo()V");
        }
    }

    private String bp() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bp()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bp()Ljava/lang/String;");
        String strSafedk_cc_bp_581a4c43ce9b14e31448252909cea17b = safedk_cc_bp_581a4c43ce9b14e31448252909cea17b();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->bp()Ljava/lang/String;");
        return strSafedk_cc_bp_581a4c43ce9b14e31448252909cea17b;
    }

    private void c(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->c(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->c(Landroid/media/MediaPlayer;)V");
            safedk_cc_c_0699e5a20465e1df7a60474ddfcbb33a(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->c(Landroid/media/MediaPlayer;)V");
        }
    }

    static /* synthetic */ boolean c(cc ccVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->c(Lcom/my/target/cc;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->c(Lcom/my/target/cc;)Z");
        boolean zSafedk_cc_c_1279843093cf6c845cc0396d814f3c0b = safedk_cc_c_1279843093cf6c845cc0396d814f3c0b(ccVar);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->c(Lcom/my/target/cc;)Z");
        return zSafedk_cc_c_1279843093cf6c845cc0396d814f3c0b;
    }

    static /* synthetic */ Surface d(cc ccVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->d(Lcom/my/target/cc;)Landroid/view/Surface;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Surface) DexBridge.generateEmptyObject("Landroid/view/Surface;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->d(Lcom/my/target/cc;)Landroid/view/Surface;");
        Surface surfaceSafedk_cc_d_d23ea4ea2c7f11de97f983b391694bc1 = safedk_cc_d_d23ea4ea2c7f11de97f983b391694bc1(ccVar);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->d(Lcom/my/target/cc;)Landroid/view/Surface;");
        return surfaceSafedk_cc_d_d23ea4ea2c7f11de97f983b391694bc1;
    }

    private void d(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->d(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->d(Landroid/media/MediaPlayer;)V");
            safedk_cc_d_99db6b1a5a0c882b2b18b87f68c29bac(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->d(Landroid/media/MediaPlayer;)V");
        }
    }

    private void d(@NonNull Uri uri) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->d(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->d(Landroid/net/Uri;)V");
            safedk_cc_d_7a5bef897c34c4b5ca7f4cf87a3b8f07(uri);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->d(Landroid/net/Uri;)V");
        }
    }

    static /* synthetic */ a e(cc ccVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->e(Lcom/my/target/cc;)Lcom/my/target/cc$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->e(Lcom/my/target/cc;)Lcom/my/target/cc$a;");
        a aVarSafedk_cc_e_bde4f0aff8ccfa4b8e655a7777f56689 = safedk_cc_e_bde4f0aff8ccfa4b8e655a7777f56689(ccVar);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->e(Lcom/my/target/cc;)Lcom/my/target/cc$a;");
        return aVarSafedk_cc_e_bde4f0aff8ccfa4b8e655a7777f56689;
    }

    private boolean isVisible() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->isVisible()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->isVisible()Z");
        boolean zSafedk_cc_isVisible_550e16666369c20e571d8e2993504a6a = safedk_cc_isVisible_550e16666369c20e571d8e2993504a6a();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->isVisible()Z");
        return zSafedk_cc_isVisible_550e16666369c20e571d8e2993504a6a;
    }

    private static float j(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->j(I)F");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->j(I)F");
        float fSafedk_cc_j_5085cd535c06b81c955a9840f9fe48a5 = safedk_cc_j_5085cd535c06b81c955a9840f9fe48a5(i);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->j(I)F");
        return fSafedk_cc_j_5085cd535c06b81c955a9840f9fe48a5;
    }

    protected void a(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Landroid/media/MediaPlayer;)V");
            safedk_cc_a_97bf6009e75585dac0270f58ff6327eb(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Landroid/media/MediaPlayer;)V");
        }
    }

    protected void a(@NonNull Surface surface) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Landroid/view/Surface;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Landroid/view/Surface;)V");
            safedk_cc_a_b53c309c5e35f25559c3381347120c78(surface);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Landroid/view/Surface;)V");
        }
    }

    protected void a(@Nullable Surface surface, @NonNull Uri uri) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
            safedk_cc_a_cb93ccf56ad4e5a0e731956dee595dc6(surface, uri);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
        }
    }

    public void a(@NonNull VideoData videoData, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->a(Lcom/my/target/common/models/VideoData;Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->a(Lcom/my/target/common/models/VideoData;Z)V");
            safedk_cc_a_9bb2ae3e8fe8a32af8e0ecf9f58e4382(videoData, z);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->a(Lcom/my/target/common/models/VideoData;Z)V");
        }
    }

    public void bi() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bi()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bi()V");
            safedk_cc_bi_d551acb51eda7fcf916b99dba73addda();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bi()V");
        }
    }

    public void bj() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bj()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bj()V");
            safedk_cc_bj_f0fbb399ad626eff3952056bd273ef68();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bj()V");
        }
    }

    public void bk() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bk()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bk()V");
            safedk_cc_bk_900369aed64073228adc4f677efca4b8();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bk()V");
        }
    }

    public void bl() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bl()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bl()V");
            safedk_cc_bl_fb906808c27866b94d1288ec9b44fd6f();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bl()V");
        }
    }

    public void bm() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bm()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bm()V");
            safedk_cc_bm_4cc188d0a5e8aaa44afb9478258bc23c();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bm()V");
        }
    }

    protected void bn() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->bn()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->bn()V");
            safedk_cc_bn_b4c1ba558bb9ee2e8599201ad9c36025();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->bn()V");
        }
    }

    public void c(Uri uri) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->c(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->c(Landroid/net/Uri;)V");
            safedk_cc_c_0567d0ea5c75350605d254e06f0b0b7a(uri);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->c(Landroid/net/Uri;)V");
        }
    }

    @Nullable
    public Bitmap getScreenShot() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->getScreenShot()Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->getScreenShot()Landroid/graphics/Bitmap;");
        Bitmap bitmapSafedk_cc_getScreenShot_e2feef76af2585a3a09550e700a51e42 = safedk_cc_getScreenShot_e2feef76af2585a3a09550e700a51e42();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->getScreenShot()Landroid/graphics/Bitmap;");
        return bitmapSafedk_cc_getScreenShot_e2feef76af2585a3a09550e700a51e42;
    }

    @VisibleForTesting
    int getSeekToTime() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->getSeekToTime()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->getSeekToTime()I");
        int iSafedk_cc_getSeekToTime_75e751897713e697906489a6687c3806 = safedk_cc_getSeekToTime_75e751897713e697906489a6687c3806();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->getSeekToTime()I");
        return iSafedk_cc_getSeekToTime_75e751897713e697906489a6687c3806;
    }

    @VisibleForTesting
    public int getState() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->getState()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->getState()I");
        int iSafedk_cc_getState_3f8d37fad2b042a6cc55dda386f43a7a = safedk_cc_getState_3f8d37fad2b042a6cc55dda386f43a7a();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->getState()I");
        return iSafedk_cc_getState_3f8d37fad2b042a6cc55dda386f43a7a;
    }

    public float getTimeElapsed() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->getTimeElapsed()F");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->getTimeElapsed()F");
        float fSafedk_cc_getTimeElapsed_4ef9a5620970792be7b463f949d4c25a = safedk_cc_getTimeElapsed_4ef9a5620970792be7b463f949d4c25a();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->getTimeElapsed()F");
        return fSafedk_cc_getTimeElapsed_4ef9a5620970792be7b463f949d4c25a;
    }

    public float getVideoDuration() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->getVideoDuration()F");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->getVideoDuration()F");
        float fSafedk_cc_getVideoDuration_98a50c383d1d0883d604004d2986b05c = safedk_cc_getVideoDuration_98a50c383d1d0883d604004d2986b05c();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->getVideoDuration()F");
        return fSafedk_cc_getVideoDuration_98a50c383d1d0883d604004d2986b05c;
    }

    public int getVideoState() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->getVideoState()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->getVideoState()I");
        int iSafedk_cc_getVideoState_76e7a9f010c70a1d01d365451f6c35cd = safedk_cc_getVideoState_76e7a9f010c70a1d01d365451f6c35cd();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->getVideoState()I");
        return iSafedk_cc_getVideoState_76e7a9f010c70a1d01d365451f6c35cd;
    }

    public boolean isMuted() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->isMuted()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->isMuted()Z");
        boolean zSafedk_cc_isMuted_b179220ba0ac13e2f8a3cccfeb03e494 = safedk_cc_isMuted_b179220ba0ac13e2f8a3cccfeb03e494();
        startTimeStats.stopMeasure("Lcom/my/target/cc;->isMuted()Z");
        return zSafedk_cc_isMuted_b179220ba0ac13e2f8a3cccfeb03e494;
    }

    public void j(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->j(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->j(Z)V");
            safedk_cc_j_0e85d3e8fbe89101c236927376a9981e(z);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->j(Z)V");
        }
    }

    public void k(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->k(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->k(Z)V");
            safedk_cc_k_fb1a0a4ca6c1ed056a66181397557ff9(z);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->k(Z)V");
        }
    }

    public void onCompletion(@NonNull MediaPlayer mp) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_cc_onCompletion_223a5721b3f97d68d446d31ad5152db0(mp);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    public boolean onError(MediaPlayer mp, int what, int extra) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_cc_onError_ead2799dbe0cbdc1fa884ffb69001080 = safedk_cc_onError_ead2799dbe0cbdc1fa884ffb69001080(mp, what, extra);
        startTimeStats.stopMeasure("Lcom/my/target/cc;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_cc_onError_ead2799dbe0cbdc1fa884ffb69001080;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void onPrepared(@NonNull MediaPlayer mp) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_cc_onPrepared_a581ec09bbc6cea78530e0fdbf79e5ef(mp);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    public void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->pause()V");
            safedk_cc_pause_e3fffd61f1420360763264bd5a082312();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->pause()V");
        }
    }

    public void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->resume()V");
            safedk_cc_resume_694839dfc097864dc88c1cd5b845dcb3();
            startTimeStats.stopMeasure("Lcom/my/target/cc;->resume()V");
        }
    }

    public void seekTo(int millis) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->seekTo(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->seekTo(I)V");
            safedk_cc_seekTo_e402339add991bbe9025b131e76fa578(millis);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->seekTo(I)V");
        }
    }

    @VisibleForTesting
    void setMediaPlayer(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->setMediaPlayer(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->setMediaPlayer(Landroid/media/MediaPlayer;)V");
            safedk_cc_setMediaPlayer_ce4cc76d9aebae380de155fb4de64a21(mediaPlayer);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->setMediaPlayer(Landroid/media/MediaPlayer;)V");
        }
    }

    @VisibleForTesting
    public void setState(int state) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->setState(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->setState(I)V");
            safedk_cc_setState_a2d97a43addddb8b16e2e21c77dceef9(state);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->setState(I)V");
        }
    }

    public void setVideoListener(@Nullable a videoListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->setVideoListener(Lcom/my/target/cc$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->setVideoListener(Lcom/my/target/cc$a;)V");
            safedk_cc_setVideoListener_53159df8c58501a131d690cc8a106de8(videoListener);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->setVideoListener(Lcom/my/target/cc$a;)V");
        }
    }

    public void setVolume(float volume) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;->setVolume(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cc;->setVolume(F)V");
            safedk_cc_setVolume_07f86f67687fb62ff66cf493932a7414(volume);
            startTimeStats.stopMeasure("Lcom/my/target/cc;->setVolume(F)V");
        }
    }

    static Surface safedk_cc_a_0a7d0251955a9e57993f327cd4031717(cc p0, Surface p1) {
        p0.jz = p1;
        return p1;
    }

    static MediaPlayer safedk_cc_a_3dc14eeb970dd5027520de09948c86bf(cc p0, MediaPlayer p1) {
        p0.jr = p1;
        return p1;
    }

    static int safedk_cc_a_db8338104ef6749a02f61071c9160c67(cc p0, int p1) {
        p0.ju = p1;
        return p1;
    }

    static int safedk_cc_a_fede9e6d66adb68cb22a9876ac5886ad(cc p0) {
        return p0.ju;
    }

    static MediaPlayer safedk_cc_b_6b3209480cb8ae7e1d280a1e01be6725(cc p0) {
        return p0.jr;
    }

    static boolean safedk_cc_c_1279843093cf6c845cc0396d814f3c0b(cc p0) {
        return p0.isVisible();
    }

    static Surface safedk_cc_d_d23ea4ea2c7f11de97f983b391694bc1(cc p0) {
        return p0.jz;
    }

    static a safedk_cc_e_bde4f0aff8ccfa4b8e655a7777f56689(cc p0) {
        return p0.jq;
    }

    private static float safedk_cc_j_5085cd535c06b81c955a9840f9fe48a5(int p0) {
        return p0 / 1000.0f;
    }

    @VisibleForTesting
    public int safedk_cc_getState_3f8d37fad2b042a6cc55dda386f43a7a() {
        return this.ju;
    }

    @VisibleForTesting
    public void safedk_cc_setState_a2d97a43addddb8b16e2e21c77dceef9(int p0) {
        this.ju = p0;
    }

    @VisibleForTesting
    int safedk_cc_getSeekToTime_75e751897713e697906489a6687c3806() {
        return this.jA;
    }

    @VisibleForTesting
    void safedk_cc_setMediaPlayer_ce4cc76d9aebae380de155fb4de64a21(MediaPlayer p0) {
        this.jr = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cc(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cc;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cc;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.js = 1.0f;
        }
    }

    public void safedk_cc_setVolume_07f86f67687fb62ff66cf493932a7414(float p0) {
        this.jt = p0 <= 0.0f;
        this.js = p0;
        if (this.jr != null) {
            this.jr.setVolume(p0, p0);
            if (this.jq != null) {
                this.jq.e(p0);
            }
        }
    }

    public float safedk_cc_getTimeElapsed_4ef9a5620970792be7b463f949d4c25a() {
        try {
            if (this.jr != null && this.jr.isPlaying()) {
                return this.jr.getCurrentPosition() / 1000.0f;
            }
        } catch (Exception e) {
        }
        return 0.0f;
    }

    public float safedk_cc_getVideoDuration_98a50c383d1d0883d604004d2986b05c() {
        try {
            if (this.jr != null && this.jr.isPlaying()) {
                return this.jr.getDuration() / 1000.0f;
            }
        } catch (Exception e) {
        }
        return 0.0f;
    }

    @Nullable
    public Bitmap safedk_cc_getScreenShot_e2feef76af2585a3a09550e700a51e42() {
        return this.jx;
    }

    public int safedk_cc_getVideoState_76e7a9f010c70a1d01d365451f6c35cd() {
        return this.ju;
    }

    public boolean safedk_cc_isMuted_b179220ba0ac13e2f8a3cccfeb03e494() {
        return this.jt;
    }

    public void safedk_cc_setVideoListener_53159df8c58501a131d690cc8a106de8(a p0) {
        this.jq = p0;
    }

    public void safedk_cc_bi_d551acb51eda7fcf916b99dba73addda() {
        this.ju = 2;
    }

    public void safedk_cc_resume_694839dfc097864dc88c1cd5b845dcb3() {
        if (this.uri != null) {
            if (this.jq != null) {
                this.jq.bu();
            }
            this.ju = 2;
            d(this.uri);
        }
    }

    public void safedk_cc_c_0567d0ea5c75350605d254e06f0b0b7a(Uri p0) {
        this.uri = p0;
        k(false);
        this.ju = 0;
        if (this.jq != null) {
            this.jq.bu();
        }
        d(p0);
    }

    public void safedk_cc_a_9bb2ae3e8fe8a32af8e0ecf9f58e4382(VideoData p0, boolean p1) {
        Uri uri;
        if ((this.ju == 4 || this.ju == 2) && this.jy == p0) {
            resume();
            return;
        }
        this.jy = p0;
        if (p1) {
            this.ju = 2;
        }
        if (!TextUtils.isEmpty(p0.getData())) {
            uri = Uri.parse("file://" + p0.getData());
        } else {
            uri = Uri.parse(p0.getUrl());
        }
        c(uri);
    }

    public void safedk_cc_bj_f0fbb399ad626eff3952056bd273ef68() {
        this.jt = true;
        if (this.jr != null) {
            this.jr.setVolume(0.0f, 0.0f);
        }
        if (this.jq != null) {
            this.jq.e(0.0f);
        }
    }

    public void safedk_cc_bk_900369aed64073228adc4f677efca4b8() {
        this.jt = false;
        if (this.jr != null) {
            this.jr.setVolume(this.js, this.js);
        }
        if (this.jq != null) {
            this.jq.e(this.js);
        }
    }

    public void safedk_cc_bl_fb906808c27866b94d1288ec9b44fd6f() {
        if (this.jr != null) {
            this.jr.setVolume(0.3f, 0.3f);
        }
    }

    public void safedk_cc_onPrepared_a581ec09bbc6cea78530e0fdbf79e5ef(MediaPlayer p0) {
        g.a("VideoTextureView: call on prepared, state: " + bp());
        if (this.ju == 1) {
            if (isAvailable()) {
                g.a("VideoTextureView: call mediaplayer to start visibility " + getVisibility() + " dims = " + getHeight() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getWidth());
                p0.setSurface(this.jz);
                if (isMuted()) {
                    bj();
                } else {
                    bk();
                }
                a(p0);
                if (this.jA > 0) {
                    p0.seekTo(this.jA);
                    this.jA = 0;
                    return;
                } else {
                    if (this.jv != 0) {
                        p0.seekTo(this.jv);
                        return;
                    }
                    return;
                }
            }
            g.a("VideoTextureView: mediaplayer is ready, but surface isn't available");
        }
    }

    public void safedk_cc_onCompletion_223a5721b3f97d68d446d31ad5152db0(MediaPlayer p0) {
        float fJ = j(p0.getDuration());
        if (this.jq != null) {
            this.jq.b(fJ, fJ);
            this.jq.bv();
        }
    }

    public boolean safedk_cc_onError_ead2799dbe0cbdc1fa884ffb69001080(MediaPlayer p0, int p1, int p2) {
        if (this.jq != null) {
            this.jq.L("Video error: " + p1 + "," + p2);
        }
        k(true);
        return true;
    }

    public void safedk_cc_seekTo_e402339add991bbe9025b131e76fa578(int p0) {
        this.jA = p0;
        if (this.jr != null && this.ju == 3) {
            try {
                this.jr.seekTo(p0);
                this.jA = 0;
            } catch (IllegalStateException e) {
                g.a("Cannot seek: illegal state");
            }
        }
    }

    public void safedk_cc_bm_4cc188d0a5e8aaa44afb9478258bc23c() {
        if (this.jr != null && this.jr.isPlaying()) {
            g.a("VideoTextureView: Pause textureView until available");
            c(this.jr);
        }
    }

    public void safedk_cc_j_0e85d3e8fbe89101c236927376a9981e(boolean p0) {
        if (p0) {
            bo();
        }
        pause();
    }

    public void safedk_cc_pause_e3fffd61f1420360763264bd5a082312() {
        this.ju = 4;
        if (this.jr != null && this.jr.isPlaying()) {
            g.a("VideoTextureView: Pause textureView, state: " + bp());
            b(this.jr);
        }
    }

    public void safedk_cc_k_fb1a0a4ca6c1ed056a66181397557ff9(boolean p0) {
        g.a("VideoTextureView: call stop, state: " + bp() + " show play " + p0);
        if (this.jq != null && p0) {
            this.jq.bq();
        }
        this.jv = 0;
        this.jA = 0;
        if (this.jr != null) {
            this.jr.stop();
            this.jr.release();
            this.jr = null;
        }
        if (this.jz != null) {
            this.jz.release();
            this.jz = null;
        }
        this.ju = 5;
    }

    protected void safedk_cc_a_cb93ccf56ad4e5a0e731956dee595dc6(Surface p0, Uri p1) {
        this.jw = 0;
        g.a("VideoTextureView: call play state: " + bp() + " url = " + p1.toString());
        if (p0 == null) {
            return;
        }
        switch (this.ju) {
            case 1:
                return;
            case 2:
                if (this.jr != null) {
                    g.a("VideoTextureView: trying to start paused mediaplayer, state: " + bp());
                    a(p0);
                    return;
                }
                break;
            case 3:
                if (this.jr != null && this.jr.isPlaying()) {
                    this.jr.setSurface(p0);
                    return;
                }
                break;
            case 4:
                if (this.jr != null) {
                    g.a("VideoTextureView: trying to RESUMING mediaplayer, state: " + bp());
                    this.jr.setSurface(p0);
                    if (this.jq != null) {
                        this.jq.bt();
                        return;
                    }
                    return;
                }
                break;
        }
        this.ju = 1;
        this.jr = new MediaPlayer();
        d dVar = new d(this);
        this.jr.setOnPreparedListener(dVar);
        this.jr.setOnErrorListener(dVar);
        this.jr.setOnCompletionListener(dVar);
        this.jr.setSurface(p0);
        try {
            this.jr.setDataSource(getContext(), p1);
            this.jr.prepareAsync();
        } catch (Exception e) {
            if (this.jq != null) {
                this.jq.L(e.getMessage());
            }
        }
    }

    protected void safedk_cc_a_b53c309c5e35f25559c3381347120c78(Surface p0) {
        g.a("VideoTextureView: Resume textureView");
        if (this.jr != null) {
            if (isMuted()) {
                bj();
            } else {
                bk();
            }
            this.jr.setSurface(p0);
            d(this.jr);
            return;
        }
        this.ju = 0;
    }

    protected void safedk_cc_bn_b4c1ba558bb9ee2e8599201ad9c36025() {
        this.jx = null;
        if (this.jr != null && this.jr.isPlaying()) {
            this.ju = 3;
            if (this.jw >= 50) {
                g.a("VideoTextureView: lag common");
                k(true);
                return;
            } else {
                if (this.jv != this.jr.getCurrentPosition()) {
                    this.jw = 0;
                    this.jv = this.jr.getCurrentPosition();
                    int duration = this.jr.getDuration();
                    if (this.jq != null) {
                        this.jq.b(j(this.jv), j(duration));
                        return;
                    }
                    return;
                }
                this.jw++;
                return;
            }
        }
        if (this.ju == 1) {
            if (this.jw >= 50) {
                g.a("VideoTextureView: lag on preparing");
                k(true);
            } else {
                this.jw++;
            }
        }
    }

    protected void safedk_cc_a_97bf6009e75585dac0270f58ff6327eb(MediaPlayer p0) {
        p0.start();
        if (this.jA > 0) {
            p0.seekTo(this.jA);
            this.jA = 0;
        }
        if (this.jq != null) {
            this.jq.br();
        }
        this.ju = 3;
    }

    private void safedk_cc_bo_099e8b687d33e4b523c0cfff15b186fe() {
        if (this.jy != null) {
            this.jx = getBitmap(this.jy.getWidth(), this.jy.getHeight());
        }
    }

    private void safedk_cc_d_7a5bef897c34c4b5ca7f4cf87a3b8f07(Uri p0) {
        g.a("VideoTextureView: Playing video " + p0.toString() + "state: " + bp() + " dims " + getMeasuredHeight() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getMeasuredWidth());
        if (isAvailable()) {
            if (this.jz == null) {
                this.jz = new Surface(getSurfaceTexture());
            }
            a(this.jz, p0);
        }
        setSurfaceTextureListener(new c(p0));
    }

    private String safedk_cc_bp_581a4c43ce9b14e31448252909cea17b() {
        switch (this.ju) {
            case 1:
                return "preparing";
            case 2:
                return "wait";
            case 3:
                return "playing";
            case 4:
                return "paused";
            case 5:
                return "stopped";
            default:
                return "idle";
        }
    }

    private boolean safedk_cc_isVisible_550e16666369c20e571d8e2993504a6a() {
        Rect rect = new Rect();
        if (getGlobalVisibleRect(rect)) {
            return ((double) (rect.height() * rect.width())) >= ((double) (getWidth() * getHeight())) * 0.6000000238418579d;
        }
        return false;
    }

    private void safedk_cc_b_add6497fcccf105247e97365f8770e2c(MediaPlayer p0) {
        this.ju = 4;
        p0.pause();
        this.jv = p0.getCurrentPosition();
        if (this.jq != null) {
            this.jq.bt();
        }
    }

    private void safedk_cc_c_0699e5a20465e1df7a60474ddfcbb33a(MediaPlayer p0) {
        this.ju = 2;
        p0.pause();
    }

    private void safedk_cc_d_99db6b1a5a0c882b2b18b87f68c29bac(MediaPlayer p0) {
        this.ju = 3;
        p0.start();
        if (this.jA > 0) {
            p0.seekTo(this.jA);
            this.jA = 0;
        } else {
            p0.seekTo(this.jv);
        }
        if (this.jq != null) {
            this.jq.bs();
        }
    }

    /* JADX INFO: compiled from: VideoTextureView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class d implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {

        @NonNull
        private final WeakReference<cc> jG;

        public d(@NonNull cc ccVar) {
            this.jG = new WeakReference<>(ccVar);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            cc ccVar = this.jG.get();
            if (ccVar != null) {
                ccVar.onCompletion(mp);
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mp, int what, int extra) {
            cc ccVar = this.jG.get();
            return ccVar == null || ccVar.onError(mp, what, extra);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mp) {
            cc ccVar = this.jG.get();
            if (ccVar != null) {
                ccVar.onPrepared(mp);
            }
        }
    }

    /* JADX INFO: compiled from: VideoTextureView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class c implements TextureView.SurfaceTextureListener {
        private final Uri uri;

        c(Uri uri) {
            this.uri = uri;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            g.a("VideoTextureView: Surface available from callback, playing  force state " + cc.a(cc.this) + " uri " + this.uri.toString() + " w= " + width + " h = " + height);
            switch (cc.a(cc.this)) {
                case 1:
                case 3:
                    if (cc.this.isMuted()) {
                        cc.this.bj();
                    } else {
                        cc.this.bk();
                    }
                    if (cc.b(cc.this) == null) {
                        cc.this.a(new Surface(surface), this.uri);
                    } else {
                        cc.b(cc.this).setSurface(new Surface(surface));
                        if (cc.a(cc.this) == 3) {
                            cc.this.a(cc.b(cc.this));
                        }
                    }
                    break;
                case 2:
                case 4:
                default:
                    if (cc.c(cc.this)) {
                        if (cc.d(cc.this) != null) {
                            cc.d(cc.this).release();
                        }
                        cc.a(cc.this, new Surface(surface));
                        cc.this.a(cc.d(cc.this), this.uri);
                    } else {
                        cc.this.bm();
                        if (cc.e(cc.this) != null) {
                            cc.e(cc.this).bt();
                        }
                    }
                    break;
                case 5:
                    break;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            g.a("VideoTextureView: Surface destroyed, state = " + cc.a(cc.this));
            if (cc.d(cc.this) != null) {
                cc.d(cc.this).release();
                cc.a(cc.this, (Surface) null);
            }
            if (cc.b(cc.this) != null) {
                cc.b(cc.this).setSurface(null);
                switch (cc.a(cc.this)) {
                    case 1:
                        g.a("Release MediaPlayer");
                        cc.b(cc.this).release();
                        cc.a(cc.this, (MediaPlayer) null);
                        cc.a(cc.this, 2);
                        break;
                    case 2:
                    case 4:
                        break;
                    case 3:
                        cc.b(cc.this).pause();
                        cc.a(cc.this, 4);
                        if (cc.e(cc.this) != null) {
                            cc.e(cc.this).bt();
                        }
                        break;
                    default:
                        cc.this.k(false);
                        break;
                }
                return true;
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }
    }
}
