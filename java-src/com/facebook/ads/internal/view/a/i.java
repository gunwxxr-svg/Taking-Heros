package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class i extends LinearLayout {
    public static final LinearLayout.LayoutParams a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private final LinearLayout e;
    private final ImageView f;
    private final TextView g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/i;-><clinit>()V");
            safedk_i_clinit_73e7bddf4d50301fffff1dae033a4242();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/i;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/i;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/i;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private i(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/i;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/i;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.f = new ImageView(p1);
        this.f.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(d, d);
        layoutParams.gravity = 16;
        this.f.setLayoutParams(layoutParams);
        this.e = new LinearLayout(p1);
        this.e.setOrientation(1);
        this.e.setPadding(b * 2, 0, 0, 0);
        this.e.setLayoutParams(a);
        this.g = new TextView(p1);
        x.a(this.g, true, 16);
        this.g.setTextColor(-14934495);
        LinearLayout linearLayout = this.e;
        TextView textView = this.g;
        LinearLayout.LayoutParams layoutParams2 = a;
        if (textView != null) {
            linearLayout.addView(textView, layoutParams2);
        }
        setOrientation(0);
        ImageView imageView = this.f;
        if (imageView != null) {
            addView(imageView);
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 != null) {
            addView(linearLayout2);
        }
    }

    static void safedk_i_clinit_73e7bddf4d50301fffff1dae033a4242() {
        b = (int) (8.0f * x.b);
        c = (int) (14.5d * ((double) x.b));
        d = (int) (20.0f * x.b);
        a = new LinearLayout.LayoutParams(-1, -2);
    }

    public void a(com.facebook.ads.internal.w.c.b bVar, String str, String str2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/i;->a(Lcom/facebook/ads/internal/w/c/b;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/i;->a(Lcom/facebook/ads/internal/w/c/b;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_i_a_93b244cc9cd3d0f5d00a72960fb0deba(bVar, str, str2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/i;->a(Lcom/facebook/ads/internal/w/c/b;Ljava/lang/String;Ljava/lang/String;)V");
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

    public void safedk_i_a_93b244cc9cd3d0f5d00a72960fb0deba(com.facebook.ads.internal.w.c.b p0, String p1, String p2) {
        this.f.setImageBitmap(com.facebook.ads.internal.w.c.c.a(p0));
        this.g.setText(p1);
        if (TextUtils.isEmpty(p2)) {
            setPadding(0, c, 0, c);
            return;
        }
        TextView textView = new TextView(getContext());
        x.a(textView, false, 14);
        textView.setTextColor(-10459280);
        textView.setText(p2);
        LinearLayout linearLayout = this.e;
        LinearLayout.LayoutParams layoutParams = a;
        if (textView != null) {
            linearLayout.addView(textView, layoutParams);
        }
        setPadding(0, b, 0, b);
    }
}
