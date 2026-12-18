package com.facebook.ads.internal.view;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewCompat;
import android.support.v4.widget.ViewDragHelper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class u extends RelativeLayout {
    private com.facebook.ads.internal.view.component.a.l a;
    private ViewDragHelper b;

    @Nullable
    private a c;
    private boolean d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class b extends ViewDragHelper.Callback {
        private b() {
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            int paddingTop = u.this.getPaddingTop();
            return Math.min(Math.max(i, paddingTop), u.e(u.this));
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return u.e(u.this);
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (i == u.a(u.this)) {
                return;
            }
            if (i == 0 && (u.a(u.this) == 1 || u.a(u.this) == 2)) {
                if (u.b(u.this) == u.c(u.this)) {
                    u.d(u.this);
                } else if (u.b(u.this) == u.e(u.this)) {
                    u.f(u.this);
                }
            }
            u.a(u.this, i);
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            u.b(u.this, i2);
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            boolean z = true;
            if (u.b(u.this) == u.c(u.this)) {
                u.a(u.this, false);
                return;
            }
            if (u.b(u.this) == u.e(u.this)) {
                u.a(u.this, true);
                return;
            }
            if (f2 <= 800.0d) {
                if (f2 < -800.0d) {
                    z = false;
                } else if (u.b(u.this) <= u.e(u.this) / 2) {
                    z = u.b(u.this) < u.e(u.this) / 2 ? false : false;
                }
            }
            if (u.h(u.this).settleCapturedViewAt(0, z ? u.e(u.this) : u.c(u.this))) {
                ViewCompat.postInvalidateOnAnimation(u.this);
            }
        }

        @Override // android.support.v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            return view == u.g(u.this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(Context context, com.facebook.ads.internal.view.component.a.l lVar, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/component/a/l;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, lVar, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/component/a/l;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private u(Context p1, com.facebook.ads.internal.view.component.a.l p2, int p3, int p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/component/a/l;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/u;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/component/a/l;II)V")) {
            return;
        }
        super(p1);
        this.d = true;
        this.e = 0;
        this.f = 0;
        this.b = ViewDragHelper.create(this, 1.0f, new b());
        this.a = p2;
        this.i = p4;
        this.a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.g = p3;
        this.h = this.g;
        this.a.offsetTopAndBottom(this.g);
        this.f = this.g;
        com.facebook.ads.internal.view.component.a.l lVar = this.a;
        if (lVar != null) {
            addView(lVar);
        }
        setBackgroundColor(0);
    }

    static /* synthetic */ int a(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;)I");
        int iSafedk_u_a_97b97303286213cb0336da44c1f33e44 = safedk_u_a_97b97303286213cb0336da44c1f33e44(uVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;)I");
        return iSafedk_u_a_97b97303286213cb0336da44c1f33e44;
    }

    static /* synthetic */ int a(u uVar, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;I)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;I)I");
        int iSafedk_u_a_6f37afe57bf5181ea8f8db0b9ad67f54 = safedk_u_a_6f37afe57bf5181ea8f8db0b9ad67f54(uVar, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;I)I");
        return iSafedk_u_a_6f37afe57bf5181ea8f8db0b9ad67f54;
    }

    static /* synthetic */ boolean a(u uVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;Z)Z");
        boolean zSafedk_u_a_5f74ddc665983cde9c3d08533c3c7d61 = safedk_u_a_5f74ddc665983cde9c3d08533c3c7d61(uVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->a(Lcom/facebook/ads/internal/view/u;Z)Z");
        return zSafedk_u_a_5f74ddc665983cde9c3d08533c3c7d61;
    }

    static /* synthetic */ int b(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->b(Lcom/facebook/ads/internal/view/u;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->b(Lcom/facebook/ads/internal/view/u;)I");
        int iSafedk_u_b_36d8266e31cd9b123fc8778f4b3e284c = safedk_u_b_36d8266e31cd9b123fc8778f4b3e284c(uVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->b(Lcom/facebook/ads/internal/view/u;)I");
        return iSafedk_u_b_36d8266e31cd9b123fc8778f4b3e284c;
    }

    static /* synthetic */ int b(u uVar, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->b(Lcom/facebook/ads/internal/view/u;I)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->b(Lcom/facebook/ads/internal/view/u;I)I");
        int iSafedk_u_b_c8910e9f9599dcac01407c81e91fc593 = safedk_u_b_c8910e9f9599dcac01407c81e91fc593(uVar, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->b(Lcom/facebook/ads/internal/view/u;I)I");
        return iSafedk_u_b_c8910e9f9599dcac01407c81e91fc593;
    }

    static /* synthetic */ int c(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->c(Lcom/facebook/ads/internal/view/u;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->c(Lcom/facebook/ads/internal/view/u;)I");
        int iSafedk_u_c_d761d4abc2a063ce4996e10385efe547 = safedk_u_c_d761d4abc2a063ce4996e10385efe547(uVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->c(Lcom/facebook/ads/internal/view/u;)I");
        return iSafedk_u_c_d761d4abc2a063ce4996e10385efe547;
    }

    private void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->d()V");
            safedk_u_d_3cdcaeb65febc772fc7b7b88d7e41025();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->d()V");
        }
    }

    static /* synthetic */ void d(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->d(Lcom/facebook/ads/internal/view/u;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->d(Lcom/facebook/ads/internal/view/u;)V");
            safedk_u_d_ecc50dea7b8a13fac38abd9d63a619cf(uVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->d(Lcom/facebook/ads/internal/view/u;)V");
        }
    }

    static /* synthetic */ int e(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->e(Lcom/facebook/ads/internal/view/u;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->e(Lcom/facebook/ads/internal/view/u;)I");
        int iSafedk_u_e_fd3d36aa49ecd0f4154d84e00da5e787 = safedk_u_e_fd3d36aa49ecd0f4154d84e00da5e787(uVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->e(Lcom/facebook/ads/internal/view/u;)I");
        return iSafedk_u_e_fd3d36aa49ecd0f4154d84e00da5e787;
    }

    static /* synthetic */ void f(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->f(Lcom/facebook/ads/internal/view/u;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->f(Lcom/facebook/ads/internal/view/u;)V");
            safedk_u_f_3c143324e6664e5c4f74a34f881e6762(uVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->f(Lcom/facebook/ads/internal/view/u;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.component.a.l g(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->g(Lcom/facebook/ads/internal/view/u;)Lcom/facebook/ads/internal/view/component/a/l;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.a.l) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a/l;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->g(Lcom/facebook/ads/internal/view/u;)Lcom/facebook/ads/internal/view/component/a/l;");
        com.facebook.ads.internal.view.component.a.l lVarSafedk_u_g_df59b9936b86c33b04c29d82ed6dab15 = safedk_u_g_df59b9936b86c33b04c29d82ed6dab15(uVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->g(Lcom/facebook/ads/internal/view/u;)Lcom/facebook/ads/internal/view/component/a/l;");
        return lVarSafedk_u_g_df59b9936b86c33b04c29d82ed6dab15;
    }

    static /* synthetic */ ViewDragHelper h(u uVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->h(Lcom/facebook/ads/internal/view/u;)Landroid/support/v4/widget/ViewDragHelper;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->h(Lcom/facebook/ads/internal/view/u;)Landroid/support/v4/widget/ViewDragHelper;");
        ViewDragHelper viewDragHelperSafedk_u_h_6935cfd4bc461f2e8de6fef5e0f3acc3 = safedk_u_h_6935cfd4bc461f2e8de6fef5e0f3acc3(uVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->h(Lcom/facebook/ads/internal/view/u;)Landroid/support/v4/widget/ViewDragHelper;");
        return viewDragHelperSafedk_u_h_6935cfd4bc461f2e8de6fef5e0f3acc3;
    }

    static boolean safedk_u_a_5f74ddc665983cde9c3d08533c3c7d61(u p0, boolean p1) {
        p0.d = p1;
        return p1;
    }

    static int safedk_u_a_6f37afe57bf5181ea8f8db0b9ad67f54(u p0, int p1) {
        p0.e = p1;
        return p1;
    }

    static int safedk_u_a_97b97303286213cb0336da44c1f33e44(u p0) {
        return p0.e;
    }

    static int safedk_u_b_36d8266e31cd9b123fc8778f4b3e284c(u p0) {
        return p0.h;
    }

    static int safedk_u_b_c8910e9f9599dcac01407c81e91fc593(u p0, int p1) {
        p0.h = p1;
        return p1;
    }

    static int safedk_u_c_d761d4abc2a063ce4996e10385efe547(u p0) {
        return p0.i;
    }

    private void safedk_u_d_3cdcaeb65febc772fc7b7b88d7e41025() {
        this.d = true;
        if (this.c != null) {
            this.c.a();
        }
    }

    static void safedk_u_d_ecc50dea7b8a13fac38abd9d63a619cf(u p0) {
        p0.d = false;
        if (p0.c != null) {
            p0.c.b();
        }
    }

    static int safedk_u_e_fd3d36aa49ecd0f4154d84e00da5e787(u p0) {
        return p0.g;
    }

    static void safedk_u_f_3c143324e6664e5c4f74a34f881e6762(u p0) {
        p0.d();
    }

    static com.facebook.ads.internal.view.component.a.l safedk_u_g_df59b9936b86c33b04c29d82ed6dab15(u p0) {
        return p0.a;
    }

    static ViewDragHelper safedk_u_h_6935cfd4bc461f2e8de6fef5e0f3acc3(u p0) {
        return p0.b;
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->a()V");
            safedk_u_a_70187cd434e0feded476c59f789cb28e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->a()V");
        }
    }

    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->b()V");
            safedk_u_b_eed58eb21ad0abc316a721b08674eb0b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->b()V");
        }
    }

    public boolean c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->c()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->c()Z");
        boolean zSafedk_u_c_93aa32acbee8b48c701be99903a78fc9 = safedk_u_c_93aa32acbee8b48c701be99903a78fc9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->c()Z");
        return zSafedk_u_c_93aa32acbee8b48c701be99903a78fc9;
    }

    @Override // android.view.View
    public void computeScroll() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->computeScroll()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.computeScroll();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->computeScroll()V");
        safedk_u_computeScroll_b38eb55ab94b1c6144a550976bd55720();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->computeScroll()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_u_onInterceptTouchEvent_02c46991f922ca68aee959a8d423beac = safedk_u_onInterceptTouchEvent_02c46991f922ca68aee959a8d423beac(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_u_onInterceptTouchEvent_02c46991f922ca68aee959a8d423beac;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->onLayout(ZIIII)V");
        safedk_u_onLayout_33a521dbd8910c983e9c93bb90576c33(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->onLayout(ZIIII)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_u_onTouchEvent_b462bf88e94b3d42b287dd4070044bf5 = safedk_u_onTouchEvent_b462bf88e94b3d42b287dd4070044bf5(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_u_onTouchEvent_b462bf88e94b3d42b287dd4070044bf5;
    }

    public void safedk_u_a_70187cd434e0feded476c59f789cb28e() {
        this.a.offsetTopAndBottom(this.g);
        this.f = this.g;
        d();
    }

    public void safedk_u_b_eed58eb21ad0abc316a721b08674eb0b() {
        this.a.offsetTopAndBottom(this.i);
        this.f = this.i;
    }

    public boolean safedk_u_c_93aa32acbee8b48c701be99903a78fc9() {
        return this.d;
    }

    public void safedk_u_computeScroll_b38eb55ab94b1c6144a550976bd55720() {
        if (this.b.continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        } else {
            this.f = this.a.getTop();
        }
    }

    public boolean safedk_u_onInterceptTouchEvent_02c46991f922ca68aee959a8d423beac(MotionEvent p0) {
        return this.d && this.b.isViewUnder(this.a, (int) p0.getX(), (int) p0.getY()) && this.a.getScrollY() == 0;
    }

    protected void safedk_u_onLayout_33a521dbd8910c983e9c93bb90576c33(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        this.a.offsetTopAndBottom(this.f);
    }

    public boolean safedk_u_onTouchEvent_b462bf88e94b3d42b287dd4070044bf5(MotionEvent p0) {
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        this.a.a(p0);
        if (!this.b.isViewUnder(this.a, x, y)) {
            return super.onTouchEvent(p0);
        }
        this.b.processTouchEvent(p0);
        return true;
    }

    public void safedk_u_setDragListener_7d424b1597e1bd863ae5b5ee87694cfb(a p0) {
        this.c = p0;
    }

    public void safedk_u_setDragRange_7b2d8ecf46a44d77c60271945a5e110b(int p0) {
        this.g = p0;
        this.b.smoothSlideViewTo(this.a, 0, this.g);
    }

    public void setDragListener(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->setDragListener(Lcom/facebook/ads/internal/view/u$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->setDragListener(Lcom/facebook/ads/internal/view/u$a;)V");
            safedk_u_setDragListener_7d424b1597e1bd863ae5b5ee87694cfb(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->setDragListener(Lcom/facebook/ads/internal/view/u$a;)V");
        }
    }

    public void setDragRange(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/u;->setDragRange(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/u;->setDragRange(I)V");
            safedk_u_setDragRange_7b2d8ecf46a44d77c60271945a5e110b(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/u;->setDragRange(I)V");
        }
    }
}
