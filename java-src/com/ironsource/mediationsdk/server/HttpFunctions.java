package com.ironsource.mediationsdk.server;

import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSourceObject;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public class HttpFunctions {
    public static final String ERROR_PREFIX = "ERROR:";
    private static final String SERVER_BAD_REQUEST_ERROR = "Bad Request - 400";
    private static final String SERVER_REQUEST_ENCODING = "UTF-8";
    private static final String SERVER_REQUEST_GET_METHOD = "GET";
    private static final String SERVER_REQUEST_POST_METHOD = "POST";
    private static final int SERVER_REQUEST_TIMEOUT = 15000;

    public static String getStringFromURL(String link) throws Exception {
        return getStringFromURL(link, null);
    }

    public static String getStringFromURL(String link, IronSourceObject.IResponseListener listener) throws Exception {
        HttpURLConnection conn = null;
        BufferedReader reader = null;
        try {
            URL requestURL = new URL(link);
            conn = (HttpURLConnection) ironSourceNetworkBridge.urlOpenConnection(requestURL);
            conn.setReadTimeout(15000);
            conn.setConnectTimeout(15000);
            conn.setRequestMethod("GET");
            conn.setDoInput(true);
            ironSourceNetworkBridge.urlConnectionConnect(conn);
            int responseCode = ironSourceNetworkBridge.httpUrlConnectionGetResponseCode(conn);
            if (responseCode == 400) {
                if (listener != null) {
                    listener.onUnrecoverableError(SERVER_BAD_REQUEST_ERROR);
                }
                if (conn != null) {
                    ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
                }
                if (0 != 0) {
                    reader.close();
                }
                return null;
            }
            BufferedReader reader2 = new BufferedReader(new InputStreamReader(ironSourceNetworkBridge.urlConnectionGetInputStream(conn)));
            try {
                StringBuilder stringBuilder = new StringBuilder();
                while (true) {
                    String line = reader2.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuilder.append(line);
                }
                String result = stringBuilder.toString();
                if (TextUtils.isEmpty(result)) {
                    if (conn != null) {
                        ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
                    }
                    if (reader2 != null) {
                        reader2.close();
                    }
                    return null;
                }
                if (conn != null) {
                    ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
                }
                if (reader2 != null) {
                    reader2.close();
                }
                return result;
            } catch (Exception e) {
                reader = reader2;
                if (conn != null) {
                    ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
                }
                if (reader != null) {
                    reader.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                reader = reader2;
                if (conn != null) {
                    ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
                }
                if (reader != null) {
                    reader.close();
                }
                throw th;
            }
        } catch (Exception e2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean getStringFromPostWithAutho(String url, String json, String userName, String password) {
        OutputStream os = null;
        HttpURLConnection conn = null;
        try {
            URL requestURL = new URL(url);
            String authorizationString = IronSourceUtils.getBase64Auth(userName, password);
            conn = (HttpURLConnection) ironSourceNetworkBridge.urlOpenConnection(requestURL);
            conn.setReadTimeout(15000);
            conn.setConnectTimeout(15000);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", authorizationString);
            conn.setDoInput(true);
            conn.setDoOutput(true);
            os = ironSourceNetworkBridge.urlConnectionGetOutputStream(conn);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
            writer.write(json);
            writer.flush();
            writer.close();
            int responseCode = ironSourceNetworkBridge.httpUrlConnectionGetResponseCode(conn);
            boolean z = responseCode == 200;
        } catch (Exception e) {
            return false;
        } finally {
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            if (conn != null) {
                ironSourceNetworkBridge.httpUrlConnectionDisconnect(conn);
            }
        }
    }
}
