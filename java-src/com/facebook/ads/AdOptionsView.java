package com.facebook.ads;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.internal.w.b.j;
import com.facebook.ads.internal.w.b.x;
import com.facebook.ads.internal.w.c.b;
import com.facebook.ads.internal.w.c.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AdOptionsView extends LinearLayout {
    private static final int a = 0;
    private static final int b = 0;
    private final ImageView c;
    private final ImageView d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class Orientation {
        public static final Orientation HORIZONTAL = null;
        public static final Orientation VERTICAL = null;
        private static final /* synthetic */ Orientation[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView$Orientation;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdOptionsView$Orientation;-><clinit>()V");
            safedk_AdOptionsView$Orientation_clinit_7015f6eaf6ae57db0843d5a7b018da1d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdOptionsView$Orientation;-><clinit>()V");
        }

        private Orientation(String str, int i) {
            super(str, i);
        }

        static void safedk_AdOptionsView$Orientation_clinit_7015f6eaf6ae57db0843d5a7b018da1d() {
            HORIZONTAL = new Orientation("HORIZONTAL", 0);
            VERTICAL = new Orientation("VERTICAL", 1);
            a = new Orientation[]{HORIZONTAL, VERTICAL};
        }

        public static Orientation valueOf(String str) {
            return (Orientation) Enum.valueOf(Orientation.class, str);
        }

        public static Orientation[] values() {
            return (Orientation[]) a.clone();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdOptionsView;-><clinit>()V");
            safedk_AdOptionsView_clinit_a4f71e920426f89b4bcd6e9b7996b49c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdOptionsView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdOptionsView(Context context, NativeAdBase nativeAdBase, @Nullable NativeAdLayout nativeAdLayout) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdBase, nativeAdLayout, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdOptionsView(Context context, NativeAdBase nativeAdBase, @Nullable NativeAdLayout nativeAdLayout, Orientation orientation, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;Lcom/facebook/ads/AdOptionsView$Orientation;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdBase, nativeAdLayout, orientation, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;Lcom/facebook/ads/AdOptionsView$Orientation;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdOptionsView(Context p1, final NativeAdBase p2, NativeAdLayout p3, Orientation p4, int p5, StartTimeStats p6) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;Lcom/facebook/ads/AdOptionsView$Orientation;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;Lcom/facebook/ads/AdOptionsView$Orientation;I)V")) {
            return;
        }
        super(p1);
        this.c = new ImageView(p1);
        this.c.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.c.setPadding(b, b, b, b);
        this.c.setImageBitmap(c.a(b.i));
        this.d = new ImageView(p1);
        this.d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.d.setPadding(b, b, b, b);
        this.d.setImageBitmap(c.a(b.f));
        setOrientation(p4 == Orientation.HORIZONTAL ? 0 : 1);
        setIconColor(-10459280);
        int iMax = Math.max(a, (int) (x.b * p5));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iMax, iMax);
        ImageView imageView = this.c;
        if (imageView != null) {
            addView(imageView, layoutParams);
        }
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            addView(imageView2, layoutParams);
        }
        p2.f().a(p3);
        if (p2.isAdLoaded() && !p2.g().g()) {
            setVisibility(8);
        } else {
            setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.AdOptionsView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    p2.f().y();
                }
            });
            j.a(this, j.o);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AdOptionsView(Context p1, NativeAdBase p2, NativeAdLayout p3, StartTimeStats p4) {
        this(p1, p2, p3, Orientation.HORIZONTAL, 23);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdOptionsView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V")) {
            this(p1, p2, p3, Orientation.HORIZONTAL, 23);
        }
    }

    static void safedk_AdOptionsView_clinit_a4f71e920426f89b4bcd6e9b7996b49c() {
        a = (int) (x.b * 23.0f);
        b = (int) (x.b * 4.0f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_AdOptionsView_setIconColor_a56d610c642ad88c4a6162f507a78124(int p0) {
        this.c.setColorFilter(p0);
        this.d.setColorFilter(p0);
    }

    public void safedk_AdOptionsView_setLayoutParams_f3ddd5fd9f89174252b2a1a3ab3205c0(ViewGroup.LayoutParams p0) {
        p0.width = -2;
        p0.height = -2;
        super.setLayoutParams(p0);
    }

    public void setIconColor(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;->setIconColor(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdOptionsView;->setIconColor(I)V");
            safedk_AdOptionsView_setIconColor_a56d610c642ad88c4a6162f507a78124(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdOptionsView;->setIconColor(I)V");
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdOptionsView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setLayoutParams(layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdOptionsView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_AdOptionsView_setLayoutParams_f3ddd5fd9f89174252b2a1a3ab3205c0(layoutParams);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdOptionsView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V");
    }
}
