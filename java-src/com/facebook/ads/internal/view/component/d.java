package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.internal.view.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class d extends LinearLayout {
    private MediaView a;
    private b b;
    private TextView c;
    private LinearLayout d;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context, com.facebook.ads.internal.t.e eVar, com.facebook.ads.internal.t.j jVar, MediaView mediaView, AdOptionsView adOptionsView, boolean z, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;ZI)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, eVar, jVar, mediaView, adOptionsView, z, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;ZI)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(Context p1, com.facebook.ads.internal.t.e p2, com.facebook.ads.internal.t.j jVar, MediaView p4, AdOptionsView p5, boolean p6, int p7, StartTimeStats p8) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;ZI)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;ZI)V")) {
            return;
        }
        super(p1);
        DisplayMetrics displayMetrics = p1.getResources().getDisplayMetrics();
        setVerticalGravity(16);
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(Math.round(15.0f * displayMetrics.density), Math.round(15.0f * displayMetrics.density), Math.round(15.0f * displayMetrics.density), Math.round(15.0f * displayMetrics.density));
        linearLayout.setLayoutParams(layoutParams);
        if (linearLayout != null) {
            addView(linearLayout);
        }
        this.d = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        this.d.setOrientation(0);
        this.d.setGravity(16);
        layoutParams2.weight = 3.0f;
        this.d.setLayoutParams(layoutParams2);
        View view = this.d;
        if (view != null) {
            linearLayout.addView(view);
        }
        this.a = p4;
        int i = (int) ((3.0d / ((double) ((p6 ? 1 : 0) + 3))) * ((double) (p7 - 30)));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Math.round(i * displayMetrics.density), Math.round(i * displayMetrics.density));
        layoutParams3.setMargins(0, 0, Math.round(15.0f * displayMetrics.density), 0);
        this.a.setLayoutParams(layoutParams3);
        LinearLayout linearLayout2 = this.d;
        MediaView mediaView = this.a;
        if (mediaView != null) {
            linearLayout2.addView(mediaView);
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout linearLayout4 = this.d;
        if (linearLayout3 != null) {
            linearLayout4.addView(linearLayout3);
        }
        this.b = new b(getContext(), p2, jVar, p5);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams4.setMargins(0, 0, Math.round(15.0f * displayMetrics.density), 0);
        layoutParams4.weight = 0.5f;
        this.b.setLayoutParams(layoutParams4);
        b bVar = this.b;
        if (bVar != null) {
            linearLayout3.addView(bVar);
        }
        this.c = new TextView(getContext());
        this.c.setPadding(Math.round(6.0f * displayMetrics.density), Math.round(6.0f * displayMetrics.density), Math.round(6.0f * displayMetrics.density), Math.round(6.0f * displayMetrics.density));
        this.c.setText(p2.a("call_to_action"));
        this.c.setTextColor(jVar.f());
        this.c.setTextSize(14.0f);
        this.c.setTypeface(jVar.a(), 1);
        this.c.setMaxLines(2);
        this.c.setEllipsize(TextUtils.TruncateAt.END);
        this.c.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(jVar.e());
        gradientDrawable.setCornerRadius(displayMetrics.density * 5.0f);
        gradientDrawable.setStroke(1, jVar.g());
        x.a(this.c, gradientDrawable);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.weight = 0.25f;
        this.c.setLayoutParams(layoutParams5);
        if (!p2.h()) {
            this.c.setVisibility(4);
        }
        TextView textView = this.c;
        if (textView != null) {
            linearLayout3.addView(textView);
        }
        if (p6) {
            w wVar = new w(getContext());
            wVar.setText(p2.l());
            jVar.b(wVar);
            wVar.setMinTextSize(jVar.i() - 1);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, 0);
            layoutParams6.weight = 1.0f;
            wVar.setLayoutParams(layoutParams6);
            wVar.setGravity(80);
            if (wVar != null) {
                linearLayout.addView(wVar);
            }
        }
    }

    public TextView getCallToActionView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/d;->getCallToActionView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/d;->getCallToActionView()Landroid/widget/TextView;");
        TextView textViewSafedk_d_getCallToActionView_131f0b7e9dfdb0da98595eda69a8564a = safedk_d_getCallToActionView_131f0b7e9dfdb0da98595eda69a8564a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/d;->getCallToActionView()Landroid/widget/TextView;");
        return textViewSafedk_d_getCallToActionView_131f0b7e9dfdb0da98595eda69a8564a;
    }

    public MediaView getIconView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/d;->getIconView()Lcom/facebook/ads/MediaView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (MediaView) DexBridge.generateEmptyObject("Lcom/facebook/ads/MediaView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/d;->getIconView()Lcom/facebook/ads/MediaView;");
        MediaView mediaViewSafedk_d_getIconView_41ac6a2cacce4a894de066e468cacbcf = safedk_d_getIconView_41ac6a2cacce4a894de066e468cacbcf();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/d;->getIconView()Lcom/facebook/ads/MediaView;");
        return mediaViewSafedk_d_getIconView_41ac6a2cacce4a894de066e468cacbcf;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/d;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/d;->onMeasure(II)V");
            safedk_d_onMeasure_84bcbc108720702cff10331811cc5a21(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/d;->onMeasure(II)V");
        }
    }

    public TextView safedk_d_getCallToActionView_131f0b7e9dfdb0da98595eda69a8564a() {
        return this.c;
    }

    public MediaView safedk_d_getIconView_41ac6a2cacce4a894de066e468cacbcf() {
        return this.a;
    }

    protected void safedk_d_onMeasure_84bcbc108720702cff10331811cc5a21(int p0, int p1) {
        super.onMeasure(p0, p1);
        TextView titleTextView = this.b.getTitleTextView();
        if (titleTextView.getLayout().getLineEnd(titleTextView.getLineCount() - 1) < this.b.getMinVisibleTitleCharacters()) {
            this.d.removeView(this.a);
            super.onMeasure(p0, p1);
        }
    }
}
