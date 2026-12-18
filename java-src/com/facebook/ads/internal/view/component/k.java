package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class k extends LinearLayout {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private TextView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private ImageView j;
    private ImageView k;
    private TextView l;
    private TextView m;
    private TextView n;
    private LinearLayout o;
    private final LinearLayout p;
    private final String q;
    private final com.facebook.ads.internal.adapters.b.e.a r;
    private final com.facebook.ads.internal.view.a.InterfaceC0055a s;

    @Nullable
    private com.facebook.ads.internal.view.a.b t;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;-><clinit>()V");
            safedk_k_clinit_788ed8cbbe6f99dbc7eb6e459a03ae18();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context context, String str, com.facebook.ads.internal.adapters.b.e.a aVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/e$a;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, aVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/e$a;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private k(Context p1, String p2, com.facebook.ads.internal.adapters.b.e.a p3, com.facebook.ads.internal.view.a.InterfaceC0055a p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/e$a;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/k;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/e$a;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1);
        setOrientation(1);
        this.q = p2;
        this.r = p3;
        this.s = p4;
        this.f = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = b;
        this.f.setLayoutParams(layoutParams);
        View view = this.f;
        if (view != null) {
            addView(view);
        }
        this.p = new LinearLayout(p1);
        this.p.setOrientation(0);
        this.p.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = b / 2;
        View view2 = this.p;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        LinearLayout linearLayout = this.p;
        this.h = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = b / 2;
        this.h.setLayoutParams(layoutParams3);
        this.j = new ImageView(getContext());
        this.j.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.j.setColorFilter(-1);
        this.j.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.r));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(a, a);
        ImageView imageView = this.j;
        if (imageView != null) {
            linearLayout.addView(imageView, layoutParams4);
        }
        TextView textView = this.h;
        if (textView != null) {
            linearLayout.addView(textView);
        }
        this.l = a();
        LinearLayout linearLayout2 = this.p;
        TextView textView2 = this.l;
        if (textView2 != null) {
            linearLayout2.addView(textView2);
        }
        LinearLayout linearLayout3 = this.p;
        this.i = new TextView(getContext());
        this.i.setEllipsize(TextUtils.TruncateAt.END);
        this.i.setMaxLines(1);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = b / 2;
        this.i.setLayoutParams(layoutParams5);
        this.k = new ImageView(getContext());
        this.k.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.k.setColorFilter(-1);
        this.k.setImageBitmap(com.facebook.ads.internal.w.c.c.a(this.r.equals(com.facebook.ads.internal.adapters.b.e.a.a) ? com.facebook.ads.internal.w.c.b.t : com.facebook.ads.internal.w.c.b.s));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(a, a);
        ImageView imageView2 = this.k;
        if (imageView2 != null) {
            linearLayout3.addView(imageView2, layoutParams6);
        }
        TextView textView3 = this.i;
        if (textView3 != null) {
            linearLayout3.addView(textView3);
        }
        this.n = a();
        LinearLayout linearLayout4 = this.p;
        TextView textView4 = this.n;
        if (textView4 != null) {
            linearLayout4.addView(textView4);
        }
        LinearLayout linearLayout5 = this.p;
        this.g = new TextView(getContext());
        this.g.setEllipsize(TextUtils.TruncateAt.END);
        this.g.setMaxLines(1);
        this.g.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TextView textView5 = this.g;
        if (textView5 != null) {
            linearLayout5.addView(textView5);
        }
        this.m = a();
        LinearLayout linearLayout6 = this.p;
        TextView textView6 = this.m;
        if (textView6 != null) {
            linearLayout6.addView(textView6);
        }
        LinearLayout linearLayout7 = this.p;
        this.o = new LinearLayout(getContext());
        this.o.setOrientation(0);
        this.o.setGravity(16);
        LinearLayout linearLayout8 = this.o;
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -1);
        if (linearLayout8 != null) {
            linearLayout7.addView(linearLayout8, layoutParams7);
        }
        ImageView imageView3 = new ImageView(getContext());
        imageView3.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.i));
        imageView3.setColorFilter(-1);
        LinearLayout linearLayout9 = this.o;
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(a, a);
        if (imageView3 != null) {
            linearLayout9.addView(imageView3, layoutParams8);
        }
        ImageView imageView4 = new ImageView(getContext());
        imageView4.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.f));
        imageView4.setColorFilter(-1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(a, a);
        layoutParams9.leftMargin = c;
        LinearLayout linearLayout10 = this.o;
        if (imageView4 != null) {
            linearLayout10.addView(imageView4, layoutParams9);
        }
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.component.k.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                k.c(k.this).a(k.a(k.this), false, k.b(k.this));
            }
        });
        x.a(this, this.o, d, e);
    }

    private TextView a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->a()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->a()Landroid/widget/TextView;");
        TextView textViewSafedk_k_a_3c4856e498fdaf46a4b0a68a0bf30a63 = safedk_k_a_3c4856e498fdaf46a4b0a68a0bf30a63();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->a()Landroid/widget/TextView;");
        return textViewSafedk_k_a_3c4856e498fdaf46a4b0a68a0bf30a63;
    }

    static /* synthetic */ String a(k kVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->a(Lcom/facebook/ads/internal/view/component/k;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->a(Lcom/facebook/ads/internal/view/component/k;)Ljava/lang/String;");
        String strSafedk_k_a_6bd47bd49125c34cd5eb23de1f49b145 = safedk_k_a_6bd47bd49125c34cd5eb23de1f49b145(kVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->a(Lcom/facebook/ads/internal/view/component/k;)Ljava/lang/String;");
        return strSafedk_k_a_6bd47bd49125c34cd5eb23de1f49b145;
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.b b(k kVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->b(Lcom/facebook/ads/internal/view/component/k;)Lcom/facebook/ads/internal/view/a/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->b(Lcom/facebook/ads/internal/view/component/k;)Lcom/facebook/ads/internal/view/a/b;");
        com.facebook.ads.internal.view.a.b bVarSafedk_k_b_d84787ebddd0b4e9e6380ed5fc6ba2e8 = safedk_k_b_d84787ebddd0b4e9e6380ed5fc6ba2e8(kVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->b(Lcom/facebook/ads/internal/view/component/k;)Lcom/facebook/ads/internal/view/a/b;");
        return bVarSafedk_k_b_d84787ebddd0b4e9e6380ed5fc6ba2e8;
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.InterfaceC0055a c(k kVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->c(Lcom/facebook/ads/internal/view/component/k;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->c(Lcom/facebook/ads/internal/view/component/k;)Lcom/facebook/ads/internal/view/a$a;");
        com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055aSafedk_k_c_6695c84f59b69ca96f270571e1bb055c = safedk_k_c_6695c84f59b69ca96f270571e1bb055c(kVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->c(Lcom/facebook/ads/internal/view/component/k;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_k_c_6695c84f59b69ca96f270571e1bb055c;
    }

    private TextView safedk_k_a_3c4856e498fdaf46a4b0a68a0bf30a63() {
        TextView textView = new TextView(getContext());
        textView.setText("·");
        textView.setTextColor(-1);
        x.a(textView, false, 14);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.leftMargin = b;
        layoutParams.rightMargin = b;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    static String safedk_k_a_6bd47bd49125c34cd5eb23de1f49b145(k p0) {
        return p0.q;
    }

    static com.facebook.ads.internal.view.a.b safedk_k_b_d84787ebddd0b4e9e6380ed5fc6ba2e8(k p0) {
        return p0.t;
    }

    static com.facebook.ads.internal.view.a.InterfaceC0055a safedk_k_c_6695c84f59b69ca96f270571e1bb055c(k p0) {
        return p0.s;
    }

    static void safedk_k_clinit_788ed8cbbe6f99dbc7eb6e459a03ae18() {
        a = (int) (14.0f * x.b);
        b = (int) (x.b * 8.0f);
        c = (int) (10.0f * x.b);
        d = (int) (x.b * 8.0f);
        e = (int) (17.0f * x.b);
    }

    public void a(String str, boolean z, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->a(Ljava/lang/String;ZII)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->a(Ljava/lang/String;ZII)V");
            safedk_k_a_9673053a2556a6df4d3ecb998b55b6b4(str, z, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->a(Ljava/lang/String;ZII)V");
        }
    }

    public void a(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->a(Z)V");
            safedk_k_a_8fb22f4d625ee8353479d4f85ff5eb17(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->a(Z)V");
        }
    }

    public void b(String str, boolean z, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->b(Ljava/lang/String;ZII)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->b(Ljava/lang/String;ZII)V");
            safedk_k_b_ea0720115862bb52c12964e3e1013483(str, z, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->b(Ljava/lang/String;ZII)V");
        }
    }

    public void c(String str, boolean z, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->c(Ljava/lang/String;ZII)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->c(Ljava/lang/String;ZII)V");
            safedk_k_c_bacb11977a6f884394c584b01dc508c5(str, z, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->c(Ljava/lang/String;ZII)V");
        }
    }

    public void d(String str, boolean z, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->d(Ljava/lang/String;ZII)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->d(Ljava/lang/String;ZII)V");
            safedk_k_d_92648557402407b32ddc28bf9031e852(str, z, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->d(Ljava/lang/String;ZII)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->onLayout(ZIIII)V");
        safedk_k_onLayout_fd57f300d5ebb16fff78851edd0da827(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->onLayout(ZIIII)V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_k_a_8fb22f4d625ee8353479d4f85ff5eb17(boolean p0) {
        if (!p0) {
            if (!TextUtils.isEmpty(this.i.getText())) {
                this.k.setVisibility(0);
                this.i.setVisibility(0);
                this.n.setVisibility(0);
            }
            this.j.setVisibility(8);
            this.h.setVisibility(8);
            this.l.setVisibility(8);
            this.g.setVisibility(8);
            this.m.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(this.h.getText())) {
            this.j.setVisibility(0);
            this.h.setVisibility(0);
            this.l.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.g.getText())) {
            this.g.setVisibility(0);
            this.m.setVisibility(0);
        }
        this.k.setVisibility(8);
        this.i.setVisibility(8);
        this.n.setVisibility(8);
    }

    public void safedk_k_a_9673053a2556a6df4d3ecb998b55b6b4(String p0, boolean p1, int p2, int p3) {
        this.f.setText(p0);
        this.f.setTextColor(p3);
        x.a(this.f, p1, p2);
        this.f.setMaxLines(2);
        this.f.setEllipsize(TextUtils.TruncateAt.END);
    }

    public void safedk_k_b_ea0720115862bb52c12964e3e1013483(String p0, boolean p1, int p2, int p3) {
        this.h.setText(p0);
        this.h.setTextColor(p3);
        x.a(this.h, p1, p2);
        this.j.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
        this.h.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
        this.l.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
    }

    public void safedk_k_c_bacb11977a6f884394c584b01dc508c5(String p0, boolean p1, int p2, int p3) {
        this.i.setText(p0);
        this.i.setTextColor(p3);
        x.a(this.i, p1, p2);
        this.k.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
        this.i.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
        this.n.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
    }

    public void safedk_k_d_92648557402407b32ddc28bf9031e852(String p0, boolean p1, int p2, int p3) {
        this.g.setText(p0);
        this.g.setTextColor(p3);
        x.a(this.g, p1, p2);
        this.g.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
        this.m.setVisibility(TextUtils.isEmpty(p0) ? 8 : 0);
    }

    protected void safedk_k_onLayout_fd57f300d5ebb16fff78851edd0da827(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        if (p0) {
            int size = View.MeasureSpec.getSize(0);
            this.p.measure(size, size);
            int measuredWidth = this.p.getMeasuredWidth();
            int i = measuredWidth - p3;
            if (i > 0) {
                this.i.setMaxWidth(this.i.getWidth() - i);
                this.g.setMaxWidth(this.g.getWidth() - i);
            } else {
                this.i.setMaxWidth(measuredWidth);
                this.g.setMaxWidth(measuredWidth);
            }
        }
    }

    public void safedk_k_setAdReportingFlowListener_4bed6ae3b5615a4ee45a9d76af8abb76(com.facebook.ads.internal.view.a.b p0) {
        this.t = p0;
    }

    public void setAdReportingFlowListener(com.facebook.ads.internal.view.a.b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/k;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/k;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
            safedk_k_setAdReportingFlowListener_4bed6ae3b5615a4ee45a9d76af8abb76(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/k;->setAdReportingFlowListener(Lcom/facebook/ads/internal/view/a/b;)V");
        }
    }
}
