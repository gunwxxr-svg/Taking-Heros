package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: NativeRootContainerLayout.java */
/* JADX INFO: loaded from: classes.dex */
final class at extends NativeContainerLayout {
    WeakReference<ad> a;

    /* JADX WARN: Illegal instructions before constructor call */
    at(@NonNull Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/at;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/at;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.inmobi.ads.NativeContainerLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private at(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/at;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/at;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }
}
