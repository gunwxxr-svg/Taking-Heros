package com.vungle.warren.tasks;

import android.os.Bundle;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes5.dex */
public class ReconfigJob implements Job {
    public static final String TAG = null;
    private ReconfigCall reconfigCall;

    /* JADX INFO: loaded from: classes2.dex */
    public interface ReconfigCall {
        void reConfigVungle();
    }

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/tasks/ReconfigJob;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/tasks/ReconfigJob;-><clinit>()V");
            safedk_ReconfigJob_clinit_3c4fe2616ef1bba3179618fc43f7000d();
            startTimeStats.stopMeasure("Lcom/vungle/warren/tasks/ReconfigJob;-><clinit>()V");
        }
    }

    static void safedk_ReconfigJob_clinit_3c4fe2616ef1bba3179618fc43f7000d() {
        TAG = ReconfigJob.class.getCanonicalName();
    }

    public ReconfigJob(@NonNull ReconfigCall reconfigCall) {
        this.reconfigCall = reconfigCall;
    }

    public static JobInfo makeJobInfo(String appID) {
        Bundle extras = new Bundle();
        extras.putString("appID", appID);
        return new JobInfo(TAG).setExtras(extras).setUpdateCurrent(true).setPriority(4);
    }

    @Override // com.vungle.warren.tasks.Job
    @NonNull
    public int onRunJob(Bundle params, JobRunner jobRunner) {
        String appID = params.getString("appID", null);
        if (appID == null) {
            return 1;
        }
        this.reconfigCall.reConfigVungle();
        return 0;
    }
}
