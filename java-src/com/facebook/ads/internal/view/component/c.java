package com.facebook.ads.internal.view.component;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.graphics.ColorUtils;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class c extends Button {
    public static final int a = 0;
    private static final int b = 0;
    private final Paint c;
    private final RectF d;
    private final boolean e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/c;-><clinit>()V");
            safedk_c_clinit_822ab4ba0da17bb0eae9d3e3e66ac103();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/c;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, boolean z, boolean z2, com.facebook.ads.internal.adapters.b.h hVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/c;-><init>(Landroid/content/Context;ZZLcom/facebook/ads/internal/adapters/b/h;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, z, z2, hVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/c;-><init>(Landroid/content/Context;ZZLcom/facebook/ads/internal/adapters/b/h;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, boolean p2, boolean p3, com.facebook.ads.internal.adapters.b.h p4, StartTimeStats p5) {
        int iBlendARGB;
        int iE;
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/c;-><init>(Landroid/content/Context;ZZLcom/facebook/ads/internal/adapters/b/h;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/c;-><init>(Landroid/content/Context;ZZLcom/facebook/ads/internal/adapters/b/h;)V")) {
            return;
        }
        super(p1);
        this.e = p2;
        x.a((TextView) this, false, 16);
        setGravity(17);
        setPadding(a, a, a, a);
        if (p4 != null) {
            setTextColor(p4.f(p3));
            iE = p4.e(p3);
            iBlendARGB = ColorUtils.blendARGB(iE, -16777216, 0.1f);
        } else {
            setBackgroundColor(0);
            setTextColor(0);
            iBlendARGB = 0;
            iE = 0;
        }
        this.c = new Paint();
        setButtonColor(iE);
        this.d = new RectF();
        if (p2) {
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(iBlendARGB));
        stateListDrawable.addState(new int[0], new ColorDrawable(iE));
        x.a(this, stateListDrawable);
    }

    static void safedk_c_clinit_822ab4ba0da17bb0eae9d3e3e66ac103() {
        a = (int) (16.0f * x.b);
        b = (int) (4.0f * x.b);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/c;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/c;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_c_onDraw_0e7ae1148de7603fc6ea606b832a042c(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/c;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_c_onDraw_0e7ae1148de7603fc6ea606b832a042c(Canvas p0) {
        if (this.e) {
            this.d.set(0.0f, 0.0f, getWidth(), getHeight());
            p0.drawRoundRect(this.d, b, b, this.c);
        }
        super.onDraw(p0);
    }

    public void safedk_c_setButtonColor_7bf6f9054b24d563c767f0a845ea485b(int p0) {
        this.c.setStyle(Paint.Style.FILL);
        this.c.setColor(p0);
    }

    public void safedk_c_setText_c93560da2b54e372fd4bc28310861a0c(String p0) {
        super.setText((CharSequence) p0.toUpperCase(Locale.US));
    }

    public void setButtonColor(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/c;->setButtonColor(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/c;->setButtonColor(I)V");
            safedk_c_setButtonColor_7bf6f9054b24d563c767f0a845ea485b(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/c;->setButtonColor(I)V");
        }
    }

    public void setText(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/c;->setText(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/c;->setText(Ljava/lang/String;)V");
            safedk_c_setText_c93560da2b54e372fd4bc28310861a0c(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/c;->setText(Ljava/lang/String;)V");
        }
    }
}
