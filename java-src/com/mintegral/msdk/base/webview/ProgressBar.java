package com.mintegral.msdk.base.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class ProgressBar extends View implements a {
    Runnable a;
    private Rect b;
    private float c;
    private float d;
    private long e;
    private float f;
    private boolean g;
    private float h;
    private float i;
    private float j;
    private long k;
    private int l;
    private int m;
    private int n;
    private int o;
    private long p;
    private Drawable q;
    private Drawable r;
    private Drawable s;
    private Drawable t;
    private boolean u;
    private a.InterfaceC0113a v;
    private Handler w;
    private boolean x;
    private boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    public ProgressBar(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProgressBar(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->draw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.draw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->draw(Landroid/graphics/Canvas;)V");
        safedk_ProgressBar_draw_6bce464ed0ce50adf5b8979bfaca210a(canvas);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->draw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->getDrawingCache(Z)Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.getDrawingCache(z);
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->getDrawingCache(Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapSafedk_ProgressBar_getDrawingCache_3608ea4bfa46ba143c9f372cb0335353 = safedk_ProgressBar_getDrawingCache_3608ea4bfa46ba143c9f372cb0335353(z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->getDrawingCache(Z)Landroid/graphics/Bitmap;");
        return bitmapSafedk_ProgressBar_getDrawingCache_3608ea4bfa46ba143c9f372cb0335353;
    }

    public float getProgress() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->getProgress()F");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->getProgress()F");
        float fSafedk_ProgressBar_getProgress_0c3e67d36566e874a7fd796bce2dd7a6 = safedk_ProgressBar_getProgress_0c3e67d36566e874a7fd796bce2dd7a6();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->getProgress()F");
        return fSafedk_ProgressBar_getProgress_0c3e67d36566e874a7fd796bce2dd7a6;
    }

    public void initResource(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->initResource(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->initResource(Z)V");
            safedk_ProgressBar_initResource_347e5ebfc5eeaeb7670b216ee960aa82(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->initResource(Z)V");
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->onLayout(ZIIII)V");
        safedk_ProgressBar_onLayout_0c154954de452398dc3abecb18e72901(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->onLayout(ZIIII)V");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->onMeasure(II)V");
            safedk_ProgressBar_onMeasure_0349ec39b701366cb452382ff06f053b(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onSizeChanged(i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->onSizeChanged(IIII)V");
        safedk_ProgressBar_onSizeChanged_11e386e3097697cb708c42c76dbd2d58(i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->onSizeChanged(IIII)V");
    }

    public void onThemeChange() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->onThemeChange()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->onThemeChange()V");
            safedk_ProgressBar_onThemeChange_32701e6fc911d8d1cdc9cd1df074d4fe();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->onThemeChange()V");
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->onWindowFocusChanged(Z)V");
        safedk_ProgressBar_onWindowFocusChanged_6774a373116e9f5f48a4bc885c32a8eb(z);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->onWindowFocusChanged(Z)V");
    }

    public void setPaused(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->setPaused(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->setPaused(Z)V");
            safedk_ProgressBar_setPaused_d84dec70a4ecf8ca24f8927ffcf3d532(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->setPaused(Z)V");
        }
    }

    public void setProgress(float f, boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgress(FZ)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgress(FZ)V");
            safedk_ProgressBar_setProgress_5529f99bc61688c7bfcdba2c68293c84(f, z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgress(FZ)V");
        }
    }

    public void setProgressBarListener(a.InterfaceC0113a interfaceC0113a) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgressBarListener(Lcom/mintegral/msdk/base/webview/a$a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgressBarListener(Lcom/mintegral/msdk/base/webview/a$a;)V");
            safedk_ProgressBar_setProgressBarListener_9dca75eb1fa26e172b6048f22db09066(interfaceC0113a);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgressBarListener(Lcom/mintegral/msdk/base/webview/a$a;)V");
        }
    }

    public void setProgressState(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgressState(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgressState(I)V");
            safedk_ProgressBar_setProgressState_acc90a7b4dfa32d2bcb7bdb8bc9d91ef(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->setProgressState(I)V");
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->setVisibility(I)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.setVisibility(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->setVisibility(I)V");
        safedk_ProgressBar_setVisibility_2f95e3eac14175984d8527d9da281564(i);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->setVisibility(I)V");
    }

    public void setVisible(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->setVisible(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->setVisible(Z)V");
            safedk_ProgressBar_setVisible_fc411be56f3ecc9884dc116dc392e27f(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->setVisible(Z)V");
        }
    }

    public void startEndAnimation() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;->startEndAnimation()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ProgressBar;->startEndAnimation()V");
            safedk_ProgressBar_startEndAnimation_2527d0ae1d19cf2d22c57740d8e39572();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ProgressBar;->startEndAnimation()V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ProgressBar(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = new Rect();
        this.d = 0.95f;
        this.p = 25L;
        this.u = false;
        this.w = new Handler(Looper.getMainLooper());
        this.a = new Runnable() { // from class: com.mintegral.msdk.base.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.y = false;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ProgressBar(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.b = new Rect();
        this.d = 0.95f;
        this.p = 25L;
        this.u = false;
        this.w = new Handler(Looper.getMainLooper());
        this.a = new Runnable() { // from class: com.mintegral.msdk.base.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.y = false;
        setWillNotDraw(false);
    }

    public Bitmap safedk_ProgressBar_getDrawingCache_3608ea4bfa46ba143c9f372cb0335353(boolean p0) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01b7  */
    public void safedk_ProgressBar_draw_6bce464ed0ce50adf5b8979bfaca210a(Canvas p0) {
        float f;
        if (!this.u) {
            this.u = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.y ? 0L : jCurrentTimeMillis - this.e;
        this.f = Math.abs(j / 1000.0f);
        this.e = jCurrentTimeMillis;
        this.k = j + this.k;
        if (this.g) {
            if (this.x) {
                f = 1.0f;
            } else {
                f = 0.4f;
            }
        } else if (this.k >= 2000) {
            f = 0.05f;
        } else if (this.n == 1) {
            f = this.x ? 1.0f : 0.4f;
        } else if (this.m == 1) {
            if (this.x) {
                f = 0.4f;
            } else {
                f = 0.2f;
            }
        } else {
            f = this.x ? 0.2f : 0.05f;
        }
        this.j = f;
        this.i += this.j * this.f;
        if (!this.g && this.i > this.d) {
            this.i = this.d;
        }
        this.b.right = (int) (this.i * this.c);
        this.w.removeCallbacksAndMessages(null);
        this.w.postDelayed(this.a, this.p);
        super.draw(p0);
        float f2 = this.f;
        if (this.g) {
            int i = (int) ((1.0f - (this.h / (0.5f * this.c))) * 255.0f);
            if (i < 0) {
                i = 0;
            }
            if (this.h > 0.5f * this.c) {
                setVisible(false);
            }
            if (this.r != null) {
                this.r.setAlpha(i);
            }
            if (this.s != null) {
                this.s.setAlpha(i);
            }
            if (this.q != null) {
                this.q.setAlpha(i);
            }
            p0.save();
            p0.translate(this.h, 0.0f);
        }
        if (this.r != null && this.q != null) {
            this.r.setBounds(0, 0, (int) (this.b.width() - (this.q.getIntrinsicWidth() * 0.05f)), this.r.getIntrinsicHeight());
            this.r.draw(p0);
        }
        if (this.g && this.s != null && this.q != null) {
            int intrinsicWidth = this.s.getIntrinsicWidth();
            this.s.setBounds(0, 0, intrinsicWidth, this.s.getIntrinsicHeight());
            p0.save();
            p0.translate(-intrinsicWidth, 0.0f);
            this.s.draw(p0);
            p0.restore();
        }
        if (this.q != null) {
            p0.save();
            p0.translate(this.b.width() - getWidth(), 0.0f);
            this.q.draw(p0);
            p0.restore();
        }
        if (!this.g && Math.abs(this.i - this.d) < 1.0E-5f && this.t != null) {
            this.l = (int) (this.l + (f2 * 0.2f * this.c));
            if (this.l + this.t.getIntrinsicWidth() >= this.b.width()) {
                this.l = -this.t.getIntrinsicWidth();
            }
            p0.save();
            p0.translate(this.l, 0.0f);
            this.t.draw(p0);
            p0.restore();
        }
        if (!this.g) {
            return;
        }
        p0.restore();
    }

    public void safedk_ProgressBar_onThemeChange_32701e6fc911d8d1cdc9cd1df074d4fe() {
        if (this.u) {
            initResource(true);
        }
    }

    public void safedk_ProgressBar_initResource_347e5ebfc5eeaeb7670b216ee960aa82(boolean p0) {
        if (p0 || (this.t == null && this.q == null && this.r == null && this.s == null)) {
            this.t = getResources().getDrawable(getResources().getIdentifier("mintegral_cm_highlight", "drawable", com.mintegral.msdk.base.controller.a.d().a()));
            if (this.t != null) {
                this.t.setBounds(0, 0, this.t.getIntrinsicWidth(), this.t.getIntrinsicHeight());
            }
            this.q = getResources().getDrawable(getResources().getIdentifier("mintegral_cm_head", "drawable", com.mintegral.msdk.base.controller.a.d().a()));
            if (this.q != null) {
                this.q.setBounds(0, 0, this.q.getIntrinsicWidth(), this.q.getIntrinsicHeight());
            }
            this.r = getResources().getDrawable(getResources().getIdentifier("mintegral_cm_tail", "drawable", com.mintegral.msdk.base.controller.a.d().a()));
            this.s = getResources().getDrawable(getResources().getIdentifier("mintegral_cm_end_animation", "drawable", com.mintegral.msdk.base.controller.a.d().a()));
        }
    }

    protected void safedk_ProgressBar_onMeasure_0349ec39b701366cb452382ff06f053b(int p0, int p1) {
        super.onMeasure(p0, p1);
    }

    public void safedk_ProgressBar_onWindowFocusChanged_6774a373116e9f5f48a4bc885c32a8eb(boolean p0) {
        super.onWindowFocusChanged(p0);
        if (this.t != null) {
            this.t.setBounds(0, 0, (int) (((double) this.t.getIntrinsicWidth()) * 1.5d), getHeight());
        }
        if (this.q != null) {
            this.q.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    protected void safedk_ProgressBar_onLayout_0c154954de452398dc3abecb18e72901(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
    }

    public void safedk_ProgressBar_startEndAnimation_2527d0ae1d19cf2d22c57740d8e39572() {
        if (!this.g) {
            this.g = true;
            this.h = 0.0f;
        }
    }

    public void safedk_ProgressBar_setProgress_5529f99bc61688c7bfcdba2c68293c84(float p0, boolean p1) {
        if (p1 && p0 >= 1.0f) {
            startEndAnimation();
        }
    }

    public void safedk_ProgressBar_setVisible_fc411be56f3ecc9884dc116dc392e27f(boolean p0) {
        if (p0) {
            this.x = true;
            this.e = System.currentTimeMillis();
            this.f = 0.0f;
            this.k = 0L;
            this.g = false;
            this.h = 0.0f;
            this.i = 0.0f;
            this.c = getMeasuredWidth();
            this.y = false;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            if (this.t != null) {
                this.l = -this.t.getIntrinsicWidth();
            } else {
                this.l = 0;
            }
            if (this.r != null) {
                this.r.setAlpha(255);
            }
            if (this.s != null) {
                this.s.setAlpha(255);
            }
            if (this.q != null) {
                this.q.setAlpha(255);
            }
            setVisibility(0);
            invalidate();
            return;
        }
        setVisibility(4);
    }

    public float safedk_ProgressBar_getProgress_0c3e67d36566e874a7fd796bce2dd7a6() {
        return this.i;
    }

    public void safedk_ProgressBar_setProgressBarListener_9dca75eb1fa26e172b6048f22db09066(a.InterfaceC0113a p0) {
        this.v = p0;
    }

    public void safedk_ProgressBar_setVisibility_2f95e3eac14175984d8527d9da281564(int p0) {
        super.setVisibility(p0);
    }

    public void safedk_ProgressBar_setProgressState_acc90a7b4dfa32d2bcb7bdb8bc9d91ef(int p0) {
        switch (p0) {
            case 5:
                this.m = 1;
                this.n = 0;
                this.o = 0;
                this.k = 0L;
                break;
            case 6:
                this.n = 1;
                if (this.o == 1) {
                    startEndAnimation();
                }
                this.k = 0L;
                break;
            case 7:
                startEndAnimation();
                break;
            case 8:
                this.o = 1;
                if (this.n == 1) {
                    startEndAnimation();
                }
                break;
        }
    }

    protected void safedk_ProgressBar_onSizeChanged_11e386e3097697cb708c42c76dbd2d58(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.c = getMeasuredWidth();
    }

    public void safedk_ProgressBar_setPaused_d84dec70a4ecf8ca24f8927ffcf3d532(boolean p0) {
        this.y = p0;
        if (!p0) {
            this.e = System.currentTimeMillis();
        }
    }
}
