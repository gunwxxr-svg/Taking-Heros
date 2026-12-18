package com.safedk.android.analytics.a;

import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DeviceData;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {
    private static final String a = "SafeDKDevices";
    private static final String b = "/api/v1/reports/devices";
    private static final String c = "app";
    private static final String d = "version";
    private static final String e = "versionName";
    private static final String f = "day";
    private static final String g = "report_day";
    private static final String h = "report_month";
    private static final String i = "report_ever";
    private static final String j = "user_id";
    private static final String k = "debug";
    private static final String l = "deactivatedToggles";
    private static final String m = "audience";
    private static final String n = "testing";
    private static final String o = "from_store";
    private static final String p = "foreground_dates";
    private static final String q = "sdk_versions";
    private final boolean A;
    private final String r;
    private final String s;
    private final int t;
    private final String u;
    private final boolean v;
    private final String w;
    private final com.safedk.android.utils.d x;
    private final boolean y;
    private final boolean z;

    public e(String str, String str2, int i2, String str3, boolean z, String str4, com.safedk.android.utils.d dVar, boolean z2, boolean z3, boolean z4) {
        this.r = str;
        this.s = str2;
        this.t = i2;
        this.u = str3;
        this.v = z;
        this.z = z3;
        this.w = str4;
        this.x = dVar;
        this.y = z2;
        this.A = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            StartTimeStats.getInstance().a(SafeDK.a);
            long jF = this.x.f();
            long jCurrentTimeMillis = System.currentTimeMillis() + a(this.w);
            int iG = this.x.g();
            SafeDK.getInstance();
            boolean z = (SafeDK.j() || a(jCurrentTimeMillis, jF)) ? false : true;
            boolean z2 = !b(jCurrentTimeMillis, jF);
            boolean z3 = jF == 0 || this.t > iG;
            long jH = this.x.h();
            long jI = this.x.i();
            Map<String, String> mapB = this.x.b();
            if (z || z2 || z3) {
                if (z) {
                    Logger.d(a, "Device active for the 1st time today. Reporting.");
                }
                if (z2) {
                    Logger.d(a, "Device active for the 1st time this month. Reporting.");
                }
                if (z3) {
                    Logger.d(a, "First time ever device is active for this version. Reporting.");
                }
                long j2 = 0;
                if (this.A) {
                    if (new Date(jH).getDate() == new Date(jCurrentTimeMillis).getDate()) {
                        Logger.d(a, "lastTimeToReport and today isForeground to report are the same. Drop last time to report");
                        jH = 0;
                        j2 = jCurrentTimeMillis;
                    } else {
                        j2 = jCurrentTimeMillis;
                    }
                }
                this.x.a(jCurrentTimeMillis, this.t, 0L, j2);
                if (a(z, z2, z3, jH, this.A, mapB)) {
                    Logger.d(a, "Successfully reported");
                    if (mapB.size() > 0) {
                        this.x.a();
                        return;
                    }
                    return;
                }
                Logger.d(a, "Failed to reportDevice activity to server. Try again next time. Rolling back SharedPreferences");
                this.x.a(jF, iG, jH, jI);
            }
        } catch (Throwable th) {
            new c().b(th);
        }
    }

    public static boolean a(long j2, long j3) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(new Date(j2));
        calendar2.setTime(new Date(j3));
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static long a(String str) {
        long jHashCode = ((((long) str.hashCode()) % 86400) + 86400) % 86400;
        Logger.d(a, "Randomized time interval in seconds: " + jHashCode);
        return jHashCode * (-1);
    }

    private boolean b(long j2, long j3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j2));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(j3));
        return calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1);
    }

    private boolean a(boolean z, boolean z2, boolean z3, long j2, boolean z4, Map<String, String> map) {
        return b(b(z, z2, z3, j2, z4, map).toString());
    }

    private boolean b(String str) {
        try {
            URL url = new URL(this.r + b + "/" + this.s);
            Logger.d(a, "data to report: " + str.toString());
            com.safedk.android.a.e eVar = new com.safedk.android.a.e((HttpURLConnection) url.openConnection());
            eVar.a(false);
            eVar.a(Values.POST);
            eVar.a("Content-Type", "application/json;charset=utf-8");
            eVar.a("Content-Length", "" + str.length());
            eVar.b(true);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(eVar.a());
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            if (eVar.b() == 200) {
                return true;
            }
        } catch (MalformedURLException e2) {
            Logger.e(a, "Failed to reportDevice device", e2);
        } catch (ProtocolException e3) {
            Logger.e(a, "Failed to reportDevice device", e3);
        } catch (IOException e4) {
            Logger.e(a, "Failed to reportDevice device", e4);
        } catch (Throwable th) {
            Logger.e(a, "Failed to reportDevice device", th);
            new c().b(th);
        }
        return false;
    }

    private JSONObject b(boolean z, boolean z2, boolean z3, long j2, boolean z4, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            DeviceData deviceDataN = SafeDK.getInstance().n();
            JSONObject jSONObject2 = new JSONObject();
            if (this.v) {
                jSONObject2.put("debug", this.v);
            }
            jSONObject2.put("version", this.t);
            jSONObject2.put(e, this.u);
            String strA = a(System.currentTimeMillis());
            jSONObject2.put("day", strA);
            jSONObject2.put(j, this.w);
            jSONObject2.put("testing", this.y);
            jSONObject2.put(m, deviceDataN.a());
            jSONObject2.put(o, this.z);
            jSONObject2.put(q, com.safedk.android.utils.g.a(map));
            jSONObject2.put(l, SafeDK.getInstance().c());
            jSONObject2.put(g, z);
            if (z2) {
                jSONObject2.put(h, z2);
            }
            if (z3) {
                jSONObject2.put(i, z3);
            }
            if (z4 || j2 != 0) {
                ArrayList arrayList = new ArrayList();
                if (z4) {
                    arrayList.add(strA);
                }
                if (j2 != 0) {
                    arrayList.add(a(j2));
                }
                jSONObject2.put(p, new JSONArray((Collection) arrayList));
            }
            jSONObject.put("app", jSONObject2);
        } catch (JSONException e2) {
            Logger.e(a, "Failed to build data for device reportDevice", e2);
        }
        return jSONObject;
    }

    private String a(long j2) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(new Date(j2));
    }
}
