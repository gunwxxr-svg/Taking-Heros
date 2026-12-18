package com.smaato.soma.internal.requests.reports;

import android.os.AsyncTask;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.SOMA;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.RequestsBuilder;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class FullReporterTask extends AsyncTask<HashMap<String, Object>, String, String> {
    private static final String FORMAT_CHARSET = "UTF-8";
    private static Map<String, String> LAST_SESSION_ID_FOR_SERVER;
    private String reportUrl = Values.AVR_URL;
    private String sessionId;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/requests/reports/FullReporterTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/reports/FullReporterTask;-><clinit>()V");
            safedk_FullReporterTask_clinit_91ec951bd7bbcd76e7dd034ee25cfadc();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/reports/FullReporterTask;-><clinit>()V");
        }
    }

    static void safedk_FullReporterTask_clinit_91ec951bd7bbcd76e7dd034ee25cfadc() {
        LAST_SESSION_ID_FOR_SERVER = new HashMap();
    }

    public FullReporterTask(String sessionId) {
        this.sessionId = sessionId;
    }

    public FullReporterTask withReportUrl(String url) {
        this.reportUrl = url;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(HashMap<String, Object>... postDataParams) {
        HashMap<String, Object> reportData;
        if (this.sessionId == null || this.sessionId.equals(LAST_SESSION_ID_FOR_SERVER.get(this.reportUrl))) {
            return null;
        }
        LAST_SESSION_ID_FOR_SERVER.put(this.reportUrl, this.sessionId);
        if (postDataParams == null || postDataParams.length == 0) {
            reportData = new HashMap<>();
        } else {
            reportData = postDataParams[0];
        }
        reportData.put(Values.SESSION_ID, this.sessionId);
        reportData.put("platform", "android");
        reportData.put("timestamp", String.valueOf(System.currentTimeMillis()));
        reportData.put(Values.BUNDLE_ID, SOMA.getPackageName());
        reportData.put(Values.SDK_VER, Values.SOMA_SDK_VERSION);
        reportData.put(Values.API_VER, Integer.valueOf(Values.SOMA_API_VER));
        String responseString = "";
        try {
            URL u = new URL(this.reportUrl);
            HttpURLConnection connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(u);
            connection.setRequestMethod(Values.POST);
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(15000);
            connection.setDoInput(true);
            connection.setDoOutput(true);
            connection.setRequestProperty(Values.USER_AGENT, RequestsBuilder.getInstance().getUserAgent());
            connection.setRequestProperty("Content-Type", "application/json");
            SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
            OutputStream os = SmaatoSOMASDKNetworkBridge.urlConnectionGetOutputStream(connection);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(getPostDataString(reportData));
            writer.flush();
            writer.close();
            os.close();
            try {
                int responseCode = SmaatoSOMASDKNetworkBridge.httpUrlConnectionGetResponseCode(connection);
                if (responseCode != 200) {
                    responseString = "Error";
                    Debugger.showLog(new LogMessage("AVR", "Error code from AVR: " + responseCode, 1, DebugCategory.DEBUG));
                }
                SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(connection);
                return responseString;
            } catch (Exception e) {
                return responseString;
            }
        } catch (Exception e2) {
            return "";
        }
    }

    private String getPostDataString(HashMap<String, Object> params) throws UnsupportedEncodingException {
        JSONObject rootJsonObject = new JSONObject();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            try {
                if (entry.getKey() != "traces") {
                    rootJsonObject.put(entry.getKey(), entry.getValue().toString());
                } else {
                    JSONArray jsonArray = null;
                    if (entry.getValue() != null) {
                        jsonArray = new JSONArray();
                        List<String> urltraces = (List) entry.getValue();
                        for (int i = 0; i < urltraces.size(); i++) {
                            jsonArray.put(urltraces.get(i));
                        }
                    }
                    rootJsonObject.put(entry.getKey(), jsonArray);
                }
            } catch (JSONException e) {
            }
        }
        return rootJsonObject.toString();
    }
}
