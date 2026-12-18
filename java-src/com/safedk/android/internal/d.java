package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends InputStream {
    private static final String a = "SafeDKInputStream";
    private static final String b = "SafeDKInputStream1";
    private String c;
    private String d;
    private InputStream e;
    private String f = "";
    private boolean g = false;
    private Map<String, List<String>> h;
    private HttpURLConnection i;

    public d(String str, String str2, InputStream inputStream, Map<String, List<String>> map) {
        this.c = str;
        this.d = str2;
        this.e = inputStream;
        this.h = map;
    }

    public void a(HttpURLConnection httpURLConnection) {
        this.i = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        Logger.d(a, "read()");
        return this.e.read();
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] b2) throws IOException {
        int i = this.e.read(b2);
        a(b2, 0, i);
        return i;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] b2, int off, int len) throws IOException {
        int i = this.e.read(b2, off, len);
        a(b2, off, i);
        return i;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.e.available();
    }

    @Override // java.io.InputStream
    public long skip(long n) throws IOException {
        return this.e.skip(n);
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.e.reset();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.e.close();
        b();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.e.markSupported();
    }

    public void a() {
        if (!this.g) {
            b();
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            try {
                String str = new String(Arrays.copyOfRange(bArr, i, i + i2));
                Logger.d(b, str);
                this.f += str;
            } catch (Throwable th) {
                try {
                    Logger.e(a, th.getMessage());
                } catch (Throwable th2) {
                }
            }
        }
    }

    private void b() {
        this.g = true;
        Logger.d(a, this.f);
        CreativeInfoManager.a(this.c, this.d, this.f, this.h);
        this.f = null;
        this.h = null;
        if (this.i != null) {
            NetworkBridge.disposeOfConnectionToStreamMapping(this.i);
        }
    }
}
