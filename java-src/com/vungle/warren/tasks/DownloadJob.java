package com.vungle.warren.tasks;

import android.os.Bundle;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.Storage;
import com.vungle.warren.Vungle;
import com.vungle.warren.error.VungleException;
import com.vungle.warren.model.Placement;
import java.util.Collection;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadJob implements Job {
    private static final long DEFAUT_DELAY = 5000;
    private static final String PLACEMENT_KEY = "placement";
    static final String TAG = null;
    private Placement placement;
    private int result;
    private final Storage storage;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/tasks/DownloadJob;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/tasks/DownloadJob;-><clinit>()V");
            safedk_DownloadJob_clinit_e910c37b20ae40c0ea2bc17b0d285847();
            startTimeStats.stopMeasure("Lcom/vungle/warren/tasks/DownloadJob;-><clinit>()V");
        }
    }

    static void safedk_DownloadJob_clinit_e910c37b20ae40c0ea2bc17b0d285847() {
        TAG = DownloadJob.class.getCanonicalName();
    }

    public DownloadJob(Storage storage) {
        this.storage = storage;
    }

    public static JobInfo makeJobInfo(String placementID, boolean retry) {
        Bundle extras = new Bundle();
        extras.putString("placement", placementID);
        String tag = TAG + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + placementID;
        return new JobInfo(tag).setUpdateCurrent(true).setExtras(extras).setReschedulePolicy(retry ? 5000L : -1L, 1).setPriority(4);
    }

    @Override // com.vungle.warren.tasks.Job
    public int onRunJob(Bundle params, JobRunner jobRunner) {
        int i;
        String placementID = params.getString("placement", null);
        Collection<String> validPlacements = this.storage.getValidPlacements();
        if (placementID == null || !validPlacements.contains(placementID)) {
            return 1;
        }
        this.placement = (Placement) this.storage.load(placementID, Placement.class);
        if (this.placement == null) {
            return 1;
        }
        final CountDownLatch latch = new CountDownLatch(1);
        Vungle.loadAd(placementID, new LoadAdCallback() { // from class: com.vungle.warren.tasks.DownloadJob.1
            @Override // com.vungle.warren.LoadAdCallback
            public void onAdLoad(String id) {
                DownloadJob.this.result = 0;
                latch.countDown();
            }

            @Override // com.vungle.warren.LoadAdCallback
            public void onError(String id, Throwable cause) {
                if (!(cause instanceof VungleException)) {
                    DownloadJob.this.result = 2;
                } else {
                    VungleException vungleException = (VungleException) cause;
                    Log.e(DownloadJob.TAG, "scheduleJob: loadAd onError: " + vungleException.getExceptionCode());
                    if (vungleException.getExceptionCode() == 8 || vungleException.getExceptionCode() == 1 || vungleException.getExceptionCode() == 14) {
                        DownloadJob.this.result = 1;
                    } else {
                        DownloadJob.this.result = 2;
                    }
                }
                latch.countDown();
            }
        });
        try {
            if (latch.await(1L, TimeUnit.MINUTES)) {
                Log.d(TAG, "scheduleJob: latch await" + this.result);
                i = this.result;
            } else {
                Log.d(TAG, "scheduleJob: latch await else 2");
                i = 2;
            }
            return i;
        } catch (InterruptedException e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return 1;
        }
    }
}
