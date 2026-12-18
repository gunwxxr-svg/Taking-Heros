package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.Nullable;
import android.view.View;
import com.facebook.ads.internal.view.i.b.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class n extends View implements com.facebook.ads.internal.view.i.a.b {
    private final Paint a;
    private final Rect b;
    private float c;
    private final p d;
    private final com.facebook.ads.internal.view.i.b.d e;

    @Nullable
    private com.facebook.ads.internal.view.i.a f;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/n;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/n;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.d = new p() { // from class: com.facebook.ads.internal.view.i.c.n.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (n.a(n.this) != null) {
                    int duration = n.a(n.this).getDuration();
                    if (duration > 0) {
                        n.a(n.this, n.a(n.this).getCurrentPositionInMillis() / duration);
                    } else {
                        n.a(n.this, 0.0f);
                    }
                    n.this.postInvalidate();
                }
            }
        };
        this.e = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.n.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (n.a(n.this) != null) {
                    n.a(n.this, 0.0f);
                    n.this.postInvalidate();
                }
            }
        };
        this.a = new Paint();
        this.a.setStyle(Paint.Style.FILL);
        this.a.setColor(-9528840);
        this.b = new Rect();
    }

    static /* synthetic */ float a(n nVar, float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/c/n;F)F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/c/n;F)F");
        float fSafedk_n_a_376e00cc81fa20fe41ea5fd5dcd4a239 = safedk_n_a_376e00cc81fa20fe41ea5fd5dcd4a239(nVar, f);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/c/n;F)F");
        return fSafedk_n_a_376e00cc81fa20fe41ea5fd5dcd4a239;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a a(n nVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/c/n;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/c/n;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_n_a_7ff0a2da256685aeaa7a6f5a1d7964ac = safedk_n_a_7ff0a2da256685aeaa7a6f5a1d7964ac(nVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/c/n;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_n_a_7ff0a2da256685aeaa7a6f5a1d7964ac;
    }

    static float safedk_n_a_376e00cc81fa20fe41ea5fd5dcd4a239(n p0, float p1) {
        p0.c = p1;
        return p1;
    }

    static com.facebook.ads.internal.view.i.a safedk_n_a_7ff0a2da256685aeaa7a6f5a1d7964ac(n p0) {
        return p0.f;
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_n_a_8c47766e9001a0aab620ba9481f947cb(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/n;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/n;->b(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_n_b_9e62b9e02652ff467553ac6edc51faca(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/n;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/n;->draw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.draw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/n;->draw(Landroid/graphics/Canvas;)V");
        safedk_n_draw_22e6936aee6c3311697e9fce24571f95(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/n;->draw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_n_a_8c47766e9001a0aab620ba9481f947cb(com.facebook.ads.internal.view.i.a p0) {
        this.f = p0;
        p0.getEventBus().a(this.d, this.e);
    }

    public void safedk_n_b_9e62b9e02652ff467553ac6edc51faca(com.facebook.ads.internal.view.i.a p0) {
        p0.getEventBus().b(this.e, this.d);
        this.f = null;
    }

    public void safedk_n_draw_22e6936aee6c3311697e9fce24571f95(Canvas p0) {
        this.b.set(0, 0, (int) (getWidth() * this.c), getHeight());
        p0.drawRect(this.b, this.a);
        super.draw(p0);
    }
}
