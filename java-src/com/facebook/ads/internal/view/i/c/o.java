package com.facebook.ads.internal.view.i.c;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.support.annotation.Nullable;
import android.support.v4.view.GravityCompat;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.i.b.p;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class o extends RelativeLayout implements com.facebook.ads.internal.view.i.a.b {
    private static final int a = 0;
    private ObjectAnimator b;
    private AtomicInteger c;
    private ProgressBar d;

    @Nullable
    private com.facebook.ads.internal.view.i.a e;
    private com.facebook.ads.internal.o.f f;
    private com.facebook.ads.internal.o.f g;
    private com.facebook.ads.internal.o.f h;
    private com.facebook.ads.internal.o.f i;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;-><clinit>()V");
            safedk_o_clinit_db7cf8923e80e5acc3defad9b50280c4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Context context, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o(Context p1, int p2, int p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;II)V")) {
            return;
        }
        super(p1);
        this.f = new p() { // from class: com.facebook.ads.internal.view.i.c.o.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (o.a(o.this) != null) {
                    o.a(o.this, o.a(o.this).getDuration(), o.a(o.this).getCurrentPositionInMillis());
                }
            }
        };
        this.g = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.i.c.o.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                o.b(o.this);
            }
        };
        this.h = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.i.c.o.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                if (o.a(o.this) != null) {
                    o.a(o.this, o.a(o.this).getDuration(), o.a(o.this).getCurrentPositionInMillis());
                }
            }
        };
        this.i = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.o.4
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (o.a(o.this) != null) {
                    o.c(o.this);
                }
            }
        };
        this.c = new AtomicInteger(-1);
        this.d = new ProgressBar(p1, null, R.attr.progressBarStyleHorizontal);
        this.d.setLayoutParams(new RelativeLayout.LayoutParams(-1, p2));
        setProgressBarColor(p3);
        this.d.setMax(10000);
        ProgressBar progressBar = this.d;
        if (progressBar != null) {
            addView(progressBar);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private o(Context p1, StartTimeStats p2) {
        this(p1, a, -12549889);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/o;-><init>(Landroid/content/Context;)V")) {
            this(p1, a, -12549889);
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a a(o oVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/c/o;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/c/o;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_o_a_1755da1864ac4027b2688ccb476ce15f = safedk_o_a_1755da1864ac4027b2688ccb476ce15f(oVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/c/o;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_o_a_1755da1864ac4027b2688ccb476ce15f;
    }

    static /* synthetic */ void a(o oVar, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/c/o;II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/c/o;II)V");
            safedk_o_a_ad6b66da5f4cbdc1502b5d427898b467(oVar, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/c/o;II)V");
        }
    }

    private void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->b()V");
            safedk_o_b_f3bbbbc266e047e7404d0115c702b180();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->b()V");
        }
    }

    static /* synthetic */ void b(o oVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->b(Lcom/facebook/ads/internal/view/i/c/o;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->b(Lcom/facebook/ads/internal/view/i/c/o;)V");
            safedk_o_b_ecc83f0c0d2099b8b8596352a09e0c4a(oVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->b(Lcom/facebook/ads/internal/view/i/c/o;)V");
        }
    }

    static /* synthetic */ void c(o oVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->c(Lcom/facebook/ads/internal/view/i/c/o;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->c(Lcom/facebook/ads/internal/view/i/c/o;)V");
            safedk_o_c_3fb75e879def135fede7e3037c3696bd(oVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->c(Lcom/facebook/ads/internal/view/i/c/o;)V");
        }
    }

    static com.facebook.ads.internal.view.i.a safedk_o_a_1755da1864ac4027b2688ccb476ce15f(o p0) {
        return p0.e;
    }

    static void safedk_o_a_ad6b66da5f4cbdc1502b5d427898b467(o p0, int p1, int p2) {
        p0.b();
        if (p0.c.get() >= p2 || p1 <= p2) {
            return;
        }
        p0.b = ObjectAnimator.ofInt(p0.d, "progress", (p2 * 10000) / p1, (Math.min(p2 + 250, p1) * 10000) / p1);
        p0.b.setDuration(Math.min(250, p1 - p2));
        p0.b.setInterpolator(new LinearInterpolator());
        p0.b.start();
        p0.c.set(p2);
    }

    static void safedk_o_b_ecc83f0c0d2099b8b8596352a09e0c4a(o p0) {
        p0.b();
    }

    private void safedk_o_b_f3bbbbc266e047e7404d0115c702b180() {
        if (this.b != null) {
            this.b.cancel();
            this.b.setTarget(null);
            this.b = null;
            this.d.clearAnimation();
        }
    }

    static void safedk_o_c_3fb75e879def135fede7e3037c3696bd(o p0) {
        p0.b();
        p0.b = ObjectAnimator.ofInt(p0.d, "progress", 0, 0);
        p0.b.setDuration(0L);
        p0.b.setInterpolator(new LinearInterpolator());
        p0.b.start();
        p0.c.set(0);
    }

    static void safedk_o_clinit_db7cf8923e80e5acc3defad9b50280c4() {
        a = (int) (6.0f * x.b);
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->a()V");
            safedk_o_a_19e6ecd770b282f029a3b4475e4eb7ad();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_o_a_97d9283ae00a3aee2e4689b1b2fa8c09(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->b(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_o_b_e3359691cb3d4780471391fe0d96217c(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_o_a_19e6ecd770b282f029a3b4475e4eb7ad() {
        b();
        this.d = null;
        this.e = null;
    }

    public void safedk_o_a_97d9283ae00a3aee2e4689b1b2fa8c09(com.facebook.ads.internal.view.i.a p0) {
        this.e = p0;
        p0.getEventBus().a(this.g, this.h, this.f, this.i);
    }

    public void safedk_o_b_e3359691cb3d4780471391fe0d96217c(com.facebook.ads.internal.view.i.a p0) {
        p0.getEventBus().b(this.f, this.h, this.g, this.i);
        this.e = null;
    }

    public void safedk_o_setProgressBarColor_3ad18a89586ed5b8d48fb230342b30bb(int p0) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new ColorDrawable(0), new ColorDrawable(0), new ScaleDrawable(new ColorDrawable(p0), GravityCompat.START, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        this.d.setProgressDrawable(layerDrawable);
    }

    public void setProgressBarColor(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/o;->setProgressBarColor(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/o;->setProgressBarColor(I)V");
            safedk_o_setProgressBarColor_3ad18a89586ed5b8d48fb230342b30bb(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/o;->setProgressBarColor(I)V");
        }
    }
}
