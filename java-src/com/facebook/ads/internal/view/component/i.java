package com.facebook.ads.internal.view.component;

import android.content.Context;
import android.support.v4.graphics.ColorUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class i extends LinearLayout {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private final CircularProgressView d;
    private final TextView e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/i;-><clinit>()V");
            safedk_i_clinit_d8247f1c59077c93c5cf812cae35ef54();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/i;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/i;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private i(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/i;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setOrientation(0);
        setGravity(16);
        this.d = new CircularProgressView(p1);
        this.d.setPadding(a, a, a, a);
        this.d.setProgress(0.0f);
        a(c, -1);
        this.e = new TextView(p1);
        a(false, -1, b);
        CircularProgressView circularProgressView = this.d;
        if (circularProgressView != null) {
            addView(circularProgressView);
        }
        TextView textView = this.e;
        if (textView != null) {
            addView(textView);
        }
    }

    static void safedk_i_clinit_d8247f1c59077c93c5cf812cae35ef54() {
        a = (int) (16.0f * x.b);
        b = (int) (14.0f * x.b);
        c = ColorUtils.setAlphaComponent(-1, 77);
    }

    public void a(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;->a(II)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/i;->a(II)V");
            safedk_i_a_35cb79a34d510a7912183d58ec877d1d(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/i;->a(II)V");
        }
    }

    public void a(boolean z, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;->a(ZII)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/i;->a(ZII)V");
            safedk_i_a_ae9ed71c164150dcc5540db6f8f1497e(z, i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/i;->a(ZII)V");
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

    public void safedk_i_a_35cb79a34d510a7912183d58ec877d1d(int p0, int p1) {
        this.d.a(p0, p1);
    }

    public void safedk_i_a_ae9ed71c164150dcc5540db6f8f1497e(boolean p0, int p1, int p2) {
        x.a(this.e, p0, p2);
        this.e.setTextColor(p1);
    }

    public void safedk_i_setProgress_e424e711bc40f0f47880c9804afc77ce(int p0) {
        this.d.setProgressWithAnimation(p0);
    }

    public void safedk_i_setText_a9ec0a51a4a42af3b1fa1b5692a4f855(String p0) {
        this.e.setText(p0);
    }

    public void setProgress(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;->setProgress(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/i;->setProgress(I)V");
            safedk_i_setProgress_e424e711bc40f0f47880c9804afc77ce(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/i;->setProgress(I)V");
        }
    }

    public void setText(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/i;->setText(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/i;->setText(Ljava/lang/String;)V");
            safedk_i_setText_a9ec0a51a4a42af3b1fa1b5692a4f855(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/i;->setText(Ljava/lang/String;)V");
        }
    }
}
