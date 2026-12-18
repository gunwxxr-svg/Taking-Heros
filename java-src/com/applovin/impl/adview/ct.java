package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ct extends ak {
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;

    /* JADX WARN: Illegal instructions before constructor call */
    public ct(AppLovinSdk appLovinSdk, Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinSdk, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ct(AppLovinSdk p1, Context p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ct;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;)V")) {
            return;
        }
        super(p1, p2);
        this.c = 30.0f;
        this.d = 2.0f;
        this.e = 10.0f;
        this.f = 3.0f;
        this.g = 1.0f;
    }

    protected float a() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->a()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->a()F");
        float fSafedk_ct_a_6b27bacbd23ec76186dbdd08e233a1de = safedk_ct_a_6b27bacbd23ec76186dbdd08e233a1de();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->a()F");
        return fSafedk_ct_a_6b27bacbd23ec76186dbdd08e233a1de;
    }

    public void a(float f) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->a(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->a(F)V");
            safedk_ct_a_c119418e80e92bf4085f9bd3d0e8ac2e(f);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->a(F)V");
        }
    }

    @Override // com.applovin.impl.adview.ak
    public void a(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->a(I)V");
            safedk_ct_a_80c9ddef6f69ee5417493cb2bcdd6640(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->a(I)V");
        }
    }

    protected float b() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->b()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->b()F");
        float fSafedk_ct_b_b680120c233e6d448eb46a1bc836cece = safedk_ct_b_b680120c233e6d448eb46a1bc836cece();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->b()F");
        return fSafedk_ct_b_b680120c233e6d448eb46a1bc836cece;
    }

    protected float c() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->c()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->c()F");
        float fSafedk_ct_c_eccf2062d99109fbbd4a39745aa33111 = safedk_ct_c_eccf2062d99109fbbd4a39745aa33111();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->c()F");
        return fSafedk_ct_c_eccf2062d99109fbbd4a39745aa33111;
    }

    protected float d() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->d()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->d()F");
        float fSafedk_ct_d_7c07d858bd5990c7a2d344cf72755694 = safedk_ct_d_7c07d858bd5990c7a2d344cf72755694();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->d()F");
        return fSafedk_ct_d_7c07d858bd5990c7a2d344cf72755694;
    }

    protected float e() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->e()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->e()F");
        float fSafedk_ct_e_8c25f6a00f7a53c37da844667ac0f6ea = safedk_ct_e_8c25f6a00f7a53c37da844667ac0f6ea();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->e()F");
        return fSafedk_ct_e_8c25f6a00f7a53c37da844667ac0f6ea;
    }

    protected float f() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->f()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->f()F");
        float fSafedk_ct_f_7a174166bd1faf4e0f8fc4ca0f44a6f7 = safedk_ct_f_7a174166bd1faf4e0f8fc4ca0f44a6f7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->f()F");
        return fSafedk_ct_f_7a174166bd1faf4e0f8fc4ca0f44a6f7;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ct;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ct;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_ct_onDraw_7a1e00b57ba03686539b683e3539ea05(canvas);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ct;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.applovin.impl.adview.ak, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected float safedk_ct_a_6b27bacbd23ec76186dbdd08e233a1de() {
        return this.c * this.g;
    }

    public void safedk_ct_a_80c9ddef6f69ee5417493cb2bcdd6640(int p0) {
        a(p0 / this.c);
    }

    public void safedk_ct_a_c119418e80e92bf4085f9bd3d0e8ac2e(float p0) {
        this.g = p0;
    }

    protected float safedk_ct_b_b680120c233e6d448eb46a1bc836cece() {
        return this.e * this.g;
    }

    protected float safedk_ct_c_eccf2062d99109fbbd4a39745aa33111() {
        return this.f * this.g;
    }

    protected float safedk_ct_d_7c07d858bd5990c7a2d344cf72755694() {
        return a() / 2.0f;
    }

    protected float safedk_ct_e_8c25f6a00f7a53c37da844667ac0f6ea() {
        return this.d * this.g;
    }

    protected float safedk_ct_f_7a174166bd1faf4e0f8fc4ca0f44a6f7() {
        return d() - e();
    }

    protected void safedk_ct_onDraw_7a1e00b57ba03686539b683e3539ea05(Canvas p0) {
        super.onDraw(p0);
        float fD = d();
        Paint paint = new Paint(1);
        paint.setColor(-1);
        p0.drawCircle(fD, fD, fD, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(-16777216);
        p0.drawCircle(fD, fD, f(), paint2);
        Paint paint3 = new Paint(paint);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(c());
        float fB = b();
        float fA = a() - fB;
        p0.drawLine(fB, fB, fA, fA, paint3);
        p0.drawLine(fB, fA, fA, fB, paint3);
    }
}
