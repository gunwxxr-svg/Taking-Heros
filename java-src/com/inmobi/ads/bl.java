package com.inmobi.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewPager;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ScrollableDeckPagesContainer.java */
/* JADX INFO: loaded from: classes.dex */
class bl extends NativeScrollableContainer implements ViewPager.OnPageChangeListener {
    private static final String b = null;

    @Nullable
    NativeScrollableContainer.a a;
    private ViewPager c;
    private Point d;
    private Point e;
    private boolean f;
    private boolean g;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;-><clinit>()V");
            safedk_bl_clinit_38197246dc285617da0988793f80bedd();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bl(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.inmobi.ads.NativeScrollableContainer
    public final void a(@NonNull ai aiVar, @NonNull au auVar, int i, int i2, @NonNull NativeScrollableContainer.a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;->a(Lcom/inmobi/ads/ai;Lcom/inmobi/ads/au;IILcom/inmobi/ads/NativeScrollableContainer$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;->a(Lcom/inmobi/ads/ai;Lcom/inmobi/ads/au;IILcom/inmobi/ads/NativeScrollableContainer$a;)V");
            safedk_bl_a_0423b93117737b769ee4e1f21ed16aa2(aiVar, auVar, i, i2, aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;->a(Lcom/inmobi/ads/ai;Lcom/inmobi/ads/au;IILcom/inmobi/ads/NativeScrollableContainer$a;)V");
        }
    }

    @Override // com.inmobi.ads.NativeScrollableContainer, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;->onPageScrollStateChanged(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;->onPageScrollStateChanged(I)V");
            safedk_bl_onPageScrollStateChanged_c0a95c1631686ebf8f04797b375a75c8(i);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;->onPageScrollStateChanged(I)V");
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;->onPageScrolled(IFI)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;->onPageScrolled(IFI)V");
            safedk_bl_onPageScrolled_3821a8c54e357d9b7899162c08edb2ec(i, f, i2);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;->onPageScrolled(IFI)V");
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;->onPageSelected(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;->onPageSelected(I)V");
            safedk_bl_onPageSelected_6fb4b5a647ce8f23ae8a87c9338678d4(i);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;->onPageSelected(I)V");
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onSizeChanged(i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;->onSizeChanged(IIII)V");
        safedk_bl_onSizeChanged_62237a9089cb26db92e9f1538cedcf1c(i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;->onSizeChanged(IIII)V");
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bl;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_bl_onTouchEvent_89140d5dbb6ca93183744b288ab26e4c = safedk_bl_onTouchEvent_89140d5dbb6ca93183744b288ab26e4c(motionEvent);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/bl;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_bl_onTouchEvent_89140d5dbb6ca93183744b288ab26e4c;
    }

    static void safedk_bl_clinit_38197246dc285617da0988793f80bedd() {
        b = bl.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bl(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bl;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/bl;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, 0);
        this.d = new Point();
        this.e = new Point();
        this.g = false;
        setClipChildren(false);
        setLayerType(1, null);
        this.c = new ViewPager(getContext());
        this.c.addOnPageChangeListener(this);
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            addView(viewPager);
        }
    }

    public void safedk_bl_a_0423b93117737b769ee4e1f21ed16aa2(ai p0, au p1, int p2, int p3, NativeScrollableContainer.a p4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) NativeViewFactory.a(p0.a(0), this);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
        } else {
            layoutParams.setMargins(20, 0, 20, 0);
        }
        layoutParams.gravity = p3;
        this.c.setLayoutParams(layoutParams);
        this.c.setAdapter((al) p1);
        this.c.setOffscreenPageLimit(2);
        this.c.setPageMargin(16);
        this.c.setCurrentItem(p2);
        this.a = p4;
    }

    protected void safedk_bl_onSizeChanged_62237a9089cb26db92e9f1538cedcf1c(int p0, int p1, int p2, int p3) {
        this.d.x = p0 / 2;
        this.d.y = p1 / 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean safedk_bl_onTouchEvent_89140d5dbb6ca93183744b288ab26e4c(MotionEvent p0) {
        int iCeil = 0;
        switch (p0.getAction()) {
            case 0:
                this.e.x = (int) p0.getX();
                this.e.y = (int) p0.getY();
                p0.offsetLocation(this.d.x - this.e.x, this.d.y - this.e.y);
                break;
            case 1:
                float f = this.e.x;
                float x = p0.getX();
                int currentItem = this.c.getCurrentItem();
                int count = this.c.getAdapter().getCount();
                int width = this.c.getWidth();
                int width2 = getWidth();
                if (currentItem == 0 || count - 1 == currentItem) {
                    int i = width2 - width;
                    if (currentItem == 0) {
                        if (f > i && x > i) {
                            iCeil = (int) Math.ceil((x - i) / width);
                        }
                    } else if (f < i && x < i) {
                        iCeil = -((int) Math.ceil((i - x) / width));
                    }
                } else {
                    int i2 = (width2 - width) / 2;
                    if (f < i2 && x < i2) {
                        iCeil = -((int) Math.ceil((i2 - x) / width));
                    } else {
                        int i3 = (width2 + width) / 2;
                        if (f > i3 && x > i3) {
                            iCeil = (int) Math.ceil((x - i3) / width);
                        }
                    }
                }
                if (iCeil != 0) {
                    p0.setAction(3);
                    this.c.setCurrentItem(iCeil + this.c.getCurrentItem());
                }
                p0.offsetLocation(this.d.x - this.e.x, this.d.y - this.e.y);
                break;
            default:
                p0.offsetLocation(this.d.x - this.e.x, this.d.y - this.e.y);
                break;
        }
        return this.c.dispatchTouchEvent(p0);
    }

    public void safedk_bl_onPageScrolled_3821a8c54e357d9b7899162c08edb2ec(int p0, float p1, int p2) {
        if (this.f) {
            invalidate();
        }
    }

    public void safedk_bl_onPageSelected_6fb4b5a647ce8f23ae8a87c9338678d4(int p0) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        if (this.a != null) {
            layoutParams.gravity = this.a.a(p0);
            this.c.requestLayout();
        }
    }

    public void safedk_bl_onPageScrollStateChanged_c0a95c1631686ebf8f04797b375a75c8(int p0) {
        this.f = p0 != 0;
    }
}
