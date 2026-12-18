package com.facebook.ads.internal.view.component.a;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class m extends FrameLayout {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private final com.facebook.ads.internal.view.component.a d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/m;-><clinit>()V");
            safedk_m_clinit_6180194884ef898db1650a6e6548a275();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/m;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(e eVar, String str, com.facebook.ads.internal.adapters.b.h hVar, com.facebook.ads.internal.view.component.a.InterfaceC0060a interfaceC0060a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/m;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(eVar, str, hVar, interfaceC0060a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/m;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(e p1, String p2, com.facebook.ads.internal.adapters.b.h p3, com.facebook.ads.internal.view.component.a.InterfaceC0060a p4, StartTimeStats p5) {
        super(p1.a());
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/m;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a/m;-><init>(Lcom/facebook/ads/internal/view/component/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/view/component/a$a;)V")) {
            return;
        }
        super(p1.a());
        LinearLayout linearLayout = new LinearLayout(p1.a());
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (linearLayout != null) {
            addView(linearLayout, layoutParams);
        }
        linearLayout.setOrientation(1);
        linearLayout.setClickable(false);
        ImageView imageView = new ImageView(p1.a());
        imageView.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.m));
        imageView.setRotation(90.0f);
        imageView.setClickable(false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        imageView.setBackgroundDrawable(gradientDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a, a);
        layoutParams2.bottomMargin = b;
        imageView.setPadding(c, c, c, c);
        layoutParams2.gravity = 1;
        if (imageView != null) {
            linearLayout.addView(imageView, layoutParams2);
        }
        TextView textView = new TextView(p1.a());
        textView.setTextSize(14.0f);
        textView.setText(p2);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextColor(p3.a(true));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        layoutParams3.bottomMargin = b;
        if (textView != null) {
            linearLayout.addView(textView, layoutParams3);
        }
        textView.setClickable(false);
        this.d = new com.facebook.ads.internal.view.component.a(p1.a(), true, false, "com.facebook.ads.interstitial.clicked", null, p1.b(), p1.c(), p1.e(), p1.f());
        this.d.a(p1.g().d().get(0).b(), p1.g().c(), new HashMap(), p4);
        ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        View view = this.d;
        if (view != null) {
            addView(view, layoutParams4);
        }
    }

    static void safedk_m_clinit_6180194884ef898db1650a6e6548a275() {
        a = (int) (x.b * 21.0f);
        b = (int) (x.b * 8.0f);
        c = (int) (x.b * 3.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/m;->performClick()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.performClick();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/m;->performClick()Z");
        boolean zSafedk_m_performClick_704150234b41594356ab1d384e3a0d91 = safedk_m_performClick_704150234b41594356ab1d384e3a0d91();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/m;->performClick()Z");
        return zSafedk_m_performClick_704150234b41594356ab1d384e3a0d91;
    }

    public boolean safedk_m_performClick_704150234b41594356ab1d384e3a0d91() {
        return this.d.performClick();
    }
}
