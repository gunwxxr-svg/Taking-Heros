package com.chartboost.sdk.impl;

import android.content.Context;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.chartboost.sdk.Libraries.CBUtility;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z extends RelativeLayout {
    protected v a;
    private aa b;
    private int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public z(Context context, v vVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/z;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, vVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/z;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
    }

    private void a(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/z;->a(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/z;->a(Landroid/content/Context;)V");
            safedk_z_a_c83e911bf64659e302c55c859215ca3a(context);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/z;->a(Landroid/content/Context;)V");
        }
    }

    private void a(boolean z, long j) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/z;->a(ZJ)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/z;->a(ZJ)V");
            safedk_z_a_d4e36d37099d75a5beda5dfa8c3e62b1(z, j);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/z;->a(ZJ)V");
        }
    }

    protected abstract View a();

    public void a(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/z;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/z;->a(I)V");
            safedk_z_a_b7849586288132a541c4f8a9de8394fb(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/z;->a(I)V");
        }
    }

    public void a(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/z;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/z;->a(Z)V");
            safedk_z_a_cec7df92d07cd8f105cfbb0261926197(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/z;->a(Z)V");
        }
    }

    protected abstract int b();

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private z(Context p1, v p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/z;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/z;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        this.c = 1;
        a(p1);
    }

    public void safedk_z_a_b7849586288132a541c4f8a9de8394fb(int p0) {
        this.c = p0;
        RelativeLayout.LayoutParams layoutParams = null;
        setClickable(false);
        int iB = b();
        switch (this.c) {
            case 0:
                layoutParams = new RelativeLayout.LayoutParams(-1, CBUtility.a(iB, getContext()));
                layoutParams.addRule(10);
                this.b.b(1);
                break;
            case 1:
                layoutParams = new RelativeLayout.LayoutParams(-1, CBUtility.a(iB, getContext()));
                layoutParams.addRule(12);
                this.b.b(4);
                break;
            case 2:
                layoutParams = new RelativeLayout.LayoutParams(CBUtility.a(iB, getContext()), -1);
                layoutParams.addRule(9);
                this.b.b(8);
                break;
            case 3:
                layoutParams = new RelativeLayout.LayoutParams(CBUtility.a(iB, getContext()), -1);
                layoutParams.addRule(11);
                this.b.b(2);
                break;
        }
        setLayoutParams(layoutParams);
    }

    private void safedk_z_a_c83e911bf64659e302c55c859215ca3a(Context p0) {
        Context context = getContext();
        setGravity(17);
        this.b = new aa(context);
        this.b.a(-1);
        this.b.setBackgroundColor(-855638017);
        aa aaVar = this.b;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (aaVar != null) {
            addView(aaVar, layoutParams);
        }
        View viewA = a();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if (viewA != null) {
            addView(viewA, layoutParams2);
        }
    }

    public void safedk_z_a_cec7df92d07cd8f105cfbb0261926197(boolean p0) {
        a(p0, 500L);
    }

    private void safedk_z_a_d4e36d37099d75a5beda5dfa8c3e62b1(final boolean p0, long p1) {
        TranslateAnimation translateAnimation;
        this.a.C = p0;
        if (!p0 || getVisibility() != 0) {
            if (p0 || getVisibility() != 8) {
                Runnable runnable = new Runnable() { // from class: com.chartboost.sdk.impl.z.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!p0) {
                            z.this.setVisibility(8);
                            z.this.clearAnimation();
                        }
                        synchronized (z.this.a.g) {
                            z.this.a.g.remove(z.this);
                        }
                    }
                };
                if (p0) {
                    setVisibility(0);
                }
                float fA = CBUtility.a(b(), getContext());
                switch (this.c) {
                    case 0:
                        translateAnimation = new TranslateAnimation(0.0f, 0.0f, p0 ? -fA : 0.0f, p0 ? 0.0f : -fA);
                        break;
                    case 1:
                        float f = p0 ? fA : 0.0f;
                        if (p0) {
                            fA = 0.0f;
                        }
                        translateAnimation = new TranslateAnimation(0.0f, 0.0f, f, fA);
                        break;
                    case 2:
                        translateAnimation = new TranslateAnimation(p0 ? -fA : 0.0f, p0 ? 0.0f : -fA, 0.0f, 0.0f);
                        break;
                    case 3:
                        float f2 = p0 ? fA : 0.0f;
                        if (p0) {
                            fA = 0.0f;
                        }
                        translateAnimation = new TranslateAnimation(f2, fA, 0.0f, 0.0f);
                        break;
                    default:
                        translateAnimation = null;
                        break;
                }
                translateAnimation.setDuration(p1);
                translateAnimation.setFillAfter(!p0);
                startAnimation(translateAnimation);
                synchronized (this.a.g) {
                    this.a.g.put(this, runnable);
                }
                this.a.a.postDelayed(runnable, p1);
            }
        }
    }
}
