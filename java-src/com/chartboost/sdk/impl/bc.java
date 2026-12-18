package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class bc extends RelativeLayout {
    private com.chartboost.sdk.e.a a;
    private ax b;
    private ax c;
    private final com.chartboost.sdk.Model.c d;

    /* JADX WARN: Illegal instructions before constructor call */
    public bc(Context context, com.chartboost.sdk.Model.c cVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/Model/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/Model/c;)V");
    }

    public void a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->a()V");
            safedk_bc_a_877c20d4a4a7b65033f82858b4f61c7d();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->a()V");
        }
    }

    public void b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->b()V");
            safedk_bc_b_1bf56c08091c2f0bc166edd561036192();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->b()V");
        }
    }

    public ax c() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->c()Lcom/chartboost/sdk/impl/ax;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return (ax) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/impl/ax;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->c()Lcom/chartboost/sdk/impl/ax;");
        ax axVarSafedk_bc_c_7611d412fb2f6546fb0d6b96d3b5381b = safedk_bc_c_7611d412fb2f6546fb0d6b96d3b5381b();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->c()Lcom/chartboost/sdk/impl/ax;");
        return axVarSafedk_bc_c_7611d412fb2f6546fb0d6b96d3b5381b;
    }

    public View d() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->d()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->d()Landroid/view/View;");
        View viewSafedk_bc_d_3433352a43dcd106d54a2282f0856368 = safedk_bc_d_3433352a43dcd106d54a2282f0856368();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->d()Landroid/view/View;");
        return viewSafedk_bc_d_3433352a43dcd106d54a2282f0856368;
    }

    public com.chartboost.sdk.Model.c e() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->e()Lcom/chartboost/sdk/Model/c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->e()Lcom/chartboost/sdk/Model/c;");
        com.chartboost.sdk.Model.c cVarSafedk_bc_e_25a492dedbfd5508c91576fa5a8d2fa4 = safedk_bc_e_25a492dedbfd5508c91576fa5a8d2fa4();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->e()Lcom/chartboost/sdk/Model/c;");
        return cVarSafedk_bc_e_25a492dedbfd5508c91576fa5a8d2fa4;
    }

    public boolean f() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->f()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->f()Z");
        boolean zSafedk_bc_f_e27b71fcc7175f40d7aac0724dc05760 = safedk_bc_f_e27b71fcc7175f40d7aac0724dc05760();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->f()Z");
        return zSafedk_bc_f_e27b71fcc7175f40d7aac0724dc05760;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_bc_onTouchEvent_1282df0357898297c155af8ee9445817 = safedk_bc_onTouchEvent_1282df0357898297c155af8ee9445817(ev);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_bc_onTouchEvent_1282df0357898297c155af8ee9445817;
    }

    @Override // android.view.View
    public boolean performClick() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;->performClick()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.performClick();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/bc;->performClick()Z");
        boolean zSafedk_bc_performClick_207d136f31abad3b6c1be1b2221dc694 = safedk_bc_performClick_207d136f31abad3b6c1be1b2221dc694();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/bc;->performClick()Z");
        return zSafedk_bc_performClick_207d136f31abad3b6c1be1b2221dc694;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bc(Context p1, com.chartboost.sdk.Model.c p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/bc;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/Model/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/bc;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/Model/c;)V")) {
            return;
        }
        super(p1);
        this.d = p2;
        if (p2.p.b == 0) {
            this.b = new ax(p1);
            ax axVar = this.b;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (axVar != null) {
                addView(axVar, layoutParams);
            }
            this.c = new ax(p1);
            ax axVar2 = this.c;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            if (axVar2 != null) {
                addView(axVar2, layoutParams2);
            }
            this.c.setVisibility(8);
        }
    }

    public void safedk_bc_a_877c20d4a4a7b65033f82858b4f61c7d() {
        if (this.a == null) {
            this.a = this.d.k();
            if (this.a != null) {
                com.chartboost.sdk.e.a aVar = this.a;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                if (aVar != null) {
                    addView(aVar, layoutParams);
                }
                this.a.a();
            }
        }
    }

    public void safedk_bc_b_1bf56c08091c2f0bc166edd561036192() {
    }

    public boolean safedk_bc_onTouchEvent_1282df0357898297c155af8ee9445817(MotionEvent p0) {
        performClick();
        return true;
    }

    public ax safedk_bc_c_7611d412fb2f6546fb0d6b96d3b5381b() {
        return this.b;
    }

    public View safedk_bc_d_3433352a43dcd106d54a2282f0856368() {
        return this.a;
    }

    public com.chartboost.sdk.Model.c safedk_bc_e_25a492dedbfd5508c91576fa5a8d2fa4() {
        return this.d;
    }

    public boolean safedk_bc_f_e27b71fcc7175f40d7aac0724dc05760() {
        return this.a != null && this.a.getVisibility() == 0;
    }

    public boolean safedk_bc_performClick_207d136f31abad3b6c1be1b2221dc694() {
        super.performClick();
        return true;
    }
}
