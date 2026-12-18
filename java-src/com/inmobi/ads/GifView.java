package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Build;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class GifView extends View {
    ExecutorService a;
    Runnable b;
    a c;
    private Movie d;
    private long e;
    private int f;
    private float g;
    private float h;
    private float i;
    private int j;
    private int k;
    private volatile boolean l;
    private boolean m;

    /* JADX INFO: loaded from: classes4.dex */
    interface a {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GifView(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GifView(Context context, AttributeSet attributeSet) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GifView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ int a(GifView gifView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->a(Lcom/inmobi/ads/GifView;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->a(Lcom/inmobi/ads/GifView;)I");
        int iSafedk_GifView_a_52a4ff58f5d00601db1666690b250392 = safedk_GifView_a_52a4ff58f5d00601db1666690b250392(gifView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->a(Lcom/inmobi/ads/GifView;)I");
        return iSafedk_GifView_a_52a4ff58f5d00601db1666690b250392;
    }

    private void a() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->a()V");
            safedk_GifView_a_59dd1820048cad5de2ab77ce1ed17c36();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->a()V");
        }
    }

    private void a(Canvas canvas) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->a(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->a(Landroid/graphics/Canvas;)V");
            safedk_GifView_a_8d4c5dd5f9fd2376cfdc6e196865ae8a(canvas);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->a(Landroid/graphics/Canvas;)V");
        }
    }

    static /* synthetic */ Movie b(GifView gifView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->b(Lcom/inmobi/ads/GifView;)Landroid/graphics/Movie;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (Movie) DexBridge.generateEmptyObject("Landroid/graphics/Movie;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->b(Lcom/inmobi/ads/GifView;)Landroid/graphics/Movie;");
        Movie movieSafedk_GifView_b_80b723a65b20270f26a4d4f15ea03d12 = safedk_GifView_b_80b723a65b20270f26a4d4f15ea03d12(gifView);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->b(Lcom/inmobi/ads/GifView;)Landroid/graphics/Movie;");
        return movieSafedk_GifView_b_80b723a65b20270f26a4d4f15ea03d12;
    }

    @SuppressLint({"NewApi"})
    private void b() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->b()V");
            safedk_GifView_b_64d93eb9a217b416c7cba28d603b24e7();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->b()V");
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_GifView_onDraw_1032387fa9701a51d84e27daf46029c0(canvas);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->onLayout(ZIIII)V");
        safedk_GifView_onLayout_8d155482d7fb580f9b7d7c834ca59fd7(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->onLayout(ZIIII)V");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->onMeasure(II)V");
            safedk_GifView_onMeasure_ca620f0c497234eb5f155cbcb0c92cec(i, i2);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->onScreenStateChanged(I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onScreenStateChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->onScreenStateChanged(I)V");
        safedk_GifView_onScreenStateChanged_dea45090f872905da372b87d21004d08(i);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->onScreenStateChanged(I)V");
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(@NonNull View view, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_GifView_onVisibilityChanged_6b98d62f6417e500a43100b7778f8fa2(view, i);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->onWindowVisibilityChanged(I)V");
        safedk_GifView_onWindowVisibilityChanged_85fc0b84d6a5203acb75babe3542d7ec(i);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->onWindowVisibilityChanged(I)V");
    }

    public void setGifCallbacks(a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->setGifCallbacks(Lcom/inmobi/ads/GifView$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->setGifCallbacks(Lcom/inmobi/ads/GifView$a;)V");
            safedk_GifView_setGifCallbacks_ebbc32c2df46d668c30e2971843dc2a1(aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->setGifCallbacks(Lcom/inmobi/ads/GifView$a;)V");
        }
    }

    public void setMovie(Movie movie) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->setMovie(Landroid/graphics/Movie;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->setMovie(Landroid/graphics/Movie;)V");
            safedk_GifView_setMovie_2fbaab1e2e900f3ac0176643bc1d5014(movie);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->setMovie(Landroid/graphics/Movie;)V");
        }
    }

    public void setMovieTime(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->setMovieTime(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->setMovieTime(I)V");
            safedk_GifView_setMovieTime_b801d74bcd9c757177a275760f8e37c7(i);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->setMovieTime(I)V");
        }
    }

    public void setPaused(boolean z) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;->setPaused(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/GifView;->setPaused(Z)V");
            safedk_GifView_setPaused_a2cd570810cacca1971e024af9201ed5(z);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/GifView;->setPaused(Z)V");
        }
    }

    static int safedk_GifView_a_52a4ff58f5d00601db1666690b250392(GifView p0) {
        return p0.f;
    }

    static Movie safedk_GifView_b_80b723a65b20270f26a4d4f15ea03d12(GifView p0) {
        return p0.d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private GifView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GifView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.f = 0;
        this.l = false;
        this.m = true;
        setLayerType(1, null);
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GifView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/GifView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.f = 0;
        this.l = false;
        this.m = true;
        setLayerType(1, null);
        a();
    }

    private void safedk_GifView_a_59dd1820048cad5de2ab77ce1ed17c36() {
        this.a = Executors.newSingleThreadExecutor();
        this.b = new Runnable() { // from class: com.inmobi.ads.GifView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (GifView.a(GifView.this) + 20 >= GifView.b(GifView.this).duration()) {
                    GifView.this.c.a();
                }
            }
        };
    }

    public void safedk_GifView_setGifCallbacks_ebbc32c2df46d668c30e2971843dc2a1(a p0) {
        this.c = p0;
    }

    public void safedk_GifView_setMovie_2fbaab1e2e900f3ac0176643bc1d5014(Movie p0) {
        this.d = p0;
        requestLayout();
    }

    public void safedk_GifView_setMovieTime_b801d74bcd9c757177a275760f8e37c7(int p0) {
        this.f = p0;
        invalidate();
    }

    public void safedk_GifView_setPaused_a2cd570810cacca1971e024af9201ed5(boolean p0) {
        this.l = p0;
        if (!p0) {
            this.e = SystemClock.uptimeMillis() - ((long) this.f);
        }
        invalidate();
    }

    protected void safedk_GifView_onMeasure_ca620f0c497234eb5f155cbcb0c92cec(int p0, int p1) {
        int size;
        int size2;
        if (this.d != null) {
            int iWidth = this.d.width();
            int iHeight = this.d.height();
            this.i = 1.0f / Math.max((View.MeasureSpec.getMode(p0) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(p0))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(p1) == 0 || iHeight <= (size = View.MeasureSpec.getSize(p1))) ? 1.0f : iHeight / size);
            this.j = (int) (iWidth * this.i);
            this.k = (int) (iHeight * this.i);
            setMeasuredDimension(this.j, this.k);
            return;
        }
        setMeasuredDimension(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
    }

    protected void safedk_GifView_onLayout_8d155482d7fb580f9b7d7c834ca59fd7(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        this.g = (getWidth() - this.j) / 2.0f;
        this.h = (getHeight() - this.k) / 2.0f;
        this.m = getVisibility() == 0;
    }

    protected void safedk_GifView_onDraw_1032387fa9701a51d84e27daf46029c0(Canvas p0) {
        if (this.d != null) {
            if (this.l) {
                a(p0);
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.e == 0) {
                this.e = jUptimeMillis;
            }
            int iDuration = this.d.duration();
            if (iDuration == 0) {
                iDuration = 1000;
            }
            this.f = (int) ((jUptimeMillis - this.e) % ((long) iDuration));
            a(p0);
            b();
        }
    }

    @SuppressLint({"NewApi"})
    private void safedk_GifView_b_64d93eb9a217b416c7cba28d603b24e7() {
        if (this.m) {
            if (Build.VERSION.SDK_INT >= 16) {
                postInvalidateOnAnimation();
            } else {
                invalidate();
            }
        }
    }

    private void safedk_GifView_a_8d4c5dd5f9fd2376cfdc6e196865ae8a(Canvas p0) {
        this.d.setTime(this.f);
        p0.save();
        p0.scale(this.i, this.i);
        this.d.draw(p0, this.g / this.i, this.h / this.i);
        p0.restore();
        inMobiThreadBridge.executorExecute(this.a, this.b);
    }

    @SuppressLint({"NewApi"})
    public void safedk_GifView_onScreenStateChanged_dea45090f872905da372b87d21004d08(int p0) {
        super.onScreenStateChanged(p0);
        this.m = p0 == 1;
        b();
    }

    @SuppressLint({"NewApi"})
    protected void safedk_GifView_onVisibilityChanged_6b98d62f6417e500a43100b7778f8fa2(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        this.m = p1 == 0;
        b();
    }

    protected void safedk_GifView_onWindowVisibilityChanged_85fc0b84d6a5203acb75babe3542d7ec(int p0) {
        super.onWindowVisibilityChanged(p0);
        this.m = p0 == 0;
        b();
    }
}
