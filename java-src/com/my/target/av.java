package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: HttpLogRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public class av extends aw<Void> {

    @Nullable
    private String dN;

    @NonNull
    public static av aj() {
        return new av();
    }

    @Nullable
    public String getBody() {
        return this.dN;
    }

    @NonNull
    public av x(@Nullable String str) {
        this.dN = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:21:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:? A[SYNTHETIC] */
    @Override // com.my.target.aw
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void c(@NonNull String str, @NonNull Context context) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Throwable th2;
        if (this.dN == null) {
            g.a("can't send log request: body is null");
            this.dO = false;
        } else {
            g.a("send log request");
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) myTargetNetworkBridge.urlOpenConnection(new URL(str));
                try {
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setConnectTimeout(5000);
                    httpURLConnection2.setReadTimeout(5000);
                    httpURLConnection2.setRequestMethod(Values.POST);
                    httpURLConnection2.setRequestProperty("Content-Type", "text/html; charset=utf-8");
                    httpURLConnection2.setRequestProperty(i.E, "close");
                    myTargetNetworkBridge.urlConnectionConnect(httpURLConnection2);
                    OutputStream outputStreamUrlConnectionGetOutputStream = myTargetNetworkBridge.urlConnectionGetOutputStream(httpURLConnection2);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStreamUrlConnectionGetOutputStream, Charset.forName("UTF-8")));
                    bufferedWriter.write(this.dN);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStreamUrlConnectionGetOutputStream.close();
                    myTargetNetworkBridge.urlConnectionGetInputStream(httpURLConnection2).close();
                    if (httpURLConnection2 != null) {
                        myTargetNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        throw th2;
                    }
                    myTargetNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
            }
        }
        return null;
    }
}
