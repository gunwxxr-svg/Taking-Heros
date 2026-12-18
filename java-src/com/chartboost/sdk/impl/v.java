package com.chartboost.sdk.impl;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Model.CBError;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class v extends u {
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected int D;
    protected com.chartboost.sdk.Libraries.h E;
    protected com.chartboost.sdk.Libraries.h F;
    protected com.chartboost.sdk.Libraries.h G;
    protected com.chartboost.sdk.Libraries.h H;
    protected com.chartboost.sdk.Libraries.h I;
    protected com.chartboost.sdk.Libraries.h J;
    protected com.chartboost.sdk.Libraries.h K;
    protected com.chartboost.sdk.Libraries.h L;
    protected boolean M;
    protected boolean N;
    protected boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    final com.chartboost.sdk.Libraries.f q;
    protected int r;
    protected int s;
    protected String t;
    protected String u;
    protected int v;
    protected int w;
    JSONObject x;
    protected boolean y;
    protected boolean z;

    /* JADX INFO: loaded from: classes3.dex */
    public class a extends u.a {
        final ab h;
        y i;
        final t j;
        final w k;
        final /* synthetic */ v l;
        private final az m;
        private View n;
        private final az o;

        /* JADX WARN: Illegal instructions before constructor call */
        private a(v vVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(vVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* synthetic */ a(v vVar, Context context, AnonymousClass1 anonymousClass1) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;Lcom/chartboost/sdk/impl/v$1;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(vVar, context, anonymousClass1, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;Lcom/chartboost/sdk/impl/v$1;)V");
        }

        private void a(int i, boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->a(IZ)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->a(IZ)V");
                safedk_v$a_a_0a932a81a37c148afc8761583892060d(i, z);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->a(IZ)V");
            }
        }

        private void e(boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->e(Z)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->e(Z)V");
                safedk_v$a_e_245c140ba29ce930360c3fc4323f9c68(z);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->e(Z)V");
            }
        }

        @Override // com.chartboost.sdk.impl.u.a
        protected void a(float f, float f2, float f3, float f4) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->a(FFFF)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.a(f, f2, f3, f4);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->a(FFFF)V");
            safedk_v$a_a_71b56c54dbbdd1c447c419bd9fd22570(f, f2, f3, f4);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->a(FFFF)V");
        }

        @Override // com.chartboost.sdk.impl.u.a, com.chartboost.sdk.e.a
        protected void a(int i, int i2) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->a(II)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.a(i, i2);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->a(II)V");
            safedk_v$a_a_81060772d3226889a1590b6560bf8b94(i, i2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->a(II)V");
        }

        @Override // com.chartboost.sdk.impl.u.a, com.chartboost.sdk.e.a
        public void b() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->b()V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.b();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->b()V");
            safedk_v$a_b_651bb2a475bbc9c29da747a09a1f66a4();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->b()V");
        }

        protected void b(float f, float f2, float f3, float f4) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->b(FFFF)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->b(FFFF)V");
                safedk_v$a_b_508e382626e2755691c68527e78e8c8d(f, f2, f3, f4);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->b(FFFF)V");
            }
        }

        void b(boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->b(Z)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->b(Z)V");
                safedk_v$a_b_a5daa03f2ee0204439345d26599c478d(z);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->b(Z)V");
            }
        }

        @Override // com.chartboost.sdk.impl.u.a
        protected void c() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->c()V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.c();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->c()V");
            safedk_v$a_c_0e138033269759c1fa1a2c4aee64349d();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->c()V");
        }

        void c(boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->c(Z)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->c(Z)V");
                safedk_v$a_c_c1cb917bf8a90b404189bf5a49af7d28(z);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->c(Z)V");
            }
        }

        public az d(boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->d(Z)Lcom/chartboost/sdk/impl/az;");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                return (az) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/impl/az;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->d(Z)Lcom/chartboost/sdk/impl/az;");
            az azVarSafedk_v$a_d_f5c250b7bb774e659f8f22dd91b18990 = safedk_v$a_d_f5c250b7bb774e659f8f22dd91b18990(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->d(Z)Lcom/chartboost/sdk/impl/az;");
            return azVarSafedk_v$a_d_f5c250b7bb774e659f8f22dd91b18990;
        }

        @Override // com.chartboost.sdk.impl.u.a
        protected void d() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->d()V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.d();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->d()V");
            safedk_v$a_d_6329afd8bf1b855de67071a73cb70e5e();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->d()V");
        }

        public void e() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->e()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->e()V");
                safedk_v$a_e_d236e6d2103ca628edb7eb0970793353();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->e()V");
            }
        }

        protected boolean f() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->f()Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->f()Z");
            boolean zSafedk_v$a_f_62c08f64bf9464cb3c809a51e265acfb = safedk_v$a_f_62c08f64bf9464cb3c809a51e265acfb();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->f()Z");
            return zSafedk_v$a_f_62c08f64bf9464cb3c809a51e265acfb;
        }

        protected void g() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;->g()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a;->g()V");
                safedk_v$a_g_146c2dca8978c93750cbe9deb813c49e();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a;->g()V");
            }
        }

        @Override // com.chartboost.sdk.impl.u.a, com.chartboost.sdk.e.a, android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private a(v p1, Context p2, AnonymousClass1 p3, StartTimeStats p4) {
            this(p1, p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;Lcom/chartboost/sdk/impl/v$1;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;Lcom/chartboost/sdk/impl/v$1;)V")) {
                this(p1, p2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(v p1, Context p2, StartTimeStats p3) {
            JSONObject jSONObjectOptJSONObject;
            JSONObject jSONObjectOptJSONObject2;
            super(p1, p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/v$a;-><init>(Lcom/chartboost/sdk/impl/v;Landroid/content/Context;)V")) {
                this.l = p1;
                return;
            }
            this.l = p1;
            super(p1, p2);
            com.chartboost.sdk.g gVarA = com.chartboost.sdk.g.a();
            if (p1.N) {
                this.n = new View(p2);
                this.n.setBackgroundColor(-16777216);
                this.n.setVisibility(8);
                View view = this.n;
                if (view != null) {
                    addView(view);
                }
            }
            if (p1.e.n == 2) {
                this.i = (y) gVarA.a(new y(p2, p1));
                this.i.setVisibility(8);
                y yVar = this.i;
                if (yVar != null) {
                    addView(yVar);
                }
            }
            this.h = (ab) gVarA.a(new ab(p2, p1));
            a(this.h.g);
            this.h.setVisibility(8);
            ab abVar = this.h;
            if (abVar != null) {
                addView(abVar);
            }
            this.j = (t) gVarA.a(new t(p2, p1));
            this.j.setVisibility(8);
            t tVar = this.j;
            if (tVar != null) {
                addView(tVar);
            }
            if (p1.e.n == 2) {
                this.k = (w) gVarA.a(new w(p2, p1));
                this.k.setVisibility(8);
                w wVar = this.k;
                if (wVar != null) {
                    addView(wVar);
                }
            } else {
                this.k = null;
            }
            this.m = new AnonymousClass1(this, getContext(), p1);
            this.m.setVisibility(8);
            az azVar = this.m;
            if (azVar != null) {
                addView(azVar);
            }
            this.o = new AnonymousClass2(this, getContext(), p1);
            this.o.setVisibility(8);
            this.o.setContentDescription("CBClose");
            az azVar2 = this.o;
            if (azVar2 != null) {
                addView(azVar2);
            }
            JSONObject jSONObjectOptJSONObject3 = p1.x.optJSONObject("progress");
            JSONObject jSONObjectOptJSONObject4 = p1.x.optJSONObject("video-controls-background");
            if (jSONObjectOptJSONObject3 != null && !jSONObjectOptJSONObject3.isNull("background-color") && !jSONObjectOptJSONObject3.isNull("border-color") && !jSONObjectOptJSONObject3.isNull("progress-color") && !jSONObjectOptJSONObject3.isNull("radius")) {
                p1.M = true;
                x xVarC = this.h.c();
                xVarC.a(com.chartboost.sdk.e.a(jSONObjectOptJSONObject3.optString("background-color")));
                xVarC.b(com.chartboost.sdk.e.a(jSONObjectOptJSONObject3.optString("border-color")));
                xVarC.c(com.chartboost.sdk.e.a(jSONObjectOptJSONObject3.optString("progress-color")));
                xVarC.b((float) jSONObjectOptJSONObject3.optDouble("radius", 0.0d));
            }
            if (jSONObjectOptJSONObject4 != null && !jSONObjectOptJSONObject4.isNull("color")) {
                this.h.a(com.chartboost.sdk.e.a(jSONObjectOptJSONObject4.optString("color")));
            }
            if (p1.e.n == 2 && p1.A && (jSONObjectOptJSONObject2 = p1.x.optJSONObject("post-video-toaster")) != null) {
                this.j.a(jSONObjectOptJSONObject2.optString("title"), jSONObjectOptJSONObject2.optString("tagline"));
            }
            if (p1.e.n == 2 && p1.z && (jSONObjectOptJSONObject = p1.x.optJSONObject("confirmation")) != null) {
                this.i.a(jSONObjectOptJSONObject.optString("text"), com.chartboost.sdk.e.a(jSONObjectOptJSONObject.optString("color")));
            }
            if (p1.e.n == 2 && p1.B) {
                JSONObject jSONObjectA = com.chartboost.sdk.Libraries.e.a(p1.x, "post-video-reward-toaster");
                this.k.a((jSONObjectA == null || !jSONObjectA.optString(Constants.ParametersKeys.POSITION).equals("inside-top")) ? 1 : 0);
                this.k.a(jSONObjectA != null ? jSONObjectA.optString("text") : "");
                if (p1.J.d()) {
                    this.k.a(p1.L);
                }
            }
            JSONObject jSONObjectG = p1.g();
            if (jSONObjectG == null || jSONObjectG.isNull("video-click-button")) {
                this.h.d();
            }
            this.h.d(p1.x.optBoolean("video-progress-timer-enabled"));
            if (p1.O || p1.N) {
                this.f.setVisibility(4);
            }
            String[] strArr = new String[1];
            strArr[0] = CBUtility.a(p1.a()) ? "video-portrait" : "video-landscape";
            JSONObject jSONObjectA2 = com.chartboost.sdk.Libraries.e.a(jSONObjectG, strArr);
            p1.u = jSONObjectA2 != null ? jSONObjectA2.optString("id") : "";
            if (p1.u.isEmpty()) {
                p1.a(CBError.CBImpressionError.VIDEO_ID_MISSING);
                return;
            }
            if (p1.t == null) {
                p1.t = p1.q.a(p1.u);
            }
            if (p1.t == null) {
                p1.a(CBError.CBImpressionError.VIDEO_UNAVAILABLE);
            } else {
                this.h.a(p1.t);
            }
        }

        /* JADX INFO: renamed from: com.chartboost.sdk.impl.v$a$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        class AnonymousClass1 extends az {
            final /* synthetic */ v a;
            final /* synthetic */ a b;

            /* JADX WARN: Illegal instructions before constructor call */
            AnonymousClass1(a aVar, Context context, v vVar) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a$1;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(aVar, context, vVar, startTimeStats);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a$1;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
            }

            @Override // com.chartboost.sdk.impl.az
            protected void a(MotionEvent motionEvent) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a$1;->a(Landroid/view/MotionEvent;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a$1;->a(Landroid/view/MotionEvent;)V");
                    safedk_v$a$1_a_c8af0f3f31142e9a356be575be191097(motionEvent);
                    startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a$1;->a(Landroid/view/MotionEvent;)V");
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
            private AnonymousClass1(a p1, Context p2, v p3, StartTimeStats p4) {
                super(p2);
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a$1;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
                if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/v$a$1;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
                    this.b = p1;
                    this.a = p3;
                    super(p2);
                } else {
                    this.b = p1;
                    this.a = p3;
                }
            }

            protected void safedk_v$a$1_a_c8af0f3f31142e9a356be575be191097(MotionEvent p0) {
                if (this.b.l.e.n == 2) {
                    this.b.k.a(false);
                }
                if (this.b.l.r == 1) {
                    this.b.c(false);
                }
                this.b.b(true);
            }
        }

        /* JADX INFO: renamed from: com.chartboost.sdk.impl.v$a$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        class AnonymousClass2 extends az {
            final /* synthetic */ v a;
            final /* synthetic */ a b;

            /* JADX WARN: Illegal instructions before constructor call */
            AnonymousClass2(a aVar, Context context, v vVar) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a$2;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(aVar, context, vVar, startTimeStats);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a$2;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
            }

            @Override // com.chartboost.sdk.impl.az
            protected void a(MotionEvent motionEvent) {
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a$2;->a(Landroid/view/MotionEvent;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/v$a$2;->a(Landroid/view/MotionEvent;)V");
                    safedk_v$a$2_a_7d4709bea27a1d2eb21f4101f9e92403(motionEvent);
                    startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/v$a$2;->a(Landroid/view/MotionEvent;)V");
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
            private AnonymousClass2(a p1, Context p2, v p3, StartTimeStats p4) {
                super(p2);
                Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/v$a$2;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
                if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/v$a$2;-><init>(Lcom/chartboost/sdk/impl/v$a;Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
                    this.b = p1;
                    this.a = p3;
                    super(p2);
                } else {
                    this.b = p1;
                    this.a = p3;
                }
            }

            protected void safedk_v$a$2_a_7d4709bea27a1d2eb21f4101f9e92403(MotionEvent p0) {
                this.b.d();
            }
        }

        protected void safedk_v$a_c_0e138033269759c1fa1a2c4aee64349d() {
            super.c();
            if (this.l.r == 0 && (!this.l.z || this.l.o())) {
                b(false);
            } else {
                a(this.l.r, false);
            }
        }

        public void safedk_v$a_e_d236e6d2103ca628edb7eb0970793353() {
            c(true);
            this.h.h();
            this.l.s++;
            if (this.l.s <= 1 && !this.l.u() && this.l.v >= 1) {
                this.l.e.e();
            }
        }

        protected void safedk_v$a_a_81060772d3226889a1590b6560bf8b94(int p0, int p1) {
            super.a(p0, p1);
            a(this.l.r, false);
            boolean zA = CBUtility.a(this.l.a());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
            this.l.a(layoutParams2, zA ? this.l.F : this.l.E, 1.0f);
            Point pointB = this.l.b(zA ? "replay-portrait" : "replay-landscape");
            int iRound = Math.round(((layoutParams6.leftMargin + (layoutParams6.width / 2.0f)) + pointB.x) - (layoutParams2.width / 2.0f));
            int iRound2 = Math.round((((layoutParams6.height / 2.0f) + layoutParams6.topMargin) + pointB.y) - (layoutParams2.height / 2.0f));
            layoutParams2.leftMargin = Math.min(Math.max(0, iRound), p0 - layoutParams2.width);
            layoutParams2.topMargin = Math.min(Math.max(0, iRound2), p1 - layoutParams2.height);
            this.m.bringToFront();
            if (zA) {
                this.m.a(this.l.F);
            } else {
                this.m.a(this.l.E);
            }
            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
            if (!this.l.s()) {
                layoutParams3.width = layoutParams7.width;
                layoutParams3.height = layoutParams7.height;
                layoutParams3.leftMargin = layoutParams7.leftMargin;
                layoutParams3.topMargin = layoutParams7.topMargin;
                layoutParams4.width = layoutParams7.width;
                layoutParams4.height = layoutParams7.height;
                layoutParams4.leftMargin = layoutParams7.leftMargin;
                layoutParams4.topMargin = layoutParams7.topMargin;
            } else {
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
                com.chartboost.sdk.Libraries.h hVar = zA ? this.l.l : this.l.m;
                this.l.a(layoutParams8, hVar, 1.0f);
                layoutParams8.leftMargin = 0;
                layoutParams8.topMargin = 0;
                layoutParams8.addRule(11);
                this.o.setLayoutParams(layoutParams8);
                this.o.a(hVar);
            }
            layoutParams5.width = layoutParams7.width;
            layoutParams5.height = 72;
            layoutParams5.leftMargin = layoutParams7.leftMargin;
            layoutParams5.topMargin = (layoutParams7.height + layoutParams7.topMargin) - 72;
            if (this.l.N) {
                this.n.setLayoutParams(layoutParams);
            }
            if (this.l.e.n == 2) {
                this.i.setLayoutParams(layoutParams3);
            }
            this.h.setLayoutParams(layoutParams4);
            this.j.setLayoutParams(layoutParams5);
            this.m.setLayoutParams(layoutParams2);
            if (this.l.e.n == 2) {
                this.i.a();
            }
            this.h.a();
        }

        void safedk_v$a_b_a5daa03f2ee0204439345d26599c478d(boolean p0) {
            if (this.l.r != 1) {
                if (this.l.z) {
                    a(0, p0);
                    return;
                }
                a(1, p0);
                JSONObject jSONObjectA = com.chartboost.sdk.Libraries.e.a(this.l.x, "timer");
                if (this.l.s < 1 && jSONObjectA != null && !jSONObjectA.isNull("delay")) {
                    Object[] objArr = new Object[1];
                    objArr[0] = this.l.y ? TJAdUnitConstants.String.VISIBLE : com.my.target.aa.e.bk;
                    CBLogging.c("InterstitialVideoViewProtocol", String.format("controls starting %s, setting timer", objArr));
                    this.h.b(this.l.y);
                    this.l.a(this.h, new Runnable() { // from class: com.chartboost.sdk.impl.v.a.3
                        @Override // java.lang.Runnable
                        public void run() {
                            Object[] objArr2 = new Object[1];
                            objArr2[0] = a.this.l.y ? com.my.target.aa.e.bk : "shown";
                            CBLogging.c("InterstitialVideoViewProtocol", String.format("controls %s automatically from timer", objArr2));
                            a.this.h.a(!a.this.l.y, true);
                            synchronized (a.this.l.g) {
                                a.this.l.g.remove(a.this.h);
                            }
                        }
                    }, Math.round(jSONObjectA.optDouble("delay", 0.0d) * 1000.0d));
                } else {
                    this.h.b(!this.l.y);
                }
                this.h.e();
                if (this.l.s <= 1) {
                    this.l.e.f();
                }
            }
        }

        void safedk_v$a_c_c1cb917bf8a90b404189bf5a49af7d28(boolean p0) {
            this.h.f();
            if (this.l.r == 1 && p0) {
                if (this.l.s < 1 && this.l.x != null && !this.l.x.isNull("post-video-reward-toaster") && this.l.B && this.l.J.d() && this.l.K.d()) {
                    e(true);
                }
                a(2, true);
                if (CBUtility.a(CBUtility.a())) {
                    requestLayout();
                }
            }
        }

        private void safedk_v$a_e_245c140ba29ce930360c3fc4323f9c68(boolean p0) {
            if (p0) {
                this.k.a(true);
            } else {
                this.k.setVisibility(0);
            }
            this.l.a.postDelayed(new Runnable() { // from class: com.chartboost.sdk.impl.v.a.4
                @Override // java.lang.Runnable
                public void run() {
                    a.this.k.a(false);
                }
            }, 2500L);
        }

        private void safedk_v$a_a_0a932a81a37c148afc8761583892060d(int p0, boolean p1) {
            this.l.r = p0;
            switch (p0) {
                case 0:
                    this.l.a(!this.l.s(), this.e, p1);
                    if (this.l.e.n == 2) {
                        this.l.a(true, (View) this.i, p1);
                    }
                    if (this.l.N) {
                        this.l.a(false, this.n, p1);
                    }
                    this.l.a(false, (View) this.h, p1);
                    this.l.a(false, (View) this.m, p1);
                    this.l.a(false, (View) this.j, p1);
                    this.e.setEnabled(false);
                    this.m.setEnabled(false);
                    this.h.setEnabled(false);
                    break;
                case 1:
                    this.l.a(false, (View) this.e, p1);
                    if (this.l.e.n == 2) {
                        this.l.a(false, (View) this.i, p1);
                    }
                    if (this.l.N) {
                        this.l.a(true, this.n, p1);
                    }
                    this.l.a(true, (View) this.h, p1);
                    this.l.a(false, (View) this.m, p1);
                    this.l.a(false, (View) this.j, p1);
                    this.e.setEnabled(true);
                    this.m.setEnabled(false);
                    this.h.setEnabled(true);
                    break;
                case 2:
                    this.l.a(true, (View) this.e, p1);
                    if (this.l.e.n == 2) {
                        this.l.a(false, (View) this.i, p1);
                    }
                    if (this.l.N) {
                        this.l.a(false, this.n, p1);
                    }
                    this.l.a(false, (View) this.h, p1);
                    this.l.a(true, (View) this.m, p1);
                    this.l.a(this.l.K.d() && this.l.J.d() && this.l.A, this.j, p1);
                    this.m.setEnabled(true);
                    this.e.setEnabled(true);
                    this.h.setEnabled(false);
                    if (this.l.C) {
                        e(false);
                    }
                    break;
            }
            boolean zF = f();
            az azVarD = d(true);
            azVarD.setEnabled(zF);
            this.l.a(zF, azVarD, p1);
            az azVarD2 = d(false);
            azVarD2.setEnabled(false);
            this.l.a(false, (View) azVarD2, p1);
            if (this.l.O || this.l.N) {
                this.l.a(!this.l.s(), this.f, p1);
            }
            this.l.a(!this.l.s(), this.c, p1);
            a(p0 != 0);
        }

        protected boolean safedk_v$a_f_62c08f64bf9464cb3c809a51e265acfb() {
            if (this.l.r == 1 && this.l.s < 1) {
                JSONObject jSONObjectA = com.chartboost.sdk.Libraries.e.a(this.l.g(), "close-" + (CBUtility.a(this.l.a()) ? "portrait" : "landscape"));
                float fOptDouble = jSONObjectA != null ? (float) jSONObjectA.optDouble("delay", -1.0d) : -1.0f;
                int iRound = fOptDouble >= 0.0f ? Math.round(fOptDouble * 1000.0f) : -1;
                this.l.D = iRound;
                if (iRound < 0) {
                    return false;
                }
                if (iRound > this.h.b().d()) {
                    return false;
                }
            }
            return true;
        }

        public void safedk_v$a_b_651bb2a475bbc9c29da747a09a1f66a4() {
            this.l.n();
            super.b();
        }

        protected void safedk_v$a_d_6329afd8bf1b855de67071a73cb70e5e() {
            if (this.l.r != 1 || this.l.e.a.a != 1) {
                if (this.l.r == 1) {
                    c(false);
                    this.h.h();
                    if (this.l.s < 1) {
                        this.l.s++;
                        this.l.e.e();
                    }
                }
                this.l.a.post(new Runnable() { // from class: com.chartboost.sdk.impl.v.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            a.this.l.h();
                        } catch (Exception e) {
                            com.chartboost.sdk.Tracking.a.a(a.class, "onCloseButton Runnable.run", e);
                        }
                    }
                });
            }
        }

        protected void safedk_v$a_a_71b56c54dbbdd1c447c419bd9fd22570(float p0, float p1, float p2, float p3) {
            if ((!this.l.y || this.l.r != 1) && this.l.r != 0) {
                b(p0, p1, p2, p3);
            }
        }

        protected void safedk_v$a_b_508e382626e2755691c68527e78e8c8d(float p0, float p1, float p2, float p3) {
            if (this.l.r == 1) {
                c(false);
            }
            this.l.b(com.chartboost.sdk.Libraries.e.a(com.chartboost.sdk.Libraries.e.a("x", Float.valueOf(p0)), com.chartboost.sdk.Libraries.e.a("y", Float.valueOf(p1)), com.chartboost.sdk.Libraries.e.a(com.my.target.i.WIDTH, Float.valueOf(p2)), com.chartboost.sdk.Libraries.e.a(com.my.target.i.HEIGHT, Float.valueOf(p3))));
        }

        protected void safedk_v$a_g_146c2dca8978c93750cbe9deb813c49e() {
            this.l.z = false;
            b(true);
        }

        public az safedk_v$a_d_f5c250b7bb774e659f8f22dd91b18990(boolean p0) {
            return (!(this.l.s() && p0) && (this.l.s() || p0)) ? this.d : this.o;
        }
    }

    public v(com.chartboost.sdk.Model.c cVar, com.chartboost.sdk.Libraries.f fVar, Handler handler, com.chartboost.sdk.c cVar2) {
        super(cVar, handler, cVar2);
        this.r = 0;
        this.P = false;
        this.v = 0;
        this.w = 0;
        this.Q = false;
        this.R = false;
        this.C = false;
        this.D = 0;
        this.M = false;
        this.N = false;
        this.O = false;
        this.q = fVar;
        this.r = 0;
        this.E = new com.chartboost.sdk.Libraries.h(this);
        this.F = new com.chartboost.sdk.Libraries.h(this);
        this.G = new com.chartboost.sdk.Libraries.h(this);
        this.H = new com.chartboost.sdk.Libraries.h(this);
        this.I = new com.chartboost.sdk.Libraries.h(this);
        this.J = new com.chartboost.sdk.Libraries.h(this);
        this.K = new com.chartboost.sdk.Libraries.h(this);
        this.L = new com.chartboost.sdk.Libraries.h(this);
        this.s = 0;
    }

    public boolean o() {
        return this.e.n == 1;
    }

    @Override // com.chartboost.sdk.impl.u, com.chartboost.sdk.e
    protected com.chartboost.sdk.e.a b(Context context) {
        return new a(this, context, (AnonymousClass1) null);
    }

    @Override // com.chartboost.sdk.e
    public boolean l() {
        e().d();
        return true;
    }

    @Override // com.chartboost.sdk.e
    public void m() {
        super.m();
        if (this.r == 1 && this.P) {
            e().h.b().a(this.v);
            e().h.e();
        }
        this.P = false;
    }

    @Override // com.chartboost.sdk.e
    public void n() {
        super.n();
        if (this.r == 1 && !this.P) {
            this.P = true;
            e().h.g();
        }
    }

    @Override // com.chartboost.sdk.impl.u, com.chartboost.sdk.e
    public boolean a(JSONObject jSONObject) {
        if (!super.a(jSONObject)) {
            return false;
        }
        this.x = jSONObject.optJSONObject("ux");
        if (this.x == null) {
            this.x = com.chartboost.sdk.Libraries.e.a(new com.chartboost.sdk.Libraries.e.a[0]);
        }
        if (this.d.isNull("video-landscape") || this.d.isNull("replay-landscape")) {
            this.i = false;
        }
        if (!this.E.a("replay-landscape") || !this.F.a("replay-portrait") || !this.I.a("video-click-button") || !this.J.a("post-video-reward-icon") || !this.K.a("post-video-button") || !this.G.a("video-confirmation-button") || !this.H.a("video-confirmation-icon") || !this.L.a("post-video-reward-icon")) {
            CBLogging.b("InterstitialVideoViewProtocol", "Error while downloading the assets");
            a(CBError.CBImpressionError.ASSETS_DOWNLOAD_FAILURE);
            return false;
        }
        this.y = this.x.optBoolean("video-controls-togglable");
        this.N = jSONObject.optBoolean("fullscreen");
        this.O = jSONObject.optBoolean("preroll_popup_fullscreen");
        if (this.e.n == 2) {
            JSONObject jSONObjectOptJSONObject = this.x.optJSONObject("confirmation");
            JSONObject jSONObjectOptJSONObject2 = this.x.optJSONObject("post-video-toaster");
            if (jSONObjectOptJSONObject2 != null && !jSONObjectOptJSONObject2.isNull("title") && !jSONObjectOptJSONObject2.isNull("tagline")) {
                this.A = true;
            }
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("text") && !jSONObjectOptJSONObject.isNull("color")) {
                this.z = true;
            }
            if (!this.x.isNull("post-video-reward-toaster")) {
                this.B = true;
            }
        }
        return true;
    }

    @Override // com.chartboost.sdk.e
    protected void i() {
        if (this.z && (!this.G.d() || !this.H.d())) {
            this.z = false;
        }
        super.i();
    }

    @Override // com.chartboost.sdk.impl.u, com.chartboost.sdk.e
    public void d() {
        super.d();
        this.E.c();
        this.F.c();
        this.I.c();
        this.J.c();
        this.K.c();
        this.G.c();
        this.H.c();
        this.L.c();
        this.E = null;
        this.F = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.G = null;
        this.H = null;
        this.L = null;
    }

    public boolean p() {
        return this.r == 1;
    }

    @Override // com.chartboost.sdk.e
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a e() {
        return (a) super.e();
    }

    protected void r() {
        this.e.p();
    }

    protected boolean s() {
        switch (this.r) {
            case 0:
                return this.O || CBUtility.a(CBUtility.a());
            case 1:
                return this.N || CBUtility.a(CBUtility.a());
            case 2:
                return false;
            default:
                return true;
        }
    }

    public boolean t() {
        return this.Q;
    }

    public void a(boolean z) {
        this.Q = z;
    }

    public boolean u() {
        return this.R;
    }

    public void v() {
        if (this.t != null) {
            ChartboostFilesBridge.fileDelete(new File(this.t));
        }
        this.R = true;
        a(CBError.CBImpressionError.ERROR_PLAYING_VIDEO);
    }

    @Override // com.chartboost.sdk.e
    public float j() {
        return this.w;
    }

    @Override // com.chartboost.sdk.e
    public float k() {
        return this.v;
    }
}
