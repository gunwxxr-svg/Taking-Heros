package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class au extends Button {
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
    au(Context context, int i, af afVar, int i2, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;ILcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, afVar, i2, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;ILcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    au(Context context, af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    int a(boolean z, int i) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->a(ZI)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->a(ZI)I");
        int iSafedk_au_a_06bfd977e5c7fb22c12fe234afcf175b = safedk_au_a_06bfd977e5c7fb22c12fe234afcf175b(z, i);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->a(ZI)I");
        return iSafedk_au_a_06bfd977e5c7fb22c12fe234afcf175b;
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->a()V");
            safedk_au_a_967c0445986bb87e98297936f31d78cf();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->a()V");
        }
    }

    void a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->a(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->a(Lcom/adcolony/sdk/af;)V");
            safedk_au_a_d73152b6d39791f170553671363375ee(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->a(Lcom/adcolony/sdk/af;)V");
        }
    }

    void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->b(Lcom/adcolony/sdk/af;)V");
            safedk_au_b_5850b4586f8b24637f82bb13254cc89b(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    boolean c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->c(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->c(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_au_c_d1c20fbf1c4bc219098085ca729a25f8 = safedk_au_c_d1c20fbf1c4bc219098085ca729a25f8(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->c(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_au_c_d1c20fbf1c4bc219098085ca729a25f8;
    }

    void d(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->d(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->d(Lcom/adcolony/sdk/af;)V");
            safedk_au_d_2520980b781466e330732eda91833c25(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->d(Lcom/adcolony/sdk/af;)V");
        }
    }

    void e(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->e(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->e(Lcom/adcolony/sdk/af;)V");
            safedk_au_e_a6eb6d792a54fea749607115a818229a(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->e(Lcom/adcolony/sdk/af;)V");
        }
    }

    void f(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->f(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->f(Lcom/adcolony/sdk/af;)V");
            safedk_au_f_0b4473e9b69d3f685f420363062304e0(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->f(Lcom/adcolony/sdk/af;)V");
        }
    }

    void g(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->g(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->g(Lcom/adcolony/sdk/af;)V");
            safedk_au_g_83a12dfcd0422c851dd6c6cb5cc107ca(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->g(Lcom/adcolony/sdk/af;)V");
        }
    }

    void h(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->h(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->h(Lcom/adcolony/sdk/af;)V");
            safedk_au_h_a6c0aaad484b5292e259bb2162962f34(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->h(Lcom/adcolony/sdk/af;)V");
        }
    }

    void i(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->i(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->i(Lcom/adcolony/sdk/af;)V");
            safedk_au_i_84f741e0901ec0d656f893aed2d8d8a0(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->i(Lcom/adcolony/sdk/af;)V");
        }
    }

    void j(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->j(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->j(Lcom/adcolony/sdk/af;)V");
            safedk_au_j_9663c9bfd23e7f14575e6870eb3f2e5c(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->j(Lcom/adcolony/sdk/af;)V");
        }
    }

    void k(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->k(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->k(Lcom/adcolony/sdk/af;)V");
            safedk_au_k_b9a8bc84f9ae99107c303c73f547f908(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->k(Lcom/adcolony/sdk/af;)V");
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
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/au;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_au_onTouchEvent_2e7f0513d633f0dd51f8d52ff6f40bfb = safedk_au_onTouchEvent_2e7f0513d633f0dd51f8d52ff6f40bfb(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/au;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_au_onTouchEvent_2e7f0513d633f0dd51f8d52ff6f40bfb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private au(Context p1, af p2, int p3, c p4, StartTimeStats p5) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private au(Context p1, int p2, af p3, int p4, c p5, StartTimeStats p6) {
        super(p1, null, p2);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;ILcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/au;-><init>(Landroid/content/Context;ILcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1, null, p2);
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
        this.m = p4;
        this.B = p3;
        this.A = p5;
    }

    void safedk_au_a_d73152b6d39791f170553671363375ee(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.u = y.c(jSONObjectC, "x");
        this.v = y.c(jSONObjectC, "y");
        setGravity(a(true, this.u) | a(false, this.v));
    }

    int safedk_au_a_06bfd977e5c7fb22c12fe234afcf175b(boolean p0, int p1) {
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

    void safedk_au_b_5850b4586f8b24637f82bb13254cc89b(af p0) {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "text", getText().toString());
        p0.a(jSONObjectA).b();
    }

    public boolean safedk_au_onTouchEvent_2e7f0513d633f0dd51f8d52ff6f40bfb(MotionEvent p0) {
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
        y.a(jSONObjectA, "ad_session_id", this.z);
        y.b(jSONObjectA, "container_x", this.n + x);
        y.b(jSONObjectA, "container_y", this.o + y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.A.getId());
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.A.c(), jSONObjectA).b();
                break;
            case 1:
                if (!this.A.r()) {
                    lVarA.a(dVarM.f().get(this.z));
                }
                if (x > 0 && x < getWidth() && y > 0 && y < getHeight()) {
                    new af("AdContainer.on_touch_ended", this.A.c(), jSONObjectA).b();
                } else {
                    new af("AdContainer.on_touch_cancelled", this.A.c(), jSONObjectA).b();
                }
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
                int x2 = (int) p0.getX(action3);
                int y2 = (int) p0.getY(action3);
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action3)) + this.n);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action3)) + this.o);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                if (!this.A.r()) {
                    lVarA.a(dVarM.f().get(this.z));
                }
                if (x2 > 0 && x2 < getWidth() && y2 > 0 && y2 < getHeight()) {
                    new af("AdContainer.on_touch_ended", this.A.c(), jSONObjectA).b();
                } else {
                    new af("AdContainer.on_touch_cancelled", this.A.c(), jSONObjectA).b();
                }
                break;
        }
        return true;
    }

    boolean safedk_au_c_d1c20fbf1c4bc219098085ca729a25f8(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.m && y.c(jSONObjectC, "container_id") == this.A.d() && y.b(jSONObjectC, "ad_session_id").equals(this.A.b());
    }

    void safedk_au_a_967c0445986bb87e98297936f31d78cf() {
        int iO;
        int iO2;
        JSONObject jSONObjectC = this.B.c();
        this.z = y.b(jSONObjectC, "ad_session_id");
        this.n = y.c(jSONObjectC, "x");
        this.o = y.c(jSONObjectC, "y");
        this.p = y.c(jSONObjectC, "width");
        this.q = y.c(jSONObjectC, "height");
        this.s = y.c(jSONObjectC, "font_family");
        this.r = y.c(jSONObjectC, "font_style");
        this.t = y.c(jSONObjectC, "font_size");
        this.w = y.b(jSONObjectC, "background_color");
        this.x = y.b(jSONObjectC, "font_color");
        this.y = y.b(jSONObjectC, "text");
        this.u = y.c(jSONObjectC, "align_x");
        this.v = y.c(jSONObjectC, "align_y");
        l lVarA = a.a();
        if (this.y.equals("")) {
            this.y = DrawableConstants.CtaButton.DEFAULT_CTA_TEXT;
        }
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = y.d(jSONObjectC, "wrap_content") ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(this.p, this.q);
        layoutParams.gravity = 0;
        setText(this.y);
        setTextSize(this.t);
        if (y.d(jSONObjectC, "overlay")) {
            this.n = 0;
            this.o = 0;
            iO2 = (int) (lVarA.c.o() * 6.0f);
            iO = (int) (lVarA.c.o() * 6.0f);
            int iO3 = (int) (lVarA.c.o() * 4.0f);
            setPadding(iO3, iO3, iO3, iO3);
            layoutParams.gravity = 85;
        } else {
            iO = 0;
            iO2 = 0;
        }
        layoutParams.setMargins(this.n, this.o, iO2, iO);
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
        setGravity(a(true, this.u) | a(false, this.v));
        if (!this.w.equals("")) {
            setBackgroundColor(aw.g(this.w));
        }
        if (!this.x.equals("")) {
            setTextColor(aw.g(this.x));
        }
        this.A.n().add(a.a("TextView.set_visible", new ah() { // from class: com.adcolony.sdk.au.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.k(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_bounds", new ah() { // from class: com.adcolony.sdk.au.3
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.d(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_font_color", new ah() { // from class: com.adcolony.sdk.au.4
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.f(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_background_color", new ah() { // from class: com.adcolony.sdk.au.5
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.e(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_typeface", new ah() { // from class: com.adcolony.sdk.au.6
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.j(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_font_size", new ah() { // from class: com.adcolony.sdk.au.7
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.g(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_font_style", new ah() { // from class: com.adcolony.sdk.au.8
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.h(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.get_text", new ah() { // from class: com.adcolony.sdk.au.9
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.b(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.set_text", new ah() { // from class: com.adcolony.sdk.au.10
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.i(afVar);
                }
            }
        }, true));
        this.A.n().add(a.a("TextView.align", new ah() { // from class: com.adcolony.sdk.au.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (au.this.c(afVar)) {
                    au.this.a(afVar);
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
        new aa.a().a("TextView added to layout").a(aa.d);
    }

    void safedk_au_d_2520980b781466e330732eda91833c25(af p0) {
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

    void safedk_au_e_a6eb6d792a54fea749607115a818229a(af p0) {
        this.w = y.b(p0.c(), "background_color");
        setBackgroundColor(aw.g(this.w));
    }

    void safedk_au_f_0b4473e9b69d3f685f420363062304e0(af p0) {
        this.x = y.b(p0.c(), "font_color");
        setTextColor(aw.g(this.x));
    }

    void safedk_au_g_83a12dfcd0422c851dd6c6cb5cc107ca(af p0) {
        this.t = y.c(p0.c(), "font_size");
        setTextSize(this.t);
    }

    void safedk_au_h_a6c0aaad484b5292e259bb2162962f34(af p0) {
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

    void safedk_au_i_84f741e0901ec0d656f893aed2d8d8a0(af p0) {
        this.y = y.b(p0.c(), "text");
        setText(this.y);
    }

    void safedk_au_j_9663c9bfd23e7f14575e6870eb3f2e5c(af p0) {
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

    void safedk_au_k_b9a8bc84f9ae99107c303c73f547f908(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }
}
