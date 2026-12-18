package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class f extends LinearLayout {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private boolean e;
    private final ImageView f;
    private final TextView g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/f;-><clinit>()V");
            safedk_f_clinit_3a697d88e91c7f9b0f310edbeb1ddff6();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/f;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/f;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private f(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/f;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = false;
        setOrientation(0);
        setPadding(a, b, a, b);
        this.f = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(d, d);
        layoutParams.gravity = 17;
        this.g = new TextView(getContext());
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        View view = this.f;
        if (view != null) {
            addView(view, layoutParams);
        }
        View view2 = this.g;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        b();
    }

    private void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/f;->b()V");
            safedk_f_b_e292654264906474612791d1437524a4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/f;->b()V");
        }
    }

    private void safedk_f_b_e292654264906474612791d1437524a4() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.e ? -13272859 : -1315344);
        gradientDrawable.setCornerRadius(50.0f);
        x.a(this, gradientDrawable);
        x.a(this.g, false, 14);
        int i = this.e ? -1 : -10459280;
        this.g.setTextColor(i);
        this.f.setColorFilter(i);
    }

    static void safedk_f_clinit_3a697d88e91c7f9b0f310edbeb1ddff6() {
        a = (int) (x.b * 16.0f);
        b = (int) (x.b * 12.0f);
        c = (int) (x.b * 12.0f);
        d = (int) (x.b * 16.0f);
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/f;->a()V");
            safedk_f_a_60bdddee48f8814fd6568fc7c4f327f0();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/f;->a()V");
        }
    }

    public void a(String str, @Nullable com.facebook.ads.internal.w.c.b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;->a(Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/f;->a(Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V");
            safedk_f_a_730bd8f332b4d89cc26aa9612dd443a4(str, bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/f;->a(Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V");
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

    public void safedk_f_a_60bdddee48f8814fd6568fc7c4f327f0() {
        setSelected(!this.e);
    }

    public void safedk_f_a_730bd8f332b4d89cc26aa9612dd443a4(String p0, com.facebook.ads.internal.w.c.b p1) {
        this.g.setText(p0);
        if (p1 != null) {
            this.f.setImageBitmap(com.facebook.ads.internal.w.c.c.a(p1));
            this.f.setVisibility(0);
            this.g.setPadding(c, 0, 0, 0);
        } else {
            this.f.setVisibility(8);
            this.g.setPadding(0, 0, 0, 0);
        }
        b();
    }

    public void safedk_f_setSelected_4d6b866e4ae16dbec3aa6050a284cc2e(boolean p0) {
        this.e = p0;
        b();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/f;->setSelected(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setSelected(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/f;->setSelected(Z)V");
        safedk_f_setSelected_4d6b866e4ae16dbec3aa6050a284cc2e(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/f;->setSelected(Z)V");
    }
}
