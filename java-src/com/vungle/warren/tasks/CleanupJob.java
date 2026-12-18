package com.vungle.warren.tasks;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.Storage;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.persistence.Designer;
import com.vungle.warren.utility.FileUtility;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class CleanupJob implements Job {
    static final String TAG = null;
    private Designer designer;
    private Storage storage;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/tasks/CleanupJob;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/tasks/CleanupJob;-><clinit>()V");
            safedk_CleanupJob_clinit_0bb4b800460ae5c99c75c4b1c032e38e();
            startTimeStats.stopMeasure("Lcom/vungle/warren/tasks/CleanupJob;-><clinit>()V");
        }
    }

    static void safedk_CleanupJob_clinit_0bb4b800460ae5c99c75c4b1c032e38e() {
        TAG = CleanupJob.class.getCanonicalName();
    }

    CleanupJob(@NonNull Designer designer, @NonNull Storage storage) {
        this.designer = designer;
        this.storage = storage;
    }

    @Override // com.vungle.warren.tasks.Job
    public int onRunJob(Bundle bundle, JobRunner jobRunner) {
        if (this.designer == null || this.storage == null) {
            return 1;
        }
        Log.d(TAG, "CleanupJob: Current directory snapshot");
        FileUtility.printDirectoryTree(this.designer.getCacheDirectory());
        File[] assets = VungleFilesBridge.fileListFiles(this.designer.getCacheDirectory());
        List<Advertisement> cachedAdvs = this.storage.loadAll(Advertisement.class);
        List<Placement> cachedPlacements = this.storage.loadAll(Placement.class);
        if (cachedPlacements.size() == 0) {
            return 0;
        }
        Collection<Placement> validPlacements = this.storage.loadValidPlacements();
        Set<String> validIds = new HashSet<>();
        for (Placement p : cachedPlacements) {
            if (!validPlacements.isEmpty() && !validPlacements.contains(p)) {
                Log.d(TAG, String.format(Locale.ENGLISH, "Placement %s is no longer valid, deleting it and its advertisement", p.getId()));
                this.storage.delete(p);
            } else {
                for (String advertisementId : p.getAdvertisementIDs()) {
                    Advertisement advertisement = (Advertisement) this.storage.load(advertisementId, Advertisement.class);
                    if (advertisement != null) {
                        if (advertisement.getExpireTime() <= System.currentTimeMillis() && advertisement.getState() != 2) {
                            this.storage.removeAdvertisementFromPlacement(p.getId(), advertisementId);
                            try {
                                this.designer.deleteAssets(advertisement.getId());
                            } catch (IOException e) {
                                Log.e(TAG, Log.getStackTraceString(e));
                            }
                            this.storage.delete(advertisement);
                            if (p.isAutoCached()) {
                                jobRunner.execute(DownloadJob.makeJobInfo(p.getId(), true).setDelay(1000L));
                            }
                        } else {
                            validIds.add(advertisement.getId());
                            Log.w(TAG, "setting valid adv " + advertisementId + " for placement " + p.getId());
                        }
                    } else {
                        Log.w(TAG, "removing adv " + advertisementId + " from placement " + p.getId());
                        this.storage.removeAdvertisementFromPlacement(p.getId(), advertisementId);
                    }
                }
            }
        }
        for (Advertisement ad : cachedAdvs) {
            if (ad.getState() == 2) {
                validIds.add(ad.getId());
                Log.d(TAG, "found adv in viewing state " + ad.getId());
            } else if (!validIds.contains(ad.getId())) {
                Log.e(TAG, "delete ad " + ad.getId());
                this.storage.delete(ad);
            }
        }
        for (File f : assets) {
            String id = VungleFilesBridge.fileGetName(f);
            if (!validIds.contains(id)) {
                Log.v(TAG, String.format(Locale.ENGLISH, "Deleting assets under directory %s", VungleFilesBridge.fileGetName(f)));
                try {
                    FileUtility.delete(f);
                } catch (Throwable t) {
                    Log.e(TAG, "Failed to delete asset directory!", t);
                }
            }
        }
        return 0;
    }

    public static JobInfo makeJobInfo() {
        return new JobInfo(TAG).setPriority(0).setUpdateCurrent(true);
    }
}
