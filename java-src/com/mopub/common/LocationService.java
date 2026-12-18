package com.mopub.common;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.DeviceUtils;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public class LocationService {
    private static volatile LocationService sInstance;

    @Nullable
    @VisibleForTesting
    Location mLastKnownLocation;

    @VisibleForTesting
    long mLocationLastUpdatedMillis;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class LocationAwareness {
        private static final /* synthetic */ LocationAwareness[] $VALUES = null;
        public static final LocationAwareness DISABLED = null;
        public static final LocationAwareness NORMAL = null;
        public static final LocationAwareness TRUNCATED = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/LocationService$LocationAwareness;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/LocationService$LocationAwareness;-><clinit>()V");
            safedk_LocationService$LocationAwareness_clinit_98fdc3aa42e8c1b5c6af84ba8bd870ff();
            startTimeStats.stopMeasure("Lcom/mopub/common/LocationService$LocationAwareness;-><clinit>()V");
        }

        private LocationAwareness(String str, int i) {
            super(str, i);
        }

        public static LocationAwareness valueOf(String name) {
            return (LocationAwareness) Enum.valueOf(LocationAwareness.class, name);
        }

        public static LocationAwareness[] values() {
            return (LocationAwareness[]) $VALUES.clone();
        }

        static void safedk_LocationService$LocationAwareness_clinit_98fdc3aa42e8c1b5c6af84ba8bd870ff() {
            NORMAL = new LocationAwareness("NORMAL", 0);
            TRUNCATED = new LocationAwareness("TRUNCATED", 1);
            DISABLED = new LocationAwareness("DISABLED", 2);
            $VALUES = new LocationAwareness[]{NORMAL, TRUNCATED, DISABLED};
        }

        @Deprecated
        public MoPub.LocationAwareness getNewLocationAwareness() {
            if (this == TRUNCATED) {
                return MoPub.LocationAwareness.TRUNCATED;
            }
            if (this == DISABLED) {
                return MoPub.LocationAwareness.DISABLED;
            }
            return MoPub.LocationAwareness.NORMAL;
        }

        @Deprecated
        public static LocationAwareness fromMoPubLocationAwareness(MoPub.LocationAwareness awareness) {
            if (awareness == MoPub.LocationAwareness.DISABLED) {
                return DISABLED;
            }
            if (awareness == MoPub.LocationAwareness.TRUNCATED) {
                return TRUNCATED;
            }
            return NORMAL;
        }
    }

    private LocationService() {
    }

    @NonNull
    @VisibleForTesting
    static LocationService getInstance() throws Throwable {
        LocationService locationService = sInstance;
        if (locationService == null) {
            synchronized (LocationService.class) {
                try {
                    locationService = sInstance;
                    if (locationService == null) {
                        LocationService locationService2 = new LocationService();
                        try {
                            sInstance = locationService2;
                            locationService = locationService2;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return locationService;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class ValidLocationProvider {
        private static final /* synthetic */ ValidLocationProvider[] $VALUES = null;
        public static final ValidLocationProvider GPS = null;
        public static final ValidLocationProvider NETWORK = null;

        @NonNull
        final String name;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/LocationService$ValidLocationProvider;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/LocationService$ValidLocationProvider;-><clinit>()V");
            safedk_LocationService$ValidLocationProvider_clinit_9c749f85887683fd218b77a1eb3c69f8();
            startTimeStats.stopMeasure("Lcom/mopub/common/LocationService$ValidLocationProvider;-><clinit>()V");
        }

        public static ValidLocationProvider valueOf(String name) {
            return (ValidLocationProvider) Enum.valueOf(ValidLocationProvider.class, name);
        }

        public static ValidLocationProvider[] values() {
            return (ValidLocationProvider[]) $VALUES.clone();
        }

        static void safedk_LocationService$ValidLocationProvider_clinit_9c749f85887683fd218b77a1eb3c69f8() {
            NETWORK = new ValidLocationProvider("NETWORK", 0, "network");
            GPS = new ValidLocationProvider("GPS", 1, "gps");
            $VALUES = new ValidLocationProvider[]{NETWORK, GPS};
        }

        private ValidLocationProvider(@NonNull String str, int i, String name) {
            super(str, i);
            this.name = name;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasRequiredPermissions(@NonNull Context context) {
            switch (AnonymousClass1.$SwitchMap$com$mopub$common$LocationService$ValidLocationProvider[ordinal()]) {
                case 1:
                    return DeviceUtils.isPermissionGranted(context, "android.permission.ACCESS_FINE_LOCATION") || DeviceUtils.isPermissionGranted(context, "android.permission.ACCESS_COARSE_LOCATION");
                case 2:
                    return DeviceUtils.isPermissionGranted(context, "android.permission.ACCESS_FINE_LOCATION");
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.mopub.common.LocationService$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$common$LocationService$ValidLocationProvider = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/LocationService$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/LocationService$1;-><clinit>()V");
                safedk_LocationService$1_clinit_73292cf5a17f74a169b6fe88ba22392d();
                startTimeStats.stopMeasure("Lcom/mopub/common/LocationService$1;-><clinit>()V");
            }
        }

        static void safedk_LocationService$1_clinit_73292cf5a17f74a169b6fe88ba22392d() {
            $SwitchMap$com$mopub$common$LocationService$ValidLocationProvider = new int[ValidLocationProvider.values().length];
            try {
                $SwitchMap$com$mopub$common$LocationService$ValidLocationProvider[ValidLocationProvider.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$common$LocationService$ValidLocationProvider[ValidLocationProvider.GPS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    @Nullable
    public static Location getLastKnownLocation(@NonNull Context context, int locationPrecision, @NonNull MoPub.LocationAwareness locationAwareness) throws Throwable {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(locationAwareness);
        if (locationAwareness == MoPub.LocationAwareness.DISABLED) {
            return null;
        }
        LocationService locationService = getInstance();
        if (isLocationFreshEnough()) {
            return locationService.mLastKnownLocation;
        }
        Location gpsLocation = getLocationFromProvider(context, ValidLocationProvider.GPS);
        Location networkLocation = getLocationFromProvider(context, ValidLocationProvider.NETWORK);
        Location result = getMostRecentValidLocation(gpsLocation, networkLocation);
        if (locationAwareness == MoPub.LocationAwareness.TRUNCATED) {
            truncateLocationLatLon(result, locationPrecision);
        }
        locationService.mLastKnownLocation = result;
        locationService.mLocationLastUpdatedMillis = SystemClock.elapsedRealtime();
        return result;
    }

    @Nullable
    @VisibleForTesting
    static Location getLocationFromProvider(@NonNull Context context, @NonNull ValidLocationProvider provider) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(provider);
        if (!provider.hasRequiredPermissions(context)) {
            return null;
        }
        LocationManager locationManager = (LocationManager) context.getSystemService(i.LOCATION);
        try {
            return locationManager.getLastKnownLocation(provider.toString());
        } catch (IllegalArgumentException e) {
            MoPubLog.d("Failed to retrieve location: device has no " + provider.toString() + " location provider.");
            return null;
        } catch (NullPointerException e2) {
            MoPubLog.d("Failed to retrieve location: device has no " + provider.toString() + " location provider.");
            return null;
        } catch (SecurityException e3) {
            MoPubLog.d("Failed to retrieve location from " + provider.toString() + " provider: access appears to be disabled.");
            return null;
        }
    }

    @Nullable
    @VisibleForTesting
    static Location getMostRecentValidLocation(@Nullable Location a, @Nullable Location b) {
        if (a == null) {
            return b;
        }
        return (b == null || a.getTime() > b.getTime()) ? a : b;
    }

    @VisibleForTesting
    static void truncateLocationLatLon(@Nullable Location location, int precision) {
        if (location != null && precision >= 0) {
            double lat = location.getLatitude();
            double truncatedLat = BigDecimal.valueOf(lat).setScale(precision, 5).doubleValue();
            location.setLatitude(truncatedLat);
            double lon = location.getLongitude();
            double truncatedLon = BigDecimal.valueOf(lon).setScale(precision, 5).doubleValue();
            location.setLongitude(truncatedLon);
        }
    }

    private static boolean isLocationFreshEnough() throws Throwable {
        LocationService locationService = getInstance();
        return locationService.mLastKnownLocation != null && SystemClock.elapsedRealtime() - locationService.mLocationLastUpdatedMillis <= MoPub.getMinimumLocationRefreshTimeMillis();
    }

    @VisibleForTesting
    @Deprecated
    public static void clearLastKnownLocation() {
        getInstance().mLastKnownLocation = null;
    }
}
