package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ScrollableDeckFreeContainer.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class bk extends NativeScrollableContainer {
    private RecyclerView a;
    private boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public bk(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bk;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/bk;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.inmobi.ads.NativeScrollableContainer
    public final void a(@NonNull ai aiVar, au auVar, int i, int i2, NativeScrollableContainer.a aVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bk;->a(Lcom/inmobi/ads/ai;Lcom/inmobi/ads/au;IILcom/inmobi/ads/NativeScrollableContainer$a;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bk;->a(Lcom/inmobi/ads/ai;Lcom/inmobi/ads/au;IILcom/inmobi/ads/NativeScrollableContainer$a;)V");
            safedk_bk_a_b32b90ac5fb090b9a1f790b1a8c3fcf6(aiVar, auVar, i, i2, aVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bk;->a(Lcom/inmobi/ads/ai;Lcom/inmobi/ads/au;IILcom/inmobi/ads/NativeScrollableContainer$a;)V");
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bk(Context p1, StartTimeStats p2) {
        super(p1, 1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bk;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/bk;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1, 1);
            this.b = false;
        }
    }

    public void safedk_bk_a_b32b90ac5fb090b9a1f790b1a8c3fcf6(ai p0, au p1, int p2, int p3, NativeScrollableContainer.a p4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) NativeViewFactory.a(p0.a(0), this);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
        } else {
            layoutParams.setMargins(20, 0, 20, 0);
        }
        layoutParams.gravity = p3;
        this.a = new RecyclerView(getContext());
        this.a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.a.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            addView(recyclerView);
        }
        this.a.setAdapter((NativeRecyclerViewAdapter) p1);
    }
}
