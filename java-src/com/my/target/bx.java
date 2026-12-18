package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FitBitmapImageView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class bx extends ImageView {

    @Nullable
    private Bitmap iq;
    private int is;
    private int it;
    private int maxHeight;
    private int maxWidth;

    /* JADX WARN: Illegal instructions before constructor call */
    public bx(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bx;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bx(Context context, AttributeSet attributeSet) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bx(Context context, AttributeSet attributeSet, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->onMeasure(II)V");
            safedk_bx_onMeasure_d82e618ab79178734afe0a93d394d1b7(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/bx;->onMeasure(II)V");
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bm) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setImageBitmap(bm);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        safedk_bx_setImageBitmap_6e166ba27b0926b0bc4edf13b6556cae(bm);
        startTimeStats.stopMeasure("Lcom/my/target/bx;->setImageBitmap(Landroid/graphics/Bitmap;)V");
    }

    public void setImageData(@NonNull ImageData imageData) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->setImageData(Lcom/my/target/common/models/ImageData;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->setImageData(Lcom/my/target/common/models/ImageData;)V");
            safedk_bx_setImageData_c8a1521fb1d60e163123fb1c4092ef6f(imageData);
            startTimeStats.stopMeasure("Lcom/my/target/bx;->setImageData(Lcom/my/target/common/models/ImageData;)V");
        }
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int maxHeight) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->setMaxHeight(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setMaxHeight(maxHeight);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->setMaxHeight(I)V");
        safedk_bx_setMaxHeight_b04ceef1cfc0e3cbb9a6c703d68d453c(maxHeight);
        startTimeStats.stopMeasure("Lcom/my/target/bx;->setMaxHeight(I)V");
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int maxWidth) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->setMaxWidth(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setMaxWidth(maxWidth);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->setMaxWidth(I)V");
        safedk_bx_setMaxWidth_f9151f8b573bed4f4862d7432897db40(maxWidth);
        startTimeStats.stopMeasure("Lcom/my/target/bx;->setMaxWidth(I)V");
    }

    public void setPlaceholderHeight(int placeholderHeight) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->setPlaceholderHeight(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->setPlaceholderHeight(I)V");
            safedk_bx_setPlaceholderHeight_c24f977a2e219f477888d23eb714fce9(placeholderHeight);
            startTimeStats.stopMeasure("Lcom/my/target/bx;->setPlaceholderHeight(I)V");
        }
    }

    public void setPlaceholderWidth(int placeholderWidth) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;->setPlaceholderWidth(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bx;->setPlaceholderWidth(I)V");
            safedk_bx_setPlaceholderWidth_7a00861d1c3b5b45b5b22de73ffedf72(placeholderWidth);
            startTimeStats.stopMeasure("Lcom/my/target/bx;->setPlaceholderWidth(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bx(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bx;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bx(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bx(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bx;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public void safedk_bx_setImageData_c8a1521fb1d60e163123fb1c4092ef6f(ImageData p0) {
        this.it = p0.getHeight();
        this.is = p0.getWidth();
        setImageBitmap(p0.getBitmap());
    }

    public void safedk_bx_setImageBitmap_6e166ba27b0926b0bc4edf13b6556cae(Bitmap p0) {
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setAdjustViewBounds(true);
        this.iq = p0;
        super.setImageBitmap(p0);
    }

    public void safedk_bx_setPlaceholderHeight_c24f977a2e219f477888d23eb714fce9(int p0) {
        this.it = p0;
    }

    public void safedk_bx_setPlaceholderWidth_7a00861d1c3b5b45b5b22de73ffedf72(int p0) {
        this.is = p0;
    }

    public void safedk_bx_setMaxWidth_f9151f8b573bed4f4862d7432897db40(int p0) {
        this.maxWidth = p0;
    }

    public void safedk_bx_setMaxHeight_b04ceef1cfc0e3cbb9a6c703d68d453c(int p0) {
        this.maxHeight = p0;
    }

    protected void safedk_bx_onMeasure_d82e618ab79178734afe0a93d394d1b7(int p0, int p1) {
        int width;
        int height;
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        if (this.it != 0 && this.is != 0) {
            width = this.is;
            height = this.it;
        } else if (this.iq != null) {
            width = this.iq.getWidth();
            height = this.iq.getHeight();
        } else {
            super.onMeasure(p0, p1);
            return;
        }
        if (width == 0 || height == 0) {
            super.onMeasure(p0, p1);
            return;
        }
        float f = width / height;
        if (this.maxHeight > 0) {
            size2 = Math.min(this.maxHeight, size2);
        }
        if (this.maxWidth > 0) {
            size = Math.min(this.maxWidth, size);
        }
        float f2 = size / width;
        if (Math.min(f2, size2 / height) == f2 && f > 0.0f) {
            size2 = (int) (size / f);
        } else {
            size = (int) (size2 * f);
        }
        setMeasuredDimension(size, size2);
    }
}
