package tv.superawesome.sdk.publisher;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class SAEvent {
    private static final /* synthetic */ SAEvent[] $VALUES = null;
    public static final SAEvent adAlreadyLoaded = null;
    public static final SAEvent adClicked = null;
    public static final SAEvent adClosed = null;
    public static final SAEvent adEmpty = null;
    public static final SAEvent adEnded = null;
    public static final SAEvent adFailedToLoad = null;
    public static final SAEvent adFailedToShow = null;
    public static final SAEvent adLoaded = null;
    public static final SAEvent adShown = null;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sdk/publisher/SAEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sdk/publisher/SAEvent;-><clinit>()V");
        safedk_SAEvent_clinit_a0eb6c35cbd1e7a2b3e570fb9eab1bd0();
        startTimeStats.stopMeasure("Ltv/superawesome/sdk/publisher/SAEvent;-><clinit>()V");
    }

    private SAEvent(String str, int i) {
        super(str, i);
    }

    public static SAEvent valueOf(String name) {
        return (SAEvent) Enum.valueOf(SAEvent.class, name);
    }

    public static SAEvent[] values() {
        return (SAEvent[]) $VALUES.clone();
    }

    static void safedk_SAEvent_clinit_a0eb6c35cbd1e7a2b3e570fb9eab1bd0() {
        adLoaded = new SAEvent("adLoaded", 0) { // from class: tv.superawesome.sdk.publisher.SAEvent.1
            @Override // java.lang.Enum
            public String toString() {
                return "adLoaded";
            }
        };
        adEmpty = new SAEvent("adEmpty", 1) { // from class: tv.superawesome.sdk.publisher.SAEvent.2
            @Override // java.lang.Enum
            public String toString() {
                return "adEmpty";
            }
        };
        adFailedToLoad = new SAEvent("adFailedToLoad", 2) { // from class: tv.superawesome.sdk.publisher.SAEvent.3
            @Override // java.lang.Enum
            public String toString() {
                return "adFailedToLoad";
            }
        };
        adAlreadyLoaded = new SAEvent("adAlreadyLoaded", 3) { // from class: tv.superawesome.sdk.publisher.SAEvent.4
            @Override // java.lang.Enum
            public String toString() {
                return "adAlreadyLoaded";
            }
        };
        adShown = new SAEvent("adShown", 4) { // from class: tv.superawesome.sdk.publisher.SAEvent.5
            @Override // java.lang.Enum
            public String toString() {
                return "adShown";
            }
        };
        adFailedToShow = new SAEvent("adFailedToShow", 5) { // from class: tv.superawesome.sdk.publisher.SAEvent.6
            @Override // java.lang.Enum
            public String toString() {
                return "adFailedToShow";
            }
        };
        adClicked = new SAEvent("adClicked", 6) { // from class: tv.superawesome.sdk.publisher.SAEvent.7
            @Override // java.lang.Enum
            public String toString() {
                return "adClicked";
            }
        };
        adEnded = new SAEvent("adEnded", 7) { // from class: tv.superawesome.sdk.publisher.SAEvent.8
            @Override // java.lang.Enum
            public String toString() {
                return "adEnded";
            }
        };
        adClosed = new SAEvent("adClosed", 8) { // from class: tv.superawesome.sdk.publisher.SAEvent.9
            @Override // java.lang.Enum
            public String toString() {
                return "adClosed";
            }
        };
        $VALUES = new SAEvent[]{adLoaded, adEmpty, adFailedToLoad, adAlreadyLoaded, adShown, adFailedToShow, adClicked, adEnded, adClosed};
    }
}
