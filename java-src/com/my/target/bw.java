package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CloseableLayout.java */
/* JADX INFO: loaded from: classes4.dex */
public class bw extends FrameLayout {
    private static final int iu = 30;
    private static final int iv = 50;
    private static final int iw = 8;
    private final int iA;
    private final int iB;

    @NonNull
    private final Rect iC;

    @NonNull
    private final Rect iD;

    @NonNull
    private final Rect iE;

    @NonNull
    private final Rect iF;

    @NonNull
    private final cm iG;

    @Nullable
    private a iH;
    private boolean iI;
    private boolean iJ;
    private final int ix;

    @NonNull
    private final BitmapDrawable iy;
    private final int iz;

    /* JADX INFO: compiled from: CloseableLayout.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void onClose();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bw(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bw;-><init>(Landroid/content/Context;)V");
    }

    private void a(int i, Rect rect, Rect rect2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->a(ILandroid/graphics/Rect;Landroid/graphics/Rect;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->a(ILandroid/graphics/Rect;Landroid/graphics/Rect;)V");
            safedk_bw_a_e77e07bd4d42ca18659a9c5d7b271278(i, rect, rect2);
            startTimeStats.stopMeasure("Lcom/my/target/bw;->a(ILandroid/graphics/Rect;Landroid/graphics/Rect;)V");
        }
    }

    private void bc() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->bc()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->bc()V");
            safedk_bw_bc_66e901a12d12841c37ce2436637de536();
            startTimeStats.stopMeasure("Lcom/my/target/bw;->bc()V");
        }
    }

    @VisibleForTesting
    boolean b(int i, int i2, int i3) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->b(III)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->b(III)Z");
        boolean zSafedk_bw_b_354d9fd85778f133395969200084329a = safedk_bw_b_354d9fd85778f133395969200084329a(i, i2, i3);
        startTimeStats.stopMeasure("Lcom/my/target/bw;->b(III)Z");
        return zSafedk_bw_b_354d9fd85778f133395969200084329a;
    }

    public boolean bb() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->bb()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->bb()Z");
        boolean zSafedk_bw_bb_a96dcd5ac61af6fa1b0138bf417910ed = safedk_bw_bb_a96dcd5ac61af6fa1b0138bf417910ed();
        startTimeStats.stopMeasure("Lcom/my/target/bw;->bb()Z");
        return zSafedk_bw_bb_a96dcd5ac61af6fa1b0138bf417910ed;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->draw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.draw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->draw(Landroid/graphics/Canvas;)V");
        safedk_bw_draw_3e5910ffe060e868c4fbc0040b74730f(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/bw;->draw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onInterceptTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_bw_onInterceptTouchEvent_614a99db22653e4e44d1dee13c3b3396 = safedk_bw_onInterceptTouchEvent_614a99db22653e4e44d1dee13c3b3396(event);
        startTimeStats.stopMeasure("Lcom/my/target/bw;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_bw_onInterceptTouchEvent_614a99db22653e4e44d1dee13c3b3396;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onSizeChanged(width, height, oldWidth, oldHeight);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->onSizeChanged(IIII)V");
        safedk_bw_onSizeChanged_843168db6d72cb05494e55b6d8fc9bdf(width, height, oldWidth, oldHeight);
        startTimeStats.stopMeasure("Lcom/my/target/bw;->onSizeChanged(IIII)V");
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_bw_onTouchEvent_8dbca14c48324368af59cb62e4b486f8 = safedk_bw_onTouchEvent_8dbca14c48324368af59cb62e4b486f8(event);
        startTimeStats.stopMeasure("Lcom/my/target/bw;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_bw_onTouchEvent_8dbca14c48324368af59cb62e4b486f8;
    }

    @VisibleForTesting
    void setCloseBounds(@NonNull Rect closeBounds) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->setCloseBounds(Landroid/graphics/Rect;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->setCloseBounds(Landroid/graphics/Rect;)V");
            safedk_bw_setCloseBounds_e320f9c1fcd43966da359c2da66b2bcb(closeBounds);
            startTimeStats.stopMeasure("Lcom/my/target/bw;->setCloseBounds(Landroid/graphics/Rect;)V");
        }
    }

    public void setCloseVisible(boolean visible) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->setCloseVisible(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->setCloseVisible(Z)V");
            safedk_bw_setCloseVisible_1eac5c05d50f686060baca8b5ff26ef0(visible);
            startTimeStats.stopMeasure("Lcom/my/target/bw;->setCloseVisible(Z)V");
        }
    }

    public void setOnCloseListener(@Nullable a onCloseListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;->setOnCloseListener(Lcom/my/target/bw$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bw;->setOnCloseListener(Lcom/my/target/bw$a;)V");
            safedk_bw_setOnCloseListener_3f33ff59807398c7b848164f8e3b6b70(onCloseListener);
            startTimeStats.stopMeasure("Lcom/my/target/bw;->setOnCloseListener(Lcom/my/target/bw$a;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bw(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bw;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bw;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.iC = new Rect();
        this.iD = new Rect();
        this.iE = new Rect();
        this.iF = new Rect();
        this.iG = cm.x(p1);
        this.iy = new BitmapDrawable(bq.i(this.iG.n(30)));
        this.iy.setState(EMPTY_STATE_SET);
        this.iy.setCallback(this);
        this.ix = ViewConfiguration.get(p1).getScaledTouchSlop();
        this.iz = cm.a(50, p1);
        this.iA = cm.a(30, p1);
        this.iB = cm.a(8, p1);
        setWillNotDraw(false);
    }

    public void safedk_bw_setOnCloseListener_3f33ff59807398c7b848164f8e3b6b70(a p0) {
        this.iH = p0;
    }

    public void safedk_bw_setCloseVisible_1eac5c05d50f686060baca8b5ff26ef0(boolean p0) {
        if (this.iy.setVisible(p0, false)) {
            invalidate(this.iD);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean safedk_bw_onTouchEvent_8dbca14c48324368af59cb62e4b486f8(MotionEvent p0) {
        if (!b((int) p0.getX(), (int) p0.getY(), this.ix)) {
            super.onTouchEvent(p0);
            return false;
        }
        switch (p0.getAction()) {
            case 0:
                this.iJ = true;
                break;
            case 1:
                if (this.iJ) {
                    bc();
                    this.iJ = false;
                }
                break;
            case 3:
                this.iJ = false;
                break;
        }
        return true;
    }

    public void safedk_bw_draw_3e5910ffe060e868c4fbc0040b74730f(Canvas p0) {
        super.draw(p0);
        if (this.iI) {
            this.iI = false;
            this.iC.set(0, 0, getWidth(), getHeight());
            a(this.iz, this.iC, this.iD);
            this.iF.set(this.iD);
            this.iF.inset(this.iB, this.iB);
            a(this.iA, this.iF, this.iE);
            this.iy.setBounds(this.iE);
        }
        if (this.iy.isVisible()) {
            this.iy.draw(p0);
        }
    }

    public boolean safedk_bw_onInterceptTouchEvent_614a99db22653e4e44d1dee13c3b3396(MotionEvent p0) {
        if (p0.getAction() != 0) {
            return false;
        }
        return b((int) p0.getX(), (int) p0.getY(), 0);
    }

    public boolean safedk_bw_bb_a96dcd5ac61af6fa1b0138bf417910ed() {
        return this.iy.isVisible();
    }

    @VisibleForTesting
    void safedk_bw_setCloseBounds_e320f9c1fcd43966da359c2da66b2bcb(Rect p0) {
        this.iD.set(p0);
    }

    @VisibleForTesting
    boolean safedk_bw_b_354d9fd85778f133395969200084329a(int p0, int p1, int p2) {
        return p0 >= this.iD.left - p2 && p1 >= this.iD.top - p2 && p0 < this.iD.right + p2 && p1 < this.iD.bottom + p2;
    }

    protected void safedk_bw_onSizeChanged_843168db6d72cb05494e55b6d8fc9bdf(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.iI = true;
    }

    private void safedk_bw_a_e77e07bd4d42ca18659a9c5d7b271278(int p0, Rect p1, Rect p2) {
        Gravity.apply(8388661, p0, p0, p1, p2);
    }

    private void safedk_bw_bc_66e901a12d12841c37ce2436637de536() {
        playSoundEffect(0);
        if (this.iH != null) {
            this.iH.onClose();
        }
    }
}
