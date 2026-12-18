package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: HttpVideoRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ay extends aw<String> {
    @NonNull
    public static ay an() {
        return new ay();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, java.lang.String] */
    @Override // com.my.target.aw
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String c(@NonNull String str, @NonNull Context context) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        cf cfVarT = cf.t(context);
        if (cfVarT != null) {
            this.dP = cfVarT.O(str);
            if (this.dP != 0) {
                this.bV = true;
                return (String) this.dP;
            }
            try {
                g.a("send video request: " + str);
                httpURLConnection2 = (HttpURLConnection) myTargetNetworkBridge.urlOpenConnection(new URL(str));
                try {
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setInstanceFollowRedirects(true);
                    httpURLConnection2.setRequestProperty(i.E, "close");
                    myTargetNetworkBridge.urlConnectionConnect(httpURLConnection2);
                    this.responseCode = myTargetNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                    if (this.responseCode == 200) {
                        File fileB = cfVarT.b(myTargetNetworkBridge.urlConnectionGetInputStream(httpURLConnection2), str);
                        if (fileB != null) {
                            this.dP = fileB.getAbsolutePath();
                        } else {
                            this.dO = false;
                            this.s = "video request error: can't save video to disk cache";
                            g.a(this.s);
                        }
                    } else {
                        this.dO = false;
                        this.s = "video request error: response code " + this.responseCode;
                        g.a(this.s);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnection2;
                    this.dO = false;
                    this.s = th.getMessage();
                    g.a("video request error: " + this.s);
                    httpURLConnection2 = httpURLConnection;
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = null;
            }
            if (httpURLConnection2 != null) {
                myTargetNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
            }
            return (String) this.dP;
        }
        g.a("unable to open disk cache and load/save video " + str);
        this.dO = false;
        return null;
    }
}
