package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinErrorCodes;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.facebook.ads.internal.view.i.a.c {
    private final com.facebook.ads.internal.view.i.b.j a;
    private final com.facebook.ads.internal.view.i.b.l b;
    private final com.facebook.ads.internal.view.i.b.d c;
    private final m d;
    private final Paint e;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.i.c.l$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l$5;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l$5;-><clinit>()V");
                safedk_l$5_clinit_5e793a918ceb9eca2b60274e4eb9dc62();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l$5;-><clinit>()V");
            }
        }

        static void safedk_l$5_clinit_5e793a918ceb9eca2b60274e4eb9dc62() {
            a = new int[com.facebook.ads.internal.view.i.d.d.values().length];
            try {
                a[com.facebook.ads.internal.view.i.d.d.c.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[com.facebook.ads.internal.view.i.d.d.a.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[com.facebook.ads.internal.view.i.d.d.e.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[com.facebook.ads.internal.view.i.d.d.g.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[com.facebook.ads.internal.view.i.d.d.d.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private l(Context p1, StartTimeStats p2) {
        this(p1, false);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;)V")) {
            this(p1, false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(Context context, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private l(Context p1, boolean p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/l;-><init>(Landroid/content/Context;Z)V")) {
            return;
        }
        super(p1);
        this.a = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.i.c.l.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                l.a(l.this).setChecked(true);
            }
        };
        this.b = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.i.c.l.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                l.a(l.this).setChecked(false);
            }
        };
        this.c = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.l.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                l.a(l.this).setChecked(true);
            }
        };
        this.d = new m(p1, p2);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (((double) displayMetrics.density) * 23.76d), (int) (((double) displayMetrics.density) * 23.76d));
        layoutParams.addRule(13);
        this.d.setLayoutParams(layoutParams);
        this.d.setChecked(true);
        this.d.setClickable(false);
        this.e = new Paint();
        this.e.setStyle(Paint.Style.FILL);
        if (p2) {
            this.e.setColor(-1728053248);
        } else {
            this.e.setColor(-1);
            this.e.setAlpha(AppLovinErrorCodes.NO_FILL);
        }
        x.a((View) this, 0);
        View view = this.d;
        if (view != null) {
            addView(view);
        }
        setGravity(17);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (((double) displayMetrics.density) * 72.0d), (int) (((double) displayMetrics.density) * 72.0d));
        layoutParams2.addRule(13);
        setLayoutParams(layoutParams2);
    }

    static /* synthetic */ m a(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->a(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/c/m;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (m) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/c/m;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->a(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/c/m;");
        m mVarSafedk_l_a_3c550b28c1b97a54ed912016a7748f02 = safedk_l_a_3c550b28c1b97a54ed912016a7748f02(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->a(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/c/m;");
        return mVarSafedk_l_a_3c550b28c1b97a54ed912016a7748f02;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a b(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->b(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->b(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_l_b_3abe3445ee6e2c7724ea010cb80fec74 = safedk_l_b_3abe3445ee6e2c7724ea010cb80fec74(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->b(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_l_b_3abe3445ee6e2c7724ea010cb80fec74;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a c(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->c(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->c(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_l_c_79fbd64bae16b55b0ddd7e7131d8209c = safedk_l_c_79fbd64bae16b55b0ddd7e7131d8209c(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->c(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_l_c_79fbd64bae16b55b0ddd7e7131d8209c;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a d(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->d(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->d(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_l_d_106d2de681f5a719a2690846eb7a8fcd = safedk_l_d_106d2de681f5a719a2690846eb7a8fcd(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->d(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_l_d_106d2de681f5a719a2690846eb7a8fcd;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a e(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->e(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->e(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_l_e_a0f4de1a731bd3680e338ffafe8f629e = safedk_l_e_a0f4de1a731bd3680e338ffafe8f629e(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->e(Lcom/facebook/ads/internal/view/i/c/l;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_l_e_a0f4de1a731bd3680e338ffafe8f629e;
    }

    static m safedk_l_a_3c550b28c1b97a54ed912016a7748f02(l p0) {
        return p0.d;
    }

    static com.facebook.ads.internal.view.i.a safedk_l_b_3abe3445ee6e2c7724ea010cb80fec74(l p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.view.i.a safedk_l_c_79fbd64bae16b55b0ddd7e7131d8209c(l p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.view.i.a safedk_l_d_106d2de681f5a719a2690846eb7a8fcd(l p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.view.i.a safedk_l_e_a0f4de1a731bd3680e338ffafe8f629e(l p0) {
        return p0.getVideoView();
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->a()V");
        safedk_l_a_4c9b2e786be3f3ee4f3709b071c439ba();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->a()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->b()V");
        safedk_l_b_fe7c1135319b7e8eb7caa0d1071e9f54();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->b()V");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/l;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/l;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_l_onDraw_124fc5844999bb7f69bd404819c9a963(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/l;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_l_a_4c9b2e786be3f3ee4f3709b071c439ba() {
        super.a();
        if (getVideoView() != null) {
            getVideoView().getEventBus().a(this.a, this.b, this.c);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.c.l.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (l.b(l.this) == null) {
                }
                switch (AnonymousClass5.a[l.c(l.this).getState().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        l.d(l.this).a(com.facebook.ads.internal.view.i.a.a.b);
                        break;
                    case 5:
                        l.e(l.this).a(true);
                        break;
                }
            }
        });
    }

    protected void safedk_l_b_fe7c1135319b7e8eb7caa0d1071e9f54() {
        setOnClickListener(null);
        if (getVideoView() != null) {
            getVideoView().getEventBus().b(this.c, this.b, this.a);
        }
        super.b();
    }

    protected void safedk_l_onDraw_124fc5844999bb7f69bd404819c9a963(Canvas p0) {
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        int i = iMin / 2;
        p0.drawCircle(getPaddingLeft() + i, (iMin / 2) + getPaddingTop(), i, this.e);
        super.onDraw(p0);
    }
}
