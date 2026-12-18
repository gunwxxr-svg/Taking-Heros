package com.facebook.ads.internal.view.e;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.adapters.b.m;
import com.facebook.ads.internal.view.c.d;
import com.facebook.ads.internal.view.component.f;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class c extends LinearLayout {
    public static final int a = 0;
    private static final int b = 0;
    private f c;
    private TextView d;
    private TextView e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/c;-><clinit>()V");
            safedk_c_clinit_4ac32f99b373c2976e0d9902ac5d894c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/c;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/c;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/c;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/c;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/e/c;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            a(p1);
        }
    }

    static void safedk_c_clinit_4ac32f99b373c2976e0d9902ac5d894c() {
        a = (int) (x.b * 32.0f);
        b = (int) (x.b * 8.0f);
    }

    public void a(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/c;->a(II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/c;->a(II)V");
            safedk_c_a_142b36961d982732af0953f7b9edd3b7(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/c;->a(II)V");
        }
    }

    public void a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/c;->a(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/c;->a(Landroid/content/Context;)V");
            safedk_c_a_9b24b406d1c49f8f233988d7347df1dd(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/c;->a(Landroid/content/Context;)V");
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

    public void safedk_c_a_142b36961d982732af0953f7b9edd3b7(int p0, int p1) {
        this.d.setTextColor(p0);
        this.e.setTextColor(p1);
    }

    public void safedk_c_a_9b24b406d1c49f8f233988d7347df1dd(Context p0) {
        setGravity(16);
        this.c = new f(p0);
        this.c.setFullCircleCorners(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a, a);
        layoutParams.setMargins(0, 0, b, 0);
        View view = this.c;
        if (view != null) {
            addView(view, layoutParams);
        }
        LinearLayout linearLayout = new LinearLayout(p0);
        linearLayout.setOrientation(1);
        this.d = new TextView(p0);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        x.a(this.d, true, 16);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setSingleLine(true);
        this.e = new TextView(p0);
        x.a(this.e, false, 14);
        TextView textView = this.d;
        if (textView != null) {
            linearLayout.addView(textView);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            linearLayout.addView(textView2);
            if (linearLayout == null) {
                return;
            }
        }
        addView(linearLayout, layoutParams2);
    }

    public void safedk_c_setPageDetails_95069e7ce015d0f1ab5e1854fa35334a(m p0) {
        d dVar = new d(this.c);
        dVar.a(a, a);
        dVar.a(p0.b());
        this.d.setText(p0.a());
        this.e.setText(p0.d());
    }

    public void setPageDetails(m mVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/c;->setPageDetails(Lcom/facebook/ads/internal/adapters/b/m;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/c;->setPageDetails(Lcom/facebook/ads/internal/adapters/b/m;)V");
            safedk_c_setPageDetails_95069e7ce015d0f1ab5e1854fa35334a(mVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/c;->setPageDetails(Lcom/facebook/ads/internal/adapters/b/m;)V");
        }
    }
}
