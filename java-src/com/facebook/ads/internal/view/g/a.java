package com.facebook.ads.internal.view.g;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.view.GravityCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.b.h;
import com.facebook.ads.internal.adapters.b.q;
import com.facebook.ads.internal.view.component.j;
import com.facebook.ads.internal.view.i.b.aa;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a extends LinearLayout {
    private static final int a = 0;
    private static final int b = 0;
    private final j c;
    private final ImageView d;
    private final RelativeLayout e;
    private final com.facebook.ads.internal.view.component.a f;
    private final int g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/a;-><clinit>()V");
            safedk_a_clinit_13ddc01bd6fd65d1564c3873f30ac898();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, int i, h hVar, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, boolean z, boolean z2, com.facebook.ads.internal.x.a aVar, w wVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/a;-><init>(Landroid/content/Context;ILcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;ZZLcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, hVar, cVar, interfaceC0055a, z, z2, aVar, wVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/a;-><init>(Landroid/content/Context;ILcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;ZZLcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, int p2, h p3, com.facebook.ads.internal.s.c p4, com.facebook.ads.internal.view.a.InterfaceC0055a p5, boolean p6, boolean p7, com.facebook.ads.internal.x.a p8, w p9, StartTimeStats p10) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/a;-><init>(Landroid/content/Context;ILcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;ZZLcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/g/a;-><init>(Landroid/content/Context;ILcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;ZZLcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V")) {
            return;
        }
        super(p1);
        this.g = p2;
        this.d = new com.facebook.ads.internal.view.component.f(p1);
        x.a(this.d, 0);
        x.a(this.d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(p2, p2);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.setMargins(0, 0, a, 0);
        if (p7) {
            this.d.setVisibility(8);
        }
        this.c = new j(p1, p3, true, p6, true);
        this.c.setAlignment(GravityCompat.START);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, this.d.getId());
        layoutParams2.addRule(15);
        this.f = new com.facebook.ads.internal.view.component.a(p1, true, false, aa.e.a(), p3, p4, p5, p8, p9);
        this.f.setVisibility(8);
        this.e = new RelativeLayout(p1);
        x.a((View) this.e);
        RelativeLayout relativeLayout = this.e;
        ImageView imageView = this.d;
        if (imageView != null) {
            relativeLayout.addView(imageView, layoutParams);
        }
        RelativeLayout relativeLayout2 = this.e;
        j jVar = this.c;
        if (jVar != null) {
            relativeLayout2.addView(jVar, layoutParams2);
        }
        RelativeLayout relativeLayout3 = this.e;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        if (relativeLayout3 != null) {
            addView(relativeLayout3, layoutParams3);
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -15658735});
        gradientDrawable.setCornerRadius(0.0f);
        x.a(this, gradientDrawable);
    }

    static void safedk_a_clinit_13ddc01bd6fd65d1564c3873f30ac898() {
        a = (int) (12.0f * x.b);
        b = (int) (16.0f * x.b);
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/a;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/a;->a()V");
            safedk_a_a_9d9427dd3056ef4c8492c4593734c65f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/a;->a()V");
        }
    }

    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/a;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/a;->a(I)V");
            safedk_a_a_c2ac9993e50d013c3010cadccc772ec7(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/a;->a(I)V");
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

    public void safedk_a_a_9d9427dd3056ef4c8492c4593734c65f() {
        this.f.setVisibility(0);
    }

    public void safedk_a_a_c2ac9993e50d013c3010cadccc772ec7(int p0) {
        x.b(this.f);
        boolean z = p0 == 1;
        setOrientation(z ? 1 : 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(z ? -1 : 0, -2);
        layoutParams.weight = 1.0f;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(z ? -1 : -2, -2);
        layoutParams2.setMargins(z ? 0 : b, z ? b : 0, 0, 0);
        layoutParams2.gravity = 80;
        this.e.setLayoutParams(layoutParams);
        View view = this.f;
        if (view != null) {
            addView(view, layoutParams2);
        }
    }

    public void safedk_a_setInfo_5a8eab701813dae78e7107768a9d4c6c(q p0) {
        this.c.a(p0.g().a(), p0.g().b(), null, false, false);
        this.f.a(p0.h(), p0.a(), new HashMap());
        new com.facebook.ads.internal.view.c.d(this.d).a(this.g, this.g).a(p0.f().b());
    }

    public void setInfo(q qVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/a;->setInfo(Lcom/facebook/ads/internal/adapters/b/q;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/a;->setInfo(Lcom/facebook/ads/internal/adapters/b/q;)V");
            safedk_a_setInfo_5a8eab701813dae78e7107768a9d4c6c(qVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/a;->setInfo(Lcom/facebook/ads/internal/adapters/b/q;)V");
        }
    }
}
