package com.vungle.warren;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Cookie;
import com.vungle.warren.model.Placement;
import com.vungle.warren.model.Report;
import com.vungle.warren.persistence.Designer;
import com.vungle.warren.persistence.Memorable;
import com.vungle.warren.persistence.Persistor;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Storage {
    public static final int DB_VERSION = 1;
    private static final String TAG = null;
    private final Designer designer;
    private final Persistor persistor;
    private final Map<String, Placement> placementsMap = new ConcurrentHashMap();
    private final Map<String, Advertisement> advMap = new ConcurrentHashMap();
    private List<String> validPlacements = new ArrayList();

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/Storage;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/Storage;-><clinit>()V");
            safedk_Storage_clinit_d565b5453c43a1d56824cb91ee60a5ed();
            startTimeStats.stopMeasure("Lcom/vungle/warren/Storage;-><clinit>()V");
        }
    }

    static void safedk_Storage_clinit_d565b5453c43a1d56824cb91ee60a5ed() {
        TAG = Storage.class.getSimpleName();
    }

    private Storage(@NonNull Persistor persistor, @NonNull Designer designer) {
        this.persistor = persistor;
        this.designer = designer;
    }

    static Storage makeInstance(@NonNull Persistor persistor, @NonNull Designer designer) {
        return new Storage(persistor, designer);
    }

    public void init(int version) {
        this.placementsMap.clear();
        this.advMap.clear();
        this.persistor.init(version, new Migrator());
        List<Advertisement> advs = this.persistor.extractAll(Advertisement.class);
        if (advs != null && advs.size() > 0) {
            for (Advertisement adv : advs) {
                if (adv != null) {
                    if (adv.getState() == 2) {
                        adv.setState(3);
                        save(adv);
                        Log.i(TAG, "Advertisement " + adv.getId() + " state marked as DONE, it stuck in VIEWING state");
                    } else if (adv.getState() == 1 && !hasValidAssets(adv)) {
                        delete(adv);
                        try {
                            this.designer.deleteAssets(adv.getId());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public void save(@NonNull Memorable memorable) {
        if (memorable instanceof Placement) {
            this.placementsMap.put(memorable.getId(), (Placement) memorable);
        } else if (memorable instanceof Advertisement) {
            this.advMap.put(memorable.getId(), (Advertisement) memorable);
        }
        this.persistor.save(memorable);
    }

    @Nullable
    public <T extends Memorable> T load(@NonNull String str, @NonNull Class<T> cls) {
        Advertisement advertisementCopy;
        if (Placement.class.isAssignableFrom(cls)) {
            Placement placement = this.placementsMap.get(str);
            if (placement != null) {
                return placement.copy();
            }
            Placement placement2 = (Placement) this.persistor.find(str, cls);
            if (placement2 != null) {
                this.placementsMap.put(str, placement2);
                return placement2;
            }
            return placement2;
        }
        if (Advertisement.class.isAssignableFrom(cls)) {
            Advertisement advertisement = this.advMap.get(str);
            if (advertisement != null) {
                advertisementCopy = advertisement.copy();
            } else {
                advertisementCopy = (Advertisement) this.persistor.find(str, cls);
                if (advertisementCopy != null) {
                    this.advMap.put(str, advertisementCopy);
                }
            }
            return advertisementCopy;
        }
        return (T) this.persistor.find(str, cls);
    }

    @NonNull
    public <T extends Memorable> List<T> loadAll(@NonNull Class<T> clazz) {
        return this.persistor.extractAll(clazz);
    }

    public void delete(@NonNull Memorable memorable) {
        if (memorable instanceof Placement) {
            this.placementsMap.remove(memorable.getId());
        } else if (memorable instanceof Advertisement) {
            this.advMap.remove(memorable.getId());
        }
        this.persistor.delete(memorable);
    }

    @Nullable
    public Advertisement findValidAdvertisementForPlacement(@Nullable String placementId) {
        Placement placement = (Placement) load(placementId, Placement.class);
        Log.i(TAG, " Searching for valid adv for pl " + placementId);
        if (placement == null || placement.getAdvertisementIDs() == null || placement.getAdvertisementIDs().isEmpty()) {
            return null;
        }
        Log.i(TAG, " Searching for valid adv for pl " + placementId + " all ids " + placement.getAdvertisementIDs());
        Advertisement result = null;
        for (String id : placement.getAdvertisementIDs()) {
            Advertisement advertisement = (Advertisement) load(id, Advertisement.class);
            if (advertisement != null) {
                boolean stateMatches = advertisement.getState() == 1 || advertisement.getState() == 0;
                boolean isNotExpired = advertisement.getExpireTime() > System.currentTimeMillis();
                if (isNotExpired && stateMatches) {
                    result = advertisement;
                    break;
                }
            }
        }
        Log.i(TAG, result == null ? "Didn't find valid adv" : "Found valid adv " + result.getId());
        return result;
    }

    public boolean hasValidAssets(Advertisement advertisement) {
        return this.designer.hasAssetsFor(advertisement.getId(), advertisement.getDownloadableUrls().size());
    }

    public synchronized void setValidPlacements(@NonNull List<Placement> placements) {
        this.validPlacements.clear();
        for (Placement placement : placements) {
            Placement disk = (Placement) load(placement.getId(), Placement.class);
            if (disk != null && !disk.equalsIgnoreAdvertisements(placement)) {
                Log.w(TAG, "Placements data for " + placement.getId() + " is different from disc, deleting old");
                try {
                    for (String id : placement.getAdvertisementIDs()) {
                        Memorable advertisement = (Advertisement) load(id, Advertisement.class);
                        if (advertisement != null) {
                            delete(advertisement);
                        }
                        this.designer.deleteAssets(id);
                    }
                    delete(disk);
                } catch (IOException e) {
                    Log.e("Vungle", "Failed to delete old assets, this could lead to disk space errors");
                    Log.e("Vungle", e.getMessage());
                }
            } else if (disk != null) {
                placement = disk;
            }
            save(placement);
            this.validPlacements.add(placement.getId());
        }
    }

    public void saveAndApplyState(@NonNull Advertisement advertisement, @NonNull String placementId, @Advertisement.State int state) {
        Log.i(TAG, "Setting " + state + " for adv " + advertisement.getId() + " and pl " + placementId);
        advertisement.setState(state);
        save(advertisement);
        String advertisementId = advertisement.getId();
        switch (state) {
            case 0:
            case 1:
                addAdvertisementToPlacement(placementId, advertisementId);
                break;
            case 2:
                removeAdvertisementFromPlacement(placementId, advertisementId);
                break;
            case 3:
            case 4:
                removeAdvertisementFromPlacement(placementId, advertisementId);
                delete(advertisement);
                try {
                    this.designer.deleteAssets(advertisementId);
                } catch (IOException ex) {
                    Log.e(TAG, "error on deleting assets for " + advertisement.getId(), ex);
                    return;
                }
                break;
        }
    }

    public void clearAllData() {
        this.designer.clearCache();
        this.persistor.clearCache();
        this.advMap.clear();
        this.placementsMap.clear();
        Log.d(TAG, "Cache cleared.");
    }

    public synchronized Collection<Placement> loadValidPlacements() {
        List<Placement> placements;
        placements = new ArrayList<>();
        for (String id : this.validPlacements) {
            Placement placement = (Placement) load(id, Placement.class);
            if (placement != null) {
                placements.add(placement.copy());
            }
        }
        return placements;
    }

    public synchronized Collection<String> getValidPlacements() {
        return new ArrayList(this.validPlacements);
    }

    public File getAdvertisementAssetDirectory(String id) {
        return this.designer.getAssetDirectory(id);
    }

    public synchronized void removeAdvertisementFromPlacement(String plId, String advId) {
        Placement placement = (Placement) load(plId, Placement.class);
        if (placement != null && !TextUtils.isEmpty(advId)) {
            placement.removeAdvertisementID(advId);
            save(placement);
        }
    }

    public synchronized void addAdvertisementToPlacement(String plId, String advId) {
        Placement placement = (Placement) load(plId, Placement.class);
        if (placement != null && !TextUtils.isEmpty(advId)) {
            placement.addAdvertisementID(advId);
            save(placement);
        }
    }

    private class Migrator implements Persistor.MigrationCallback {
        private Migrator() {
        }

        @Override // com.vungle.warren.persistence.Persistor.MigrationCallback
        public void onUpgrade(int oldVersion, int newVersion) {
            if (oldVersion < 1) {
                Storage.this.persistor.migrateData(oldVersion, newVersion, Report.class, new Persistor.Transformation<Report>() { // from class: com.vungle.warren.Storage.Migrator.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.vungle.warren.persistence.Persistor.Transformation
                    public Report transform(int oldVersion2, int newVersion2, byte[] data) {
                        return Report.restore(oldVersion2, newVersion2, data);
                    }
                });
                Storage.this.persistor.migrateData(oldVersion, newVersion, Cookie.class, new Persistor.Transformation<Cookie>() { // from class: com.vungle.warren.Storage.Migrator.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.vungle.warren.persistence.Persistor.Transformation
                    public Cookie transform(int oldVersion2, int newVersion2, byte[] data) {
                        return Cookie.restore(oldVersion2, newVersion2, data);
                    }
                });
                Storage.this.persistor.migrateData(oldVersion, newVersion, Placement.class, new Persistor.Transformation<Placement>() { // from class: com.vungle.warren.Storage.Migrator.3
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.vungle.warren.persistence.Persistor.Transformation
                    public Placement transform(int oldVersion2, int newVersion2, byte[] data) {
                        Placement placement = Placement.restore(oldVersion2, newVersion2, data);
                        if (placement != null) {
                            List<String> ids = placement.getAdvertisementIDs();
                            for (String advId : ids) {
                                placement.removeAdvertisementID(advId);
                            }
                        }
                        return placement;
                    }
                });
                Storage.this.persistor.migrateData(oldVersion, newVersion, Advertisement.class, new Persistor.Transformation<Advertisement>() { // from class: com.vungle.warren.Storage.Migrator.4
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.vungle.warren.persistence.Persistor.Transformation
                    public Advertisement transform(int oldVersion2, int newVersion2, byte[] data) {
                        return null;
                    }
                });
            }
        }

        @Override // com.vungle.warren.persistence.Persistor.MigrationCallback
        public void onDowngrade(int oldVersion, int newVersion) {
            Storage.this.clearAllData();
        }
    }
}
