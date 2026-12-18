package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class an extends ao {
    private int a;
    private final Matrix b;
    private final float[] c;

    /* JADX WARN: Illegal instructions before constructor call */
    public an(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/an;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;->dispatchDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.dispatchDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/an;->dispatchDraw(Landroid/graphics/Canvas;)V");
        safedk_an_dispatchDraw_a634ae8ca0f26dc6caf70426c81eb77c(canvas);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/an;->dispatchDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.dispatchTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/an;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_an_dispatchTouchEvent_48079fdd07a95ff02933ef9071061e3d = safedk_an_dispatchTouchEvent_48079fdd07a95ff02933ef9071061e3d(event);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/an;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_an_dispatchTouchEvent_48079fdd07a95ff02933ef9071061e3d;
    }

    public int getRotationCount() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;->getRotationCount()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/an;->getRotationCount()I");
        int iSafedk_an_getRotationCount_acb9107292acc453ac8ce1cb0eb548cd = safedk_an_getRotationCount_acb9107292acc453ac8ce1cb0eb548cd();
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/an;->getRotationCount()I");
        return iSafedk_an_getRotationCount_acb9107292acc453ac8ce1cb0eb548cd;
    }

    @Override // com.tapjoy.internal.ao, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/an;->onMeasure(II)V");
            safedk_an_onMeasure_3fb477cc01ab35a8d97ed37ec78f6b9a(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/an;->onMeasure(II)V");
        }
    }

    public void setRotationCount(int rotationCount) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;->setRotationCount(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/an;->setRotationCount(I)V");
            safedk_an_setRotationCount_896b8b8ee7bbab996c0d3833516a414c(rotationCount);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/an;->setRotationCount(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private an(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/an;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/an;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = 0;
        this.b = new Matrix();
        this.c = new float[2];
    }

    public int safedk_an_getRotationCount_acb9107292acc453ac8ce1cb0eb548cd() {
        return this.a;
    }

    public void safedk_an_setRotationCount_896b8b8ee7bbab996c0d3833516a414c(int p0) {
        this.a = p0 & 3;
    }

    public void safedk_an_onMeasure_3fb477cc01ab35a8d97ed37ec78f6b9a(int p0, int p1) {
        if (this.a % 2 == 0) {
            super.onMeasure(p0, p1);
        } else {
            super.onMeasure(p1, p0);
            setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    protected void safedk_an_dispatchDraw_a634ae8ca0f26dc6caf70426c81eb77c(Canvas p0) {
        if (this.a == 0) {
            super.dispatchDraw(p0);
            return;
        }
        p0.save();
        int width = getWidth();
        int height = getHeight();
        p0.clipRect(0.0f, 0.0f, width, height, Region.Op.REPLACE);
        try {
            ViewGroup viewGroup = (ViewGroup) getParent();
            try {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
                if ((viewGroup2 instanceof ScrollView) || (viewGroup2 instanceof HorizontalScrollView)) {
                    viewGroup = viewGroup2;
                }
            } catch (Exception e) {
            }
            int left = getLeft() - viewGroup.getScrollX();
            int top = getTop() - viewGroup.getScrollY();
            p0.clipRect(0 - left, 0 - top, viewGroup.getWidth() - left, viewGroup.getHeight() - top, Region.Op.INTERSECT);
        } catch (Exception e2) {
        }
        p0.rotate(this.a * 90);
        switch (this.a) {
            case 1:
                p0.translate(0.0f, -width);
                break;
            case 2:
                p0.translate(-width, -height);
                break;
            case 3:
                p0.translate(-height, 0.0f);
                break;
            default:
                throw new IllegalStateException();
        }
        this.b.setRotate(this.a * (-90));
        switch (this.a) {
            case 1:
                this.b.postTranslate(0.0f, width - 1);
                break;
            case 2:
                this.b.postTranslate(width - 1, height - 1);
                break;
            case 3:
                this.b.postTranslate(height - 1, 0.0f);
                break;
            default:
                throw new IllegalStateException();
        }
        super.dispatchDraw(p0);
        p0.restore();
    }

    public boolean safedk_an_dispatchTouchEvent_48079fdd07a95ff02933ef9071061e3d(MotionEvent p0) {
        if (this.a == 0) {
            return super.dispatchTouchEvent(p0);
        }
        float[] fArr = this.c;
        fArr[0] = p0.getX();
        fArr[1] = p0.getY();
        this.b.mapPoints(fArr);
        p0.setLocation(fArr[0], fArr[1]);
        return super.dispatchTouchEvent(p0);
    }
}
