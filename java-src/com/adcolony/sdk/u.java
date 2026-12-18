package com.adcolony.sdk;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class u extends GLSurfaceView {
    v a;
    int b;
    int c;
    int d;
    int e;
    int f;
    String g;
    boolean h;
    c i;
    af j;
    boolean k;

    /* JADX WARN: Illegal instructions before constructor call */
    u(Context context, af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->a()V");
            safedk_u_a_4e929f945657ff606bab9430e2d7471f();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->a()V");
        }
    }

    boolean a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->a(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->a(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_u_a_3b5016d3dd6aac73564fe6c4635ad9ef = safedk_u_a_3b5016d3dd6aac73564fe6c4635ad9ef(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->a(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_u_a_3b5016d3dd6aac73564fe6c4635ad9ef;
    }

    void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->b(Lcom/adcolony/sdk/af;)V");
            safedk_u_b_80938e1b550bac788a6671a3127b9fd0(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    boolean b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->b()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->b()Z");
        boolean zSafedk_u_b_1fa040323429ea8ebaee81b58f99c140 = safedk_u_b_1fa040323429ea8ebaee81b58f99c140();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->b()Z");
        return zSafedk_u_b_1fa040323429ea8ebaee81b58f99c140;
    }

    void c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->c(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->c(Lcom/adcolony/sdk/af;)V");
            safedk_u_c_ae2ca269e8d2edc658180e417114cc64(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->c(Lcom/adcolony/sdk/af;)V");
        }
    }

    @Override // android.opengl.GLSurfaceView
    protected void finalize() throws Throwable {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->finalize()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.finalize();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->finalize()V");
        safedk_u_finalize_ead790a47b50a167ffe70792db3a1313();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->finalize()V");
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/u;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_u_onTouchEvent_7c294ebfa28763090b70f3ff107b4ff8 = safedk_u_onTouchEvent_7c294ebfa28763090b70f3ff107b4ff8(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/u;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_u_onTouchEvent_7c294ebfa28763090b70f3ff107b4ff8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private u(Context p1, af p2, int p3, c p4, StartTimeStats p5) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/u;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/u;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1);
        setEGLContextClientVersion(2);
        setPreserveEGLContextOnPause(true);
        this.b = p3;
        this.j = p2;
        this.i = p4;
    }

    public boolean safedk_u_onTouchEvent_7c294ebfa28763090b70f3ff107b4ff8(MotionEvent p0) {
        l lVarA = a.a();
        d dVarM = lVarA.m();
        int action = p0.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "view_id", this.b);
        y.a(jSONObjectA, "ad_session_id", this.g);
        y.b(jSONObjectA, "container_x", this.c + x);
        y.b(jSONObjectA, "container_y", this.d + y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.i.d());
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.i.c(), jSONObjectA).b();
                break;
            case 1:
                if (!this.i.r()) {
                    lVarA.a(dVarM.f().get(this.g));
                }
                new af("AdContainer.on_touch_ended", this.i.c(), jSONObjectA).b();
                break;
            case 2:
                new af("AdContainer.on_touch_moved", this.i.c(), jSONObjectA).b();
                break;
            case 3:
                new af("AdContainer.on_touch_cancelled", this.i.c(), jSONObjectA).b();
                break;
            case 5:
                int action2 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action2)) + this.c);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action2)) + this.d);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action2));
                new af("AdContainer.on_touch_began", this.i.c(), jSONObjectA).b();
                break;
            case 6:
                int action3 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action3)) + this.c);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action3)) + this.d);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                if (!this.i.r()) {
                    lVarA.a(dVarM.f().get(this.g));
                }
                new af("AdContainer.on_touch_ended", this.i.c(), jSONObjectA).b();
                break;
        }
        return true;
    }

    void safedk_u_a_4e929f945657ff606bab9430e2d7471f() {
        JSONObject jSONObjectC = this.j.c();
        this.g = y.b(jSONObjectC, "ad_session_id");
        this.c = y.c(jSONObjectC, "x");
        this.d = y.c(jSONObjectC, "y");
        this.e = y.c(jSONObjectC, "width");
        this.f = y.c(jSONObjectC, "height");
        this.h = y.d(jSONObjectC, "transparent");
        setEGLConfigChooser(8, 8, 8, 8, 16, 8);
        if (this.h) {
            getHolder().setFormat(-3);
            setZOrderOnTop(true);
        } else {
            getHolder().setFormat(1);
        }
        this.a = new v(this, true, this.g);
        setRenderer(this.a);
        this.i.n().add(a.a("RenderView.set_visible", new ah() { // from class: com.adcolony.sdk.u.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (u.this.a(afVar)) {
                    u.this.c(afVar);
                }
            }
        }, true));
        this.i.n().add(a.a("RenderView.set_bounds", new ah() { // from class: com.adcolony.sdk.u.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (u.this.a(afVar)) {
                    u.this.b(afVar);
                }
            }
        }, true));
        this.i.o().add("RenderView.set_visible");
        this.i.o().add("RenderView.set_bounds");
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.e, this.f);
        layoutParams.setMargins(this.c, this.d, 0, 0);
        layoutParams.gravity = 0;
        c cVar = this.i;
        if (this != null) {
            cVar.addView(this, layoutParams);
        }
    }

    boolean safedk_u_b_1fa040323429ea8ebaee81b58f99c140() {
        if (this.k) {
            return false;
        }
        this.k = true;
        this.a.a();
        return true;
    }

    protected void safedk_u_finalize_ead790a47b50a167ffe70792db3a1313() throws Throwable {
        b();
    }

    boolean safedk_u_a_3b5016d3dd6aac73564fe6c4635ad9ef(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.b && y.c(jSONObjectC, "container_id") == this.i.d() && y.b(jSONObjectC, "ad_session_id").equals(this.i.b());
    }

    void safedk_u_b_80938e1b550bac788a6671a3127b9fd0(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.c = y.c(jSONObjectC, "x");
        this.d = y.c(jSONObjectC, "y");
        this.e = y.c(jSONObjectC, "width");
        this.f = y.c(jSONObjectC, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.c, this.d, 0, 0);
        layoutParams.width = this.e;
        layoutParams.height = this.f;
        setLayoutParams(layoutParams);
        getHolder().setFixedSize(this.e, this.f);
    }

    void safedk_u_c_ae2ca269e8d2edc658180e417114cc64(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }
}
