package com.smaato.soma.internal.utilities;

import android.os.AsyncTask;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.exception.LoadingBeaconFailed;
import com.smaato.soma.internal.requests.RequestsBuilder;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class GetRequestTask extends AsyncTask<Vector<String>, String, String> {
    public static String TAG;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/utilities/GetRequestTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/utilities/GetRequestTask;-><clinit>()V");
            safedk_GetRequestTask_clinit_757e5945c3eb57b8fcd9d965b4d2d742();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/utilities/GetRequestTask;-><clinit>()V");
        }
    }

    static void safedk_GetRequestTask_clinit_757e5945c3eb57b8fcd9d965b4d2d742() {
        TAG = "GetRequestTask##";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(Vector<String>... params) {
        String responseString = null;
        if (params == null || params[0] == null) {
            return null;
        }
        for (String url : params[0]) {
            try {
                Debugger.showLog(new LogMessage(TAG, " Burl##" + url, 1, DebugCategory.VERVOSE));
                HttpURLConnection connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(new URL(url));
                connection.setRequestMethod(Values.GET);
                connection.setRequestProperty(Values.USER_AGENT, RequestsBuilder.getInstance().getUserAgent());
                connection.setDoInput(true);
                SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
                InputStream is = openConnectionCheckRedirects(connection);
                is.close();
                if (SmaatoSOMASDKNetworkBridge.httpUrlConnectionGetResponseCode(connection) == 200) {
                    BufferedReader br = new BufferedReader(new InputStreamReader(SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(connection)));
                    while (true) {
                        String line = br.readLine();
                        if (line == null) {
                            break;
                        }
                        responseString = responseString + line;
                    }
                } else {
                    responseString = "";
                }
                SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(connection);
            } catch (Exception e) {
            }
        }
        return responseString;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String result) {
        super.onPostExecute(result);
    }

    private InputStream openConnectionCheckRedirects(URLConnection c) throws IOException, LoadingBeaconFailed {
        boolean redir;
        HttpURLConnection http;
        int stat;
        int redirects = 0;
        InputStream in = null;
        do {
            try {
                if (c instanceof HttpURLConnection) {
                    ((HttpURLConnection) c).setInstanceFollowRedirects(false);
                }
                in = SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(c);
                redir = false;
                if ((c instanceof HttpURLConnection) && (stat = SmaatoSOMASDKNetworkBridge.httpUrlConnectionGetResponseCode((http = (HttpURLConnection) c))) >= 300 && stat <= 307 && stat != 306 && stat != 304) {
                    URL base = http.getURL();
                    String loc = http.getHeaderField("Location");
                    URL target = null;
                    if (loc != null) {
                        target = new URL(base, loc);
                    }
                    SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(http);
                    if (target == null || ((!target.getProtocol().equals(Constants.HTTP) && !target.getProtocol().equals("https")) || redirects >= 5)) {
                        throw new SecurityException("illegal URL redirect");
                    }
                    redir = true;
                    c = SmaatoSOMASDKNetworkBridge.urlOpenConnection(target);
                    redirects++;
                }
            } catch (EOFException e) {
            } catch (FileNotFoundException e2) {
            } catch (MalformedURLException e3) {
            } catch (ProtocolException e4) {
            } catch (SocketTimeoutException e5) {
            } catch (UnknownHostException e6) {
            } catch (Exception e7) {
                throw new LoadingBeaconFailed(e7);
            }
        } while (redir);
        return in;
    }
}
