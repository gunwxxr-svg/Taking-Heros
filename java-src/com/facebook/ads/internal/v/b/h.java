package com.facebook.ads.internal.v.b;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class h implements n {
    public final String a;
    private HttpURLConnection b;
    private InputStream c;
    private volatile int d;
    private volatile String e;

    public h(h hVar) {
        this.d = Integer.MIN_VALUE;
        this.a = hVar.a;
        this.e = hVar.e;
        this.d = hVar.d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        this(str, TextUtils.isEmpty(fileExtensionFromUrl) ? null : singleton.getMimeTypeFromExtension(fileExtensionFromUrl));
    }

    public h(String str, String str2) {
        this.d = Integer.MIN_VALUE;
        this.a = (String) j.a(str);
        this.e = str2;
    }

    private HttpURLConnection a(int i, int i2) throws IOException, l {
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.a;
        int i3 = 0;
        do {
            Log.d("ProxyCache", "Open connection " + (i > 0 ? " with offset " + i : "") + " to " + headerField);
            httpURLConnection = (HttpURLConnection) FacebookAudienceNetworkNetworkBridge.urlOpenConnection(new URL(headerField));
            if (i > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + i + "-");
            }
            if (i2 > 0) {
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
            }
            int iHttpUrlConnectionGetResponseCode = FacebookAudienceNetworkNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
            z = iHttpUrlConnectionGetResponseCode == 301 || iHttpUrlConnectionGetResponseCode == 302 || iHttpUrlConnectionGetResponseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i3++;
                FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            }
            if (i3 > 5) {
                throw new l("Too many redirects: " + i3);
            }
        } while (z);
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    private void d() throws Throwable {
        InputStream inputStreamUrlConnectionGetInputStream;
        HttpURLConnection httpURLConnectionA;
        Log.d("ProxyCache", "Read content info from " + this.a);
        try {
            httpURLConnectionA = a(0, 10000);
            try {
                this.d = httpURLConnectionA.getContentLength();
                this.e = httpURLConnectionA.getContentType();
                inputStreamUrlConnectionGetInputStream = FacebookAudienceNetworkNetworkBridge.urlConnectionGetInputStream(httpURLConnectionA);
                try {
                    try {
                        Log.i("ProxyCache", "Content info for `" + this.a + "`: mime: " + this.e + ", content-length: " + this.d);
                        m.a(inputStreamUrlConnectionGetInputStream);
                        if (httpURLConnectionA != null) {
                            FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                        }
                    } catch (IOException e) {
                        e = e;
                        Log.e("ProxyCache", "Error fetching info from " + this.a, e);
                        m.a(inputStreamUrlConnectionGetInputStream);
                        if (httpURLConnectionA != null) {
                            FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    m.a(inputStreamUrlConnectionGetInputStream);
                    if (httpURLConnectionA != null) {
                        FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                inputStreamUrlConnectionGetInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                inputStreamUrlConnectionGetInputStream = null;
                m.a(inputStreamUrlConnectionGetInputStream);
                if (httpURLConnectionA != null) {
                    FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStreamUrlConnectionGetInputStream = null;
            httpURLConnectionA = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamUrlConnectionGetInputStream = null;
            httpURLConnectionA = null;
        }
    }

    @Override // com.facebook.ads.internal.v.b.n
    public synchronized int a() {
        if (this.d == Integer.MIN_VALUE) {
            d();
        }
        return this.d;
    }

    @Override // com.facebook.ads.internal.v.b.n
    public int a(byte[] bArr) throws l {
        if (this.c == null) {
            throw new l("Error reading data from " + this.a + ": connection is absent!");
        }
        try {
            return this.c.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new i("Reading source " + this.a + " is interrupted", e);
        } catch (IOException e2) {
            throw new l("Error reading data from " + this.a, e2);
        }
    }

    @Override // com.facebook.ads.internal.v.b.n
    public void a(int i) throws l {
        try {
            this.b = a(i, -1);
            this.e = this.b.getContentType();
            this.c = new BufferedInputStream(FacebookAudienceNetworkNetworkBridge.urlConnectionGetInputStream(this.b), 8192);
            HttpURLConnection httpURLConnection = this.b;
            int iHttpUrlConnectionGetResponseCode = FacebookAudienceNetworkNetworkBridge.httpUrlConnectionGetResponseCode(this.b);
            int contentLength = httpURLConnection.getContentLength();
            if (iHttpUrlConnectionGetResponseCode != 200) {
                contentLength = iHttpUrlConnectionGetResponseCode == 206 ? contentLength + i : this.d;
            }
            this.d = contentLength;
        } catch (IOException e) {
            throw new l("Error opening connection for " + this.a + " with offset " + i, e);
        }
    }

    @Override // com.facebook.ads.internal.v.b.n
    public void b() throws l {
        if (this.b != null) {
            try {
                FacebookAudienceNetworkNetworkBridge.httpUrlConnectionDisconnect(this.b);
            } catch (NullPointerException e) {
                throw new l("Error disconnecting HttpUrlConnection", e);
            }
        }
    }

    public synchronized String c() {
        if (TextUtils.isEmpty(this.e)) {
            d();
        }
        return this.e;
    }

    public String toString() {
        return "HttpUrlSource{url='" + this.a + "}";
    }
}
