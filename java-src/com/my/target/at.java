package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: HttpAdRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class at extends aw<String> {
    @NonNull
    public static at ah() {
        return new at();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [T, java.lang.String] */
    @Override // com.my.target.aw
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String c(@NonNull String str, @NonNull Context context) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            g.a("send ad request: " + str);
            httpURLConnection = (HttpURLConnection) myTargetNetworkBridge.urlOpenConnection(new URL(str));
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty(i.E, "close");
                myTargetNetworkBridge.urlConnectionConnect(httpURLConnection);
                this.responseCode = myTargetNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                if (this.responseCode == 200) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(myTargetNetworkBridge.urlConnectionGetInputStream(httpURLConnection), Charset.forName("UTF-8")));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    bufferedReader.close();
                    this.dP = sb.toString();
                } else if (this.responseCode != 204) {
                    this.dO = false;
                    this.s = "ad request error: response code " + this.responseCode;
                    g.a(this.s);
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                this.dO = false;
                this.s = th.getMessage();
                g.a("ad request error: " + this.s);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (httpURLConnection != null) {
            myTargetNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
        }
        return (String) this.dP;
    }
}
