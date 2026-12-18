package com.mintegral.msdk.playercommon;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerView extends LinearLayout {
    public static final String TAG = "PlayerView";
    private LinearLayout a;
    private LinearLayout b;
    private b c;
    private String d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private SurfaceHolder j;

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ SurfaceHolder a(PlayerView playerView, SurfaceHolder surfaceHolder) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (SurfaceHolder) DexBridge.generateEmptyObject("Landroid/view/SurfaceHolder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;");
        SurfaceHolder surfaceHolderSafedk_PlayerView_a_0122ebda49ad24d39cfd5fc2d0a5d500 = safedk_PlayerView_a_0122ebda49ad24d39cfd5fc2d0a5d500(playerView, surfaceHolder);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;");
        return surfaceHolderSafedk_PlayerView_a_0122ebda49ad24d39cfd5fc2d0a5d500;
    }

    static /* synthetic */ b a(PlayerView playerView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;)Lcom/mintegral/msdk/playercommon/b;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;)Lcom/mintegral/msdk/playercommon/b;");
        b bVarSafedk_PlayerView_a_af8b84cb179717ebe49b39bba511c34d = safedk_PlayerView_a_af8b84cb179717ebe49b39bba511c34d(playerView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;)Lcom/mintegral/msdk/playercommon/b;");
        return bVarSafedk_PlayerView_a_af8b84cb179717ebe49b39bba511c34d;
    }

    private void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->a()V");
            safedk_PlayerView_a_2a8799dc9a6417795d66ecd59741925d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->a()V");
        }
    }

    static /* synthetic */ boolean a(PlayerView playerView, boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;Z)Z");
        boolean zSafedk_PlayerView_a_24a16da067b65f67a5e21fb5d785cdaf = safedk_PlayerView_a_24a16da067b65f67a5e21fb5d785cdaf(playerView, z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->a(Lcom/mintegral/msdk/playercommon/PlayerView;Z)Z");
        return zSafedk_PlayerView_a_24a16da067b65f67a5e21fb5d785cdaf;
    }

    private boolean b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->b()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->b()Z");
        boolean zSafedk_PlayerView_b_bd8867197d05438a599f7d6b33143006 = safedk_PlayerView_b_bd8867197d05438a599f7d6b33143006();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->b()Z");
        return zSafedk_PlayerView_b_bd8867197d05438a599f7d6b33143006;
    }

    static /* synthetic */ boolean b(PlayerView playerView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->b(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->b(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        boolean zSafedk_PlayerView_b_3a71650ff798b245b37f0e17c04d0669 = safedk_PlayerView_b_3a71650ff798b245b37f0e17c04d0669(playerView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->b(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        return zSafedk_PlayerView_b_3a71650ff798b245b37f0e17c04d0669;
    }

    static /* synthetic */ boolean c(PlayerView playerView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->c(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->c(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        boolean zSafedk_PlayerView_c_4bc161d9fa9cf7517322f3e5c9777370 = safedk_PlayerView_c_4bc161d9fa9cf7517322f3e5c9777370(playerView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->c(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        return zSafedk_PlayerView_c_4bc161d9fa9cf7517322f3e5c9777370;
    }

    static /* synthetic */ boolean d(PlayerView playerView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->d(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->d(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        boolean zSafedk_PlayerView_d_d3fb62889ae4c363cb338e130cb93a8d = safedk_PlayerView_d_d3fb62889ae4c363cb338e130cb93a8d(playerView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->d(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        return zSafedk_PlayerView_d_d3fb62889ae4c363cb338e130cb93a8d;
    }

    static /* synthetic */ boolean e(PlayerView playerView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->e(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->e(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        boolean zSafedk_PlayerView_e_04318514fc9251982e58aaf0f5229e94 = safedk_PlayerView_e_04318514fc9251982e58aaf0f5229e94(playerView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->e(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        return zSafedk_PlayerView_e_04318514fc9251982e58aaf0f5229e94;
    }

    static /* synthetic */ boolean f(PlayerView playerView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->f(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->f(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        boolean zSafedk_PlayerView_f_217a0f2e7325276e7466f0318638ed28 = safedk_PlayerView_f_217a0f2e7325276e7466f0318638ed28(playerView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->f(Lcom/mintegral/msdk/playercommon/PlayerView;)Z");
        return zSafedk_PlayerView_f_217a0f2e7325276e7466f0318638ed28;
    }

    public static void isCompletePlay() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->isCompletePlay()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->isCompletePlay()V");
            safedk_PlayerView_isCompletePlay_f2bb1222bd3ff47fc9b9fe04031e1b14();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->isCompletePlay()V");
        }
    }

    public void addSurfaceView() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->addSurfaceView()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->addSurfaceView()V");
            safedk_PlayerView_addSurfaceView_75e30d1c59f5d9004189d84237ef07c2();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->addSurfaceView()V");
        }
    }

    public void closeSound() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->closeSound()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->closeSound()V");
            safedk_PlayerView_closeSound_9ad845b964673400ca6b0d292d4f5988();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->closeSound()V");
        }
    }

    public void coverUnlockResume() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->coverUnlockResume()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->coverUnlockResume()V");
            safedk_PlayerView_coverUnlockResume_26ce6f1a1e5b634615f8d27016f8ecd8();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->coverUnlockResume()V");
        }
    }

    public int getCurPosition() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->getCurPosition()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->getCurPosition()I");
        int iSafedk_PlayerView_getCurPosition_ff94163f4851baa96201b291c147185d = safedk_PlayerView_getCurPosition_ff94163f4851baa96201b291c147185d();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->getCurPosition()I");
        return iSafedk_PlayerView_getCurPosition_ff94163f4851baa96201b291c147185d;
    }

    public void initBufferIngParam(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->initBufferIngParam(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->initBufferIngParam(I)V");
            safedk_PlayerView_initBufferIngParam_7221a37769da75e20d160568b3712ff6(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->initBufferIngParam(I)V");
        }
    }

    public boolean initVFPData(String str, String str2, c cVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->initVFPData(Ljava/lang/String;Ljava/lang/String;Lcom/mintegral/msdk/playercommon/c;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->initVFPData(Ljava/lang/String;Ljava/lang/String;Lcom/mintegral/msdk/playercommon/c;)Z");
        boolean zSafedk_PlayerView_initVFPData_2e990b8ee12218fe4c3bd661e255415f = safedk_PlayerView_initVFPData_2e990b8ee12218fe4c3bd661e255415f(str, str2, cVar);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->initVFPData(Ljava/lang/String;Ljava/lang/String;Lcom/mintegral/msdk/playercommon/c;)Z");
        return zSafedk_PlayerView_initVFPData_2e990b8ee12218fe4c3bd661e255415f;
    }

    public boolean isPlayIng() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->isPlayIng()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->isPlayIng()Z");
        boolean zSafedk_PlayerView_isPlayIng_fd9c99d47c92cc5d360f67e18d1fee75 = safedk_PlayerView_isPlayIng_fd9c99d47c92cc5d360f67e18d1fee75();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->isPlayIng()Z");
        return zSafedk_PlayerView_isPlayIng_fd9c99d47c92cc5d360f67e18d1fee75;
    }

    public boolean isSilent() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->isSilent()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->isSilent()Z");
        boolean zSafedk_PlayerView_isSilent_64aed4b9e2846aa02e05fba5a90a6eaf = safedk_PlayerView_isSilent_64aed4b9e2846aa02e05fba5a90a6eaf();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->isSilent()Z");
        return zSafedk_PlayerView_isSilent_64aed4b9e2846aa02e05fba5a90a6eaf;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void onPause() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->onPause()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->onPause()V");
            safedk_PlayerView_onPause_241e92c36c54833237d9233e1f118300();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->onPause()V");
        }
    }

    public void onResume() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->onResume()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->onResume()V");
            safedk_PlayerView_onResume_593d41fabec9e487b6c91d3e251f2958();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->onResume()V");
        }
    }

    public void openSound() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->openSound()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->openSound()V");
            safedk_PlayerView_openSound_1ac4fcecf83dc4139a40d4aabf8e69db();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->openSound()V");
        }
    }

    public void pause() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->pause()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->pause()V");
            safedk_PlayerView_pause_cd92f307a559bbac0938509a9a3e9925();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->pause()V");
        }
    }

    public void playVideo() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->playVideo()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->playVideo()V");
            safedk_PlayerView_playVideo_869e3299060c000868804f53e1ee9202();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->playVideo()V");
        }
    }

    public void playVideo(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->playVideo(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->playVideo(I)V");
            safedk_PlayerView_playVideo_8a5061acd00246aa8bd94f46ba5d6bd5(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->playVideo(I)V");
        }
    }

    public void release() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->release()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->release()V");
            safedk_PlayerView_release_ab618812774c4684f88b3c5a1aeca7f4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->release()V");
        }
    }

    public void removeSurface() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->removeSurface()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->removeSurface()V");
            safedk_PlayerView_removeSurface_a080d45d5d400d0929835f5c11182b4c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->removeSurface()V");
        }
    }

    public void resumeStar() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->resumeStar()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->resumeStar()V");
            safedk_PlayerView_resumeStar_2e371116efec2d90e7493c3c41e4165f();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->resumeStar()V");
        }
    }

    public void seekTo(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->seekTo(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->seekTo(I)V");
            safedk_PlayerView_seekTo_d237c188ca4c101bdcee2f1d1d5d5727(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->seekTo(I)V");
        }
    }

    public void setDataSource() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->setDataSource()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->setDataSource()V");
            safedk_PlayerView_setDataSource_c711121022363bce134ea09f46c502ed();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->setDataSource()V");
        }
    }

    public void setIsCovered(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->setIsCovered(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->setIsCovered(Z)V");
            safedk_PlayerView_setIsCovered_1e978d950216d0abaaf25c100ffcb5e8(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->setIsCovered(Z)V");
        }
    }

    public void start() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->start()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->start()V");
            safedk_PlayerView_start_81f0b1932c0473cf60f16fa132b16566();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->start()V");
        }
    }

    public void start(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->start(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->start(I)V");
            safedk_PlayerView_start_f8fa4ebdc945d8d1fea197bc369bd10c(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->start(I)V");
        }
    }

    public void stop() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;->stop()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/playercommon/PlayerView;->stop()V");
            safedk_PlayerView_stop_934563dc3731df1c2915d59e2d0729a3();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/playercommon/PlayerView;->stop()V");
        }
    }

    static SurfaceHolder safedk_PlayerView_a_0122ebda49ad24d39cfd5fc2d0a5d500(PlayerView p0, SurfaceHolder p1) {
        p0.j = p1;
        return p1;
    }

    static boolean safedk_PlayerView_a_24a16da067b65f67a5e21fb5d785cdaf(PlayerView p0, boolean p1) {
        p0.g = p1;
        return p1;
    }

    static b safedk_PlayerView_a_af8b84cb179717ebe49b39bba511c34d(PlayerView p0) {
        return p0.c;
    }

    static boolean safedk_PlayerView_b_3a71650ff798b245b37f0e17c04d0669(PlayerView p0) {
        p0.f = false;
        return false;
    }

    static boolean safedk_PlayerView_c_4bc161d9fa9cf7517322f3e5c9777370(PlayerView p0) {
        p0.i = true;
        return true;
    }

    static boolean safedk_PlayerView_d_d3fb62889ae4c363cb338e130cb93a8d(PlayerView p0) {
        return p0.g;
    }

    static boolean safedk_PlayerView_e_04318514fc9251982e58aaf0f5229e94(PlayerView p0) {
        return p0.h;
    }

    static boolean safedk_PlayerView_f_217a0f2e7325276e7466f0318638ed28(PlayerView p0) {
        return p0.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlayerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = false;
        this.f = true;
        this.g = false;
        this.h = false;
        this.i = false;
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlayerView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/playercommon/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.e = false;
        this.f = true;
        this.g = false;
        this.h = false;
        this.i = false;
        a();
    }

    public void safedk_PlayerView_addSurfaceView_75e30d1c59f5d9004189d84237ef07c2() {
        try {
            h.b(TAG, "addSurfaceView");
            SurfaceView surfaceView = new SurfaceView(getContext());
            this.j = surfaceView.getHolder();
            this.j.setType(3);
            this.j.setKeepScreenOn(true);
            this.j.addCallback(new a(this, (byte) 0));
            LinearLayout linearLayout = this.a;
            if (surfaceView != null) {
                linearLayout.addView(surfaceView, -1, -1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_removeSurface_a080d45d5d400d0929835f5c11182b4c() {
        try {
            h.b(TAG, "removeSurface");
            this.a.removeAllViews();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean safedk_PlayerView_initVFPData_2e990b8ee12218fe4c3bd661e255415f(String p0, String p1, c p2) {
        if (TextUtils.isEmpty(p0)) {
            h.b(TAG, "playUrl==null");
            return false;
        }
        this.d = p0;
        this.c.a(p1, this.b, p2);
        this.e = true;
        return true;
    }

    public void safedk_PlayerView_playVideo_8a5061acd00246aa8bd94f46ba5d6bd5(int p0) {
        try {
            if (this.c == null) {
                h.b(TAG, "player init error 播放失败");
            } else if (!this.e) {
                h.b(TAG, "vfp init failed 播放失败");
            } else {
                this.c.a(this.d, p0);
                this.i = false;
            }
        } catch (Throwable th) {
            h.c(TAG, th.getMessage(), th);
        }
    }

    public void safedk_PlayerView_playVideo_869e3299060c000868804f53e1ee9202() {
        playVideo(0);
    }

    public void safedk_PlayerView_onPause_241e92c36c54833237d9233e1f118300() {
        try {
            pause();
            if (this.c != null) {
                this.c.a(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_pause_cd92f307a559bbac0938509a9a3e9925() {
        try {
            if (this.c != null) {
                this.c.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_resumeStar_2e371116efec2d90e7493c3c41e4165f() {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                setDataSource();
            } else {
                start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_setDataSource_c711121022363bce134ea09f46c502ed() {
        try {
            if (this.c != null) {
                this.c.a();
                this.c.e();
                this.i = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_start_81f0b1932c0473cf60f16fa132b16566() {
        try {
            if (this.c != null) {
                this.c.d();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_start_f8fa4ebdc945d8d1fea197bc369bd10c(int p0) {
        try {
            if (this.c != null) {
                this.c.b(p0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_seekTo_d237c188ca4c101bdcee2f1d1d5d5727(int p0) {
        try {
            if (this.c != null) {
                this.c.c(p0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_stop_934563dc3731df1c2915d59e2d0729a3() {
        try {
            if (this.c != null) {
                this.c.c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_openSound_1ac4fcecf83dc4139a40d4aabf8e69db() {
        if (this.c != null) {
            this.c.h();
        }
    }

    public void safedk_PlayerView_closeSound_9ad845b964673400ca6b0d292d4f5988() {
        if (this.c != null) {
            this.c.g();
        }
    }

    public void safedk_PlayerView_onResume_593d41fabec9e487b6c91d3e251f2958() {
        try {
            this.c.a(true);
            if (this.c != null && !this.f && !this.g && !b()) {
                h.b(TAG, "onresume========");
                if (this.c.k()) {
                    resumeStar();
                } else {
                    playVideo(0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_PlayerView_coverUnlockResume_26ce6f1a1e5b634615f8d27016f8ecd8() {
        try {
            this.c.a(true);
            if (this.c != null) {
                h.b(TAG, "coverUnlockResume========");
                if (!this.c.k() || this.i) {
                    playVideo(0);
                } else {
                    start();
                }
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    public void safedk_PlayerView_release_ab618812774c4684f88b3c5a1aeca7f4() {
        try {
            if (this.c != null) {
                this.c.f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int safedk_PlayerView_getCurPosition_ff94163f4851baa96201b291c147185d() {
        int i = 0;
        try {
            if (this.c != null) {
                i = this.c.i();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i("jindu---->", Constants.ParametersKeys.POSITION + i);
        return i;
    }

    private class a implements SurfaceHolder.Callback {
        private a() {
        }

        /* synthetic */ a(PlayerView playerView, byte b) {
            this();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            try {
                h.b(PlayerView.TAG, "surfaceCreated");
                if (PlayerView.a(PlayerView.this) != null && surfaceHolder != null) {
                    PlayerView.a(PlayerView.this, surfaceHolder);
                    PlayerView.a(PlayerView.this).a(surfaceHolder);
                }
                PlayerView.b(PlayerView.this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            try {
                h.b(PlayerView.TAG, "surfaceDestroyed ");
                PlayerView.a(PlayerView.this, true);
                PlayerView.c(PlayerView.this);
                PlayerView.a(PlayerView.this).b();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            try {
                h.b(PlayerView.TAG, "surfaceChanged");
                if (PlayerView.d(PlayerView.this) && !PlayerView.e(PlayerView.this) && !PlayerView.f(PlayerView.this)) {
                    if (PlayerView.a(PlayerView.this).k()) {
                        h.b(PlayerView.TAG, "surfaceChanged  start====");
                        PlayerView.this.resumeStar();
                    } else {
                        h.b(PlayerView.TAG, "surfaceChanged  PLAY====");
                        PlayerView.this.playVideo(0);
                    }
                }
                PlayerView.a(PlayerView.this, false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean safedk_PlayerView_b_bd8867197d05438a599f7d6b33143006() {
        try {
            return this.c != null && this.c.l();
        } catch (Throwable th) {
            h.c(TAG, th.getMessage(), th);
            return false;
        }
    }

    public void safedk_PlayerView_initBufferIngParam_7221a37769da75e20d160568b3712ff6(int p0) {
        if (this.c != null) {
            this.c.a(p0);
        }
    }

    public boolean safedk_PlayerView_isPlayIng_fd9c99d47c92cc5d360f67e18d1fee75() {
        try {
            if (this.c != null) {
                return this.c.j();
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public void safedk_PlayerView_setIsCovered_1e978d950216d0abaaf25c100ffcb5e8(boolean p0) {
        try {
            this.h = p0;
            h.d(TAG, "mIsCovered:" + p0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean safedk_PlayerView_isSilent_64aed4b9e2846aa02e05fba5a90a6eaf() {
        return this.c.m();
    }

    public static void safedk_PlayerView_isCompletePlay_f2bb1222bd3ff47fc9b9fe04031e1b14() {
    }

    private void safedk_PlayerView_a_2a8799dc9a6417795d66ecd59741925d() {
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(q.a(getContext(), "mintegral_playercommon_player_view", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            if (viewInflate != null) {
                this.a = (LinearLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_playercommon_ll_sur_container", "id"));
                this.b = (LinearLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_playercommon_ll_loading", "id"));
                addSurfaceView();
                if (viewInflate != null) {
                    addView(viewInflate, -1, -1);
                }
            }
            this.c = new b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
