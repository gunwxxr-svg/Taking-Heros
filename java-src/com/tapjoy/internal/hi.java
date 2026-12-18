package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import com.safedk.android.utils.Logger;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class hi extends ImageView implements Runnable {
    private he a;
    private Bitmap b;
    private final Handler c;
    private boolean d;
    private boolean e;
    private boolean f;
    private Thread g;
    private b h;
    private long i;
    private a j;
    private final Runnable k;
    private final Runnable l;

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        Bitmap a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hi(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ Bitmap a(hi hiVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->a(Lcom/tapjoy/internal/hi;)Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->a(Lcom/tapjoy/internal/hi;)Landroid/graphics/Bitmap;");
        Bitmap bitmapSafedk_hi_a_2b9370f4062ff333be2faea741812a31 = safedk_hi_a_2b9370f4062ff333be2faea741812a31(hiVar);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->a(Lcom/tapjoy/internal/hi;)Landroid/graphics/Bitmap;");
        return bitmapSafedk_hi_a_2b9370f4062ff333be2faea741812a31;
    }

    static /* synthetic */ Bitmap b(hi hiVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->b(Lcom/tapjoy/internal/hi;)Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->b(Lcom/tapjoy/internal/hi;)Landroid/graphics/Bitmap;");
        Bitmap bitmapSafedk_hi_b_a779224a0d32adb818a53d78e01851ea = safedk_hi_b_a779224a0d32adb818a53d78e01851ea(hiVar);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->b(Lcom/tapjoy/internal/hi;)Landroid/graphics/Bitmap;");
        return bitmapSafedk_hi_b_a779224a0d32adb818a53d78e01851ea;
    }

    static /* synthetic */ he c(hi hiVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->c(Lcom/tapjoy/internal/hi;)Lcom/tapjoy/internal/he;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->c(Lcom/tapjoy/internal/hi;)Lcom/tapjoy/internal/he;");
        he heVarSafedk_hi_c_f89f9c4622879d29969edc69bf33d34b = safedk_hi_c_f89f9c4622879d29969edc69bf33d34b(hiVar);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->c(Lcom/tapjoy/internal/hi;)Lcom/tapjoy/internal/he;");
        return heVarSafedk_hi_c_f89f9c4622879d29969edc69bf33d34b;
    }

    static /* synthetic */ Thread d(hi hiVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->d(Lcom/tapjoy/internal/hi;)Ljava/lang/Thread;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return (Thread) DexBridge.generateEmptyObject("Ljava/lang/Thread;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->d(Lcom/tapjoy/internal/hi;)Ljava/lang/Thread;");
        Thread threadSafedk_hi_d_8204565d45863d9e9c1ca56d50913f19 = safedk_hi_d_8204565d45863d9e9c1ca56d50913f19(hiVar);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->d(Lcom/tapjoy/internal/hi;)Ljava/lang/Thread;");
        return threadSafedk_hi_d_8204565d45863d9e9c1ca56d50913f19;
    }

    private void d() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->d()V");
            safedk_hi_d_1cfdf19cf2922cb758d32336eb7ba49f();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->d()V");
        }
    }

    private void e() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->e()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->e()V");
            safedk_hi_e_793957b6381b73bfa010a90218006fd5();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->e()V");
        }
    }

    static /* synthetic */ boolean e(hi hiVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->e(Lcom/tapjoy/internal/hi;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->e(Lcom/tapjoy/internal/hi;)Z");
        boolean zSafedk_hi_e_95b319e3daa24dd65ffabf3d7d0c381f = safedk_hi_e_95b319e3daa24dd65ffabf3d7d0c381f(hiVar);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->e(Lcom/tapjoy/internal/hi;)Z");
        return zSafedk_hi_e_95b319e3daa24dd65ffabf3d7d0c381f;
    }

    public final void a() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->a()V");
            safedk_hi_a_dfc2fc80597087b744998b5352ca10f9();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->a()V");
        }
    }

    public final void a(hg hgVar, byte[] bArr) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->a(Lcom/tapjoy/internal/hg;[B)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->a(Lcom/tapjoy/internal/hg;[B)V");
            safedk_hi_a_4767491909d66e9872f4bb058438a782(hgVar, bArr);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->a(Lcom/tapjoy/internal/hg;[B)V");
        }
    }

    public final void b() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->b()V");
            safedk_hi_b_84233482fd552bdf8d6b354a28379bb1();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->b()V");
        }
    }

    public final void c() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->c()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->c()V");
            safedk_hi_c_e797cadfafe3b0911525106a90499c36();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->c()V");
        }
    }

    public final long getFramesDisplayDuration() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->getFramesDisplayDuration()J");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->getFramesDisplayDuration()J");
        long jSafedk_hi_getFramesDisplayDuration_984db1d3183b15c2f1d717968be819fc = safedk_hi_getFramesDisplayDuration_984db1d3183b15c2f1d717968be819fc();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->getFramesDisplayDuration()J");
        return jSafedk_hi_getFramesDisplayDuration_984db1d3183b15c2f1d717968be819fc;
    }

    public final int getGifHeight() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->getGifHeight()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->getGifHeight()I");
        int iSafedk_hi_getGifHeight_a82d77166498cca9144ffbf0dcdc3678 = safedk_hi_getGifHeight_a82d77166498cca9144ffbf0dcdc3678();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->getGifHeight()I");
        return iSafedk_hi_getGifHeight_a82d77166498cca9144ffbf0dcdc3678;
    }

    public final int getGifWidth() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->getGifWidth()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->getGifWidth()I");
        int iSafedk_hi_getGifWidth_ce7f0d591266c295e6f6820fdb58518a = safedk_hi_getGifWidth_ce7f0d591266c295e6f6820fdb58518a();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->getGifWidth()I");
        return iSafedk_hi_getGifWidth_ce7f0d591266c295e6f6820fdb58518a;
    }

    public final a getOnAnimationStop() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->getOnAnimationStop()Lcom/tapjoy/internal/hi$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->getOnAnimationStop()Lcom/tapjoy/internal/hi$a;");
        a aVarSafedk_hi_getOnAnimationStop_46da6bfed3c53b792d1d519469ba5644 = safedk_hi_getOnAnimationStop_46da6bfed3c53b792d1d519469ba5644();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->getOnAnimationStop()Lcom/tapjoy/internal/hi$a;");
        return aVarSafedk_hi_getOnAnimationStop_46da6bfed3c53b792d1d519469ba5644;
    }

    public final b getOnFrameAvailable() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->getOnFrameAvailable()Lcom/tapjoy/internal/hi$b;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->getOnFrameAvailable()Lcom/tapjoy/internal/hi$b;");
        b bVarSafedk_hi_getOnFrameAvailable_94467e3e0abc02caf539b3bf180ea8f5 = safedk_hi_getOnFrameAvailable_94467e3e0abc02caf539b3bf180ea8f5();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->getOnFrameAvailable()Lcom/tapjoy/internal/hi$b;");
        return bVarSafedk_hi_getOnFrameAvailable_94467e3e0abc02caf539b3bf180ea8f5;
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onDetachedFromWindow() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->onDetachedFromWindow()V");
        safedk_hi_onDetachedFromWindow_a1cb30981f885afaabd0ec12d6a18f84();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->onDetachedFromWindow()V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->run()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->run()V");
            safedk_hi_run_a704b273cb37421782488c21d9f53576();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->run()V");
        }
    }

    public final void setBytes(byte[] bytes) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->setBytes([B)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->setBytes([B)V");
            safedk_hi_setBytes_4e6638e54a006010d1f5ac84792d2bad(bytes);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->setBytes([B)V");
        }
    }

    public final void setFramesDisplayDuration(long framesDisplayDuration) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->setFramesDisplayDuration(J)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->setFramesDisplayDuration(J)V");
            safedk_hi_setFramesDisplayDuration_481ff2045f34f59abf35adbda2005d25(framesDisplayDuration);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->setFramesDisplayDuration(J)V");
        }
    }

    public final void setOnAnimationStop(a animationStop) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->setOnAnimationStop(Lcom/tapjoy/internal/hi$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->setOnAnimationStop(Lcom/tapjoy/internal/hi$a;)V");
            safedk_hi_setOnAnimationStop_a6bd0f08f496b622ea1c5903a39e7ca4(animationStop);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->setOnAnimationStop(Lcom/tapjoy/internal/hi$a;)V");
        }
    }

    public final void setOnFrameAvailable(b frameProcessor) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;->setOnFrameAvailable(Lcom/tapjoy/internal/hi$b;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hi;->setOnFrameAvailable(Lcom/tapjoy/internal/hi$b;)V");
            safedk_hi_setOnFrameAvailable_12168742b59ad9048e992973f056e648(frameProcessor);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hi;->setOnFrameAvailable(Lcom/tapjoy/internal/hi$b;)V");
        }
    }

    static Bitmap safedk_hi_a_2b9370f4062ff333be2faea741812a31(hi p0) {
        return p0.b;
    }

    static Bitmap safedk_hi_b_a779224a0d32adb818a53d78e01851ea(hi p0) {
        p0.b = null;
        return null;
    }

    static he safedk_hi_c_f89f9c4622879d29969edc69bf33d34b(hi p0) {
        p0.a = null;
        return null;
    }

    static Thread safedk_hi_d_8204565d45863d9e9c1ca56d50913f19(hi p0) {
        p0.g = null;
        return null;
    }

    static boolean safedk_hi_e_95b319e3daa24dd65ffabf3d7d0c381f(hi p0) {
        p0.f = false;
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private hi(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hi;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/hi;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.c = new Handler(Looper.getMainLooper());
        this.h = null;
        this.i = -1L;
        this.j = null;
        this.k = new Runnable() { // from class: com.tapjoy.internal.hi.1
            @Override // java.lang.Runnable
            public final void run() {
                if (hi.a(hi.this) != null && !hi.a(hi.this).isRecycled()) {
                    hi.this.setImageBitmap(hi.a(hi.this));
                }
            }
        };
        this.l = new Runnable() { // from class: com.tapjoy.internal.hi.2
            @Override // java.lang.Runnable
            public final void run() {
                hi.b(hi.this);
                hi.c(hi.this);
                hi.d(hi.this);
                hi.e(hi.this);
            }
        };
    }

    public void safedk_hi_a_4767491909d66e9872f4bb058438a782(hg p0, byte[] p1) {
        try {
            this.a = new he(new hj(), p0, ByteBuffer.wrap(p1));
            if (this.d) {
                e();
            } else {
                d();
            }
        } catch (Exception e) {
            this.a = null;
            new Object[1][0] = e;
        }
    }

    public void safedk_hi_setBytes_4e6638e54a006010d1f5ac84792d2bad(byte[] p0) {
        this.a = new he();
        try {
            this.a.a(p0);
            if (this.d) {
                e();
            } else {
                d();
            }
        } catch (Exception e) {
            this.a = null;
            new Object[1][0] = e;
        }
    }

    public long safedk_hi_getFramesDisplayDuration_984db1d3183b15c2f1d717968be819fc() {
        return this.i;
    }

    public void safedk_hi_setFramesDisplayDuration_481ff2045f34f59abf35adbda2005d25(long p0) {
        this.i = p0;
    }

    public void safedk_hi_a_dfc2fc80597087b744998b5352ca10f9() {
        this.d = true;
        e();
    }

    public void safedk_hi_b_84233482fd552bdf8d6b354a28379bb1() {
        this.d = false;
        if (this.g != null) {
            this.g.interrupt();
            this.g = null;
        }
    }

    private void safedk_hi_d_1cfdf19cf2922cb758d32336eb7ba49f() {
        boolean z;
        if (this.a.a != 0) {
            he heVar = this.a;
            if (-1 >= heVar.c.c) {
                z = false;
            } else {
                heVar.a = -1;
                z = true;
            }
            if (z && !this.d) {
                this.e = true;
                e();
            }
        }
    }

    public void safedk_hi_c_e797cadfafe3b0911525106a90499c36() {
        this.d = false;
        this.e = false;
        this.f = true;
        b();
        this.c.post(this.l);
    }

    public int safedk_hi_getGifWidth_ce7f0d591266c295e6f6820fdb58518a() {
        return this.a.c.f;
    }

    public int safedk_hi_getGifHeight_a82d77166498cca9144ffbf0dcdc3678() {
        return this.a.c.g;
    }

    public void safedk_hi_run_a704b273cb37421782488c21d9f53576() {
        boolean z;
        long jNanoTime;
        int i;
        do {
            if (!this.d && !this.e) {
                break;
            }
            he heVar = this.a;
            if (heVar.c.c <= 0) {
                z = false;
            } else {
                if (heVar.a == heVar.c.c - 1) {
                    heVar.b++;
                }
                if (heVar.c.m == -1 || heVar.b <= heVar.c.m) {
                    heVar.a = (heVar.a + 1) % heVar.c.c;
                    z = true;
                } else {
                    z = false;
                }
            }
            try {
                long jNanoTime2 = System.nanoTime();
                this.b = this.a.a();
                if (this.h != null) {
                    this.b = this.h.a();
                }
                jNanoTime = (System.nanoTime() - jNanoTime2) / 1000000;
                try {
                    this.c.post(this.k);
                } catch (ArrayIndexOutOfBoundsException e) {
                    e = e;
                    new Object[1][0] = e;
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    new Object[1][0] = e;
                }
            } catch (ArrayIndexOutOfBoundsException e3) {
                e = e3;
                jNanoTime = 0;
            } catch (IllegalArgumentException e4) {
                e = e4;
                jNanoTime = 0;
            }
            this.e = false;
            if (!this.d || !z) {
                this.d = false;
                break;
            }
            try {
                he heVar2 = this.a;
                if (heVar2.c.c <= 0 || heVar2.a < 0) {
                    i = 0;
                } else {
                    int i2 = heVar2.a;
                    i = (i2 < 0 || i2 >= heVar2.c.c) ? -1 : ((hf) heVar2.c.e.get(i2)).i;
                }
                int i3 = (int) (((long) i) - jNanoTime);
                if (i3 > 0) {
                    Thread.sleep(this.i > 0 ? this.i : i3);
                }
            } catch (InterruptedException e5) {
            }
        } while (this.d);
        if (this.f) {
            this.c.post(this.l);
        }
        this.g = null;
    }

    public b safedk_hi_getOnFrameAvailable_94467e3e0abc02caf539b3bf180ea8f5() {
        return this.h;
    }

    public void safedk_hi_setOnFrameAvailable_12168742b59ad9048e992973f056e648(b p0) {
        this.h = p0;
    }

    public a safedk_hi_getOnAnimationStop_46da6bfed3c53b792d1d519469ba5644() {
        return this.j;
    }

    public void safedk_hi_setOnAnimationStop_a6bd0f08f496b622ea1c5903a39e7ca4(a p0) {
        this.j = p0;
    }

    protected void safedk_hi_onDetachedFromWindow_a1cb30981f885afaabd0ec12d6a18f84() {
        super.onDetachedFromWindow();
        c();
    }

    private void safedk_hi_e_793957b6381b73bfa010a90218006fd5() {
        if ((this.d || this.e) && this.a != null && this.g == null) {
            this.g = new Thread(this);
            TapJoyThreadBridge.threadStart(this.g);
        }
    }
}
