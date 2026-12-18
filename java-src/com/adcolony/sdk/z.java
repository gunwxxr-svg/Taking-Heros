package com.adcolony.sdk;

import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes3.dex */
class z {
    URL a;

    public z(URL url) {
        this.a = url;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    public int a(String str) throws Throwable {
        Throwable th;
        DataOutputStream dataOutputStream;
        GZIPOutputStream gZIPOutputStream;
        HttpURLConnection httpURLConnection;
        IOException e;
        boolean z = true;
        boolean z2 = false;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) AdColonyNetworkBridge.urlOpenConnection(this.a);
            try {
                httpURLConnection2.setRequestMethod(Values.POST);
                httpURLConnection2.setRequestProperty("Content-Encoding", RESTClient.GZIP);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                httpURLConnection2.setDoInput(true);
                gZIPOutputStream = new GZIPOutputStream(AdColonyNetworkBridge.urlConnectionGetOutputStream(httpURLConnection2));
                try {
                    dataOutputStream = new DataOutputStream(gZIPOutputStream);
                    try {
                        dataOutputStream.write(str.getBytes(Charset.forName("UTF-8")));
                        dataOutputStream.close();
                        try {
                            int iHttpUrlConnectionGetResponseCode = AdColonyNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                            if (dataOutputStream != null) {
                            }
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (httpURLConnection2 != null) {
                                if (AdColonyNetworkBridge.urlConnectionGetInputStream(httpURLConnection2) != null) {
                                    AdColonyNetworkBridge.urlConnectionGetInputStream(httpURLConnection2).close();
                                }
                                AdColonyNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                            }
                            return iHttpUrlConnectionGetResponseCode;
                        } catch (IOException e2) {
                            e = e2;
                            httpURLConnection = httpURLConnection2;
                            try {
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = z;
                                if (dataOutputStream != null && !z2) {
                                    dataOutputStream.close();
                                }
                                if (gZIPOutputStream != null) {
                                    gZIPOutputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    throw th;
                                }
                                if (AdColonyNetworkBridge.urlConnectionGetInputStream(httpURLConnection) != null) {
                                    AdColonyNetworkBridge.urlConnectionGetInputStream(httpURLConnection).close();
                                }
                                AdColonyNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = true;
                            httpURLConnection = httpURLConnection2;
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                            }
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (httpURLConnection != null) {
                                throw th;
                            }
                            if (AdColonyNetworkBridge.urlConnectionGetInputStream(httpURLConnection) != null) {
                                AdColonyNetworkBridge.urlConnectionGetInputStream(httpURLConnection).close();
                            }
                            AdColonyNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        z = false;
                        httpURLConnection = httpURLConnection2;
                    } catch (Throwable th4) {
                        th = th4;
                        httpURLConnection = httpURLConnection2;
                    }
                } catch (IOException e4) {
                    e = e4;
                    z = false;
                    dataOutputStream = null;
                    httpURLConnection = httpURLConnection2;
                } catch (Throwable th5) {
                    th = th5;
                    dataOutputStream = null;
                    httpURLConnection = httpURLConnection2;
                }
            } catch (IOException e5) {
                e = e5;
                z = false;
                dataOutputStream = null;
                gZIPOutputStream = null;
                httpURLConnection = httpURLConnection2;
            } catch (Throwable th6) {
                th = th6;
                dataOutputStream = null;
                gZIPOutputStream = null;
                httpURLConnection = httpURLConnection2;
            }
        } catch (IOException e6) {
            e = e6;
            z = false;
            dataOutputStream = null;
            gZIPOutputStream = null;
            httpURLConnection = null;
        } catch (Throwable th7) {
            th = th7;
            dataOutputStream = null;
            gZIPOutputStream = null;
            httpURLConnection = null;
        }
    }
}
