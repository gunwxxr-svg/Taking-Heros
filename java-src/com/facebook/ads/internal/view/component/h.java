package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class h extends LinearLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, com.facebook.ads.internal.t.e eVar, com.facebook.ads.internal.t.j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, eVar, jVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private h(Context p1, com.facebook.ads.internal.t.e p2, com.facebook.ads.internal.t.j p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/h;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;)V")) {
            return;
        }
        super(p1);
        float f = x.b;
        LinearLayout linearLayout = new LinearLayout(p1);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVerticalGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(Math.round(15.0f * f), Math.round(15.0f * f), Math.round(15.0f * f), Math.round(f * 15.0f));
        linearLayout.setLayoutParams(layoutParams);
        if (linearLayout != null) {
            addView(linearLayout);
        }
        String strA = p2.a("headline");
        TextView textView = new TextView(getContext());
        textView.setText(TextUtils.isEmpty(strA) ? p2.a("headline") : strA);
        p3.a(textView);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (textView != null) {
            linearLayout.addView(textView);
        }
        TextView textView2 = new TextView(getContext());
        textView2.setText(p2.l());
        p3.b(textView2);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(2);
        if (textView2 != null) {
            linearLayout.addView(textView2);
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
}
