package com.facebook.ads.internal.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ab extends View {
    private aa a;

    /* JADX WARN: Illegal instructions before constructor call */
    public ab(Context context, aa aaVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/ab;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/aa;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, aaVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/ab;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/aa;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ab(Context p1, aa p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/ab;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/aa;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/ab;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/aa;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/ab;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/ab;->onWindowVisibilityChanged(I)V");
        safedk_ab_onWindowVisibilityChanged_c9152deeda718dede98dfdea0b857805(i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/ab;->onWindowVisibilityChanged(I)V");
    }

    public void safedk_ab_onWindowVisibilityChanged_c9152deeda718dede98dfdea0b857805(int p0) {
        if (this.a != null) {
            this.a.a(p0);
        }
    }
}
