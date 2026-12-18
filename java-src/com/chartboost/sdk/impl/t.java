package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.view.GravityCompat;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class t extends z {
    private LinearLayout b;
    private LinearLayout c;
    private ay d;
    private az e;
    private TextView f;
    private TextView g;

    /* JADX WARN: Illegal instructions before constructor call */
    public t(Context context, v vVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, vVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/t;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
    }

    @Override // com.chartboost.sdk.impl.z
    protected View a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t;->a()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/t;->a()Landroid/view/View;");
        View viewSafedk_t_a_67b621d3d6525f6f40c03393af419401 = safedk_t_a_67b621d3d6525f6f40c03393af419401();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/t;->a()Landroid/view/View;");
        return viewSafedk_t_a_67b621d3d6525f6f40c03393af419401;
    }

    public void a(String str, String str2) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t;->a(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/t;->a(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_t_a_d1e88e924ce9405dea336627349e4e5b(str, str2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/t;->a(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // com.chartboost.sdk.impl.z
    protected int b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t;->b()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/t;->b()I");
        int iSafedk_t_b_1f78db652ae1b8054ef5d339b2d4785b = safedk_t_b_1f78db652ae1b8054ef5d339b2d4785b();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/t;->b()I");
        return iSafedk_t_b_1f78db652ae1b8054ef5d339b2d4785b;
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
    private t(Context p1, v p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/t;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
            super(p1, p2);
        }
    }

    protected View safedk_t_a_67b621d3d6525f6f40c03393af419401() {
        Context context = getContext();
        int iRound = Math.round(getContext().getResources().getDisplayMetrics().density * 6.0f);
        this.b = new LinearLayout(context);
        this.b.setOrientation(0);
        this.b.setGravity(17);
        this.c = new LinearLayout(context);
        this.c.setOrientation(1);
        this.c.setGravity(8388627);
        this.d = new ay(context);
        this.d.setPadding(iRound, iRound, iRound, iRound);
        if (this.a.J.d()) {
            this.d.a(this.a.J);
        }
        this.e = new AnonymousClass1(this, context);
        this.e.setPadding(iRound, iRound, iRound, iRound);
        if (this.a.K.d()) {
            this.e.a(this.a.K);
        }
        this.f = new TextView(getContext());
        this.f.setTextColor(-15264491);
        this.f.setTypeface(null, 1);
        this.f.setGravity(GravityCompat.START);
        this.f.setPadding(iRound, iRound, iRound, iRound / 2);
        this.g = new TextView(getContext());
        this.g.setTextColor(-15264491);
        this.g.setTypeface(null, 1);
        this.g.setGravity(GravityCompat.START);
        this.g.setPadding(iRound, 0, iRound, iRound);
        this.f.setTextSize(2, 14.0f);
        this.g.setTextSize(2, 11.0f);
        LinearLayout linearLayout = this.c;
        TextView textView = this.f;
        if (textView != null) {
            linearLayout.addView(textView);
        }
        LinearLayout linearLayout2 = this.c;
        TextView textView2 = this.g;
        if (textView2 != null) {
            linearLayout2.addView(textView2);
        }
        LinearLayout linearLayout3 = this.b;
        ay ayVar = this.d;
        if (ayVar != null) {
            linearLayout3.addView(ayVar);
        }
        LinearLayout linearLayout4 = this.b;
        LinearLayout linearLayout5 = this.c;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        if (linearLayout5 != null) {
            linearLayout4.addView(linearLayout5, layoutParams);
        }
        LinearLayout linearLayout6 = this.b;
        az azVar = this.e;
        if (azVar != null) {
            linearLayout6.addView(azVar);
        }
        return this.b;
    }

    /* JADX INFO: renamed from: com.chartboost.sdk.impl.t$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass1 extends az {
        final /* synthetic */ t a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(t tVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t$1;-><init>(Lcom/chartboost/sdk/impl/t;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(tVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/t$1;-><init>(Lcom/chartboost/sdk/impl/t;Landroid/content/Context;)V");
        }

        @Override // com.chartboost.sdk.impl.az
        protected void a(MotionEvent motionEvent) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t$1;->a(Landroid/view/MotionEvent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/t$1;->a(Landroid/view/MotionEvent;)V");
                safedk_t$1_a_628014189cd64c94b55bbf2328778a64(motionEvent);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/t$1;->a(Landroid/view/MotionEvent;)V");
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
        private AnonymousClass1(t p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/t$1;-><init>(Lcom/chartboost/sdk/impl/t;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/t$1;-><init>(Lcom/chartboost/sdk/impl/t;Landroid/content/Context;)V")) {
                this.a = p1;
                super(p2);
            } else {
                this.a = p1;
            }
        }

        protected void safedk_t$1_a_628014189cd64c94b55bbf2328778a64(MotionEvent p0) {
            this.a.a.e().b(p0.getX(), p0.getY(), super.getWidth(), super.getHeight());
        }
    }

    public void safedk_t_a_d1e88e924ce9405dea336627349e4e5b(String p0, String p1) {
        this.f.setText(p0);
        this.g.setText(p1);
    }

    protected int safedk_t_b_1f78db652ae1b8054ef5d339b2d4785b() {
        return 72;
    }
}
