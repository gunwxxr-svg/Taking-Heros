package com.inmobi.ads;

import android.content.Context;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeScrollableContainer extends FrameLayout {
    private final int a;

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        int a(int i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeScrollableContainer(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeScrollableContainer(Context context, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;I)V");
    }

    abstract void a(ai aiVar, au auVar, int i, int i2, a aVar);

    public final int getType() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeScrollableContainer;->getType()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeScrollableContainer;->getType()I");
        int iSafedk_NativeScrollableContainer_getType_3c6d68f43a3389aac0125a3251ee4b38 = safedk_NativeScrollableContainer_getType_3c6d68f43a3389aac0125a3251ee4b38();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeScrollableContainer;->getType()I");
        return iSafedk_NativeScrollableContainer_getType_3c6d68f43a3389aac0125a3251ee4b38;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeScrollableContainer(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.a = 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeScrollableContainer(Context p1, int p2, StartTimeStats p3) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeScrollableContainer;-><init>(Landroid/content/Context;I)V")) {
        } else {
            super(p1);
            this.a = p2;
        }
    }

    public int safedk_NativeScrollableContainer_getType_3c6d68f43a3389aac0125a3251ee4b38() {
        return this.a;
    }
}
