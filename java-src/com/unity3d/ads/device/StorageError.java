package com.unity3d.ads.device;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class StorageError {
    private static final /* synthetic */ StorageError[] $VALUES = null;
    public static final StorageError COULDNT_CLEAR_STORAGE = null;
    public static final StorageError COULDNT_DELETE_VALUE = null;
    public static final StorageError COULDNT_GET_STORAGE = null;
    public static final StorageError COULDNT_GET_VALUE = null;
    public static final StorageError COULDNT_SET_VALUE = null;
    public static final StorageError COULDNT_WRITE_STORAGE_TO_CACHE = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/StorageError;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/StorageError;-><clinit>()V");
        safedk_StorageError_clinit_a3fd36bc000b076da52cb7d605d65850();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/device/StorageError;-><clinit>()V");
    }

    private StorageError(String str, int i) {
        super(str, i);
    }

    public static StorageError valueOf(String name) {
        return (StorageError) Enum.valueOf(StorageError.class, name);
    }

    public static StorageError[] values() {
        return (StorageError[]) $VALUES.clone();
    }

    static void safedk_StorageError_clinit_a3fd36bc000b076da52cb7d605d65850() {
        COULDNT_SET_VALUE = new StorageError("COULDNT_SET_VALUE", 0);
        COULDNT_GET_VALUE = new StorageError("COULDNT_GET_VALUE", 1);
        COULDNT_WRITE_STORAGE_TO_CACHE = new StorageError("COULDNT_WRITE_STORAGE_TO_CACHE", 2);
        COULDNT_CLEAR_STORAGE = new StorageError("COULDNT_CLEAR_STORAGE", 3);
        COULDNT_GET_STORAGE = new StorageError("COULDNT_GET_STORAGE", 4);
        COULDNT_DELETE_VALUE = new StorageError("COULDNT_DELETE_VALUE", 5);
        $VALUES = new StorageError[]{COULDNT_SET_VALUE, COULDNT_GET_VALUE, COULDNT_WRITE_STORAGE_TO_CACHE, COULDNT_CLEAR_STORAGE, COULDNT_GET_STORAGE, COULDNT_DELETE_VALUE};
    }
}
