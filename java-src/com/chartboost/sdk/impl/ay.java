package com.chartboost.sdk.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class ay extends ImageView {
    protected TextView a;
    private com.chartboost.sdk.Libraries.h b;

    /* JADX WARN: Illegal instructions before constructor call */
    public ay(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ay;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ay;-><init>(Landroid/content/Context;)V");
    }

    protected void a(Canvas canvas) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ay;->a(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ay;->a(Landroid/graphics/Canvas;)V");
            safedk_ay_a_4608c9a1b5fe1fbd7b6d9e42efed3df5(canvas);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ay;->a(Landroid/graphics/Canvas;)V");
        }
    }

    public void a(com.chartboost.sdk.Libraries.h hVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ay;->a(Lcom/chartboost/sdk/Libraries/h;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ay;->a(Lcom/chartboost/sdk/Libraries/h;)V");
            safedk_ay_a_1a05d51f86315ac86d3f8cc472ceb60a(hVar);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ay;->a(Lcom/chartboost/sdk/Libraries/h;)V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ay;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ay;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_ay_onDraw_0cfc2125858707a0dddcde717039b416(canvas);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ay;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap adImage) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ay;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.setImageBitmap(adImage);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ay;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        safedk_ay_setImageBitmap_ff005e644ba2f1629f2f36615abce737(adImage);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ay;->setImageBitmap(Landroid/graphics/Bitmap;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ay(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ay;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/ay;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = null;
        this.a = null;
    }

    public void safedk_ay_a_1a05d51f86315ac86d3f8cc472ceb60a(com.chartboost.sdk.Libraries.h p0) {
        if (p0 != null && p0.d() && this.b != p0) {
            this.b = p0;
            setImageDrawable(new BitmapDrawable(p0.e()));
        }
    }

    public void safedk_ay_setImageBitmap_ff005e644ba2f1629f2f36615abce737(Bitmap p0) {
        this.b = null;
        setImageDrawable(new BitmapDrawable(p0));
    }

    protected void safedk_ay_onDraw_0cfc2125858707a0dddcde717039b416(Canvas p0) {
        super.onDraw(p0);
        a(p0);
    }

    protected void safedk_ay_a_4608c9a1b5fe1fbd7b6d9e42efed3df5(Canvas p0) {
        if (this.a != null) {
            this.a.layout(0, 0, p0.getWidth(), p0.getHeight());
            this.a.setEnabled(isEnabled());
            this.a.setSelected(isSelected());
            if (isFocused()) {
                this.a.requestFocus();
            } else {
                this.a.clearFocus();
            }
            this.a.setPressed(isPressed());
            this.a.draw(p0);
        }
    }
}
