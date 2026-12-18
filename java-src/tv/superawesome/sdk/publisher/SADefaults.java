package tv.superawesome.sdk.publisher;

import tv.superawesome.lib.sasession.defines.SAConfiguration;
import tv.superawesome.lib.sasession.defines.SARTBStartDelay;

/* JADX INFO: loaded from: classes3.dex */
public class SADefaults {
    public static int defaultPlacementId() {
        return 0;
    }

    public static boolean defaultTestMode() {
        return false;
    }

    public static boolean defaultParentalGate() {
        return false;
    }

    public static boolean defaultBumperPage() {
        return false;
    }

    public static SAConfiguration defaultConfiguration() {
        return SAConfiguration.PRODUCTION;
    }

    public static SAOrientation defaultOrientation() {
        return SAOrientation.ANY;
    }

    public static boolean defaultCloseButton() {
        return false;
    }

    public static boolean defaultSmallClick() {
        return false;
    }

    public static boolean defaultCloseAtEnd() {
        return true;
    }

    public static boolean defaultBgColor() {
        return false;
    }

    public static boolean defaultBackButton() {
        return false;
    }

    public static boolean defaultMoatLimitingState() {
        return true;
    }

    public static SARTBStartDelay defaultPlaybackMode() {
        return SARTBStartDelay.PRE_ROLL;
    }

    public static Long defaultClickThreshold() {
        return 5L;
    }
}
