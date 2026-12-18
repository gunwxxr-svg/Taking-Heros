package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class g extends com.facebook.ads.internal.view.i.a.c {
    private final ImageView a;
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.k> b;
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.c> c;

    /* JADX WARN: Illegal instructions before constructor call */
    public g(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/g;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/g;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.k>() { // from class: com.facebook.ads.internal.view.i.c.g.1
            @Override // com.facebook.ads.internal.o.f
            public Class<com.facebook.ads.internal.view.i.b.k> a() {
                return com.facebook.ads.internal.view.i.b.k.class;
            }

            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                g.this.setVisibility(8);
            }
        };
        this.c = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.c>() { // from class: com.facebook.ads.internal.view.i.c.g.2
            @Override // com.facebook.ads.internal.o.f
            public Class<com.facebook.ads.internal.view.i.b.c> a() {
                return com.facebook.ads.internal.view.i.b.c.class;
            }

            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                g.this.setVisibility(0);
            }
        };
        this.a = new ImageView(p1);
        this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
        x.a(this.a, -16777216);
        this.a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ImageView imageView = this.a;
        if (imageView != null) {
            addView(imageView);
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/g;->a()V");
        safedk_g_a_14742fade9149df002a2fae2d9d91ddd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/g;->a()V");
    }

    public void a(@Nullable String str, @Nullable com.facebook.ads.internal.view.c.e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;->a(Ljava/lang/String;Lcom/facebook/ads/internal/view/c/e;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/g;->a(Ljava/lang/String;Lcom/facebook/ads/internal/view/c/e;)V");
            safedk_g_a_9df41f42e312c8868807812540f1b1ce(str, eVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/g;->a(Ljava/lang/String;Lcom/facebook/ads/internal/view/c/e;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/g;->b()V");
        safedk_g_b_804a71352c22dd1bc5d158c2041d633b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/g;->b()V");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/g;->onLayout(ZIIII)V");
        safedk_g_onLayout_efec9f9aa98093b9c1ceb8a2ddfb6fce(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/g;->onLayout(ZIIII)V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_g_a_14742fade9149df002a2fae2d9d91ddd() {
        super.a();
        if (getVideoView() != null) {
            getVideoView().getEventBus().a(this.b, this.c);
        }
    }

    public void safedk_g_a_9df41f42e312c8868807812540f1b1ce(String p0, com.facebook.ads.internal.view.c.e p1) {
        if (p0 == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        com.facebook.ads.internal.view.c.d dVarA = new com.facebook.ads.internal.view.c.d(this.a).a();
        if (p1 != null) {
            dVarA.a(p1);
        }
        dVarA.a(p0);
    }

    protected void safedk_g_b_804a71352c22dd1bc5d158c2041d633b() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().b(this.c, this.b);
        }
        super.b();
    }

    protected void safedk_g_onLayout_efec9f9aa98093b9c1ceb8a2ddfb6fce(boolean p0, int p1, int p2, int p3, int p4) {
        this.a.layout(0, 0, p3 - p1, p4 - p2);
    }

    public void safedk_g_setImage_17a8460debf99f6b96173dbdd10789bd(String p0) {
        a(p0, null);
    }

    public void setImage(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/g;->setImage(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/g;->setImage(Ljava/lang/String;)V");
            safedk_g_setImage_17a8460debf99f6b96173dbdd10789bd(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/g;->setImage(Ljava/lang/String;)V");
        }
    }
}
