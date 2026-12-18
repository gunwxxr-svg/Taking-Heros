package com.facebook.ads.internal.view.component.a.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.b.h;
import com.facebook.ads.internal.view.i.b.i;
import com.facebook.ads.internal.view.i.b.j;
import com.facebook.ads.internal.view.i.b.k;
import com.facebook.ads.internal.view.i.b.l;
import com.facebook.ads.internal.view.i.b.m;
import com.facebook.ads.internal.view.i.b.n;
import com.facebook.ads.internal.view.i.b.w;
import com.facebook.ads.internal.view.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends com.facebook.ads.internal.view.component.a.c {
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private x f;
    private com.facebook.ads.internal.view.e.a.d g;
    private RelativeLayout h;
    private final String i;
    private final Paint j;
    private boolean k;
    private com.facebook.ads.internal.view.e.a.a l;
    private final Path m;
    private final RectF n;
    private boolean o;
    private boolean p;
    private a q;
    private final com.facebook.ads.internal.view.i.b.x r;
    private final com.facebook.ads.internal.view.i.b.d s;
    private final l t;
    private final j u;
    private final n v;

    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.component.a.a.b$b, reason: collision with other inner class name */
    private static class C0061b implements com.facebook.ads.internal.view.c.e {
        final WeakReference<b> a;

        private C0061b(b bVar) {
            this.a = new WeakReference<>(bVar);
        }

        @Override // com.facebook.ads.internal.view.c.e
        public void a(boolean z) {
            b bVar = this.a.get();
            if (bVar != null) {
                b.b(bVar, z);
                b.b(bVar);
            }
        }
    }

    public interface c {
        void a(int i);
    }

    public interface d {
        void a(View view);

        void b(View view);
    }

    public interface e {
        float a();

        void a(float f);
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;-><clinit>()V");
            safedk_b_clinit_97d1269514f29f75b893e423014bb816();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    b(com.facebook.ads.internal.view.component.a.e eVar, h hVar, boolean z, String str, com.facebook.ads.internal.view.e.a.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;ZLjava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, hVar, z, str, aVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;ZLjava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(com.facebook.ads.internal.view.component.a.e p1, h p2, boolean p3, String p4, com.facebook.ads.internal.view.e.a.a p5, StartTimeStats p6) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;ZLjava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/a/b;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Lcom/facebook/ads/internal/adapters/b/h;ZLjava/lang/String;Lcom/facebook/ads/internal/view/e/a/a;)V")) {
            return;
        }
        super(p1, p2, p3);
        this.m = new Path();
        this.n = new RectF();
        this.r = new com.facebook.ads.internal.view.i.b.x() { // from class: com.facebook.ads.internal.view.component.a.a.b.1
            @Override // com.facebook.ads.internal.o.f
            public void a(w wVar) {
                b.a(b.this).c().a(b.this.getVideoView().getVolume());
            }
        };
        this.s = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.component.a.a.b.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                b.a(b.this).d().a(((Integer) b.this.getTag(-1593835536)).intValue());
            }
        };
        this.t = new l() { // from class: com.facebook.ads.internal.view.component.a.a.b.3
            @Override // com.facebook.ads.internal.o.f
            public void a(k kVar) {
                b.a(b.this).e().a(b.this);
            }
        };
        this.u = new j() { // from class: com.facebook.ads.internal.view.component.a.a.b.4
            @Override // com.facebook.ads.internal.o.f
            public void a(i iVar) {
                b.a(b.this).e().b(b.this);
            }
        };
        this.v = new n() { // from class: com.facebook.ads.internal.view.component.a.a.b.5
            @Override // com.facebook.ads.internal.o.f
            public void a(m mVar) {
                b.a(b.this, true);
                b.b(b.this);
            }
        };
        this.l = p5;
        this.i = p4;
        setGravity(17);
        setPadding(c, 0, c, c);
        com.facebook.ads.internal.w.b.x.a((View) this, 0);
        setUpView(getContext());
        this.j = new Paint();
        this.j.setColor(-16777216);
        this.j.setStyle(Paint.Style.FILL);
        this.j.setAlpha(16);
        this.j.setAntiAlias(true);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.e.a.a a(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/view/component/a/a/b;)Lcom/facebook/ads/internal/view/e/a/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.e.a.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/e/a/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/view/component/a/a/b;)Lcom/facebook/ads/internal/view/e/a/a;");
        com.facebook.ads.internal.view.e.a.a aVarSafedk_b_a_bf08f24d61e2bb2b266fd1cfc4370544 = safedk_b_a_bf08f24d61e2bb2b266fd1cfc4370544(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/view/component/a/a/b;)Lcom/facebook/ads/internal/view/e/a/a;");
        return aVarSafedk_b_a_bf08f24d61e2bb2b266fd1cfc4370544;
    }

    private void a(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a(Landroid/view/View;)V");
            safedk_b_a_94dbb3017c72e625d213fc4ba239153d(view);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a(Landroid/view/View;)V");
        }
    }

    static /* synthetic */ boolean a(b bVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/view/component/a/a/b;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/view/component/a/a/b;Z)Z");
        boolean zSafedk_b_a_c0ba9a96f82b2f1fb5dc42b6802ac0c6 = safedk_b_a_c0ba9a96f82b2f1fb5dc42b6802ac0c6(bVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/view/component/a/a/b;Z)Z");
        return zSafedk_b_a_c0ba9a96f82b2f1fb5dc42b6802ac0c6;
    }

    static /* synthetic */ void b(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->b(Lcom/facebook/ads/internal/view/component/a/a/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->b(Lcom/facebook/ads/internal/view/component/a/a/b;)V");
            safedk_b_b_bc3dcade9c3ac6858d744b30c167b9f2(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->b(Lcom/facebook/ads/internal/view/component/a/a/b;)V");
        }
    }

    static /* synthetic */ boolean b(b bVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->b(Lcom/facebook/ads/internal/view/component/a/a/b;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->b(Lcom/facebook/ads/internal/view/component/a/a/b;Z)Z");
        boolean zSafedk_b_b_b33a32c0a5100e3dbafe358a2e9ce3db = safedk_b_b_b33a32c0a5100e3dbafe358a2e9ce3db(bVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->b(Lcom/facebook/ads/internal/view/component/a/a/b;Z)Z");
        return zSafedk_b_b_b33a32c0a5100e3dbafe358a2e9ce3db;
    }

    private void safedk_b_a_94dbb3017c72e625d213fc4ba239153d(View p0) {
        p0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        com.facebook.ads.internal.w.b.x.a(p0);
    }

    static com.facebook.ads.internal.view.e.a.a safedk_b_a_bf08f24d61e2bb2b266fd1cfc4370544(b p0) {
        return p0.l;
    }

    static boolean safedk_b_a_c0ba9a96f82b2f1fb5dc42b6802ac0c6(b p0, boolean p1) {
        p0.p = p1;
        return p1;
    }

    static boolean safedk_b_b_b33a32c0a5100e3dbafe358a2e9ce3db(b p0, boolean p1) {
        p0.o = p1;
        return p1;
    }

    static void safedk_b_b_bc3dcade9c3ac6858d744b30c167b9f2(b p0) {
        if (p0.q == null) {
            return;
        }
        if (!(p0.f() && p0.p) && (p0.f() || !p0.o)) {
            return;
        }
        p0.q.a();
    }

    static void safedk_b_clinit_97d1269514f29f75b893e423014bb816() {
        c = (int) (1.0f * com.facebook.ads.internal.w.b.x.b);
        d = (int) (4.0f * com.facebook.ads.internal.w.b.x.b);
        e = (int) (6.0f * com.facebook.ads.internal.w.b.x.b);
    }

    private void safedk_b_setUpView_435ecce6535ea07572d7f0410fdc5918(Context p0) {
        setUpImageView(p0);
        setUpVideoView(p0);
        setUpMediaContainer(p0);
        RelativeLayout relativeLayout = this.h;
        x xVar = this.f;
        if (xVar != null) {
            relativeLayout.addView(xVar);
        }
        RelativeLayout relativeLayout2 = this.h;
        com.facebook.ads.internal.view.e.a.d dVar = this.g;
        if (dVar != null) {
            relativeLayout2.addView(dVar);
        }
        a(p0);
    }

    private void setUpView(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setUpView(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setUpView(Landroid/content/Context;)V");
            safedk_b_setUpView_435ecce6535ea07572d7f0410fdc5918(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setUpView(Landroid/content/Context;)V");
        }
    }

    protected abstract void a(Context context);

    public void a(com.facebook.ads.internal.adapters.b.i iVar, Map<String, String> map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/util/Map;)V");
            safedk_b_a_cf52ba8db5b897d1eab4b5f0820e7dd0(iVar, map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/util/Map;)V");
        }
    }

    public void a(String str, String str2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_b_a_54377b9c31d0841639623fa21d237d9b(str, str2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public void a(Map<String, String> map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a(Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a(Ljava/util/Map;)V");
            safedk_b_a_a977dc930b874ca56c8fc38024eba6c4(map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a(Ljava/util/Map;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->a()Z");
        boolean zSafedk_b_a_bce071afb04ef5bf5f532b70b34612b8 = safedk_b_a_bce071afb04ef5bf5f532b70b34612b8();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->a()Z");
        return zSafedk_b_a_bce071afb04ef5bf5f532b70b34612b8;
    }

    @Override // com.facebook.ads.internal.view.component.a.c
    protected boolean e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->e()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.e();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->e()Z");
        boolean zSafedk_b_e_f6ed35b53d36a825a9973c714e035b89 = safedk_b_e_f6ed35b53d36a825a9973c714e035b89();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->e()Z");
        return zSafedk_b_e_f6ed35b53d36a825a9973c714e035b89;
    }

    public boolean f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->f()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->f()Z");
        boolean zSafedk_b_f_cf90b22c5bdb81c1aa8ab1a81d1a747d = safedk_b_f_cf90b22c5bdb81c1aa8ab1a81d1a747d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->f()Z");
        return zSafedk_b_f_cf90b22c5bdb81c1aa8ab1a81d1a747d;
    }

    public boolean g() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->g()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->g()Z");
        boolean zSafedk_b_g_2b454ef35ccc3536deda07bdee8b5ccd = safedk_b_g_2b454ef35ccc3536deda07bdee8b5ccd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->g()Z");
        return zSafedk_b_g_2b454ef35ccc3536deda07bdee8b5ccd;
    }

    protected final RelativeLayout getMediaContainer() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->getMediaContainer()Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->getMediaContainer()Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayoutSafedk_b_getMediaContainer_f25ab945d28145bc30d3f0009e1e8e76 = safedk_b_getMediaContainer_f25ab945d28145bc30d3f0009e1e8e76();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->getMediaContainer()Landroid/widget/RelativeLayout;");
        return relativeLayoutSafedk_b_getMediaContainer_f25ab945d28145bc30d3f0009e1e8e76;
    }

    public final com.facebook.ads.internal.view.e.a.d getVideoView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->getVideoView()Lcom/facebook/ads/internal/view/e/a/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.e.a.d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/e/a/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->getVideoView()Lcom/facebook/ads/internal/view/e/a/d;");
        com.facebook.ads.internal.view.e.a.d dVarSafedk_b_getVideoView_6a244719631c0b14a6c65c72d27d01c9 = safedk_b_getVideoView_6a244719631c0b14a6c65c72d27d01c9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->getVideoView()Lcom/facebook/ads/internal/view/e/a/d;");
        return dVarSafedk_b_getVideoView_6a244719631c0b14a6c65c72d27d01c9;
    }

    public void h() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->h()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->h()V");
            safedk_b_h_3e325491d82f1e3728c469c1b3cadcef();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->h()V");
        }
    }

    public void i() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->i()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->i()V");
            safedk_b_i_a63c9a1d9bcf02d122463b17d40b6f2e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->i()V");
        }
    }

    public void j() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->j()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->j()V");
            safedk_b_j_c1b87800ec5f2db50096032c21083f98();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->j()V");
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_b_onDraw_aec922072982def8fa429ad24829a34c(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.facebook.ads.internal.view.component.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_b_a_54377b9c31d0841639623fa21d237d9b(String p0, String p1) {
        getTitleDescContainer().a(p0, p1, null, true, false);
    }

    public void safedk_b_a_a977dc930b874ca56c8fc38024eba6c4(Map<String, String> map) {
        this.g.c();
        if (f()) {
            this.g.a(getAdEventManager(), this.i, map);
        }
    }

    public boolean safedk_b_a_bce071afb04ef5bf5f532b70b34612b8() {
        return false;
    }

    public void safedk_b_a_cf52ba8db5b897d1eab4b5f0820e7dd0(com.facebook.ads.internal.adapters.b.i p0, Map<String, String> map) {
        getCtaButton().a(p0, this.i, map);
    }

    protected boolean safedk_b_e_f6ed35b53d36a825a9973c714e035b89() {
        return false;
    }

    public boolean safedk_b_f_cf90b22c5bdb81c1aa8ab1a81d1a747d() {
        return this.k;
    }

    public boolean safedk_b_g_2b454ef35ccc3536deda07bdee8b5ccd() {
        return f() && this.g.b();
    }

    protected RelativeLayout safedk_b_getMediaContainer_f25ab945d28145bc30d3f0009e1e8e76() {
        return this.h;
    }

    public com.facebook.ads.internal.view.e.a.d safedk_b_getVideoView_6a244719631c0b14a6c65c72d27d01c9() {
        return this.g;
    }

    public void safedk_b_h_3e325491d82f1e3728c469c1b3cadcef() {
        if (f()) {
            j();
            this.g.a(com.facebook.ads.internal.view.i.a.a.c);
        }
    }

    public void safedk_b_i_a63c9a1d9bcf02d122463b17d40b6f2e() {
        if (f()) {
            this.g.a();
        }
    }

    public void safedk_b_j_c1b87800ec5f2db50096032c21083f98() {
        float fA = this.l.c().a();
        if (!f() || fA == this.g.getVolume()) {
            return;
        }
        this.g.setVolume(fA);
    }

    protected void safedk_b_onDraw_aec922072982def8fa429ad24829a34c(Canvas p0) {
        this.m.reset();
        this.n.set(0.0f, 0.0f, getWidth(), getHeight());
        this.m.addRoundRect(this.n, e, e, Path.Direction.CW);
        p0.drawPath(this.m, this.j);
        this.n.set(c, 0.0f, getWidth() - c, getHeight() - c);
        this.m.addRoundRect(this.n, d, d, Path.Direction.CW);
        p0.clipPath(this.m);
        super.onDraw(p0);
    }

    public void safedk_b_setImageUrl_6857fd5de0a455a23a74ec90908f2063(String p0) {
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        new com.facebook.ads.internal.view.c.d(this.f).a().a(new C0061b()).a(p0);
    }

    public void safedk_b_setIsVideo_84b5f0d1f034eb070df32a0722f3a76e(boolean p0) {
        this.k = p0;
    }

    public void safedk_b_setOnAssetsLoadedListener_a10fb0ab02ff43676e6d16afdbb403a8(a p0) {
        this.q = p0;
    }

    protected void safedk_b_setUpImageView_d71cbef1b2fa97bb6e73f3940717c606(Context p0) {
        this.f = new x(p0);
        a(this.f);
    }

    protected void safedk_b_setUpMediaContainer_0c6e793f18fec0be16f3fa2353b9ddd4(Context p0) {
        this.h = new RelativeLayout(p0);
        a(this.h);
    }

    protected void safedk_b_setUpVideoView_5d171861e005babb0519ddf350d3fff5(Context p0) {
        this.g = new com.facebook.ads.internal.view.e.a.d(p0, getAdEventManager());
        a(this.g);
    }

    public void safedk_b_setVideoPlaceholderUrl_a9c425ae4b132dbe60145433adfc0b50(String p0) {
        this.g.setPlaceholderUrl(p0);
    }

    public void safedk_b_setVideoUrl_887f279579c74624d788519df8cc6eac(String p0) {
        this.f.setVisibility(8);
        this.g.setVisibility(0);
        this.g.setVideoURI(p0);
        this.g.a(this.r);
        this.g.a(this.s);
        this.g.a(this.t);
        this.g.a(this.u);
        this.g.a(this.v);
    }

    public void setImageUrl(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setImageUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setImageUrl(Ljava/lang/String;)V");
            safedk_b_setImageUrl_6857fd5de0a455a23a74ec90908f2063(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setImageUrl(Ljava/lang/String;)V");
        }
    }

    public void setIsVideo(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setIsVideo(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setIsVideo(Z)V");
            safedk_b_setIsVideo_84b5f0d1f034eb070df32a0722f3a76e(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setIsVideo(Z)V");
        }
    }

    public void setOnAssetsLoadedListener(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setOnAssetsLoadedListener(Lcom/facebook/ads/internal/view/component/a/a/b$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setOnAssetsLoadedListener(Lcom/facebook/ads/internal/view/component/a/a/b$a;)V");
            safedk_b_setOnAssetsLoadedListener_a10fb0ab02ff43676e6d16afdbb403a8(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setOnAssetsLoadedListener(Lcom/facebook/ads/internal/view/component/a/a/b$a;)V");
        }
    }

    protected void setUpImageView(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setUpImageView(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setUpImageView(Landroid/content/Context;)V");
            safedk_b_setUpImageView_d71cbef1b2fa97bb6e73f3940717c606(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setUpImageView(Landroid/content/Context;)V");
        }
    }

    protected void setUpMediaContainer(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setUpMediaContainer(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setUpMediaContainer(Landroid/content/Context;)V");
            safedk_b_setUpMediaContainer_0c6e793f18fec0be16f3fa2353b9ddd4(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setUpMediaContainer(Landroid/content/Context;)V");
        }
    }

    protected void setUpVideoView(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setUpVideoView(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setUpVideoView(Landroid/content/Context;)V");
            safedk_b_setUpVideoView_5d171861e005babb0519ddf350d3fff5(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setUpVideoView(Landroid/content/Context;)V");
        }
    }

    public void setVideoPlaceholderUrl(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setVideoPlaceholderUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setVideoPlaceholderUrl(Ljava/lang/String;)V");
            safedk_b_setVideoPlaceholderUrl_a9c425ae4b132dbe60145433adfc0b50(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setVideoPlaceholderUrl(Ljava/lang/String;)V");
        }
    }

    public void setVideoUrl(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a/b;->setVideoUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a/b;->setVideoUrl(Ljava/lang/String;)V");
            safedk_b_setVideoUrl_887f279579c74624d788519df8cc6eac(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a/b;->setVideoUrl(Ljava/lang/String;)V");
        }
    }
}
