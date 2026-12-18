package com.google.android.gms.ads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes5.dex */
public final class R {

    /* JADX INFO: loaded from: classes3.dex */
    public static final class attr {
        public static final int adSize = 0x7f01008b;
        public static final int adSizes = 0x7f01008c;
        public static final int adUnitId = 0x7f01008d;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class style {
        public static final int Theme_IAPTheme = 0x7f0a0168;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class styleable {
        public static final int[] AdsAttrs = null;
        public static final int AdsAttrs_adSize = 0x00000000;
        public static final int AdsAttrs_adSizes = 0x00000001;
        public static final int AdsAttrs_adUnitId = 0x00000002;

        static {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/R$styleable;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/R$styleable;-><clinit>()V");
            safedk_R$styleable_clinit_511c0ec8bb328f8b3e1706a3f26cfc9c();
            startTimeStats.stopMeasure("Lcom/google/android/gms/ads/R$styleable;-><clinit>()V");
        }

        static void safedk_R$styleable_clinit_511c0ec8bb328f8b3e1706a3f26cfc9c() {
            AdsAttrs = new int[]{com.outfit7.talkingtom.R.attr.adSize, com.outfit7.talkingtom.R.attr.adSizes, com.outfit7.talkingtom.R.attr.adUnitId};
        }
    }
}
