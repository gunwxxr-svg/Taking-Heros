package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.Nullable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ViewSwitcher;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzald;
import com.google.android.gms.internal.ads.zzamt;
import com.google.android.gms.internal.ads.zzaqw;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbx extends ViewSwitcher {
    private final zzald zzaed;

    @Nullable
    private final zzamt zzaee;
    private boolean zzaef;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzbx(Context context, String str, String str2, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, str2, onGlobalLayoutListener, onScrollChangedListener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzbx(Context p1, String p2, String p3, ViewTreeObserver.OnGlobalLayoutListener p4, ViewTreeObserver.OnScrollChangedListener p5, StartTimeStats p6) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/internal/zzbx;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V")) {
            return;
        }
        super(p1);
        this.zzaed = new zzald(p1);
        this.zzaed.setAdUnitId(p2);
        this.zzaed.zzda(p3);
        this.zzaef = true;
        if (p1 instanceof Activity) {
            this.zzaee = new zzamt((Activity) p1, this, p4, p5);
        } else {
            this.zzaee = new zzamt(null, this, p4, p5);
        }
        this.zzaee.zzsc();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->onAttachedToWindow()V");
        safedk_zzbx_onAttachedToWindow_521879d476357d02b230a023ec73cf9f();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->onDetachedFromWindow()V");
        safedk_zzbx_onDetachedFromWindow_4f6ddbbbdfafa9e7914c2f1a1be275c0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->onDetachedFromWindow()V");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_zzbx_onInterceptTouchEvent_0968a858b140291b7ca79ae811b94451 = safedk_zzbx_onInterceptTouchEvent_0968a858b140291b7ca79ae811b94451(motionEvent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_zzbx_onInterceptTouchEvent_0968a858b140291b7ca79ae811b94451;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.ViewAnimator, android.view.ViewGroup
    public final void removeAllViews() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->removeAllViews()V");
        if (!DexBridge.isSDKEnabled(b.j)) {
            super.removeAllViews();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->removeAllViews()V");
        safedk_zzbx_removeAllViews_8af3fd9f79bd3c0c268bb1fa07e4cda7();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->removeAllViews()V");
    }

    protected void safedk_zzbx_onAttachedToWindow_521879d476357d02b230a023ec73cf9f() {
        super.onAttachedToWindow();
        if (this.zzaee != null) {
            this.zzaee.onAttachedToWindow();
        }
    }

    protected void safedk_zzbx_onDetachedFromWindow_4f6ddbbbdfafa9e7914c2f1a1be275c0() {
        super.onDetachedFromWindow();
        if (this.zzaee != null) {
            this.zzaee.onDetachedFromWindow();
        }
    }

    public boolean safedk_zzbx_onInterceptTouchEvent_0968a858b140291b7ca79ae811b94451(MotionEvent p0) {
        if (!this.zzaef) {
            return false;
        }
        this.zzaed.zze(p0);
        return false;
    }

    public void safedk_zzbx_removeAllViews_8af3fd9f79bd3c0c268bb1fa07e4cda7() {
        int i = 0;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            KeyEvent.Callback childAt = getChildAt(i2);
            if (childAt != null && (childAt instanceof zzaqw)) {
                arrayList.add((zzaqw) childAt);
            }
        }
        super.removeAllViews();
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((zzaqw) obj).destroy();
        }
    }

    public zzald safedk_zzbx_zzfr_6cf8e8f7fc0c86585ab5fbdcfda7fdc9() {
        return this.zzaed;
    }

    public void safedk_zzbx_zzfs_ceaf7e9b53c1f32f6950f4187d44aa65() {
        zzakb.v("Disable position monitoring on adFrame.");
        if (this.zzaee != null) {
            this.zzaee.zzsd();
        }
    }

    public void safedk_zzbx_zzft_a32bc4ab530bbadc09de21eb329ec263() {
        zzakb.v("Enable debug gesture detector on adFrame.");
        this.zzaef = true;
    }

    public void safedk_zzbx_zzfu_0724c0e186a8930336fb42b3ebbb7113() {
        zzakb.v("Disable debug gesture detector on adFrame.");
        this.zzaef = false;
    }

    public final zzald zzfr() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->zzfr()Lcom/google/android/gms/internal/ads/zzald;");
        if (!DexBridge.isSDKEnabled(b.j)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->zzfr()Lcom/google/android/gms/internal/ads/zzald;");
        zzald zzaldVarSafedk_zzbx_zzfr_6cf8e8f7fc0c86585ab5fbdcfda7fdc9 = safedk_zzbx_zzfr_6cf8e8f7fc0c86585ab5fbdcfda7fdc9();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->zzfr()Lcom/google/android/gms/internal/ads/zzald;");
        return zzaldVarSafedk_zzbx_zzfr_6cf8e8f7fc0c86585ab5fbdcfda7fdc9;
    }

    public final void zzfs() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->zzfs()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->zzfs()V");
            safedk_zzbx_zzfs_ceaf7e9b53c1f32f6950f4187d44aa65();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->zzfs()V");
        }
    }

    public final void zzft() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->zzft()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->zzft()V");
            safedk_zzbx_zzft_a32bc4ab530bbadc09de21eb329ec263();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->zzft()V");
        }
    }

    public final void zzfu() {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/zzbx;->zzfu()V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/zzbx;->zzfu()V");
            safedk_zzbx_zzfu_0724c0e186a8930336fb42b3ebbb7113();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/zzbx;->zzfu()V");
        }
    }
}
