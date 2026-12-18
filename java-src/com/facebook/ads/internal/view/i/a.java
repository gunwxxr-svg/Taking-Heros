package com.facebook.ads.internal.view.i;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.o.f;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.view.i.b.i;
import com.facebook.ads.internal.view.i.b.k;
import com.facebook.ads.internal.view.i.b.m;
import com.facebook.ads.internal.view.i.b.o;
import com.facebook.ads.internal.view.i.b.q;
import com.facebook.ads.internal.view.i.b.s;
import com.facebook.ads.internal.view.i.b.t;
import com.facebook.ads.internal.view.i.b.u;
import com.facebook.ads.internal.view.i.b.w;
import com.facebook.ads.internal.view.i.b.y;
import com.facebook.ads.internal.view.i.b.z;
import com.facebook.ads.internal.view.i.c.g;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends RelativeLayout implements c.a, com.facebook.ads.internal.view.i.d.e {
    private static final m b = null;
    private static final com.facebook.ads.internal.view.i.b.e c = null;
    private static final s d = null;
    private static final t e = null;
    private static final k f = null;
    private static final w g = null;
    private static final z h = null;
    private static final y i = null;
    protected final com.facebook.ads.internal.view.i.d.c a;
    private d j;
    private final List<com.facebook.ads.internal.view.i.a.b> k;
    private final Handler l;
    private final Handler m;
    private final com.facebook.ads.internal.o.e<f, com.facebook.ads.internal.o.d> n;
    private boolean o;
    private boolean p;
    private boolean q;
    private int r;
    private final View.OnTouchListener s;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;-><clinit>()V");
            safedk_a_clinit_fd55518845192a38cf2fc099a320299c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public a(Context context, AttributeSet attributeSet, int i2, int i3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i2, i3, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.k = new ArrayList();
        this.l = new Handler();
        this.m = new Handler();
        this.n = new com.facebook.ads.internal.o.e<>();
        this.q = false;
        this.r = 200;
        this.s = new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.a.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                a.b(a.this).a(new u(view, motionEvent));
                return false;
            }
        };
        if (com.facebook.ads.internal.r.a.a(p1)) {
            this.a = new com.facebook.ads.internal.view.i.d.a(p1, p2, p3, p4);
        } else {
            this.a = new com.facebook.ads.internal.view.i.d.b(p1, p2, p3, p4);
        }
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.k = new ArrayList();
        this.l = new Handler();
        this.m = new Handler();
        this.n = new com.facebook.ads.internal.o.e<>();
        this.q = false;
        this.r = 200;
        this.s = new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.a.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                a.b(a.this).a(new u(view, motionEvent));
                return false;
            }
        };
        if (com.facebook.ads.internal.r.a.a(p1)) {
            this.a = new com.facebook.ads.internal.view.i.d.a(p1, p2, p3);
        } else {
            this.a = new com.facebook.ads.internal.view.i.d.b(p1, p2, p3);
        }
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.k = new ArrayList();
        this.l = new Handler();
        this.m = new Handler();
        this.n = new com.facebook.ads.internal.o.e<>();
        this.q = false;
        this.r = 200;
        this.s = new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.a.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                a.b(a.this).a(new u(view, motionEvent));
                return false;
            }
        };
        if (com.facebook.ads.internal.r.a.a(p1)) {
            this.a = new com.facebook.ads.internal.view.i.d.a(p1, p2);
        } else {
            this.a = new com.facebook.ads.internal.view.i.d.b(p1, p2);
        }
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/a;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.k = new ArrayList();
        this.l = new Handler();
        this.m = new Handler();
        this.n = new com.facebook.ads.internal.o.e<>();
        this.q = false;
        this.r = 200;
        this.s = new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.a.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                a.b(a.this).a(new u(view, motionEvent));
                return false;
            }
        };
        if (com.facebook.ads.internal.r.a.a(p1)) {
            this.a = new com.facebook.ads.internal.view.i.d.a(p1);
        } else {
            this.a = new com.facebook.ads.internal.view.i.d.b(p1);
        }
        a();
    }

    private void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a()V");
            safedk_a_a_65f27922c685553b761f583bb62f39e4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a()V");
        }
    }

    static /* synthetic */ boolean a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a;)Z");
        boolean zSafedk_a_a_e3b5adef0743737c642894a861e75b2c = safedk_a_a_e3b5adef0743737c642894a861e75b2c(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a;)Z");
        return zSafedk_a_a_e3b5adef0743737c642894a861e75b2c;
    }

    static /* synthetic */ boolean a(a aVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a;Z)Z");
        boolean zSafedk_a_a_3374bd4b88248a5b909f1fbbfffcb897 = safedk_a_a_3374bd4b88248a5b909f1fbbfffcb897(aVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a;Z)Z");
        return zSafedk_a_a_3374bd4b88248a5b909f1fbbfffcb897;
    }

    static /* synthetic */ com.facebook.ads.internal.o.e b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->b(Lcom/facebook/ads/internal/view/i/a;)Lcom/facebook/ads/internal/o/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->b(Lcom/facebook/ads/internal/view/i/a;)Lcom/facebook/ads/internal/o/e;");
        com.facebook.ads.internal.o.e eVarSafedk_a_b_497fc7d98e28ba47345c3fb25d9cc66f = safedk_a_b_497fc7d98e28ba47345c3fb25d9cc66f(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->b(Lcom/facebook/ads/internal/view/i/a;)Lcom/facebook/ads/internal/o/e;");
        return eVarSafedk_a_b_497fc7d98e28ba47345c3fb25d9cc66f;
    }

    private void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->b()V");
            safedk_a_b_5ad9139a03e1d03ef809a6a063a70891();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->b()V");
        }
    }

    static /* synthetic */ int c(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->c(Lcom/facebook/ads/internal/view/i/a;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->c(Lcom/facebook/ads/internal/view/i/a;)I");
        int iSafedk_a_c_612083104cf2c93d4abde7e0e98804ca = safedk_a_c_612083104cf2c93d4abde7e0e98804ca(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->c(Lcom/facebook/ads/internal/view/i/a;)I");
        return iSafedk_a_c_612083104cf2c93d4abde7e0e98804ca;
    }

    static /* synthetic */ Handler d(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->d(Lcom/facebook/ads/internal/view/i/a;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->d(Lcom/facebook/ads/internal/view/i/a;)Landroid/os/Handler;");
        Handler handlerSafedk_a_d_dd1ccd58a0ef862c8efb737517d14ca3 = safedk_a_d_dd1ccd58a0ef862c8efb737517d14ca3(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->d(Lcom/facebook/ads/internal/view/i/a;)Landroid/os/Handler;");
        return handlerSafedk_a_d_dd1ccd58a0ef862c8efb737517d14ca3;
    }

    static /* synthetic */ void e(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->e(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->e(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_a_e_a1fd34033352c5788158535dcb1b333d(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->e(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    static /* synthetic */ m o() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->o()Lcom/facebook/ads/internal/view/i/b/m;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (m) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/m;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->o()Lcom/facebook/ads/internal/view/i/b/m;");
        m mVarSafedk_a_o_95dc7e4ba790b1d435e61c94c53be254 = safedk_a_o_95dc7e4ba790b1d435e61c94c53be254();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->o()Lcom/facebook/ads/internal/view/i/b/m;");
        return mVarSafedk_a_o_95dc7e4ba790b1d435e61c94c53be254;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.b.e p() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->p()Lcom/facebook/ads/internal/view/i/b/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.b.e) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/e;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->p()Lcom/facebook/ads/internal/view/i/b/e;");
        com.facebook.ads.internal.view.i.b.e eVarSafedk_a_p_e87926d4e6cf5c21a0a865c5a3ae46ca = safedk_a_p_e87926d4e6cf5c21a0a865c5a3ae46ca();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->p()Lcom/facebook/ads/internal/view/i/b/e;");
        return eVarSafedk_a_p_e87926d4e6cf5c21a0a865c5a3ae46ca;
    }

    static /* synthetic */ k q() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->q()Lcom/facebook/ads/internal/view/i/b/k;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (k) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/k;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->q()Lcom/facebook/ads/internal/view/i/b/k;");
        k kVarSafedk_a_q_c683a8381f828d8a87c0ef92b023c3ec = safedk_a_q_c683a8381f828d8a87c0ef92b023c3ec();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->q()Lcom/facebook/ads/internal/view/i/b/k;");
        return kVarSafedk_a_q_c683a8381f828d8a87c0ef92b023c3ec;
    }

    static /* synthetic */ t r() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->r()Lcom/facebook/ads/internal/view/i/b/t;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (t) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/t;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->r()Lcom/facebook/ads/internal/view/i/b/t;");
        t tVarSafedk_a_r_414a063112c8fca38ca758ec376c139a = safedk_a_r_414a063112c8fca38ca758ec376c139a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->r()Lcom/facebook/ads/internal/view/i/b/t;");
        return tVarSafedk_a_r_414a063112c8fca38ca758ec376c139a;
    }

    static /* synthetic */ s s() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->s()Lcom/facebook/ads/internal/view/i/b/s;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (s) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/s;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->s()Lcom/facebook/ads/internal/view/i/b/s;");
        s sVarSafedk_a_s_b9f0b225c5ce73d81c03cb34b0b57786 = safedk_a_s_b9f0b225c5ce73d81c03cb34b0b57786();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->s()Lcom/facebook/ads/internal/view/i/b/s;");
        return sVarSafedk_a_s_b9f0b225c5ce73d81c03cb34b0b57786;
    }

    static boolean safedk_a_a_3374bd4b88248a5b909f1fbbfffcb897(a p0, boolean p1) {
        p0.o = p1;
        return p1;
    }

    private void safedk_a_a_65f27922c685553b761f583bb62f39e4() {
        if (h() && (this.a instanceof com.facebook.ads.internal.view.i.d.a)) {
            ((com.facebook.ads.internal.view.i.d.a) this.a).setTestMode(AdInternalSettings.isTestMode(getContext()));
        }
        this.a.setRequestedVolume(1.0f);
        this.a.setVideoStateChangeListener(this);
        this.j = new d(getContext(), this.a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        View view = this.j;
        if (view != null) {
            addView(view, layoutParams);
        }
        setOnTouchListener(this.s);
    }

    static boolean safedk_a_a_e3b5adef0743737c642894a861e75b2c(a p0) {
        return p0.o;
    }

    static com.facebook.ads.internal.o.e safedk_a_b_497fc7d98e28ba47345c3fb25d9cc66f(a p0) {
        return p0.n;
    }

    private void safedk_a_b_5ad9139a03e1d03ef809a6a063a70891() {
        this.l.postDelayed(new Runnable() { // from class: com.facebook.ads.internal.view.i.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.a(a.this)) {
                    return;
                }
                a.b(a.this).a(new o(a.this.getCurrentPositionInMillis()));
                a.d(a.this).postDelayed(this, a.c(a.this));
            }
        }, this.r);
    }

    static int safedk_a_c_612083104cf2c93d4abde7e0e98804ca(a p0) {
        return p0.r;
    }

    static void safedk_a_clinit_fd55518845192a38cf2fc099a320299c() {
        b = new m();
        c = new com.facebook.ads.internal.view.i.b.e();
        d = new s();
        e = new t();
        f = new k();
        g = new w();
        h = new z();
        i = new y();
    }

    static Handler safedk_a_d_dd1ccd58a0ef862c8efb737517d14ca3(a p0) {
        return p0.l;
    }

    static void safedk_a_e_a1fd34033352c5788158535dcb1b333d(a p0) {
        p0.b();
    }

    static m safedk_a_o_95dc7e4ba790b1d435e61c94c53be254() {
        return b;
    }

    static com.facebook.ads.internal.view.i.b.e safedk_a_p_e87926d4e6cf5c21a0a865c5a3ae46ca() {
        return c;
    }

    static k safedk_a_q_c683a8381f828d8a87c0ef92b023c3ec() {
        return f;
    }

    static t safedk_a_r_414a063112c8fca38ca758ec376c139a() {
        return e;
    }

    static s safedk_a_s_b9f0b225c5ce73d81c03cb34b0b57786() {
        return d;
    }

    public void a(int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(I)V");
            safedk_a_a_22f7ea1694d6b471bdbc0b193484efe5(i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(I)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.e
    public void a(int i2, int i3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(II)V");
            safedk_a_a_4f823fb3ea94d126b97a31bcf1be98e9(i2, i3);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(II)V");
        }
    }

    public void a(com.facebook.ads.internal.view.i.a.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
            safedk_a_a_579cf308ec45a2c23242c888d5b6f3f5(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        }
    }

    public void a(com.facebook.ads.internal.view.i.a.b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a/b;)V");
            safedk_a_a_2a5b51a92c936497da63917d784beeb8(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/a/b;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.d.e
    public void a(com.facebook.ads.internal.view.i.d.d dVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/d/d;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/d/d;)V");
            safedk_a_a_01c59c7447e2522464b187b6a33fa0cc(dVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(Lcom/facebook/ads/internal/view/i/d/d;)V");
        }
    }

    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->a(Z)V");
            safedk_a_a_3bd6e3747f57cec55d01d824410786cd(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->a(Z)V");
        }
    }

    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->c()V");
            safedk_a_c_83e6c63f458ce4c0ba7fea2053c2c0df();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->c()V");
        }
    }

    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->d()V");
            safedk_a_d_e7428b6e1038afb3329325f0cc8446c4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->d()V");
        }
    }

    public void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->e()V");
            safedk_a_e_e7ef13f664c600e95ba9108d476436bd();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->e()V");
        }
    }

    public void f() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->f()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->f()V");
            safedk_a_f_0f3f3327fc56cfb7af8848796188c514();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->f()V");
        }
    }

    public void g() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->g()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->g()V");
            safedk_a_g_dd53c844590ef86512a1ec07e1686297();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->g()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public int getCurrentPositionInMillis() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getCurrentPositionInMillis()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getCurrentPositionInMillis()I");
        int iSafedk_a_getCurrentPositionInMillis_1e6666ddb448159ddc2fa02344b29de4 = safedk_a_getCurrentPositionInMillis_1e6666ddb448159ddc2fa02344b29de4();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getCurrentPositionInMillis()I");
        return iSafedk_a_getCurrentPositionInMillis_1e6666ddb448159ddc2fa02344b29de4;
    }

    public int getDuration() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getDuration()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getDuration()I");
        int iSafedk_a_getDuration_74e69ee047a2ee9f966cf1a06f26143c = safedk_a_getDuration_74e69ee047a2ee9f966cf1a06f26143c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getDuration()I");
        return iSafedk_a_getDuration_74e69ee047a2ee9f966cf1a06f26143c;
    }

    @NonNull
    public com.facebook.ads.internal.o.e<f, com.facebook.ads.internal.o.d> getEventBus() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getEventBus()Lcom/facebook/ads/internal/o/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getEventBus()Lcom/facebook/ads/internal/o/e;");
        com.facebook.ads.internal.o.e<f, com.facebook.ads.internal.o.d> eVarSafedk_a_getEventBus_bd649289959310a8b6edd141710466e4 = safedk_a_getEventBus_bd649289959310a8b6edd141710466e4();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getEventBus()Lcom/facebook/ads/internal/o/e;");
        return eVarSafedk_a_getEventBus_bd649289959310a8b6edd141710466e4;
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public long getInitialBufferTime() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getInitialBufferTime()J");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getInitialBufferTime()J");
        long jSafedk_a_getInitialBufferTime_b7194586ea78a17e14d22fc016ab8674 = safedk_a_getInitialBufferTime_b7194586ea78a17e14d22fc016ab8674();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getInitialBufferTime()J");
        return jSafedk_a_getInitialBufferTime_b7194586ea78a17e14d22fc016ab8674;
    }

    public com.facebook.ads.internal.view.i.d.d getState() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.d.d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/d/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        com.facebook.ads.internal.view.i.d.d dVarSafedk_a_getState_ce2d4a3e205d71946f9c0f6c7eab3612 = safedk_a_getState_ce2d4a3e205d71946f9c0f6c7eab3612();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getState()Lcom/facebook/ads/internal/view/i/d/d;");
        return dVarSafedk_a_getState_ce2d4a3e205d71946f9c0f6c7eab3612;
    }

    protected Handler getStateHandler() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getStateHandler()Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getStateHandler()Landroid/os/Handler;");
        Handler handlerSafedk_a_getStateHandler_e4cbebcd19b1591514423f740a2c03d9 = safedk_a_getStateHandler_e4cbebcd19b1591514423f740a2c03d9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getStateHandler()Landroid/os/Handler;");
        return handlerSafedk_a_getStateHandler_e4cbebcd19b1591514423f740a2c03d9;
    }

    public TextureView getTextureView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getTextureView()Landroid/view/TextureView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextureView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getTextureView()Landroid/view/TextureView;");
        TextureView textureViewSafedk_a_getTextureView_97db71013b8114020a040c3231b627a3 = safedk_a_getTextureView_97db71013b8114020a040c3231b627a3();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getTextureView()Landroid/view/TextureView;");
        return textureViewSafedk_a_getTextureView_97db71013b8114020a040c3231b627a3;
    }

    public int getVideoHeight() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getVideoHeight()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getVideoHeight()I");
        int iSafedk_a_getVideoHeight_eb700ace84572ce212ff8a1930be416c = safedk_a_getVideoHeight_eb700ace84572ce212ff8a1930be416c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getVideoHeight()I");
        return iSafedk_a_getVideoHeight_eb700ace84572ce212ff8a1930be416c;
    }

    public int getVideoProgressReportIntervalMs() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getVideoProgressReportIntervalMs()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getVideoProgressReportIntervalMs()I");
        int iSafedk_a_getVideoProgressReportIntervalMs_a55bd48b18d03877afea2ac633178d36 = safedk_a_getVideoProgressReportIntervalMs_a55bd48b18d03877afea2ac633178d36();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getVideoProgressReportIntervalMs()I");
        return iSafedk_a_getVideoProgressReportIntervalMs_a55bd48b18d03877afea2ac633178d36;
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public com.facebook.ads.internal.view.i.a.a getVideoStartReason() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getVideoStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getVideoStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        com.facebook.ads.internal.view.i.a.a aVarSafedk_a_getVideoStartReason_5a3af2edb57570155dc4a860f3b142d2 = safedk_a_getVideoStartReason_5a3af2edb57570155dc4a860f3b142d2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getVideoStartReason()Lcom/facebook/ads/internal/view/i/a/a;");
        return aVarSafedk_a_getVideoStartReason_5a3af2edb57570155dc4a860f3b142d2;
    }

    public View getVideoView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getVideoView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getVideoView()Landroid/view/View;");
        View viewSafedk_a_getVideoView_62584fac6ebfef55dad23f49761431bd = safedk_a_getVideoView_62584fac6ebfef55dad23f49761431bd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getVideoView()Landroid/view/View;");
        return viewSafedk_a_getVideoView_62584fac6ebfef55dad23f49761431bd;
    }

    public int getVideoWidth() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getVideoWidth()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getVideoWidth()I");
        int iSafedk_a_getVideoWidth_6096244b9de401ad95ac98a01bf9ac5f = safedk_a_getVideoWidth_6096244b9de401ad95ac98a01bf9ac5f();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getVideoWidth()I");
        return iSafedk_a_getVideoWidth_6096244b9de401ad95ac98a01bf9ac5f;
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public View getView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getView()Landroid/view/View;");
        View viewSafedk_a_getView_95748f54821569d9fda42cbd37d49277 = safedk_a_getView_95748f54821569d9fda42cbd37d49277();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getView()Landroid/view/View;");
        return viewSafedk_a_getView_95748f54821569d9fda42cbd37d49277;
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public float getVolume() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->getVolume()F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->getVolume()F");
        float fSafedk_a_getVolume_90ed148a01ed314996b8625b55d7cd71 = safedk_a_getVolume_90ed148a01ed314996b8625b55d7cd71();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->getVolume()F");
        return fSafedk_a_getVolume_90ed148a01ed314996b8625b55d7cd71;
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public boolean h() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->h()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->h()Z");
        boolean zSafedk_a_h_9ad15398ed2d689e053616bdda72c062 = safedk_a_h_9ad15398ed2d689e053616bdda72c062();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->h()Z");
        return zSafedk_a_h_9ad15398ed2d689e053616bdda72c062;
    }

    @Override // com.facebook.ads.internal.view.i.c.a
    public boolean i() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->i()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->i()Z");
        boolean zSafedk_a_i_4d36601051521629d076a3eeee3c838c = safedk_a_i_4d36601051521629d076a3eeee3c838c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->i()Z");
        return zSafedk_a_i_4d36601051521629d076a3eeee3c838c;
    }

    public boolean j() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->j()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->j()Z");
        boolean zSafedk_a_j_fcdb17abe21b52b30c1fd221ca1bd00f = safedk_a_j_fcdb17abe21b52b30c1fd221ca1bd00f();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->j()Z");
        return zSafedk_a_j_fcdb17abe21b52b30c1fd221ca1bd00f;
    }

    public boolean k() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->k()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->k()Z");
        boolean zSafedk_a_k_b1f9d17c438c96503488bf340d397df5 = safedk_a_k_b1f9d17c438c96503488bf340d397df5();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->k()Z");
        return zSafedk_a_k_b1f9d17c438c96503488bf340d397df5;
    }

    public void l() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->l()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->l()V");
            safedk_a_l_44e0989bbbd25cc48f3c0eeee1514f7e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->l()V");
        }
    }

    public boolean m() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->m()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->m()Z");
        boolean zSafedk_a_m_f9a631b2cfac2ceaf103f3514fee6210 = safedk_a_m_f9a631b2cfac2ceaf103f3514fee6210();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->m()Z");
        return zSafedk_a_m_f9a631b2cfac2ceaf103f3514fee6210;
    }

    public boolean n() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->n()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->n()Z");
        boolean zSafedk_a_n_7c35f36d7e93f2e116955ac02b248d3c = safedk_a_n_7c35f36d7e93f2e116955ac02b248d3c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->n()Z");
        return zSafedk_a_n_7c35f36d7e93f2e116955ac02b248d3c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->onAttachedToWindow()V");
        safedk_a_onAttachedToWindow_f1588e5f3e453fa9edba80004e8af950();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->onDetachedFromWindow()V");
        safedk_a_onDetachedFromWindow_891a1b4f017bad098b6d78da7f6aa9b5();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->onDetachedFromWindow()V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_a_a_01c59c7447e2522464b187b6a33fa0cc(final com.facebook.ads.internal.view.i.d.d p0) {
        final int currentPositionInMillis = getCurrentPositionInMillis();
        final int duration = getDuration();
        this.m.post(new Runnable() { // from class: com.facebook.ads.internal.view.i.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (p0 == com.facebook.ads.internal.view.i.d.d.c) {
                    a.b(a.this).a(a.o());
                    return;
                }
                if (p0 == com.facebook.ads.internal.view.i.d.d.h) {
                    a.a(a.this, true);
                    a.b(a.this).a(a.p());
                    return;
                }
                if (p0 == com.facebook.ads.internal.view.i.d.d.g) {
                    a.a(a.this, true);
                    a.d(a.this).removeCallbacksAndMessages(null);
                    a.b(a.this).a(new com.facebook.ads.internal.view.i.b.c(currentPositionInMillis, duration));
                } else if (p0 == com.facebook.ads.internal.view.i.d.d.d) {
                    a.b(a.this).a(a.q());
                    a.d(a.this).removeCallbacksAndMessages(null);
                    a.e(a.this);
                } else if (p0 == com.facebook.ads.internal.view.i.d.d.e) {
                    a.b(a.this).a(new i(currentPositionInMillis));
                    a.d(a.this).removeCallbacksAndMessages(null);
                } else if (p0 == com.facebook.ads.internal.view.i.d.d.a) {
                    a.b(a.this).a(a.r());
                    a.d(a.this).removeCallbacksAndMessages(null);
                }
            }
        });
    }

    public void safedk_a_a_22f7ea1694d6b471bdbc0b193484efe5(int p0) {
        this.l.removeCallbacksAndMessages(null);
        this.a.a(p0);
    }

    public void safedk_a_a_2a5b51a92c936497da63917d784beeb8(com.facebook.ads.internal.view.i.a.b p0) {
        this.k.add(p0);
    }

    public void safedk_a_a_3bd6e3747f57cec55d01d824410786cd(boolean p0) {
        if (m()) {
            return;
        }
        this.a.a(p0);
        this.q = p0;
    }

    public void safedk_a_a_4f823fb3ea94d126b97a31bcf1be98e9(final int p0, final int p1) {
        this.m.post(new Runnable() { // from class: com.facebook.ads.internal.view.i.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.b(a.this).a(new q(p0, p1));
            }
        });
        b();
    }

    public void safedk_a_a_579cf308ec45a2c23242c888d5b6f3f5(com.facebook.ads.internal.view.i.a.a p0) {
        if (this.o && this.a.getState() == com.facebook.ads.internal.view.i.d.d.g) {
            this.o = false;
        }
        this.a.a(p0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void safedk_a_c_83e6c63f458ce4c0ba7fea2053c2c0df() {
        for (com.facebook.ads.internal.view.i.a.b bVar : this.k) {
            if (bVar instanceof com.facebook.ads.internal.view.i.a.c) {
                com.facebook.ads.internal.view.i.a.c cVar = (com.facebook.ads.internal.view.i.a.c) bVar;
                if (cVar.getParent() == null) {
                    if (cVar instanceof g) {
                        this.j.a(cVar);
                    } else {
                        addView(cVar);
                    }
                }
            }
            bVar.a(this);
        }
    }

    public void safedk_a_d_e7428b6e1038afb3329325f0cc8446c4() {
        for (com.facebook.ads.internal.view.i.a.b bVar : this.k) {
            if (bVar instanceof com.facebook.ads.internal.view.i.a.c) {
                com.facebook.ads.internal.view.i.a.c cVar = (com.facebook.ads.internal.view.i.a.c) bVar;
                if (cVar instanceof g) {
                    this.j.b(cVar);
                } else {
                    x.b(cVar);
                }
            }
            bVar.b(this);
        }
    }

    public void safedk_a_e_e7ef13f664c600e95ba9108d476436bd() {
        if (m()) {
            return;
        }
        this.a.a();
    }

    public void safedk_a_f_0f3f3327fc56cfb7af8848796188c514() {
        this.m.post(new Runnable() { // from class: com.facebook.ads.internal.view.i.a.5
            @Override // java.lang.Runnable
            public void run() {
                a.this.getEventBus().a(a.s());
            }
        });
        this.a.b();
    }

    public void safedk_a_g_dd53c844590ef86512a1ec07e1686297() {
        this.a.c();
    }

    public int safedk_a_getCurrentPositionInMillis_1e6666ddb448159ddc2fa02344b29de4() {
        return this.a.getCurrentPosition();
    }

    public int safedk_a_getDuration_74e69ee047a2ee9f966cf1a06f26143c() {
        return this.a.getDuration();
    }

    @NonNull
    public com.facebook.ads.internal.o.e<f, com.facebook.ads.internal.o.d> safedk_a_getEventBus_bd649289959310a8b6edd141710466e4() {
        return this.n;
    }

    public long safedk_a_getInitialBufferTime_b7194586ea78a17e14d22fc016ab8674() {
        return this.a.getInitialBufferTime();
    }

    protected Handler safedk_a_getStateHandler_e4cbebcd19b1591514423f740a2c03d9() {
        return this.m;
    }

    public com.facebook.ads.internal.view.i.d.d safedk_a_getState_ce2d4a3e205d71946f9c0f6c7eab3612() {
        return this.a.getState();
    }

    public TextureView safedk_a_getTextureView_97db71013b8114020a040c3231b627a3() {
        return (TextureView) this.a;
    }

    public int safedk_a_getVideoHeight_eb700ace84572ce212ff8a1930be416c() {
        return this.a.getVideoHeight();
    }

    public int safedk_a_getVideoProgressReportIntervalMs_a55bd48b18d03877afea2ac633178d36() {
        return this.r;
    }

    public com.facebook.ads.internal.view.i.a.a safedk_a_getVideoStartReason_5a3af2edb57570155dc4a860f3b142d2() {
        return this.a.getStartReason();
    }

    public View safedk_a_getVideoView_62584fac6ebfef55dad23f49761431bd() {
        return this.j;
    }

    public int safedk_a_getVideoWidth_6096244b9de401ad95ac98a01bf9ac5f() {
        return this.a.getVideoWidth();
    }

    public View safedk_a_getView_95748f54821569d9fda42cbd37d49277() {
        return this;
    }

    public float safedk_a_getVolume_90ed148a01ed314996b8625b55d7cd71() {
        return this.a.getVolume();
    }

    public boolean safedk_a_h_9ad15398ed2d689e053616bdda72c062() {
        return com.facebook.ads.internal.r.a.a(getContext());
    }

    public boolean safedk_a_i_4d36601051521629d076a3eeee3c838c() {
        return this.p;
    }

    public boolean safedk_a_j_fcdb17abe21b52b30c1fd221ca1bd00f() {
        return getState() == com.facebook.ads.internal.view.i.d.d.d;
    }

    public boolean safedk_a_k_b1f9d17c438c96503488bf340d397df5() {
        return this.a.d();
    }

    public void safedk_a_l_44e0989bbbd25cc48f3c0eeee1514f7e() {
        this.a.setVideoStateChangeListener(null);
        this.a.e();
    }

    public boolean safedk_a_m_f9a631b2cfac2ceaf103f3514fee6210() {
        return getState() == com.facebook.ads.internal.view.i.d.d.e;
    }

    public boolean safedk_a_n_7c35f36d7e93f2e116955ac02b248d3c() {
        return m() && this.q;
    }

    protected void safedk_a_onAttachedToWindow_f1588e5f3e453fa9edba80004e8af950() {
        this.n.a(i);
        super.onAttachedToWindow();
    }

    protected void safedk_a_onDetachedFromWindow_891a1b4f017bad098b6d78da7f6aa9b5() {
        this.n.a(h);
        super.onDetachedFromWindow();
    }

    public void safedk_a_setControlsAnchorView_6409d621afd4f0777c3cf7ecd2348fe2(View p0) {
        if (this.a != null) {
            this.a.setControlsAnchorView(p0);
        }
    }

    public void safedk_a_setIsFullScreen_c80433169d7cc840eada50e42c505fe1(boolean p0) {
        this.p = p0;
        this.a.setFullScreen(p0);
    }

    public void safedk_a_setLayoutParams_5e39393dea5469a9ff17a64284db06ed(ViewGroup.LayoutParams p0) {
        super.setLayoutParams(p0);
    }

    public void safedk_a_setVideoMPD_39c0e7e97e21fa454ba156a788200209(String p0) {
        this.a.setVideoMPD(p0);
    }

    public void safedk_a_setVideoProgressReportIntervalMs_995d3a9290846e21dbc844e5ec3455ea(int p0) {
        this.r = p0;
    }

    public void safedk_a_setVideoURI_a9c637466f75da1793eae44cf6499b87(Uri p0) {
        if (p0 == null) {
            d();
        } else {
            c();
            this.a.setup(p0);
        }
        this.o = false;
    }

    public void safedk_a_setVideoURI_f0e82ed24bf68eb6bb659572aca8a42f(String p0) {
        setVideoURI(p0 != null ? Uri.parse(p0) : null);
    }

    public void safedk_a_setVolume_4bf52a6f842a0513671e350d6851cba5(float p0) {
        this.a.setRequestedVolume(p0);
        getEventBus().a(g);
    }

    public void setControlsAnchorView(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setControlsAnchorView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setControlsAnchorView(Landroid/view/View;)V");
            safedk_a_setControlsAnchorView_6409d621afd4f0777c3cf7ecd2348fe2(view);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setControlsAnchorView(Landroid/view/View;)V");
        }
    }

    public void setIsFullScreen(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setIsFullScreen(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setIsFullScreen(Z)V");
            safedk_a_setIsFullScreen_c80433169d7cc840eada50e42c505fe1(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setIsFullScreen(Z)V");
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setLayoutParams(layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_a_setLayoutParams_5e39393dea5469a9ff17a64284db06ed(layoutParams);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
    }

    public void setVideoMPD(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setVideoMPD(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setVideoMPD(Ljava/lang/String;)V");
            safedk_a_setVideoMPD_39c0e7e97e21fa454ba156a788200209(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setVideoMPD(Ljava/lang/String;)V");
        }
    }

    public void setVideoProgressReportIntervalMs(int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setVideoProgressReportIntervalMs(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setVideoProgressReportIntervalMs(I)V");
            safedk_a_setVideoProgressReportIntervalMs_995d3a9290846e21dbc844e5ec3455ea(i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setVideoProgressReportIntervalMs(I)V");
        }
    }

    public void setVideoURI(@Nullable Uri uri) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setVideoURI(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setVideoURI(Landroid/net/Uri;)V");
            safedk_a_setVideoURI_a9c637466f75da1793eae44cf6499b87(uri);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setVideoURI(Landroid/net/Uri;)V");
        }
    }

    public void setVideoURI(@Nullable String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setVideoURI(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setVideoURI(Ljava/lang/String;)V");
            safedk_a_setVideoURI_f0e82ed24bf68eb6bb659572aca8a42f(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setVideoURI(Ljava/lang/String;)V");
        }
    }

    public void setVolume(float f2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a;->setVolume(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a;->setVolume(F)V");
            safedk_a_setVolume_4bf52a6f842a0513671e350d6851cba5(f2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a;->setVolume(F)V");
        }
    }
}
