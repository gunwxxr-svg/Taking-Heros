package com.unity3d.ads;

import android.app.Activity;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsThreadBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adunit.AdUnitOpen;
import com.unity3d.ads.api.AdUnit;
import com.unity3d.ads.api.Broadcast;
import com.unity3d.ads.api.Cache;
import com.unity3d.ads.api.Connectivity;
import com.unity3d.ads.api.DeviceInfo;
import com.unity3d.ads.api.Intent;
import com.unity3d.ads.api.Lifecycle;
import com.unity3d.ads.api.Listener;
import com.unity3d.ads.api.Placement;
import com.unity3d.ads.api.Preferences;
import com.unity3d.ads.api.Purchasing;
import com.unity3d.ads.api.Request;
import com.unity3d.ads.api.Resolve;
import com.unity3d.ads.api.Sdk;
import com.unity3d.ads.api.SensorInfo;
import com.unity3d.ads.api.Storage;
import com.unity3d.ads.api.VideoPlayer;
import com.unity3d.ads.api.WebPlayer;
import com.unity3d.ads.configuration.Configuration;
import com.unity3d.ads.configuration.EnvironmentCheck;
import com.unity3d.ads.configuration.InitializeThread;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.properties.ClientProperties;
import com.unity3d.ads.properties.SdkProperties;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class UnityAds {
    private static boolean _configurationInitialized;
    private static boolean _debugMode;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/UnityAds;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;-><clinit>()V");
            safedk_UnityAds_clinit_294eafbd0eb77bc95cd939ad92d1d9bb();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;-><clinit>()V");
        }
    }

    static void safedk_UnityAds_clinit_294eafbd0eb77bc95cd939ad92d1d9bb() {
        _configurationInitialized = false;
        _debugMode = false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class FinishState {
        private static final /* synthetic */ FinishState[] $VALUES = null;
        public static final FinishState COMPLETED = null;
        public static final FinishState ERROR = null;
        public static final FinishState SKIPPED = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/UnityAds$FinishState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$FinishState;-><clinit>()V");
            safedk_UnityAds$FinishState_clinit_98f83f3170ab6dea32425d4094be7db9();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$FinishState;-><clinit>()V");
        }

        private FinishState(String str, int i) {
            super(str, i);
        }

        public static FinishState valueOf(String name) {
            return (FinishState) Enum.valueOf(FinishState.class, name);
        }

        public static FinishState[] values() {
            return (FinishState[]) $VALUES.clone();
        }

        static void safedk_UnityAds$FinishState_clinit_98f83f3170ab6dea32425d4094be7db9() {
            ERROR = new FinishState("ERROR", 0);
            SKIPPED = new FinishState("SKIPPED", 1);
            COMPLETED = new FinishState("COMPLETED", 2);
            $VALUES = new FinishState[]{ERROR, SKIPPED, COMPLETED};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class PlacementState {
        private static final /* synthetic */ PlacementState[] $VALUES = null;
        public static final PlacementState DISABLED = null;
        public static final PlacementState NOT_AVAILABLE = null;
        public static final PlacementState NO_FILL = null;
        public static final PlacementState READY = null;
        public static final PlacementState WAITING = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/UnityAds$PlacementState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$PlacementState;-><clinit>()V");
            safedk_UnityAds$PlacementState_clinit_521d12b7ec657754cbb7ab2405203284();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$PlacementState;-><clinit>()V");
        }

        private PlacementState(String str, int i) {
            super(str, i);
        }

        public static PlacementState valueOf(String name) {
            return (PlacementState) Enum.valueOf(PlacementState.class, name);
        }

        public static PlacementState[] values() {
            return (PlacementState[]) $VALUES.clone();
        }

        static void safedk_UnityAds$PlacementState_clinit_521d12b7ec657754cbb7ab2405203284() {
            READY = new PlacementState("READY", 0);
            NOT_AVAILABLE = new PlacementState("NOT_AVAILABLE", 1);
            DISABLED = new PlacementState("DISABLED", 2);
            WAITING = new PlacementState("WAITING", 3);
            NO_FILL = new PlacementState("NO_FILL", 4);
            $VALUES = new PlacementState[]{READY, NOT_AVAILABLE, DISABLED, WAITING, NO_FILL};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class UnityAdsError {
        private static final /* synthetic */ UnityAdsError[] $VALUES = null;
        public static final UnityAdsError AD_BLOCKER_DETECTED = null;
        public static final UnityAdsError DEVICE_ID_ERROR = null;
        public static final UnityAdsError FILE_IO_ERROR = null;
        public static final UnityAdsError INITIALIZE_FAILED = null;
        public static final UnityAdsError INIT_SANITY_CHECK_FAIL = null;
        public static final UnityAdsError INTERNAL_ERROR = null;
        public static final UnityAdsError INVALID_ARGUMENT = null;
        public static final UnityAdsError NOT_INITIALIZED = null;
        public static final UnityAdsError SHOW_ERROR = null;
        public static final UnityAdsError VIDEO_PLAYER_ERROR = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/UnityAds$UnityAdsError;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds$UnityAdsError;-><clinit>()V");
            safedk_UnityAds$UnityAdsError_clinit_bb14ee50647fefab97ddc8ea0e35aebc();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds$UnityAdsError;-><clinit>()V");
        }

        private UnityAdsError(String str, int i) {
            super(str, i);
        }

        public static UnityAdsError valueOf(String name) {
            return (UnityAdsError) Enum.valueOf(UnityAdsError.class, name);
        }

        public static UnityAdsError[] values() {
            return (UnityAdsError[]) $VALUES.clone();
        }

        static void safedk_UnityAds$UnityAdsError_clinit_bb14ee50647fefab97ddc8ea0e35aebc() {
            NOT_INITIALIZED = new UnityAdsError("NOT_INITIALIZED", 0);
            INITIALIZE_FAILED = new UnityAdsError("INITIALIZE_FAILED", 1);
            INVALID_ARGUMENT = new UnityAdsError("INVALID_ARGUMENT", 2);
            VIDEO_PLAYER_ERROR = new UnityAdsError("VIDEO_PLAYER_ERROR", 3);
            INIT_SANITY_CHECK_FAIL = new UnityAdsError("INIT_SANITY_CHECK_FAIL", 4);
            AD_BLOCKER_DETECTED = new UnityAdsError("AD_BLOCKER_DETECTED", 5);
            FILE_IO_ERROR = new UnityAdsError("FILE_IO_ERROR", 6);
            DEVICE_ID_ERROR = new UnityAdsError("DEVICE_ID_ERROR", 7);
            SHOW_ERROR = new UnityAdsError("SHOW_ERROR", 8);
            INTERNAL_ERROR = new UnityAdsError("INTERNAL_ERROR", 9);
            $VALUES = new UnityAdsError[]{NOT_INITIALIZED, INITIALIZE_FAILED, INVALID_ARGUMENT, VIDEO_PLAYER_ERROR, INIT_SANITY_CHECK_FAIL, AD_BLOCKER_DETECTED, FILE_IO_ERROR, DEVICE_ID_ERROR, SHOW_ERROR, INTERNAL_ERROR};
        }
    }

    public static void initialize(Activity activity, String gameId, IUnityAdsListener listener) {
        initialize(activity, gameId, listener, false);
    }

    public static void initialize(Activity activity, String gameId, IUnityAdsListener listener, boolean testMode) {
        DeviceLog.entered();
        if (_configurationInitialized) {
            if (ClientProperties.getGameId() != null && !ClientProperties.getGameId().equals(gameId)) {
                DeviceLog.warning("You are trying to re-initialize with a different gameId");
                return;
            }
            return;
        }
        _configurationInitialized = true;
        if (!isSupported()) {
            DeviceLog.error("Error while initializing Unity Ads: device is not supported");
            return;
        }
        SdkProperties.setInitializationTime(System.currentTimeMillis());
        if (gameId == null || gameId.length() == 0) {
            DeviceLog.error("Error while initializing Unity Ads: empty game ID, halting Unity Ads init");
            if (listener != null) {
                listener.onUnityAdsError(UnityAdsError.INVALID_ARGUMENT, "Empty game ID");
                return;
            }
            return;
        }
        if (activity == null) {
            DeviceLog.error("Error while initializing Unity Ads: null activity, halting Unity Ads init");
            if (listener != null) {
                listener.onUnityAdsError(UnityAdsError.INVALID_ARGUMENT, "Null activity");
                return;
            }
            return;
        }
        if (testMode) {
            DeviceLog.info("Initializing Unity Ads " + SdkProperties.getVersionName() + " (" + SdkProperties.getVersionCode() + ") with game id " + gameId + " in test mode");
        } else {
            DeviceLog.info("Initializing Unity Ads " + SdkProperties.getVersionName() + " (" + SdkProperties.getVersionCode() + ") with game id " + gameId + " in production mode");
        }
        setDebugMode(_debugMode);
        ClientProperties.setGameId(gameId);
        ClientProperties.setListener(listener);
        ClientProperties.setApplicationContext(activity.getApplicationContext());
        ClientProperties.setApplication(activity.getApplication());
        SdkProperties.setTestMode(testMode);
        if (EnvironmentCheck.isEnvironmentOk()) {
            DeviceLog.info("Unity Ads environment check OK");
            Configuration configuration = new Configuration();
            Class[] apiClassList = {AdUnit.class, Broadcast.class, Cache.class, Connectivity.class, DeviceInfo.class, Listener.class, Storage.class, Sdk.class, Request.class, Resolve.class, VideoPlayer.class, Placement.class, Intent.class, Lifecycle.class, WebPlayer.class, Preferences.class, Purchasing.class, SensorInfo.class};
            configuration.setWebAppApiClassList(apiClassList);
            InitializeThread.initialize(configuration);
            return;
        }
        DeviceLog.error("Error during Unity Ads environment check, halting Unity Ads init");
        if (listener != null) {
            listener.onUnityAdsError(UnityAdsError.INIT_SANITY_CHECK_FAIL, "Unity Ads init environment check failed");
        }
    }

    public static boolean isInitialized() {
        return SdkProperties.isInitialized();
    }

    public static void setListener(IUnityAdsListener listener) {
        ClientProperties.setListener(listener);
    }

    public static IUnityAdsListener getListener() {
        return ClientProperties.getListener();
    }

    public static boolean isSupported() {
        return Build.VERSION.SDK_INT >= 16;
    }

    public static String getVersion() {
        return SdkProperties.getVersionName();
    }

    public static boolean isReady() {
        return isSupported() && isInitialized() && com.unity3d.ads.placement.Placement.isReady();
    }

    public static boolean isReady(String placementId) {
        return isSupported() && isInitialized() && placementId != null && com.unity3d.ads.placement.Placement.isReady(placementId);
    }

    public static PlacementState getPlacementState() {
        return (isSupported() && isInitialized()) ? com.unity3d.ads.placement.Placement.getPlacementState() : PlacementState.NOT_AVAILABLE;
    }

    public static PlacementState getPlacementState(String placementId) {
        return (isSupported() && isInitialized() && placementId != null) ? com.unity3d.ads.placement.Placement.getPlacementState(placementId) : PlacementState.NOT_AVAILABLE;
    }

    public static void show(Activity activity) {
        show(activity, com.unity3d.ads.placement.Placement.getDefaultPlacement());
    }

    public static void show(final Activity activity, final String placementId) {
        if (activity == null) {
            handleShowError(placementId, UnityAdsError.INVALID_ARGUMENT, "Activity must not be null");
            return;
        }
        if (isReady(placementId)) {
            DeviceLog.info("Unity Ads opening new ad unit for placement " + placementId);
            ClientProperties.setActivity(activity);
            UnityAdsThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.unity3d.ads.UnityAds.1
                @Override // java.lang.Runnable
                public void run() {
                    Activity activity2 = activity;
                    Activity activity3 = activity;
                    Display defaultDisplay = ((WindowManager) activity2.getSystemService("window")).getDefaultDisplay();
                    JSONObject options = new JSONObject();
                    try {
                        options.put("requestedOrientation", activity.getRequestedOrientation());
                        JSONObject display = new JSONObject();
                        display.put("rotation", defaultDisplay.getRotation());
                        if (Build.VERSION.SDK_INT >= 13) {
                            Point displaySize = new Point();
                            defaultDisplay.getSize(displaySize);
                            display.put("width", displaySize.x);
                            display.put("height", displaySize.y);
                        } else {
                            display.put("width", defaultDisplay.getWidth());
                            display.put("height", defaultDisplay.getHeight());
                        }
                        options.put("display", display);
                    } catch (JSONException e) {
                        DeviceLog.exception("JSON error while constructing show options", e);
                    }
                    try {
                        if (!AdUnitOpen.open(placementId, options)) {
                            UnityAds.handleShowError(placementId, UnityAdsError.INTERNAL_ERROR, "Webapp timeout, shutting down Unity Ads");
                            InitializeThread.reset();
                        }
                    } catch (NoSuchMethodException exception) {
                        DeviceLog.exception("Could not get callback method", exception);
                        UnityAds.handleShowError(placementId, UnityAdsError.SHOW_ERROR, "Could not get com.unity3d.ads.properties.showCallback method");
                    }
                }
            }));
        } else {
            if (placementId == null) {
                throw new IllegalArgumentException("PlacementID is null");
            }
            if (!isSupported()) {
                handleShowError(placementId, UnityAdsError.NOT_INITIALIZED, "Unity Ads is not supported for this device");
            } else if (!isInitialized()) {
                handleShowError(placementId, UnityAdsError.NOT_INITIALIZED, "Unity Ads is not initialized");
            } else {
                handleShowError(placementId, UnityAdsError.SHOW_ERROR, "Placement \"" + placementId + "\" is not ready");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleShowError(final String placementId, final UnityAdsError error, String message) {
        final String errorMessage = "Unity Ads show failed: " + message;
        DeviceLog.error(errorMessage);
        final IUnityAdsListener listener = ClientProperties.getListener();
        if (listener != null) {
            Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.UnityAds.2
                @Override // java.lang.Runnable
                public void run() {
                    listener.onUnityAdsError(error, errorMessage);
                    listener.onUnityAdsFinish(placementId, FinishState.ERROR);
                }
            });
        }
    }

    public static void setDebugMode(boolean debugMode) {
        _debugMode = debugMode;
        if (debugMode) {
            DeviceLog.setLogLevel(8);
        } else {
            DeviceLog.setLogLevel(4);
        }
    }

    public static boolean getDebugMode() {
        return _debugMode;
    }
}
