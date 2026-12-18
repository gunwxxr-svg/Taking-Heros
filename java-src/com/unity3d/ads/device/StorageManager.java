package com.unity3d.ads.device;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.properties.SdkProperties;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class StorageManager {
    protected static final Map<StorageType, String> _storageFileMap = null;
    protected static final List<Storage> _storages = null;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/StorageManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/StorageManager;-><clinit>()V");
            safedk_StorageManager_clinit_236a198ad10393652d64ed257bd8d330();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/device/StorageManager;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class StorageType {
        private static final /* synthetic */ StorageType[] $VALUES = null;
        public static final StorageType PRIVATE = null;
        public static final StorageType PUBLIC = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/device/StorageManager$StorageType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/device/StorageManager$StorageType;-><clinit>()V");
            safedk_StorageManager$StorageType_clinit_3545602cb63dbdd33d3c27a32ed1cbd5();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/device/StorageManager$StorageType;-><clinit>()V");
        }

        private StorageType(String str, int i) {
            super(str, i);
        }

        static void safedk_StorageManager$StorageType_clinit_3545602cb63dbdd33d3c27a32ed1cbd5() {
            PRIVATE = new StorageType("PRIVATE", 0);
            PUBLIC = new StorageType("PUBLIC", 1);
            $VALUES = new StorageType[]{PRIVATE, PUBLIC};
        }

        public static StorageType valueOf(String name) {
            return (StorageType) Enum.valueOf(StorageType.class, name);
        }

        public static StorageType[] values() {
            return (StorageType[]) $VALUES.clone();
        }
    }

    static void safedk_StorageManager_clinit_236a198ad10393652d64ed257bd8d330() {
        _storageFileMap = new HashMap();
        _storages = new ArrayList();
    }

    public static boolean init(Context context) {
        File cacheDir;
        if (context == null || (cacheDir = context.getFilesDir()) == null) {
            return false;
        }
        addStorageLocation(StorageType.PUBLIC, cacheDir + "/" + SdkProperties.getLocalStorageFilePrefix() + "public-data.json");
        if (!setupStorage(StorageType.PUBLIC)) {
            return false;
        }
        addStorageLocation(StorageType.PRIVATE, cacheDir + "/" + SdkProperties.getLocalStorageFilePrefix() + "private-data.json");
        return setupStorage(StorageType.PRIVATE);
    }

    public static void initStorage(StorageType type) {
        if (hasStorage(type)) {
            Storage s = getStorage(type);
            if (s != null) {
                s.initStorage();
                return;
            }
            return;
        }
        if (_storageFileMap.containsKey(type)) {
            Storage s2 = new Storage(_storageFileMap.get(type), type);
            s2.initStorage();
            _storages.add(s2);
        }
    }

    private static boolean setupStorage(StorageType type) {
        if (!hasStorage(type)) {
            initStorage(type);
            Storage s = getStorage(type);
            if (s != null && !s.storageFileExists()) {
                s.writeStorage();
            }
            if (s == null) {
                return false;
            }
        }
        return true;
    }

    public static Storage getStorage(StorageType type) {
        if (_storages != null) {
            for (Storage s : _storages) {
                if (s.getType().equals(type)) {
                    return s;
                }
            }
        }
        return null;
    }

    public static boolean hasStorage(StorageType type) {
        if (_storages != null) {
            for (Storage s : _storages) {
                if (s.getType().equals(type)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static synchronized void addStorageLocation(StorageType type, String filename) {
        if (!_storageFileMap.containsKey(type)) {
            _storageFileMap.put(type, filename);
        }
    }

    public static synchronized void removeStorage(StorageType type) {
        if (getStorage(type) != null) {
            _storages.remove(getStorage(type));
        }
        if (_storageFileMap != null) {
            _storageFileMap.remove(type);
        }
    }
}
