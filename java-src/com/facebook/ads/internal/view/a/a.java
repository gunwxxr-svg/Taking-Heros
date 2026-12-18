package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class a extends RelativeLayout {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final int j = 0;

    @Nullable
    private final e k;
    private final int l;
    private final int m;
    private final boolean n;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes4.dex */
    public static class C0056a {
        private final Context a;
        private e b;
        private String c;
        private String d;
        private String e;
        private com.facebook.ads.internal.w.c.b f;
        private int g;
        private boolean h = true;
        private boolean i = true;
        private boolean j = true;
        private boolean k = true;
        private boolean l = true;

        public C0056a(Context context) {
            this.a = context;
        }

        public C0056a a(int i) {
            this.g = i;
            return this;
        }

        public C0056a a(e eVar) {
            this.b = eVar;
            return this;
        }

        public C0056a a(com.facebook.ads.internal.w.c.b bVar) {
            this.f = bVar;
            return this;
        }

        public C0056a a(String str) {
            this.c = str;
            return this;
        }

        public C0056a a(boolean z) {
            this.h = z;
            return this;
        }

        public a a() {
            return new a(this, (AnonymousClass1) null);
        }

        public C0056a b(String str) {
            this.d = str;
            return this;
        }

        public C0056a b(boolean z) {
            this.i = z;
            return this;
        }

        public C0056a c(String str) {
            this.e = str;
            return this;
        }

        public C0056a c(boolean z) {
            this.j = z;
            return this;
        }

        public C0056a d(boolean z) {
            this.k = z;
            return this;
        }

        public C0056a e(boolean z) {
            this.l = z;
            return this;
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/a;-><clinit>()V");
            safedk_a_clinit_42c913ef7fcc71dd5546eeffcb4ba7d4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private a(C0056a c0056a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(c0056a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ a(C0056a c0056a, AnonymousClass1 anonymousClass1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;Lcom/facebook/ads/internal/view/a/a$1;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(c0056a, anonymousClass1, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;Lcom/facebook/ads/internal/view/a/a$1;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private a(C0056a p1, AnonymousClass1 p2, StartTimeStats p3) {
        this(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;Lcom/facebook/ads/internal/view/a/a$1;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;Lcom/facebook/ads/internal/view/a/a$1;)V")) {
            this(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:21:0x0169  */
    /* JADX WARN: Code duplicated, block: B:23:0x0170  */
    /* JADX WARN: Code duplicated, block: B:33:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:35:0x01fa  */
    private a(C0056a p1, StartTimeStats p2) {
        super(p1.a);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/a;-><init>(Lcom/facebook/ads/internal/view/a/a$a;)V")) {
            return;
        }
        super(p1.a);
        this.k = p1.b;
        this.l = p1.i ? f : h;
        this.m = p1.i ? g : i;
        this.n = p1.k;
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        if (p1.h) {
            ImageView imageView = new ImageView(getContext());
            imageView.setPadding(d, d, d, d);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.q));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (a.a(a.this) != null) {
                        if (a.b(a.this)) {
                            a.a(a.this).b();
                        } else {
                            a.a(a.this).a(true);
                        }
                    }
                }
            });
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c, c);
            layoutParams.setMargins(e, e, e, e);
            if (imageView != null) {
                linearLayout.addView(imageView, layoutParams);
            }
        }
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setPadding(this.m, this.m, this.m, this.m);
        imageView2.setImageBitmap(com.facebook.ads.internal.w.c.c.a(p1.f));
        imageView2.setColorFilter(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.l, this.l);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(p1.g);
        x.a(imageView2, gradientDrawable);
        layoutParams2.gravity = 17;
        layoutParams2.setMargins(a, 0, a, a);
        TextView textView = new TextView(getContext());
        x.a(textView, true, 20);
        textView.setTextColor(-14934495);
        textView.setText(p1.c);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(a, 0, a, a);
        TextView textView2 = new TextView(getContext());
        x.a(textView2, false, 16);
        textView2.setTextColor(-10459280);
        textView2.setText(p1.d);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(a, 0, a, a);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        if (imageView2 != null) {
            linearLayout2.addView(imageView2, layoutParams2);
            if (textView != null) {
                linearLayout2.addView(textView, layoutParams3);
                if (textView2 != null) {
                    linearLayout2.addView(textView2, layoutParams4);
                }
            } else {
                linearLayout2.addView(textView2, layoutParams4);
            }
        } else {
            linearLayout2.addView(textView, layoutParams3);
            if (textView2 != null) {
                linearLayout2.addView(textView2, layoutParams4);
            }
        }
        if (p1.j) {
            f fVar = new f(getContext());
            fVar.a(p1.e, com.facebook.ads.internal.w.c.b.p);
            fVar.setSelected(true);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            if (fVar != null) {
                linearLayout2.addView(fVar, layoutParams5);
            }
        }
        View footerView = getFooterView();
        x.a((View) linearLayout);
        x.a((View) linearLayout2);
        x.a(footerView);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(10);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(13);
        layoutParams7.addRule(3, linearLayout.getId());
        layoutParams7.addRule(2, footerView.getId());
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams8.addRule(12);
        layoutParams8.setMargins(a, 0, a, a);
        if (linearLayout != null) {
            addView(linearLayout, layoutParams6);
            if (linearLayout2 != null) {
                addView(linearLayout2, layoutParams7);
                if (footerView != null) {
                    addView(footerView, layoutParams8);
                }
            } else {
                addView(footerView, layoutParams8);
            }
        } else {
            addView(linearLayout2, layoutParams7);
            if (footerView != null) {
                addView(footerView, layoutParams8);
            }
        }
        footerView.setVisibility(p1.l ? 0 : 8);
    }

    static /* synthetic */ e a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;->a(Lcom/facebook/ads/internal/view/a/a;)Lcom/facebook/ads/internal/view/a/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/a;->a(Lcom/facebook/ads/internal/view/a/a;)Lcom/facebook/ads/internal/view/a/e;");
        e eVarSafedk_a_a_3af35c346d647c3a50b01e76cbd0aac4 = safedk_a_a_3af35c346d647c3a50b01e76cbd0aac4(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/a;->a(Lcom/facebook/ads/internal/view/a/a;)Lcom/facebook/ads/internal/view/a/e;");
        return eVarSafedk_a_a_3af35c346d647c3a50b01e76cbd0aac4;
    }

    static /* synthetic */ boolean b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;->b(Lcom/facebook/ads/internal/view/a/a;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/a;->b(Lcom/facebook/ads/internal/view/a/a;)Z");
        boolean zSafedk_a_b_ff7165cc52c6b74f66b4cb592cf57c3c = safedk_a_b_ff7165cc52c6b74f66b4cb592cf57c3c(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/a;->b(Lcom/facebook/ads/internal/view/a/a;)Z");
        return zSafedk_a_b_ff7165cc52c6b74f66b4cb592cf57c3c;
    }

    private View getFooterView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/a;->getFooterView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/a;->getFooterView()Landroid/view/View;");
        View viewSafedk_a_getFooterView_c04dce0689ae45e76c7a112d593a178c = safedk_a_getFooterView_c04dce0689ae45e76c7a112d593a178c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/a;->getFooterView()Landroid/view/View;");
        return viewSafedk_a_getFooterView_c04dce0689ae45e76c7a112d593a178c;
    }

    static e safedk_a_a_3af35c346d647c3a50b01e76cbd0aac4(a p0) {
        return p0.k;
    }

    static boolean safedk_a_b_ff7165cc52c6b74f66b4cb592cf57c3c(a p0) {
        return p0.n;
    }

    static void safedk_a_clinit_42c913ef7fcc71dd5546eeffcb4ba7d4() {
        a = (int) (x.b * 16.0f);
        b = (int) (8.0f * x.b);
        c = (int) (44.0f * x.b);
        d = (int) (10.0f * x.b);
        e = a - d;
        f = (int) (75.0f * x.b);
        g = (int) (25.0f * x.b);
        h = (int) (45.0f * x.b);
        i = (int) (15.0f * x.b);
        j = (int) (x.b * 16.0f);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0077  */
    private View safedk_a_getFooterView_c04dce0689ae45e76c7a112d593a178c() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.n));
        imageView.setColorFilter(-13272859);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(j, j);
        layoutParams.gravity = 17;
        TextView textView = new TextView(getContext());
        x.a(textView, false, 16);
        textView.setTextColor(-13272859);
        textView.setPadding(b, b, b, b);
        textView.setText(com.facebook.ads.internal.f.a.h(getContext()));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.a(a.this) != null) {
                    a.a(a.this).c();
                }
            }
        });
        if (imageView != null) {
            linearLayout.addView(imageView, layoutParams);
            if (textView != null) {
                linearLayout.addView(textView, layoutParams2);
            }
        } else {
            linearLayout.addView(textView, layoutParams2);
        }
        return linearLayout;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
