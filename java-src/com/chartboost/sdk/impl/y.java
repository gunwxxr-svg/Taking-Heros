package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class y extends LinearLayout {
    final v a;
    final az b;
    private LinearLayout c;
    private ay d;
    private TextView e;
    private int f;

    /* JADX WARN: Illegal instructions before constructor call */
    public y(Context context, v vVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, vVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/y;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
    }

    public void a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/y;->a()V");
            safedk_y_a_35d96cb19531bfda544ab714f6d01324();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/y;->a()V");
        }
    }

    public void a(String str, int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y;->a(Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/y;->a(Ljava/lang/String;I)V");
            safedk_y_a_af22aba0fe8cf21a262c73893ca4ea2a(str, i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/y;->a(Ljava/lang/String;I)V");
        }
    }

    public void a(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/y;->a(Z)V");
            safedk_y_a_e547af7bffc9f60b5569427bd0aa1518(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/y;->a(Z)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private y(Context p1, v p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/y;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
            return;
        }
        super(p1);
        this.f = Integer.MIN_VALUE;
        this.a = p2;
        int iRound = Math.round(p1.getResources().getDisplayMetrics().density * 8.0f);
        setOrientation(1);
        setGravity(17);
        this.c = new LinearLayout(p1);
        this.c.setGravity(17);
        this.c.setOrientation(0);
        this.c.setPadding(iRound, iRound, iRound, iRound);
        this.d = new ay(p1);
        this.d.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.d.setPadding(0, 0, iRound, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        p2.a(layoutParams, p2.H, 1.0f);
        this.e = new TextView(getContext());
        this.e.setTextColor(-1);
        this.e.setTypeface(null, 1);
        this.e.setGravity(17);
        this.e.setTextSize(2, com.chartboost.sdk.e.a(p1) ? 26.0f : 16.0f);
        LinearLayout linearLayout = this.c;
        ay ayVar = this.d;
        if (ayVar != null) {
            linearLayout.addView(ayVar, layoutParams);
        }
        LinearLayout linearLayout2 = this.c;
        TextView textView = this.e;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        if (textView != null) {
            linearLayout2.addView(textView, layoutParams2);
        }
        this.b = new AnonymousClass1(this, getContext());
        this.b.setContentDescription("CBWatch");
        this.b.setPadding(0, 0, 0, iRound);
        this.b.a(ImageView.ScaleType.FIT_CENTER);
        this.b.setPadding(iRound, iRound, iRound, iRound);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        p2.a(layoutParams3, p2.G, 1.0f);
        this.d.a(p2.H);
        this.b.a(p2.G);
        LinearLayout linearLayout3 = this.c;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        if (linearLayout3 != null) {
            addView(linearLayout3, layoutParams4);
        }
        az azVar = this.b;
        if (azVar != null) {
            addView(azVar, layoutParams3);
        }
        a();
    }

    /* JADX INFO: renamed from: com.chartboost.sdk.impl.y$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    class AnonymousClass1 extends az {
        final /* synthetic */ y a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(y yVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y$1;-><init>(Lcom/chartboost/sdk/impl/y;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(yVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/y$1;-><init>(Lcom/chartboost/sdk/impl/y;Landroid/content/Context;)V");
        }

        @Override // com.chartboost.sdk.impl.az
        protected void a(MotionEvent motionEvent) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y$1;->a(Landroid/view/MotionEvent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/y$1;->a(Landroid/view/MotionEvent;)V");
                safedk_y$1_a_6fcc2e02c0f679bdf270089baca32715(motionEvent);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/y$1;->a(Landroid/view/MotionEvent;)V");
            }
        }

        @Override // com.chartboost.sdk.impl.az, android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AnonymousClass1(y p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/y$1;-><init>(Lcom/chartboost/sdk/impl/y;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/y$1;-><init>(Lcom/chartboost/sdk/impl/y;Landroid/content/Context;)V")) {
                this.a = p1;
                super(p2);
            } else {
                this.a = p1;
            }
        }

        protected void safedk_y$1_a_6fcc2e02c0f679bdf270089baca32715(MotionEvent p0) {
            this.a.b.setEnabled(false);
            this.a.a.e().g();
        }
    }

    public void safedk_y_a_e547af7bffc9f60b5569427bd0aa1518(boolean p0) {
        setBackgroundColor(p0 ? -16777216 : this.f);
    }

    public void safedk_y_a_af22aba0fe8cf21a262c73893ca4ea2a(String p0, int p1) {
        this.e.setText(p0);
        this.f = p1;
        a(this.a.s());
    }

    public void safedk_y_a_35d96cb19531bfda544ab714f6d01324() {
        a(this.a.s());
    }
}
