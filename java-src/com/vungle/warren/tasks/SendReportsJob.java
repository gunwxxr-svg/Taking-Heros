package com.vungle.warren.tasks;

import android.os.Bundle;
import android.util.Log;
import com.google.gson.JsonObject;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.Storage;
import com.vungle.warren.model.Report;
import com.vungle.warren.network.VungleApiClient;
import java.io.IOException;
import java.util.List;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SendReportsJob implements Job {
    private static final long DEFAULT_DELAY = 30000;
    static final String TAG = null;
    private Storage storage;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/tasks/SendReportsJob;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/tasks/SendReportsJob;-><clinit>()V");
            safedk_SendReportsJob_clinit_711bd718615375a488ce466bf04d0b4e();
            startTimeStats.stopMeasure("Lcom/vungle/warren/tasks/SendReportsJob;-><clinit>()V");
        }
    }

    public static Response safedk_Call_execute_d027498091af86b5bd719f0f896588da(Call p0) throws IOException {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Call;->execute()Lretrofit2/Response;");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Call;->execute()Lretrofit2/Response;");
        Response responseRetrofitCall_execute = VungleNetworkBridge.retrofitCall_execute(p0);
        startTimeStats.stopMeasure("Lretrofit2/Call;->execute()Lretrofit2/Response;");
        return responseRetrofitCall_execute;
    }

    public static int safedk_Response_code_509ff384011c4471d9e702916bb1f172(Response p0) {
        Logger.d("Retrofit|SafeDK: Call> Lretrofit2/Response;->code()I");
        if (!DexBridge.isSDKEnabled("retrofit2")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("retrofit2", "Lretrofit2/Response;->code()I");
        int iCode = p0.code();
        startTimeStats.stopMeasure("Lretrofit2/Response;->code()I");
        return iCode;
    }

    static void safedk_SendReportsJob_clinit_711bd718615375a488ce466bf04d0b4e() {
        TAG = SendReportsJob.class.getCanonicalName();
    }

    public SendReportsJob(Storage storage) {
        this.storage = storage;
    }

    public static JobInfo makeJobInfo() {
        return new JobInfo(TAG).setUpdateCurrent(true).setPriority(5).setReschedulePolicy(30000L, 1);
    }

    @Override // com.vungle.warren.tasks.Job
    public int onRunJob(Bundle params, JobRunner jobRunner) {
        Log.d(TAG, "SendReportsJob: Current directory snapshot");
        List<Report> reportList = this.storage.loadAll(Report.class);
        for (Report r : reportList) {
            try {
                Response<JsonObject> response = safedk_Call_execute_d027498091af86b5bd719f0f896588da(VungleApiClient.reportAd(r.toReportBody()));
                if (safedk_Response_code_509ff384011c4471d9e702916bb1f172(response) == 200) {
                    this.storage.delete(r);
                } else {
                    long retryAfterHeaderValue = VungleApiClient.getRetryAfterHeaderValue(response);
                    if (retryAfterHeaderValue > 0) {
                        jobRunner.execute(makeJobInfo().setDelay(retryAfterHeaderValue));
                        return 1;
                    }
                }
            } catch (IOException e) {
                Log.e(TAG, Log.getStackTraceString(e));
                return 2;
            }
        }
        return 0;
    }
}
