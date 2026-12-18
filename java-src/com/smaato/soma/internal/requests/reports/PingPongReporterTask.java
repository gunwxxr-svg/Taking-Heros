package com.smaato.soma.internal.requests.reports;

import android.os.AsyncTask;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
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
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PingPongReporterTask extends AsyncTask<HashMap<String, Object>, String, String> {
    private static final String FORMAT_CHARSET = "UTF-8";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(HashMap<String, Object>... postDataParams) {
        String responseString = "";
        try {
            URL u = new URL(Values.PINGBACK_REPORTING_URL);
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
            writer.write(getPostDataString(postDataParams[0]));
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
            } catch (Exception e) {
            }
            return responseString;
        } catch (Exception e2) {
            return "";
        }
    }

    private String getPostDataString(HashMap<String, Object> params) throws UnsupportedEncodingException {
        JSONObject rootJsonObject = new JSONObject();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            try {
                rootJsonObject.put(entry.getKey(), entry.getValue().toString());
            } catch (JSONException e) {
            }
        }
        return rootJsonObject.toString();
    }
}
