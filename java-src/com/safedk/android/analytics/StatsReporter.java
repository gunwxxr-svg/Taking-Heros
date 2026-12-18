package com.safedk.android.analytics;

import android.content.Context;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.SafeDK;
import com.safedk.android.a.e;
import com.safedk.android.analytics.brandsafety.i;
import com.safedk.android.analytics.brandsafety.j;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.internal.DeviceData;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class StatsReporter {
    private static boolean A = false;
    public static final String a = "metaData";
    public static final String b = "safedkClientVersion";
    public static final String c = "userId";
    public static final String d = "appUid";
    public static final String e = "testing";
    public static final String f = "samplePercentage";
    public static final String g = "brandSafetyUsersPercent";
    public static final String h = "advId";
    public static final String i = "events";
    public static final String j = "brandSafety";
    public static final String k = "report";
    public static final String l = "anrSamplePercentage";
    private static final String p = "StatsReporter";
    private static String s;
    private static DeviceData t;
    private static String u;
    private static String v;
    private static double w;
    private static double x;
    private static StatsReporter y;
    private double q = 100.0d;
    private static ArrayList<b> r = new ArrayList<>();
    public static boolean m = true;
    public static boolean n = true;
    public static boolean o = true;
    private static final ExecutorService z = Executors.newSingleThreadExecutor();
    private static Random B = new Random();
    private static String C = null;

    private static String getAdvIdInstrumented(Context context) {
        return "";
    }

    public static synchronized void a(DeviceData deviceData, String str, String str2, double d2, double d3, String str3, boolean z2, boolean z3) {
        s = str3 + "/api/v1/reports/";
        t = deviceData;
        v = str2;
        w = d2;
        x = d3;
        u = str;
        A = z2;
        o = z3;
        m = a(d2);
        Logger.d(p, "stats reporting enabled: " + m + ". with percentage: " + d2);
        n = a(d3);
        Logger.d(p, "brand safety reporting enabled: " + n + ". with percentage: " + d3);
        y = new StatsReporter();
    }

    public static synchronized StatsReporter a() {
        return y;
    }

    private static boolean a(double d2) {
        return 100.0d * B.nextDouble() < d2 && g.a();
    }

    public void a(final JSONArray jSONArray) {
        try {
            z.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsReporter.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            Logger.d(StatsReporter.p, "Starting report stats events!");
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("events", jSONArray);
                            if (jSONObject2.getJSONArray("events").length() > 0) {
                                try {
                                    JSONObject jSONObjectC = StatsReporter.t.c();
                                    jSONObjectC.put(StatsReporter.b, com.safedk.android.a.a);
                                    jSONObjectC.put("userId", StatsReporter.u);
                                    jSONObjectC.put(StatsReporter.d, StatsReporter.v);
                                    jSONObjectC.put(StatsReporter.e, StatsReporter.A);
                                    jSONObjectC.put(StatsReporter.f, StatsReporter.w);
                                    jSONObjectC.put(StatsReporter.g, StatsReporter.x);
                                    if (!SafeDK.getInstance().t()) {
                                        jSONObjectC.put(StatsReporter.l, StatsReporter.this.q);
                                    }
                                    String strM = StatsReporter.m();
                                    if (strM != null && !strM.equals("")) {
                                        jSONObjectC.put(StatsReporter.h, strM);
                                    }
                                    jSONObject2.put(StatsReporter.a, jSONObjectC);
                                } catch (JSONException e2) {
                                    Logger.e(StatsReporter.p, "Caught exception while creating json data", e2);
                                }
                                jSONObject2.put(StatsReporter.j, StatsReporter.l());
                                jSONObject.put(StatsReporter.k, jSONObject2);
                                StatsReporter.b(jSONObject);
                            }
                        } catch (Throwable th) {
                            Logger.e(StatsReporter.p, "Caught exception while creating json data", th);
                            new com.safedk.android.analytics.a.c().b(th);
                            StatsReporter.b(th.getMessage());
                        }
                    } catch (JSONException e3) {
                        Logger.e(StatsReporter.p, "Caught exception while creating json data", e3);
                        StatsReporter.b(e3.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            Logger.e(p, "failed during reportEvents. events: " + jSONArray, th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public JSONArray a(Set<StatsEvent> set) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (StatsEvent statsEvent : set) {
                boolean z2 = m;
                if (!z2) {
                    if (statsEvent.a().equals(StatsCollector.EventType.ANR) && o) {
                        z2 = true;
                    } else if (statsEvent.a().equals(StatsCollector.EventType.BrandSafety) && n) {
                        z2 = true;
                    }
                }
                if (z2) {
                    JSONObject jSONObjectC = statsEvent.c();
                    Logger.d(p, "reporting:" + jSONObjectC);
                    jSONArray.put(jSONObjectC);
                }
            }
        } catch (Exception e2) {
            Logger.e(p, "exception in filtersReportsAndJSON()", e2);
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONArray l() {
        JSONArray jSONArrayB = j.a().b();
        String strB = i.a().b();
        if (strB != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "url");
                jSONObject.put("value", strB);
                jSONArrayB.put(jSONObject);
            } catch (JSONException e2) {
                Logger.e(p, "Failed to generate info for url", e2);
            }
        }
        Logger.d(p, "Ads to report to server: " + jSONArrayB);
        return jSONArrayB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.safedk.android.a.e] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.safedk.android.a.e] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.safedk.android.a.e] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.safedk.android.a.e] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.safedk.android.a.e] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    public static void b(JSONObject jSONObject) throws Throwable {
        ?? eVar;
        ?? r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        try {
            try {
                Logger.d(p, "Reporting to " + s);
                URL url = new URL(s);
                byte[] bArrC = c(jSONObject.toString());
                eVar = new e((HttpURLConnection) url.openConnection());
                try {
                    eVar.b(true);
                    eVar.a(Values.POST);
                    eVar.a(false);
                    eVar.a("Content-Length", "" + bArrC.length);
                    eVar.a("Content-Type", "application/json");
                    eVar.b("charset", "UTF-8");
                    eVar.a("X-Requested-With", "XMLHttpRequest");
                    eVar.a("Content-Encoding", RESTClient.GZIP);
                    eVar.a(60000);
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(eVar.a());
                    try {
                        bufferedOutputStream.write(bArrC);
                        bufferedOutputStream.flush();
                        int iB = eVar.b();
                        if (iB == 200) {
                            a(eVar.e());
                        }
                        r2 = p;
                        Logger.d(p, "Response code = " + iB);
                        if (eVar != 0) {
                            eVar.d();
                        }
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e2) {
                                eVar = p;
                                r2 = "Failed to close the stream";
                                Logger.e(p, "Failed to close the stream", e2);
                            }
                        }
                    } catch (MalformedURLException e3) {
                        e = e3;
                        r2 = bufferedOutputStream;
                        Logger.e(p, "Failed to report to server", e);
                        b(e.getMessage());
                        if (eVar != 0) {
                            eVar.d();
                        }
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e4) {
                                eVar = p;
                                r2 = "Failed to close the stream";
                                Logger.e(p, "Failed to close the stream", e4);
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                        r2 = bufferedOutputStream;
                        Logger.e(p, "Failed to report to server", e);
                        b(e.getMessage());
                        if (eVar != 0) {
                            eVar.d();
                        }
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e6) {
                                eVar = p;
                                r2 = "Failed to close the stream";
                                Logger.e(p, "Failed to close the stream", e6);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = bufferedOutputStream;
                        Logger.e(p, "Caught exception", th);
                        new com.safedk.android.analytics.a.c().b(th);
                        b(th.getMessage());
                        if (eVar != 0) {
                            eVar.d();
                        }
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e7) {
                                eVar = p;
                                r2 = "Failed to close the stream";
                                Logger.e(p, "Failed to close the stream", e7);
                            }
                        }
                    }
                } catch (MalformedURLException e8) {
                    e = e8;
                } catch (IOException e9) {
                    e = e9;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (MalformedURLException e10) {
            e = e10;
            eVar = 0;
        } catch (IOException e11) {
            e = e11;
            eVar = 0;
        } catch (Throwable th4) {
            th = th4;
            eVar = 0;
        }
    }

    public static void a(b bVar) {
        try {
            if (!r.contains(bVar)) {
                Logger.d(p, "Adding " + bVar.getClass() + " to listen to stats response");
                r.add(bVar);
            }
        } catch (Throwable th) {
            Logger.e(p, "failed during registerListener. listener: " + bVar, th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private static void a(InputStream inputStream) {
        try {
            String strA = g.a(inputStream);
            Iterator<b> it = r.iterator();
            while (it.hasNext()) {
                it.next().a(strA);
            }
        } catch (IOException e2) {
            Logger.e(p, "Failed to read response", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        Iterator<b> it = r.iterator();
        while (it.hasNext()) {
            it.next().b(str);
        }
    }

    private static byte[] c(String str) {
        byte[] bytes;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes("UTF-8"));
            gZIPOutputStream.close();
            bytes = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (IOException e2) {
            Logger.e(p, "Failed to zip message", e2);
            bytes = str.getBytes();
        }
        try {
            Logger.d(p, "Message length: original = " + str.toString().length() + " bytes; zipped = " + bytes.length + " bytes");
        } catch (Throwable th) {
        }
        return bytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m() {
        if (C == null) {
            C = getAdvIdInstrumented(SafeDK.getInstance().g());
            Logger.d(p, "Advertising ID: " + C);
        }
        return C;
    }

    public static boolean b() {
        return m;
    }

    public static boolean c() {
        return n;
    }
}
