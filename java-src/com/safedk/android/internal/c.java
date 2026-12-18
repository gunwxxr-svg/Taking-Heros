package com.safedk.android.internal;

import android.text.TextUtils;
import android.util.Base64;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.g;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final String A = "fullLogDeviceIds";
    private static final String B = "reportSdkCrashesOnly";
    private static final String C = "configDownloadIntervalMinutes";
    private static final String D = "backgroundConfigDownloadIntervalMinutes";
    private static final String E = "configDisableReportDailyDevices";
    private static final String F = "brandSafetyDisabled";
    private static final String G = "interstitialActivities";
    private static final String H = "nonInterstitialActivities";
    private static final String I = "maximumStatsSetSize";
    private static final String J = "aggregationThreshold";
    private static final String K = "anrMatchEntireStacktrace";
    private static final String L = "dontResolveNonStoreURLs";
    private static final String M = "awsUploadTimeout";
    private static final String N = "adsCrashTimeLimit";
    private static final String O = "interstitialValidFilesize";
    private static final String P = "interstitialSamplingFilesize";
    private static final String Q = "interstitialDimensionMaxSize";
    private static final String R = "bannerDimensionMaxSize";
    private static final String S = "maxImagesToStore";
    private static final String T = "maxImagesToUpload";
    private static final String U = "minAutoRedirectThreshold";
    private static final String V = "bannerFinderTickInterval";
    private static final String W = "sendJsonWhenNoCreativeId";
    private static final String X = "sendANRsAsLiveData";
    private static final String Y = "creativeInfoReportingRules";
    private static final String Z = "creativeInfoNewSdkRules";
    public static final int a = 300;
    private static final String aa = "sdk_name";
    private static final String ab = "permissions";
    private static final double ac = 100.0d;
    private static final double ad = 100.0d;
    private static final int ae = 0;
    private static final int af = 0;
    private static final int ag = 5000;
    private static final long ah = 1440;
    public static final int b = 60;
    public static final Double c = Double.valueOf(100.0d);
    public static final int d = 5000;
    public static final int e = 500;
    public static final int f = 10000;
    private static final String g = "SafeDKConfiguration";
    private static final String h = "23824237013560750209815615556270641858174777286620626678999847346668222288563635375610254151974653827794423294322665205386751525303109807197734387749394765591346846122126741432295313747220032215804401861379899333377054524590926633064036715334361105832628089736389152202096909938632030865966462372902460005540627353274207589642522371757749437309626387258390072417635816524939995883378439015855123095740558496044123598886210601988080497113614081534796063004577787287164803835153685143571925743015920066922977072814348890957367069295536866592681985411419567740735439147722070299279675733056883470752866246862486768977511";
    private static final String i = "65537";
    private static final String j = "config";
    private static final String k = "activePercent";
    private static final String l = "disabledConfigDownloadIntervalMinutes";
    private static final String m = "showDebugMsgs";
    private static final String n = "isAlive";
    private static final String o = "isActive";
    private static final String p = "toggles";
    private static final String q = "name";
    private static final String r = "testingDevices";
    private static final String s = "criteria";
    private static final String t = "settings";
    private static final String u = "sampleUsersPercent";
    private static final String v = "brandSafetyUsersPercent";
    private static final String w = "bannerFinderScanInterval";
    private static final String x = "sampleRequetsPercent";
    private static final String y = "defaultStatsReportInterval";
    private static final String z = "statsReportInterval";
    private String aS;
    private JSONObject aV;
    private JSONObject aW;
    private ConcurrentHashMap<String, f> ai = new ConcurrentHashMap<>();
    private boolean aj = false;
    private boolean ak = true;
    private boolean al = true;
    private Double am = c;
    private boolean an = false;
    private Double ao = Double.valueOf(100.0d);
    private Double ap = Double.valueOf(100.0d);
    private int aq = 5000;
    private Double ar = Double.valueOf(100.0d);
    private int as = 60;
    private int at = a;
    private int au = 0;
    private int av = 0;
    private long aw = ah;
    private boolean ax = false;
    private Set<String> ay = Collections.newSetFromMap(new ConcurrentHashMap());
    private boolean az = false;
    private boolean aA = true;
    private boolean aB = false;
    private int aC = 5000;
    private int aD = 500;
    private boolean aE = false;
    private boolean aF = false;
    private int aG = 10000;
    private int aH = 5000;
    private int aI = 5;
    private int aJ = 25;
    private int aK = InterstitialFinder.c;
    private int aL = 480;
    private int aM = 3;
    private int aN = 2;
    private int aO = 3000;
    private boolean aP = false;
    private boolean aQ = true;
    private int aR = 1000;
    private AtomicBoolean aT = new AtomicBoolean(false);
    private boolean aU = false;
    private HashSet<String> aX = new HashSet<>();
    private List<a> aY = new ArrayList();

    public ConcurrentHashMap<String, f> a() {
        return this.ai;
    }

    public void a(String str, f fVar) {
        this.ai.put(str, fVar);
    }

    public boolean b() {
        return this.aj;
    }

    public void a(boolean z2) {
        this.ak = z2;
    }

    public void b(boolean z2) {
        this.al = z2;
    }

    public boolean c() {
        return this.ak;
    }

    public boolean d() {
        return this.al;
    }

    public void c(boolean z2) {
        this.an = z2;
    }

    public boolean e() {
        return this.an;
    }

    public double f() {
        return this.ar.doubleValue();
    }

    public int g() {
        return this.aq;
    }

    public int h() {
        return this.at;
    }

    public int i() {
        return this.as;
    }

    public double j() {
        return this.ao.doubleValue();
    }

    public double k() {
        return this.ap.doubleValue();
    }

    public boolean l() {
        Logger.d(g, "Brand Safety enabled = " + (!this.aB));
        return !this.aB;
    }

    public void a(int i2) {
        this.aC = i2;
    }

    public void b(int i2) {
        this.aD = i2;
    }

    public boolean m() {
        return this.aE;
    }

    public boolean n() {
        return this.aF;
    }

    public boolean o() {
        return this.aQ;
    }

    public int p() {
        return this.aG;
    }

    public int q() {
        return this.aH;
    }

    public int r() {
        return this.aI;
    }

    public int s() {
        return this.aJ;
    }

    public int t() {
        return this.aK;
    }

    public int u() {
        return this.aL;
    }

    public int v() {
        return this.aM;
    }

    public int w() {
        return this.aN;
    }

    public int x() {
        return this.aO;
    }

    public int y() {
        return this.aR;
    }

    public boolean z() {
        return this.aP;
    }

    public String A() {
        return this.aS;
    }

    public int B() {
        return this.au;
    }

    public int C() {
        return this.av;
    }

    public boolean D() {
        return this.ax;
    }

    public long E() {
        return this.aw;
    }

    public int F() {
        return this.aC;
    }

    public int G() {
        return this.aD;
    }

    public JSONObject H() {
        return this.aV;
    }

    public JSONObject I() {
        return this.aW;
    }

    public void a(String str) {
        try {
            a(new JSONObject(str));
        } catch (JSONException e2) {
            Logger.e(g, "Wrong settings format", e2);
        }
    }

    public Set<String> J() {
        return this.ay;
    }

    public boolean K() {
        return this.aU;
    }

    public List<a> L() {
        return this.aY;
    }

    public void a(List<a> list) {
        this.aY = list;
    }

    private void a(JSONObject jSONObject) {
        this.am = Double.valueOf(jSONObject.optDouble(k, this.am.doubleValue()));
        this.aw = jSONObject.optLong(l, ah);
        this.at = jSONObject.optInt(z, this.at);
        this.as = jSONObject.optInt(y, 60);
        this.ar = Double.valueOf(jSONObject.optDouble(x, 100.0d));
        this.ao = Double.valueOf(jSONObject.optDouble(u, 100.0d));
        this.aq = jSONObject.optInt(w, 5000);
        this.ap = Double.valueOf(jSONObject.optDouble("brandSafetyUsersPercent", this.ao.doubleValue()));
        this.au = jSONObject.optInt(C, 0);
        this.av = jSONObject.optInt(D, 0);
        this.aB = jSONObject.optBoolean(F, false);
        this.aC = jSONObject.optInt(I, 5000);
        this.aD = jSONObject.optInt(J, 500);
        this.aE = jSONObject.optBoolean(K, false);
        this.aF = jSONObject.optBoolean(L, false);
        this.aG = jSONObject.optInt(M, 10000);
        this.aH = jSONObject.optInt(N, 5000);
        this.aI = jSONObject.optInt(O, 5);
        this.aJ = jSONObject.optInt(P, 25);
        this.aK = jSONObject.optInt(Q, InterstitialFinder.c);
        this.aL = jSONObject.optInt(R, 480);
        this.aM = jSONObject.optInt(S, 3);
        this.aN = jSONObject.optInt(T, 2);
        this.aO = jSONObject.optInt(U, 3000);
        this.aR = jSONObject.optInt(V, 1000);
        this.aP = jSONObject.optBoolean(W, false);
        this.aU = jSONObject.optBoolean(X, false);
        this.aV = jSONObject.optJSONObject(Y);
        this.aW = jSONObject.optJSONObject(Z);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A);
        if (jSONArrayOptJSONArray != null) {
            this.ay.clear();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                this.ay.add(jSONArrayOptJSONArray.optString(i2));
            }
        }
        this.az = jSONObject.optBoolean(B, false);
        this.ax = jSONObject.optBoolean(E, false);
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(G);
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                BrandSafetyUtils.h(jSONArrayOptJSONArray2.optString(i3));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(H);
        if (jSONArrayOptJSONArray3 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                BrandSafetyUtils.i(jSONArrayOptJSONArray3.optString(i4));
            }
        }
    }

    public void b(String str) {
        if (!this.aX.contains(str)) {
            Logger.d(g, "Marking " + str + " as used");
            this.aX.add(str);
        }
    }

    public void c(int i2) {
        this.at = i2;
    }

    public void d(boolean z2) {
        this.aT.set(z2);
    }

    private boolean d(String str) {
        return this.aX.contains(str);
    }

    public boolean a(String str, DeviceData deviceData) {
        boolean z2;
        try {
            if (e(str)) {
                Logger.d(g, "configuration " + str);
                this.aS = str;
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArray = jSONObject.getJSONArray(j);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i2);
                    String string = jSONObject2.getString("name");
                    if (!d(string)) {
                        f fVarA = a(jSONObject2, string, deviceData);
                        this.aQ &= fVarA.r();
                        this.ai.put(string, fVarA);
                    } else {
                        Logger.d(g, "Not updating toggles for already used sdk " + string);
                    }
                }
                if (!jSONObject.isNull("showDebugMsgs")) {
                    this.an = jSONObject.getBoolean("showDebugMsgs");
                }
                if (!jSONObject.isNull("isAlive")) {
                    this.ak = jSONObject.getBoolean("isAlive");
                }
                if (!jSONObject.isNull("isActive")) {
                    this.al = jSONObject.getBoolean("isActive");
                }
                if (!jSONObject.isNull("settings")) {
                    a(jSONObject.getJSONObject("settings"));
                }
                if (this.al) {
                    this.al = a(this.am, deviceData.g);
                }
                if (!jSONObject.isNull(r)) {
                    this.aj = a(deviceData.d(), jSONObject.getJSONArray(r));
                }
                z2 = true;
            } else {
                Logger.d(g, "Configuration signature not verified");
                z2 = false;
            }
            return z2;
        } catch (JSONException e2) {
            Logger.e(g, "Failed to parse configuration", e2);
            return false;
        } catch (Throwable th) {
            Logger.e(g, "Configuration parsing failed", th);
            return false;
        }
    }

    private boolean a(Double d2, String str) {
        if (DeviceData.a("", str) <= d2.doubleValue()) {
            return true;
        }
        Logger.d(g, "disabled user with active percent: " + d2);
        return false;
    }

    private f a(JSONObject jSONObject, String str, DeviceData deviceData) throws JSONException {
        f fVar = new f(jSONObject.getJSONObject(p));
        if (jSONObject.has(s)) {
            JSONArray jSONArray = jSONObject.getJSONArray(s);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (deviceData.a(str, jSONObject2)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(p);
                    fVar.a(jSONObject3);
                    Logger.d(g, "Overriding toggles for " + str + jSONObject3);
                }
            }
        }
        return fVar;
    }

    private boolean e(String str) {
        boolean zVerify = false;
        Matcher matcher = Pattern.compile(",?\\s*\"signature\"[^(}|,)]*").matcher(str);
        if (matcher.find()) {
            try {
                String strReplaceAll = matcher.group(0).split("\"")[3].replaceAll("\\\\n", "");
                String str2 = str.substring(0, matcher.start()) + str.substring(matcher.end(), str.length());
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(h), new BigInteger(i)));
                Signature signature = Signature.getInstance("SHA256withRSA");
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(str2.getBytes("ASCII"));
                zVerify = signature.verify(Base64.decode(strReplaceAll.getBytes("ASCII"), 0));
            } catch (Throwable th) {
                Logger.e(g, "Signature verification failed", th);
            }
        } else {
            Logger.e(g, "Failed to extract signature from configuration");
        }
        Logger.d(g, "Signature verified = " + zVerify);
        return zVerify;
    }

    private boolean a(String str, JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(jSONArray.getString(i2))) {
                return true;
            }
        }
        return false;
    }

    public boolean M() {
        return this.az;
    }

    public boolean c(String str) {
        return (str == null || this.aS.equals(str) || !e(str)) ? false : true;
    }

    public boolean N() {
        return this.av > 0;
    }

    public boolean O() {
        return this.aT.compareAndSet(false, true);
    }

    public JSONArray P() {
        return a(a());
    }

    private JSONArray a(Map<String, f> map) {
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        try {
            for (String str : map.keySet()) {
                JSONObject jSONObject = new JSONObject();
                f fVar = map.get(str);
                if (fVar.c()) {
                    JSONArray jSONArrayA = a(fVar.b());
                    if (jSONArrayA.length() <= 0) {
                        z2 = false;
                    } else {
                        jSONObject.put("permissions", jSONArrayA);
                        z2 = true;
                    }
                } else {
                    z2 = true;
                }
                if (z2) {
                    String sdkNameByPackage = SdksMapping.getSdkNameByPackage(str);
                    if (!TextUtils.isEmpty(sdkNameByPackage)) {
                        str = sdkNameByPackage;
                    }
                    jSONObject.put(aa, str);
                    jSONArray.put(jSONObject);
                }
            }
        } catch (Throwable th) {
            Logger.e(g, "exception while getDeactivatedSDKs()");
            new com.safedk.android.analytics.a.c().b(th);
        }
        return jSONArray;
    }

    private JSONArray a(JSONArray jSONArray) throws JSONException {
        JSONArray jSONArray2 = new JSONArray();
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < jSONArray.length()) {
                String str = (String) jSONArray.get(i3);
                if (!str.equals(f.a) && !str.equals(f.b)) {
                    jSONArray2.put(g.a(str));
                }
                i2 = i3 + 1;
            } else {
                return jSONArray2;
            }
        }
    }

    public String a(DeviceData deviceData) {
        int i2;
        try {
            StringBuilder sb = new StringBuilder();
            HashMap<String, f> mapB = b(deviceData);
            HashSet<String> hashSet = new HashSet();
            hashSet.addAll(this.ai.keySet());
            hashSet.addAll(mapB.keySet());
            sb.append("Deactivated SDKs:");
            int i3 = 0;
            for (String str : hashSet) {
                JSONArray jSONArrayA = this.ai.get(str) != null ? this.ai.get(str).a(true) : new JSONArray();
                JSONArray jSONArrayA2 = mapB.get(str) != null ? mapB.get(str).a(true) : new JSONArray();
                String sdkNameByPackage = SdksMapping.getSdkNameByPackage(str);
                if (jSONArrayA.length() > 0 || jSONArrayA2.length() > 0) {
                    sb.append("\n" + sdkNameByPackage + ": This run - ");
                    sb.append(jSONArrayA.length() > 0 ? "Blocked " + jSONArrayA.toString().replace(f.a, "full") : "Enabled");
                    sb.append(". Next run - ");
                    sb.append(jSONArrayA2.length() > 0 ? "Blocked " + jSONArrayA2.toString().replace(f.a, "full") : "Enabled");
                    i2 = i3 + 1;
                } else {
                    i2 = i3;
                }
                i3 = i2;
            }
            if (i3 == 0) {
                sb.append(" None");
            }
            return sb.toString();
        } catch (Throwable th) {
            Logger.e(g, "Failed to create deactivated SDKs description", th);
            new com.safedk.android.analytics.a.c().b(th);
            return "";
        }
    }

    private HashMap<String, f> b(DeviceData deviceData) {
        HashMap<String, f> map = new HashMap<>();
        if (this.aS != null) {
            try {
                JSONArray jSONArray = new JSONObject(this.aS).getJSONArray(j);
                int i2 = 0;
                while (true) {
                    int i3 = i2;
                    if (i3 >= jSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i3);
                    String string = jSONObject.getString("name");
                    map.put(string, a(jSONObject, string, deviceData));
                    i2 = i3 + 1;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return map;
    }

    public static class a {
        public String a;
        public int b;
        public int c;

        public a(String str, int i, int i2) {
            this.a = "";
            this.b = 0;
            this.c = 0;
            this.a = str;
            this.b = i;
            this.c = i2;
        }
    }
}
