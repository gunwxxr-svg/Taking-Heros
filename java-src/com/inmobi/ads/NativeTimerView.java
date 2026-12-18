package com.inmobi.ads;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class NativeTimerView extends View {
    long a;
    long b;
    ValueAnimator c;
    private Bitmap d;
    private Canvas e;
    private RectF f;
    private RectF g;
    private Rect h;
    private Paint i;
    private Paint j;
    private Paint k;
    private Paint l;
    private Paint m;
    private float n;
    private b o;

    /* JADX INFO: loaded from: classes.dex */
    interface b {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeTimerView(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeTimerView(Context context, AttributeSet attributeSet) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeTimerView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ void a(NativeTimerView nativeTimerView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->a(Lcom/inmobi/ads/NativeTimerView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->a(Lcom/inmobi/ads/NativeTimerView;)V");
            safedk_NativeTimerView_a_e9375668f88a65c0871a0c541182d42b(nativeTimerView);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->a(Lcom/inmobi/ads/NativeTimerView;)V");
        }
    }

    static /* synthetic */ void a(NativeTimerView nativeTimerView, float f) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->a(Lcom/inmobi/ads/NativeTimerView;F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->a(Lcom/inmobi/ads/NativeTimerView;F)V");
            safedk_NativeTimerView_a_5d3bd01a14e2abf7d4bfc9e78903752e(nativeTimerView, f);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->a(Lcom/inmobi/ads/NativeTimerView;F)V");
        }
    }

    private void b() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->b()V");
            safedk_NativeTimerView_b_d7b26146a6204c9a3e40fa9648e0d372();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->b()V");
        }
    }

    public final void a() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->a()V");
            safedk_NativeTimerView_a_4a7ebf5b49a9026ca1ec7360ec397d10();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->a()V");
        }
    }

    final void a(float f) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->a(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->a(F)V");
            safedk_NativeTimerView_a_12e6f53d4e8d8754ada74cddb547ffb0(f);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->a(F)V");
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_NativeTimerView_onDraw_46bc44db5c14e7a4c1543aa481106794(canvas);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->onMeasure(II)V");
            safedk_NativeTimerView_onMeasure_4bd0bd95ee4c6c12a751d14948fe2f59(i, i2);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onSizeChanged(i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->onSizeChanged(IIII)V");
        safedk_NativeTimerView_onSizeChanged_51140032d03603c7e1202135d5a61d0a(i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->onSizeChanged(IIII)V");
    }

    public void setTimerEventsListener(b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->setTimerEventsListener(Lcom/inmobi/ads/NativeTimerView$b;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->setTimerEventsListener(Lcom/inmobi/ads/NativeTimerView$b;)V");
            safedk_NativeTimerView_setTimerEventsListener_6ea45711a0a58532c723cb21b9d46d42(bVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->setTimerEventsListener(Lcom/inmobi/ads/NativeTimerView$b;)V");
        }
    }

    public void setTimerValue(long j) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;->setTimerValue(J)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTimerView;->setTimerValue(J)V");
            safedk_NativeTimerView_setTimerValue_46848fcae11043f574ce12c0ee4dd6b5(j);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTimerView;->setTimerValue(J)V");
        }
    }

    static void safedk_NativeTimerView_a_5d3bd01a14e2abf7d4bfc9e78903752e(NativeTimerView p0, float p1) {
        p0.a(p1);
    }

    static void safedk_NativeTimerView_a_e9375668f88a65c0871a0c541182d42b(NativeTimerView p0) {
        p0.b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeTimerView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeTimerView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeTimerView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeTimerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.a = 0L;
        this.i = new Paint();
        this.i.setAntiAlias(true);
        this.i.setColor(-723724);
        this.m = new Paint();
        this.m.setAntiAlias(true);
        this.m.setColor(-16777216);
        this.m.setTextAlign(Paint.Align.CENTER);
        this.m.setAntiAlias(true);
        this.h = new Rect();
        this.j = new Paint();
        this.j.setAntiAlias(true);
        this.j.setColor(-16777216);
        this.k = new Paint();
        this.k.setAntiAlias(true);
        this.k.setColor(0);
        this.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.l = new Paint();
        this.l.setStyle(Paint.Style.STROKE);
        this.l.setAntiAlias(true);
        this.l.setColor(-16777216);
    }

    public void safedk_NativeTimerView_setTimerEventsListener_6ea45711a0a58532c723cb21b9d46d42(b p0) {
        this.o = p0;
    }

    protected void safedk_NativeTimerView_onMeasure_4bd0bd95ee4c6c12a751d14948fe2f59(int p0, int p1) {
        super.onMeasure(p0, p0);
    }

    protected void safedk_NativeTimerView_onSizeChanged_51140032d03603c7e1202135d5a61d0a(int p0, int p1, int p2, int p3) {
        if (p0 != p2 || p1 != p3) {
            this.d = Bitmap.createBitmap(p0, p1, Bitmap.Config.ARGB_8888);
            this.d.eraseColor(0);
            this.e = new Canvas(this.d);
        }
        super.onSizeChanged(p0, p1, p2, p3);
        float fA = com.inmobi.commons.core.utilities.b.c.a((int) (4.0f * getWidth() * 0.007f));
        float fA2 = com.inmobi.commons.core.utilities.b.c.a((int) (14.0f * getWidth() * 0.007f));
        float fA3 = com.inmobi.commons.core.utilities.b.c.a((int) (5.0f * getWidth() * 0.007f));
        float fA4 = com.inmobi.commons.core.utilities.b.c.a((int) (1.5f * getWidth() * 0.007f));
        this.f = new RectF(fA3, fA3, getWidth() - fA3, getHeight() - fA3);
        this.g = new RectF(this.f.left + fA, this.f.top + fA, this.f.right - fA, this.f.bottom - fA);
        this.l.setStrokeWidth(fA4);
        this.m.setTextSize(fA2);
        invalidate();
    }

    protected void safedk_NativeTimerView_onDraw_46bc44db5c14e7a4c1543aa481106794(Canvas p0) {
        this.e.drawColor(0, PorterDuff.Mode.CLEAR);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int iMin = Math.min(width, height);
        int iA = com.inmobi.commons.core.utilities.b.c.a((int) (7.0f * getWidth() * 0.007f));
        p0.drawCircle(width, height, iMin, this.i);
        p0.drawCircle(width, height, iMin - iA, this.l);
        if (this.c != null) {
            int currentPlayTime = ((double) ((Float) this.c.getAnimatedValue()).floatValue()) >= 1.0d ? 0 : (int) (this.a - (this.c.getCurrentPlayTime() / 1000));
            Paint paint = this.m;
            Rect rect = this.h;
            String strValueOf = String.valueOf(currentPlayTime);
            paint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
            p0.drawText(strValueOf, getWidth() / 2, (((paint.descent() - paint.ascent()) / 2.0f) - paint.descent()) + (getHeight() / 2), paint);
            if (((Float) this.c.getAnimatedValue()).floatValue() >= 1.0d) {
                b();
            }
        }
        if (this.n > 0.0f) {
            this.e.drawArc(this.f, 270.0f, this.n, true, this.j);
            this.e.drawOval(this.g, this.k);
        }
        p0.drawBitmap(this.d, 0.0f, 0.0f, (Paint) null);
    }

    public void safedk_NativeTimerView_setTimerValue_46848fcae11043f574ce12c0ee4dd6b5(long p0) {
        this.a = p0;
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class a implements ValueAnimator.AnimatorUpdateListener {
        public WeakReference<NativeTimerView> a;

        public a(NativeTimerView nativeTimerView) {
            this.a = new WeakReference<>(nativeTimerView);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            NativeTimerView nativeTimerView = this.a.get();
            if (nativeTimerView != null) {
                int visibility = nativeTimerView.getVisibility();
                if (visibility != 4 && visibility != 8) {
                    NativeTimerView.a(nativeTimerView, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                } else if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 1.0d) {
                    NativeTimerView.a(nativeTimerView);
                }
            }
        }
    }

    public void safedk_NativeTimerView_a_4a7ebf5b49a9026ca1ec7360ec397d10() {
        this.c = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.c.setDuration(TimeUnit.SECONDS.toMillis(this.a));
        this.c.setInterpolator(new LinearInterpolator());
        this.c.addUpdateListener(new a(this));
        this.c.start();
    }

    void safedk_NativeTimerView_a_12e6f53d4e8d8754ada74cddb547ffb0(float p0) {
        this.n = 360.0f * p0;
        invalidate();
    }

    private void safedk_NativeTimerView_b_d7b26146a6204c9a3e40fa9648e0d372() {
        if (this.o != null) {
            this.o.a();
            this.c.cancel();
            this.c = null;
        }
    }
}
