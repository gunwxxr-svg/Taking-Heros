package com.facebook.ads.internal.view.d;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class c extends RecyclerView implements View.OnTouchListener {
    protected final int a;
    protected int b;
    private int c;
    private boolean d;
    private boolean e;
    private LinearLayoutManager f;
    private a g;

    public interface a {
        int a(int i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.b = 0;
        this.c = 0;
        this.d = true;
        this.e = false;
        this.a = a();
        setOnTouchListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.b = 0;
        this.c = 0;
        this.d = true;
        this.e = false;
        this.a = a();
        setOnTouchListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/d/c;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = 0;
        this.c = 0;
        this.d = true;
        this.e = false;
        this.a = a();
        setOnTouchListener(this);
    }

    private int a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->a()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->a()I");
        int iSafedk_c_a_bd4558dd1d69d65b8d510d2bd531f5e2 = safedk_c_a_bd4558dd1d69d65b8d510d2bd531f5e2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->a()I");
        return iSafedk_c_a_bd4558dd1d69d65b8d510d2bd531f5e2;
    }

    private int getItemCount() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->getItemCount()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->getItemCount()I");
        int iSafedk_c_getItemCount_dba4fe029d558f96745404c3fd367a8c = safedk_c_getItemCount_dba4fe029d558f96745404c3fd367a8c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->getItemCount()I");
        return iSafedk_c_getItemCount_dba4fe029d558f96745404c3fd367a8c;
    }

    private int safedk_c_a_bd4558dd1d69d65b8d510d2bd531f5e2() {
        return ((int) getContext().getResources().getDisplayMetrics().density) * 10;
    }

    private int safedk_c_getItemCount_dba4fe029d558f96745404c3fd367a8c() {
        if (getAdapter() == null) {
            return 0;
        }
        return getAdapter().getItemCount();
    }

    protected void a(int i, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->a(IZ)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->a(IZ)V");
            safedk_c_a_3bed8ffc91b61dffd0a387d630cdb2c4(i, z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->a(IZ)V");
        }
    }

    public int getCurrentPosition() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->getCurrentPosition()I");
        int iSafedk_c_getCurrentPosition_7d246f84374c90fa6af4dc9426caf486 = safedk_c_getCurrentPosition_7d246f84374c90fa6af4dc9426caf486();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->getCurrentPosition()I");
        return iSafedk_c_getCurrentPosition_7d246f84374c90fa6af4dc9426caf486;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_c_onTouch_b1a21797aa44be13868e4aa9c42b26a6 = safedk_c_onTouch_b1a21797aa44be13868e4aa9c42b26a6(view, motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_c_onTouch_b1a21797aa44be13868e4aa9c42b26a6;
    }

    protected void safedk_c_a_3bed8ffc91b61dffd0a387d630cdb2c4(int p0, boolean p1) {
        if (getAdapter() == null) {
            return;
        }
        this.b = p0;
        if (p1) {
            smoothScrollToPosition(p0);
        } else {
            scrollToPosition(p0);
        }
    }

    public int safedk_c_getCurrentPosition_7d246f84374c90fa6af4dc9426caf486() {
        return this.b;
    }

    public boolean safedk_c_onTouch_b1a21797aa44be13868e4aa9c42b26a6(View p0, MotionEvent p1) {
        int iMax;
        int rawX = (int) p1.getRawX();
        int actionMasked = p1.getActionMasked();
        if (actionMasked != 1 && actionMasked != 6 && actionMasked != 3 && actionMasked != 4) {
            if (actionMasked == 0 || actionMasked == 5 || (this.d && actionMasked == 2)) {
                this.c = rawX;
                if (this.d) {
                    this.d = false;
                }
                this.e = true;
            }
            return false;
        }
        if (this.e) {
            int i = this.c - rawX;
            int iA = this.g.a(i);
            if (i > this.a) {
                iMax = Math.min(this.b + iA, getItemCount() - 1);
            } else {
                iMax = i < (-this.a) ? Math.max(this.b - iA, 0) : this.b;
            }
            a(iMax, true);
        }
        this.d = true;
        this.e = false;
        return true;
    }

    public void safedk_c_setLayoutManager_2ddadbec4cfa1a82885c20b7ed273205(RecyclerView.LayoutManager p0) {
        if (!(p0 instanceof LinearLayoutManager)) {
            throw new IllegalArgumentException("SnapRecyclerView only supports LinearLayoutManager");
        }
        super.setLayoutManager(p0);
        this.f = (LinearLayoutManager) p0;
    }

    public void safedk_c_setSnapDelegate_0cea423e0a196df9902752885a0f1011(a p0) {
        this.g = p0;
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->setLayoutManager(Landroid/support/v7/widget/RecyclerView$LayoutManager;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setLayoutManager(layoutManager);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->setLayoutManager(Landroid/support/v7/widget/RecyclerView$LayoutManager;)V");
        safedk_c_setLayoutManager_2ddadbec4cfa1a82885c20b7ed273205(layoutManager);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->setLayoutManager(Landroid/support/v7/widget/RecyclerView$LayoutManager;)V");
    }

    public void setSnapDelegate(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d/c;->setSnapDelegate(Lcom/facebook/ads/internal/view/d/c$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d/c;->setSnapDelegate(Lcom/facebook/ads/internal/view/d/c$a;)V");
            safedk_c_setSnapDelegate_0cea423e0a196df9902752885a0f1011(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d/c;->setSnapDelegate(Lcom/facebook/ads/internal/view/d/c$a;)V");
        }
    }
}
