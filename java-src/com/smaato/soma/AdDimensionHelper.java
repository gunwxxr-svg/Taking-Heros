package com.smaato.soma;

/* JADX INFO: loaded from: classes.dex */
public class AdDimensionHelper {
    private static final int DEFAULT_HEIGHT = 50;
    private static final int DEFAULT_WIDTH = 320;
    private static final int LEADERBOARD_HEIGHT = 90;
    private static final int LEADERBOARD_WIDTH = 728;
    private static final int MEDRECT_HEIGHT = 250;
    private static final int MEDRECT_WIDTH = 300;
    private static final int SKYSCRAPER_HEIGHT = 600;
    private static final int SKYSCRAPER_WIDTH = 120;
    private static final int WIDE_SKYSCRAPER_HEIGHT = 600;
    private static final int WIDE_SKYSCRAPER_WIDTH = 160;

    private AdDimensionHelper() {
    }

    public static AdDimension getAdDimensionForValues(int height, int width) {
        if (50 == height && 320 == width) {
            return AdDimension.DEFAULT;
        }
        if (250 == height && 300 == width) {
            return AdDimension.MEDIUMRECTANGLE;
        }
        if (90 == height && LEADERBOARD_WIDTH == width) {
            return AdDimension.LEADERBOARD;
        }
        if (600 == height && SKYSCRAPER_WIDTH == width) {
            return AdDimension.SKYSCRAPER;
        }
        if (600 == height && 160 == width) {
            return AdDimension.WIDESKYSCRAPER;
        }
        return null;
    }
}
