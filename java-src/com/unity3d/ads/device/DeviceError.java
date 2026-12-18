package com.unity3d.ads.device;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class DeviceError {
    private static final /* synthetic */ DeviceError[] $VALUES = null;
    public static final DeviceError APPLICATION_CONTEXT_NULL = null;
    public static final DeviceError APPLICATION_INFO_NOT_AVAILABLE = null;
    public static final DeviceError AUDIOMANAGER_NULL = null;
    public static final DeviceError COULDNT_GET_ADB_STATUS = null;
    public static final DeviceError COULDNT_GET_DIGEST = null;
    public static final DeviceError COULDNT_GET_FINGERPRINT = null;
    public static final DeviceError COULDNT_GET_GL_VERSION = null;
    public static final DeviceError COULDNT_GET_STORAGE_LOCATION = null;
    public static final DeviceError INVALID_STORAGETYPE = null;
    public static final DeviceError JSON_ERROR = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/DeviceError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/DeviceError;-><clinit>()V");
        safedk_DeviceError_clinit_aa0ed225808943f29b702f3053616f60();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/device/DeviceError;-><clinit>()V");
    }

    private DeviceError(String str, int i) {
        super(str, i);
    }

    public static DeviceError valueOf(String name) {
        return (DeviceError) Enum.valueOf(DeviceError.class, name);
    }

    public static DeviceError[] values() {
        return (DeviceError[]) $VALUES.clone();
    }

    static void safedk_DeviceError_clinit_aa0ed225808943f29b702f3053616f60() {
        APPLICATION_CONTEXT_NULL = new DeviceError("APPLICATION_CONTEXT_NULL", 0);
        APPLICATION_INFO_NOT_AVAILABLE = new DeviceError("APPLICATION_INFO_NOT_AVAILABLE", 1);
        AUDIOMANAGER_NULL = new DeviceError("AUDIOMANAGER_NULL", 2);
        INVALID_STORAGETYPE = new DeviceError("INVALID_STORAGETYPE", 3);
        COULDNT_GET_STORAGE_LOCATION = new DeviceError("COULDNT_GET_STORAGE_LOCATION", 4);
        COULDNT_GET_GL_VERSION = new DeviceError("COULDNT_GET_GL_VERSION", 5);
        JSON_ERROR = new DeviceError("JSON_ERROR", 6);
        COULDNT_GET_DIGEST = new DeviceError("COULDNT_GET_DIGEST", 7);
        COULDNT_GET_FINGERPRINT = new DeviceError("COULDNT_GET_FINGERPRINT", 8);
        COULDNT_GET_ADB_STATUS = new DeviceError("COULDNT_GET_ADB_STATUS", 9);
        $VALUES = new DeviceError[]{APPLICATION_CONTEXT_NULL, APPLICATION_INFO_NOT_AVAILABLE, AUDIOMANAGER_NULL, INVALID_STORAGETYPE, COULDNT_GET_STORAGE_LOCATION, COULDNT_GET_GL_VERSION, JSON_ERROR, COULDNT_GET_DIGEST, COULDNT_GET_FINGERPRINT, COULDNT_GET_ADB_STATUS};
    }
}
