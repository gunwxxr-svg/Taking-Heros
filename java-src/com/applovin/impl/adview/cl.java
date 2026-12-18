package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class cl extends ak {
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;

    /* JADX WARN: Illegal instructions before constructor call */
    public cl(AppLovinSdk appLovinSdk, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinSdk, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cl(AppLovinSdk p1, Context p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/cl;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V")) {
            return;
        }
        super(p1, p2);
        this.c = 30.0f;
        this.d = 2.0f;
        this.e = 8.0f;
        this.f = 2.0f;
        this.g = 1.0f;
    }

    protected float a() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->a()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->a()F");
        float fSafedk_cl_a_8e1e3908759da89e560b55c578be9814 = safedk_cl_a_8e1e3908759da89e560b55c578be9814();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->a()F");
        return fSafedk_cl_a_8e1e3908759da89e560b55c578be9814;
    }

    public void a(float f) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->a(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->a(F)V");
            safedk_cl_a_93b202714db56644d217a3526b0c916c(f);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->a(F)V");
        }
    }

    @Override // com.applovin.impl.adview.ak
    public void a(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->a(I)V");
            safedk_cl_a_2a48c46760c9f0038e1d064aeb96893b(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->a(I)V");
        }
    }

    protected float b() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->b()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->b()F");
        float fSafedk_cl_b_400666c8ccd72c182f830c9014eb96f6 = safedk_cl_b_400666c8ccd72c182f830c9014eb96f6();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->b()F");
        return fSafedk_cl_b_400666c8ccd72c182f830c9014eb96f6;
    }

    protected float c() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->c()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->c()F");
        float fSafedk_cl_c_04a134acae3f553102248c28e48c08cf = safedk_cl_c_04a134acae3f553102248c28e48c08cf();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->c()F");
        return fSafedk_cl_c_04a134acae3f553102248c28e48c08cf;
    }

    protected float d() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->d()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->d()F");
        float fSafedk_cl_d_5b2d73d2536af1d40f21c5936d52f181 = safedk_cl_d_5b2d73d2536af1d40f21c5936d52f181();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->d()F");
        return fSafedk_cl_d_5b2d73d2536af1d40f21c5936d52f181;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cl;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cl;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_cl_onDraw_6294b56729768d8a5b9864a9df779478(canvas);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cl;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.applovin.impl.adview.ak, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_cl_a_2a48c46760c9f0038e1d064aeb96893b(int p0) {
        a(p0 / this.c);
    }

    protected float safedk_cl_a_8e1e3908759da89e560b55c578be9814() {
        return this.c * this.g;
    }

    public void safedk_cl_a_93b202714db56644d217a3526b0c916c(float p0) {
        this.g = p0;
    }

    protected float safedk_cl_b_400666c8ccd72c182f830c9014eb96f6() {
        return this.e * this.g;
    }

    protected float safedk_cl_c_04a134acae3f553102248c28e48c08cf() {
        return this.f * this.g;
    }

    protected float safedk_cl_d_5b2d73d2536af1d40f21c5936d52f181() {
        return a() / 2.0f;
    }

    protected void safedk_cl_onDraw_6294b56729768d8a5b9864a9df779478(Canvas p0) {
        super.onDraw(p0);
        float fD = d();
        Paint paint = new Paint(1);
        paint.setARGB(80, 0, 0, 0);
        p0.drawCircle(fD, fD, fD, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(c());
        float fB = b();
        float fA = a() - fB;
        p0.drawLine(fB, fB, fA, fA, paint2);
        p0.drawLine(fB, fA, fA, fB, paint2);
    }
}
