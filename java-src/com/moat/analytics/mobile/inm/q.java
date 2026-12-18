package com.moat.analytics.mobile.inm;

import com.safedk.android.internal.partials.MoatAnalyticsNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
class q {
    q() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    static com.moat.analytics.mobile.inm.a.b.a<String> a(String str) {
        com.moat.analytics.mobile.inm.a.b.a<String> aVarA;
        ?? e = 0;
        e = 0;
        e = 0;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) MoatAnalyticsNetworkBridge.urlOpenConnection(new URL(str));
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setRequestMethod(Values.GET);
                httpURLConnection.setDoInput(true);
                MoatAnalyticsNetworkBridge.urlConnectionConnect(httpURLConnection);
                if (MoatAnalyticsNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection) >= 400) {
                    aVarA = com.moat.analytics.mobile.inm.a.b.a.a();
                } else {
                    e = MoatAnalyticsNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                    aVarA = com.moat.analytics.mobile.inm.a.b.a.a(a((InputStream) e));
                    if (e != 0) {
                        try {
                            e.close();
                        } catch (IOException e2) {
                            e = e2;
                        }
                    }
                }
            } catch (IOException e3) {
                aVarA = com.moat.analytics.mobile.inm.a.b.a.a();
                if (e != 0) {
                    try {
                        e.close();
                    } catch (IOException e4) {
                    }
                }
            }
            return aVarA;
        } catch (Throwable th) {
            if (e != 0) {
                try {
                    e.close();
                } catch (IOException e5) {
                }
            }
            throw th;
        }
    }

    private static String a(InputStream inputStream) throws IOException {
        char[] cArr = new char[256];
        StringBuilder sb = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
        int i = 0;
        do {
            int i2 = inputStreamReader.read(cArr, 0, 256);
            if (i2 <= 0) {
                break;
            }
            i += i2;
            sb.append(cArr, 0, i2);
        } while (i < 1024);
        return sb.toString();
    }
}
