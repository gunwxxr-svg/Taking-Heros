package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.graphics.ColorUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends LinearLayout {
    private final int a;
    private final int b;
    private final int c;
    private int d;
    private List<GradientDrawable> e;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Context context, com.facebook.ads.internal.adapters.b.h hVar, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, hVar, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private e(Context p1, com.facebook.ads.internal.adapters.b.h p2, int p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/h;I)V")) {
            return;
        }
        super(p1);
        this.d = -1;
        setOrientation(0);
        setGravity(17);
        float f = x.b;
        int i = (int) (8.0f * f);
        int i2 = (int) (6.0f * f);
        this.c = (int) (f * 1.0f);
        this.a = p2.a(false);
        this.b = ColorUtils.setAlphaComponent(this.a, 128);
        this.e = new ArrayList();
        for (int i3 = 0; i3 < p3; i3++) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setSize(i, i);
            gradientDrawable.setStroke(this.c, 0);
            ImageView imageView = new ImageView(p1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, i2, 0);
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageDrawable(gradientDrawable);
            this.e.add(gradientDrawable);
            if (imageView != null) {
                addView(imageView);
            }
        }
        a(0);
    }

    public void a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/e;->a(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/e;->a(I)V");
            safedk_e_a_728db921304e080b6e97abaf0fe69816(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/e;->a(I)V");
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

    public void safedk_e_a_728db921304e080b6e97abaf0fe69816(int p0) {
        int i;
        int i2;
        if (this.d == p0) {
            return;
        }
        this.d = p0;
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            if (i3 == p0) {
                i2 = this.a;
                i = this.a;
            } else {
                i = 0;
                i2 = this.b;
            }
            this.e.get(i3).setStroke(this.c, i);
            this.e.get(i3).setColor(i2);
            this.e.get(i3).invalidateSelf();
        }
    }
}
