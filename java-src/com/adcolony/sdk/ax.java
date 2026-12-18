package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class ax extends TextureView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private String F;
    private String G;
    private FileInputStream H;
    private af I;
    private c J;
    private Surface K;
    private SurfaceTexture L;
    private RectF M;
    private a N;
    private ProgressBar O;
    private MediaPlayer P;
    private JSONObject Q;
    private ExecutorService R;
    private af S;
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private int g;
    private boolean h;
    private Paint i;
    private Paint j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private double s;
    private double t;
    private long u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    ax(Context context, af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    static /* synthetic */ double a(ax axVar, double d) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;D)D");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;D)D");
        double dSafedk_ax_a_c9a2c34926b0826b4f1e78595373d7fd = safedk_ax_a_c9a2c34926b0826b4f1e78595373d7fd(axVar, d);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;D)D");
        return dSafedk_ax_a_c9a2c34926b0826b4f1e78595373d7fd;
    }

    static /* synthetic */ long a(ax axVar, long j) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;J)J");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;J)J");
        long jSafedk_ax_a_654cb3811b930a500be32587e68bbd09 = safedk_ax_a_654cb3811b930a500be32587e68bbd09(axVar, j);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;J)J");
        return jSafedk_ax_a_654cb3811b930a500be32587e68bbd09;
    }

    static /* synthetic */ af a(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/af;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/af;");
        af afVarSafedk_ax_a_d10092ec0cf7d3d08ef99833f135cc9f = safedk_ax_a_d10092ec0cf7d3d08ef99833f135cc9f(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/af;");
        return afVarSafedk_ax_a_d10092ec0cf7d3d08ef99833f135cc9f;
    }

    static /* synthetic */ a a(ax axVar, a aVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/ax$a;)Lcom/adcolony/sdk/ax$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (a) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/ax$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/ax$a;)Lcom/adcolony/sdk/ax$a;");
        a aVarSafedk_ax_a_f376515cb63da2ded5e41600decb63f5 = safedk_ax_a_f376515cb63da2ded5e41600decb63f5(axVar, aVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/ax$a;)Lcom/adcolony/sdk/ax$a;");
        return aVarSafedk_ax_a_f376515cb63da2ded5e41600decb63f5;
    }

    private boolean a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ax_a_d09298c29e33d5c6e3caa8a14d022dca = safedk_ax_a_d09298c29e33d5c6e3caa8a14d022dca(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ax_a_d09298c29e33d5c6e3caa8a14d022dca;
    }

    static /* synthetic */ boolean a(ax axVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ax_a_3855f710c38920cf5e9befb9f4ceb748 = safedk_ax_a_3855f710c38920cf5e9befb9f4ceb748(axVar, afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ax_a_3855f710c38920cf5e9befb9f4ceb748;
    }

    static /* synthetic */ boolean a(ax axVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Z)Z");
        boolean zSafedk_ax_a_21679cf303dfd96bf09aa435526ab5f5 = safedk_ax_a_21679cf303dfd96bf09aa435526ab5f5(axVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a(Lcom/adcolony/sdk/ax;Z)Z");
        return zSafedk_ax_a_21679cf303dfd96bf09aa435526ab5f5;
    }

    static /* synthetic */ double b(ax axVar, double d) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;D)D");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;D)D");
        double dSafedk_ax_b_eaae8aff3ed4b44581d5c02c940d5ee5 = safedk_ax_b_eaae8aff3ed4b44581d5c02c940d5ee5(axVar, d);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;D)D");
        return dSafedk_ax_b_eaae8aff3ed4b44581d5c02c940d5ee5;
    }

    static /* synthetic */ int b(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;)I");
        int iSafedk_ax_b_95b276678ac0cd78e9d2042733cde719 = safedk_ax_b_95b276678ac0cd78e9d2042733cde719(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;)I");
        return iSafedk_ax_b_95b276678ac0cd78e9d2042733cde719;
    }

    private void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/af;)V");
            safedk_ax_b_23b1c78bfda75827e4f5297bd02ba60a(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ void b(ax axVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)V");
            safedk_ax_b_206a97bd843f043bd27efdf70d7c7bfc(axVar, afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ boolean b(ax axVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;Z)Z");
        boolean zSafedk_ax_b_2e9a04d0e64949badf79e1e072e02a25 = safedk_ax_b_2e9a04d0e64949badf79e1e072e02a25(axVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->b(Lcom/adcolony/sdk/ax;Z)Z");
        return zSafedk_ax_b_2e9a04d0e64949badf79e1e072e02a25;
    }

    static /* synthetic */ String c(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;)Ljava/lang/String;");
        String strSafedk_ax_c_2000f928bd921b199b54630e407fdefc = safedk_ax_c_2000f928bd921b199b54630e407fdefc(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;)Ljava/lang/String;");
        return strSafedk_ax_c_2000f928bd921b199b54630e407fdefc;
    }

    private void c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/af;)V");
            safedk_ax_c_0971d54f07ddba29cd6e2ec8499fb78d(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ void c(ax axVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)V");
            safedk_ax_c_0c4cd5f05e3800dd9237e427048fcf82(axVar, afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ boolean c(ax axVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;Z)Z");
        boolean zSafedk_ax_c_838aacf73ce45e0df707f710da6ca8ec = safedk_ax_c_838aacf73ce45e0df707f710da6ca8ec(axVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->c(Lcom/adcolony/sdk/ax;Z)Z");
        return zSafedk_ax_c_838aacf73ce45e0df707f710da6ca8ec;
    }

    private boolean d(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ax_d_b5124b5470fe62007279068f61d4eff5 = safedk_ax_d_b5124b5470fe62007279068f61d4eff5(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ax_d_b5124b5470fe62007279068f61d4eff5;
    }

    static /* synthetic */ boolean d(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_d_562a356cc783638e2fb13f0fd1682ee2 = safedk_ax_d_562a356cc783638e2fb13f0fd1682ee2(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_d_562a356cc783638e2fb13f0fd1682ee2;
    }

    static /* synthetic */ boolean d(ax axVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ax_d_4af452df65c8f9165c91e163e62655be = safedk_ax_d_4af452df65c8f9165c91e163e62655be(axVar, afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->d(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ax_d_4af452df65c8f9165c91e163e62655be;
    }

    private boolean e(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ax_e_b82370cf05788ed8c3be30b586337723 = safedk_ax_e_b82370cf05788ed8c3be30b586337723(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ax_e_b82370cf05788ed8c3be30b586337723;
    }

    static /* synthetic */ boolean e(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_e_ced199c664cb380ddeaa5804f65d86bf = safedk_ax_e_ced199c664cb380ddeaa5804f65d86bf(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_e_ced199c664cb380ddeaa5804f65d86bf;
    }

    static /* synthetic */ boolean e(ax axVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_ax_e_abbe8e31a8e7b1352a6a30aa6423fbaa = safedk_ax_e_abbe8e31a8e7b1352a6a30aa6423fbaa(axVar, afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->e(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Z");
        return zSafedk_ax_e_abbe8e31a8e7b1352a6a30aa6423fbaa;
    }

    static /* synthetic */ af f(ax axVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->f(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/af;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->f(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/af;");
        af afVarSafedk_ax_f_e74cc24d24ee9f62d370fc6af6e1e874 = safedk_ax_f_e74cc24d24ee9f62d370fc6af6e1e874(axVar, afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->f(Lcom/adcolony/sdk/ax;Lcom/adcolony/sdk/af;)Lcom/adcolony/sdk/af;");
        return afVarSafedk_ax_f_e74cc24d24ee9f62d370fc6af6e1e874;
    }

    static /* synthetic */ boolean f(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->f(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->f(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_f_98fecd7d9ac82f40789dc0881b434686 = safedk_ax_f_98fecd7d9ac82f40789dc0881b434686(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->f(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_f_98fecd7d9ac82f40789dc0881b434686;
    }

    static /* synthetic */ MediaPlayer g(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->g(Lcom/adcolony/sdk/ax;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->g(Lcom/adcolony/sdk/ax;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_ax_g_ecec0e3ceb9c02f34f761531e66203bc = safedk_ax_g_ecec0e3ceb9c02f34f761531e66203bc(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->g(Lcom/adcolony/sdk/ax;)Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_ax_g_ecec0e3ceb9c02f34f761531e66203bc;
    }

    static /* synthetic */ long h(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->h(Lcom/adcolony/sdk/ax;)J");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->h(Lcom/adcolony/sdk/ax;)J");
        long jSafedk_ax_h_fd26cbf166b3a6b75c5382bafe365fff = safedk_ax_h_fd26cbf166b3a6b75c5382bafe365fff(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->h(Lcom/adcolony/sdk/ax;)J");
        return jSafedk_ax_h_fd26cbf166b3a6b75c5382bafe365fff;
    }

    static /* synthetic */ boolean i(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->i(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->i(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_i_c1b61dda0fbf35a2486c9cca7fc509fe = safedk_ax_i_c1b61dda0fbf35a2486c9cca7fc509fe(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->i(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_i_c1b61dda0fbf35a2486c9cca7fc509fe;
    }

    static /* synthetic */ double j(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->j(Lcom/adcolony/sdk/ax;)D");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->j(Lcom/adcolony/sdk/ax;)D");
        double dSafedk_ax_j_f69965478fda1b58a00efdb75cd5968e = safedk_ax_j_f69965478fda1b58a00efdb75cd5968e(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->j(Lcom/adcolony/sdk/ax;)D");
        return dSafedk_ax_j_f69965478fda1b58a00efdb75cd5968e;
    }

    private void k() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->k()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->k()V");
            safedk_ax_k_830eae39fbf742d86167a15cf1e05188();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->k()V");
        }
    }

    static /* synthetic */ void k(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->k(Lcom/adcolony/sdk/ax;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->k(Lcom/adcolony/sdk/ax;)V");
            safedk_ax_k_58b83683de7dd49a31c6c797a4824100(axVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->k(Lcom/adcolony/sdk/ax;)V");
        }
    }

    private void l() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->l()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->l()V");
            safedk_ax_l_184d88bde663aff56556fe070b53f5dc();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->l()V");
        }
    }

    static /* synthetic */ boolean l(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->l(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->l(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_l_a2e0326ee0cb59156b30d25b68de19fa = safedk_ax_l_a2e0326ee0cb59156b30d25b68de19fa(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->l(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_l_a2e0326ee0cb59156b30d25b68de19fa;
    }

    static /* synthetic */ boolean m(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->m(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->m(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_m_cda97d27aab4e01d476af3d55c0582e2 = safedk_ax_m_cda97d27aab4e01d476af3d55c0582e2(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->m(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_m_cda97d27aab4e01d476af3d55c0582e2;
    }

    static /* synthetic */ JSONObject n(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->n(Lcom/adcolony/sdk/ax;)Lorg/json/JSONObject;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (JSONObject) DexBridge.generateEmptyObject("Lorg/json/JSONObject;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->n(Lcom/adcolony/sdk/ax;)Lorg/json/JSONObject;");
        JSONObject jSONObjectSafedk_ax_n_9750558cd1e4f041545f122ab476231e = safedk_ax_n_9750558cd1e4f041545f122ab476231e(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->n(Lcom/adcolony/sdk/ax;)Lorg/json/JSONObject;");
        return jSONObjectSafedk_ax_n_9750558cd1e4f041545f122ab476231e;
    }

    static /* synthetic */ c o(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->o(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (c) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->o(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/c;");
        c cVarSafedk_ax_o_84fd832c83a796f2d1d1594ec8322e0f = safedk_ax_o_84fd832c83a796f2d1d1594ec8322e0f(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->o(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/c;");
        return cVarSafedk_ax_o_84fd832c83a796f2d1d1594ec8322e0f;
    }

    static /* synthetic */ double p(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->p(Lcom/adcolony/sdk/ax;)D");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->p(Lcom/adcolony/sdk/ax;)D");
        double dSafedk_ax_p_72c3f86296ff2ebbd925fd29b084a983 = safedk_ax_p_72c3f86296ff2ebbd925fd29b084a983(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->p(Lcom/adcolony/sdk/ax;)D");
        return dSafedk_ax_p_72c3f86296ff2ebbd925fd29b084a983;
    }

    static /* synthetic */ boolean q(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->q(Lcom/adcolony/sdk/ax;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->q(Lcom/adcolony/sdk/ax;)Z");
        boolean zSafedk_ax_q_96cdbad2f09de6511e1826aa97ebdf0f = safedk_ax_q_96cdbad2f09de6511e1826aa97ebdf0f(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->q(Lcom/adcolony/sdk/ax;)Z");
        return zSafedk_ax_q_96cdbad2f09de6511e1826aa97ebdf0f;
    }

    static /* synthetic */ float r(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->r(Lcom/adcolony/sdk/ax;)F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->r(Lcom/adcolony/sdk/ax;)F");
        float fSafedk_ax_r_ba175129f532360ec16229c8a7d5cc77 = safedk_ax_r_ba175129f532360ec16229c8a7d5cc77(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->r(Lcom/adcolony/sdk/ax;)F");
        return fSafedk_ax_r_ba175129f532360ec16229c8a7d5cc77;
    }

    static /* synthetic */ a s(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->s(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/ax$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (a) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/ax$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->s(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/ax$a;");
        a aVarSafedk_ax_s_846198aa9f578b86d83064368f9e8039 = safedk_ax_s_846198aa9f578b86d83064368f9e8039(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->s(Lcom/adcolony/sdk/ax;)Lcom/adcolony/sdk/ax$a;");
        return aVarSafedk_ax_s_846198aa9f578b86d83064368f9e8039;
    }

    static /* synthetic */ RectF t(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->t(Lcom/adcolony/sdk/ax;)Landroid/graphics/RectF;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (RectF) DexBridge.generateEmptyObject("Landroid/graphics/RectF;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->t(Lcom/adcolony/sdk/ax;)Landroid/graphics/RectF;");
        RectF rectFSafedk_ax_t_79e87a475102608f800bde113664f3e0 = safedk_ax_t_79e87a475102608f800bde113664f3e0(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->t(Lcom/adcolony/sdk/ax;)Landroid/graphics/RectF;");
        return rectFSafedk_ax_t_79e87a475102608f800bde113664f3e0;
    }

    static /* synthetic */ float u(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->u(Lcom/adcolony/sdk/ax;)F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->u(Lcom/adcolony/sdk/ax;)F");
        float fSafedk_ax_u_7a8c8a201d1f4ccfd89e6dcd2d17ec88 = safedk_ax_u_7a8c8a201d1f4ccfd89e6dcd2d17ec88(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->u(Lcom/adcolony/sdk/ax;)F");
        return fSafedk_ax_u_7a8c8a201d1f4ccfd89e6dcd2d17ec88;
    }

    static /* synthetic */ Paint v(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->v(Lcom/adcolony/sdk/ax;)Landroid/graphics/Paint;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (Paint) DexBridge.generateEmptyObject("Landroid/graphics/Paint;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->v(Lcom/adcolony/sdk/ax;)Landroid/graphics/Paint;");
        Paint paintSafedk_ax_v_e6c2ff4f6238592a0f71ebc4dd5ec96a = safedk_ax_v_e6c2ff4f6238592a0f71ebc4dd5ec96a(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->v(Lcom/adcolony/sdk/ax;)Landroid/graphics/Paint;");
        return paintSafedk_ax_v_e6c2ff4f6238592a0f71ebc4dd5ec96a;
    }

    static /* synthetic */ int w(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->w(Lcom/adcolony/sdk/ax;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->w(Lcom/adcolony/sdk/ax;)I");
        int iSafedk_ax_w_c76f3f17417df4eed9696b3c5e467def = safedk_ax_w_c76f3f17417df4eed9696b3c5e467def(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->w(Lcom/adcolony/sdk/ax;)I");
        return iSafedk_ax_w_c76f3f17417df4eed9696b3c5e467def;
    }

    static /* synthetic */ Paint x(ax axVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->x(Lcom/adcolony/sdk/ax;)Landroid/graphics/Paint;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (Paint) DexBridge.generateEmptyObject("Landroid/graphics/Paint;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->x(Lcom/adcolony/sdk/ax;)Landroid/graphics/Paint;");
        Paint paintSafedk_ax_x_09d2788d94369a577ef36cb01048bf08 = safedk_ax_x_09d2788d94369a577ef36cb01048bf08(axVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->x(Lcom/adcolony/sdk/ax;)Landroid/graphics/Paint;");
        return paintSafedk_ax_x_09d2788d94369a577ef36cb01048bf08;
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->a()V");
            safedk_ax_a_e8052f6b50980300160954a0ccc554fd();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->a()V");
        }
    }

    void b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->b()V");
            safedk_ax_b_0c30945c641f4120828671d082aabcc2();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->b()V");
        }
    }

    void c() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->c()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->c()V");
            safedk_ax_c_29869acdd40ae6ce3fec979b68a436c4();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->c()V");
        }
    }

    void d() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->d()V");
            safedk_ax_d_813ac271f12361a2b36a18e2f19a06c6();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->d()V");
        }
    }

    boolean e() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->e()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->e()Z");
        boolean zSafedk_ax_e_cd9cb19ced1e92937bf42967b5718fde = safedk_ax_e_cd9cb19ced1e92937bf42967b5718fde();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->e()Z");
        return zSafedk_ax_e_cd9cb19ced1e92937bf42967b5718fde;
    }

    boolean f() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->f()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->f()Z");
        boolean zSafedk_ax_f_b20e41d4a7ddbe0fd0c010bc07c60501 = safedk_ax_f_b20e41d4a7ddbe0fd0c010bc07c60501();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->f()Z");
        return zSafedk_ax_f_b20e41d4a7ddbe0fd0c010bc07c60501;
    }

    void g() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->g()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->g()V");
            safedk_ax_g_d47efb23658008a103155aefde7852d0();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->g()V");
        }
    }

    boolean h() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->h()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->h()Z");
        boolean zSafedk_ax_h_f5d2c0d8f11df20f0f3caf042639d0d3 = safedk_ax_h_f5d2c0d8f11df20f0f3caf042639d0d3();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->h()Z");
        return zSafedk_ax_h_f5d2c0d8f11df20f0f3caf042639d0d3;
    }

    MediaPlayer i() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->i()Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->i()Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_ax_i_5768c0bbbcc44c93eb52819175617cc7 = safedk_ax_i_5768c0bbbcc44c93eb52819175617cc7();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->i()Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_ax_i_5768c0bbbcc44c93eb52819175617cc7;
    }

    boolean j() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->j()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->j()Z");
        boolean zSafedk_ax_j_023d0653e7d58e0fe73efa64331536af = safedk_ax_j_023d0653e7d58e0fe73efa64331536af();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->j()Z");
        return zSafedk_ax_j_023d0653e7d58e0fe73efa64331536af;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_ax_onCompletion_a54ee7bc7254ca42088dabdfe03c7c89(mp);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_ax_onError_32c2d9c5295311276dd1aa9f2daa322e = safedk_ax_onError_32c2d9c5295311276dd1aa9f2daa322e(mp, what, extra);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_ax_onError_32c2d9c5295311276dd1aa9f2daa322e;
    }

    @Override // android.view.View
    public void onMeasure(int width_measure_spec, int height_measure_spec) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(width_measure_spec, height_measure_spec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onMeasure(II)V");
            safedk_ax_onMeasure_a6a0a0da878eb4d43eb8b69e03088080(width_measure_spec, height_measure_spec);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onMeasure(II)V");
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_ax_onPrepared_f903e9e885c16e2bba77c781753e1198(mp);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mp) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onSeekComplete(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onSeekComplete(Landroid/media/MediaPlayer;)V");
            safedk_ax_onSeekComplete_2cf7c0410f58f330ebb36b516e6bc475(mp);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onSeekComplete(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture texture, int w, int h) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
            safedk_ax_onSurfaceTextureAvailable_47692d04a042e61b8d2e9d1e9fe18659(texture, w, h);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        boolean zSafedk_ax_onSurfaceTextureDestroyed_483ceeeaaf2177164a5aada97fd23a8f = safedk_ax_onSurfaceTextureDestroyed_483ceeeaaf2177164a5aada97fd23a8f(texture);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        return zSafedk_ax_onSurfaceTextureDestroyed_483ceeeaaf2177164a5aada97fd23a8f;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture texture, int w, int h) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
            safedk_ax_onSurfaceTextureSizeChanged_10a5d4ede0876ecd51fc42f5f74837f6(texture, w, h);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture texture) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
            safedk_ax_onSurfaceTextureUpdated_520944acad28dd180df8f83f53e3a41c(texture);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ax_onTouchEvent_23c9f6c539c47f0bd4e11b3d79ad7ed2 = safedk_ax_onTouchEvent_23c9f6c539c47f0bd4e11b3d79ad7ed2(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_ax_onTouchEvent_23c9f6c539c47f0bd4e11b3d79ad7ed2;
    }

    static boolean safedk_ax_a_21679cf303dfd96bf09aa435526ab5f5(ax p0, boolean p1) {
        p0.x = p1;
        return p1;
    }

    static boolean safedk_ax_a_3855f710c38920cf5e9befb9f4ceb748(ax p0, af p1) {
        return p0.a(p1);
    }

    static long safedk_ax_a_654cb3811b930a500be32587e68bbd09(ax p0, long p1) {
        p0.u = p1;
        return p1;
    }

    static double safedk_ax_a_c9a2c34926b0826b4f1e78595373d7fd(ax p0, double p1) {
        p0.s = p1;
        return p1;
    }

    static af safedk_ax_a_d10092ec0cf7d3d08ef99833f135cc9f(ax p0) {
        return p0.S;
    }

    static a safedk_ax_a_f376515cb63da2ded5e41600decb63f5(ax p0, a p1) {
        p0.N = p1;
        return p1;
    }

    static void safedk_ax_b_206a97bd843f043bd27efdf70d7c7bfc(ax p0, af p1) {
        p0.b(p1);
    }

    static boolean safedk_ax_b_2e9a04d0e64949badf79e1e072e02a25(ax p0, boolean p1) {
        p0.D = p1;
        return p1;
    }

    static int safedk_ax_b_95b276678ac0cd78e9d2042733cde719(ax p0) {
        return p0.o;
    }

    static double safedk_ax_b_eaae8aff3ed4b44581d5c02c940d5ee5(ax p0, double p1) {
        p0.t = p1;
        return p1;
    }

    static void safedk_ax_c_0c4cd5f05e3800dd9237e427048fcf82(ax p0, af p1) {
        p0.c(p1);
    }

    static String safedk_ax_c_2000f928bd921b199b54630e407fdefc(ax p0) {
        return p0.G;
    }

    static boolean safedk_ax_c_838aacf73ce45e0df707f710da6ca8ec(ax p0, boolean p1) {
        p0.w = p1;
        return p1;
    }

    static boolean safedk_ax_d_4af452df65c8f9165c91e163e62655be(ax p0, af p1) {
        return p0.e(p1);
    }

    static boolean safedk_ax_d_562a356cc783638e2fb13f0fd1682ee2(ax p0) {
        return p0.v;
    }

    static boolean safedk_ax_e_abbe8e31a8e7b1352a6a30aa6423fbaa(ax p0, af p1) {
        return p0.d(p1);
    }

    static boolean safedk_ax_e_ced199c664cb380ddeaa5804f65d86bf(ax p0) {
        return p0.y;
    }

    static boolean safedk_ax_f_98fecd7d9ac82f40789dc0881b434686(ax p0) {
        return p0.A;
    }

    static af safedk_ax_f_e74cc24d24ee9f62d370fc6af6e1e874(ax p0, af p1) {
        p0.S = p1;
        return p1;
    }

    static MediaPlayer safedk_ax_g_ecec0e3ceb9c02f34f761531e66203bc(ax p0) {
        return p0.P;
    }

    static long safedk_ax_h_fd26cbf166b3a6b75c5382bafe365fff(ax p0) {
        return p0.u;
    }

    static boolean safedk_ax_i_c1b61dda0fbf35a2486c9cca7fc509fe(ax p0) {
        return p0.D;
    }

    static double safedk_ax_j_f69965478fda1b58a00efdb75cd5968e(ax p0) {
        return p0.s;
    }

    static void safedk_ax_k_58b83683de7dd49a31c6c797a4824100(ax p0) {
        p0.k();
    }

    static boolean safedk_ax_l_a2e0326ee0cb59156b30d25b68de19fa(ax p0) {
        return p0.C;
    }

    static boolean safedk_ax_m_cda97d27aab4e01d476af3d55c0582e2(ax p0) {
        return p0.x;
    }

    static JSONObject safedk_ax_n_9750558cd1e4f041545f122ab476231e(ax p0) {
        return p0.Q;
    }

    static c safedk_ax_o_84fd832c83a796f2d1d1594ec8322e0f(ax p0) {
        return p0.J;
    }

    static double safedk_ax_p_72c3f86296ff2ebbd925fd29b084a983(ax p0) {
        return p0.t;
    }

    static boolean safedk_ax_q_96cdbad2f09de6511e1826aa97ebdf0f(ax p0) {
        return p0.w;
    }

    static float safedk_ax_r_ba175129f532360ec16229c8a7d5cc77(ax p0) {
        return p0.c;
    }

    static a safedk_ax_s_846198aa9f578b86d83064368f9e8039(ax p0) {
        return p0.N;
    }

    static RectF safedk_ax_t_79e87a475102608f800bde113664f3e0(ax p0) {
        return p0.M;
    }

    static float safedk_ax_u_7a8c8a201d1f4ccfd89e6dcd2d17ec88(ax p0) {
        return p0.d;
    }

    static Paint safedk_ax_v_e6c2ff4f6238592a0f71ebc4dd5ec96a(ax p0) {
        return p0.i;
    }

    static int safedk_ax_w_c76f3f17417df4eed9696b3c5e467def(ax p0) {
        return p0.g;
    }

    static Paint safedk_ax_x_09d2788d94369a577ef36cb01048bf08(ax p0) {
        return p0.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ax(Context p1, af p2, int p3, c p4, StartTimeStats p5) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/ax;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1);
        this.h = true;
        this.i = new Paint();
        this.j = new Paint(1);
        this.M = new RectF();
        this.Q = y.a();
        this.R = Executors.newSingleThreadExecutor();
        this.J = p4;
        this.I = p2;
        this.o = p3;
        setSurfaceTextureListener(this);
    }

    void safedk_ax_a_e8052f6b50980300160954a0ccc554fd() {
        if (this.L != null) {
            this.A = true;
        }
        this.R.shutdown();
    }

    void safedk_ax_b_0c30945c641f4120828671d082aabcc2() {
        Activity activityC;
        JSONObject jSONObjectC = this.I.c();
        this.G = y.b(jSONObjectC, "ad_session_id");
        this.k = y.c(jSONObjectC, "x");
        this.l = y.c(jSONObjectC, "y");
        this.m = y.c(jSONObjectC, "width");
        this.n = y.c(jSONObjectC, "height");
        this.C = y.d(jSONObjectC, "enable_timer");
        this.E = y.d(jSONObjectC, "enable_progress");
        this.F = y.b(jSONObjectC, "filepath");
        this.p = y.c(jSONObjectC, "video_width");
        this.q = y.c(jSONObjectC, "video_height");
        this.f = com.adcolony.sdk.a.a().c.o();
        new aa.a().a("Original video dimensions = ").a(this.p).a("x").a(this.q).a(aa.b);
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.m, this.n);
        layoutParams.setMargins(this.k, this.l, 0, 0);
        layoutParams.gravity = 0;
        c cVar = this.J;
        if (this != null) {
            cVar.addView(this, layoutParams);
        }
        if (this.E && (activityC = com.adcolony.sdk.a.c()) != null) {
            this.O = new ProgressBar(activityC);
            c cVar2 = this.J;
            ProgressBar progressBar = this.O;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (this.f * 100.0f), (int) (this.f * 100.0f), 17);
            if (progressBar != null) {
                cVar2.addView(progressBar, layoutParams2);
            }
        }
        this.P = new MediaPlayer();
        this.z = false;
        try {
            if (!this.F.startsWith(Constants.HTTP)) {
                this.H = AdColonyFilesBridge.fileInputStreamCtor(this.F);
                this.P.setDataSource(this.H.getFD());
            } else {
                this.B = true;
                this.P.setDataSource(this.F);
            }
            this.P.setOnErrorListener(this);
            this.P.setOnPreparedListener(this);
            this.P.setOnCompletionListener(this);
            this.P.prepareAsync();
        } catch (IOException e) {
            new aa.a().a("Failed to create/prepare MediaPlayer: ").a(e.toString()).a(aa.g);
            k();
        }
        this.J.n().add(com.adcolony.sdk.a.a("VideoView.play", new ah() { // from class: com.adcolony.sdk.ax.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ax.a(ax.this, afVar)) {
                    ax.this.e();
                }
            }
        }, true));
        this.J.n().add(com.adcolony.sdk.a.a("VideoView.set_bounds", new ah() { // from class: com.adcolony.sdk.ax.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ax.a(ax.this, afVar)) {
                    ax.b(ax.this, afVar);
                }
            }
        }, true));
        this.J.n().add(com.adcolony.sdk.a.a("VideoView.set_visible", new ah() { // from class: com.adcolony.sdk.ax.3
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ax.a(ax.this, afVar)) {
                    ax.c(ax.this, afVar);
                }
            }
        }, true));
        this.J.n().add(com.adcolony.sdk.a.a("VideoView.pause", new ah() { // from class: com.adcolony.sdk.ax.4
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ax.a(ax.this, afVar)) {
                    ax.this.f();
                }
            }
        }, true));
        this.J.n().add(com.adcolony.sdk.a.a("VideoView.seek_to_time", new ah() { // from class: com.adcolony.sdk.ax.5
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ax.a(ax.this, afVar)) {
                    ax.d(ax.this, afVar);
                }
            }
        }, true));
        this.J.n().add(com.adcolony.sdk.a.a("VideoView.set_volume", new ah() { // from class: com.adcolony.sdk.ax.6
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (ax.a(ax.this, afVar)) {
                    ax.e(ax.this, afVar);
                }
            }
        }, true));
        this.J.o().add("VideoView.play");
        this.J.o().add("VideoView.set_bounds");
        this.J.o().add("VideoView.set_visible");
        this.J.o().add("VideoView.pause");
        this.J.o().add("VideoView.seek_to_time");
        this.J.o().add("VideoView.set_volume");
    }

    private boolean safedk_ax_a_d09298c29e33d5c6e3caa8a14d022dca(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.o && y.c(jSONObjectC, "container_id") == this.J.d() && y.b(jSONObjectC, "ad_session_id").equals(this.J.b());
    }

    public void safedk_ax_onSurfaceTextureAvailable_47692d04a042e61b8d2e9d1e9fe18659(SurfaceTexture p0, int p1, int p2) {
        if (p0 == null || this.A) {
            new aa.a().a("Null texture provided by system's onSurfaceTextureAvailable or ").a("MediaPlayer has been destroyed.").a(aa.h);
            return;
        }
        this.K = new Surface(p0);
        try {
            this.P.setSurface(this.K);
        } catch (IllegalStateException e) {
            new aa.a().a("IllegalStateException thrown when calling MediaPlayer.setSurface()").a(aa.g);
            k();
        }
        this.L = p0;
    }

    public void safedk_ax_onSurfaceTextureUpdated_520944acad28dd180df8f83f53e3a41c(SurfaceTexture p0) {
        this.L = p0;
    }

    public boolean safedk_ax_onSurfaceTextureDestroyed_483ceeeaaf2177164a5aada97fd23a8f(SurfaceTexture p0) {
        this.L = p0;
        if (!this.A) {
            return false;
        }
        p0.release();
        return true;
    }

    public void safedk_ax_onSurfaceTextureSizeChanged_10a5d4ede0876ecd51fc42f5f74837f6(SurfaceTexture p0, int p1, int p2) {
        this.L = p0;
    }

    public boolean safedk_ax_onTouchEvent_23c9f6c539c47f0bd4e11b3d79ad7ed2(MotionEvent p0) {
        l lVarA = com.adcolony.sdk.a.a();
        d dVarM = lVarA.m();
        int action = p0.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "view_id", this.o);
        y.a(jSONObjectA, "ad_session_id", this.G);
        y.b(jSONObjectA, "container_x", this.k + x);
        y.b(jSONObjectA, "container_y", this.l + y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.J.d());
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.J.c(), jSONObjectA).b();
                break;
            case 1:
                if (!this.J.r()) {
                    lVarA.a(dVarM.f().get(this.G));
                }
                new af("AdContainer.on_touch_ended", this.J.c(), jSONObjectA).b();
                break;
            case 2:
                new af("AdContainer.on_touch_moved", this.J.c(), jSONObjectA).b();
                break;
            case 3:
                new af("AdContainer.on_touch_cancelled", this.J.c(), jSONObjectA).b();
                break;
            case 5:
                int action2 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action2)) + this.k);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action2)) + this.l);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action2));
                new af("AdContainer.on_touch_began", this.J.c(), jSONObjectA).b();
                break;
            case 6:
                int action3 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action3)) + this.k);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action3)) + this.l);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                if (!this.J.r()) {
                    lVarA.a(dVarM.f().get(this.G));
                }
                new af("AdContainer.on_touch_ended", this.J.c(), jSONObjectA).b();
                break;
        }
        return true;
    }

    public void safedk_ax_onMeasure_a6a0a0da878eb4d43eb8b69e03088080(int p0, int p1) {
        double d = ((double) this.m) / ((double) this.p);
        double d2 = ((double) this.n) / ((double) this.q);
        if (d <= d2) {
            d2 = d;
        }
        int i = (int) (((double) this.p) * d2);
        int i2 = (int) (d2 * ((double) this.q));
        new aa.a().a("setMeasuredDimension to ").a(i).a(" by ").a(i2).a(aa.d);
        setMeasuredDimension(i, i2);
        if (this.B) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            layoutParams.gravity = 17;
            layoutParams.setMargins(0, 0, 0, 0);
            setLayoutParams(layoutParams);
        }
    }

    private void safedk_ax_k_830eae39fbf742d86167a15cf1e05188() {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.G);
        new af("AdSession.on_error", this.J.c(), jSONObjectA).b();
        this.v = true;
    }

    public boolean safedk_ax_onError_32c2d9c5295311276dd1aa9f2daa322e(MediaPlayer p0, int p1, int p2) {
        k();
        new aa.a().a("MediaPlayer error: " + p1 + "," + p2).a(aa.g);
        return true;
    }

    public void safedk_ax_onPrepared_f903e9e885c16e2bba77c781753e1198(MediaPlayer p0) {
        this.z = true;
        if (this.E) {
            this.J.removeView(this.O);
        }
        if (this.B) {
            this.p = p0.getVideoWidth();
            this.q = p0.getVideoHeight();
            onMeasure(this.p, this.q);
            new aa.a().a("MediaPlayer getVideoWidth = ").a(p0.getVideoWidth()).a(aa.d);
            new aa.a().a("MediaPlayer getVideoHeight = ").a(p0.getVideoHeight()).a(aa.d);
        }
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "id", this.o);
        y.b(jSONObjectA, "container_id", this.J.d());
        y.a(jSONObjectA, "ad_session_id", this.G);
        new aa.a().a("ADCVideoView is prepared").a(aa.b);
        new af("VideoView.on_ready", this.J.c(), jSONObjectA).b();
    }

    public void safedk_ax_onCompletion_a54ee7bc7254ca42088dabdfe03c7c89(MediaPlayer p0) {
        this.v = true;
        this.s = this.t;
        y.b(this.Q, "id", this.o);
        y.b(this.Q, "container_id", this.J.d());
        y.a(this.Q, "ad_session_id", this.G);
        y.a(this.Q, "elapsed", this.s);
        y.a(this.Q, "duration", this.t);
        new af("VideoView.on_progress", this.J.c(), this.Q).b();
    }

    public void safedk_ax_onSeekComplete_2cf7c0410f58f330ebb36b516e6bc475(MediaPlayer p0) {
        if (this.R != null && !this.R.isShutdown()) {
            try {
                this.R.submit(new Runnable() { // from class: com.adcolony.sdk.ax.7
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(150L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        if (ax.a(ax.this) != null) {
                            JSONObject jSONObjectA = y.a();
                            y.b(jSONObjectA, "id", ax.b(ax.this));
                            y.a(jSONObjectA, "ad_session_id", ax.c(ax.this));
                            y.a(jSONObjectA, "success", true);
                            ax.a(ax.this).a(jSONObjectA).b();
                            ax.f(ax.this, null);
                        }
                    }
                });
            } catch (RejectedExecutionException e) {
                k();
            }
        }
    }

    private void safedk_ax_l_184d88bde663aff56556fe070b53f5dc() {
        try {
            this.R.submit(new Runnable() { // from class: com.adcolony.sdk.ax.8
                @Override // java.lang.Runnable
                public void run() {
                    ax.a(ax.this, 0L);
                    while (!ax.d(ax.this) && !ax.e(ax.this) && com.adcolony.sdk.a.d()) {
                        Activity activityC = com.adcolony.sdk.a.c();
                        if (!ax.d(ax.this) && !ax.f(ax.this) && activityC != null) {
                            if (ax.g(ax.this).isPlaying()) {
                                if (ax.h(ax.this) == 0 && com.adcolony.sdk.a.b) {
                                    ax.a(ax.this, System.currentTimeMillis());
                                }
                                ax.a(ax.this, true);
                                ax.a(ax.this, ((double) ax.g(ax.this).getCurrentPosition()) / 1000.0d);
                                ax.b(ax.this, ((double) ax.g(ax.this).getDuration()) / 1000.0d);
                                if (System.currentTimeMillis() - ax.h(ax.this) > 1000 && !ax.i(ax.this) && com.adcolony.sdk.a.b) {
                                    if (ax.j(ax.this) == 0.0d) {
                                        new aa.a().a("getCurrentPosition() not working, firing ").a("AdSession.on_error").a(aa.h);
                                        ax.k(ax.this);
                                    } else {
                                        ax.b(ax.this, true);
                                    }
                                }
                                if (ax.l(ax.this)) {
                                    ax.this.c();
                                }
                            }
                            if (ax.m(ax.this) && !ax.d(ax.this) && !ax.e(ax.this)) {
                                y.b(ax.n(ax.this), "id", ax.b(ax.this));
                                y.b(ax.n(ax.this), "container_id", ax.o(ax.this).d());
                                y.a(ax.n(ax.this), "ad_session_id", ax.c(ax.this));
                                y.a(ax.n(ax.this), "elapsed", ax.j(ax.this));
                                y.a(ax.n(ax.this), "duration", ax.p(ax.this));
                                new af("VideoView.on_progress", ax.o(ax.this).c(), ax.n(ax.this)).b();
                            }
                            if (ax.q(ax.this) || activityC.isFinishing()) {
                                ax.c(ax.this, false);
                                ax.this.d();
                                return;
                            } else {
                                try {
                                    Thread.sleep(50L);
                                } catch (InterruptedException e) {
                                    ax.k(ax.this);
                                    new aa.a().a("InterruptedException in ADCVideoView's update thread.").a(aa.g);
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    if (ax.q(ax.this)) {
                        ax.this.d();
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            k();
        }
    }

    void safedk_ax_c_29869acdd40ae6ce3fec979b68a436c4() {
        if (this.h) {
            this.e = (float) (360.0d / this.t);
            this.j.setColor(-3355444);
            this.j.setShadowLayer((int) (this.f * 2.0f), 0.0f, 0.0f, -16777216);
            this.j.setTextAlign(Paint.Align.CENTER);
            this.j.setLinearText(true);
            this.j.setTextSize(12.0f * this.f);
            this.i.setStyle(Paint.Style.STROKE);
            float f = this.f * 2.0f <= 6.0f ? this.f * 2.0f : 6.0f;
            this.i.setStrokeWidth(f >= 4.0f ? f : 4.0f);
            this.i.setShadowLayer((int) (this.f * 3.0f), 0.0f, 0.0f, -16777216);
            this.i.setColor(-3355444);
            Rect rect = new Rect();
            this.j.getTextBounds("0123456789", 0, 9, rect);
            this.c = rect.height();
            final Activity activityC = com.adcolony.sdk.a.c();
            if (activityC != null) {
                aw.a(new Runnable() { // from class: com.adcolony.sdk.ax.9
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.a(ax.this, new a(ax.this, activityC));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (ax.r(ax.this) * 4.0f), (int) (ax.r(ax.this) * 4.0f));
                        layoutParams.setMargins(0, ax.o(ax.this).p() - ((int) (ax.r(ax.this) * 4.0f)), 0, 0);
                        layoutParams.gravity = 0;
                        c cVarO = ax.o(ax.this);
                        a aVarS = ax.s(ax.this);
                        if (aVarS != null) {
                            cVarO.addView(aVarS, layoutParams);
                        }
                    }
                });
            }
            this.h = false;
        }
        this.g = (int) (this.t - this.s);
        this.a = (int) this.c;
        this.b = (int) (this.c * 3.0f);
        this.M.set(this.a - (this.c / 2.0f), this.b - (this.c * 2.0f), this.a + (this.c * 2.0f), this.b + (this.c / 2.0f));
        this.d = (float) (((double) this.e) * (this.t - this.s));
    }

    void safedk_ax_d_813ac271f12361a2b36a18e2f19a06c6() {
        new aa.a().a("MediaPlayer stopped and released.").a(aa.d);
        try {
            if (!this.v && this.z && this.P.isPlaying()) {
                this.P.stop();
            }
        } catch (IllegalStateException e) {
            new aa.a().a("Caught IllegalStateException when calling stop on MediaPlayer").a(aa.f);
        }
        if (this.O != null) {
            this.J.removeView(this.O);
        }
        this.v = true;
        this.z = false;
        this.P.release();
    }

    private void safedk_ax_b_23b1c78bfda75827e4f5297bd02ba60a(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.k = y.c(jSONObjectC, "x");
        this.l = y.c(jSONObjectC, "y");
        this.m = y.c(jSONObjectC, "width");
        this.n = y.c(jSONObjectC, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.k, this.l, 0, 0);
        layoutParams.width = this.m;
        layoutParams.height = this.n;
        setLayoutParams(layoutParams);
        if (this.C && this.N != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (this.c * 4.0f), (int) (this.c * 4.0f));
            layoutParams2.setMargins(0, this.J.p() - ((int) (this.c * 4.0f)), 0, 0);
            layoutParams2.gravity = 0;
            this.N.setLayoutParams(layoutParams2);
        }
    }

    private void safedk_ax_c_0971d54f07ddba29cd6e2ec8499fb78d(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
            if (this.C && this.N != null) {
                this.N.setVisibility(0);
                return;
            }
            return;
        }
        setVisibility(4);
        if (this.C && this.N != null) {
            this.N.setVisibility(4);
        }
    }

    private boolean safedk_ax_d_b5124b5470fe62007279068f61d4eff5(af p0) {
        if (!this.z) {
            return false;
        }
        float fE = (float) y.e(p0.c(), "volume");
        AdColonyInterstitial adColonyInterstitialU = com.adcolony.sdk.a.a().u();
        if (adColonyInterstitialU != null) {
            adColonyInterstitialU.b(((double) fE) <= 0.0d);
        }
        this.P.setVolume(fE, fE);
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "success", true);
        p0.a(jSONObjectA).b();
        return true;
    }

    boolean safedk_ax_e_cd9cb19ced1e92937bf42967b5718fde() {
        if (!this.z) {
            return false;
        }
        if (!this.y && com.adcolony.sdk.a.b) {
            this.P.start();
            l();
            new aa.a().a("MediaPlayer is prepared - ADCVideoView play() called.").a(aa.b);
        } else if (!this.v && com.adcolony.sdk.a.b) {
            this.P.start();
            this.y = false;
            if (!this.R.isShutdown()) {
                l();
            }
            if (this.N != null) {
                this.N.invalidate();
            }
        }
        setWillNotDraw(false);
        return true;
    }

    boolean safedk_ax_f_b20e41d4a7ddbe0fd0c010bc07c60501() {
        if (!this.z) {
            new aa.a().a("ADCVideoView pause() called while MediaPlayer is not prepared.").a(aa.f);
            return false;
        }
        if (!this.x) {
            new aa.a().a("Ignoring ADCVideoView pause due to invalid MediaPlayer state.").a(aa.d);
            return false;
        }
        this.r = this.P.getCurrentPosition();
        this.t = this.P.getDuration();
        this.P.pause();
        this.y = true;
        new aa.a().a("Video view paused").a(aa.b);
        return true;
    }

    private boolean safedk_ax_e_b82370cf05788ed8c3be30b586337723(af p0) {
        if (!this.z) {
            return false;
        }
        if (this.v) {
            this.v = false;
        }
        this.S = p0;
        int iC = y.c(p0.c(), "time");
        int duration = this.P.getDuration() / 1000;
        this.P.setOnSeekCompleteListener(this);
        this.P.seekTo(iC * 1000);
        if (duration == iC) {
            this.v = true;
        }
        return true;
    }

    void safedk_ax_g_d47efb23658008a103155aefde7852d0() {
        this.w = true;
    }

    boolean safedk_ax_h_f5d2c0d8f11df20f0f3caf042639d0d3() {
        return this.P != null;
    }

    MediaPlayer safedk_ax_i_5768c0bbbcc44c93eb52819175617cc7() {
        return this.P;
    }

    boolean safedk_ax_j_023d0653e7d58e0fe73efa64331536af() {
        return this.v;
    }

    private class a extends View {
        final /* synthetic */ ax a;

        /* JADX WARN: Illegal instructions before constructor call */
        a(ax axVar, Context context) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax$a;-><init>(Lcom/adcolony/sdk/ax;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(axVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax$a;-><init>(Lcom/adcolony/sdk/ax;Landroid/content/Context;)V");
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax$a;->onDraw(Landroid/graphics/Canvas;)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                super.onDraw(canvas);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ax$a;->onDraw(Landroid/graphics/Canvas;)V");
            safedk_ax$a_onDraw_eb143de63a3e2da92436d6a516d6d5ff(canvas);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ax$a;->onDraw(Landroid/graphics/Canvas;)V");
        }

        @Override // android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(ax p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ax$a;-><init>(Lcom/adcolony/sdk/ax;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/ax$a;-><init>(Lcom/adcolony/sdk/ax;Landroid/content/Context;)V")) {
                this.a = p1;
                return;
            }
            this.a = p1;
            super(p2);
            setWillNotDraw(false);
            try {
                getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
            } catch (Exception e) {
            }
        }

        public void safedk_ax$a_onDraw_eb143de63a3e2da92436d6a516d6d5ff(Canvas p0) {
            super.onDraw(p0);
            p0.drawArc(ax.t(this.a), 270.0f, ax.u(this.a), false, ax.v(this.a));
            p0.drawText("" + ax.w(this.a), ax.t(this.a).centerX(), (float) (((double) ax.t(this.a).centerY()) + (((double) ax.x(this.a).getFontMetrics().bottom) * 1.35d)), ax.x(this.a));
            invalidate();
        }
    }
}
