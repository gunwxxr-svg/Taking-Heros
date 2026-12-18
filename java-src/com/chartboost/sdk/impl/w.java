package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chartboost.sdk.Libraries.CBUtility;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class w extends z {
    private LinearLayout b;
    private ay c;
    private TextView d;

    /* JADX WARN: Illegal instructions before constructor call */
    public w(Context context, v vVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/w;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, vVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/w;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
    }

    @Override // com.chartboost.sdk.impl.z
    protected View a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/w;->a()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/w;->a()Landroid/view/View;");
        View viewSafedk_w_a_8780c3f01499b77cbd6a70228e57bcdf = safedk_w_a_8780c3f01499b77cbd6a70228e57bcdf();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/w;->a()Landroid/view/View;");
        return viewSafedk_w_a_8780c3f01499b77cbd6a70228e57bcdf;
    }

    public void a(com.chartboost.sdk.Libraries.h hVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/w;->a(Lcom/chartboost/sdk/Libraries/h;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/w;->a(Lcom/chartboost/sdk/Libraries/h;)V");
            safedk_w_a_fa70341a5ba074ee2c9966970d1d3467(hVar);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/w;->a(Lcom/chartboost/sdk/Libraries/h;)V");
        }
    }

    public void a(String str) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/w;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/w;->a(Ljava/lang/String;)V");
            safedk_w_a_5580eec3511d4ae113e0ea55ae89c8a0(str);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/w;->a(Ljava/lang/String;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.z
    protected int b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/w;->b()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/w;->b()I");
        int iSafedk_w_b_04bd9d910496e54f6f7d7a2d7c66f077 = safedk_w_b_04bd9d910496e54f6f7d7a2d7c66f077();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/w;->b()I");
        return iSafedk_w_b_04bd9d910496e54f6f7d7a2d7c66f077;
    }

    @Override // com.chartboost.sdk.impl.z, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private w(Context p1, v p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/w;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/w;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
            super(p1, p2);
        }
    }

    protected View safedk_w_a_8780c3f01499b77cbd6a70228e57bcdf() {
        Context context = getContext();
        int iRound = Math.round(getContext().getResources().getDisplayMetrics().density * 8.0f);
        this.b = new LinearLayout(context);
        this.b.setOrientation(0);
        this.b.setGravity(17);
        int iA = CBUtility.a(36, context);
        this.c = new ay(context);
        this.c.setPadding(iRound, iRound, iRound, iRound);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA, iA);
        this.c.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.d = new TextView(context);
        this.d.setPadding(iRound / 2, iRound, iRound, iRound);
        this.d.setTextColor(-15264491);
        this.d.setTextSize(2, 16.0f);
        this.d.setTypeface(null, 1);
        this.d.setGravity(17);
        LinearLayout linearLayout = this.b;
        ay ayVar = this.c;
        if (ayVar != null) {
            linearLayout.addView(ayVar, layoutParams);
        }
        LinearLayout linearLayout2 = this.b;
        TextView textView = this.d;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        if (textView != null) {
            linearLayout2.addView(textView, layoutParams2);
        }
        return this.b;
    }

    public void safedk_w_a_fa70341a5ba074ee2c9966970d1d3467(com.chartboost.sdk.Libraries.h p0) {
        this.c.a(p0);
        this.c.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public void safedk_w_a_5580eec3511d4ae113e0ea55ae89c8a0(String p0) {
        this.d.setText(p0);
    }

    protected int safedk_w_b_04bd9d910496e54f6f7d7a2d7c66f077() {
        return 48;
    }
}
