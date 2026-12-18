package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class ai extends View {
    private final int A;
    protected Paint a;
    protected Paint b;
    private Paint c;
    private Paint d;
    private RectF e;
    private float f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private int m;
    private String n;
    private String o;
    private float p;
    private String q;
    private float r;
    private final float s;
    private final int t;
    private final int u;
    private final int v;
    private final int w;
    private final int x;
    private final float y;
    private final float z;

    /* JADX WARN: Illegal instructions before constructor call */
    public ai(Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ai(Context context, AttributeSet attributeSet) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ai(Context context, AttributeSet attributeSet, int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ai(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.e = new RectF();
        this.i = 0;
        this.n = "";
        this.o = "";
        this.q = "";
        this.t = Color.rgb(66, 145, 241);
        this.u = Color.rgb(66, 145, 241);
        this.v = Color.rgb(66, 145, 241);
        this.w = 0;
        this.x = 100;
        this.y = aj.b(getResources(), 14.0f);
        this.A = (int) aj.a(getResources(), 100.0f);
        this.s = aj.a(getResources(), 4.0f);
        this.z = aj.b(getResources(), 18.0f);
        b();
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ai(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ai(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ai;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    private int e(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->e(I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->e(I)I");
        int iSafedk_ai_e_1ae13e7e6ec3cdf7484ccc80d3ad0203 = safedk_ai_e_1ae13e7e6ec3cdf7484ccc80d3ad0203(i);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->e(I)I");
        return iSafedk_ai_e_1ae13e7e6ec3cdf7484ccc80d3ad0203;
    }

    private float o() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->o()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->o()F");
        float fSafedk_ai_o_aa9672ece663a4c52032f6da9399feb7 = safedk_ai_o_aa9672ece663a4c52032f6da9399feb7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->o()F");
        return fSafedk_ai_o_aa9672ece663a4c52032f6da9399feb7;
    }

    private int safedk_ai_e_1ae13e7e6ec3cdf7484ccc80d3ad0203(int p0) {
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        if (mode == 1073741824) {
            return size;
        }
        int i = this.A;
        return mode == Integer.MIN_VALUE ? Math.min(i, size) : i;
    }

    private float safedk_ai_o_aa9672ece663a4c52032f6da9399feb7() {
        return (d() / this.j) * 360.0f;
    }

    protected void a() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->a()V");
            safedk_ai_a_17dc1076029450556a2c5590778eb4a3();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->a()V");
        }
    }

    public void a(float f) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->a(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->a(F)V");
            safedk_ai_a_2a4c998eb4696dc5a08822e824667679(f);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->a(F)V");
        }
    }

    public void a(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->a(I)V");
            safedk_ai_a_3a1562f52980ddeef689034925d5e163(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->a(I)V");
        }
    }

    protected void b() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->b()V");
            safedk_ai_b_dfb3dc28efbadb25baf9916260e00913();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->b()V");
        }
    }

    public void b(float f) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->b(F)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->b(F)V");
            safedk_ai_b_cd5c216313fb9397e46d5c0a4184d9d1(f);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->b(F)V");
        }
    }

    public void b(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->b(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->b(I)V");
            safedk_ai_b_0fd46a0d395214d92e4103db15382d62(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->b(I)V");
        }
    }

    public float c() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->c()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->c()F");
        float fSafedk_ai_c_b372a1b6c73469fc5c79450034d4c3be = safedk_ai_c_b372a1b6c73469fc5c79450034d4c3be();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->c()F");
        return fSafedk_ai_c_b372a1b6c73469fc5c79450034d4c3be;
    }

    public void c(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->c(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->c(I)V");
            safedk_ai_c_901f450ec097e18b6fef97b697b3d340(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->c(I)V");
        }
    }

    public int d() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->d()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->d()I");
        int iSafedk_ai_d_b5d563a06cf9a7e07eb24d072dce2ac7 = safedk_ai_d_b5d563a06cf9a7e07eb24d072dce2ac7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->d()I");
        return iSafedk_ai_d_b5d563a06cf9a7e07eb24d072dce2ac7;
    }

    public void d(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->d(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->d(I)V");
            safedk_ai_d_3f9201c9ba086eed077ca9377935b60d(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->d(I)V");
        }
    }

    public int e() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->e()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->e()I");
        int iSafedk_ai_e_62bb55122e5d441c3f82f19bd7749436 = safedk_ai_e_62bb55122e5d441c3f82f19bd7749436();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->e()I");
        return iSafedk_ai_e_62bb55122e5d441c3f82f19bd7749436;
    }

    public float f() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->f()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->f()F");
        float fSafedk_ai_f_b16d63621e879ec080d90ce875cfd8c6 = safedk_ai_f_b16d63621e879ec080d90ce875cfd8c6();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->f()F");
        return fSafedk_ai_f_b16d63621e879ec080d90ce875cfd8c6;
    }

    public int g() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->g()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->g()I");
        int iSafedk_ai_g_613362ae1c78118ad0d54f2044c0667e = safedk_ai_g_613362ae1c78118ad0d54f2044c0667e();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->g()I");
        return iSafedk_ai_g_613362ae1c78118ad0d54f2044c0667e;
    }

    public int h() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->h()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->h()I");
        int iSafedk_ai_h_f605cd6b1dac7c2e04b010c2f07e2399 = safedk_ai_h_f605cd6b1dac7c2e04b010c2f07e2399();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->h()I");
        return iSafedk_ai_h_f605cd6b1dac7c2e04b010c2f07e2399;
    }

    public String i() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->i()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->i()Ljava/lang/String;");
        String strSafedk_ai_i_f7c8c10b38d6b656d5fe03a7ffdf2f94 = safedk_ai_i_f7c8c10b38d6b656d5fe03a7ffdf2f94();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->i()Ljava/lang/String;");
        return strSafedk_ai_i_f7c8c10b38d6b656d5fe03a7ffdf2f94;
    }

    @Override // android.view.View
    public void invalidate() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->invalidate()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.invalidate();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->invalidate()V");
        safedk_ai_invalidate_d9e1f23884dc313c581d8505b69601e7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->invalidate()V");
    }

    public String j() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->j()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->j()Ljava/lang/String;");
        String strSafedk_ai_j_90bafb86f40d937afb78eaff8116f00f = safedk_ai_j_90bafb86f40d937afb78eaff8116f00f();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->j()Ljava/lang/String;");
        return strSafedk_ai_j_90bafb86f40d937afb78eaff8116f00f;
    }

    public int k() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->k()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->k()I");
        int iSafedk_ai_k_038b3a9c623314104d2420ccc2e4e30f = safedk_ai_k_038b3a9c623314104d2420ccc2e4e30f();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->k()I");
        return iSafedk_ai_k_038b3a9c623314104d2420ccc2e4e30f;
    }

    public String l() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->l()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->l()Ljava/lang/String;");
        String strSafedk_ai_l_85d792594d0d8986baed572261059ac7 = safedk_ai_l_85d792594d0d8986baed572261059ac7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->l()Ljava/lang/String;");
        return strSafedk_ai_l_85d792594d0d8986baed572261059ac7;
    }

    public float m() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->m()F");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->m()F");
        float fSafedk_ai_m_ea06d60a50262bef3199f90346af3263 = safedk_ai_m_ea06d60a50262bef3199f90346af3263();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->m()F");
        return fSafedk_ai_m_ea06d60a50262bef3199f90346af3263;
    }

    public int n() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->n()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->n()I");
        int iSafedk_ai_n_70f7cd3cdb2e9f73d38856834476ac59 = safedk_ai_n_70f7cd3cdb2e9f73d38856834476ac59();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->n()I");
        return iSafedk_ai_n_70f7cd3cdb2e9f73d38856834476ac59;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_ai_onDraw_abb88b199a5567d981ea3e7f81438501(canvas);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->onMeasure(II)V");
            safedk_ai_onMeasure_c2f1dad91250d0d0b5ce11fcf7cf73b7(i, i2);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->onRestoreInstanceState(Landroid/os/Parcelable;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->onRestoreInstanceState(Landroid/os/Parcelable;)V");
        safedk_ai_onRestoreInstanceState_97220feab43625c1d89b0674269e5ab6(parcelable);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->onRestoreInstanceState(Landroid/os/Parcelable;)V");
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ai;->onSaveInstanceState()Landroid/os/Parcelable;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onSaveInstanceState();
            return (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ai;->onSaveInstanceState()Landroid/os/Parcelable;");
        Parcelable parcelableSafedk_ai_onSaveInstanceState_5d61242202a930f306f92ad92d832998 = safedk_ai_onSaveInstanceState_5d61242202a930f306f92ad92d832998();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ai;->onSaveInstanceState()Landroid/os/Parcelable;");
        return parcelableSafedk_ai_onSaveInstanceState_5d61242202a930f306f92ad92d832998;
    }

    protected void safedk_ai_a_17dc1076029450556a2c5590778eb4a3() {
        this.a = new TextPaint();
        this.a.setColor(this.g);
        this.a.setTextSize(this.f);
        this.a.setAntiAlias(true);
        this.b = new TextPaint();
        this.b.setColor(this.h);
        this.b.setTextSize(this.p);
        this.b.setAntiAlias(true);
        this.c = new Paint();
        this.c.setColor(this.k);
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setAntiAlias(true);
        this.c.setStrokeWidth(this.l);
        this.d = new Paint();
        this.d.setColor(this.m);
        this.d.setAntiAlias(true);
    }

    public void safedk_ai_a_2a4c998eb4696dc5a08822e824667679(float p0) {
        this.l = p0;
        invalidate();
    }

    public void safedk_ai_a_3a1562f52980ddeef689034925d5e163(int p0) {
        this.i = p0;
        if (this.i > e()) {
            this.i %= e();
        }
        invalidate();
    }

    public void safedk_ai_b_0fd46a0d395214d92e4103db15382d62(int p0) {
        if (p0 > 0) {
            this.j = p0;
            invalidate();
        }
    }

    public void safedk_ai_b_cd5c216313fb9397e46d5c0a4184d9d1(float p0) {
        this.f = p0;
        invalidate();
    }

    protected void safedk_ai_b_dfb3dc28efbadb25baf9916260e00913() {
        this.k = this.t;
        this.g = this.u;
        this.f = this.y;
        b(100);
        a(0);
        this.l = this.s;
        this.m = 0;
        this.p = this.z;
        this.h = this.v;
    }

    public void safedk_ai_c_901f450ec097e18b6fef97b697b3d340(int p0) {
        this.g = p0;
        invalidate();
    }

    public float safedk_ai_c_b372a1b6c73469fc5c79450034d4c3be() {
        return this.l;
    }

    public void safedk_ai_d_3f9201c9ba086eed077ca9377935b60d(int p0) {
        this.k = p0;
        invalidate();
    }

    public int safedk_ai_d_b5d563a06cf9a7e07eb24d072dce2ac7() {
        return this.i;
    }

    public int safedk_ai_e_62bb55122e5d441c3f82f19bd7749436() {
        return this.j;
    }

    public float safedk_ai_f_b16d63621e879ec080d90ce875cfd8c6() {
        return this.f;
    }

    public int safedk_ai_g_613362ae1c78118ad0d54f2044c0667e() {
        return this.g;
    }

    public int safedk_ai_h_f605cd6b1dac7c2e04b010c2f07e2399() {
        return this.k;
    }

    public String safedk_ai_i_f7c8c10b38d6b656d5fe03a7ffdf2f94() {
        return this.o;
    }

    public void safedk_ai_invalidate_d9e1f23884dc313c581d8505b69601e7() {
        a();
        super.invalidate();
    }

    public String safedk_ai_j_90bafb86f40d937afb78eaff8116f00f() {
        return this.n;
    }

    public int safedk_ai_k_038b3a9c623314104d2420ccc2e4e30f() {
        return this.m;
    }

    public String safedk_ai_l_85d792594d0d8986baed572261059ac7() {
        return this.q;
    }

    public float safedk_ai_m_ea06d60a50262bef3199f90346af3263() {
        return this.p;
    }

    public int safedk_ai_n_70f7cd3cdb2e9f73d38856834476ac59() {
        return this.h;
    }

    protected void safedk_ai_onDraw_abb88b199a5567d981ea3e7f81438501(Canvas p0) {
        super.onDraw(p0);
        float f = this.l;
        this.e.set(f, f, getWidth() - f, getHeight() - f);
        p0.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - this.l) + this.l) / 2.0f, this.d);
        p0.drawArc(this.e, 270.0f, -o(), false, this.c);
        String str = this.n + this.i + this.o;
        if (!TextUtils.isEmpty(str)) {
            p0.drawText(str, (getWidth() - this.a.measureText(str)) / 2.0f, (getWidth() - (this.a.descent() + this.a.ascent())) / 2.0f, this.a);
        }
        if (TextUtils.isEmpty(l())) {
            return;
        }
        this.b.setTextSize(this.p);
        p0.drawText(l(), (getWidth() - this.b.measureText(l())) / 2.0f, (getHeight() - this.r) - ((this.a.descent() + this.a.ascent()) / 2.0f), this.b);
    }

    protected void safedk_ai_onMeasure_c2f1dad91250d0d0b5ce11fcf7cf73b7(int p0, int p1) {
        setMeasuredDimension(e(p0), e(p1));
        this.r = getHeight() - ((getHeight() * 3) / 4);
    }

    protected void safedk_ai_onRestoreInstanceState_97220feab43625c1d89b0674269e5ab6(Parcelable p0) {
        if (!(p0 instanceof Bundle)) {
            super.onRestoreInstanceState(p0);
            return;
        }
        Bundle bundle = (Bundle) p0;
        this.g = bundle.getInt("text_color");
        this.f = bundle.getFloat("text_size");
        this.p = bundle.getFloat("inner_bottom_text_size");
        this.q = bundle.getString("inner_bottom_text");
        this.h = bundle.getInt("inner_bottom_text_color");
        this.k = bundle.getInt("finished_stroke_color");
        this.l = bundle.getFloat("finished_stroke_width");
        this.m = bundle.getInt("inner_background_color");
        a();
        b(bundle.getInt("max"));
        a(bundle.getInt("progress"));
        this.n = bundle.getString("prefix");
        this.o = bundle.getString("suffix");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    protected Parcelable safedk_ai_onSaveInstanceState_5d61242202a930f306f92ad92d832998() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", g());
        bundle.putFloat("text_size", f());
        bundle.putFloat("inner_bottom_text_size", m());
        bundle.putFloat("inner_bottom_text_color", n());
        bundle.putString("inner_bottom_text", l());
        bundle.putInt("inner_bottom_text_color", n());
        bundle.putInt("finished_stroke_color", h());
        bundle.putInt("max", e());
        bundle.putInt("progress", d());
        bundle.putString("suffix", i());
        bundle.putString("prefix", j());
        bundle.putFloat("finished_stroke_width", c());
        bundle.putInt("inner_background_color", k());
        return bundle;
    }
}
