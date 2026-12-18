package com.google.android.gms.ads.internal.overlay;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzkb;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@zzadh
public final class zzo extends FrameLayout implements View.OnClickListener {
    private final ImageButton zzbyy;
    private final zzw zzbyz;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzo(Context context, zzp zzpVar, @Nullable zzw zzwVar) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzo;-><init>(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/zzp;Lcom/google/android/gms/ads/internal/overlay/zzw;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, zzpVar, zzwVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/overlay/zzo;-><init>(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/zzp;Lcom/google/android/gms/ads/internal/overlay/zzw;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzo(Context p1, zzp p2, zzw p3, StartTimeStats p4) {
        super(p1);
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzo;-><init>(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/zzp;Lcom/google/android/gms/ads/internal/overlay/zzw;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/internal/overlay/zzo;-><init>(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/zzp;Lcom/google/android/gms/ads/internal/overlay/zzw;)V")) {
            return;
        }
        super(p1);
        this.zzbyz = p3;
        setOnClickListener(this);
        this.zzbyy = new ImageButton(p1);
        this.zzbyy.setImageResource(R.drawable.btn_dialog);
        this.zzbyy.setBackgroundColor(0);
        this.zzbyy.setOnClickListener(this);
        ImageButton imageButton = this.zzbyy;
        zzkb.zzif();
        int iZza = zzamu.zza(p1, p2.paddingLeft);
        zzkb.zzif();
        int iZza2 = zzamu.zza(p1, 0);
        zzkb.zzif();
        int iZza3 = zzamu.zza(p1, p2.paddingRight);
        zzkb.zzif();
        imageButton.setPadding(iZza, iZza2, iZza3, zzamu.zza(p1, p2.paddingBottom));
        this.zzbyy.setContentDescription("Interstitial close button");
        zzkb.zzif();
        zzamu.zza(p1, p2.size);
        ImageButton imageButton2 = this.zzbyy;
        zzkb.zzif();
        int iZza4 = zzamu.zza(p1, p2.size + p2.paddingLeft + p2.paddingRight);
        zzkb.zzif();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iZza4, zzamu.zza(p1, p2.size + p2.paddingBottom), 17);
        if (imageButton2 != null) {
            addView(imageButton2, layoutParams);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzo;->onClick(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/overlay/zzo;->onClick(Landroid/view/View;)V");
            safedk_zzo_onClick_fd2ba17dc3714536704ec04594435e8a(view);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/overlay/zzo;->onClick(Landroid/view/View;)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.j)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_zzo_onClick_fd2ba17dc3714536704ec04594435e8a(View p0) {
        if (this.zzbyz != null) {
            this.zzbyz.zzni();
        }
    }

    public void safedk_zzo_zzu_c8e12584c9de111dd52345b8f0f37631(boolean p0) {
        if (p0) {
            this.zzbyy.setVisibility(8);
        } else {
            this.zzbyy.setVisibility(0);
        }
    }

    public final void zzu(boolean z) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzo;->zzu(Z)V");
        if (DexBridge.isSDKEnabled(b.j)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/internal/overlay/zzo;->zzu(Z)V");
            safedk_zzo_zzu_c8e12584c9de111dd52345b8f0f37631(z);
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/overlay/zzo;->zzu(Z)V");
        }
    }
}
