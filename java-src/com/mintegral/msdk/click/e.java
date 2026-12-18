package com.mintegral.msdk.click;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: JavaHttpSpider.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static final String a = null;
    private com.mintegral.msdk.b.a b;
    private String c;
    private boolean d = true;
    private final int e = 3145728;
    private a f;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e;-><clinit>()V");
            safedk_e_clinit_b640d34bff388bd84044f05ebf3c4187();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_b640d34bff388bd84044f05ebf3c4187() {
        a = e.class.getSimpleName();
    }

    public final void a() {
        this.d = false;
    }

    public e() {
        com.mintegral.msdk.b.b.a();
        this.b = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (this.b == null) {
            com.mintegral.msdk.b.b.a();
            this.b = com.mintegral.msdk.b.b.b();
        }
    }

    /* JADX INFO: compiled from: JavaHttpSpider.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public int e;
        public int f;
        public String g;
        public String h;

        public final String toString() {
            StringBuilder sb = new StringBuilder("http响应头：...\n");
            sb.append("statusCode=").append(this.f).append(", ");
            sb.append("location=").append(this.a).append(", ");
            sb.append("contentType=").append(this.b).append(", ");
            sb.append("contentLength=").append(this.e).append(", ");
            sb.append("contentEncoding=").append(this.c).append(", ");
            sb.append("referer=").append(this.d);
            return sb.toString();
        }

        public final String a() {
            StringBuilder sb = new StringBuilder();
            sb.append("statusCode=").append(this.f).append(", ");
            sb.append("location=").append(this.a).append(", ");
            sb.append("contentType=").append(this.b).append(", ");
            sb.append("contentLength=").append(this.e).append(", ");
            sb.append("contentEncoding=").append(this.c).append(", ");
            sb.append("referer=").append(this.d);
            return sb.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0155  */
    /* JADX WARN: Code duplicated, block: B:82:? A[SYNTHETIC] */
    public final a a(String str, boolean z, boolean z2, CampaignEx campaignEx) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Throwable th2;
        byte[] bytes;
        if (!URLUtil.isNetworkUrl(str)) {
            return null;
        }
        String strReplace = str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "%20");
        URLUtil.isHttpsUrl(strReplace);
        h.b(a, strReplace);
        this.f = new a();
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) MintegralNetworkBridge.urlOpenConnection(new URL(strReplace));
            try {
                try {
                    httpURLConnection2.setRequestMethod(Values.GET);
                    if ((!z && !z2) || campaignEx == null) {
                        httpURLConnection2.setRequestProperty(Values.USER_AGENT, com.mintegral.msdk.base.utils.c.f());
                    }
                    if (z && campaignEx != null && campaignEx.getcUA() == 1) {
                        httpURLConnection2.setRequestProperty(Values.USER_AGENT, com.mintegral.msdk.base.utils.c.f());
                    }
                    if (z2 && campaignEx != null && campaignEx.getImpUA() == 1) {
                        httpURLConnection2.setRequestProperty(Values.USER_AGENT, com.mintegral.msdk.base.utils.c.f());
                    }
                    httpURLConnection2.setRequestProperty("Accept-Encoding", RESTClient.GZIP);
                    if (this.b.ax() && !TextUtils.isEmpty(this.c)) {
                        httpURLConnection2.setRequestProperty("referer", this.c);
                    }
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setReadTimeout(60000);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    MintegralNetworkBridge.urlConnectionConnect(httpURLConnection2);
                    this.f.a = httpURLConnection2.getHeaderField("Location");
                    this.f.d = httpURLConnection2.getHeaderField("Referer");
                    this.f.f = MintegralNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection2);
                    this.f.b = httpURLConnection2.getContentType();
                    this.f.e = httpURLConnection2.getContentLength();
                    this.f.c = httpURLConnection2.getContentEncoding();
                    h.b(a, this.f.toString());
                    boolean zEqualsIgnoreCase = RESTClient.GZIP.equalsIgnoreCase(this.f.c);
                    if (this.f.f == 200 && this.d && this.f.e > 0 && this.f.e < 3145728 && !TextUtils.isEmpty(strReplace) && !strReplace.endsWith(".apk")) {
                        try {
                            String strA = a(MintegralNetworkBridge.urlConnectionGetInputStream(httpURLConnection2), zEqualsIgnoreCase);
                            if (!TextUtils.isEmpty(strA) && (bytes = strA.getBytes()) != null && bytes.length > 0 && bytes.length < 3145728) {
                                this.f.g = strA.trim();
                            }
                        } catch (Throwable th3) {
                        }
                    }
                    this.c = strReplace;
                    if (httpURLConnection2 != null) {
                        MintegralNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection2);
                    }
                    return this.f;
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = httpURLConnection2;
                    try {
                        this.f.h = th.getMessage();
                        h.c("http jump", "connecting");
                        a aVar = this.f;
                        if (httpURLConnection == null) {
                            return aVar;
                        }
                        MintegralNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        return aVar;
                    } catch (Throwable th5) {
                        th2 = th5;
                        if (httpURLConnection != null) {
                            throw th2;
                        }
                        MintegralNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        throw th2;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    throw th2;
                }
                MintegralNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:4:0x0008, B:5:0x000e, B:12:0x0024, B:14:0x0028, B:15:0x0037), top: B:36:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0044 A[EDGE_INSN: B:41:0x0044->B:20:0x0044 BREAK  A[LOOP:0: B:45:0x0018->B:47:?], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e A[Catch: Exception -> 0x0022, all -> 0x005e, TRY_LEAVE, TryCatch #7 {Exception -> 0x0022, all -> 0x005e, blocks: (B:6:0x0018, B:8:0x001e), top: B:45:0x0018 }] */
    private String a(InputStream inputStream, boolean z) throws Throwable {
        Exception e;
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2 = null;
        StringBuilder sb = new StringBuilder();
        try {
            if (z) {
                try {
                    inputStream = new GZIPInputStream(inputStream);
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    while (true) {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                sb.append(line);
                            } else {
                                try {
                                    break;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            bufferedReader2 = bufferedReader;
                            if (this.f == null) {
                                this.f = new a();
                                this.f.h = e.getMessage();
                            }
                            e.printStackTrace();
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader2 = bufferedReader;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (Exception e5) {
                                    e5.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader.close();
                } catch (Exception e6) {
                    e = e6;
                    if (this.f == null) {
                        this.f = new a();
                        this.f.h = e.getMessage();
                    }
                    e.printStackTrace();
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    return sb.toString();
                }
            } else {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
            }
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
