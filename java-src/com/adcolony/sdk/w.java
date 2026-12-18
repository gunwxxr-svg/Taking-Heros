package com.adcolony.sdk;

import android.content.Context;
import android.net.Uri;
import android.support.v4.view.MotionEventCompat;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class w extends ImageView {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private boolean h;
    private String i;
    private String j;
    private af k;
    private c l;

    /* JADX WARN: Illegal instructions before constructor call */
    w(Context context, af afVar, int i, c cVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, i, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
    }

    private boolean a(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->a(Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->a(Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_w_a_a6dd08921a3e0941715d88189640995a = safedk_w_a_a6dd08921a3e0941715d88189640995a(afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->a(Lcom/adcolony/sdk/af;)Z");
        return zSafedk_w_a_a6dd08921a3e0941715d88189640995a;
    }

    static /* synthetic */ boolean a(w wVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->a(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->a(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)Z");
        boolean zSafedk_w_a_0885ac36925ecb116ac3a190b8a053cf = safedk_w_a_0885ac36925ecb116ac3a190b8a053cf(wVar, afVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->a(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)Z");
        return zSafedk_w_a_0885ac36925ecb116ac3a190b8a053cf;
    }

    private void b(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->b(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->b(Lcom/adcolony/sdk/af;)V");
            safedk_w_b_d64ce8f40a59c6eab104465bef4031fa(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->b(Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ void b(w wVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->b(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->b(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
            safedk_w_b_c367acfdd900ca9253f98e95a5ce8370(wVar, afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->b(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
        }
    }

    private void c(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->c(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->c(Lcom/adcolony/sdk/af;)V");
            safedk_w_c_b6cba3e256a1d6af581665e2f1f0d2aa(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->c(Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ void c(w wVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->c(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->c(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
            safedk_w_c_9db8ac7d18370d38c98fd2ed19eb1d3c(wVar, afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->c(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
        }
    }

    private void d(af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->d(Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->d(Lcom/adcolony/sdk/af;)V");
            safedk_w_d_314cd34ba9120fcff10d073a39042ceb(afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->d(Lcom/adcolony/sdk/af;)V");
        }
    }

    static /* synthetic */ void d(w wVar, af afVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->d(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->d(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
            safedk_w_d_3d13e6471f4d29732bd83542bbac2ed1(wVar, afVar);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->d(Lcom/adcolony/sdk/w;Lcom/adcolony/sdk/af;)V");
        }
    }

    void a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->a()V");
            safedk_w_a_c677b6d0297de9fa68196f97021591fb();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->a()V");
        }
    }

    int[] b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->b()[I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->b()[I");
        int[] iArrSafedk_w_b_eb9be54c624c2345916fae77a3f24766 = safedk_w_b_eb9be54c624c2345916fae77a3f24766();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->b()[I");
        return iArrSafedk_w_b_eb9be54c624c2345916fae77a3f24766;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/w;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_w_onTouchEvent_e2cdda25f4c2fdf9f6458c6a60b707f1 = safedk_w_onTouchEvent_e2cdda25f4c2fdf9f6458c6a60b707f1(event);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/w;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_w_onTouchEvent_e2cdda25f4c2fdf9f6458c6a60b707f1;
    }

    static boolean safedk_w_a_0885ac36925ecb116ac3a190b8a053cf(w p0, af p1) {
        return p0.a(p1);
    }

    static void safedk_w_b_c367acfdd900ca9253f98e95a5ce8370(w p0, af p1) {
        p0.d(p1);
    }

    static void safedk_w_c_9db8ac7d18370d38c98fd2ed19eb1d3c(w p0, af p1) {
        p0.b(p1);
    }

    static void safedk_w_d_3d13e6471f4d29732bd83542bbac2ed1(w p0, af p1) {
        p0.c(p1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private w(Context p1, af p2, int p3, c p4, StartTimeStats p5) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/w;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/w;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;ILcom/adcolony/sdk/c;)V")) {
            return;
        }
        super(p1);
        this.a = p3;
        this.k = p2;
        this.l = p4;
    }

    public boolean safedk_w_onTouchEvent_e2cdda25f4c2fdf9f6458c6a60b707f1(MotionEvent p0) {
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
        y.a(jSONObjectA, "ad_session_id", this.j);
        y.b(jSONObjectA, "container_x", this.b + x);
        y.b(jSONObjectA, "container_y", this.c + y);
        y.b(jSONObjectA, "view_x", x);
        y.b(jSONObjectA, "view_y", y);
        y.b(jSONObjectA, "id", this.l.getId());
        switch (action) {
            case 0:
                new af("AdContainer.on_touch_began", this.l.c(), jSONObjectA).b();
                break;
            case 1:
                if (!this.l.r()) {
                    lVarA.a(dVarM.f().get(this.j));
                }
                if (x > 0 && x < this.d && y > 0 && y < this.e) {
                    new af("AdContainer.on_touch_ended", this.l.c(), jSONObjectA).b();
                } else {
                    new af("AdContainer.on_touch_cancelled", this.l.c(), jSONObjectA).b();
                }
                break;
            case 2:
                new af("AdContainer.on_touch_moved", this.l.c(), jSONObjectA).b();
                break;
            case 3:
                new af("AdContainer.on_touch_cancelled", this.l.c(), jSONObjectA).b();
                break;
            case 5:
                int action2 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action2)) + this.b);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action2)) + this.c);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action2));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action2));
                new af("AdContainer.on_touch_began", this.l.c(), jSONObjectA).b();
                break;
            case 6:
                int action3 = (p0.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                int x2 = (int) p0.getX(action3);
                int y2 = (int) p0.getY(action3);
                y.b(jSONObjectA, "container_x", ((int) p0.getX(action3)) + this.b);
                y.b(jSONObjectA, "container_y", ((int) p0.getY(action3)) + this.c);
                y.b(jSONObjectA, "view_x", (int) p0.getX(action3));
                y.b(jSONObjectA, "view_y", (int) p0.getY(action3));
                if (!this.l.r()) {
                    lVarA.a(dVarM.f().get(this.j));
                }
                if (x2 > 0 && x2 < this.d && y2 > 0 && y2 < this.e) {
                    new af("AdContainer.on_touch_ended", this.l.c(), jSONObjectA).b();
                } else {
                    new af("AdContainer.on_touch_cancelled", this.l.c(), jSONObjectA).b();
                }
                break;
        }
        return true;
    }

    private boolean safedk_w_a_a6dd08921a3e0941715d88189640995a(af p0) {
        JSONObject jSONObjectC = p0.c();
        return y.c(jSONObjectC, "id") == this.a && y.c(jSONObjectC, "container_id") == this.l.d() && y.b(jSONObjectC, "ad_session_id").equals(this.l.b());
    }

    void safedk_w_a_c677b6d0297de9fa68196f97021591fb() {
        JSONObject jSONObjectC = this.k.c();
        this.j = y.b(jSONObjectC, "ad_session_id");
        this.b = y.c(jSONObjectC, "x");
        this.c = y.c(jSONObjectC, "y");
        this.d = y.c(jSONObjectC, "width");
        this.e = y.c(jSONObjectC, "height");
        this.i = y.b(jSONObjectC, "filepath");
        this.f = y.d(jSONObjectC, com.my.target.i.S);
        this.g = y.d(jSONObjectC, "invert_y");
        this.h = y.d(jSONObjectC, "wrap_content");
        setImageURI(Uri.fromFile(new File(this.i)));
        if (this.f) {
            float fO = (a.a().n().o() * this.e) / getDrawable().getIntrinsicHeight();
            this.e = (int) (getDrawable().getIntrinsicHeight() * fO);
            this.d = (int) (fO * getDrawable().getIntrinsicWidth());
            this.b -= this.d;
            this.c = this.g ? this.c + this.e : this.c - this.e;
        }
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = this.h ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(this.d, this.e);
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.gravity = 0;
        c cVar = this.l;
        if (this != null) {
            cVar.addView(this, layoutParams);
        }
        this.l.n().add(a.a("ImageView.set_visible", new ah() { // from class: com.adcolony.sdk.w.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (w.a(w.this, afVar)) {
                    w.b(w.this, afVar);
                }
            }
        }, true));
        this.l.n().add(a.a("ImageView.set_bounds", new ah() { // from class: com.adcolony.sdk.w.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (w.a(w.this, afVar)) {
                    w.c(w.this, afVar);
                }
            }
        }, true));
        this.l.n().add(a.a("ImageView.set_image", new ah() { // from class: com.adcolony.sdk.w.3
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                if (w.a(w.this, afVar)) {
                    w.d(w.this, afVar);
                }
            }
        }, true));
        this.l.o().add("ImageView.set_visible");
        this.l.o().add("ImageView.set_bounds");
        this.l.o().add("ImageView.set_image");
    }

    private void safedk_w_b_d64ce8f40a59c6eab104465bef4031fa(af p0) {
        JSONObject jSONObjectC = p0.c();
        this.b = y.c(jSONObjectC, "x");
        this.c = y.c(jSONObjectC, "y");
        this.d = y.c(jSONObjectC, "width");
        this.e = y.c(jSONObjectC, "height");
        if (this.f) {
            float fO = (a.a().n().o() * this.e) / getDrawable().getIntrinsicHeight();
            this.e = (int) (getDrawable().getIntrinsicHeight() * fO);
            this.d = (int) (fO * getDrawable().getIntrinsicWidth());
            this.b -= this.d;
            this.c -= this.e;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.b, this.c, 0, 0);
        layoutParams.width = this.d;
        layoutParams.height = this.e;
        setLayoutParams(layoutParams);
    }

    private void safedk_w_c_b6cba3e256a1d6af581665e2f1f0d2aa(af p0) {
        this.i = y.b(p0.c(), "filepath");
        setImageURI(Uri.fromFile(new File(this.i)));
    }

    private void safedk_w_d_314cd34ba9120fcff10d073a39042ceb(af p0) {
        if (y.d(p0.c(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    int[] safedk_w_b_eb9be54c624c2345916fae77a3f24766() {
        return new int[]{this.b, this.c, this.d, this.e};
    }
}
