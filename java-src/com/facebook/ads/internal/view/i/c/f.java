package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.internal.view.i.b.w;
import com.facebook.ads.internal.view.i.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class f extends ImageView implements com.facebook.ads.internal.view.i.a.b {
    private static final int a = 0;
    private final Paint b;

    @Nullable
    private com.facebook.ads.internal.view.i.a c;
    private final x d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;-><clinit>()V");
            safedk_f_clinit_46ab797464b0a3b9ffe81664e9fdd9e3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private f(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/f;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.d = new x() { // from class: com.facebook.ads.internal.view.i.c.f.1
            @Override // com.facebook.ads.internal.o.f
            public void a(w wVar) {
                f.this.a();
            }
        };
        this.b = new Paint();
        this.b.setColor(-1728053248);
        setColorFilter(-1);
        setPadding(a, a, a, a);
        c();
        setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.c.f.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (f.a(f.this) == null) {
                    return;
                }
                if (f.b(f.this)) {
                    f.a(f.this).setVolume(1.0f);
                } else {
                    f.a(f.this).setVolume(0.0f);
                }
                f.this.a();
            }
        });
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a a(f fVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->a(Lcom/facebook/ads/internal/view/i/c/f;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->a(Lcom/facebook/ads/internal/view/i/c/f;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_f_a_dde7cf630df19f3f0e3fa194f2904e98 = safedk_f_a_dde7cf630df19f3f0e3fa194f2904e98(fVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->a(Lcom/facebook/ads/internal/view/i/c/f;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_f_a_dde7cf630df19f3f0e3fa194f2904e98;
    }

    private boolean b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->b()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->b()Z");
        boolean zSafedk_f_b_557d6c6a214e50843c6c1ff504600586 = safedk_f_b_557d6c6a214e50843c6c1ff504600586();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->b()Z");
        return zSafedk_f_b_557d6c6a214e50843c6c1ff504600586;
    }

    static /* synthetic */ boolean b(f fVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->b(Lcom/facebook/ads/internal/view/i/c/f;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->b(Lcom/facebook/ads/internal/view/i/c/f;)Z");
        boolean zSafedk_f_b_91791487cc5fe6b1c05b7761b8aaa8ad = safedk_f_b_91791487cc5fe6b1c05b7761b8aaa8ad(fVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->b(Lcom/facebook/ads/internal/view/i/c/f;)Z");
        return zSafedk_f_b_91791487cc5fe6b1c05b7761b8aaa8ad;
    }

    private void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->c()V");
            safedk_f_c_7f493c69c6ab06a79ed29c591e832a1d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->c()V");
        }
    }

    static com.facebook.ads.internal.view.i.a safedk_f_a_dde7cf630df19f3f0e3fa194f2904e98(f p0) {
        return p0.c;
    }

    private boolean safedk_f_b_557d6c6a214e50843c6c1ff504600586() {
        return this.c != null && this.c.getVolume() == 0.0f;
    }

    static boolean safedk_f_b_91791487cc5fe6b1c05b7761b8aaa8ad(f p0) {
        return p0.b();
    }

    private void safedk_f_c_7f493c69c6ab06a79ed29c591e832a1d() {
        setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.g));
    }

    static void safedk_f_clinit_46ab797464b0a3b9ffe81664e9fdd9e3() {
        a = (int) (4.0f * Resources.getSystem().getDisplayMetrics().density);
    }

    public final void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->a()V");
            safedk_f_a_a72b803c0176e5a327dc6f87edfcdbad();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->a(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_f_a_0cdda3612d25dfa5e7f565f4bb605096(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->b(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_f_b_227a8ad5c4787a12e4f82bb42c434be3(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/f;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/f;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_f_onDraw_6b5d295375592f8c4401fa2d15ad780a(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/f;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_f_a_0cdda3612d25dfa5e7f565f4bb605096(com.facebook.ads.internal.view.i.a p0) {
        this.c = p0;
        if (this.c != null) {
            this.c.getEventBus().a(this.d);
        }
    }

    public void safedk_f_a_a72b803c0176e5a327dc6f87edfcdbad() {
        if (this.c == null) {
            return;
        }
        if (b()) {
            setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.h));
        } else {
            c();
        }
    }

    public void safedk_f_b_227a8ad5c4787a12e4f82bb42c434be3(com.facebook.ads.internal.view.i.a p0) {
        if (this.c != null) {
            this.c.getEventBus().b(this.d);
        }
        this.c = null;
    }

    protected void safedk_f_onDraw_6b5d295375592f8c4401fa2d15ad780a(Canvas p0) {
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        p0.drawCircle(width, height, Math.min(width, height), this.b);
        super.onDraw(p0);
    }
}
