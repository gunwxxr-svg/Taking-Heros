package com.facebook.ads.internal.view.f;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.ads.internal.adapters.b.n;
import com.facebook.ads.internal.adapters.b.o;
import com.facebook.ads.internal.view.component.j;
import com.facebook.ads.internal.view.i;
import com.facebook.ads.internal.w.b.e;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class b extends RelativeLayout implements com.facebook.ads.internal.view.c.a.d, e.a {
    private static final int a = 0;
    private static final RelativeLayout.LayoutParams b = null;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final float f = 0.0f;
    private final o g;
    private final n h;
    private final com.facebook.ads.internal.adapters.b.b i;
    private final com.facebook.ads.internal.s.c j;
    private final i k;
    private final AtomicBoolean l;
    private final e m;
    private final e n;
    private final boolean o;
    private WeakReference<com.facebook.ads.internal.view.c.a> p;
    private com.facebook.ads.internal.view.c.a.b q;
    private com.facebook.ads.internal.view.component.c r;
    private com.facebook.ads.internal.view.f.a s;
    private RelativeLayout t;
    private boolean u;
    private Toast v;

    @Nullable
    private c w;

    private static class a implements View.OnClickListener {
        final WeakReference<b> a;

        a(b bVar) {
            this.a = new WeakReference<>(bVar);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a.get() != null) {
                b.g(this.a.get());
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.f.b$b, reason: collision with other inner class name */
    private static class ViewOnTouchListenerC0063b implements View.OnTouchListener {
        final WeakReference<com.facebook.ads.internal.view.c.a> a;
        final com.facebook.ads.internal.s.c b;
        final o c;

        private ViewOnTouchListenerC0063b(com.facebook.ads.internal.view.c.a aVar, com.facebook.ads.internal.s.c cVar, o oVar) {
            this.a = new WeakReference<>(aVar);
            this.b = cVar;
            this.c = oVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.a.get() == null || motionEvent.getAction() != 1) {
                return false;
            }
            HashMap map = new HashMap();
            this.a.get().getViewabilityChecker().a(map);
            map.put("touch", k.a(this.a.get().getTouchDataRecorder().e()));
            this.b.d(this.c.g(), map);
            return false;
        }
    }

    public interface c {
        void a();

        void a(com.facebook.ads.internal.x.a aVar, w wVar);

        void a(boolean z);

        void b();

        void c();

        void d();
    }

    /* JADX INFO: loaded from: classes.dex */
    private class d {
        private d() {
        }

        @JavascriptInterface
        public void onCTAClick() {
            b.g(b.this);
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;-><clinit>()V");
            safedk_b_clinit_679722f12d3d19ef3280874f730f4cc5();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, o oVar, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, c cVar2, boolean z, boolean z2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/f/b$c;ZZ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, oVar, cVar, interfaceC0055a, cVar2, z, z2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/f/b$c;ZZ)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, o p2, com.facebook.ads.internal.s.c p3, com.facebook.ads.internal.view.a.InterfaceC0055a p4, c p5, boolean p6, boolean p7, StartTimeStats p8) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/f/b$c;ZZ)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/f/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/f/b$c;ZZ)V")) {
            return;
        }
        super(p1);
        this.l = new AtomicBoolean();
        this.u = false;
        this.g = p2;
        this.h = p2.f().j();
        this.i = p2.e();
        this.j = p3;
        this.w = p5;
        this.k = new i(p1, p4, i.a.a);
        this.o = p7;
        this.m = new e(p6 ? this.h.c() : 0, this);
        this.n = new e(this.h.h() ? 2 : 0, new e.a() { // from class: com.facebook.ads.internal.view.f.b.1
            @Override // com.facebook.ads.internal.w.b.e.a
            public void a() {
                b.a(b.this);
            }

            @Override // com.facebook.ads.internal.w.b.e.a
            public void a(int i) {
            }
        });
        this.k.a(this.i.a(), true);
        this.k.setShowPageDetails(false);
        this.k.a(this.g.b(), this.g.g(), this.h.c());
        this.k.setToolbarListener(new i.b() { // from class: com.facebook.ads.internal.view.f.b.2
            @Override // com.facebook.ads.internal.view.i.b
            public void a() {
                if (b.b(b.this) != null) {
                    b.b(b.this).c();
                }
            }
        });
        x.a((View) this.k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        this.k.setLayoutParams(layoutParams);
        this.s = new com.facebook.ads.internal.view.f.a(getContext(), this.g);
        setLayoutParams(b);
        x.a((View) this, this.i.a().d(true));
        com.facebook.ads.internal.view.f.a aVar = this.s;
        RelativeLayout.LayoutParams layoutParams2 = b;
        if (aVar != null) {
            addView(aVar, layoutParams2);
        }
        x.a((View) this, -14473425);
        setLayoutParams(b);
    }

    private static TextView a(ViewGroup viewGroup) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->a(Landroid/view/ViewGroup;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->a(Landroid/view/ViewGroup;)Landroid/widget/TextView;");
        TextView textViewSafedk_b_a_450731a47d19b1074921299aa1689dbb = safedk_b_a_450731a47d19b1074921299aa1689dbb(viewGroup);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->a(Landroid/view/ViewGroup;)Landroid/widget/TextView;");
        return textViewSafedk_b_a_450731a47d19b1074921299aa1689dbb;
    }

    static /* synthetic */ void a(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->a(Lcom/facebook/ads/internal/view/f/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->a(Lcom/facebook/ads/internal/view/f/b;)V");
            safedk_b_a_87766399c724b027c9ac8df4b7603c6f(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->a(Lcom/facebook/ads/internal/view/f/b;)V");
        }
    }

    static /* synthetic */ boolean a(b bVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->a(Lcom/facebook/ads/internal/view/f/b;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->a(Lcom/facebook/ads/internal/view/f/b;Z)Z");
        boolean zSafedk_b_a_e9b7b22e313da2d19c6cfc3e6d2b62d7 = safedk_b_a_e9b7b22e313da2d19c6cfc3e6d2b62d7(bVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->a(Lcom/facebook/ads/internal/view/f/b;Z)Z");
        return zSafedk_b_a_e9b7b22e313da2d19c6cfc3e6d2b62d7;
    }

    static /* synthetic */ c b(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->b(Lcom/facebook/ads/internal/view/f/b;)Lcom/facebook/ads/internal/view/f/b$c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->b(Lcom/facebook/ads/internal/view/f/b;)Lcom/facebook/ads/internal/view/f/b$c;");
        c cVarSafedk_b_b_85ccdf3ac26a275b0157dd548599bfe7 = safedk_b_b_85ccdf3ac26a275b0157dd548599bfe7(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->b(Lcom/facebook/ads/internal/view/f/b;)Lcom/facebook/ads/internal/view/f/b$c;");
        return cVarSafedk_b_b_85ccdf3ac26a275b0157dd548599bfe7;
    }

    private void b(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->b(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->b(I)V");
            safedk_b_b_f63a7b659292e79ce81952a44ce44148(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->b(I)V");
        }
    }

    static /* synthetic */ WeakReference c(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->c(Lcom/facebook/ads/internal/view/f/b;)Ljava/lang/ref/WeakReference;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WeakReference) DexBridge.generateEmptyObject("Ljava/lang/ref/WeakReference;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->c(Lcom/facebook/ads/internal/view/f/b;)Ljava/lang/ref/WeakReference;");
        WeakReference weakReferenceSafedk_b_c_5f054f8171d61b9c53938fa9a4dc0f79 = safedk_b_c_5f054f8171d61b9c53938fa9a4dc0f79(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->c(Lcom/facebook/ads/internal/view/f/b;)Ljava/lang/ref/WeakReference;");
        return weakReferenceSafedk_b_c_5f054f8171d61b9c53938fa9a4dc0f79;
    }

    static /* synthetic */ AtomicBoolean d(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->d(Lcom/facebook/ads/internal/view/f/b;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->d(Lcom/facebook/ads/internal/view/f/b;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_b_d_9392c1b5b3718dc69902fcc7f9bf3447 = safedk_b_d_9392c1b5b3718dc69902fcc7f9bf3447(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->d(Lcom/facebook/ads/internal/view/f/b;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_b_d_9392c1b5b3718dc69902fcc7f9bf3447;
    }

    static /* synthetic */ e e(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->e(Lcom/facebook/ads/internal/view/f/b;)Lcom/facebook/ads/internal/w/b/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->e(Lcom/facebook/ads/internal/view/f/b;)Lcom/facebook/ads/internal/w/b/e;");
        e eVarSafedk_b_e_fe69d8e4308da9ee1e1fcdc561065e05 = safedk_b_e_fe69d8e4308da9ee1e1fcdc561065e05(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->e(Lcom/facebook/ads/internal/view/f/b;)Lcom/facebook/ads/internal/w/b/e;");
        return eVarSafedk_b_e_fe69d8e4308da9ee1e1fcdc561065e05;
    }

    static /* synthetic */ void f(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->f(Lcom/facebook/ads/internal/view/f/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->f(Lcom/facebook/ads/internal/view/f/b;)V");
            safedk_b_f_48bb572301b5056078d92aebc161f01f(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->f(Lcom/facebook/ads/internal/view/f/b;)V");
        }
    }

    private void g() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->g()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->g()V");
            safedk_b_g_2a1ed6a797a283f0d831b04fef05078a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->g()V");
        }
    }

    static /* synthetic */ void g(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->g(Lcom/facebook/ads/internal/view/f/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->g(Lcom/facebook/ads/internal/view/f/b;)V");
            safedk_b_g_61008949acdefc77bd2da559df0fa6bd(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->g(Lcom/facebook/ads/internal/view/f/b;)V");
        }
    }

    private String getMarkupUrl() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->getMarkupUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->getMarkupUrl()Ljava/lang/String;");
        String strSafedk_b_getMarkupUrl_3ad814734f81b0870438c34ad2d16f98 = safedk_b_getMarkupUrl_3ad814734f81b0870438c34ad2d16f98();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->getMarkupUrl()Ljava/lang/String;");
        return strSafedk_b_getMarkupUrl_3ad814734f81b0870438c34ad2d16f98;
    }

    private static TextView safedk_b_a_450731a47d19b1074921299aa1689dbb(ViewGroup p0) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= p0.getChildCount()) {
                return null;
            }
            View childAt = p0.getChildAt(i2);
            if (childAt instanceof TextView) {
                return (TextView) childAt;
            }
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
            i = i2 + 1;
        }
    }

    static void safedk_b_a_87766399c724b027c9ac8df4b7603c6f(b p0) {
        p0.g();
    }

    static boolean safedk_b_a_e9b7b22e313da2d19c6cfc3e6d2b62d7(b p0, boolean p1) {
        p0.u = p1;
        return p1;
    }

    static c safedk_b_b_85ccdf3ac26a275b0157dd548599bfe7(b p0) {
        return p0.w;
    }

    private void safedk_b_b_f63a7b659292e79ce81952a44ce44148(int p0) {
        if (this.v == null) {
            return;
        }
        this.v.setGravity(49, 0, a);
        String strValueOf = String.valueOf(p0);
        TextView textViewA = a((ViewGroup) this.v.getView());
        if (textViewA != null) {
            textViewA.setText(this.h.e().replace("[secs]", strValueOf));
            textViewA.setGravity(17);
        }
    }

    static WeakReference safedk_b_c_5f054f8171d61b9c53938fa9a4dc0f79(b p0) {
        return p0.p;
    }

    static void safedk_b_clinit_679722f12d3d19ef3280874f730f4cc5() {
        a = (int) (64.0f * x.b);
        b = new RelativeLayout.LayoutParams(-1, -1);
        c = (int) (16.0f * x.b);
        d = (int) (12.0f * x.b);
        e = (int) (10.0f * x.b);
        f = (int) (4.0f * x.b);
    }

    static AtomicBoolean safedk_b_d_9392c1b5b3718dc69902fcc7f9bf3447(b p0) {
        return p0.l;
    }

    static e safedk_b_e_fe69d8e4308da9ee1e1fcdc561065e05(b p0) {
        return p0.m;
    }

    static void safedk_b_f_48bb572301b5056078d92aebc161f01f(b p0) {
        if (p0.v == null || p0.v.getView().getWindowVisibility() != 0) {
            p0.v = Toast.makeText(p0.getContext(), p0.h.e(), 1);
            p0.b(p0.m.e());
            p0.v.show();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x01f2  */
    private void safedk_b_g_2a1ed6a797a283f0d831b04fef05078a() {
        if (this.w != null) {
            this.w.a();
        }
        this.t = new RelativeLayout(getContext());
        x.a((View) this.t);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(c, d, c, d);
        layoutParams.addRule(12);
        this.t.setLayoutParams(layoutParams);
        com.facebook.ads.internal.view.component.c cVar = new com.facebook.ads.internal.view.component.c(getContext(), true, false, this.i.a());
        cVar.setButtonColor(452984831);
        cVar.setText(this.g.d().b());
        cVar.getBackground().setAlpha(0);
        x.a(cVar);
        cVar.setOnClickListener(new a(this));
        cVar.setTextSize(14.0f);
        cVar.setIncludeFontPadding(false);
        cVar.setPadding(e, e, e, e);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        cVar.setLayoutParams(layoutParams2);
        if (!this.o) {
            cVar.setVisibility(8);
        }
        this.r = cVar;
        com.facebook.ads.internal.view.component.c cVar2 = this.r;
        j jVar = new j(getContext(), this.g.e().a(), true, 16, 14, 0);
        x.a((View) jVar);
        jVar.a(this.g.c().a(), this.g.c().b(), null, false, true);
        TextView descriptionTextView = jVar.getDescriptionTextView();
        descriptionTextView.setAlpha(0.8f);
        descriptionTextView.setMaxLines(1);
        descriptionTextView.setEllipsize(TextUtils.TruncateAt.END);
        TextView titleTextView = jVar.getTitleTextView();
        titleTextView.setMaxLines(1);
        titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(0, cVar2.getId());
        layoutParams3.setMargins(0, 0, c, 0);
        jVar.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
        layoutParams4.addRule(6, jVar.getId());
        layoutParams4.addRule(8, jVar.getId());
        this.q = new com.facebook.ads.internal.view.c.a.c() { // from class: com.facebook.ads.internal.view.f.b.3
            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void a(int i, @Nullable String str) {
                b.a(b.this, true);
                if (b.c(b.this).get() != null) {
                    ((com.facebook.ads.internal.view.c.a) b.c(b.this).get()).setVisibility(4);
                }
                if (b.b(b.this) != null) {
                    b.b(b.this).d();
                }
            }

            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void b() {
                if (!b.d(b.this).compareAndSet(false, true) || b.c(b.this).get() == null || b.b(b.this) == null) {
                    return;
                }
                com.facebook.ads.internal.view.c.a aVar = (com.facebook.ads.internal.view.c.a) b.c(b.this).get();
                b.b(b.this).a(aVar.getViewabilityChecker(), aVar.getTouchDataRecorder());
                b.e(b.this).a();
            }
        };
        com.facebook.ads.internal.view.c.a aVar = new com.facebook.ads.internal.view.c.a(getContext(), new WeakReference(this.q), 10);
        aVar.setLogMultipleImpressions(false);
        aVar.setWaitForAssetsToLoad(true);
        aVar.setCheckAssetsByJavascriptBridge(false);
        aVar.setWebViewTimeoutInMillis(this.h.g());
        aVar.setRequestId(this.g.a());
        WebSettings settings = aVar.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
        }
        this.p = new WeakReference<>(aVar);
        FacebookAudienceNetworkNetworkBridge.webviewLoadUrl(aVar, getMarkupUrl());
        aVar.setOnTouchListener(new ViewOnTouchListenerC0063b(aVar, this.j, this.g));
        aVar.addJavascriptInterface(new d(), "FbPlayableAd");
        aVar.setCornerRadius(f);
        x.a((View) this, -14473425);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.setMargins(c, 0, c, 0);
        layoutParams5.addRule(3, this.k.getId());
        layoutParams5.addRule(2, this.t.getId());
        aVar.setLayoutParams(layoutParams5);
        aVar.setVisibility(4);
        aVar.setOnAssetsLoadedListener(this);
        RelativeLayout relativeLayout = this.t;
        if (jVar != null) {
            relativeLayout.addView(jVar);
        }
        RelativeLayout relativeLayout2 = this.t;
        com.facebook.ads.internal.view.component.c cVar3 = this.r;
        if (cVar3 != null) {
            relativeLayout2.addView(cVar3);
        }
        View view = this.k;
        if (view != null) {
            addView(view);
            if (aVar != null) {
                addView(aVar);
            }
        } else {
            addView(aVar);
        }
        View view2 = this.t;
        if (view2 != null) {
            addView(view2);
        }
        this.k.setVisibility(4);
        aVar.setVisibility(4);
        aVar.setTranslationY(50.0f);
        this.t.setVisibility(4);
        this.t.setTranslationY(200.0f);
    }

    static void safedk_b_g_61008949acdefc77bd2da559df0fa6bd(b p0) {
        boolean z = (p0.o || p0.m.d()) ? false : true;
        if (p0.w != null) {
            p0.w.a(z);
        }
        if (z) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.ads.internal.view.f.b.4
                @Override // java.lang.Runnable
                public void run() {
                    b.f(b.this);
                }
            });
        }
    }

    private String safedk_b_getMarkupUrl_3ad814734f81b0870438c34ad2d16f98() {
        return !TextUtils.isEmpty(this.h.j()) ? this.h.j() : this.h.a();
    }

    @Override // com.facebook.ads.internal.w.b.e.a
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->a()V");
            safedk_b_a_cac1e18827293ed53a2d02563f9def58();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.w.b.e.a
    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->a(I)V");
            safedk_b_a_df7e3395edbc630986a114e86dc295ce(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->a(I)V");
        }
    }

    @Override // com.facebook.ads.internal.view.c.a.d
    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->b()V");
            safedk_b_b_ff8ab94cf04c9fd8c12a7ee8c1fa9454();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->b()V");
        }
    }

    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->c()V");
            safedk_b_c_6a58dea63b29615b57bea743780937a0();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->c()V");
        }
    }

    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->d()V");
            safedk_b_d_04ddf4ec2656db8ab0f7346df9ab1741();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->d()V");
        }
    }

    public void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->e()V");
            safedk_b_e_76d50172abd8acb383118455c75095ba();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->e()V");
        }
    }

    public void f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->f()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->f()V");
            safedk_b_f_28d5d5c72f4b08307199e91d880d4810();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->f()V");
        }
    }

    public com.facebook.ads.internal.view.c.a getAdWebView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/b;->getAdWebView()Lcom/facebook/ads/internal/view/c/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.c.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/c/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/b;->getAdWebView()Lcom/facebook/ads/internal/view/c/a;");
        com.facebook.ads.internal.view.c.a aVarSafedk_b_getAdWebView_750bc8169f18e182677346ea988a6578 = safedk_b_getAdWebView_750bc8169f18e182677346ea988a6578();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/b;->getAdWebView()Lcom/facebook/ads/internal/view/c/a;");
        return aVarSafedk_b_getAdWebView_750bc8169f18e182677346ea988a6578;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_b_a_cac1e18827293ed53a2d02563f9def58() {
        if (this.w != null) {
            this.w.b();
        }
        this.k.a(true);
        if (this.o) {
            return;
        }
        x.a((ViewGroup) this, 500);
        this.r.setVisibility(0);
    }

    public void safedk_b_a_df7e3395edbc630986a114e86dc295ce(int p0) {
        this.k.setProgress((1.0f - (p0 / this.h.c())) * 100.0f);
        b(p0);
    }

    public void safedk_b_b_ff8ab94cf04c9fd8c12a7ee8c1fa9454() {
        com.facebook.ads.internal.view.c.a adWebView;
        if (this.u || this.p.get() == null || (adWebView = getAdWebView()) == null) {
            return;
        }
        x.a((ViewGroup) this);
        adWebView.setVisibility(0);
        x.b(this.s);
        this.k.setVisibility(0);
        this.t.setVisibility(0);
        adWebView.animate().setStartDelay(100L).setDuration(300L).translationYBy(-50.0f);
        this.t.animate().setStartDelay(100L).setDuration(300L).translationYBy(-200.0f);
    }

    public void safedk_b_c_6a58dea63b29615b57bea743780937a0() {
        if (this.h.h()) {
            this.n.a();
        } else {
            removeAllViews();
            g();
        }
    }

    public void safedk_b_d_04ddf4ec2656db8ab0f7346df9ab1741() {
        if (!this.n.d()) {
            this.n.a();
        } else {
            if (this.m.c()) {
                return;
            }
            this.m.a();
        }
    }

    public void safedk_b_e_76d50172abd8acb383118455c75095ba() {
        this.n.b();
        this.m.b();
    }

    public void safedk_b_f_28d5d5c72f4b08307199e91d880d4810() {
        this.n.b();
        this.m.b();
        this.k.setToolbarListener(null);
        com.facebook.ads.internal.view.c.a aVar = this.p != null ? this.p.get() : null;
        if (aVar != null) {
            aVar.removeJavascriptInterface("FbPlayableAd");
        }
        this.w = null;
        this.v = null;
    }

    public com.facebook.ads.internal.view.c.a safedk_b_getAdWebView_750bc8169f18e182677346ea988a6578() {
        if (this.p != null) {
            return this.p.get();
        }
        return null;
    }
}
