package com.facebook.ads.internal.view.c;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.ads.internal.w.b.j;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class b extends FrameLayout {
    private final ImageView a;
    private int b;
    private int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public b(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.a = new ImageView(p1, p2, p3, p4);
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.a = new ImageView(p1, p2, p3);
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.a = new ImageView(p1, p2);
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/c/b;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = new ImageView(p1);
        a();
    }

    private void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/b;->a()V");
            safedk_b_a_bd65d362f0331aaf9eff1d8f99232a85();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;->a()V");
        }
    }

    private void safedk_b_a_bd65d362f0331aaf9eff1d8f99232a85() {
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        ImageView imageView = this.a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (imageView != null) {
            addView(imageView, layoutParams);
        }
        j.a(this.a, j.n);
    }

    public void a(Bitmap bitmap, Bitmap bitmap2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;->a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/b;->a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V");
            safedk_b_a_baafc3a3dc55e7acfe791ebb3cb6f8ed(bitmap, bitmap2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;->a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V");
        }
    }

    public ImageView getBodyImageView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;->getBodyImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/b;->getBodyImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_b_getBodyImageView_c3b88e8a801f067b3b77f1d4a2061631 = safedk_b_getBodyImageView_c3b88e8a801f067b3b77f1d4a2061631();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;->getBodyImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_b_getBodyImageView_c3b88e8a801f067b3b77f1d4a2061631;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/c/b;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/c/b;->onLayout(ZIIII)V");
        safedk_b_onLayout_f237b820a48db66a2fe06c04b21b27a8(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/c/b;->onLayout(ZIIII)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_b_a_baafc3a3dc55e7acfe791ebb3cb6f8ed(Bitmap p0, Bitmap p1) {
        if (p1 != null) {
            x.a(this, new BitmapDrawable(getContext().getResources(), p1));
        } else {
            x.a((View) this, 0);
        }
        if (p0 == null) {
            this.a.setImageDrawable(null);
            return;
        }
        this.b = p0.getWidth();
        this.c = p0.getHeight();
        this.a.setImageBitmap(Bitmap.createBitmap(p0));
    }

    public ImageView safedk_b_getBodyImageView_c3b88e8a801f067b3b77f1d4a2061631() {
        return this.a;
    }

    protected void safedk_b_onLayout_f237b820a48db66a2fe06c04b21b27a8(boolean p0, int p1, int p2, int p3, int p4) {
        int i = p3 - p1;
        int i2 = p4 - p2;
        if (this.b <= 0 || this.c <= 0) {
            super.onLayout(p0, p1, p2, p3, p4);
            return;
        }
        float fMin = Math.min(i / this.b, i2 / this.c);
        int i3 = (int) (this.b * fMin);
        int i4 = (int) (fMin * this.c);
        int i5 = (i / 2) + p1;
        int i6 = (i2 / 2) + p2;
        this.a.layout(i5 - (i3 / 2), i6 - (i4 / 2), i5 + (i3 / 2), i6 + (i4 / 2));
    }
}
