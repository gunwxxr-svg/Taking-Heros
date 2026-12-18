package com.adcolony.sdk;

import android.app.Activity;
import com.applovin.sdk.AppLovinEventTypes;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.internal.partials.AdColonyNetworkBridge;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import mf.javax.xml.transform.OutputKeys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class p implements Runnable {
    boolean c;
    int d;
    int e;
    private HttpURLConnection f;
    private InputStream g;
    private af h;
    private a i;
    private String k;
    private Map<String, List<String>> n;
    private final int j = 4096;
    private int l = 0;
    private boolean m = false;
    private String o = "";
    String a = "";
    String b = "";

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        void a(p pVar, af afVar, Map<String, List<String>> map);
    }

    p(af afVar, a aVar) {
        this.h = afVar;
        this.i = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = false;
        this.c = false;
        try {
            if (b()) {
                this.c = c();
                if (this.h.d().equals("WebServices.post") && this.e != 200) {
                    this.c = false;
                }
            }
            z = true;
        } catch (MalformedURLException e) {
            new aa.a().a("MalformedURLException: ").a(e.toString()).a(aa.h);
            this.c = true;
            z = true;
        } catch (IOException e2) {
            new aa.a().a("Download of ").a(this.a).a(" failed: ").a(e2.toString()).a(aa.f);
            this.e = this.e == 0 ? 504 : this.e;
            z = true;
        } catch (IllegalStateException e3) {
            new aa.a().a("okhttp error: ").a(e3.toString()).a(aa.g);
            e3.printStackTrace();
        } catch (Exception e4) {
            new aa.a().a("Exception: ").a(e4.toString()).a(aa.g);
            e4.printStackTrace();
            z = true;
        } catch (OutOfMemoryError e5) {
            new aa.a().a("Out of memory error - disabling AdColony. (").a(this.d).a("/").a(this.l).a("): " + this.a).a(aa.g);
            com.adcolony.sdk.a.a().a(true);
            z = true;
        }
        if (this.c) {
            new aa.a().a("Downloaded ").a(this.a).a(aa.d);
        }
        if (z) {
            this.i.a(this, this.h, this.n);
        }
    }

    private boolean b() throws IOException {
        JSONObject jSONObjectC = this.h.c();
        String strB = y.b(jSONObjectC, "content_type");
        String strB2 = y.b(jSONObjectC, AppLovinEventTypes.USER_VIEWED_CONTENT);
        boolean zD = y.d(jSONObjectC, "no_redirect");
        this.a = y.b(jSONObjectC, "url");
        this.o = y.b(jSONObjectC, "filepath");
        this.k = y.b(jSONObjectC, OutputKeys.ENCODING);
        this.l = y.a(jSONObjectC, "max_size", 0);
        this.m = this.l != 0;
        this.d = 0;
        this.g = null;
        this.f = null;
        this.n = null;
        if (this.a.startsWith("file://")) {
            if (!this.a.startsWith("file:///android_asset/")) {
                this.g = AdColonyFilesBridge.fileInputStreamCtor(this.a.substring("file://".length()));
            } else {
                Activity activityC = com.adcolony.sdk.a.c();
                if (activityC != null) {
                    this.g = activityC.getAssets().open(this.a.substring("file:///android_asset/".length()));
                }
            }
        } else {
            this.f = (HttpURLConnection) AdColonyNetworkBridge.urlOpenConnection(new URL(this.a));
            this.f.setInstanceFollowRedirects(!zD);
            this.f.setRequestProperty("Accept-Charset", "UTF-8");
            if (!strB.equals("")) {
                this.f.setRequestProperty("Content-Type", strB);
            }
            if (this.h.d().equals("WebServices.post")) {
                this.f.setDoOutput(true);
                this.f.setFixedLengthStreamingMode(strB2.getBytes("UTF-8").length);
                new PrintStream(AdColonyNetworkBridge.urlConnectionGetOutputStream(this.f)).print(strB2);
            }
        }
        return (this.f == null && this.g == null) ? false : true;
    }

    private boolean c() throws Exception {
        OutputStream byteArrayOutputStream = null;
        String strD = this.h.d();
        if (this.g != null) {
            if (this.o.length() == 0) {
                byteArrayOutputStream = new ByteArrayOutputStream(4096);
            } else {
                byteArrayOutputStream = AdColonyFilesBridge.fileOutputStreamCtor(new File(this.o).getAbsolutePath());
            }
        } else if (strD.equals("WebServices.download")) {
            this.g = AdColonyNetworkBridge.urlConnectionGetInputStream(this.f);
            byteArrayOutputStream = AdColonyFilesBridge.fileOutputStreamCtor(this.o);
        } else if (strD.equals("WebServices.get")) {
            this.g = AdColonyNetworkBridge.urlConnectionGetInputStream(this.f);
            byteArrayOutputStream = new ByteArrayOutputStream(4096);
        } else if (strD.equals("WebServices.post")) {
            AdColonyNetworkBridge.urlConnectionConnect(this.f);
            this.g = AdColonyNetworkBridge.httpUrlConnectionGetResponseCode(this.f) == 200 ? AdColonyNetworkBridge.urlConnectionGetInputStream(this.f) : this.f.getErrorStream();
            byteArrayOutputStream = new ByteArrayOutputStream(4096);
        }
        if (this.f != null) {
            this.e = AdColonyNetworkBridge.httpUrlConnectionGetResponseCode(this.f);
            this.n = this.f.getHeaderFields();
        }
        return a(this.g, byteArrayOutputStream);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    private boolean a(InputStream inputStream, OutputStream outputStream) throws Exception {
        String str;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = bufferedInputStream2.read(bArr, 0, 4096);
                        if (i != -1) {
                            this.d += i;
                            if (this.m && this.d > this.l) {
                                throw new Exception("Data exceeds expected maximum (" + this.d + "/" + this.l + "): " + this.f.getURL().toString());
                            }
                            outputStream.write(bArr, 0, i);
                        } else {
                            if (this.k == null || this.k.isEmpty()) {
                                str = "UTF-8";
                            } else {
                                str = this.k;
                            }
                            if (outputStream instanceof ByteArrayOutputStream) {
                                this.b = ((ByteArrayOutputStream) outputStream).toString(str);
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (bufferedInputStream2 != null) {
                                bufferedInputStream2.close();
                            }
                            return true;
                        }
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                th = th;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (0 != 0) {
                    bufferedInputStream.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            throw e2;
        } catch (Throwable th2) {
            th = th2;
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (0 != 0) {
                bufferedInputStream.close();
            }
            throw th;
        }
    }

    af a() {
        return this.h;
    }
}
