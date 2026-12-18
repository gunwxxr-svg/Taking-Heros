package com.ironsource.sdk.utils;

import android.os.AsyncTask;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class IronSourceAsyncHttpRequestTask extends AsyncTask<String, Integer, Integer> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Integer doInBackground(String... urls) throws Throwable {
        HttpURLConnection urlConnection = null;
        try {
            try {
                URL url = new URL(urls[0]);
                try {
                    urlConnection = (HttpURLConnection) ironSourceNetworkBridge.urlOpenConnection(url);
                    urlConnection.setConnectTimeout(3000);
                    ironSourceNetworkBridge.urlConnectionGetInputStream(urlConnection);
                    if (urlConnection != null) {
                        ironSourceNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                    }
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (urlConnection != null) {
                        ironSourceNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                    }
                } catch (Throwable th) {
                    th = th;
                    if (urlConnection != null) {
                        ironSourceNetworkBridge.httpUrlConnectionDisconnect(urlConnection);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return 1;
    }
}
