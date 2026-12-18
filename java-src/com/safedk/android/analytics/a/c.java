package com.safedk.android.analytics.a;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.NetworkStateManager;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.events.CaughtCrashEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends b implements Thread.UncaughtExceptionHandler {
    private static final String g = "CrashReporter";
    private static final String h = "/api/v1/reports/crash";
    private static final int i = 2000;
    private static final String j = "DEACTIVATED_TOGGLES";
    private static final String k = "CAUGHT_EXCEPTION";
    private static final String l = "SDK";
    private static final String m = "DEACTIVATED_TOGGLES_KEYS";
    private static Set<Integer> q = Collections.newSetFromMap(new ConcurrentHashMap());
    private static final Pattern r = Pattern.compile("^Unable to .* activity ComponentInfo.*/(.*)\\}");
    protected final String f;
    private int n;
    private Boolean o;
    private final Thread.UncaughtExceptionHandler p;

    public c() {
        this.o = null;
        this.p = null;
        this.f = "";
    }

    public c(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, String str, int i2) {
        super(context);
        this.o = null;
        this.p = uncaughtExceptionHandler;
        this.f = str;
        this.n = i2;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable e) {
        JSONObject jSONObject;
        try {
            try {
                Logger.d(g, "uncaughtException()");
                Logger.d(g, "isForeground: " + (com.safedk.android.internal.b.getInstance().isInBackground() ? false : true));
                g gVarA = a(e);
                String strB = gVarA.b();
                Logger.d(g, "cause = " + strB);
                f fVarA = a(gVarA, strB, e, thread.getId());
                JSONObject jSONObjectB = null;
                try {
                    if (!strB.equals("application")) {
                        jSONObjectB = b(strB);
                    }
                    jSONObject = jSONObjectB;
                } catch (Exception e2) {
                    jSONObject = null;
                }
                a(e, gVarA, jSONObject, (Boolean) false, fVarA);
            } catch (Throwable th) {
                try {
                    Logger.e(g, "Handle uncaught exception failed", th);
                } catch (Throwable th2) {
                }
                try {
                    StatsCollector.b().y();
                } catch (Throwable th3) {
                }
                if (this.p != null) {
                    this.p.uncaughtException(thread, e);
                }
            }
        } finally {
            try {
                StatsCollector.b().y();
            } catch (Throwable th4) {
            }
            if (this.p != null) {
                this.p.uncaughtException(thread, e);
            }
        }
    }

    private f a(g gVar, String str, Throwable th, long j2) {
        f fVarA = null;
        try {
            InterstitialFinder interstitialFinderP = SafeDK.getInstance().p();
            if (interstitialFinderP != null) {
                Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                String name = foregroundActivity != null ? foregroundActivity.getClass().getName() : "Foreground activity is null";
                boolean z = Looper.getMainLooper().getThread().getId() == j2;
                boolean zIsInBackground = com.safedk.android.internal.b.getInstance().isInBackground();
                NetworkStateManager.NetworkTechnologyType networkTechnologyTypeA = NetworkStateManager.a();
                if (!zIsInBackground) {
                    f fVarA2 = a(interstitialFinderP, z, name, str);
                    if (fVarA2 == null) {
                        try {
                            fVarA = a(gVar, str, th, interstitialFinderP, z);
                        } catch (Throwable th2) {
                            th = th2;
                            fVarA = fVarA2;
                            try {
                                Logger.e(g, "Exception during detection if interstitial activity caused the exception", th);
                            } catch (Throwable th3) {
                            }
                        }
                    } else {
                        fVarA = fVarA2;
                    }
                } else {
                    fVarA = a(interstitialFinderP, z, str);
                }
                if (fVarA != null) {
                    fVarA.a(networkTechnologyTypeA);
                    fVarA.a(name);
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return fVarA;
    }

    private f a(InterstitialFinder interstitialFinder, boolean z, String str) {
        long jE = interstitialFinder.e();
        long jElapsedRealtime = jE == 0 ? 0L : SystemClock.elapsedRealtime() - jE;
        if (jElapsedRealtime > 0 && jElapsedRealtime < this.n) {
            return a(true, str, interstitialFinder.d(), z, jElapsedRealtime, interstitialFinder.a(), true, false);
        }
        return null;
    }

    @NonNull
    private f a(boolean z, String str, InterstitialFinder.b bVar, boolean z2, long j2, String str2, boolean z3, boolean z4) {
        boolean zF = false;
        int iQ = 0;
        String strG = null;
        String strB = null;
        String strI = null;
        if (!str.equals(bVar.e())) {
            return null;
        }
        if (bVar != null) {
            strB = bVar.b();
            zF = bVar.f();
            iQ = bVar.q();
            strG = bVar.g();
            com.safedk.android.analytics.brandsafety.creatives.b.c cVarJ = bVar.j();
            if (cVarJ != null) {
                strI = cVarJ.i();
            }
        }
        return new f(j2, strB, str2, z, zF, strG, strI, z2, iQ, z3, z4);
    }

    private f a(g gVar, String str, Throwable th, InterstitialFinder interstitialFinder, boolean z) {
        String strA = a(gVar, th.getStackTrace());
        boolean z2 = !strA.isEmpty();
        if (!z2) {
            strA = c(th);
            z2 = !strA.isEmpty();
        }
        if (z2) {
            long jE = interstitialFinder.e();
            long jElapsedRealtime = jE == 0 ? 0L : SystemClock.elapsedRealtime() - jE;
            if (jElapsedRealtime < this.n) {
                return a(false, str, interstitialFinder.d(), z, jElapsedRealtime, strA, true, true);
            }
        }
        return null;
    }

    private static String c(Throwable th) {
        String strA = a(th.getMessage());
        return (strA.isEmpty() || !BrandSafetyUtils.f(strA)) ? "" : strA;
    }

    public static String a(String str) {
        try {
            Matcher matcher = r.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (Throwable th) {
            Logger.e(g, "Exception during foreground stacktrace message matching", th);
        }
        return "";
    }

    public static String a(g gVar, StackTraceElement[] stackTraceElementArr) {
        String strB = b(gVar, stackTraceElementArr);
        return a(gVar, strB) ? strB : "";
    }

    public static boolean a(g gVar, String str) {
        String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str);
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(sdkPackageByClass) || !sdkPackageByClass.equals(gVar.b())) ? false : true;
    }

    private f a(InterstitialFinder interstitialFinder, boolean z, String str, String str2) {
        String strA;
        boolean zEquals;
        InterstitialFinder.b bVarC = interstitialFinder.c();
        if (!interstitialFinder.f() || !(zEquals = str.equals((strA = interstitialFinder.a())))) {
            return null;
        }
        return a(false, str2, bVarC, z, SystemClock.elapsedRealtime() - interstitialFinder.b(), strA, zEquals, false);
    }

    public static String b(g gVar, StackTraceElement[] stackTraceElementArr) {
        for (int iC = gVar.c(); iC < stackTraceElementArr.length; iC++) {
            String strG = BrandSafetyUtils.g(stackTraceElementArr[iC].getClassName());
            if (!TextUtils.isEmpty(strG)) {
                return strG;
            }
        }
        return "";
    }

    public void b(Throwable th) {
        try {
            if (this.e == null) {
                Logger.d(g, "Cannot document caught exception due to null context");
            } else {
                Logger.d(g, "Caught SafeDK exception: " + th.toString());
                int iHashCode = th.toString().hashCode();
                if (q.contains(Integer.valueOf(iHashCode))) {
                    Logger.e(g, "Excpetion already reported, skipping..", th);
                } else {
                    StatsCollector.b().a(new CaughtCrashEvent(SafeDK.a, a(th, a(th), b(SafeDK.a), true)));
                    q.add(Integer.valueOf(iHashCode));
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(g, "Failed to report caught crash", e);
        } catch (JSONException e2) {
            Logger.e(g, "Failed to report caught crash", e2);
        } catch (Throwable th2) {
            try {
                Logger.e(g, "Failed to report caught crash", th2);
            } catch (Throwable th3) {
            }
        }
    }

    protected JSONObject a(Throwable th, g gVar, JSONObject jSONObject, boolean z) throws JSONException, PackageManager.NameNotFoundException {
        JSONObject jSONObjectA = super.a(th, gVar);
        jSONObjectA.put(j, jSONObject);
        jSONObjectA.put(k, z);
        return jSONObjectA;
    }

    protected JSONObject b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str) || str.equals(SafeDK.a)) {
            ConcurrentHashMap<String, com.safedk.android.internal.f> concurrentHashMapB = SafeDK.getInstance().b();
            if (concurrentHashMapB != null) {
                for (String str2 : concurrentHashMapB.keySet()) {
                    JSONArray jSONArrayA = concurrentHashMapB.get(str2).a(false);
                    if (jSONArrayA.length() > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(l, str2);
                        jSONObject2.put(m, jSONArrayA);
                        jSONObject.put(SdksMapping.getSdkUUIDByPackage(str2), jSONObject2);
                    }
                }
            }
        } else if (SdksMapping.hasDependentPackages(str)) {
            for (String str3 : SdksMapping.getSdkDependentPackages(str)) {
                String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(str3);
                JSONArray jSONArrayA2 = SafeDK.getInstance().a(str3).a(false);
                if (jSONArrayA2.length() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(l, str3);
                    jSONObject3.put(m, jSONArrayA2);
                    jSONObject.put(sdkUUIDByPackage, jSONObject3);
                }
            }
        } else {
            JSONArray jSONArrayA3 = SafeDK.getInstance().a(str).a(false);
            if (jSONArrayA3.length() > 0) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(l, str);
                jSONObject4.put(m, jSONArrayA3);
                jSONObject.put(SdksMapping.getSdkUUIDByPackage(str), jSONObject4);
            }
        }
        return jSONObject;
    }

    private void a(Throwable th, g gVar, JSONObject jSONObject, Boolean bool, f fVar) throws InterruptedException {
        Logger.d(g, "Exception by " + gVar.b());
        Logger.d(g, "Exception message: " + th.getMessage());
        try {
            final JSONObject jSONObjectA = a(th, gVar, jSONObject, bool.booleanValue());
            Logger.d(g, "interstitalActivtyData null: " + (fVar == null));
            if (fVar != null) {
                fVar.a(jSONObjectA);
            }
            new Thread(new Runnable() { // from class: com.safedk.android.analytics.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.a(jSONObjectA);
                }
            }).start();
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (this.o == null && System.currentTimeMillis() - jCurrentTimeMillis < 2000) {
                Thread.sleep(100L);
            }
            if (this.o == null || !this.o.booleanValue()) {
                a("safedk_crash_" + jCurrentTimeMillis, jSONObjectA);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(g, "Failed to report uncaught crash", e);
        } catch (JSONException e2) {
            Logger.e(g, "Failed to report uncaught crash", e2);
        } catch (Throwable th2) {
            Logger.e(g, "Failed to report uncaught crash", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        try {
            URL url = new URL(this.f + h);
            String string = jSONObject.toString();
            Logger.d(g, "Crash report url: " + url);
            com.safedk.android.a.e eVar = new com.safedk.android.a.e(url.openConnection());
            eVar.a(Values.POST);
            eVar.a(false);
            eVar.a("Content-Type", "application/json;charset=utf-8");
            eVar.a("Content-Length", Integer.toString(string.length()));
            eVar.b(true);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(eVar.a());
            outputStreamWriter.write(string);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            int iB = eVar.b();
            this.o = Boolean.valueOf(iB >= 200 && iB <= 300);
        } catch (MalformedURLException e) {
            Logger.e(g, "Failed to report crash", e);
        } catch (ProtocolException e2) {
            Logger.e(g, "Failed to report crash", e2);
        } catch (IOException e3) {
            Logger.e(g, "Failed to report crash", e3);
        } catch (Throwable th) {
            Logger.e(g, "Failed to report crash", th);
        }
    }

    private void a(String str, JSONObject jSONObject) {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.e.openFileOutput(str, 0));
            outputStreamWriter.write(jSONObject.toString());
            outputStreamWriter.close();
        } catch (UnsupportedEncodingException e) {
            Logger.e(g, "Storing crash report failed", e);
        } catch (IOException e2) {
            Logger.e(g, "Storing crash report failed", e2);
        } catch (Exception e3) {
            Logger.e(g, "Storing crash report failed", e3);
        }
    }

    public void a() {
        new Thread(new Runnable() { // from class: com.safedk.android.analytics.a.c.2
            /* JADX WARN: Bottom block not found for handler: Throwable -> 0x007a */
            /* JADX WARN: Code duplicated, block: B:130:0x0050 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:131:0x0050 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:132:0x0050 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:133:0x0050 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:134:0x0050 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:24:0x004d A[Catch: Throwable -> 0x007a, IOException -> 0x0081, TRY_LEAVE, TryCatch #18 {IOException -> 0x0081, blocks: (B:22:0x0048, B:24:0x004d), top: B:117:0x0048, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:31:0x006d A[Catch: IOException -> 0x0071, Throwable -> 0x007a, TRY_LEAVE, TryCatch #5 {IOException -> 0x0071, blocks: (B:29:0x0068, B:31:0x006d), top: B:109:0x0068, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:48:0x009e A[Catch: Throwable -> 0x007a, IOException -> 0x00a2, TRY_LEAVE, TryCatch #19 {IOException -> 0x00a2, blocks: (B:46:0x0099, B:48:0x009e), top: B:119:0x0099, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:60:0x00bf A[Catch: Throwable -> 0x007a, IOException -> 0x00c3, TRY_LEAVE, TryCatch #15 {IOException -> 0x00c3, blocks: (B:58:0x00ba, B:60:0x00bf), top: B:115:0x00ba, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:72:0x00e0 A[Catch: Throwable -> 0x007a, IOException -> 0x00e5, TRY_LEAVE, TryCatch #13 {IOException -> 0x00e5, blocks: (B:70:0x00db, B:72:0x00e0), top: B:113:0x00db, outer: #0 }] */
            /* JADX WARN: Code duplicated, block: B:82:0x00fc A[Catch: Throwable -> 0x007a, IOException -> 0x0100, TRY_LEAVE, TryCatch #21 {IOException -> 0x0100, blocks: (B:80:0x00f7, B:82:0x00fc), top: B:121:0x00f7, outer: #0 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 296
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.a.c.AnonymousClass2.run():void");
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File[] b() {
        File filesDir = this.e.getFilesDir();
        if (filesDir != null) {
            return filesDir.listFiles(new FileFilter() { // from class: com.safedk.android.analytics.a.c.3
                @Override // java.io.FileFilter
                public boolean accept(File pathname) {
                    return pathname.getName().startsWith("safedk_crash_");
                }
            });
        }
        return null;
    }
}
