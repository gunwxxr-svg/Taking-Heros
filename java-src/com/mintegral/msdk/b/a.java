package com.mintegral.msdk.b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.t;
import com.tonyodev.fetch.FetchConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Setting.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private long A;
    private int B;
    private int C;
    private int D;
    private String E;
    private String F;
    private int G;
    private List<CampaignEx> H;
    private int I;
    private List<String> J;
    private int K;
    private int L;
    private int M;
    private int N;
    private String O;
    private String P;
    private String X;
    private int Z;
    private String a;
    private long ab;
    private long ac;
    private int ad;
    private int ae;
    private long af;
    private int ah;
    private long b;
    private int c;
    private int e;
    private boolean f;
    private Map<String, String> g;
    private boolean h;
    private long i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private long r;
    private int s;
    private int t;
    private int u;
    private int v;
    private String w;
    private long x;
    private int y;
    private long z;
    private long d = 86400;
    private int Q = 1;
    private int R = 1;
    private int S = 0;
    private int T = 1;
    private String U = "";
    private int V = 0;
    private int W = 2;
    private int Y = 86400;
    private int aa = 1;
    private int ag = 3;

    public final int a() {
        return this.Y;
    }

    public final void b() {
        this.Y = 86400;
    }

    public final int c() {
        return this.W;
    }

    public final void d() {
        this.W = 2;
    }

    public final String e() {
        return this.X;
    }

    public final int f() {
        return this.Q;
    }

    public final void g() {
        this.Q = 1;
    }

    public final int h() {
        return this.R;
    }

    public final void i() {
        this.R = 1;
    }

    public final int j() {
        return this.S;
    }

    public final void k() {
        this.S = 0;
    }

    public final int l() {
        return this.T;
    }

    public final void m() {
        this.T = 1;
    }

    public final String n() {
        return this.U;
    }

    public final void a(String str) {
        this.U = str;
    }

    public final int o() {
        return this.V;
    }

    public final void p() {
        this.V = -1;
    }

    public final int q() {
        return this.G;
    }

    public final void r() {
        this.G = 1;
    }

    public final String s() {
        return this.F;
    }

    public final void b(String str) {
        this.F = str;
    }

    public final int t() {
        return this.aa;
    }

    public final void u() {
        this.aa = 1;
    }

    public final int v() {
        return this.Z;
    }

    public final void w() {
        this.Z = 1;
    }

    public final int x() {
        return this.I;
    }

    public final void y() {
        this.I = FetchConst.STATUS_QUEUED;
    }

    public final List<String> z() {
        return this.J;
    }

    public final int A() {
        return this.K;
    }

    public final void B() {
        this.K = 20;
    }

    public final int C() {
        return this.L;
    }

    public final void D() {
        this.L = 1;
    }

    public final int E() {
        return this.M;
    }

    public final void F() {
        this.M = 1;
    }

    public final int G() {
        return this.N;
    }

    public final void H() {
        this.N = 1;
    }

    public final void c(String str) {
        this.O = str;
    }

    public final int I() {
        return this.B;
    }

    public final void J() {
        this.B = 1;
    }

    public final int K() {
        return this.C;
    }

    public final void L() {
        this.C = 86400;
    }

    public final List<CampaignEx> M() {
        return this.H;
    }

    public final int N() {
        return this.D;
    }

    public final void O() {
        this.D = 1;
    }

    public final String P() {
        return this.E;
    }

    public final void d(String str) {
        this.E = str;
    }

    public final int Q() {
        return this.y;
    }

    public final void R() {
        this.y = 1;
    }

    public final long S() {
        return this.z;
    }

    public final void T() {
        this.z = 604800L;
    }

    public final long U() {
        return this.A;
    }

    public final void V() {
        this.A = 43200L;
    }

    public final long W() {
        return this.x * 1000;
    }

    public final int X() {
        return this.v;
    }

    public final int Y() {
        return this.s;
    }

    public final void Z() {
        this.s = 100;
    }

    public final int aa() {
        return this.t;
    }

    public final void ab() {
        this.t = 1;
    }

    public final int ac() {
        return this.u;
    }

    public final void ad() {
        this.u = 1;
    }

    public final long ae() {
        return this.r;
    }

    public final void af() {
        this.r = 7200L;
    }

    public final int ag() {
        return this.ag;
    }

    public final void ah() {
        this.ag = 3;
    }

    public final int ai() {
        return this.ah;
    }

    public final void aj() {
        this.ah = 259200;
    }

    public final long ak() {
        return this.af;
    }

    public final void al() {
        this.af = 1800L;
    }

    public final int am() {
        return this.ad;
    }

    public final void an() {
        this.ad = 1;
    }

    public final int ao() {
        return this.ae;
    }

    public final void ap() {
        this.ae = 1;
    }

    public final long aq() {
        return this.ab * 1000;
    }

    public final void ar() {
        this.ab = 20L;
    }

    public final long as() {
        return this.ac * 1000;
    }

    public final void at() {
        this.ac = 10L;
    }

    public final boolean au() {
        return this.n;
    }

    public final void av() {
        this.n = false;
    }

    public final long aw() {
        return this.m;
    }

    public final boolean ax() {
        return this.j;
    }

    public final void ay() {
        this.j = false;
    }

    public final long az() {
        return this.k;
    }

    public final void aA() {
        this.k = 3600L;
    }

    public final long aB() {
        return this.l;
    }

    public final void aC() {
        this.l = 0L;
    }

    public final String toString() {
        return "cc=" + this.a + " upal=" + this.b + " cfc=" + this.c + " getpf=" + this.d + " uplc=" + this.e + " rurl=" + this.j;
    }

    public final void e(String str) {
        this.a = str;
    }

    public final void aD() {
        this.b = 86400L;
    }

    public final int aE() {
        return this.c;
    }

    public final void aF() {
        this.c = 1;
    }

    public final long aG() {
        return this.d;
    }

    public final int aH() {
        return this.e;
    }

    public final void aI() {
        this.e = 1;
    }

    public final String aJ() {
        return this.P;
    }

    public static a f(String str) {
        a aVar;
        CampaignEx settingCampaign;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            aVar = new a();
            try {
                aVar.a = jSONObject.optString("cc");
                aVar.E = jSONObject.optString("apk_toast", "正在下载中,请稍后...");
                aVar.F = jSONObject.optString("mv_wildcard", "mintegral");
                aVar.b = jSONObject.optLong("upal");
                aVar.c = jSONObject.optInt("cfc");
                aVar.d = jSONObject.optLong("getpf");
                aVar.e = jSONObject.optInt("uplc");
                aVar.f = jSONObject.optBoolean("aa");
                aVar.i = jSONObject.optLong("current_time");
                aVar.h = jSONObject.optBoolean("cfb");
                aVar.l = jSONObject.optLong("awct");
                aVar.k = jSONObject.optLong("plct") == 0 ? 3600L : jSONObject.optLong("plct");
                aVar.j = jSONObject.optBoolean("rurl");
                aVar.m = jSONObject.optLong("uct");
                aVar.n = jSONObject.optBoolean("ujds");
                aVar.o = jSONObject.optInt("n2");
                aVar.p = jSONObject.optInt("n3");
                aVar.G = jSONObject.optInt("is_startup_crashsystem");
                aVar.q = jSONObject.optInt("n4", CampaignEx.TTC_CT2_DEFAULT_VALUE);
                aVar.s = jSONObject.optInt("pcrn");
                aVar.r = jSONObject.optLong("plctb") == 0 ? 7200L : jSONObject.optLong("plctb");
                aVar.ad = jSONObject.optInt("upmi");
                aVar.ae = jSONObject.optInt("upaid");
                aVar.s = jSONObject.optInt("pcrn", 100);
                aVar.t = jSONObject.optInt("wicon", 2);
                aVar.u = jSONObject.optInt("wreq", 2);
                aVar.v = jSONObject.optInt("opent", 1);
                aVar.af = jSONObject.optLong("sfct", 1800L);
                aVar.w = jSONObject.optString("t_vba");
                aVar.x = jSONObject.optLong("tcct", 21600000L);
                aVar.y = jSONObject.optInt("dlrf", 1);
                aVar.z = jSONObject.optInt("dlrfct", CampaignEx.TTC_CT_DEFAULT_VALUE);
                aVar.A = jSONObject.optInt("pcct", 43200);
                aVar.ag = jSONObject.optInt("pctn", 3);
                aVar.aa = jSONObject.optInt("ilrf", 1);
                aVar.P = jSONObject.optString("pw", "");
                aVar.Z = jSONObject.optInt("dlapk", 1);
                aVar.Q = jSONObject.optInt("upgd", 1);
                aVar.R = jSONObject.optInt("updevid", 1);
                aVar.S = jSONObject.optInt("sc", 0);
                aVar.T = jSONObject.optInt("up_tips", 1);
                aVar.V = jSONObject.optInt("iseu", -1);
                aVar.U = jSONObject.optString("up_tips_ur", com.mintegral.msdk.b.a.a.a);
                aVar.W = jSONObject.optInt("jmc", 2);
                aVar.Y = jSONObject.optInt("jmct", 86400);
                aVar.X = jSONObject.optString("jm_unit");
                long jOptLong = jSONObject.optLong("pcto");
                if (jOptLong == 0) {
                    aVar.ab = 20L;
                } else {
                    aVar.ab = jOptLong;
                }
                long jOptLong2 = jSONObject.optLong("tcto");
                if (jOptLong2 == 0) {
                    aVar.ac = 10L;
                } else {
                    aVar.ac = jOptLong2;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("jt");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        HashMap map = new HashMap();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                            map.put(jSONObjectOptJSONObject.optString("domain"), jSONObjectOptJSONObject.optString("format"));
                        }
                        aVar.g = map;
                    }
                }
                aVar.B = jSONObject.optInt("plc", 3);
                aVar.C = jSONObject.optInt("dut", 86400);
                aVar.D = jSONObject.optInt(CampaignEx.JSON_KEY_ST_IEX, 1);
                ArrayList arrayList = null;
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("cal");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        String strOptString = jSONArrayOptJSONArray2.optString(i2);
                        if (t.b(strOptString) && (settingCampaign = CampaignEx.parseSettingCampaign(new JSONObject(strOptString))) != null) {
                            arrayList.add(settingCampaign);
                        }
                    }
                }
                if (arrayList != null) {
                    aVar.H = arrayList;
                }
                aVar.ah = jSONObject.optInt("adct", 259200);
                aVar.I = jSONObject.optInt("pf", FetchConst.STATUS_QUEUED);
                aVar.K = jSONObject.optInt("pmax", 20);
                aVar.O = jSONObject.optString("pid");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("pb");
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                        arrayList2.add(jSONArrayOptJSONArray3.optString(i3));
                    }
                    aVar.J = arrayList2;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("pctrl");
                if (jSONObjectOptJSONObject2 == null) {
                    return aVar;
                }
                aVar.L = jSONObjectOptJSONObject2.optInt("full", 1);
                aVar.M = jSONObjectOptJSONObject2.optInt(ProductAction.ACTION_ADD, 1);
                aVar.N = jSONObjectOptJSONObject2.optInt("delete", 1);
                return aVar;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            aVar = null;
        }
        e.printStackTrace();
        return aVar;
    }

    public final long aK() {
        return this.i;
    }

    public final void aL() {
        this.f = true;
    }

    public static String a(Context context, String str) {
        String strReplace;
        try {
            b.a();
            a aVarB = b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (aVarB == null || aVarB.g == null) {
                strReplace = "";
            } else {
                String host = Uri.parse(str).getHost();
                Iterator<Map.Entry<String, String>> it = aVarB.g.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (!TextUtils.isEmpty(host) && host.contains(key)) {
                        String str2 = aVarB.g.get(key);
                        if (TextUtils.isEmpty(str2)) {
                            strReplace = "";
                        } else {
                            strReplace = str2.replace("{gaid}", com.mintegral.msdk.base.utils.c.k());
                            if (strReplace.contains("{android_id}")) {
                                if (com.mintegral.msdk.base.utils.c.c(context) != null) {
                                    strReplace = strReplace.replace("{android_id}", com.mintegral.msdk.base.utils.c.c(context));
                                }
                            } else if (strReplace.contains("{android_id_md5_upper}") && com.mintegral.msdk.base.utils.c.d(context) != null) {
                                strReplace = strReplace.replace("{android_id_md5_upper}", com.mintegral.msdk.base.utils.c.d(context));
                            }
                        }
                    }
                }
                strReplace = "";
            }
            return strReplace;
        } catch (Throwable th) {
            return "";
        }
    }

    public final boolean aM() {
        return this.h;
    }

    public final void aN() {
        this.h = true;
    }

    public final int aO() {
        return this.o;
    }

    public final int aP() {
        return this.p;
    }

    public static boolean aQ() {
        try {
            b.a();
            a aVarB = b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (aVarB == null) {
                return true;
            }
            return aVarB.f;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
