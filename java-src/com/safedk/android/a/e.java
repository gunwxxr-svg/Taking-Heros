package com.safedk.android.a;

import com.safedk.android.SafeDK;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final String a = e.class.getSimpleName();
    private static final String b = "http";
    private HttpURLConnection c;

    public e(URLConnection uRLConnection) {
        this.c = (HttpURLConnection) uRLConnection;
    }

    public void a(boolean z) {
        this.c.setUseCaches(z);
    }

    public void a(String str) throws ProtocolException {
        this.c.setRequestMethod(str);
    }

    public void a(String str, String str2) {
        this.c.setRequestProperty(str, str2);
    }

    public void b(boolean z) {
        this.c.setDoOutput(z);
    }

    public OutputStream a() throws IOException {
        return this.c.getOutputStream();
    }

    public void c(boolean z) {
        this.c.setInstanceFollowRedirects(z);
    }

    public int b() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int responseCode = this.c.getResponseCode();
        if (!((Boolean) g.a(this.c, "connected")).booleanValue()) {
            NetworkBridge.monitorRequest(SafeDK.a, jCurrentTimeMillis, this.c.getURL().toString(), "http");
        }
        return responseCode;
    }

    public URL c() {
        return this.c.getURL();
    }

    public void b(String str, String str2) {
        this.c.addRequestProperty(str, str2);
    }

    public void a(int i) {
        this.c.setConnectTimeout(i);
    }

    public void d() {
        this.c.disconnect();
    }

    public InputStream e() throws IOException {
        return this.c.getInputStream();
    }

    public void f() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c.connect();
        NetworkBridge.monitorRequest(SafeDK.a, jCurrentTimeMillis, this.c.getURL().toString(), "http");
    }

    public String b(String str) {
        return this.c.getHeaderField(str);
    }

    public InputStream g() {
        return this.c.getErrorStream();
    }

    public void d(boolean z) {
        this.c.setDoInput(z);
    }

    public void b(int i) {
        this.c.setReadTimeout(i);
    }
}
