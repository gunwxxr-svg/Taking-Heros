package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinLogger;
import com.mopub.common.Constants;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tonyodev.fetch.FetchConst;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes4.dex */
class ag {
    private static final Object a = null;
    private final AppLovinSdkImpl b;
    private final AppLovinLogger c;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ag;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ag;-><clinit>()V");
            safedk_ag_clinit_123e217d76828eb85f251a17e3a31f1c();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ag;-><clinit>()V");
        }
    }

    ag(AppLovinSdkImpl appLovinSdkImpl) {
        this.b = appLovinSdkImpl;
        this.c = appLovinSdkImpl.getLogger();
    }

    private int a(Throwable th) {
        if (th instanceof UnknownHostException) {
            return AppLovinErrorCodes.NO_NETWORK;
        }
        if (th instanceof SocketTimeoutException) {
            return -102;
        }
        if (th instanceof IOException) {
            String message = th.getMessage();
            return (message == null || !message.toLowerCase(Locale.ENGLISH).contains("authentication challenge")) ? -100 : 401;
        }
        if (th instanceof JSONException) {
            return FetchConst.ERROR_CONNECTION_TIMEOUT;
        }
        return -1;
    }

    private HttpURLConnection a(String str, String str2, int i) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) AppLovinNetworkBridge.urlOpenConnection(new URL(str));
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(i < 0 ? ((Integer) this.b.get(ee.w)).intValue() : i);
        if (i < 0) {
            i = ((Integer) this.b.get(ee.y)).intValue();
        }
        httpURLConnection.setReadTimeout(i);
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    private static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e) {
            }
        }
    }

    private <T> void a(String str, int i, String str2, String str3, T t, ai<T> aiVar) throws JSONException {
        this.c.d("ConnectionManager", i + " received from from \"" + str3 + "\": " + str);
        if (i < 200 || i >= 300) {
            this.c.e("ConnectionManager", i + " error received from \"" + str3 + "\"");
            aiVar.a(i);
            return;
        }
        boolean z = str != null && str.length() > 2;
        if (i != 204 && z) {
            try {
                Object jSONObject = str;
                if (!(t instanceof String)) {
                    if (t instanceof gj) {
                        jSONObject = gk.a(str, this.b);
                    } else if (t instanceof JSONObject) {
                        jSONObject = new JSONObject(str);
                    } else {
                        this.c.e("ConnectionManager", "Unable to handle '" + t.getClass().getName() + "'");
                        jSONObject = t;
                    }
                }
                t = (T) jSONObject;
            } catch (JSONException e) {
                this.c.e("ConnectionManager", "Invalid JSON returned from \"" + str3 + "\"", e);
            } catch (SAXException e2) {
                this.c.e("ConnectionManager", "Invalid XML returned from \"" + str3 + "\"", e2);
            }
        }
        aiVar.a(t, i);
    }

    private void a(String str, String str2, int i, long j) {
        this.c.i("ConnectionManager", "Successful " + str + " returned " + i + " in " + ((System.currentTimeMillis() - j) / 1000.0f) + " s over " + aj.a(this.b) + " to \"" + str2 + "\"");
    }

    private void a(String str, String str2, int i, long j, Throwable th) {
        this.c.e("ConnectionManager", "Failed " + str + " returned " + i + " in " + ((System.currentTimeMillis() - j) / 1000.0f) + " s over " + aj.a(this.b) + " to \"" + str2 + "\"", th);
    }

    private static void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                AppLovinNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            } catch (Exception e) {
            }
        }
    }

    static void safedk_ag_clinit_123e217d76828eb85f251a17e3a31f1c() {
        a = new JSONObject();
    }

    void a(String str, ai<String> aiVar) {
        a(str, Values.GET, -1, null, "", true, aiVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    <T> void a(String str, String str2, int i, JSONObject jSONObject, T t, boolean z, ah ahVar, ai<T> aiVar) {
        String strReplace;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnectionA;
        InputStream inputStreamUrlConnectionGetInputStream;
        if (str == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No method specified");
        }
        if (aiVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        if (!str.toLowerCase().startsWith(Constants.HTTP)) {
            this.c.userError("ConnectionManager", "Requested postback submission to non HTTP endpoint " + str + "; skipping...");
            aiVar.a(-900);
            return;
        }
        if (!((Boolean) this.b.get(ee.bS)).booleanValue() || str.contains("https://")) {
            strReplace = str;
        } else {
            this.b.getLogger().w("ConnectionManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            strReplace = str.replace("http://", "https://");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = null;
        ?? r11 = 0;
         = 0;
        r11 = 0;
        ?? r12 = 0;
        try {
            this.c.i("ConnectionManager", "Sending " + str2 + " request to \"" + strReplace + "\"...");
            httpURLConnectionA = a(strReplace, str2, i);
            if (jSONObject != null) {
                try {
                    string = jSONObject.toString();
                    this.c.d("ConnectionManager", "Request to \"" + strReplace + "\" is " + string);
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                    httpURLConnectionA.setDoOutput(true);
                    httpURLConnectionA.setFixedLengthStreamingMode(string.getBytes(Charset.forName("UTF-8")).length);
                    PrintWriter printWriterPrintWriterCtor = AppLovinFilesBridge.printWriterCtor(new OutputStreamWriter(AppLovinNetworkBridge.urlConnectionGetOutputStream(httpURLConnectionA), "UTF8"));
                    printWriterPrintWriterCtor.print(string);
                    printWriterPrintWriterCtor.close();
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnectionA;
                    try {
                        int iA = a(th);
                        a(str2, strReplace, iA, jCurrentTimeMillis, th);
                        aiVar.a(iA);
                        a((InputStream) r11);
                        a(httpURLConnection);
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnectionA = httpURLConnection;
                        r12 = r11;
                        a((InputStream) r12);
                        a(httpURLConnectionA);
                        throw th;
                    }
                }
            }
            try {
                try {
                    int iHttpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionA);
                    String contentType = httpURLConnectionA.getContentType();
                    if (iHttpUrlConnectionGetResponseCode > 0) {
                        a(str2, strReplace, iHttpUrlConnectionGetResponseCode, jCurrentTimeMillis);
                        inputStreamUrlConnectionGetInputStream = AppLovinNetworkBridge.urlConnectionGetInputStream(httpURLConnectionA);
                        try {
                            if (z) {
                                String strA = aj.a(inputStreamUrlConnectionGetInputStream, this.b);
                                if (ahVar != null) {
                                    if (strA != null) {
                                        ahVar.b(strA.length());
                                    }
                                    ahVar.a(System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                a(strA, AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionA), contentType, strReplace, t, aiVar);
                            } else {
                                if (ahVar != null) {
                                    ahVar.a(System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                aiVar.a(t, iHttpUrlConnectionGetResponseCode);
                            }
                        } catch (MalformedURLException e) {
                            if (z) {
                                aiVar.a(CommonEvents.UNSUBSCRIBED_TO_PUSH);
                            } else {
                                aiVar.a(t, CommonEvents.UNSUBSCRIBED_TO_PUSH);
                            }
                        }
                    } else {
                        a(str2, strReplace, iHttpUrlConnectionGetResponseCode, jCurrentTimeMillis, null);
                        aiVar.a(iHttpUrlConnectionGetResponseCode);
                        inputStreamUrlConnectionGetInputStream = null;
                    }
                } catch (MalformedURLException e2) {
                    inputStreamUrlConnectionGetInputStream = null;
                }
                a(inputStreamUrlConnectionGetInputStream);
                a(httpURLConnectionA);
            } catch (Throwable th3) {
                th = th3;
                r12 = string;
                a((InputStream) r12);
                a(httpURLConnectionA);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
    }

    <T> void a(String str, String str2, int i, JSONObject jSONObject, T t, boolean z, ai<T> aiVar) {
        a(str, str2, i, jSONObject, t, z, null, aiVar);
    }
}
