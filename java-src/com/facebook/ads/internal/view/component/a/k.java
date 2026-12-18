package com.facebook.ads.internal.view.component.a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class k extends RelativeLayout {
    private final View a;
    private final com.facebook.ads.internal.view.component.g b;

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context context, View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/k;-><init>(Landroid/content/Context;Landroid/view/View;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, view, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/k;-><init>(Landroid/content/Context;Landroid/view/View;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private k(Context p1, View p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/k;-><init>(Landroid/content/Context;Landroid/view/View;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/k;-><init>(Landroid/content/Context;Landroid/view/View;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        this.b = new com.facebook.ads.internal.view.component.g(p1);
        x.a((View) this.b);
    }

    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/k;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/k;->a(I)V");
            safedk_k_a_cb70cf750bb602cfd1589e7ed2eeadb8(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/k;->a(I)V");
        }
    }

    public void a(@Nullable View view, @Nullable View view2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/k;->a(Landroid/view/View;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/k;->a(Landroid/view/View;Landroid/view/View;)V");
            safedk_k_a_7321d39c95d64a086b7198678054b65a(view, view2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/k;->a(Landroid/view/View;Landroid/view/View;)V");
        }
    }

    public void a(@Nullable View view, @Nullable View view2, int i, @Nullable com.facebook.ads.internal.view.component.j jVar, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/k;->a(Landroid/view/View;Landroid/view/View;ILcom/facebook/ads/internal/view/component/j;Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/k;->a(Landroid/view/View;Landroid/view/View;ILcom/facebook/ads/internal/view/component/j;Z)V");
            safedk_k_a_11b4b980cbd64f95169569f5958ae24e(view, view2, i, jVar, z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/k;->a(Landroid/view/View;Landroid/view/View;ILcom/facebook/ads/internal/view/component/j;Z)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void safedk_k_a_11b4b980cbd64f95169569f5958ae24e(View p0, View p1, int p2, com.facebook.ads.internal.view.component.j p3, boolean p4) {
        com.facebook.ads.internal.view.component.g gVar = this.b;
        View view = this.a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (view != null) {
            gVar.addView(view, layoutParams);
        }
        if (p1 != null) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(c.b, c.b);
            layoutParams2.addRule(p2, this.a.getId());
            layoutParams2.addRule(7, this.a.getId());
            layoutParams2.setMargins(c.a, c.a, c.a, c.a);
            com.facebook.ads.internal.view.component.g gVar2 = this.b;
            if (p1 != null) {
                gVar2.addView(p1, layoutParams2);
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(8, this.a.getId());
        if (p3 != null) {
            if (p4) {
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                p3.setAlignment(3);
                layoutParams4.setMargins(c.a / 2, c.a / 2, c.a / 2, c.a / 2);
                if (p3 != null) {
                    linearLayout.addView(p3, layoutParams4);
                }
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-1778384896, 0});
                gradientDrawable.setCornerRadius(0.0f);
                gradientDrawable.setGradientType(0);
                x.a(linearLayout, gradientDrawable);
            } else {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams5.addRule(3, this.b.getId());
                layoutParams5.setMargins(0, c.a, 0, 0);
                p3.setAlignment(17);
                if (p3 != null) {
                    addView(p3, layoutParams5);
                }
            }
        }
        if (p0 != null) {
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
            if (p0 != null) {
                linearLayout.addView(p0, layoutParams6);
            }
        }
        com.facebook.ads.internal.view.component.g gVar3 = this.b;
        if (linearLayout != null) {
            gVar3.addView(linearLayout, layoutParams3);
        }
        View view2 = this.b;
        ViewGroup.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        if (view2 != null) {
            addView(view2, layoutParams7);
        }
    }

    public void safedk_k_a_7321d39c95d64a086b7198678054b65a(View p0, View p1) {
        a(p0, p1, 8, null, false);
    }

    public void safedk_k_a_cb70cf750bb602cfd1589e7ed2eeadb8(int p0) {
        this.a.setLayoutParams(new RelativeLayout.LayoutParams(-1, p0));
    }
}
