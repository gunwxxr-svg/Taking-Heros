package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.content.res.Resources;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class j extends LinearLayout {
    private static final float a = 0.0f;
    private static final int b = 0;
    private static final int c = 0;
    private final TextView d;
    private final TextView e;
    private final TextView f;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;-><clinit>()V");
            safedk_j_clinit_28b0d29e8226cf89d038741fcc6d8d01();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Context context, com.facebook.ads.internal.adapters.b.h hVar, boolean z, int i, int i2, int i3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZIII)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, hVar, z, i, i2, i3, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZIII)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private j(Context p1, com.facebook.ads.internal.adapters.b.h p2, boolean p3, int p4, int p5, int p6, StartTimeStats p7) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZIII)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZIII)V")) {
            return;
        }
        super(p1);
        setOrientation(1);
        this.d = new TextView(p1);
        x.a(this.d, true, p4);
        this.d.setTextColor(p2.c(p3));
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setLineSpacing(b, 1.0f);
        this.f = new TextView(p1);
        this.f.setTextColor(p2.a(p3));
        this.e = new TextView(p1);
        x.a(this.e, false, p5);
        this.e.setTextColor(p2.b(p3));
        this.e.setEllipsize(TextUtils.TruncateAt.END);
        this.e.setLineSpacing(b, 1.0f);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        View view = this.d;
        if (view != null) {
            addView(view, layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        View view2 = this.f;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        this.f.setVisibility(8);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, p6, 0, 0);
        View view3 = this.e;
        if (view3 != null) {
            addView(view3, layoutParams3);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Context context, com.facebook.ads.internal.adapters.b.h hVar, boolean z, boolean z2, boolean z3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZZZ)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, hVar, z, z2, z3, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZZZ)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private j(Context p1, com.facebook.ads.internal.adapters.b.h p2, boolean p3, boolean p4, boolean p5, StartTimeStats p6) {
        this(p1, p2, p3, 18, 14, c / 2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZZZ)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;ZZZ)V")) {
            this(p1, p2, p3, p4 ? 18 : 22, p4 ? 14 : 16, p5 ? c / 2 : c);
        }
    }

    static void safedk_j_clinit_28b0d29e8226cf89d038741fcc6d8d01() {
        a = Resources.getSystem().getDisplayMetrics().density;
        b = (int) (6.0f * a);
        c = (int) (8.0f * a);
    }

    public void a(String str, String str2, @Nullable String str3, boolean z, boolean z2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
            safedk_j_a_07035786be1fe62275e7a626c8557743(str, str2, str3, z, z2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V");
        }
    }

    public void a(boolean z, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->a(ZI)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->a(ZI)V");
            safedk_j_a_22178693782f70200dcd9e484ae6cd71(z, i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->a(ZI)V");
        }
    }

    public TextView getDescriptionTextView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_j_getDescriptionTextView_231748f351fb688fb217e86c36244e88 = safedk_j_getDescriptionTextView_231748f351fb688fb217e86c36244e88();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_j_getDescriptionTextView_231748f351fb688fb217e86c36244e88;
    }

    public TextView getTitleTextView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_j_getTitleTextView_2e960712836c126cd1b739fadb18c872 = safedk_j_getTitleTextView_2e960712836c126cd1b739fadb18c872();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_j_getTitleTextView_2e960712836c126cd1b739fadb18c872;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_j_a_07035786be1fe62275e7a626c8557743(String p0, String p1, String p2, boolean p3, boolean p4) {
        int i;
        int i2 = 1;
        boolean z = !TextUtils.isEmpty(p0);
        boolean z2 = TextUtils.isEmpty(p1) ? false : true;
        TextView textView = this.d;
        if (!z) {
            p0 = p1;
        }
        textView.setText(p0);
        if (p2 != null) {
            this.f.setText(p2);
        }
        TextView textView2 = this.e;
        if (!z) {
            p1 = "";
        }
        textView2.setText(p1);
        if (z && z2) {
            this.d.setMaxLines(p3 ? 1 : 2);
            TextView textView3 = this.e;
            if (!p3) {
                i2 = p4 ? 3 : 2;
            }
            textView3.setMaxLines(i2);
            return;
        }
        TextView textView4 = this.d;
        if (p3) {
            i = 2;
        } else {
            i = p4 ? 4 : 3;
        }
        textView4.setMaxLines(i);
    }

    public void safedk_j_a_22178693782f70200dcd9e484ae6cd71(boolean p0, int p1) {
        if (!p0) {
            this.f.setVisibility(8);
        } else {
            this.f.setGravity(p1);
            this.f.setVisibility(0);
        }
    }

    public TextView safedk_j_getDescriptionTextView_231748f351fb688fb217e86c36244e88() {
        return this.e;
    }

    public TextView safedk_j_getTitleTextView_2e960712836c126cd1b739fadb18c872() {
        return this.d;
    }

    public void safedk_j_setAlignment_b9d1de706fecdfaa393b36db96b905e1(int p0) {
        this.d.setGravity(p0);
        this.e.setGravity(p0);
    }

    public void safedk_j_setDescriptionGravity_114bdbf8a70c7e0c1b111f5135777603(int p0) {
        this.e.setGravity(p0);
    }

    public void safedk_j_setTitleGravity_0b2144b4e32707da5eaa4ea2295dc181(int p0) {
        this.d.setGravity(p0);
    }

    public void setAlignment(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->setAlignment(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->setAlignment(I)V");
            safedk_j_setAlignment_b9d1de706fecdfaa393b36db96b905e1(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->setAlignment(I)V");
        }
    }

    public void setDescriptionGravity(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->setDescriptionGravity(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->setDescriptionGravity(I)V");
            safedk_j_setDescriptionGravity_114bdbf8a70c7e0c1b111f5135777603(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->setDescriptionGravity(I)V");
        }
    }

    public void setTitleGravity(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/j;->setTitleGravity(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/j;->setTitleGravity(I)V");
            safedk_j_setTitleGravity_0b2144b4e32707da5eaa4ea2295dc181(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/j;->setTitleGravity(I)V");
        }
    }
}
