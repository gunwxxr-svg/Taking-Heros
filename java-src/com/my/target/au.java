package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: HttpImageRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class au extends aw<Bitmap> {
    @NonNull
    public static au ai() {
        return new au();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v20, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r2v14, types: [T, android.graphics.Bitmap] */
    @Override // com.my.target.aw
    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bitmap c(@NonNull String str, @NonNull Context context) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        cf cfVarT = cf.t(context);
        if (cfVarT != null) {
            this.dP = cfVarT.getBitmap(str);
            if (this.dP != 0) {
                this.bV = true;
                return (Bitmap) this.dP;
            }
        } else {
            g.a("unable to open disk cache and get image " + str);
        }
        HttpURLConnection httpURLConnection2 = null;
        try {
            g.a("send image request: " + str);
            httpURLConnection = (HttpURLConnection) myTargetNetworkBridge.urlOpenConnection(new URL(str));
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty(i.E, "close");
                myTargetNetworkBridge.urlConnectionConnect(httpURLConnection);
                this.responseCode = myTargetNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                if (this.responseCode == 200) {
                    InputStream inputStreamUrlConnectionGetInputStream = myTargetNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                    if (cfVarT != null) {
                        File fileA = cfVarT.a(inputStreamUrlConnectionGetInputStream, str);
                        if (fileA != null) {
                            this.dP = BitmapFactory.decodeFile(fileA.getAbsolutePath());
                        } else {
                            this.dO = false;
                            this.s = "image request error: can't save image to disk cache";
                            g.a(this.s);
                        }
                    } else {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamUrlConnectionGetInputStream, 8192);
                        this.dP = BitmapFactory.decodeStream(bufferedInputStream);
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e) {
                            g.a(e.getMessage());
                        }
                    }
                } else {
                    this.dO = false;
                    this.s = "image request error: response code " + this.responseCode;
                    g.a(this.s);
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                this.dO = false;
                this.s = th.getMessage();
                g.a("image request error: " + this.s);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (httpURLConnection != null) {
            myTargetNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
        }
        return (Bitmap) this.dP;
    }
}
