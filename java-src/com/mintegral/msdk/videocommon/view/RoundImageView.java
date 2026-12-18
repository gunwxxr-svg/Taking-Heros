package com.mintegral.msdk.videocommon.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import com.mintegral.msdk.base.utils.l;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class RoundImageView extends ImageView {
    private int a;
    private int b;
    private Paint c;
    private int d;
    private Matrix e;
    private BitmapShader f;
    private int g;
    private RectF h;

    /* JADX WARN: Illegal instructions before constructor call */
    public RoundImageView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RoundImageView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_RoundImageView_onDraw_a606148f1f86434ff57424f7c63e8d5e(canvas);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onMeasure(II)V");
            safedk_RoundImageView_onMeasure_cca404ec728700b8642aa801b7869885(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onRestoreInstanceState(Landroid/os/Parcelable;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onRestoreInstanceState(Landroid/os/Parcelable;)V");
        safedk_RoundImageView_onRestoreInstanceState_ec7ba2faf86bcf7c474f6886cf2fce78(parcelable);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onRestoreInstanceState(Landroid/os/Parcelable;)V");
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onSaveInstanceState()Landroid/os/Parcelable;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onSaveInstanceState();
            return (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onSaveInstanceState()Landroid/os/Parcelable;");
        Parcelable parcelableSafedk_RoundImageView_onSaveInstanceState_73a716f858d1e1c8ebb79ef590bdf679 = safedk_RoundImageView_onSaveInstanceState_73a716f858d1e1c8ebb79ef590bdf679();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onSaveInstanceState()Landroid/os/Parcelable;");
        return parcelableSafedk_RoundImageView_onSaveInstanceState_73a716f858d1e1c8ebb79ef590bdf679;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onSizeChanged(i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onSizeChanged(IIII)V");
        safedk_RoundImageView_onSizeChanged_40cdba6b1bdd48419a4700f9d1d265bc(i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->onSizeChanged(IIII)V");
    }

    public void setBorderRadius(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->setBorderRadius(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->setBorderRadius(I)V");
            safedk_RoundImageView_setBorderRadius_7cbde2ee4f1a8265e76caed2ae4e3498(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->setBorderRadius(I)V");
        }
    }

    public void setType(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;->setType(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/RoundImageView;->setType(I)V");
            safedk_RoundImageView_setType_3c275d84b1cf6786a8c49b5b8610f4a6(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/RoundImageView;->setType(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RoundImageView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.e = new Matrix();
        this.c = new Paint();
        this.c.setAntiAlias(true);
        this.b = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.a = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RoundImageView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RoundImageView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/view/RoundImageView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    protected void safedk_RoundImageView_onMeasure_cca404ec728700b8642aa801b7869885(int p0, int p1) {
        super.onMeasure(p0, p1);
        if (this.a == 0) {
            this.g = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.d = this.g / 2;
            setMeasuredDimension(this.g, this.g);
        }
    }

    protected void safedk_RoundImageView_onDraw_a606148f1f86434ff57424f7c63e8d5e(Canvas p0) {
        Bitmap bitmap;
        float fMax;
        if (getDrawable() == null) {
            return;
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas);
                bitmap = bitmapCreateBitmap;
            }
            this.f = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            if (this.a == 0) {
                fMax = (this.g * 1.0f) / Math.min(bitmap.getWidth(), bitmap.getHeight());
            } else {
                fMax = this.a == 1 ? Math.max((getWidth() * 1.0f) / bitmap.getWidth(), (1.0f * getHeight()) / bitmap.getHeight()) : 1.0f;
            }
            this.e.setScale(fMax, fMax);
            this.f.setLocalMatrix(this.e);
            this.c.setShader(this.f);
        }
        if (this.a == 1) {
            p0.drawRoundRect(this.h, this.b, this.b, this.c);
        } else {
            p0.drawCircle(this.d, this.d, this.d, this.c);
        }
    }

    protected void safedk_RoundImageView_onSizeChanged_40cdba6b1bdd48419a4700f9d1d265bc(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        if (this.a == 1) {
            this.h = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    protected Parcelable safedk_RoundImageView_onSaveInstanceState_73a716f858d1e1c8ebb79ef590bdf679() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.a);
        bundle.putInt("state_border_radius", this.b);
        return bundle;
    }

    protected void safedk_RoundImageView_onRestoreInstanceState_ec7ba2faf86bcf7c474f6886cf2fce78(Parcelable p0) {
        if (p0 instanceof Bundle) {
            Bundle bundle = (Bundle) p0;
            super.onRestoreInstanceState(((Bundle) p0).getParcelable("state_instance"));
            this.a = bundle.getInt("state_type");
            this.b = bundle.getInt("state_border_radius");
            return;
        }
        super.onRestoreInstanceState(p0);
    }

    public void safedk_RoundImageView_setBorderRadius_7cbde2ee4f1a8265e76caed2ae4e3498(int p0) {
        int iA = l.a(getContext(), p0);
        if (this.b != iA) {
            this.b = iA;
            invalidate();
        }
    }

    public void safedk_RoundImageView_setType_3c275d84b1cf6786a8c49b5b8610f4a6(int p0) {
        if (this.a != p0) {
            this.a = p0;
            if (this.a != 1 && this.a != 0) {
                this.a = 0;
            }
            requestLayout();
        }
    }
}
