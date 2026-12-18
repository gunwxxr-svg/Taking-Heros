package com.chartboost.sdk.impl;

import android.content.Context;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ax extends View {
    private boolean a;

    /* JADX WARN: Illegal instructions before constructor call */
    public ax(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ax;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ax;-><init>(Landroid/content/Context;)V");
    }

    public void a(aw awVar, com.chartboost.sdk.Model.a aVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ax;->a(Lcom/chartboost/sdk/impl/aw;Lcom/chartboost/sdk/Model/a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ax;->a(Lcom/chartboost/sdk/impl/aw;Lcom/chartboost/sdk/Model/a;)V");
            safedk_ax_a_8cabc975305b28a25632bcd77435aa81(awVar, aVar);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ax;->a(Lcom/chartboost/sdk/impl/aw;Lcom/chartboost/sdk/Model/a;)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ax(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ax;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/ax;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = false;
        setFocusable(false);
        setBackgroundColor(-1442840576);
    }

    public void safedk_ax_a_8cabc975305b28a25632bcd77435aa81(aw p0, com.chartboost.sdk.Model.a p1) {
        if (!this.a) {
            p0.a(true, (View) this, p1);
            this.a = true;
        }
    }
}
