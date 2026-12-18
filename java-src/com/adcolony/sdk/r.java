package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class r extends EditText {
    private c A;
    private af B;
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private String w;
    private String x;
    private String y;
    private String z;

    /* JADX WARN: Illegal instructions before constructor call */
    r(Context context, af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    int a(boolean z, int i) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->a(ZI)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->a(ZI)I");
        int iSafedk_r_a_e2d31c5f51f21651db9c5a897d10879e = safedk_r_a_e2d31c5f51f21651db9c5a897d10879e(z, i);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->a(ZI)I");
        return iSafedk_r_a_e2d31c5f51f21651db9c5a897d10879e;
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->a()V");
            safedk_r_a_def4010289bd36e9b10c25ee55496f3c();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->a()V");
        }
    }

    void a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->a(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->a(Lcom/adcolony/sdk/af;)V");
            safedk_r_a_b57049e8ed0a8a4d0efe5b20ecd7f718(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->a(Lcom/adcolony/sdk/af;)V");
        }
    }

    boolean b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->b(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->b(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_r_b_7ab37e1f26f9da868e4b1128247bbbb9 = safedk_r_b_7ab37e1f26f9da868e4b1128247bbbb9(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->b(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_r_b_7ab37e1f26f9da868e4b1128247bbbb9;
    }

    void c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->c(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->c(Lcom/adcolony/sdk/af;)V");
            safedk_r_c_93c5c228b48ed759e32acb618cc900a3(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->c(Lcom/adcolony/sdk/af;)V");
        }
    }

    void d(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->d(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->d(Lcom/adcolony/sdk/af;)V");
            safedk_r_d_9ecf46031d62b1b7c00db99ed5de1b8b(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->d(Lcom/adcolony/sdk/af;)V");
        }
    }

    void e(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->e(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->e(Lcom/adcolony/sdk/af;)V");
            safedk_r_e_c35e7510c507a4a1a0b60ec465e6bcc5(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->e(Lcom/adcolony/sdk/af;)V");
        }
    }

    void f(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->f(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->f(Lcom/adcolony/sdk/af;)V");
            safedk_r_f_6659ffac51be12b22b920dbc258ccba2(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->f(Lcom/adcolony/sdk/af;)V");
        }
    }

    void g(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->g(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->g(Lcom/adcolony/sdk/af;)V");
            safedk_r_g_4cf832e6205c6d3d27419027079ccf41(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->g(Lcom/adcolony/sdk/af;)V");
        }
    }

    void h(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->h(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->h(Lcom/adcolony/sdk/af;)V");
            safedk_r_h_da4878bc797a78b38c9451baf83fa954(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->h(Lcom/adcolony/sdk/af;)V");
        }
    }

    void i(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->i(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->i(Lcom/adcolony/sdk/af;)V");
            safedk_r_i_d5c5f4172a424d9a93db9fd8099f42a6(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->i(Lcom/adcolony/sdk/af;)V");
        }
    }

    void j(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->j(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->j(Lcom/adcolony/sdk/af;)V");
            safedk_r_j_cfaa992c1b0122e8366a89da9dcb6d85(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->j(Lcom/adcolony/sdk/af;)V");
        }
    }

    void k(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->k(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->k(Lcom/adcolony/sdk/af;)V");
            safedk_r_k_276910156f70c181db14bef35a91e0eb(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->k(Lcom/adcolony/sdk/af;)V");
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/r;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_r_onTouchEvent_eef5618dadd003efbb4880f8642df375 = safedk_r_onTouchEvent_eef5618dadd003efbb4880f8642df375(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/r;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_r_onTouchEvent_eef5618dadd003efbb4880f8642df375;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private r(Context p1, af p2, int p3, c p4, StartTimeStats p5) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/r;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/r;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1);
        this.a = 0;
        this.b = 1;
        this.c = 2;
        this.d = 3;
        this.e = 1;
        this.f = 2;
        this.g = 3;
        this.h = 0;
        this.i = 1;
        this.j = 2;
        this.k = 1;
        this.l = 2;
        this.m = p3;
        this.B = p2;
        this.A = p4;
    }

    void safedk_r_a_b57049e8ed0a8a4d0efe5b20ecd7f718(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.u = y.c(jSONObjectC, "x");
        this.v = y.c(jSONObjectC, "y");
        setGravity(a(true, this.u) | a(false, this.v));
    }

    int safedk_r_a_e2d31c5f51f21651db9c5a897d10879e(boolean p0, int p1) {
        switch (p1) {
            case 0:
                if (p0) {
                    return 1;
                }
                return 16;
            case 1:
                if (p0) {
                    return 3;
                }
                return 48;
            case 2:
                if (p0) {
                    return 5;
                }
                return 80;
            default:
                return 17;
        }
    }

    public boolean safedk_r_onTouchEvent_eef5618dadd003efbb4880f8642df375(MotionEvent p0) {
        l lVarA = a.a();
        d dVarM = lVarA.m();
        int action = p0.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        JSONObject jSONObjectA = y.a();
        y.b(jSONObjectA, "view_id", this.m);
        y.a(jSONObjectA, "ad_session_id", this.w);
        y.b(jSONObjectA, "container_x", this.n + x);
        y.b(jSONObjectA, "container_y", this.o + y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.A.d());
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.A.c(), jSONObjectA).b();
                break;
            case 1:
                if (!this.A.r()) {
                    lVarA.a(dVarM.f().get(this.w));
                }
                new af("AdContainer.on_touch_ended", this.A.c(), jSONObjectA).b();
                break;
            case 2:
                new af("AdContainer.on_touch_moved", this.A.c(), jSONObjectA).b();
                break;
            case 3:
                new af("AdContainer.on_touch_cancelled", this.A.c(), jSONObjectA).b();
                break;
            case 5:
                int action2 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action2)) + this.n);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action2)) + this.o);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action2));
                new af("AdContainer.on_touch_began", this.A.c(), jSONObjectA).b();
                break;
            case 6:
                int action3 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action3)) + this.n);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action3)) + this.o);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                if (!this.A.r()) {
                    lVarA.a(dVarM.f().get(this.w));
                }
                new af("AdContainer.on_touch_ended", this.A.c(), jSONObjectA).b();
                break;
        }
        return true;
    }

    boolean safedk_r_b_7ab37e1f26f9da868e4b1128247bbbb9(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.m && y.c(jSONObjectC, "container_id") == this.A.d() && y.b(jSONObjectC, "ad_session_id").equals(this.A.b());
    }

    void safedk_r_a_def4010289bd36e9b10c25ee55496f3c() {
        JSONObject jSONObjectC = this.B.c();
        this.w = y.b(jSONObjectC, "ad_session_id");
        this.n = y.c(jSONObjectC, "x");
        this.o = y.c(jSONObjectC, "y");
        this.p = y.c(jSONObjectC, "width");
        this.q = y.c(jSONObjectC, "height");
        this.s = y.c(jSONObjectC, "font_family");
        this.r = y.c(jSONObjectC, "font_style");
        this.t = y.c(jSONObjectC, "font_size");
        this.x = y.b(jSONObjectC, "background_color");
        this.y = y.b(jSONObjectC, "font_color");
        this.z = y.b(jSONObjectC, "text");
        this.u = y.c(jSONObjectC, "align_x");
        this.v = y.c(jSONObjectC, "align_y");
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.p, this.q);
        layoutParams.setMargins(this.n, this.o, 0, 0);
        layoutParams.gravity = 0;
        c cVar = this.A;
        if (this != null) {
            cVar.addView(this, layoutParams);
        }
        switch (this.s) {
            case 0:
                setTypeface(Typeface.DEFAULT);
                break;
            case 1:
                setTypeface(Typeface.SERIF);
                break;
            case 2:
                setTypeface(Typeface.SANS_SERIF);
                break;
            case 3:
                setTypeface(Typeface.MONOSPACE);
                break;
        }
        switch (this.r) {
            case 0:
                setTypeface(getTypeface(), 0);
                break;
            case 1:
                setTypeface(getTypeface(), 1);
                break;
            case 2:
                setTypeface(getTypeface(), 2);
                break;
            case 3:
                setTypeface(getTypeface(), 3);
                break;
        }
        setText(this.z);
        setTextSize(this.t);
        setGravity(a(true, this.u) | a(false, this.v));
        if (!this.x.equals("")) {
            setBackgroundColor(aw.g(this.x));
        }
        if (!this.y.equals("")) {
            setTextColor(aw.g(this.y));
        }
        this.A.n().add(a.a("TextView.set_visible", new ah() { // from class: com.adcolony.sdk.r.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.k(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_bounds", new ah() { // from class: com.adcolony.sdk.r.3
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.d(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_font_color", new ah() { // from class: com.adcolony.sdk.r.4
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.f(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_background_color", new ah() { // from class: com.adcolony.sdk.r.5
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.e(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_typeface", new ah() { // from class: com.adcolony.sdk.r.6
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.j(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_font_size", new ah() { // from class: com.adcolony.sdk.r.7
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.g(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_font_style", new ah() { // from class: com.adcolony.sdk.r.8
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.h(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.get_text", new ah() { // from class: com.adcolony.sdk.r.9
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.c(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_text", new ah() { // from class: com.adcolony.sdk.r.10
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.i(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.align", new ah() { // from class: com.adcolony.sdk.r.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (r.this.b(afVar)) {
                    r.this.a(afVar);
                }
            }
        }, true));
        this.A.o().add("TextView.set_visible");
        this.A.o().add("TextView.set_bounds");
        this.A.o().add("TextView.set_font_color");
        this.A.o().add("TextView.set_background_color");
        this.A.o().add("TextView.set_typeface");
        this.A.o().add("TextView.set_font_size");
        this.A.o().add("TextView.set_font_style");
        this.A.o().add("TextView.get_text");
        this.A.o().add("TextView.set_text");
        this.A.o().add("TextView.align");
    }

    void safedk_r_c_93c5c228b48ed759e32acb618cc900a3(af p0) {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "text", getText().toString());
        p0.a(jSONObjectA).b();
    }

    void safedk_r_d_9ecf46031d62b1b7c00db99ed5de1b8b(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.n = y.c(jSONObjectC, "x");
        this.o = y.c(jSONObjectC, "y");
        this.p = y.c(jSONObjectC, "width");
        this.q = y.c(jSONObjectC, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.n, this.o, 0, 0);
        layoutParams.width = this.p;
        layoutParams.height = this.q;
        setLayoutParams(layoutParams);
    }

    void safedk_r_e_c35e7510c507a4a1a0b60ec465e6bcc5(af p0) {
        this.x = y.b(p0.c(), "background_color");
        setBackgroundColor(aw.g(this.x));
    }

    void safedk_r_f_6659ffac51be12b22b920dbc258ccba2(af p0) {
        this.y = y.b(p0.c(), "font_color");
        setTextColor(aw.g(this.y));
    }

    void safedk_r_g_4cf832e6205c6d3d27419027079ccf41(af p0) {
        this.t = y.c(p0.c(), "font_size");
        setTextSize(this.t);
    }

    void safedk_r_h_da4878bc797a78b38c9451baf83fa954(af p0) {
        int iC = y.c(p0.c(), "font_style");
        this.r = iC;
        switch (iC) {
            case 0:
                setTypeface(getTypeface(), 0);
                break;
            case 1:
                setTypeface(getTypeface(), 1);
                break;
            case 2:
                setTypeface(getTypeface(), 2);
                break;
            case 3:
                setTypeface(getTypeface(), 3);
                break;
        }
    }

    void safedk_r_i_d5c5f4172a424d9a93db9fd8099f42a6(af p0) {
        this.z = y.b(p0.c(), "text");
        setText(this.z);
    }

    void safedk_r_j_cfaa992c1b0122e8366a89da9dcb6d85(af p0) {
        int iC = y.c(p0.c(), "font_family");
        this.s = iC;
        switch (iC) {
            case 0:
                setTypeface(Typeface.DEFAULT);
                break;
            case 1:
                setTypeface(Typeface.SERIF);
                break;
            case 2:
                setTypeface(Typeface.SANS_SERIF);
                break;
            case 3:
                setTypeface(Typeface.MONOSPACE);
                break;
        }
    }

    void safedk_r_k_276910156f70c181db14bef35a91e0eb(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }
}
