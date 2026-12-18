package com.facebook.ads.internal.view;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.facebook.ads.internal.view.d.c implements com.facebook.ads.internal.view.d.c.a {
    private final HScrollLinearLayoutManager c;
    private a d;
    private int e;
    private int f;
    private int g;
    private int h;

    public interface a {
        void a(int i, int i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private j(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.e = -1;
        this.f = -1;
        this.g = 0;
        this.h = 0;
        this.c = new HScrollLinearLayoutManager(p1, new com.facebook.ads.internal.view.d.b(), new com.facebook.ads.internal.view.d.a());
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private j(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.e = -1;
        this.f = -1;
        this.g = 0;
        this.h = 0;
        this.c = new HScrollLinearLayoutManager(p1, new com.facebook.ads.internal.view.d.b(), new com.facebook.ads.internal.view.d.a());
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private j(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/j;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = -1;
        this.f = -1;
        this.g = 0;
        this.h = 0;
        this.c = new HScrollLinearLayoutManager(p1, new com.facebook.ads.internal.view.d.b(), new com.facebook.ads.internal.view.d.a());
        a();
    }

    private void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->a()V");
            safedk_j_a_36985aedbd34c299ef8e2e241ef08511();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->a()V");
        }
    }

    private void safedk_j_a_36985aedbd34c299ef8e2e241ef08511() {
        this.c.setOrientation(0);
        setLayoutManager(this.c);
        setSaveEnabled(false);
        setSnapDelegate(this);
    }

    @Override // com.facebook.ads.internal.view.d.c.a
    public int a(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->a(I)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->a(I)I");
        int iSafedk_j_a_7f6a14a896baae26d46506ffac5b8d01 = safedk_j_a_7f6a14a896baae26d46506ffac5b8d01(i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->a(I)I");
        return iSafedk_j_a_7f6a14a896baae26d46506ffac5b8d01;
    }

    @Override // com.facebook.ads.internal.view.d.c
    protected void a(int i, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->a(IZ)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a(i, z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->a(IZ)V");
        safedk_j_a_e83aa6d4739b82294e7bc8f750c43299(i, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->a(IZ)V");
    }

    public int getChildSpacing() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->getChildSpacing()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->getChildSpacing()I");
        int iSafedk_j_getChildSpacing_636f242739b3bbb3f1ea1ab75a618790 = safedk_j_getChildSpacing_636f242739b3bbb3f1ea1ab75a618790();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->getChildSpacing()I");
        return iSafedk_j_getChildSpacing_636f242739b3bbb3f1ea1ab75a618790;
    }

    @Override // com.facebook.ads.internal.view.d.c, android.support.v7.widget.RecyclerView, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->onMeasure(II)V");
            safedk_j_onMeasure_65db24c8a6e91eac1a72be05b2a0239b(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->onMeasure(II)V");
        }
    }

    public int safedk_j_a_7f6a14a896baae26d46506ffac5b8d01(int p0) {
        int iAbs = Math.abs(p0);
        if (iAbs <= this.a) {
            return 0;
        }
        if (this.g == 0) {
            return 1;
        }
        return (iAbs / this.g) + 1;
    }

    protected void safedk_j_a_e83aa6d4739b82294e7bc8f750c43299(int p0, boolean p1) {
        super.a(p0, p1);
        if (p0 == this.e && 0 == this.f) {
            return;
        }
        this.e = p0;
        this.f = 0;
        if (this.d != null) {
            this.d.a(this.e, this.f);
        }
    }

    public int safedk_j_getChildSpacing_636f242739b3bbb3f1ea1ab75a618790() {
        return this.h;
    }

    protected void safedk_j_onMeasure_65db24c8a6e91eac1a72be05b2a0239b(int p0, int p1) {
        super.onMeasure(p0, p1);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iR = com.facebook.ads.internal.r.a.q(getContext()) ? (((int) com.facebook.ads.internal.w.b.x.b) * com.facebook.ads.internal.r.a.r(getContext())) + paddingTop : Math.round(getMeasuredWidth() / 1.91f);
        switch (View.MeasureSpec.getMode(p1)) {
            case Integer.MIN_VALUE:
                iR = Math.min(View.MeasureSpec.getSize(p1), iR);
                break;
            case 1073741824:
                iR = View.MeasureSpec.getSize(p1);
                break;
        }
        int iMin = iR - paddingTop;
        if (com.facebook.ads.internal.r.a.q(getContext())) {
            iMin = Math.min(c.a, iMin);
        } else {
            int i = this.h * 2;
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - i;
            int itemCount = getAdapter().getItemCount();
            int i2 = 0;
            int i3 = Integer.MAX_VALUE;
            while (true) {
                if (i3 <= iMin) {
                    iMin = i3;
                } else {
                    i2++;
                    if (i2 < itemCount) {
                        i3 = (int) ((measuredWidth - (i2 * i)) / (i2 + 0.333f));
                    }
                }
            }
        }
        setMeasuredDimension(getMeasuredWidth(), iMin + paddingTop);
        if (com.facebook.ads.internal.r.a.q(getContext())) {
            return;
        }
        setChildWidth(iMin + (this.h * 2));
    }

    public void safedk_j_setAdapter_aab34f73d62c0414cf0f043e713709de(RecyclerView.Adapter p0) {
        this.c.a(p0 == null ? -1 : p0.hashCode());
        super.setAdapter(p0);
    }

    public void safedk_j_setChildSpacing_ae9fd381a41bdbfb8eabd997010b02bb(int p0) {
        this.h = p0;
    }

    public void safedk_j_setChildWidth_a349bc2d7a319d9c01feaaac6a0c41e5(int p0) {
        this.g = p0;
        int measuredWidth = getMeasuredWidth();
        this.c.b((((measuredWidth - getPaddingLeft()) - getPaddingRight()) - this.g) / 2);
        this.c.a(((double) this.g) / ((double) measuredWidth));
    }

    public void safedk_j_setCurrentPosition_135cfb62bb08fab0e3c5f77f9027b268(int p0) {
        a(p0, false);
    }

    public void safedk_j_setOnPageChangedListener_939bf0ee37cb7bd21b199d9a330d19cf(a p0) {
        this.d = p0;
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->setAdapter(Landroid/support/v7/widget/RecyclerView$Adapter;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setAdapter(adapter);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->setAdapter(Landroid/support/v7/widget/RecyclerView$Adapter;)V");
        safedk_j_setAdapter_aab34f73d62c0414cf0f043e713709de(adapter);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->setAdapter(Landroid/support/v7/widget/RecyclerView$Adapter;)V");
    }

    public void setChildSpacing(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->setChildSpacing(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->setChildSpacing(I)V");
            safedk_j_setChildSpacing_ae9fd381a41bdbfb8eabd997010b02bb(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->setChildSpacing(I)V");
        }
    }

    public void setChildWidth(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->setChildWidth(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->setChildWidth(I)V");
            safedk_j_setChildWidth_a349bc2d7a319d9c01feaaac6a0c41e5(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->setChildWidth(I)V");
        }
    }

    public void setCurrentPosition(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->setCurrentPosition(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->setCurrentPosition(I)V");
            safedk_j_setCurrentPosition_135cfb62bb08fab0e3c5f77f9027b268(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->setCurrentPosition(I)V");
        }
    }

    public void setOnPageChangedListener(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/j;->setOnPageChangedListener(Lcom/facebook/ads/internal/view/j$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/j;->setOnPageChangedListener(Lcom/facebook/ads/internal/view/j$a;)V");
            safedk_j_setOnPageChangedListener_939bf0ee37cb7bd21b199d9a330d19cf(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/j;->setOnPageChangedListener(Lcom/facebook/ads/internal/view/j$a;)V");
        }
    }
}
