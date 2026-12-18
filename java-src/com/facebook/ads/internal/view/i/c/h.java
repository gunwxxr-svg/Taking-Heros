package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class h extends com.facebook.ads.internal.view.i.a.c implements View.OnTouchListener {
    private final com.facebook.ads.internal.view.i.b.n a;
    private final com.facebook.ads.internal.view.i.b.j b;
    private final com.facebook.ads.internal.view.i.b.l c;
    private final com.facebook.ads.internal.view.i.b.d d;
    private final m e;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private h(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.a = new com.facebook.ads.internal.view.i.b.n() { // from class: com.facebook.ads.internal.view.i.c.h.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.m mVar) {
                h.this.setVisibility(0);
            }
        };
        this.b = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.i.c.h.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                h.a(h.this).setChecked(true);
            }
        };
        this.c = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.i.c.h.3
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.k kVar) {
                h.a(h.this).setChecked(false);
            }
        };
        this.d = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.h.4
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                h.a(h.this).setChecked(true);
            }
        };
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.e = new m(p1);
        this.e.setChecked(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (displayMetrics.density * 25.0f), (int) (displayMetrics.density * 25.0f));
        setVisibility(8);
        m mVar = this.e;
        if (mVar != null) {
            addView(mVar, layoutParams);
        }
        setClickable(true);
        setFocusable(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private h(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private h(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/h;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    static /* synthetic */ m a(h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;->a(Lcom/facebook/ads/internal/view/i/c/h;)Lcom/facebook/ads/internal/view/i/c/m;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (m) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/c/m;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/h;->a(Lcom/facebook/ads/internal/view/i/c/h;)Lcom/facebook/ads/internal/view/i/c/m;");
        m mVarSafedk_h_a_9b5cb6ffc81ad7f4add25259295c43ca = safedk_h_a_9b5cb6ffc81ad7f4add25259295c43ca(hVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;->a(Lcom/facebook/ads/internal/view/i/c/h;)Lcom/facebook/ads/internal/view/i/c/m;");
        return mVarSafedk_h_a_9b5cb6ffc81ad7f4add25259295c43ca;
    }

    static m safedk_h_a_9b5cb6ffc81ad7f4add25259295c43ca(h p0) {
        return p0.e;
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/h;->a()V");
        safedk_h_a_d510a9c8af2b3127a951511c41cfa145();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;->a()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/h;->b()V");
        safedk_h_b_82f4e4fbedfc944ae2906c6cb63f7cb6();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;->b()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/h;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/h;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_h_onTouch_30037ec87013d439f43a380101f5e555 = safedk_h_onTouch_30037ec87013d439f43a380101f5e555(view, motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/h;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_h_onTouch_30037ec87013d439f43a380101f5e555;
    }

    protected void safedk_h_a_d510a9c8af2b3127a951511c41cfa145() {
        super.a();
        this.e.setOnTouchListener(this);
        setOnTouchListener(this);
        if (getVideoView() != null) {
            getVideoView().getEventBus().a(this.a, this.d, this.b, this.c);
        }
    }

    protected void safedk_h_b_82f4e4fbedfc944ae2906c6cb63f7cb6() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().b(this.c, this.b, this.d, this.a);
        }
        setOnTouchListener(null);
        this.e.setOnTouchListener(null);
        super.b();
    }

    public boolean safedk_h_onTouch_30037ec87013d439f43a380101f5e555(View p0, MotionEvent p1) {
        com.facebook.ads.internal.view.i.a videoView;
        if (p1.getAction() != 1 || (videoView = getVideoView()) == null) {
            return false;
        }
        if (videoView.getState() == com.facebook.ads.internal.view.i.d.d.c || videoView.getState() == com.facebook.ads.internal.view.i.d.d.e || videoView.getState() == com.facebook.ads.internal.view.i.d.d.g) {
            videoView.a(com.facebook.ads.internal.view.i.a.a.b);
            return true;
        }
        if (videoView.getState() != com.facebook.ads.internal.view.i.d.d.d) {
            return false;
        }
        videoView.a(true);
        return false;
    }
}
