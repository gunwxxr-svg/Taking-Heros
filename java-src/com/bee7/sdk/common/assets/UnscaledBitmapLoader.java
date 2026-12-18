package com.bee7.sdk.common.assets;

import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes2.dex */
public class UnscaledBitmapLoader {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class ScreenDPI {
        private static final /* synthetic */ ScreenDPI[] $VALUES = null;
        public static final ScreenDPI DENSITY_HDPI = null;
        public static final ScreenDPI DENSITY_LDPI = null;
        public static final ScreenDPI DENSITY_MDPI = null;
        public static final ScreenDPI DENSITY_TVDPI = null;
        public static final ScreenDPI DENSITY_XHDPI = null;
        public static final ScreenDPI DENSITY_XXHDPI = null;
        public static final ScreenDPI DENSITY_XXXHDPI = null;
        private int density;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/assets/UnscaledBitmapLoader$ScreenDPI;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/assets/UnscaledBitmapLoader$ScreenDPI;-><clinit>()V");
            safedk_UnscaledBitmapLoader$ScreenDPI_clinit_38949b986a1a3921b9da693ae3bf8861();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/assets/UnscaledBitmapLoader$ScreenDPI;-><clinit>()V");
        }

        public static ScreenDPI valueOf(String name) {
            return (ScreenDPI) Enum.valueOf(ScreenDPI.class, name);
        }

        public static ScreenDPI[] values() {
            return (ScreenDPI[]) $VALUES.clone();
        }

        static void safedk_UnscaledBitmapLoader$ScreenDPI_clinit_38949b986a1a3921b9da693ae3bf8861() {
            DENSITY_LDPI = new ScreenDPI("DENSITY_LDPI", 0, 120);
            DENSITY_MDPI = new ScreenDPI("DENSITY_MDPI", 1, GridNativeAdView.MIN_CELL_SIZE_IN_DP);
            DENSITY_TVDPI = new ScreenDPI("DENSITY_TVDPI", 2, 213);
            DENSITY_HDPI = new ScreenDPI("DENSITY_HDPI", 3, PsExtractor.VIDEO_STREAM_MASK);
            DENSITY_XHDPI = new ScreenDPI("DENSITY_XHDPI", 4, FetchService.ACTION_LOGGING);
            DENSITY_XXHDPI = new ScreenDPI("DENSITY_XXHDPI", 5, 480);
            DENSITY_XXXHDPI = new ScreenDPI("DENSITY_XXXHDPI", 6, 640);
            $VALUES = new ScreenDPI[]{DENSITY_LDPI, DENSITY_MDPI, DENSITY_TVDPI, DENSITY_HDPI, DENSITY_XHDPI, DENSITY_XXHDPI, DENSITY_XXXHDPI};
        }

        private ScreenDPI(String str, int i, int density) {
            super(str, i);
            this.density = density;
        }

        public int getDensity() {
            return this.density;
        }
    }
}
