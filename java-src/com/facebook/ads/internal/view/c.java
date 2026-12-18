package com.facebook.ads.internal.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.facebook.ads.internal.t.f {
    public static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private final TextView j;
    private final TextView k;
    private final TextView l;
    private final RelativeLayout m;
    private final LinearLayout n;
    private final RelativeLayout o;
    private final t p;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;-><clinit>()V");
            safedk_c_clinit_53c864190fe34ffbbc7f3fc030f47b89();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/c;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.j = new TextView(p1);
        this.k = new TextView(p1);
        this.l = new TextView(p1);
        this.m = new RelativeLayout(p1);
        this.n = new LinearLayout(p1);
        this.o = new RelativeLayout(p1);
        this.p = new t(p1);
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(h);
        gradientDrawable.setStroke(1, -10459280);
        setBackgroundDrawable(gradientDrawable);
        setPadding(i, i, i, i);
        this.n.setOrientation(1);
        com.facebook.ads.internal.w.b.x.a((View) this.n);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        View view = this.n;
        if (view != null) {
            addView(view, layoutParams);
        }
        com.facebook.ads.internal.w.b.x.a((View) this.o);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 1;
        LinearLayout linearLayout = this.n;
        RelativeLayout relativeLayout = this.o;
        if (relativeLayout != null) {
            linearLayout.addView(relativeLayout, layoutParams2);
        }
        this.p.setScaleType(ImageView.ScaleType.FIT_XY);
        this.p.setRadius(new float[]{h, h, h, h, 0.0f, 0.0f, 0.0f, 0.0f});
        this.p.setAdjustViewBounds(true);
        com.facebook.ads.internal.w.b.j.a(this.p, com.facebook.ads.internal.w.b.j.n);
        com.facebook.ads.internal.w.b.x.a(this.p);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
        RelativeLayout relativeLayout2 = this.o;
        t tVar = this.p;
        if (tVar != null) {
            relativeLayout2.addView(tVar, layoutParams3);
        }
        com.facebook.ads.internal.w.b.x.a((View) this.o);
        this.l.setPadding(g, g, g, g);
        this.l.setTextSize(14.0f);
        com.facebook.ads.internal.w.b.x.a(this.l);
        com.facebook.ads.internal.w.b.x.a((View) this.m);
        this.j.setTextSize(14.0f);
        com.facebook.ads.internal.w.b.x.a(this.j);
        this.j.setMaxLines(1);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(0, 0, 0, f);
        RelativeLayout relativeLayout3 = this.m;
        TextView textView = this.j;
        if (textView != null) {
            relativeLayout3.addView(textView, layoutParams4);
        }
        this.k.setTextSize(12.0f);
        com.facebook.ads.internal.w.b.x.a(this.k);
        this.k.setMaxLines(1);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(3, this.j.getId());
        layoutParams5.setMargins(0, 0, 0, f);
        RelativeLayout relativeLayout4 = this.m;
        TextView textView2 = this.k;
        if (textView2 != null) {
            relativeLayout4.addView(textView2, layoutParams5);
        }
    }

    static void safedk_c_clinit_53c864190fe34ffbbc7f3fc030f47b89() {
        a = ((int) com.facebook.ads.internal.w.b.x.b) * 500;
        b = (int) (com.facebook.ads.internal.w.b.x.b * 500.0f);
        c = (int) (com.facebook.ads.internal.w.b.x.b * 4.0f);
        d = (int) (com.facebook.ads.internal.w.b.x.b * 8.0f);
        e = (int) (com.facebook.ads.internal.w.b.x.b * 8.0f);
        f = (int) (com.facebook.ads.internal.w.b.x.b * 4.0f);
        g = (int) com.facebook.ads.internal.w.b.x.b;
        h = (int) (com.facebook.ads.internal.w.b.x.b * 4.0f);
        i = (int) (((double) com.facebook.ads.internal.w.b.x.b) * 0.5d);
    }

    @Override // com.facebook.ads.internal.t.f
    protected View getAdContentsView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->getAdContentsView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->getAdContentsView()Landroid/view/View;");
        View viewSafedk_c_getAdContentsView_a0f2bd82d5a931d6a3f1d484c59df4ed = safedk_c_getAdContentsView_a0f2bd82d5a931d6a3f1d484c59df4ed();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->getAdContentsView()Landroid/view/View;");
        return viewSafedk_c_getAdContentsView_a0f2bd82d5a931d6a3f1d484c59df4ed;
    }

    public TextView getCTAButton() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->getCTAButton()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->getCTAButton()Landroid/widget/TextView;");
        TextView textViewSafedk_c_getCTAButton_5e8e1d1721ae39ce7c4c2291e3f6c8b1 = safedk_c_getCTAButton_5e8e1d1721ae39ce7c4c2291e3f6c8b1();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->getCTAButton()Landroid/widget/TextView;");
        return textViewSafedk_c_getCTAButton_5e8e1d1721ae39ce7c4c2291e3f6c8b1;
    }

    public ImageView getImageCardView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->getImageCardView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->getImageCardView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_c_getImageCardView_b565b8d3370c7da8671e847565d5316d = safedk_c_getImageCardView_b565b8d3370c7da8671e847565d5316d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->getImageCardView()Landroid/widget/ImageView;");
        return imageViewSafedk_c_getImageCardView_b565b8d3370c7da8671e847565d5316d;
    }

    @Override // com.facebook.ads.internal.t.f, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i2, i3);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->onMeasure(II)V");
            safedk_c_onMeasure_ccdff24f9a3b314a11f991a48ded7e5c(i2, i3);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->onMeasure(II)V");
        }
    }

    protected View safedk_c_getAdContentsView_a0f2bd82d5a931d6a3f1d484c59df4ed() {
        return this.p;
    }

    public TextView safedk_c_getCTAButton_5e8e1d1721ae39ce7c4c2291e3f6c8b1() {
        return this.l;
    }

    public ImageView safedk_c_getImageCardView_b565b8d3370c7da8671e847565d5316d() {
        return this.p;
    }

    protected void safedk_c_onMeasure_ccdff24f9a3b314a11f991a48ded7e5c(int p0, int p1) {
        if (View.MeasureSpec.getSize(p1) >= ((int) com.facebook.ads.internal.w.b.x.b) * com.facebook.ads.internal.r.a.r(getContext()) || View.MeasureSpec.getMode(p1) == 0) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(3, this.k.getId());
            com.facebook.ads.internal.w.b.x.b(this.l);
            RelativeLayout relativeLayout = this.m;
            TextView textView = this.l;
            if (textView != null) {
                relativeLayout.addView(textView, layoutParams);
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            this.m.setPadding(e, e, e, e);
            com.facebook.ads.internal.w.b.x.b(this.m);
            LinearLayout linearLayout = this.n;
            RelativeLayout relativeLayout2 = this.m;
            if (relativeLayout2 != null) {
                linearLayout.addView(relativeLayout2, layoutParams2);
            }
            this.p.setMaxWidth(b);
            this.j.setTextColor(-10459280);
            this.k.setTextColor(-10459280);
            this.l.setTextColor(-13272859);
            ((LinearLayout.LayoutParams) this.o.getLayoutParams()).gravity = 1;
        } else {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMargins(d, c, d, c);
            com.facebook.ads.internal.w.b.x.b(this.l);
            LinearLayout linearLayout2 = this.n;
            TextView textView2 = this.l;
            if (textView2 != null) {
                linearLayout2.addView(textView2, layoutParams3);
            }
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(8, this.p.getId());
            layoutParams4.addRule(5, this.p.getId());
            layoutParams4.addRule(7, this.p.getId());
            this.m.setPadding(e, 0, e, 0);
            this.m.setBackgroundDrawable(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-872415232, 0}));
            com.facebook.ads.internal.w.b.x.b(this.m);
            RelativeLayout relativeLayout3 = this.o;
            RelativeLayout relativeLayout4 = this.m;
            if (relativeLayout4 != null) {
                relativeLayout3.addView(relativeLayout4, layoutParams4);
            }
            this.j.setTextColor(-1);
            this.k.setTextColor(-1);
            this.l.setTextColor(-13272859);
        }
        super.onMeasure(p0, p1);
    }

    public void safedk_c_setButtonText_b359a5d0fb966948ca3f307650a90016(String p0) {
        if (p0 == null || p0.trim().isEmpty()) {
            this.l.setVisibility(8);
            return;
        }
        SpannableString spannableString = new SpannableString(p0);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 0);
        this.l.setText(spannableString);
    }

    public void safedk_c_setSubtitle_b7e014dd2490a88d313c33f3af15f249(String p0) {
        if (p0 == null || p0.trim().isEmpty()) {
            this.k.setVisibility(8);
        }
        this.k.setText(p0);
    }

    public void safedk_c_setTitle_b9481614439b78baa021e16e5041b01b(String p0) {
        if (p0 == null || p0.trim().isEmpty()) {
            this.j.setVisibility(8);
        }
        this.j.setText(p0);
    }

    public void setButtonText(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->setButtonText(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->setButtonText(Ljava/lang/String;)V");
            safedk_c_setButtonText_b359a5d0fb966948ca3f307650a90016(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->setButtonText(Ljava/lang/String;)V");
        }
    }

    public void setSubtitle(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->setSubtitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->setSubtitle(Ljava/lang/String;)V");
            safedk_c_setSubtitle_b7e014dd2490a88d313c33f3af15f249(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->setSubtitle(Ljava/lang/String;)V");
        }
    }

    public void setTitle(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c;->setTitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c;->setTitle(Ljava/lang/String;)V");
            safedk_c_setTitle_b9481614439b78baa021e16e5041b01b(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c;->setTitle(Ljava/lang/String;)V");
        }
    }
}
