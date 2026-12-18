package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.Nullable;
import android.view.View;
import com.facebook.ads.internal.view.i.b.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class j extends View implements com.facebook.ads.internal.view.i.a.b {
    private final Paint a;
    private final Paint b;
    private final Paint c;
    private a d;
    private final Paint e;
    private final RectF f;

    @Nullable
    private com.facebook.ads.internal.view.i.a g;
    private int h;
    private final AtomicInteger i;
    private final AtomicBoolean j;
    private final com.facebook.ads.internal.view.i.b.n k;
    private final p l;
    private final com.facebook.ads.internal.view.i.b.d m;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j$a;-><clinit>()V");
            safedk_j$a_clinit_c22d50a1195f95af6e1aca0ae97b17b5();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_j$a_clinit_c22d50a1195f95af6e1aca0ae97b17b5() {
            a = new a("CLOSE_BUTTON_MODE", 0);
            b = new a("SKIP_BUTTON_MODE", 1);
            c = new a[]{a, b};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Context context, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;-><init>(Landroid/content/Context;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;-><init>(Landroid/content/Context;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private j(Context p1, int p2, int p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;-><init>(Landroid/content/Context;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/j;-><init>(Landroid/content/Context;II)V")) {
            return;
        }
        super(p1);
        this.d = a.a;
        this.i = new AtomicInteger(0);
        this.j = new AtomicBoolean(false);
        this.k = new com.facebook.ads.internal.view.i.b.n() { // from class: com.facebook.ads.internal.view.i.c.j.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.m mVar) {
                j.a(j.this).set(true);
            }
        };
        this.l = new p() { // from class: com.facebook.ads.internal.view.i.c.j.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (j.b(j.this) == null) {
                    return;
                }
                int iC = j.c(j.this);
                int duration = j.b(j.this).getDuration();
                if (iC <= 0) {
                    j.d(j.this).set(0);
                } else {
                    int iMin = Math.min(duration, iC * 1000);
                    if (iMin == 0) {
                        return;
                    } else {
                        j.d(j.this).set(((iMin - j.b(j.this).getCurrentPositionInMillis()) * 100) / iMin);
                    }
                }
                j.this.postInvalidate();
            }
        };
        this.m = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.j.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                j.a(j.this, 0);
                j.d(j.this).set(0);
                j.this.postInvalidate();
            }
        };
        float f = getResources().getDisplayMetrics().density;
        this.h = p2;
        this.b = new Paint();
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(p3);
        this.c = new Paint();
        this.c.setColor(-1);
        this.c.setAlpha(230);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setStrokeWidth(1.0f * f);
        this.c.setAntiAlias(true);
        this.a = new Paint();
        this.a.setColor(-16777216);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setAlpha(102);
        this.a.setStrokeWidth(1.5f * f);
        this.a.setAntiAlias(true);
        setLayerType(1, null);
        this.a.setMaskFilter(new BlurMaskFilter(6.0f, BlurMaskFilter.Blur.NORMAL));
        this.e = new Paint();
        this.e.setColor(-10066330);
        this.e.setStyle(Paint.Style.STROKE);
        this.e.setStrokeWidth(f * 2.0f);
        this.e.setAntiAlias(true);
        this.f = new RectF();
    }

    static /* synthetic */ int a(j jVar, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/c/j;I)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/c/j;I)I");
        int iSafedk_j_a_c2ed7f38004a1b3357789deb5f2f939e = safedk_j_a_c2ed7f38004a1b3357789deb5f2f939e(jVar, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/c/j;I)I");
        return iSafedk_j_a_c2ed7f38004a1b3357789deb5f2f939e;
    }

    static /* synthetic */ AtomicBoolean a(j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/c/j;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/c/j;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_j_a_8c186e0554ffe02538890a8722497ce9 = safedk_j_a_8c186e0554ffe02538890a8722497ce9(jVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/c/j;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_j_a_8c186e0554ffe02538890a8722497ce9;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a b(j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->b(Lcom/facebook/ads/internal/view/i/c/j;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->b(Lcom/facebook/ads/internal/view/i/c/j;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_j_b_8b25f0992cb6413f9e74ea936900b3f8 = safedk_j_b_8b25f0992cb6413f9e74ea936900b3f8(jVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->b(Lcom/facebook/ads/internal/view/i/c/j;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_j_b_8b25f0992cb6413f9e74ea936900b3f8;
    }

    static /* synthetic */ int c(j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->c(Lcom/facebook/ads/internal/view/i/c/j;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->c(Lcom/facebook/ads/internal/view/i/c/j;)I");
        int iSafedk_j_c_08dbb749d7bdb29d9c29995cc2834c99 = safedk_j_c_08dbb749d7bdb29d9c29995cc2834c99(jVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->c(Lcom/facebook/ads/internal/view/i/c/j;)I");
        return iSafedk_j_c_08dbb749d7bdb29d9c29995cc2834c99;
    }

    static /* synthetic */ AtomicInteger d(j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->d(Lcom/facebook/ads/internal/view/i/c/j;)Ljava/util/concurrent/atomic/AtomicInteger;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicInteger) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicInteger;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->d(Lcom/facebook/ads/internal/view/i/c/j;)Ljava/util/concurrent/atomic/AtomicInteger;");
        AtomicInteger atomicIntegerSafedk_j_d_920bee1aaa1e1f4b1fd7ae4776827892 = safedk_j_d_920bee1aaa1e1f4b1fd7ae4776827892(jVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->d(Lcom/facebook/ads/internal/view/i/c/j;)Ljava/util/concurrent/atomic/AtomicInteger;");
        return atomicIntegerSafedk_j_d_920bee1aaa1e1f4b1fd7ae4776827892;
    }

    static AtomicBoolean safedk_j_a_8c186e0554ffe02538890a8722497ce9(j p0) {
        return p0.j;
    }

    static int safedk_j_a_c2ed7f38004a1b3357789deb5f2f939e(j p0, int p1) {
        p0.h = p1;
        return p1;
    }

    static com.facebook.ads.internal.view.i.a safedk_j_b_8b25f0992cb6413f9e74ea936900b3f8(j p0) {
        return p0.g;
    }

    static int safedk_j_c_08dbb749d7bdb29d9c29995cc2834c99(j p0) {
        return p0.h;
    }

    static AtomicInteger safedk_j_d_920bee1aaa1e1f4b1fd7ae4776827892(j p0) {
        return p0.i;
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_j_a_c08f528cb9e82019229092637a06fffd(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->a()Z");
        boolean zSafedk_j_a_ca9741ca2d59b4371d613f8fb3067caa = safedk_j_a_ca9741ca2d59b4371d613f8fb3067caa();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->a()Z");
        return zSafedk_j_a_ca9741ca2d59b4371d613f8fb3067caa;
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->b(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_j_b_df60b5b21d1b268a6c99b8b0447670c6(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    public int getSkipSeconds() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->getSkipSeconds()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->getSkipSeconds()I");
        int iSafedk_j_getSkipSeconds_66c2c81ef5b3c29f0da31007add0c45d = safedk_j_getSkipSeconds_66c2c81ef5b3c29f0da31007add0c45d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->getSkipSeconds()I");
        return iSafedk_j_getSkipSeconds_66c2c81ef5b3c29f0da31007add0c45d;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_j_onDraw_b8c04324ae13cebb0fcc0f28364dc30e(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_j_a_c08f528cb9e82019229092637a06fffd(com.facebook.ads.internal.view.i.a p0) {
        this.g = p0;
        this.g.getEventBus().a(this.k, this.l, this.m);
    }

    public boolean safedk_j_a_ca9741ca2d59b4371d613f8fb3067caa() {
        return this.g != null && (this.h <= 0 || this.i.get() < 0);
    }

    public void safedk_j_b_df60b5b21d1b268a6c99b8b0447670c6(com.facebook.ads.internal.view.i.a p0) {
        this.g.getEventBus().b(this.m, this.l, this.k);
        this.g = null;
    }

    public int safedk_j_getSkipSeconds_66c2c81ef5b3c29f0da31007add0c45d() {
        return this.h;
    }

    protected void safedk_j_onDraw_b8c04324ae13cebb0fcc0f28364dc30e(Canvas p0) {
        if (!this.j.get()) {
            super.onDraw(p0);
            return;
        }
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        int i = iMin / 2;
        int i2 = iMin / 2;
        p0.drawCircle(getPaddingLeft() + i, getPaddingTop() + i2, i, this.a);
        p0.drawCircle(getPaddingLeft() + i, i2 + getPaddingTop(), i, this.c);
        if (this.i.get() > 0) {
            this.f.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            p0.drawArc(this.f, -90.0f, (-(this.i.get() * 360)) / 100.0f, true, this.b);
        } else if (this.d == a.b) {
            int i3 = iMin / 4;
            int i4 = iMin / 3;
            Path path = new Path();
            path.moveTo(getPaddingLeft() + i3, getPaddingTop() + i4);
            path.lineTo(getPaddingLeft() + i, getPaddingTop() + i);
            path.lineTo(getPaddingLeft() + i3, (i4 * 2) + getPaddingTop());
            p0.drawPath(path, this.e);
            Path path2 = new Path();
            path2.moveTo(getPaddingLeft() + i, getPaddingTop() + i4);
            path2.lineTo((i3 * 3) + getPaddingLeft(), getPaddingTop() + i);
            path2.lineTo(i + getPaddingLeft(), (i4 * 2) + getPaddingTop());
            p0.drawPath(path2, this.e);
        } else {
            int i5 = iMin / 3;
            int i6 = iMin / 3;
            p0.drawLine(getPaddingLeft() + i5, getPaddingTop() + i6, (i5 * 2) + getPaddingLeft(), (i6 * 2) + getPaddingTop(), this.e);
            p0.drawLine((i5 * 2) + getPaddingLeft(), getPaddingTop() + i6, getPaddingLeft() + i5, (i6 * 2) + getPaddingTop(), this.e);
        }
        super.onDraw(p0);
    }

    public void safedk_j_setButtonMode_3cca9347863d28955ed8e806244e47a6(a p0) {
        this.d = p0;
    }

    public void setButtonMode(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/j;->setButtonMode(Lcom/facebook/ads/internal/view/i/c/j$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/j;->setButtonMode(Lcom/facebook/ads/internal/view/i/c/j$a;)V");
            safedk_j_setButtonMode_3cca9347863d28955ed8e806244e47a6(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/j;->setButtonMode(Lcom/facebook/ads/internal/view/i/c/j$a;)V");
        }
    }
}
