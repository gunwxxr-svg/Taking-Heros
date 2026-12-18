package com.hyprmx.android.sdk.vast;

import android.os.AsyncTask;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.utility.HttpRequest;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public class VastXMLDownloadTask extends AsyncTask<String, Void, String> {
    public static final List<VastXMLDownloadTask> vastXMLDownloadTaskList = null;
    private VastXmlDownloadListener a;
    private final String b;
    private String c = "error";

    /* JADX INFO: loaded from: classes3.dex */
    public interface VastXmlDownloadListener {
        void onVastXmlDownloadComplete(VastXMLContent vastXMLContent);

        void onVastXmlDownloadFailure(String str);

        void onVastXmlParseFailure(String str, String str2, int i);

        void onVastXmlWrapper(VastXMLContent vastXMLContent);
    }

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/vast/VastXMLDownloadTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/vast/VastXMLDownloadTask;-><clinit>()V");
            safedk_VastXMLDownloadTask_clinit_5d706aa5afcb5a3306b5dfd03207ade2();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/vast/VastXMLDownloadTask;-><clinit>()V");
        }
    }

    public static String safedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced(ResponseBody p0) throws IOException {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/ResponseBody;->string()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ResponseBody;->string()Ljava/lang/String;");
        String strString = p0.string();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/ResponseBody;->string()Ljava/lang/String;");
        return strString;
    }

    public static ResponseBody safedk_Response_body_708483bc5944fb9604194b2b86407e17(Response p0) {
        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        if (!DexBridge.isSDKEnabled("okhttp3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        ResponseBody responseBodyBody = p0.body();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
        return responseBodyBody;
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(String str) {
        VastXMLContent vastXMLContent;
        String str2 = str;
        vastXMLDownloadTaskList.remove(this);
        HyprMXLog.d(str2);
        if (this.a != null && !isCancelled()) {
            if (str2 == null) {
                this.a.onVastXmlDownloadFailure(this.b);
                return;
            }
            try {
                Utils.assertRunningOnMainThread();
                vastXMLContent = new VastXMLContent(str2, this.b, HyprMXHelper.getContext());
            } catch (Exception e) {
                this.c = "Failed to parse VAST XML for offer id: " + this.b + ". " + e.getMessage();
                HyprMXLog.e("Failed to parse VAST XML for offer id: " + this.b, e);
                vastXMLContent = null;
            }
            if (vastXMLContent != null) {
                if (vastXMLContent.isWrapper()) {
                    this.a.onVastXmlWrapper(vastXMLContent);
                    return;
                } else if (vastXMLContent.getVideoURL() != null) {
                    this.a.onVastXmlDownloadComplete(vastXMLContent);
                    return;
                } else {
                    this.a.onVastXmlParseFailure(this.b, vastXMLContent.errorMessage, str2.length());
                    return;
                }
            }
            this.a.onVastXmlParseFailure(this.b, this.c, str2.length());
        }
    }

    static void safedk_VastXMLDownloadTask_clinit_5d706aa5afcb5a3306b5dfd03207ade2() {
        vastXMLDownloadTaskList = new ArrayList();
    }

    public VastXMLDownloadTask(VastXmlDownloadListener listener, String offerKey) {
        Utils.assertRunningOnMainThread();
        this.a = listener;
        this.b = offerKey;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        vastXMLDownloadTaskList.add(this);
    }

    @Override // android.os.AsyncTask
    public String doInBackground(String... urls) {
        if (isCancelled() || urls == null || urls.length <= 0) {
            return null;
        }
        try {
            return safedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced(safedk_Response_body_708483bc5944fb9604194b2b86407e17(HttpRequest.createGet(urls[0]).execute()));
        } catch (Exception e) {
            HyprMXLog.e("Failed to download VAST XML for offer id: " + this.b, e);
            return null;
        }
    }

    public static void cancelAllTasks() {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("cancelAllTasks");
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < vastXMLDownloadTaskList.size()) {
                vastXMLDownloadTaskList.get(i2).cancel(true);
                i = i2 + 1;
            } else {
                vastXMLDownloadTaskList.clear();
                return;
            }
        }
    }
}
