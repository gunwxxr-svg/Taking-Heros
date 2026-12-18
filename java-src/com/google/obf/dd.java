package com.google.obf;

import android.text.TextUtils;
import android.util.Log;
import com.mopub.common.Constants;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class dd implements dg {
    private static final Pattern b = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private static final AtomicReference<byte[]> c = new AtomicReference<>();
    private final boolean d;
    private final int e;
    private final int f;
    private final String g;
    private final dx<String> h;
    private final HashMap<String, String> i = new HashMap<>();
    private final di j;
    private db k;
    private HttpURLConnection l;
    private InputStream m;
    private boolean n;
    private long o;
    private long p;
    private long q;
    private long r;

    public dd(String str, dx<String> dxVar, di diVar, int i, int i2, boolean z) {
        this.g = dl.a(str);
        this.h = dxVar;
        this.j = diVar;
        this.e = i;
        this.f = i2;
        this.d = z;
    }

    @Override // com.google.obf.da
    public long a(db dbVar) throws dg.a {
        long j;
        long j2 = 0;
        this.k = dbVar;
        this.r = 0L;
        this.q = 0L;
        try {
            this.l = b(dbVar);
            try {
                int responseCode = this.l.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = this.l.getHeaderFields();
                    d();
                    throw new dg.c(responseCode, headerFields, dbVar);
                }
                String contentType = this.l.getContentType();
                if (this.h != null && !this.h.a(contentType)) {
                    d();
                    throw new dg.b(contentType, dbVar);
                }
                if (responseCode == 200 && dbVar.d != 0) {
                    j2 = dbVar.d;
                }
                this.o = j2;
                if ((dbVar.g & 1) == 0) {
                    long jA = a(this.l);
                    if (dbVar.e != -1) {
                        j = dbVar.e;
                    } else {
                        j = jA != -1 ? jA - this.o : -1L;
                    }
                    this.p = j;
                } else {
                    this.p = dbVar.e;
                }
                try {
                    this.m = this.l.getInputStream();
                    this.n = true;
                    if (this.j != null) {
                        this.j.a();
                    }
                    return this.p;
                } catch (IOException e) {
                    d();
                    throw new dg.a(e, dbVar, 1);
                }
            } catch (IOException e2) {
                d();
                String strValueOf = String.valueOf(dbVar.a.toString());
                throw new dg.a(strValueOf.length() != 0 ? "Unable to connect to ".concat(strValueOf) : new String("Unable to connect to "), e2, dbVar, 1);
            }
        } catch (IOException e3) {
            String strValueOf2 = String.valueOf(dbVar.a.toString());
            throw new dg.a(strValueOf2.length() != 0 ? "Unable to connect to ".concat(strValueOf2) : new String("Unable to connect to "), e3, dbVar, 1);
        }
    }

    @Override // com.google.obf.da
    public int a(byte[] bArr, int i, int i2) throws dg.a {
        try {
            c();
            return b(bArr, i, i2);
        } catch (IOException e) {
            throw new dg.a(e, this.k, 2);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0033 */
    @Override // com.google.obf.da
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() throws com.google.obf.dg.a {
        /*
            r6 = this;
            r5 = 0
            r4 = 0
            java.io.InputStream r0 = r6.m     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L14
            java.net.HttpURLConnection r0 = r6.l     // Catch: java.lang.Throwable -> L33
            long r2 = r6.b()     // Catch: java.lang.Throwable -> L33
            com.google.obf.ea.a(r0, r2)     // Catch: java.lang.Throwable -> L33
            java.io.InputStream r0 = r6.m     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L33
            r0.close()     // Catch: java.io.IOException -> L29 java.lang.Throwable -> L33
        L14:
            r6.m = r5
            r6.d()
            boolean r0 = r6.n
            if (r0 == 0) goto L28
            r6.n = r4
            com.google.obf.di r0 = r6.j
            if (r0 == 0) goto L28
            com.google.obf.di r0 = r6.j
            r0.b()
        L28:
            return
        L29:
            r0 = move-exception
            com.google.obf.dg$a r1 = new com.google.obf.dg$a     // Catch: java.lang.Throwable -> L33
            com.google.obf.db r2 = r6.k     // Catch: java.lang.Throwable -> L33
            r3 = 3
            r1.<init>(r0, r2, r3)     // Catch: java.lang.Throwable -> L33
            throw r1     // Catch: java.lang.Throwable -> L33
        L33:
            r0 = move-exception
            r6.m = r5
            r6.d()
            boolean r1 = r6.n
            if (r1 == 0) goto L48
            r6.n = r4
            com.google.obf.di r1 = r6.j
            if (r1 == 0) goto L48
            com.google.obf.di r1 = r6.j
            r1.b()
        L48:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.obf.dd.a():void");
    }

    protected final long b() {
        return this.p == -1 ? this.p : this.p - this.r;
    }

    private HttpURLConnection b(db dbVar) throws IOException {
        URL url = new URL(dbVar.a.toString());
        byte[] bArr = dbVar.b;
        long j = dbVar.d;
        long j2 = dbVar.e;
        boolean z = (dbVar.g & 1) != 0;
        if (!this.d) {
            return a(url, bArr, j, j2, z, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                HttpURLConnection httpURLConnectionA = a(url, bArr, j, j2, z, false);
                int responseCode = httpURLConnectionA.getResponseCode();
                if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && (bArr != null || (responseCode != 307 && responseCode != 308))) {
                    return httpURLConnectionA;
                }
                bArr = null;
                String headerField = httpURLConnectionA.getHeaderField("Location");
                httpURLConnectionA.disconnect();
                url = a(url, headerField);
                i = i2;
            } else {
                throw new NoRouteToHostException(new StringBuilder(31).append("Too many redirects: ").append(i2).toString());
            }
        }
    }

    private HttpURLConnection a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.e);
        httpURLConnection.setReadTimeout(this.f);
        synchronized (this.i) {
            for (Map.Entry<String, String> entry : this.i.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (j != 0 || j2 != -1) {
            String string = new StringBuilder(27).append("bytes=").append(j).append("-").toString();
            if (j2 != -1) {
                String strValueOf = String.valueOf(string);
                string = new StringBuilder(String.valueOf(strValueOf).length() + 20).append(strValueOf).append((j + j2) - 1).toString();
            }
            httpURLConnection.setRequestProperty("Range", string);
        }
        httpURLConnection.setRequestProperty(Values.USER_AGENT, this.g);
        if (!z) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod(Values.POST);
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    private static URL a(URL url, String str) throws IOException {
        if (str == null) {
            throw new ProtocolException("Null location redirect");
        }
        URL url2 = new URL(url, str);
        String protocol = url2.getProtocol();
        if (!"https".equals(protocol) && !Constants.HTTP.equals(protocol)) {
            String strValueOf = String.valueOf(protocol);
            throw new ProtocolException(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "));
        }
        return url2;
    }

    private static long a(HttpURLConnection httpURLConnection) {
        long j = -1;
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (!TextUtils.isEmpty(headerField)) {
            try {
                j = Long.parseLong(headerField);
            } catch (NumberFormatException e) {
                Log.e("DefaultHttpDataSource", new StringBuilder(String.valueOf(headerField).length() + 28).append("Unexpected Content-Length [").append(headerField).append(com.ironsource.sdk.constants.Constants.RequestParameters.RIGHT_BRACKETS).toString());
            }
        }
        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField2)) {
            Matcher matcher = b.matcher(headerField2);
            if (matcher.find()) {
                try {
                    long j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                    if (j < 0) {
                        return j2;
                    }
                    if (j != j2) {
                        Log.w("DefaultHttpDataSource", new StringBuilder(String.valueOf(headerField).length() + 26 + String.valueOf(headerField2).length()).append("Inconsistent headers [").append(headerField).append("] [").append(headerField2).append(com.ironsource.sdk.constants.Constants.RequestParameters.RIGHT_BRACKETS).toString());
                        return Math.max(j, j2);
                    }
                    return j;
                } catch (NumberFormatException e2) {
                    Log.e("DefaultHttpDataSource", new StringBuilder(String.valueOf(headerField2).length() + 27).append("Unexpected Content-Range [").append(headerField2).append(com.ironsource.sdk.constants.Constants.RequestParameters.RIGHT_BRACKETS).toString());
                    return j;
                }
            }
            return j;
        }
        return j;
    }

    private void c() throws IOException {
        if (this.q != this.o) {
            byte[] andSet = c.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (this.q != this.o) {
                int i = this.m.read(andSet, 0, (int) Math.min(this.o - this.q, andSet.length));
                if (Thread.interrupted()) {
                    throw new InterruptedIOException();
                }
                if (i == -1) {
                    throw new EOFException();
                }
                this.q += (long) i;
                if (this.j != null) {
                    this.j.a(i);
                }
            }
            c.set(andSet);
        }
    }

    private int b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.m.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.p == -1 || this.p == this.r) {
                return -1;
            }
            throw new EOFException();
        }
        this.r += (long) i3;
        if (this.j != null) {
            this.j.a(i3);
        }
        return i3;
    }

    private void d() {
        if (this.l != null) {
            try {
                this.l.disconnect();
            } catch (Exception e) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.l = null;
        }
    }
}
