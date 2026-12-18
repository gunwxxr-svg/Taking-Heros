package com.tapjoy.internal;

import android.content.Context;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class hr extends an {
    private final gw a;
    private final hs b;
    private af c;

    /* JADX WARN: Illegal instructions before constructor call */
    public hr(Context context, gw gwVar, hs hsVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hr;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, gwVar, hsVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hr;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs;)V");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.an, com.tapjoy.internal.ao, android.view.View
    public final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hr;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hr;->onMeasure(II)V");
            safedk_hr_onMeasure_938caa2d188a4666f7015dccd4b34cb3(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hr;->onMeasure(II)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private hr(Context p1, gw p2, hs p3, StartTimeStats p4) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hr;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/hr;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        this.b = p3;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        if (p3 != null) {
            addView(p3, layoutParams);
        }
        this.c = null;
    }

    protected void safedk_hr_onMeasure_938caa2d188a4666f7015dccd4b34cb3(int p0, int p1) {
        af afVar;
        af afVarA = af.a(getContext());
        if (this.a.a()) {
            if (this.a.b()) {
                if (afVarA.a()) {
                    afVar = af.b;
                } else if (!afVarA.b() && af.b(getContext()).a()) {
                    afVar = af.b;
                } else {
                    afVar = af.c;
                }
                setRotationCount(0);
            } else {
                afVar = af.b;
                if (afVarA.b()) {
                    if (afVarA.c() == 3) {
                        setRotationCount(1);
                    } else {
                        setRotationCount(3);
                    }
                } else {
                    setRotationCount(0);
                }
            }
        } else {
            afVar = af.c;
            if (afVarA.a()) {
                if (afVarA.c() == 3) {
                    setRotationCount(1);
                } else {
                    setRotationCount(1);
                }
            } else {
                setRotationCount(0);
            }
        }
        if (this.c != afVar) {
            this.c = afVar;
            this.b.setLandscape(this.c.b());
        }
        super.onMeasure(p0, p1);
    }
}
