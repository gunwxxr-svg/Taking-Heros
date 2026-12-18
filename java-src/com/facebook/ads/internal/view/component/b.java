package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.internal.view.v;
import com.facebook.ads.internal.view.w;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class b extends LinearLayout {
    private v a;
    private int b;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, com.facebook.ads.internal.t.e eVar, com.facebook.ads.internal.t.j jVar, AdOptionsView adOptionsView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/AdOptionsView;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, eVar, jVar, adOptionsView, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/AdOptionsView;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, com.facebook.ads.internal.t.e p2, com.facebook.ads.internal.t.j p3, AdOptionsView p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/AdOptionsView;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/AdOptionsView;)V")) {
            return;
        }
        super(p1);
        setOrientation(1);
        setVerticalGravity(16);
        this.a = new v(getContext(), 2);
        this.a.setMinTextSize(p3.h() - 2);
        this.a.setText(p2.a("headline"));
        p3.a(this.a);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        v vVar = this.a;
        if (vVar != null) {
            linearLayout.addView(vVar, layoutParams);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (p4 != null) {
            linearLayout.addView(p4, layoutParams2);
        }
        this.b = p2.a("headline") != null ? Math.min(p2.a("headline").length(), 21) : 21;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        if (linearLayout != null) {
            addView(linearLayout, layoutParams3);
        }
        LinearLayout linearLayout2 = new LinearLayout(p1);
        w wVar = new w(p1);
        wVar.setText(p2.a("social_context"));
        p3.b(wVar);
        if (wVar != null) {
            linearLayout2.addView(wVar);
            if (linearLayout2 == null) {
                return;
            }
        }
        addView(linearLayout2);
    }

    public int getMinVisibleTitleCharacters() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/b;->getMinVisibleTitleCharacters()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/b;->getMinVisibleTitleCharacters()I");
        int iSafedk_b_getMinVisibleTitleCharacters_a8e51d15b79be293473a11f50f719d2b = safedk_b_getMinVisibleTitleCharacters_a8e51d15b79be293473a11f50f719d2b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/b;->getMinVisibleTitleCharacters()I");
        return iSafedk_b_getMinVisibleTitleCharacters_a8e51d15b79be293473a11f50f719d2b;
    }

    public TextView getTitleTextView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/b;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/b;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_b_getTitleTextView_58b1c8f9d94232a3cfbef608639bca6b = safedk_b_getTitleTextView_58b1c8f9d94232a3cfbef608639bca6b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/b;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_b_getTitleTextView_58b1c8f9d94232a3cfbef608639bca6b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public int safedk_b_getMinVisibleTitleCharacters_a8e51d15b79be293473a11f50f719d2b() {
        return this.b;
    }

    public TextView safedk_b_getTitleTextView_58b1c8f9d94232a3cfbef608639bca6b() {
        return this.a;
    }
}
