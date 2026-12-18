package com.facebook.ads.internal.view;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.v4.graphics.ColorUtils;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.component.CircularProgressView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class i extends LinearLayout implements com.facebook.ads.internal.view.i.a.b {
    public static final int a = 0;
    private static final float d = 0.0f;
    private static final int e = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final int j = 0;
    private final com.facebook.ads.internal.view.i.b.p b;
    private final com.facebook.ads.internal.view.i.b.d c;
    private final com.facebook.ads.internal.view.a.InterfaceC0055a k;
    private final ImageView l;
    private final FrameLayout m;
    private final ImageView n;
    private final CircularProgressView o;
    private final com.facebook.ads.internal.view.e.c p;
    private final RelativeLayout q;
    private final PopupMenu r;

    @Nullable
    private ImageView s;

    @Nullable
    private b t;

    @Nullable
    private com.facebook.ads.internal.view.i.a u;
    private int v;
    private boolean w;
    private boolean x;
    private PopupMenu.OnDismissListener y;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.i$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i$9;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i$9;-><clinit>()V");
                safedk_i$9_clinit_02a4d582a67f9b144cc40a4a0eb71ec9();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i$9;-><clinit>()V");
            }
        }

        static void safedk_i$9_clinit_02a4d582a67f9b144cc40a4a0eb71ec9() {
            a = new int[a.values().length];
            try {
                a[a.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[a.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[a.a.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i$a;-><clinit>()V");
            safedk_i$a_clinit_e7aa5d3fa2748a63048b91045d8b2143();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_i$a_clinit_e7aa5d3fa2748a63048b91045d8b2143() {
            a = new a("CROSS", 0);
            b = new a("ARROWS", 1);
            c = new a("DOWN_ARROW", 2);
            d = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        void a();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;-><clinit>()V");
            safedk_i_clinit_e796bebbc5263f7094393af0cd5736cc();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/i$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, interfaceC0055a, aVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/i$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private i(Context p1, com.facebook.ads.internal.view.a.InterfaceC0055a p2, a p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/i$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/view/i$a;)V")) {
            return;
        }
        super(p1);
        this.b = new com.facebook.ads.internal.view.i.b.p() { // from class: com.facebook.ads.internal.view.i.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (i.a(i.this) == null || i.b(i.this) == 0 || !i.c(i.this).isShown()) {
                    return;
                }
                float currentPositionInMillis = i.a(i.this).getCurrentPositionInMillis() / Math.min(i.b(i.this) * 1000.0f, i.a(i.this).getDuration());
                i.this.setProgress(100.0f * currentPositionInMillis);
                if (currentPositionInMillis >= 1.0f) {
                    i.this.a(true);
                    i.a(i.this).getEventBus().b(i.d(i.this), i.e(i.this));
                }
            }
        };
        this.c = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                if (i.a(i.this) == null || i.b(i.this) == 0 || !i.c(i.this).isShown() || i.f(i.this)) {
                    return;
                }
                i.this.a(true);
                i.a(i.this).getEventBus().b(i.d(i.this), i.e(i.this));
            }
        };
        this.v = 0;
        this.w = false;
        this.x = false;
        this.k = p2;
        setGravity(16);
        if (Build.VERSION.SDK_INT >= 14) {
            this.y = new PopupMenu.OnDismissListener() { // from class: com.facebook.ads.internal.view.i.3
                @Override // android.widget.PopupMenu.OnDismissListener
                public void onDismiss(PopupMenu popupMenu) {
                    i.a(i.this, false);
                }
            };
        }
        this.n = new ImageView(p1);
        this.n.setPadding(g, g, g, g);
        this.n.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (i.g(i.this) == null || !i.f(i.this)) {
                    return;
                }
                i.g(i.this).a();
            }
        });
        setCloseButtonStyle(p3);
        this.o = new CircularProgressView(p1);
        this.o.setPadding(g, g, g, g);
        this.o.setProgress(0.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(i, i, j, i);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(f, f);
        this.m = new FrameLayout(p1);
        this.m.setLayoutTransition(new LayoutTransition());
        FrameLayout frameLayout = this.m;
        ImageView imageView = this.n;
        if (imageView != null) {
            frameLayout.addView(imageView, layoutParams2);
        }
        FrameLayout frameLayout2 = this.m;
        CircularProgressView circularProgressView = this.o;
        if (circularProgressView != null) {
            frameLayout2.addView(circularProgressView, layoutParams2);
        }
        View view = this.m;
        if (view != null) {
            addView(view, layoutParams);
        }
        this.q = new RelativeLayout(p1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        this.p = new com.facebook.ads.internal.view.e.c(p1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 17;
        this.p.setLayoutParams(layoutParams4);
        RelativeLayout relativeLayout = this.q;
        com.facebook.ads.internal.view.e.c cVar = this.p;
        if (cVar != null) {
            relativeLayout.addView(cVar);
        }
        View view2 = this.q;
        if (view2 != null) {
            addView(view2, layoutParams3);
        }
        this.l = new ImageView(p1);
        this.l.setPadding(g, g, g, g);
        this.l.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.l.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.f));
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                i.h(i.this).show();
                i.a(i.this, true);
            }
        });
        this.r = new PopupMenu(p1, this.l);
        this.r.getMenu().add("Ad Choices");
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(e, e);
        layoutParams5.setMargins(0, h / 2, h / 2, h / 2);
        View view3 = this.l;
        if (view3 != null) {
            addView(view3, layoutParams5);
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a a(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_i_a_683c195a7a5fcd99e0dda900dad8fefa = safedk_i_a_683c195a7a5fcd99e0dda900dad8fefa(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_i_a_683c195a7a5fcd99e0dda900dad8fefa;
    }

    static /* synthetic */ boolean a(i iVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i;Z)Z");
        boolean zSafedk_i_a_063c77d3c745ca026712478c2424b6d4 = safedk_i_a_063c77d3c745ca026712478c2424b6d4(iVar, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i;Z)Z");
        return zSafedk_i_a_063c77d3c745ca026712478c2424b6d4;
    }

    static /* synthetic */ int b(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->b(Lcom/facebook/ads/internal/view/i;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->b(Lcom/facebook/ads/internal/view/i;)I");
        int iSafedk_i_b_fb8d6886e54e5f557bafa93633559d5f = safedk_i_b_fb8d6886e54e5f557bafa93633559d5f(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->b(Lcom/facebook/ads/internal/view/i;)I");
        return iSafedk_i_b_fb8d6886e54e5f557bafa93633559d5f;
    }

    static /* synthetic */ CircularProgressView c(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->c(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/component/CircularProgressView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (CircularProgressView) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/CircularProgressView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->c(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/component/CircularProgressView;");
        CircularProgressView circularProgressViewSafedk_i_c_964124029aa4c52a758ee27bee5d242a = safedk_i_c_964124029aa4c52a758ee27bee5d242a(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->c(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/component/CircularProgressView;");
        return circularProgressViewSafedk_i_c_964124029aa4c52a758ee27bee5d242a;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.b.p d(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->d(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/b/p;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.b.p) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/p;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->d(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/b/p;");
        com.facebook.ads.internal.view.i.b.p pVarSafedk_i_d_663bb7b2697e712bb395c07c53861872 = safedk_i_d_663bb7b2697e712bb395c07c53861872(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->d(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/b/p;");
        return pVarSafedk_i_d_663bb7b2697e712bb395c07c53861872;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.b.d e(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->e(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/b/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.b.d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/b/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->e(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/b/d;");
        com.facebook.ads.internal.view.i.b.d dVarSafedk_i_e_a290eee6ae4690db28803bd9a247469f = safedk_i_e_a290eee6ae4690db28803bd9a247469f(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->e(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i/b/d;");
        return dVarSafedk_i_e_a290eee6ae4690db28803bd9a247469f;
    }

    static /* synthetic */ boolean f(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->f(Lcom/facebook/ads/internal/view/i;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->f(Lcom/facebook/ads/internal/view/i;)Z");
        boolean zSafedk_i_f_f266ae61e8d8645f0e7b3000f0bf8e87 = safedk_i_f_f266ae61e8d8645f0e7b3000f0bf8e87(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->f(Lcom/facebook/ads/internal/view/i;)Z");
        return zSafedk_i_f_f266ae61e8d8645f0e7b3000f0bf8e87;
    }

    static /* synthetic */ b g(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->g(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i$b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->g(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i$b;");
        b bVarSafedk_i_g_c18b770180c254b2cd66135ae9af126b = safedk_i_g_c18b770180c254b2cd66135ae9af126b(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->g(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/i$b;");
        return bVarSafedk_i_g_c18b770180c254b2cd66135ae9af126b;
    }

    static /* synthetic */ PopupMenu h(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->h(Lcom/facebook/ads/internal/view/i;)Landroid/widget/PopupMenu;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (PopupMenu) DexBridge.generateEmptyObject("Landroid/widget/PopupMenu;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->h(Lcom/facebook/ads/internal/view/i;)Landroid/widget/PopupMenu;");
        PopupMenu popupMenuSafedk_i_h_40a65c004a90c86507aa5daada4a32b2 = safedk_i_h_40a65c004a90c86507aa5daada4a32b2(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->h(Lcom/facebook/ads/internal/view/i;)Landroid/widget/PopupMenu;");
        return popupMenuSafedk_i_h_40a65c004a90c86507aa5daada4a32b2;
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.InterfaceC0055a i(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->i(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->i(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/a$a;");
        com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055aSafedk_i_i_8ac9b19db6b1e9b0facdf5caa1b03d75 = safedk_i_i_8ac9b19db6b1e9b0facdf5caa1b03d75(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->i(Lcom/facebook/ads/internal/view/i;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_i_i_8ac9b19db6b1e9b0facdf5caa1b03d75;
    }

    static boolean safedk_i_a_063c77d3c745ca026712478c2424b6d4(i p0, boolean p1) {
        p0.w = p1;
        return p1;
    }

    static com.facebook.ads.internal.view.i.a safedk_i_a_683c195a7a5fcd99e0dda900dad8fefa(i p0) {
        return p0.u;
    }

    static int safedk_i_b_fb8d6886e54e5f557bafa93633559d5f(i p0) {
        return p0.v;
    }

    static CircularProgressView safedk_i_c_964124029aa4c52a758ee27bee5d242a(i p0) {
        return p0.o;
    }

    static void safedk_i_clinit_e796bebbc5263f7094393af0cd5736cc() {
        a = (int) (56.0f * com.facebook.ads.internal.w.b.x.b);
        d = Resources.getSystem().getDisplayMetrics().density;
        e = (int) (40.0f * d);
        f = (int) (44.0f * d);
        g = (int) (10.0f * d);
        h = (int) (16.0f * d);
        i = h - g;
        j = (h * 2) - g;
    }

    static com.facebook.ads.internal.view.i.b.p safedk_i_d_663bb7b2697e712bb395c07c53861872(i p0) {
        return p0.b;
    }

    static com.facebook.ads.internal.view.i.b.d safedk_i_e_a290eee6ae4690db28803bd9a247469f(i p0) {
        return p0.c;
    }

    static boolean safedk_i_f_f266ae61e8d8645f0e7b3000f0bf8e87(i p0) {
        return p0.x;
    }

    static b safedk_i_g_c18b770180c254b2cd66135ae9af126b(i p0) {
        return p0.t;
    }

    static PopupMenu safedk_i_h_40a65c004a90c86507aa5daada4a32b2(i p0) {
        return p0.r;
    }

    static com.facebook.ads.internal.view.a.InterfaceC0055a safedk_i_i_8ac9b19db6b1e9b0facdf5caa1b03d75(i p0) {
        return p0.k;
    }

    public void a(com.facebook.ads.internal.adapters.b.h hVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/h;Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/h;Z)V");
            safedk_i_a_b7e413de581363c8ce99eb2dced34125(hVar, z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/h;Z)V");
        }
    }

    public void a(com.facebook.ads.internal.adapters.b.m mVar, String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/m;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/m;Ljava/lang/String;)V");
            safedk_i_a_c2dec2434d2779e87004b474f42ab922(mVar, str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/m;Ljava/lang/String;)V");
        }
    }

    public void a(com.facebook.ads.internal.adapters.b.m mVar, String str, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/m;Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/m;Ljava/lang/String;I)V");
            safedk_i_a_c5122defdab0411abfa0d71bd509ff7a(mVar, str, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/adapters/b/m;Ljava/lang/String;I)V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_i_a_3d69b243cbadf11cad3e6f7037dfea78(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a(Z)V");
            safedk_i_a_ff647515938fc21e487d88c0c0a89c82(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a(Z)V");
        }
    }

    public boolean a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->a()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->a()Z");
        boolean zSafedk_i_a_5f675dfff2ec1212c99a71e272056091 = safedk_i_a_5f675dfff2ec1212c99a71e272056091();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->a()Z");
        return zSafedk_i_a_5f675dfff2ec1212c99a71e272056091;
    }

    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->b()V");
            safedk_i_b_ce1747e2e168bd62f272cd623f4acdd3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->b()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->b(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_i_b_da23f133a9ef97adb737575dc2d0e05a(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->b(Z)V");
            safedk_i_b_06c39b9be05391f6d2f4027e6f475163(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->b(Z)V");
        }
    }

    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->c()V");
            safedk_i_c_96afb836f24d8eef99b34b3562c2e1c3();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->c()V");
        }
    }

    public void d() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->d()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->d()V");
            safedk_i_d_6cd299b77bed276bf7bf032203ae13f1();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->d()V");
        }
    }

    public void e() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->e()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->e()V");
            safedk_i_e_2650dcfd192a300700e4a7efe9b37c4c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->e()V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_i_a_3d69b243cbadf11cad3e6f7037dfea78(com.facebook.ads.internal.view.i.a p0) {
        this.u = p0;
        this.u.getEventBus().a(this.b, this.c);
    }

    public boolean safedk_i_a_5f675dfff2ec1212c99a71e272056091() {
        return this.x;
    }

    public void safedk_i_a_b7e413de581363c8ce99eb2dced34125(com.facebook.ads.internal.adapters.b.h p0, boolean p1) {
        int iA = p0.a(p1);
        this.p.a(p0.g(p1), iA);
        this.l.setColorFilter(iA);
        if (this.s != null) {
            this.s.setColorFilter(iA);
        }
        this.n.setColorFilter(iA);
        this.o.a(ColorUtils.setAlphaComponent(iA, 77), iA);
        if (!p1) {
            com.facebook.ads.internal.w.b.x.a((View) this, 0);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1778384896, 0});
        gradientDrawable.setCornerRadius(0.0f);
        com.facebook.ads.internal.w.b.x.a(this, gradientDrawable);
    }

    public void safedk_i_a_c2dec2434d2779e87004b474f42ab922(final com.facebook.ads.internal.adapters.b.m p0, final String p1) {
        this.s = new ImageView(getContext());
        this.s.setPadding(g, g, g, g);
        this.s.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.s.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.i));
        this.s.setColorFilter(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e, e);
        ImageView imageView = this.s;
        int childCount = getChildCount() - 1;
        if (imageView != null) {
            addView(imageView, childCount, layoutParams);
        }
        this.s.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                i.i(i.this).a(p1, true, null);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String strM = !TextUtils.isEmpty(com.facebook.ads.internal.f.a.m(i.this.getContext())) ? com.facebook.ads.internal.f.a.m(i.this.getContext()) : p0.c();
                if (TextUtils.isEmpty(strM)) {
                    return;
                }
                com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), i.this.getContext(), Uri.parse(strM), p1);
            }
        });
    }

    public void safedk_i_a_c5122defdab0411abfa0d71bd509ff7a(final com.facebook.ads.internal.adapters.b.m p0, final String p1, int p2) {
        this.v = p2;
        this.p.setPageDetails(p0);
        this.r.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.facebook.ads.internal.view.i.8
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                i.a(i.this, false);
                if (TextUtils.isEmpty(p0.c())) {
                    return true;
                }
                com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), i.this.getContext(), Uri.parse(p0.c()), p1);
                return true;
            }
        });
        if (Build.VERSION.SDK_INT >= 14) {
            this.r.setOnDismissListener(this.y);
        }
        a(p2 <= 0);
    }

    public void safedk_i_a_ff647515938fc21e487d88c0c0a89c82(boolean p0) {
        this.x = p0;
        this.m.setVisibility(0);
        this.o.setVisibility(p0 ? 8 : 0);
        this.n.setVisibility(p0 ? 0 : 8);
        ((LinearLayout.LayoutParams) this.q.getLayoutParams()).leftMargin = 0;
    }

    public void safedk_i_b_06c39b9be05391f6d2f4027e6f475163(boolean p0) {
        this.l.setVisibility(p0 ? 0 : 8);
    }

    public void safedk_i_b_ce1747e2e168bd62f272cd623f4acdd3() {
        this.x = false;
        this.m.setVisibility(8);
        this.o.setVisibility(8);
        this.n.setVisibility(8);
        ((LinearLayout.LayoutParams) this.q.getLayoutParams()).leftMargin = g;
    }

    public void safedk_i_b_da23f133a9ef97adb737575dc2d0e05a(com.facebook.ads.internal.view.i.a p0) {
        if (this.u != null) {
            this.u.getEventBus().b(this.b, this.c);
            this.u = null;
        }
    }

    public void safedk_i_c_96afb836f24d8eef99b34b3562c2e1c3() {
        com.facebook.ads.internal.w.b.x.b(this.p);
    }

    public void safedk_i_d_6cd299b77bed276bf7bf032203ae13f1() {
        if (Build.VERSION.SDK_INT >= 14) {
            this.r.setOnDismissListener(null);
        }
        this.r.dismiss();
        if (Build.VERSION.SDK_INT >= 14) {
            this.r.setOnDismissListener(this.y);
        }
    }

    public void safedk_i_e_2650dcfd192a300700e4a7efe9b37c4c() {
        if (!this.w || Build.VERSION.SDK_INT < 14) {
            return;
        }
        this.r.show();
    }

    public void safedk_i_setCloseButtonStyle_9f568b10955edebe691afbc560e498ed(a p0) {
        com.facebook.ads.internal.w.c.b bVar;
        if (this.n == null) {
            return;
        }
        switch (AnonymousClass9.a[p0.ordinal()]) {
            case 1:
                bVar = com.facebook.ads.internal.w.c.b.o;
                break;
            case 2:
                bVar = com.facebook.ads.internal.w.c.b.u;
                break;
            default:
                bVar = com.facebook.ads.internal.w.c.b.q;
                break;
        }
        this.n.setImageBitmap(com.facebook.ads.internal.w.c.c.a(bVar));
    }

    public void safedk_i_setPageDetailsVisibility_1e8075828c134beafd39453884b5b719(int p0) {
        this.q.setVisibility(p0);
    }

    public void safedk_i_setProgress_2e4275129f94640090130fbf887312bf(float p0) {
        this.o.setProgressWithAnimation(p0);
    }

    public void safedk_i_setShowPageDetails_d98ed3d1bae3261467f1a126f837de87(boolean p0) {
        this.q.removeAllViews();
        if (p0) {
            RelativeLayout relativeLayout = this.q;
            com.facebook.ads.internal.view.e.c cVar = this.p;
            if (cVar != null) {
                relativeLayout.addView(cVar);
            }
        }
    }

    public void safedk_i_setToolbarListener_1a4bb16c1e81dfc83cdac4e825910c66(b p0) {
        this.t = p0;
    }

    public void setCloseButtonStyle(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->setCloseButtonStyle(Lcom/facebook/ads/internal/view/i$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->setCloseButtonStyle(Lcom/facebook/ads/internal/view/i$a;)V");
            safedk_i_setCloseButtonStyle_9f568b10955edebe691afbc560e498ed(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->setCloseButtonStyle(Lcom/facebook/ads/internal/view/i$a;)V");
        }
    }

    public void setPageDetailsVisibility(int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->setPageDetailsVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->setPageDetailsVisibility(I)V");
            safedk_i_setPageDetailsVisibility_1e8075828c134beafd39453884b5b719(i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->setPageDetailsVisibility(I)V");
        }
    }

    public void setProgress(float f2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->setProgress(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->setProgress(F)V");
            safedk_i_setProgress_2e4275129f94640090130fbf887312bf(f2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->setProgress(F)V");
        }
    }

    public void setShowPageDetails(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->setShowPageDetails(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->setShowPageDetails(Z)V");
            safedk_i_setShowPageDetails_d98ed3d1bae3261467f1a126f837de87(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->setShowPageDetails(Z)V");
        }
    }

    public void setToolbarListener(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i;->setToolbarListener(Lcom/facebook/ads/internal/view/i$b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i;->setToolbarListener(Lcom/facebook/ads/internal/view/i$b;)V");
            safedk_i_setToolbarListener_1a4bb16c1e81dfc83cdac4e825910c66(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i;->setToolbarListener(Lcom/facebook/ads/internal/view/i$b;)V");
        }
    }
}
