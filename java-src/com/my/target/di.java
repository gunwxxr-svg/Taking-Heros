package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ContainerAdView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class di extends FrameLayout {
    private int aq;
    private int ar;
    private boolean as;
    private int maxWidth;

    /* JADX WARN: Illegal instructions before constructor call */
    public di(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/di;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/di;-><init>(Landroid/content/Context;)V");
    }

    public final void a(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/di;->a(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/di;->a(II)V");
            safedk_di_a_08e099b915bd5a59132aefc389276f25(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/di;->a(II)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/di;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/di;->onMeasure(II)V");
            safedk_di_onMeasure_3ff5aa08f39a91761ff29ce8cf86f595(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/di;->onMeasure(II)V");
        }
    }

    public final void setFlexibleWidth(boolean flexibleWidth) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/di;->setFlexibleWidth(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/di;->setFlexibleWidth(Z)V");
            safedk_di_setFlexibleWidth_527475aa0549b6cce38d9d7b4a29a55c(flexibleWidth);
            startTimeStats.stopMeasure("Lcom/my/target/di;->setFlexibleWidth(Z)V");
        }
    }

    public final void setMaxWidth(int maxWidth) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/di;->setMaxWidth(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/di;->setMaxWidth(I)V");
            safedk_di_setMaxWidth_8107fb354c9bd01cdadd85224f4a4d8a(maxWidth);
            startTimeStats.stopMeasure("Lcom/my/target/di;->setMaxWidth(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private di(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/di;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/di;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    public void safedk_di_setFlexibleWidth_527475aa0549b6cce38d9d7b4a29a55c(boolean p0) {
        this.as = p0;
    }

    public void safedk_di_setMaxWidth_8107fb354c9bd01cdadd85224f4a4d8a(int p0) {
        this.maxWidth = p0;
    }

    public void safedk_di_a_08e099b915bd5a59132aefc389276f25(int p0, int p1) {
        this.aq = p0;
        this.ar = p1;
    }

    protected void safedk_di_onMeasure_3ff5aa08f39a91761ff29ce8cf86f595(int p0, int p1) {
        if (this.aq <= 0 || this.ar <= 0) {
            super.onMeasure(p0, p1);
            return;
        }
        int size = View.MeasureSpec.getSize(p0);
        if (this.as && this.aq < size) {
            if (this.maxWidth > 0) {
                size = Math.min(size, this.maxWidth);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ar, 1073741824));
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.aq, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ar, 1073741824));
    }
}
