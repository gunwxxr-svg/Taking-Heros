package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.model.BannerPlacement;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.model.PlacementAvailabilitySettings;
import com.ironsource.mediationsdk.model.PlacementCappingType;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class CappingManager {
    private static final String CAPPING_TIME_THRESHOLD = "CappingManager.CAPPING_TIME_THRESHOLD";
    private static final String CAPPING_TYPE = "CappingManager.CAPPING_TYPE";
    private static final String CURRENT_NUMBER_OF_SHOWS = "CappingManager.CURRENT_NUMBER_OF_SHOWS";
    private static final String IS_CAPPING_ENABLED = "CappingManager.IS_CAPPING_ENABLED";
    private static final String IS_DELIVERY_ENABLED = "CappingManager.IS_DELIVERY_ENABLED";
    private static final String IS_PACING_ENABLED = "CappingManager.IS_PACING_ENABLED";
    private static final String MAX_NUMBER_OF_SHOWS = "CappingManager.MAX_NUMBER_OF_SHOWS";
    private static final String SECONDS_BETWEEN_SHOWS = "CappingManager.SECONDS_BETWEEN_SHOWS";
    private static final String TIME_OF_THE_PREVIOUS_SHOW = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    public static synchronized void addCappingInfo(Context context, InterstitialPlacement placement) {
        if (context != null && placement != null) {
            PlacementAvailabilitySettings availabilitySettings = placement.getPlacementAvailabilitySettings();
            if (availabilitySettings != null) {
                addCappingInfo(context, "Interstitial", placement.getPlacementName(), availabilitySettings);
            }
        }
    }

    public static synchronized void addCappingInfo(Context context, Placement placement) {
        if (context != null && placement != null) {
            PlacementAvailabilitySettings availabilitySettings = placement.getPlacementAvailabilitySettings();
            if (availabilitySettings != null) {
                addCappingInfo(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName(), availabilitySettings);
            }
        }
    }

    public static synchronized void addCappingInfo(Context context, BannerPlacement placement) {
        if (context != null && placement != null) {
            PlacementAvailabilitySettings availabilitySettings = placement.getPlacementAvailabilitySettings();
            if (availabilitySettings != null) {
                addCappingInfo(context, IronSourceConstants.BANNER_AD_UNIT, placement.getPlacementName(), availabilitySettings);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0007, B:11:0x0011, B:8:0x000d), top: B:16:0x0007 }] */
    public static synchronized ECappingStatus isPlacementCapped(Context context, InterstitialPlacement placement) {
        ECappingStatus eCappingStatusIsPlacementCapped;
        if (context == null || placement == null) {
            eCappingStatusIsPlacementCapped = ECappingStatus.NOT_CAPPED;
        } else if (placement.getPlacementAvailabilitySettings() == null) {
            eCappingStatusIsPlacementCapped = ECappingStatus.NOT_CAPPED;
        } else {
            eCappingStatusIsPlacementCapped = isPlacementCapped(context, "Interstitial", placement.getPlacementName());
        }
        throw th;
        return eCappingStatusIsPlacementCapped;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0007, B:11:0x0011, B:8:0x000d), top: B:16:0x0007 }] */
    public static synchronized ECappingStatus isPlacementCapped(Context context, BannerPlacement placement) {
        ECappingStatus eCappingStatusIsPlacementCapped;
        if (context == null || placement == null) {
            eCappingStatusIsPlacementCapped = ECappingStatus.NOT_CAPPED;
        } else if (placement.getPlacementAvailabilitySettings() == null) {
            eCappingStatusIsPlacementCapped = ECappingStatus.NOT_CAPPED;
        } else {
            eCappingStatusIsPlacementCapped = isPlacementCapped(context, IronSourceConstants.BANNER_AD_UNIT, placement.getPlacementName());
        }
        throw th;
        return eCappingStatusIsPlacementCapped;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0007, B:11:0x0011, B:8:0x000d), top: B:16:0x0007 }] */
    public static synchronized ECappingStatus isPlacementCapped(Context context, Placement placement) {
        ECappingStatus eCappingStatusIsPlacementCapped;
        if (context == null || placement == null) {
            eCappingStatusIsPlacementCapped = ECappingStatus.NOT_CAPPED;
        } else if (placement.getPlacementAvailabilitySettings() == null) {
            eCappingStatusIsPlacementCapped = ECappingStatus.NOT_CAPPED;
        } else {
            eCappingStatusIsPlacementCapped = isPlacementCapped(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName());
        }
        throw th;
        return eCappingStatusIsPlacementCapped;
    }

    public static synchronized void incrementShowCounter(Context context, InterstitialPlacement placement) {
        if (placement != null) {
            incrementShowCounter(context, "Interstitial", placement.getPlacementName());
        }
    }

    public static synchronized void incrementShowCounter(Context context, Placement placement) {
        if (placement != null) {
            incrementShowCounter(context, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, placement.getPlacementName());
        }
    }

    public static synchronized void incrementShowCounter(Context context, String placementName) {
        if (!TextUtils.isEmpty(placementName)) {
            incrementShowCounter(context, IronSourceConstants.BANNER_AD_UNIT, placementName);
        }
    }

    private static String constructSharedPrefsKey(String adUnit, String baseConst, String placementName) {
        return adUnit + "_" + baseConst + "_" + placementName;
    }

    private static ECappingStatus isPlacementCapped(Context context, String adUnit, String placementName) {
        long currentTime = System.currentTimeMillis();
        String deliveryKey = constructSharedPrefsKey(adUnit, IS_DELIVERY_ENABLED, placementName);
        boolean isDeliveryEnabled = IronSourceUtils.getBooleanFromSharedPrefs(context, deliveryKey, true);
        if (!isDeliveryEnabled) {
            return ECappingStatus.CAPPED_PER_DELIVERY;
        }
        String isPacingEnabledKey = constructSharedPrefsKey(adUnit, IS_PACING_ENABLED, placementName);
        boolean isPacingEnabled = IronSourceUtils.getBooleanFromSharedPrefs(context, isPacingEnabledKey, false);
        if (isPacingEnabled) {
            String timeOfPreviousShowKey = constructSharedPrefsKey(adUnit, TIME_OF_THE_PREVIOUS_SHOW, placementName);
            long timeOfPreviousShow = IronSourceUtils.getLongFromSharedPrefs(context, timeOfPreviousShowKey, 0L);
            String secondsBetweenShowsKey = constructSharedPrefsKey(adUnit, SECONDS_BETWEEN_SHOWS, placementName);
            int secondsBetweenShows = IronSourceUtils.getIntFromSharedPrefs(context, secondsBetweenShowsKey, 0);
            if (currentTime - timeOfPreviousShow < secondsBetweenShows * 1000) {
                return ECappingStatus.CAPPED_PER_PACE;
            }
        }
        String isCappingEnabledKey = constructSharedPrefsKey(adUnit, IS_CAPPING_ENABLED, placementName);
        boolean isCappingEnabled = IronSourceUtils.getBooleanFromSharedPrefs(context, isCappingEnabledKey, false);
        if (isCappingEnabled) {
            String maxNumberOfShowsKey = constructSharedPrefsKey(adUnit, MAX_NUMBER_OF_SHOWS, placementName);
            int maxNumberOfShows = IronSourceUtils.getIntFromSharedPrefs(context, maxNumberOfShowsKey, 0);
            String currentNumberOfShowsKey = constructSharedPrefsKey(adUnit, CURRENT_NUMBER_OF_SHOWS, placementName);
            int currentNumberOfShows = IronSourceUtils.getIntFromSharedPrefs(context, currentNumberOfShowsKey, 0);
            String timeThresholdKey = constructSharedPrefsKey(adUnit, CAPPING_TIME_THRESHOLD, placementName);
            long timeThreshold = IronSourceUtils.getLongFromSharedPrefs(context, timeThresholdKey, 0L);
            if (currentTime >= timeThreshold) {
                IronSourceUtils.saveIntToSharedPrefs(context, currentNumberOfShowsKey, 0);
                IronSourceUtils.saveLongToSharedPrefs(context, timeThresholdKey, 0L);
            } else if (currentNumberOfShows >= maxNumberOfShows) {
                return ECappingStatus.CAPPED_PER_COUNT;
            }
        }
        return ECappingStatus.NOT_CAPPED;
    }

    private static void incrementShowCounter(Context context, String adUnit, String placementName) {
        String isPacingEnabledKey = constructSharedPrefsKey(adUnit, IS_PACING_ENABLED, placementName);
        boolean isPacingEnabled = IronSourceUtils.getBooleanFromSharedPrefs(context, isPacingEnabledKey, false);
        if (isPacingEnabled) {
            long currentTime = System.currentTimeMillis();
            String timeOfPreviousShowKey = constructSharedPrefsKey(adUnit, TIME_OF_THE_PREVIOUS_SHOW, placementName);
            IronSourceUtils.saveLongToSharedPrefs(context, timeOfPreviousShowKey, currentTime);
        }
        String isCappingEnabledKey = constructSharedPrefsKey(adUnit, IS_CAPPING_ENABLED, placementName);
        boolean isCappingEnabled = IronSourceUtils.getBooleanFromSharedPrefs(context, isCappingEnabledKey, false);
        if (isCappingEnabled) {
            String maxNumberOfShowsKey = constructSharedPrefsKey(adUnit, MAX_NUMBER_OF_SHOWS, placementName);
            IronSourceUtils.getIntFromSharedPrefs(context, maxNumberOfShowsKey, 0);
            String currentNumberOfShowsKey = constructSharedPrefsKey(adUnit, CURRENT_NUMBER_OF_SHOWS, placementName);
            int currentNumberOfShows = IronSourceUtils.getIntFromSharedPrefs(context, currentNumberOfShowsKey, 0);
            boolean isFirstShow = currentNumberOfShows == 0;
            if (isFirstShow) {
                String cappingTypeKey = constructSharedPrefsKey(adUnit, CAPPING_TYPE, placementName);
                String cappingTypeString = IronSourceUtils.getStringFromSharedPrefs(context, cappingTypeKey, PlacementCappingType.PER_DAY.toString());
                PlacementCappingType cappingType = null;
                for (PlacementCappingType type : PlacementCappingType.values()) {
                    if (type.value.equals(cappingTypeString)) {
                        cappingType = type;
                        break;
                    }
                }
                long timeThreshold = initTimeThreshold(cappingType);
                String timeThresholdKey = constructSharedPrefsKey(adUnit, CAPPING_TIME_THRESHOLD, placementName);
                IronSourceUtils.saveLongToSharedPrefs(context, timeThresholdKey, timeThreshold);
            }
            IronSourceUtils.saveIntToSharedPrefs(context, currentNumberOfShowsKey, currentNumberOfShows + 1);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.utils.CappingManager$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$mediationsdk$model$PlacementCappingType = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/utils/CappingManager$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(b.e)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/utils/CappingManager$1;-><clinit>()V");
                safedk_CappingManager$1_clinit_41532de8898e5792f2e0fc89f9a604b6();
                startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/utils/CappingManager$1;-><clinit>()V");
            }
        }

        static void safedk_CappingManager$1_clinit_41532de8898e5792f2e0fc89f9a604b6() {
            $SwitchMap$com$ironsource$mediationsdk$model$PlacementCappingType = new int[PlacementCappingType.values().length];
            try {
                $SwitchMap$com$ironsource$mediationsdk$model$PlacementCappingType[PlacementCappingType.PER_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$ironsource$mediationsdk$model$PlacementCappingType[PlacementCappingType.PER_HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private static long initTimeThreshold(PlacementCappingType cappingType) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        switch (AnonymousClass1.$SwitchMap$com$ironsource$mediationsdk$model$PlacementCappingType[cappingType.ordinal()]) {
            case 1:
                calendar.set(14, 0);
                calendar.set(13, 0);
                calendar.set(12, 0);
                calendar.set(11, 0);
                calendar.add(6, 1);
                break;
            case 2:
                calendar.set(14, 0);
                calendar.set(13, 0);
                calendar.set(12, 0);
                calendar.add(11, 1);
                break;
        }
        return calendar.getTimeInMillis();
    }

    private static void addCappingInfo(Context context, String adUnit, String placementName, PlacementAvailabilitySettings availabilitySettings) {
        boolean isDeliveryEnabled = availabilitySettings.isDeliveryEnabled();
        String deliveryKey = constructSharedPrefsKey(adUnit, IS_DELIVERY_ENABLED, placementName);
        IronSourceUtils.saveBooleanToSharedPrefs(context, deliveryKey, isDeliveryEnabled);
        if (isDeliveryEnabled) {
            boolean isCappingEnabled = availabilitySettings.isCappingEnabled();
            String isCappingEnabledKey = constructSharedPrefsKey(adUnit, IS_CAPPING_ENABLED, placementName);
            IronSourceUtils.saveBooleanToSharedPrefs(context, isCappingEnabledKey, isCappingEnabled);
            if (isCappingEnabled) {
                int maxNumberOfShows = availabilitySettings.getCappingValue();
                String maxNumberOfShowsKey = constructSharedPrefsKey(adUnit, MAX_NUMBER_OF_SHOWS, placementName);
                IronSourceUtils.saveIntToSharedPrefs(context, maxNumberOfShowsKey, maxNumberOfShows);
                PlacementCappingType cappingType = availabilitySettings.getCappingType();
                String cappingTypeKey = constructSharedPrefsKey(adUnit, CAPPING_TYPE, placementName);
                IronSourceUtils.saveStringToSharedPrefs(context, cappingTypeKey, cappingType.toString());
            }
            boolean isPacingEnabled = availabilitySettings.isPacingEnabled();
            String isPacingEnabledKey = constructSharedPrefsKey(adUnit, IS_PACING_ENABLED, placementName);
            IronSourceUtils.saveBooleanToSharedPrefs(context, isPacingEnabledKey, isPacingEnabled);
            if (isPacingEnabled) {
                int secondsBetweenShows = availabilitySettings.getPacingValue();
                String secondsBetweenShowsKey = constructSharedPrefsKey(adUnit, SECONDS_BETWEEN_SHOWS, placementName);
                IronSourceUtils.saveIntToSharedPrefs(context, secondsBetweenShowsKey, secondsBetweenShows);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class ECappingStatus {
        private static final /* synthetic */ ECappingStatus[] $VALUES = null;
        public static final ECappingStatus CAPPED_PER_COUNT = null;
        public static final ECappingStatus CAPPED_PER_DELIVERY = null;
        public static final ECappingStatus CAPPED_PER_PACE = null;
        public static final ECappingStatus NOT_CAPPED = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/utils/CappingManager$ECappingStatus;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/utils/CappingManager$ECappingStatus;-><clinit>()V");
            safedk_CappingManager$ECappingStatus_clinit_13e6f42982ab861e9d1bc3e8b41fe947();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/utils/CappingManager$ECappingStatus;-><clinit>()V");
        }

        private ECappingStatus(String str, int i) {
            super(str, i);
        }

        public static ECappingStatus valueOf(String name) {
            return (ECappingStatus) Enum.valueOf(ECappingStatus.class, name);
        }

        public static ECappingStatus[] values() {
            return (ECappingStatus[]) $VALUES.clone();
        }

        static void safedk_CappingManager$ECappingStatus_clinit_13e6f42982ab861e9d1bc3e8b41fe947() {
            CAPPED_PER_DELIVERY = new ECappingStatus("CAPPED_PER_DELIVERY", 0);
            CAPPED_PER_COUNT = new ECappingStatus("CAPPED_PER_COUNT", 1);
            CAPPED_PER_PACE = new ECappingStatus("CAPPED_PER_PACE", 2);
            NOT_CAPPED = new ECappingStatus("NOT_CAPPED", 3);
            $VALUES = new ECappingStatus[]{CAPPED_PER_DELIVERY, CAPPED_PER_COUNT, CAPPED_PER_PACE, NOT_CAPPED};
        }
    }
}
