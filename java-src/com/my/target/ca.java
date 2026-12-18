package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.support.annotation.NonNull;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: StarsRatingView.java */
/* JADX INFO: loaded from: classes4.dex */
public class ca extends View {
    private float hP;

    @NonNull
    private final bs iV;
    private int iW;

    /* JADX WARN: Illegal instructions before constructor call */
    public ca(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ca;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ca;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_ca_onDraw_d5769a7e24547fd49947426a2c73f39d(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/ca;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ca;->onMeasure(II)V");
            safedk_ca_onMeasure_33074ee5a8d4322f3b0444e992534228(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/ca;->onMeasure(II)V");
        }
    }

    public void setRating(double rating) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;->setRating(D)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ca;->setRating(D)V");
            safedk_ca_setRating_40cb8565e2a3ae846b2be781d984defa(rating);
            startTimeStats.stopMeasure("Lcom/my/target/ca;->setRating(D)V");
        }
    }

    public void setRating(float rating) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;->setRating(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ca;->setRating(F)V");
            safedk_ca_setRating_f2b67cbfa652a339be3db58b30c7eff6(rating);
            startTimeStats.stopMeasure("Lcom/my/target/ca;->setRating(F)V");
        }
    }

    public void setStarSize(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;->setStarSize(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ca;->setStarSize(I)V");
            safedk_ca_setStarSize_66cfcdf810848919dd391509710dd9f1(i);
            startTimeStats.stopMeasure("Lcom/my/target/ca;->setStarSize(I)V");
        }
    }

    public void setStarsPadding(float padding) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;->setStarsPadding(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ca;->setStarsPadding(F)V");
            safedk_ca_setStarsPadding_fa7bf96adc81e1bbe0d8541ae1c3bc01(padding);
            startTimeStats.stopMeasure("Lcom/my/target/ca;->setStarsPadding(F)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ca(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ca;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ca;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.iV = new bs();
        }
    }

    public void safedk_ca_setStarSize_66cfcdf810848919dd391509710dd9f1(int p0) {
        this.iW = p0;
        this.iV.setStarSize(p0);
    }

    public void safedk_ca_setRating_f2b67cbfa652a339be3db58b30c7eff6(float p0) {
        setContentDescription(Float.toString(p0));
        this.iV.setRating(p0);
    }

    public void safedk_ca_setRating_40cb8565e2a3ae846b2be781d984defa(double p0) {
        setRating((float) p0);
    }

    public void safedk_ca_setStarsPadding_fa7bf96adc81e1bbe0d8541ae1c3bc01(float p0) {
        this.iV.setStarsPadding(p0);
        this.hP = p0;
    }

    protected void safedk_ca_onMeasure_33074ee5a8d4322f3b0444e992534228(int p0, int p1) {
        int size;
        if (this.iW > 0) {
            size = this.iW;
        } else {
            size = View.MeasureSpec.getSize(p1);
            this.iV.setStarSize(size);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size * 5) + (this.hP * 4.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE));
    }

    protected void safedk_ca_onDraw_d5769a7e24547fd49947426a2c73f39d(Canvas p0) {
        super.onDraw(p0);
        this.iV.draw(p0);
    }
}
