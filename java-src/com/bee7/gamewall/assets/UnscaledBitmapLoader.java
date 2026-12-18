package com.bee7.gamewall.assets;

import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes4.dex */
public class UnscaledBitmapLoader {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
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
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/assets/UnscaledBitmapLoader$ScreenDPI;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/assets/UnscaledBitmapLoader$ScreenDPI;-><clinit>()V");
            safedk_UnscaledBitmapLoader$ScreenDPI_clinit_1dd43d07ae5f73abdded02910e27d672();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/assets/UnscaledBitmapLoader$ScreenDPI;-><clinit>()V");
        }

        public static ScreenDPI valueOf(String name) {
            return (ScreenDPI) Enum.valueOf(ScreenDPI.class, name);
        }

        public static ScreenDPI[] values() {
            return (ScreenDPI[]) $VALUES.clone();
        }

        static void safedk_UnscaledBitmapLoader$ScreenDPI_clinit_1dd43d07ae5f73abdded02910e27d672() {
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

        public static ScreenDPI parseDensity(String density) {
            if (density.equalsIgnoreCase("ldpi")) {
                return DENSITY_LDPI;
            }
            if (density.equalsIgnoreCase("mdpi")) {
                return DENSITY_MDPI;
            }
            if (density.equalsIgnoreCase("hdpi")) {
                return DENSITY_HDPI;
            }
            if (density.equalsIgnoreCase("xhdpi")) {
                return DENSITY_XHDPI;
            }
            if (density.equalsIgnoreCase("xxhdpi")) {
                return DENSITY_XXHDPI;
            }
            if (density.equalsIgnoreCase("xxxhdpi")) {
                return DENSITY_XXXHDPI;
            }
            throw new RuntimeException("Unable to parse density: " + density);
        }
    }
}
