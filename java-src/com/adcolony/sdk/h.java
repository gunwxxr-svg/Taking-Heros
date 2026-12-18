package com.adcolony.sdk;

import android.content.Context;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class h extends View {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private String f;
    private String g;
    private c h;
    private af i;

    /* JADX WARN: Illegal instructions before constructor call */
    h(Context context, af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/h;->a()V");
            safedk_h_a_6816c633d5a47c3b5f57677311daa293();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;->a()V");
        }
    }

    boolean a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;->a(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/h;->a(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_h_a_5c0913abf917012083a25da16d5701e2 = safedk_h_a_5c0913abf917012083a25da16d5701e2(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;->a(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_h_a_5c0913abf917012083a25da16d5701e2;
    }

    void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/h;->b(Lcom/adcolony/sdk/af;)V");
            safedk_h_b_14ef70f0f9d2b426b32437db444c18b3(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    void c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;->c(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/h;->c(Lcom/adcolony/sdk/af;)V");
            safedk_h_c_f3f826214efd9b06a047d33790558d6f(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;->c(Lcom/adcolony/sdk/af;)V");
        }
    }

    void d(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;->d(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/h;->d(Lcom/adcolony/sdk/af;)V");
            safedk_h_d_cfbf891cce6fb2642f168684dc47cb8d(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;->d(Lcom/adcolony/sdk/af;)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/h;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_h_onTouchEvent_b7db3c624fe2b545e74fbc632c3773e2 = safedk_h_onTouchEvent_b7db3c624fe2b545e74fbc632c3773e2(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/h;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_h_onTouchEvent_b7db3c624fe2b545e74fbc632c3773e2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private h(Context p1, af p2, int p3, c p4, StartTimeStats p5) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/h;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/h;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1);
        this.h = p4;
        this.i = p2;
        this.a = p3;
    }

    boolean safedk_h_a_5c0913abf917012083a25da16d5701e2(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.a && y.c(jSONObjectC, "container_id") == this.h.d() && y.b(jSONObjectC, "ad_session_id").equals(this.h.b());
    }

    void safedk_h_a_6816c633d5a47c3b5f57677311daa293() {
        JSONObject jSONObjectC = this.i.c();
        this.g = y.b(jSONObjectC, "ad_session_id");
        this.b = y.c(jSONObjectC, "x");
        this.c = y.c(jSONObjectC, "y");
        this.d = y.c(jSONObjectC, "width");
        this.e = y.c(jSONObjectC, "height");
        this.f = y.b(jSONObjectC, "color");
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d, this.e);
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.gravity = 0;
        c cVar = this.h;
        if (this != null) {
            cVar.addView(this, layoutParams);
        }
        setBackgroundColor(aw.g(this.f));
        this.h.n().add(a.a("ColorView.set_bounds", new ah() { // from class: com.adcolony.sdk.h.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (h.this.a(afVar)) {
                    h.this.b(afVar);
                }
            }
        }, true));
        this.h.n().add(a.a("ColorView.set_visible", new ah() { // from class: com.adcolony.sdk.h.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (h.this.a(afVar)) {
                    h.this.d(afVar);
                }
            }
        }, true));
        this.h.n().add(a.a("ColorView.set_color", new ah() { // from class: com.adcolony.sdk.h.3
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (h.this.a(afVar)) {
                    h.this.c(afVar);
                }
            }
        }, true));
        this.h.o().add("ColorView.set_bounds");
        this.h.o().add("ColorView.set_visible");
        this.h.o().add("ColorView.set_color");
    }

    public boolean safedk_h_onTouchEvent_b7db3c624fe2b545e74fbc632c3773e2(MotionEvent p0) {
        l lVarA = a.a();
        d dVarM = lVarA.m();
        int action = p0.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "view_id", this.a);
        y.a(jSONObjectA, "ad_session_id", this.g);
        y.b(jSONObjectA, "container_x", this.b + x);
        y.b(jSONObjectA, "container_y", this.c + y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.h.d());
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.h.c(), jSONObjectA).b();
                break;
            case 1:
                if (!this.h.r()) {
                    lVarA.a(dVarM.f().get(this.g));
                }
                new af("AdContainer.on_touch_ended", this.h.c(), jSONObjectA).b();
                break;
            case 2:
                new af("AdContainer.on_touch_moved", this.h.c(), jSONObjectA).b();
                break;
            case 3:
                new af("AdContainer.on_touch_cancelled", this.h.c(), jSONObjectA).b();
                break;
            case 5:
                int action2 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action2)) + this.b);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action2)) + this.c);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action2));
                new af("AdContainer.on_touch_began", this.h.c(), jSONObjectA).b();
                break;
            case 6:
                int action3 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action3)) + this.b);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action3)) + this.c);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                if (!this.h.r()) {
                    lVarA.a(dVarM.f().get(this.g));
                }
                new af("AdContainer.on_touch_ended", this.h.c(), jSONObjectA).b();
                break;
        }
        return true;
    }

    void safedk_h_b_14ef70f0f9d2b426b32437db444c18b3(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.b = y.c(jSONObjectC, "x");
        this.c = y.c(jSONObjectC, "y");
        this.d = y.c(jSONObjectC, "width");
        this.e = y.c(jSONObjectC, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.width = this.d;
        layoutParams.height = this.e;
        setLayoutParams(layoutParams);
    }

    void safedk_h_c_f3f826214efd9b06a047d33790558d6f(af p0) {
        setBackgroundColor(aw.g(y.b(p0.c(), "color")));
    }

    void safedk_h_d_cfbf891cce6fb2642f168684dc47cb8d(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }
}
