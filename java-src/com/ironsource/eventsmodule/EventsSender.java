package com.ironsource.eventsmodule;

import android.os.AsyncTask;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class EventsSender extends AsyncTask<Object, Void, Boolean> {
    private ArrayList extraData;
    private IEventsSenderResultListener mResultListener;
    private final int SERVER_REQUEST_TIMEOUT = 15000;
    private final String SERVER_REQUEST_METHOD = Values.POST;
    private final String SERVER_REQUEST_ENCODING = "UTF-8";
    private final String CONTENT_TYPE_FIELD = "Content-Type";
    private final String APPLICATION_JSON = "application/json";

    public EventsSender() {
    }

    public EventsSender(IEventsSenderResultListener resultListener) {
        this.mResultListener = resultListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.AsyncTask
    public Boolean doInBackground(Object... objects) {
        try {
            URL requestURL = new URL((String) objects[1]);
            this.extraData = (ArrayList) objects[2];
            HttpURLConnection conn = (HttpURLConnection) ironSourceNetworkBridge.urlOpenConnection(requestURL);
            conn.setReadTimeout(15000);
            conn.setConnectTimeout(15000);
            conn.setRequestMethod(Values.POST);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoInput(true);
            conn.setDoOutput(true);
            OutputStream os = ironSourceNetworkBridge.urlConnectionGetOutputStream(conn);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write((String) objects[0]);
            writer.flush();
            writer.close();
            os.close();
            int responseCode = ironSourceNetworkBridge.httpUrlConnectionGetResponseCode(conn);
            ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
            return Boolean.valueOf(responseCode == 200);
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean success) {
        if (this.mResultListener != null) {
            this.mResultListener.onEventsSenderResult(this.extraData, success.booleanValue());
        }
    }
}
