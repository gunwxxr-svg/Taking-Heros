package tv.superawesome.lib.sanetwork.request;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.internal.partials.SuperAwesomeThreadBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SANetwork {
    private Executor executor;
    private int timeout;
    private SANetworkUtils utils;

    public SANetwork() {
        this.timeout = 15000;
        this.executor = null;
        this.utils = new SANetworkUtils();
        this.executor = Executors.newSingleThreadExecutor();
    }

    public SANetwork(Executor executor, int timeout) {
        this.timeout = 15000;
        this.executor = null;
        this.utils = new SANetworkUtils();
        this.executor = executor;
        this.timeout = timeout;
    }

    public void sendGET(String url, JSONObject query, JSONObject header, SANetworkInterface listener) {
        sendRequest(url, Values.GET, query, header, new JSONObject(), listener);
    }

    public void sendPOST(String url, JSONObject query, JSONObject header, JSONObject body, SANetworkInterface listener) {
        sendRequest(url, Values.POST, query, header, body, listener);
    }

    public void sendPUT(String url, JSONObject query, JSONObject header, JSONObject body, SANetworkInterface listener) {
        sendRequest(url, "PUT", query, header, body, listener);
    }

    private void sendRequest(final String endpoint, final String method, final JSONObject query, final JSONObject header, final JSONObject body, final SANetworkInterface listener) {
        SuperAwesomeThreadBridge.executorExecute(this.executor, new Runnable() { // from class: tv.superawesome.lib.sanetwork.request.SANetwork.1
            /* JADX WARN: Not initialized variable reg: 15, insn: 0x033a: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY] A[D('os' java.io.OutputStream)]), block:B:82:0x033a */
            @Override // java.lang.Runnable
            public void run() {
                String str;
                int statusCode;
                InputStreamReader in;
                String response;
                InputStreamReader in2;
                StringBuilder sbAppend = new StringBuilder().append(endpoint);
                if (!SANetwork.this.utils.isJSONEmpty(query)) {
                    str = "?" + SANetwork.this.utils.formGetQueryFromDict(query);
                } else {
                    str = "";
                }
                String finalEndpoint = sbAppend.append(str).toString();
                OutputStream os = null;
                try {
                    URL Url = new URL(finalEndpoint);
                    String proto = Url.getProtocol();
                    try {
                        if (proto.equals("https")) {
                            HttpsURLConnection conn = (HttpsURLConnection) SuperAwesomeNetworkBridge.urlOpenConnection(Url);
                            conn.setReadTimeout(SANetwork.this.timeout);
                            conn.setConnectTimeout(SANetwork.this.timeout);
                            conn.setUseCaches(false);
                            conn.setDoInput(true);
                            conn.setRequestMethod(method);
                            if (method.equals(Values.POST) || method.equals("PUT")) {
                                conn.setDoOutput(true);
                            }
                            if (header != null) {
                                Iterator<String> keys = header.keys();
                                while (keys.hasNext()) {
                                    String key = keys.next();
                                    String value = header.optString(key);
                                    conn.setRequestProperty(key, value);
                                }
                            }
                            SuperAwesomeNetworkBridge.urlConnectionConnect(conn);
                            if (body != null && (method.equals(Values.POST) || method.equals("PUT"))) {
                                String message = body.toString();
                                OutputStream os2 = new BufferedOutputStream(SuperAwesomeNetworkBridge.urlConnectionGetOutputStream(conn));
                                os2.write(message.getBytes());
                                os2.flush();
                                os = os2;
                            }
                            statusCode = SuperAwesomeNetworkBridge.httpUrlConnectionGetResponseCode(conn);
                            if (statusCode >= 400) {
                                in2 = new InputStreamReader(conn.getErrorStream());
                            } else {
                                in2 = new InputStreamReader(SuperAwesomeNetworkBridge.urlConnectionGetInputStream(conn));
                            }
                            response = "";
                            BufferedReader reader = new BufferedReader(in2);
                            while (true) {
                                String line = reader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    response = response + line;
                                }
                            }
                            if (os != null) {
                                os.close();
                            }
                            in2.close();
                            SuperAwesomeNetworkBridge.httpUrlConnectionDisconnect(conn);
                        } else {
                            HttpURLConnection conn2 = (HttpURLConnection) SuperAwesomeNetworkBridge.urlOpenConnection(Url);
                            conn2.setReadTimeout(SANetwork.this.timeout);
                            conn2.setConnectTimeout(SANetwork.this.timeout);
                            conn2.setUseCaches(false);
                            conn2.setDoInput(true);
                            conn2.setRequestMethod(method);
                            if (method.equals(Values.POST) || method.equals("PUT")) {
                                conn2.setDoOutput(true);
                            }
                            if (header != null) {
                                Iterator<String> keys2 = header.keys();
                                while (keys2.hasNext()) {
                                    String key2 = keys2.next();
                                    String value2 = header.optString(key2);
                                    conn2.setRequestProperty(key2, value2);
                                }
                            }
                            SuperAwesomeNetworkBridge.urlConnectionConnect(conn2);
                            if (body != null && (method.equals(Values.POST) || method.equals("PUT"))) {
                                String message2 = body.toString();
                                OutputStream os3 = new BufferedOutputStream(SuperAwesomeNetworkBridge.urlConnectionGetOutputStream(conn2));
                                os3.write(message2.getBytes());
                                os3.flush();
                                os = os3;
                            }
                            statusCode = SuperAwesomeNetworkBridge.httpUrlConnectionGetResponseCode(conn2);
                            if (statusCode >= 400) {
                                in = new InputStreamReader(conn2.getErrorStream());
                            } else {
                                in = new InputStreamReader(SuperAwesomeNetworkBridge.urlConnectionGetInputStream(conn2));
                            }
                            response = "";
                            BufferedReader reader2 = new BufferedReader(in);
                            while (true) {
                                String line2 = reader2.readLine();
                                if (line2 == null) {
                                    break;
                                } else {
                                    response = response + line2;
                                }
                            }
                            if (os != null) {
                                os.close();
                            }
                            in.close();
                            SuperAwesomeNetworkBridge.httpUrlConnectionDisconnect(conn2);
                        }
                        if (statusCode >= 400 || response == null) {
                            SANetwork.this.sendBack(listener, statusCode, null, false);
                        } else {
                            SANetwork.this.sendBack(listener, statusCode, response, true);
                        }
                    } catch (Exception e) {
                        SANetwork.this.sendBack(listener, 0, null, false);
                    }
                } catch (Exception e2) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBack(final SANetworkInterface listener, final int status, final String response, final boolean success) {
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: tv.superawesome.lib.sanetwork.request.SANetwork.2
                @Override // java.lang.Runnable
                public void run() {
                    if (listener != null) {
                        listener.saDidGetResponse(status, response, success);
                    }
                }
            });
        } catch (Exception e) {
            if (listener != null) {
                listener.saDidGetResponse(status, response, success);
            }
        }
    }
}
