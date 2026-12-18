package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IconButton.java */
/* JADX INFO: loaded from: classes4.dex */
public class by extends View {
    private static final int iK = 10;
    private final float density;

    @NonNull
    private final ColorFilter iL;

    @Nullable
    private Bitmap iM;
    private int iN;
    private int iO;

    @NonNull
    private final Paint in;
    private final int padding;

    @NonNull
    private final Rect rect;

    /* JADX WARN: Illegal instructions before constructor call */
    public by(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/by;-><init>(Landroid/content/Context;)V");
    }

    public void b(@Nullable Bitmap bitmap, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;->b(Landroid/graphics/Bitmap;Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/by;->b(Landroid/graphics/Bitmap;Z)V");
            safedk_by_b_3233a6327903a81a30047e4c6a34a008(bitmap, z);
            startTimeStats.stopMeasure("Lcom/my/target/by;->b(Landroid/graphics/Bitmap;Z)V");
        }
    }

    public int getPadding() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;->getPadding()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/by;->getPadding()I");
        int iSafedk_by_getPadding_7065a90b44b9a15dd99a93bbba16e7db = safedk_by_getPadding_7065a90b44b9a15dd99a93bbba16e7db();
        startTimeStats.stopMeasure("Lcom/my/target/by;->getPadding()I");
        return iSafedk_by_getPadding_7065a90b44b9a15dd99a93bbba16e7db;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/by;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_by_onDraw_5f651f5c1e71b7db71a6e71bb79b017d(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/by;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/by;->onMeasure(II)V");
            safedk_by_onMeasure_6f4060747ee006621b3e5fffa344e15d(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/by;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/by;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_by_onTouchEvent_1ff4f3c61ccc2a7789d2eb7f8ff1c89a = safedk_by_onTouchEvent_1ff4f3c61ccc2a7789d2eb7f8ff1c89a(event);
        startTimeStats.stopMeasure("Lcom/my/target/by;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_by_onTouchEvent_1ff4f3c61ccc2a7789d2eb7f8ff1c89a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private by(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/by;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/by;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.in = new Paint();
        this.in.setFilterBitmap(true);
        this.density = p1.getResources().getDisplayMetrics().density;
        this.padding = cm.a(10, p1);
        this.rect = new Rect();
        this.iL = new LightingColorFilter(-3355444, 1);
    }

    public int safedk_by_getPadding_7065a90b44b9a15dd99a93bbba16e7db() {
        return this.padding;
    }

    public void safedk_by_b_3233a6327903a81a30047e4c6a34a008(Bitmap p0, boolean p1) {
        this.iM = p0;
        if (this.iM != null) {
            if (p1) {
                float f = this.density > 1.0f ? 2.0f : 1.0f;
                this.iO = (int) ((this.iM.getHeight() / f) * this.density);
                this.iN = (int) ((this.iM.getWidth() / f) * this.density);
            } else {
                this.iN = this.iM.getWidth();
                this.iO = this.iM.getHeight();
            }
        } else {
            this.iO = 0;
            this.iN = 0;
        }
        setMeasuredDimension(this.iN + (this.padding * 2), this.iO + (this.padding * 2));
        requestLayout();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean safedk_by_onTouchEvent_1ff4f3c61ccc2a7789d2eb7f8ff1c89a(MotionEvent p0) {
        switch (p0.getAction()) {
            case 0:
                this.in.setColorFilter(this.iL);
                invalidate();
                return true;
            case 1:
                if (p0.getX() >= 0.0f && p0.getX() <= getMeasuredWidth() && p0.getY() >= 0.0f && p0.getY() <= getMeasuredHeight()) {
                    performClick();
                }
                break;
            case 2:
            default:
                return super.onTouchEvent(p0);
            case 3:
                break;
        }
        this.in.setColorFilter(null);
        invalidate();
        return true;
    }

    protected void safedk_by_onMeasure_6f4060747ee006621b3e5fffa344e15d(int p0, int p1) {
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    protected void safedk_by_onDraw_5f651f5c1e71b7db71a6e71bb79b017d(Canvas p0) {
        super.onDraw(p0);
        if (this.iM != null) {
            this.rect.left = this.padding;
            this.rect.top = this.padding;
            this.rect.right = this.iN + this.padding;
            this.rect.bottom = this.iO + this.padding;
            p0.drawBitmap(this.iM, (Rect) null, this.rect, this.in);
        }
    }
}
