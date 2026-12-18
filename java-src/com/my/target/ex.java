package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: PageDotsView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ex extends LinearLayout {

    @Nullable
    private Bitmap dF;

    @Nullable
    private Bitmap dG;

    @Nullable
    private ImageView[] dH;
    private int dI;
    private boolean dJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public ex(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ex;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ex;-><init>(Landroid/content/Context;)V");
    }

    public final void a(int i, int i2, int i3) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ex;->a(III)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ex;->a(III)V");
            safedk_ex_a_8b1664bed94a52cd49eb5308a30638cb(i, i2, i3);
            startTimeStats.stopMeasure("Lcom/my/target/ex;->a(III)V");
        }
    }

    public final void g(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ex;->g(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ex;->g(I)V");
            safedk_ex_g_63be217d9aed60801678364182691377(i);
            startTimeStats.stopMeasure("Lcom/my/target/ex;->g(I)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ex(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ex;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ex;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    public void safedk_ex_a_8b1664bed94a52cd49eb5308a30638cb(int p0, int p1, int p2) {
        cm cmVarX = cm.x(getContext());
        this.dF = com.my.target.core.resources.b.b(cmVarX.n(12), p2);
        this.dG = com.my.target.core.resources.b.b(cmVarX.n(12), p1);
        this.dH = new ImageView[p0];
        for (int i = 0; i < p0; i++) {
            this.dH[i] = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(cmVarX.n(5), cmVarX.n(5), cmVarX.n(5), cmVarX.n(5));
            this.dH[i].setLayoutParams(layoutParams);
            this.dH[i].setImageBitmap(this.dG);
            ImageView imageView = this.dH[i];
            if (imageView != null) {
                addView(imageView);
            }
        }
        this.dJ = true;
    }

    public void safedk_ex_g_63be217d9aed60801678364182691377(int p0) {
        if (this.dJ && this.dH != null && p0 >= 0 && p0 < this.dH.length && this.dI < this.dH.length) {
            this.dH[this.dI].setImageBitmap(this.dG);
            this.dH[p0].setImageBitmap(this.dF);
            this.dI = p0;
        }
    }
}
