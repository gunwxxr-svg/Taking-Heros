package com.unity3d.ads.api;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.util.SparseArray;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.device.Device;
import com.unity3d.ads.device.DeviceError;
import com.unity3d.ads.device.IVolumeChangeListener;
import com.unity3d.ads.device.VolumeChange;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.properties.ClientProperties;
import com.unity3d.ads.webview.WebViewApp;
import com.unity3d.ads.webview.WebViewEventCategory;
import com.unity3d.ads.webview.bridge.WebViewCallback;
import com.unity3d.ads.webview.bridge.WebViewExposed;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DeviceInfo {
    private static SparseArray<IVolumeChangeListener> _volumeChangeListeners;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class StorageType {
        private static final /* synthetic */ StorageType[] $VALUES = null;
        public static final StorageType EXTERNAL = null;
        public static final StorageType INTERNAL = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/DeviceInfo$StorageType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/DeviceInfo$StorageType;-><clinit>()V");
            safedk_DeviceInfo$StorageType_clinit_5603bd085dafd96353580fce0800780d();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/DeviceInfo$StorageType;-><clinit>()V");
        }

        private StorageType(String str, int i) {
            super(str, i);
        }

        static void safedk_DeviceInfo$StorageType_clinit_5603bd085dafd96353580fce0800780d() {
            EXTERNAL = new StorageType("EXTERNAL", 0);
            INTERNAL = new StorageType("INTERNAL", 1);
            $VALUES = new StorageType[]{EXTERNAL, INTERNAL};
        }

        public static StorageType valueOf(String name) {
            return (StorageType) Enum.valueOf(StorageType.class, name);
        }

        public static StorageType[] values() {
            return (StorageType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class DeviceInfoEvent {
        private static final /* synthetic */ DeviceInfoEvent[] $VALUES = null;
        public static final DeviceInfoEvent VOLUME_CHANGED = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/DeviceInfo$DeviceInfoEvent;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/DeviceInfo$DeviceInfoEvent;-><clinit>()V");
            safedk_DeviceInfo$DeviceInfoEvent_clinit_ae2eb303167622782221efb9d2a4379c();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/DeviceInfo$DeviceInfoEvent;-><clinit>()V");
        }

        private DeviceInfoEvent(String str, int i) {
            super(str, i);
        }

        public static DeviceInfoEvent valueOf(String name) {
            return (DeviceInfoEvent) Enum.valueOf(DeviceInfoEvent.class, name);
        }

        public static DeviceInfoEvent[] values() {
            return (DeviceInfoEvent[]) $VALUES.clone();
        }

        static void safedk_DeviceInfo$DeviceInfoEvent_clinit_ae2eb303167622782221efb9d2a4379c() {
            VOLUME_CHANGED = new DeviceInfoEvent("VOLUME_CHANGED", 0);
            $VALUES = new DeviceInfoEvent[]{VOLUME_CHANGED};
        }
    }

    @WebViewExposed
    public static void getAndroidId(WebViewCallback callback) {
        callback.invoke(Device.getAndroidId());
    }

    @WebViewExposed
    public static void getAdvertisingTrackingId(WebViewCallback callback) {
        callback.invoke(Device.getAdvertisingTrackingId());
    }

    @WebViewExposed
    public static void getLimitAdTrackingFlag(WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(Device.isLimitAdTrackingEnabled()));
    }

    @WebViewExposed
    public static void getApiLevel(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getApiLevel()));
    }

    @WebViewExposed
    public static void getOsVersion(WebViewCallback callback) {
        callback.invoke(Device.getOsVersion());
    }

    @WebViewExposed
    public static void getManufacturer(WebViewCallback callback) {
        callback.invoke(Device.getManufacturer());
    }

    @WebViewExposed
    public static void getModel(WebViewCallback callback) {
        callback.invoke(Device.getModel());
    }

    @WebViewExposed
    public static void getScreenLayout(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getScreenLayout()));
    }

    @WebViewExposed
    public static void getScreenDensity(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getScreenDensity()));
    }

    @WebViewExposed
    public static void getScreenWidth(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getScreenWidth()));
    }

    @WebViewExposed
    public static void getScreenHeight(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getScreenHeight()));
    }

    @WebViewExposed
    public static void getTimeZone(Boolean dst, WebViewCallback callback) {
        callback.invoke(TimeZone.getDefault().getDisplayName(dst.booleanValue(), 0, Locale.US));
    }

    @WebViewExposed
    public static void getTimeZoneOffset(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000));
    }

    @WebViewExposed
    public static void getConnectionType(WebViewCallback callback) {
        String connectionType;
        if (Device.isUsingWifi()) {
            connectionType = "wifi";
        } else if (Device.isActiveNetworkConnected()) {
            connectionType = "cellular";
        } else {
            connectionType = "none";
        }
        callback.invoke(connectionType);
    }

    @WebViewExposed
    public static void getNetworkType(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getNetworkType()));
    }

    @WebViewExposed
    public static void getNetworkMetered(WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(Device.getNetworkMetered()));
    }

    @WebViewExposed
    public static void getNetworkOperator(WebViewCallback callback) {
        callback.invoke(Device.getNetworkOperator());
    }

    @WebViewExposed
    public static void getNetworkOperatorName(WebViewCallback callback) {
        callback.invoke(Device.getNetworkOperatorName());
    }

    @WebViewExposed
    public static void isAppInstalled(String pkgname, WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(Device.isAppInstalled(pkgname)));
    }

    @WebViewExposed
    public static void isRooted(WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(Device.isRooted()));
    }

    @WebViewExposed
    public static void isAdbEnabled(WebViewCallback callback) {
        Boolean adbEnabled = Device.isAdbEnabled();
        if (adbEnabled != null) {
            callback.invoke(adbEnabled);
        } else {
            callback.error(DeviceError.COULDNT_GET_ADB_STATUS, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getInstalledPackages(boolean md5, WebViewCallback callback) {
        List<Map<String, Object>> installedPackages = Device.getInstalledPackages(md5);
        JSONArray packageJson = new JSONArray((Collection) installedPackages);
        callback.invoke(packageJson);
    }

    @WebViewExposed
    public static void getPackageInfo(String packageName, WebViewCallback callback) {
        if (ClientProperties.getApplicationContext() != null) {
            PackageManager pm = ClientProperties.getApplicationContext().getPackageManager();
            try {
                PackageInfo appInfo = pm.getPackageInfo(packageName, 0);
                JSONObject data = new JSONObject();
                try {
                    data.put(TapjoyConstants.TJC_INSTALLER, pm.getInstallerPackageName(packageName));
                    data.put(Constants.RequestParameters.FIRST_INSTALL_TIME, appInfo.firstInstallTime);
                    data.put("lastUpdateTime", appInfo.lastUpdateTime);
                    data.put("versionCode", appInfo.versionCode);
                    data.put("versionName", appInfo.versionName);
                    data.put("packageName", appInfo.packageName);
                    callback.invoke(data);
                    return;
                } catch (JSONException e) {
                    callback.error(DeviceError.JSON_ERROR, e.getMessage());
                    return;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                callback.error(DeviceError.APPLICATION_INFO_NOT_AVAILABLE, packageName);
                return;
            }
        }
        callback.error(DeviceError.APPLICATION_CONTEXT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getUniqueEventId(WebViewCallback callback) {
        callback.invoke(Device.getUniqueEventId());
    }

    @WebViewExposed
    public static void getHeadset(WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(Device.isWiredHeadsetOn()));
    }

    @WebViewExposed
    public static void getSystemProperty(String propertyName, String defaultValue, WebViewCallback callback) {
        callback.invoke(Device.getSystemProperty(propertyName, defaultValue));
    }

    @WebViewExposed
    public static void getRingerMode(WebViewCallback callback) {
        int ringerMode = Device.getRingerMode();
        if (ringerMode > -1) {
            callback.invoke(Integer.valueOf(ringerMode));
        }
        switch (ringerMode) {
            case -2:
                callback.error(DeviceError.AUDIOMANAGER_NULL, Integer.valueOf(ringerMode));
                break;
            case -1:
                callback.error(DeviceError.APPLICATION_CONTEXT_NULL, Integer.valueOf(ringerMode));
                break;
            default:
                DeviceLog.error("Unhandled ringerMode error: " + ringerMode);
                break;
        }
    }

    @WebViewExposed
    public static void getSystemLanguage(WebViewCallback callback) {
        callback.invoke(Locale.getDefault().toString());
    }

    @WebViewExposed
    public static void getDeviceVolume(Integer streamType, WebViewCallback callback) {
        int volume = Device.getStreamVolume(streamType.intValue());
        if (volume > -1) {
            callback.invoke(Integer.valueOf(volume));
        }
        switch (volume) {
            case -2:
                callback.error(DeviceError.AUDIOMANAGER_NULL, Integer.valueOf(volume));
                break;
            case -1:
                callback.error(DeviceError.APPLICATION_CONTEXT_NULL, Integer.valueOf(volume));
                break;
            default:
                DeviceLog.error("Unhandled deviceVolume error: " + volume);
                break;
        }
    }

    @WebViewExposed
    public static void getDeviceMaxVolume(Integer streamType, WebViewCallback callback) {
        int maxVolume = Device.getStreamMaxVolume(streamType.intValue());
        if (maxVolume > -1) {
            callback.invoke(Integer.valueOf(maxVolume));
        }
        switch (maxVolume) {
            case -2:
                callback.error(DeviceError.AUDIOMANAGER_NULL, Integer.valueOf(maxVolume));
                break;
            case -1:
                callback.error(DeviceError.APPLICATION_CONTEXT_NULL, Integer.valueOf(maxVolume));
                break;
            default:
                DeviceLog.error("Unhandled deviceMaxVolume error: " + maxVolume);
                break;
        }
    }

    @WebViewExposed
    public static void registerVolumeChangeListener(final Integer streamType, WebViewCallback callback) {
        if (_volumeChangeListeners == null) {
            _volumeChangeListeners = new SparseArray<>();
        }
        if (_volumeChangeListeners.get(streamType.intValue()) == null) {
            IVolumeChangeListener listener = new IVolumeChangeListener() { // from class: com.unity3d.ads.api.DeviceInfo.1
                private int _streamType;

                {
                    this._streamType = streamType.intValue();
                }

                @Override // com.unity3d.ads.device.IVolumeChangeListener
                public void onVolumeChanged(int volume) {
                    WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.DEVICEINFO, DeviceInfoEvent.VOLUME_CHANGED, Integer.valueOf(getStreamType()), Integer.valueOf(volume), Integer.valueOf(Device.getStreamMaxVolume(this._streamType)));
                }

                @Override // com.unity3d.ads.device.IVolumeChangeListener
                public int getStreamType() {
                    return this._streamType;
                }
            };
            _volumeChangeListeners.append(streamType.intValue(), listener);
            VolumeChange.registerListener(listener);
        }
        callback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void unregisterVolumeChangeListener(Integer streamType, WebViewCallback callback) {
        if (_volumeChangeListeners != null && _volumeChangeListeners.get(streamType.intValue()) != null) {
            IVolumeChangeListener listener = _volumeChangeListeners.get(streamType.intValue());
            VolumeChange.unregisterListener(listener);
            _volumeChangeListeners.remove(streamType.intValue());
        }
        callback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void getScreenBrightness(WebViewCallback callback) {
        int screenBrightness = Device.getScreenBrightness();
        if (screenBrightness > -1) {
            callback.invoke(Integer.valueOf(screenBrightness));
        }
        switch (screenBrightness) {
            case -1:
                callback.error(DeviceError.APPLICATION_CONTEXT_NULL, Integer.valueOf(screenBrightness));
                break;
            default:
                DeviceLog.error("Unhandled screenBrightness error: " + screenBrightness);
                break;
        }
    }

    private static StorageType getStorageTypeFromString(String storageType) {
        try {
            return StorageType.valueOf(storageType);
        } catch (IllegalArgumentException e) {
            DeviceLog.exception("Illegal argument: " + storageType, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.api.DeviceInfo$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$ads$api$DeviceInfo$StorageType = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/DeviceInfo$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/DeviceInfo$2;-><clinit>()V");
                safedk_DeviceInfo$2_clinit_7eb77f2120edfb61e311d3dd921db910();
                startTimeStats.stopMeasure("Lcom/unity3d/ads/api/DeviceInfo$2;-><clinit>()V");
            }
        }

        static void safedk_DeviceInfo$2_clinit_7eb77f2120edfb61e311d3dd921db910() {
            $SwitchMap$com$unity3d$ads$api$DeviceInfo$StorageType = new int[StorageType.values().length];
            try {
                $SwitchMap$com$unity3d$ads$api$DeviceInfo$StorageType[StorageType.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$unity3d$ads$api$DeviceInfo$StorageType[StorageType.EXTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private static File getFileForStorageType(StorageType storageType) {
        switch (AnonymousClass2.$SwitchMap$com$unity3d$ads$api$DeviceInfo$StorageType[storageType.ordinal()]) {
            case 1:
                return ClientProperties.getApplicationContext().getCacheDir();
            case 2:
                return ClientProperties.getApplicationContext().getExternalCacheDir();
            default:
                DeviceLog.error("Unhandled storagetype: " + storageType);
                return null;
        }
    }

    @WebViewExposed
    public static void getFreeSpace(String storageType, WebViewCallback callback) {
        StorageType storage = getStorageTypeFromString(storageType);
        if (storage == null) {
            callback.error(DeviceError.INVALID_STORAGETYPE, storageType);
            return;
        }
        long space = Device.getFreeSpace(getFileForStorageType(storage));
        if (space > -1) {
            callback.invoke(Long.valueOf(space));
        } else {
            callback.error(DeviceError.COULDNT_GET_STORAGE_LOCATION, Long.valueOf(space));
        }
    }

    @WebViewExposed
    public static void getTotalSpace(String storageType, WebViewCallback callback) {
        StorageType storage = getStorageTypeFromString(storageType);
        if (storage == null) {
            callback.error(DeviceError.INVALID_STORAGETYPE, storageType);
            return;
        }
        long space = Device.getTotalSpace(getFileForStorageType(storage));
        if (space > -1) {
            callback.invoke(Long.valueOf(space));
        } else {
            callback.error(DeviceError.COULDNT_GET_STORAGE_LOCATION, Long.valueOf(space));
        }
    }

    @WebViewExposed
    public static void getBatteryLevel(WebViewCallback callback) {
        callback.invoke(Float.valueOf(Device.getBatteryLevel()));
    }

    @WebViewExposed
    public static void getBatteryStatus(WebViewCallback callback) {
        callback.invoke(Integer.valueOf(Device.getBatteryStatus()));
    }

    @WebViewExposed
    public static void getFreeMemory(WebViewCallback callback) {
        callback.invoke(Long.valueOf(Device.getFreeMemory()));
    }

    @WebViewExposed
    public static void getTotalMemory(WebViewCallback callback) {
        callback.invoke(Long.valueOf(Device.getTotalMemory()));
    }

    @WebViewExposed
    public static void getGLVersion(WebViewCallback callback) {
        String glVersion = Device.getGLVersion();
        if (glVersion != null) {
            callback.invoke(glVersion);
        } else {
            callback.error(DeviceError.COULDNT_GET_GL_VERSION, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getApkDigest(WebViewCallback callback) {
        try {
            callback.invoke(Device.getApkDigest());
        } catch (Exception e) {
            callback.error(DeviceError.COULDNT_GET_DIGEST, e.toString());
        }
    }

    @WebViewExposed
    public static void getCertificateFingerprint(WebViewCallback callback) {
        String fingerprint = Device.getCertificateFingerprint();
        if (fingerprint != null) {
            callback.invoke(fingerprint);
        } else {
            callback.error(DeviceError.COULDNT_GET_FINGERPRINT, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getBoard(WebViewCallback callback) {
        callback.invoke(Device.getBoard());
    }

    @WebViewExposed
    public static void getBootloader(WebViewCallback callback) {
        callback.invoke(Device.getBootloader());
    }

    @WebViewExposed
    public static void getBrand(WebViewCallback callback) {
        callback.invoke(Device.getBrand());
    }

    @WebViewExposed
    public static void getDevice(WebViewCallback callback) {
        callback.invoke(Device.getDevice());
    }

    @WebViewExposed
    public static void getHardware(WebViewCallback callback) {
        callback.invoke(Device.getHardware());
    }

    @WebViewExposed
    public static void getHost(WebViewCallback callback) {
        callback.invoke(Device.getHost());
    }

    @WebViewExposed
    public static void getProduct(WebViewCallback callback) {
        callback.invoke(Device.getProduct());
    }

    @WebViewExposed
    public static void getFingerprint(WebViewCallback callback) {
        callback.invoke(Device.getFingerprint());
    }

    @WebViewExposed
    public static void getSupportedAbis(WebViewCallback callback) {
        JSONArray abis = new JSONArray();
        for (String abi : Device.getSupportedAbis()) {
            abis.put(abi);
        }
        callback.invoke(abis);
    }

    @WebViewExposed
    public static void getSensorList(WebViewCallback webViewCallback) {
        JSONArray sensors = new JSONArray();
        List<Sensor> sensorList = Device.getSensorList();
        if (sensorList != null) {
            for (Sensor sensor : sensorList) {
                JSONObject sensorInfo = new JSONObject();
                try {
                    sensorInfo.put("name", sensor.getName());
                    sensorInfo.put("type", sensor.getType());
                    sensorInfo.put("vendor", sensor.getVendor());
                    sensorInfo.put("maximumRange", sensor.getMaximumRange());
                    sensorInfo.put("power", sensor.getPower());
                    sensorInfo.put("version", sensor.getVersion());
                    sensorInfo.put("resolution", sensor.getResolution());
                    sensorInfo.put("minDelay", sensor.getMinDelay());
                    sensors.put(sensorInfo);
                } catch (JSONException e) {
                    webViewCallback.error(DeviceError.JSON_ERROR, e.getMessage());
                    return;
                }
            }
        }
        webViewCallback.invoke(sensors);
    }

    @WebViewExposed
    public static void getProcessInfo(WebViewCallback callback) throws Throwable {
        JSONObject retObj = new JSONObject();
        Map<String, String> processInfo = Device.getProcessInfo();
        if (processInfo != null) {
            try {
                if (processInfo.containsKey("stat")) {
                    retObj.put("stat", processInfo.get("stat"));
                }
                if (processInfo.containsKey("uptime")) {
                    retObj.put("uptime", processInfo.get("uptime"));
                }
            } catch (Exception e) {
                DeviceLog.exception("Error while constructing process info", e);
            }
        }
        callback.invoke(retObj);
    }

    @WebViewExposed
    public static void isUSBConnected(WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(Device.isUSBConnected()));
    }

    @WebViewExposed
    public static void getCPUCount(WebViewCallback callback) {
        callback.invoke(Long.valueOf(Device.getCPUCount()));
    }

    @WebViewExposed
    public static void getUptime(WebViewCallback callback) {
        callback.invoke(Long.valueOf(Device.getUptime()));
    }

    @WebViewExposed
    public static void getElapsedRealtime(WebViewCallback callback) {
        callback.invoke(Long.valueOf(Device.getElapsedRealtime()));
    }

    @WebViewExposed
    public static void getBuildId(WebViewCallback callback) {
        callback.invoke(Device.getBuildId());
    }

    @WebViewExposed
    public static void getBuildVersionIncremental(WebViewCallback callback) {
        callback.invoke(Device.getBuildVersionIncremental());
    }
}
