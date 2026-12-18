package com.chartboost.sdk.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Model.CBError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class u extends com.chartboost.sdk.e {
    com.chartboost.sdk.Libraries.h j;
    com.chartboost.sdk.Libraries.h k;
    com.chartboost.sdk.Libraries.h l;
    com.chartboost.sdk.Libraries.h m;
    com.chartboost.sdk.Libraries.h n;
    com.chartboost.sdk.Libraries.h o;
    protected float p;
    private final String q;

    /* JADX INFO: loaded from: classes3.dex */
    public class a extends com.chartboost.sdk.e.a {
        protected ay c;
        protected az d;
        protected az e;
        protected ImageView f;
        final /* synthetic */ u g;
        private boolean h;

        /* JADX WARN: Illegal instructions before constructor call */
        protected a(u uVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;-><init>(Lcom/chartboost/sdk/impl/u;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(uVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a;-><init>(Lcom/chartboost/sdk/impl/u;Landroid/content/Context;)V");
        }

        protected void a(float f, float f2, float f3, float f4) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;->a(FFFF)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a;->a(FFFF)V");
                safedk_u$a_a_bb827bf3ee4439977c24f056e7061928(f, f2, f3, f4);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a;->a(FFFF)V");
            }
        }

        @Override // com.chartboost.sdk.e.a
        protected void a(int i, int i2) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;->a(II)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a;->a(II)V");
                safedk_u$a_a_29326525d434bf7a23a29a26211bbc60(i, i2);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a;->a(II)V");
            }
        }

        @Override // com.chartboost.sdk.e.a
        public void b() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;->b()V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.b();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a;->b()V");
            safedk_u$a_b_e36d5b197a7a69d14c4d583a36a553a5();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a;->b()V");
        }

        protected void c() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;->c()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a;->c()V");
                safedk_u$a_c_6706b1774f39bf4b3f3b30acf85e559f();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a;->c()V");
            }
        }

        protected void d() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;->d()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a;->d()V");
                safedk_u$a_d_c5db53cb58afb5ae6be01267b6c60571();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a;->d()V");
            }
        }

        @Override // com.chartboost.sdk.e.a, android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(u p1, Context p2, StartTimeStats p3) {
            super(p1, p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a;-><init>(Lcom/chartboost/sdk/impl/u;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/u$a;-><init>(Lcom/chartboost/sdk/impl/u;Landroid/content/Context;)V")) {
                this.g = p1;
                return;
            }
            this.g = p1;
            super(p1, p2);
            this.h = false;
            setBackgroundColor(0);
            setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            com.chartboost.sdk.g gVarA = com.chartboost.sdk.g.a();
            this.c = (ay) gVarA.a(new ay(p2));
            ay ayVar = this.c;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (ayVar != null) {
                addView(ayVar, layoutParams);
            }
            this.e = (az) gVarA.a(new AnonymousClass1(this, p2, p1));
            a(this.e);
            this.e.setContentDescription("CBAd");
            this.f = (ImageView) gVarA.a(new ImageView(p2));
            this.f.setBackgroundColor(-16777216);
            ImageView imageView = this.f;
            if (imageView != null) {
                addView(imageView);
            }
            az azVar = this.e;
            if (azVar != null) {
                addView(azVar);
            }
        }

        /* JADX INFO: renamed from: com.chartboost.sdk.impl.u$a$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        class AnonymousClass1 extends az {
            final /* synthetic */ u a;
            final /* synthetic */ a b;

            /* JADX WARN: Illegal instructions before constructor call */
            AnonymousClass1(a aVar, Context context, u uVar) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a$1;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/u;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(aVar, context, uVar, startTimeStats);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a$1;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/u;)V");
            }

            @Override // com.chartboost.sdk.impl.az
            protected void a(MotionEvent motionEvent) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a$1;->a(Landroid/view/MotionEvent;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a$1;->a(Landroid/view/MotionEvent;)V");
                    safedk_u$a$1_a_5e7ffe55c4b9f99d24f51aeae366952f(motionEvent);
                    startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a$1;->a(Landroid/view/MotionEvent;)V");
                }
            }

            @Override // com.chartboost.sdk.impl.az, android.widget.RelativeLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                } else {
                    setMeasuredDimension(0, 0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private AnonymousClass1(a p1, Context p2, u p3, StartTimeStats p4) {
                super(p2);
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a$1;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/u;)V");
                if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/u$a$1;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/u;)V")) {
                    this.b = p1;
                    this.a = p3;
                    super(p2);
                } else {
                    this.b = p1;
                    this.a = p3;
                }
            }

            protected void safedk_u$a$1_a_5e7ffe55c4b9f99d24f51aeae366952f(MotionEvent p0) {
                this.b.a(p0.getX(), p0.getY(), this.b.e.getWidth(), this.b.e.getHeight());
            }
        }

        /* JADX INFO: renamed from: com.chartboost.sdk.impl.u$a$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        class AnonymousClass2 extends az {
            final /* synthetic */ a a;

            /* JADX WARN: Illegal instructions before constructor call */
            AnonymousClass2(a aVar, Context context) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a$2;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(aVar, context, startTimeStats);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a$2;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;)V");
            }

            @Override // com.chartboost.sdk.impl.az
            protected void a(MotionEvent motionEvent) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a$2;->a(Landroid/view/MotionEvent;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/u$a$2;->a(Landroid/view/MotionEvent;)V");
                    safedk_u$a$2_a_b2decdb3f995ef91bb3158ed8485c534(motionEvent);
                    startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/u$a$2;->a(Landroid/view/MotionEvent;)V");
                }
            }

            @Override // com.chartboost.sdk.impl.az, android.widget.RelativeLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                } else {
                    setMeasuredDimension(0, 0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private AnonymousClass2(a p1, Context p2, StartTimeStats p3) {
                super(p2);
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/u$a$2;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;)V");
                if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/u$a$2;-><init>(Lcom/chartboost/sdk/impl/u$a;Landroid/content/Context;)V")) {
                    this.a = p1;
                    super(p2);
                } else {
                    this.a = p1;
                }
            }

            protected void safedk_u$a$2_a_b2decdb3f995ef91bb3158ed8485c534(MotionEvent p0) {
                this.a.d();
            }
        }

        protected void safedk_u$a_c_6706b1774f39bf4b3f3b30acf85e559f() {
            this.d = new AnonymousClass2(this, getContext());
            this.d.setContentDescription("CBClose");
            az azVar = this.d;
            if (azVar != null) {
                addView(azVar);
            }
        }

        protected void safedk_u$a_a_bb827bf3ee4439977c24f056e7061928(float p0, float p1, float p2, float p3) {
            this.g.b(com.chartboost.sdk.Libraries.e.a(com.chartboost.sdk.Libraries.e.a("x", Float.valueOf(p0)), com.chartboost.sdk.Libraries.e.a("y", Float.valueOf(p1)), com.chartboost.sdk.Libraries.e.a(com.my.target.i.WIDTH, Float.valueOf(p2)), com.chartboost.sdk.Libraries.e.a(com.my.target.i.HEIGHT, Float.valueOf(p3))));
        }

        protected void safedk_u$a_a_29326525d434bf7a23a29a26211bbc60(int p0, int p1) {
            int iRound;
            int iRound2;
            if (!this.h) {
                c();
                this.h = true;
            }
            boolean zA = CBUtility.a(this.g.a());
            com.chartboost.sdk.Libraries.h hVar = zA ? this.g.j : this.g.k;
            com.chartboost.sdk.Libraries.h hVar2 = zA ? this.g.l : this.g.m;
            if (!hVar.d()) {
                if (hVar == this.g.j) {
                    hVar = this.g.k;
                } else {
                    hVar = this.g.j;
                }
            }
            if (!hVar2.d()) {
                if (hVar2 == this.g.l) {
                    hVar2 = this.g.m;
                } else {
                    hVar2 = this.g.l;
                }
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            this.g.a(layoutParams, hVar, 1.0f);
            this.g.p = Math.min(Math.min(p0 / layoutParams.width, p1 / layoutParams.height), 1.0f);
            layoutParams.width = (int) (layoutParams.width * this.g.p);
            layoutParams.height = (int) (layoutParams.height * this.g.p);
            Point pointB = this.g.b(zA ? "frame-portrait" : "frame-landscape");
            layoutParams.leftMargin = Math.round(((p0 - layoutParams.width) / 2.0f) + ((pointB.x / hVar.f()) * this.g.p));
            layoutParams.topMargin = Math.round(((pointB.y / hVar.f()) * this.g.p) + ((p1 - layoutParams.height) / 2.0f));
            this.g.a(layoutParams2, hVar2, 1.0f);
            Point pointB2 = this.g.b(zA ? "close-portrait" : "close-landscape");
            if (pointB2.x == 0 && pointB2.y == 0) {
                iRound = Math.round((-layoutParams2.width) / 2.0f) + layoutParams.leftMargin + layoutParams.width;
                iRound2 = layoutParams.topMargin + Math.round((-layoutParams2.height) / 2.0f);
            } else {
                iRound = Math.round(((layoutParams.leftMargin + (layoutParams.width / 2.0f)) + pointB2.x) - (layoutParams2.width / 2.0f));
                iRound2 = Math.round((pointB2.y + (layoutParams.topMargin + (layoutParams.height / 2.0f))) - (layoutParams2.height / 2.0f));
            }
            layoutParams2.leftMargin = Math.min(Math.max(0, iRound), p0 - layoutParams2.width);
            layoutParams2.topMargin = Math.min(Math.max(0, iRound2), p1 - layoutParams2.height);
            this.c.setLayoutParams(layoutParams);
            this.d.setLayoutParams(layoutParams2);
            this.c.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.c.a(hVar);
            this.d.a(hVar2);
            com.chartboost.sdk.Libraries.h hVar3 = zA ? this.g.n : this.g.o;
            if (!hVar3.d()) {
                if (hVar3 == this.g.n) {
                    hVar3 = this.g.o;
                } else {
                    hVar3 = this.g.n;
                }
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            this.g.a(layoutParams3, hVar3, this.g.p);
            Point pointB3 = this.g.b(zA ? "ad-portrait" : "ad-landscape");
            layoutParams3.leftMargin = Math.round(((p0 - layoutParams3.width) / 2.0f) + ((pointB3.x / hVar3.f()) * this.g.p));
            layoutParams3.topMargin = Math.round(((pointB3.y / hVar3.f()) * this.g.p) + ((p1 - layoutParams3.height) / 2.0f));
            this.f.setLayoutParams(layoutParams3);
            this.e.setLayoutParams(layoutParams3);
            this.e.a(ImageView.ScaleType.FIT_CENTER);
            this.e.a(hVar3);
        }

        protected void safedk_u$a_d_c5db53cb58afb5ae6be01267b6c60571() {
            this.g.h();
        }

        public void safedk_u$a_b_e36d5b197a7a69d14c4d583a36a553a5() {
            super.b();
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        }
    }

    public u(com.chartboost.sdk.Model.c cVar, Handler handler, com.chartboost.sdk.c cVar2) {
        super(cVar, handler, cVar2);
        this.q = "ImageViewProtocol";
        this.p = 1.0f;
        this.j = new com.chartboost.sdk.Libraries.h(this);
        this.k = new com.chartboost.sdk.Libraries.h(this);
        this.l = new com.chartboost.sdk.Libraries.h(this);
        this.m = new com.chartboost.sdk.Libraries.h(this);
        this.n = new com.chartboost.sdk.Libraries.h(this);
        this.o = new com.chartboost.sdk.Libraries.h(this);
    }

    @Override // com.chartboost.sdk.e
    protected com.chartboost.sdk.e.a b(Context context) {
        return new a(this, context);
    }

    @Override // com.chartboost.sdk.e
    public boolean a(JSONObject jSONObject) {
        if (!super.a(jSONObject)) {
            return false;
        }
        if (this.d.isNull("frame-portrait") || this.d.isNull("close-portrait")) {
            this.h = false;
        }
        if (this.d.isNull("frame-landscape") || this.d.isNull("close-landscape")) {
            this.i = false;
        }
        if (this.d.isNull("ad-portrait")) {
            this.h = false;
        }
        if (this.d.isNull("ad-landscape")) {
            this.i = false;
        }
        if (!this.k.a("frame-landscape") || !this.j.a("frame-portrait") || !this.m.a("close-landscape") || !this.l.a("close-portrait") || !this.o.a("ad-landscape") || !this.n.a("ad-portrait")) {
            CBLogging.b("ImageViewProtocol", "Error while downloading the assets");
            a(CBError.CBImpressionError.ASSETS_DOWNLOAD_FAILURE);
            return false;
        }
        return true;
    }

    protected Point b(String str) {
        JSONObject jSONObjectA = com.chartboost.sdk.Libraries.e.a(this.d, str, "offset");
        return jSONObjectA != null ? new Point(jSONObjectA.optInt("x"), jSONObjectA.optInt("y")) : new Point(0, 0);
    }

    public void a(ViewGroup.LayoutParams layoutParams, com.chartboost.sdk.Libraries.h hVar, float f) {
        if (hVar != null && hVar.d()) {
            layoutParams.width = (int) ((hVar.a() / hVar.f()) * f);
            layoutParams.height = (int) ((hVar.b() / hVar.f()) * f);
        }
    }

    @Override // com.chartboost.sdk.e
    public void d() {
        super.d();
        this.k.c();
        this.j.c();
        this.m.c();
        this.l.c();
        this.o.c();
        this.n.c();
        this.k = null;
        this.j = null;
        this.m = null;
        this.l = null;
        this.o = null;
        this.n = null;
    }
}
