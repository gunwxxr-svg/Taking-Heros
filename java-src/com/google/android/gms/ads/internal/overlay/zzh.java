package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzald;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
@zzadh
final class zzh extends RelativeLayout {

    @VisibleForTesting
    private zzald zzaed;

    @VisibleForTesting
    boolean zzbyh;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzh(Context context, String str, String str2) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzh;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, str2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/overlay/zzh;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzh(Context p1, String p2, String p3, StartTimeStats p4) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzh;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/internal/overlay/zzh;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.zzaed = new zzald(p1, p2);
        this.zzaed.zzda(p3);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzh;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/overlay/zzh;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_zzh_onInterceptTouchEvent_e7631f005fb95362402a2ded7870d2b0 = safedk_zzh_onInterceptTouchEvent_e7631f005fb95362402a2ded7870d2b0(motionEvent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/overlay/zzh;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_zzh_onInterceptTouchEvent_e7631f005fb95362402a2ded7870d2b0;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean safedk_zzh_onInterceptTouchEvent_e7631f005fb95362402a2ded7870d2b0(MotionEvent p0) {
        if (this.zzbyh) {
            return false;
        }
        this.zzaed.zze(p0);
        return false;
    }
}
