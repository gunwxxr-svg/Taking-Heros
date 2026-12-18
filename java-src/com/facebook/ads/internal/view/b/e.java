package com.facebook.ads.internal.view.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(19)
public class e extends LinearLayout {
    private TextView a;
    private TextView b;
    private Drawable c;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/e;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/e;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private e(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/e;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/b/e;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        float f = getResources().getDisplayMetrics().density;
        setOrientation(1);
        this.a = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.a.setTextColor(-16777216);
        this.a.setTextSize(2, 20.0f);
        this.a.setEllipsize(TextUtils.TruncateAt.END);
        this.a.setSingleLine(true);
        this.a.setVisibility(8);
        TextView textView = this.a;
        if (textView != null) {
            addView(textView, layoutParams);
        }
        this.b = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        this.b.setAlpha(0.5f);
        this.b.setTextColor(-16777216);
        this.b.setTextSize(2, 15.0f);
        this.b.setCompoundDrawablePadding((int) (f * 5.0f));
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setSingleLine(true);
        this.b.setVisibility(8);
        TextView textView2 = this.b;
        if (textView2 != null) {
            addView(textView2, layoutParams2);
        }
    }

    private Drawable getPadlockDrawable() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/e;->getPadlockDrawable()Landroid/graphics/drawable/Drawable;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Drawable) DexBridge.generateEmptyObject("Landroid/graphics/drawable/Drawable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/e;->getPadlockDrawable()Landroid/graphics/drawable/Drawable;");
        Drawable drawableSafedk_e_getPadlockDrawable_c69f524500f8d75f9d9fba7922d7848a = safedk_e_getPadlockDrawable_c69f524500f8d75f9d9fba7922d7848a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/e;->getPadlockDrawable()Landroid/graphics/drawable/Drawable;");
        return drawableSafedk_e_getPadlockDrawable_c69f524500f8d75f9d9fba7922d7848a;
    }

    private Drawable safedk_e_getPadlockDrawable_c69f524500f8d75f9d9fba7922d7848a() {
        if (this.c == null) {
            this.c = new BitmapDrawable(getContext().getResources(), com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.b));
        }
        return this.c;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_e_setSubtitle_259d8a36fd727fac47cb99fef288a4e3(String p0) {
        if (TextUtils.isEmpty(p0)) {
            this.b.setText((CharSequence) null);
            this.b.setVisibility(8);
        } else {
            Uri uri = Uri.parse(p0);
            this.b.setText(uri.getHost());
            this.b.setCompoundDrawablesRelativeWithIntrinsicBounds("https".equals(uri.getScheme()) ? getPadlockDrawable() : null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.b.setVisibility(0);
        }
    }

    public void safedk_e_setTitle_e5011d7ca27ab8c21cc41279d78cff5d(String p0) {
        if (TextUtils.isEmpty(p0)) {
            this.a.setText((CharSequence) null);
            this.a.setVisibility(8);
        } else {
            this.a.setText(p0);
            this.a.setVisibility(0);
        }
    }

    public void setSubtitle(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/e;->setSubtitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/e;->setSubtitle(Ljava/lang/String;)V");
            safedk_e_setSubtitle_259d8a36fd727fac47cb99fef288a4e3(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/e;->setSubtitle(Ljava/lang/String;)V");
        }
    }

    public void setTitle(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/e;->setTitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/e;->setTitle(Ljava/lang/String;)V");
            safedk_e_setTitle_e5011d7ca27ab8c21cc41279d78cff5d(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/e;->setTitle(Ljava/lang/String;)V");
        }
    }
}
