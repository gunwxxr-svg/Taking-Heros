package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: compiled from: HttpStatRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public class ax extends aw<String> {
    private static final int dQ = 10;
    private int bT;

    @NonNull
    public static ax am() {
        return new ax();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.my.target.aw
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String c(@NonNull String str, @NonNull Context context) {
        this.bT = 0;
        g(str, context);
        return (String) this.dP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g(@NonNull String str, @NonNull Context context) {
        ba baVarF;
        Throwable th;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        String strA = null;
        g.a("send stat request: " + str);
        try {
            baVarF = ba.f(context);
        } catch (Throwable th2) {
            g.a("MyTargetCookieManager error");
            th2.printStackTrace();
            baVarF = null;
        }
        try {
            httpURLConnection2 = (HttpURLConnection) myTargetNetworkBridge.urlOpenConnection(new URL(str));
            try {
                httpURLConnection2.setReadTimeout(10000);
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setRequestMethod(Values.GET);
                httpURLConnection2.addRequestProperty(Values.USER_AGENT, System.getProperty("http.agent"));
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.setRequestProperty(i.E, "close");
                if (baVarF != null) {
                    baVarF.b(httpURLConnection2);
                }
                this.responseCode = myTargetNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                InputStream inputStreamUrlConnectionGetInputStream = myTargetNetworkBridge.urlConnectionGetInputStream(httpURLConnection2);
                if (inputStreamUrlConnectionGetInputStream != null) {
                    inputStreamUrlConnectionGetInputStream.close();
                }
                if (this.responseCode == 200 || this.responseCode == 204 || this.responseCode == 404 || this.responseCode == 403) {
                    if (baVarF != null) {
                        baVarF.a(httpURLConnection2);
                    }
                    this.dP = str;
                } else if (this.responseCode == 302 || this.responseCode == 301 || this.responseCode == 303) {
                    this.bT++;
                    strA = a(httpURLConnection2);
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = httpURLConnection2;
                this.dO = false;
                this.s = th.getMessage();
                g.a("stat request error: " + this.s);
                httpURLConnection2 = httpURLConnection;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        if (httpURLConnection2 != null) {
            myTargetNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
        }
        if (strA != null) {
            g.a("redirected to: " + strA);
            g(strA, context);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Nullable
    private String a(@NonNull HttpURLConnection httpURLConnection) {
        if (this.bT <= 10) {
            try {
                ?? string = httpURLConnection.getURL().toURI().resolve(new URI(httpURLConnection.getHeaderField("Location"))).toString();
                if (cn.S(string)) {
                    this.dP = string;
                } else {
                    return string;
                }
            } catch (URISyntaxException e) {
                return null;
            }
        }
        return null;
    }
}
