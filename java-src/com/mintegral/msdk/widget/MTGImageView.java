package com.mintegral.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class MTGImageView extends ImageView {
    private Bitmap a;

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGImageView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGImageView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGImageView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/widget/MTGImageView;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_MTGImageView_onDraw_2b74e129dc9f290320c671e04c5d0470(canvas);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/widget/MTGImageView;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.setImageBitmap(bitmap);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/widget/MTGImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        safedk_MTGImageView_setImageBitmap_880285518d1b38dbd75d8d6521f517d2(bitmap);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/widget/MTGImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGImageView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.a = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGImageView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            this.a = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGImageView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/widget/MTGImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.a = null;
        }
    }

    protected void safedk_MTGImageView_onDraw_2b74e129dc9f290320c671e04c5d0470(Canvas p0) {
        if (this.a != null && this.a.isRecycled()) {
            h.d("mtg-widget-imageview", "onDraw bitmap recycled");
        } else {
            super.onDraw(p0);
        }
    }

    public void safedk_MTGImageView_setImageBitmap_880285518d1b38dbd75d8d6521f517d2(Bitmap p0) {
        this.a = p0;
        if (p0 != null && p0.isRecycled()) {
            this.a = null;
            super.setImageBitmap(null);
            h.d("mtg-widget-imageview", "setImageBitmap recycled");
            return;
        }
        super.setImageBitmap(p0);
    }
}
