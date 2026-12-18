package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CacheImageView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class bv extends ImageView {

    @NonNull
    private final Paint in;

    @NonNull
    private final Rect io;

    @Nullable
    private GradientDrawable ip;

    @Nullable
    private Bitmap iq;

    @Nullable
    private Rect ir;
    private int is;
    private int it;

    /* JADX WARN: Illegal instructions before constructor call */
    public bv(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bv;-><init>(Landroid/content/Context;)V");
    }

    public void a(@Nullable Bitmap bitmap, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->a(Landroid/graphics/Bitmap;Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->a(Landroid/graphics/Bitmap;Z)V");
            safedk_bv_a_87ca00e632cb7e3b96698049616fd6e1(bitmap, z);
            startTimeStats.stopMeasure("Lcom/my/target/bv;->a(Landroid/graphics/Bitmap;Z)V");
        }
    }

    public void c(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->c(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->c(II)V");
            safedk_bv_c_bce7038e89828f6507776c24f881ec92(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/bv;->c(II)V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_bv_onDraw_b115ec888a464dc18da81fd8611949ee(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/bv;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onLayout(changed, left, top, right, bottom);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->onLayout(ZIIII)V");
        safedk_bv_onLayout_9f135081d3cb0c882b376687893626a2(changed, left, top, right, bottom);
        startTimeStats.stopMeasure("Lcom/my/target/bv;->onLayout(ZIIII)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->onMeasure(II)V");
            safedk_bv_onMeasure_82ab582ae1c94ba75addba76f9ad0dc1(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/bv;->onMeasure(II)V");
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(@Nullable Bitmap bitmap) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setImageBitmap(bitmap);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        safedk_bv_setImageBitmap_5f0e3c0e73ce1b5b62050347422b8302(bitmap);
        startTimeStats.stopMeasure("Lcom/my/target/bv;->setImageBitmap(Landroid/graphics/Bitmap;)V");
    }

    public void setImageData(@Nullable ImageData imageData) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setImageData(Lcom/my/target/common/models/ImageData;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setImageData(Lcom/my/target/common/models/ImageData;)V");
            safedk_bv_setImageData_fee3b4f461b02792c3b8769e951fa3ef(imageData);
            startTimeStats.stopMeasure("Lcom/my/target/bv;->setImageData(Lcom/my/target/common/models/ImageData;)V");
        }
    }

    @Override // android.widget.ImageView
    public final void setImageDrawable(@Nullable Drawable drawable) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setImageDrawable(drawable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V");
        safedk_bv_setImageDrawable_14ba3a15dcc2c361c41549190139759c(drawable);
        startTimeStats.stopMeasure("Lcom/my/target/bv;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V");
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setImageResource(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setImageResource(resId);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setImageResource(I)V");
        safedk_bv_setImageResource_5267f1ced5b4dc2748018d68b98717fd(resId);
        startTimeStats.stopMeasure("Lcom/my/target/bv;->setImageResource(I)V");
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri uri) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setImageURI(Landroid/net/Uri;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setImageURI(uri);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setImageURI(Landroid/net/Uri;)V");
        safedk_bv_setImageURI_98141d0c99e58757803035a979b5d461(uri);
        startTimeStats.stopMeasure("Lcom/my/target/bv;->setImageURI(Landroid/net/Uri;)V");
    }

    public void setPlaceholderHeight(int placeholderHeight) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setPlaceholderHeight(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setPlaceholderHeight(I)V");
            safedk_bv_setPlaceholderHeight_36b6bf0815a5842acc0810765276f139(placeholderHeight);
            startTimeStats.stopMeasure("Lcom/my/target/bv;->setPlaceholderHeight(I)V");
        }
    }

    public void setPlaceholderWidth(int placeholderWidth) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;->setPlaceholderWidth(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bv;->setPlaceholderWidth(I)V");
            safedk_bv_setPlaceholderWidth_c4a7e8227f6083331f8abb8f33848174(placeholderWidth);
            startTimeStats.stopMeasure("Lcom/my/target/bv;->setPlaceholderWidth(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bv(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bv;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bv;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.in = new Paint();
        this.in.setFilterBitmap(true);
        this.io = new Rect();
    }

    public void safedk_bv_setImageData_fee3b4f461b02792c3b8769e951fa3ef(ImageData p0) {
        if (p0 == null) {
            setImageBitmap(null);
        } else {
            setImageBitmap(p0.getBitmap());
        }
    }

    public void safedk_bv_setImageDrawable_14ba3a15dcc2c361c41549190139759c(Drawable p0) {
        g.c("Unable to set custom image drawable to generated view");
    }

    public void safedk_bv_setImageResource_5267f1ced5b4dc2748018d68b98717fd(int p0) {
        g.c("Unable to set custom image resource to generated view");
    }

    public void safedk_bv_setImageURI_98141d0c99e58757803035a979b5d461(Uri p0) {
        g.c("Unable to set custom image uri to generated view");
    }

    public void safedk_bv_a_87ca00e632cb7e3b96698049616fd6e1(Bitmap p0, boolean p1) {
        if (p1) {
            setAlpha(0.0f);
            setImageBitmap(p0);
            animate().alpha(1.0f).setDuration(300L);
            return;
        }
        setImageBitmap(p0);
    }

    public void safedk_bv_setImageBitmap_5f0e3c0e73ce1b5b62050347422b8302(Bitmap p0) {
        this.iq = p0;
        if (p0 != null) {
            setBackgroundColor(0);
            this.ir = new Rect(0, 0, p0.getWidth(), p0.getHeight());
        }
        requestLayout();
        invalidate();
    }

    public void safedk_bv_c_bce7038e89828f6507776c24f881ec92(int p0, int p1) {
        if (this.ip == null) {
            this.ip = new GradientDrawable();
        }
        this.ip.setStroke(p0, p1);
        invalidate();
    }

    public void safedk_bv_setPlaceholderWidth_c4a7e8227f6083331f8abb8f33848174(int p0) {
        this.is = p0;
    }

    public void safedk_bv_setPlaceholderHeight_36b6bf0815a5842acc0810765276f139(int p0) {
        this.it = p0;
    }

    protected void safedk_bv_onMeasure_82ab582ae1c94ba75addba76f9ad0dc1(int p0, int p1) {
        int width;
        int height;
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        int mode2 = View.MeasureSpec.getMode(p1);
        int size2 = View.MeasureSpec.getSize(p1);
        int i = mode == 0 ? Integer.MIN_VALUE : mode;
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        if (this.iq != null) {
            width = this.iq.getWidth();
            height = this.iq.getHeight();
        } else if (this.it != 0 && this.is != 0) {
            width = this.is;
            height = this.it;
        } else {
            super.onMeasure(p0, p1);
            return;
        }
        float f = height != 0 ? width / height : 0.0f;
        float f2 = size2 != 0 ? size / size2 : 0.0f;
        if (i == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (i == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            if (f < f2) {
                int iMin = Math.min(height, size2);
                setMeasuredDimension(Math.round(iMin * f), iMin);
                return;
            } else {
                int iMin2 = Math.min(width, size2);
                setMeasuredDimension(iMin2, Math.round(iMin2 / f));
                return;
            }
        }
        if (i == Integer.MIN_VALUE && mode2 == 1073741824) {
            setMeasuredDimension(Math.round(size2 * f), size2);
        } else if (i == 1073741824 && mode2 == Integer.MIN_VALUE) {
            setMeasuredDimension(size, Math.round(size / f));
        }
    }

    protected void safedk_bv_onLayout_9f135081d3cb0c882b376687893626a2(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
        if (this.ip != null) {
            this.ip.setBounds(getPaddingLeft(), getPaddingTop(), getWidth(), getHeight());
        }
        this.io.left = getPaddingLeft();
        this.io.top = getPaddingTop();
        this.io.right = getWidth() - getPaddingRight();
        this.io.bottom = getHeight() - getPaddingBottom();
    }

    protected void safedk_bv_onDraw_b115ec888a464dc18da81fd8611949ee(Canvas p0) {
        if (this.iq != null) {
            if (this.ip != null) {
                this.ip.draw(p0);
            }
            p0.drawBitmap(this.iq, this.ir, this.io, this.in);
        }
    }
}
