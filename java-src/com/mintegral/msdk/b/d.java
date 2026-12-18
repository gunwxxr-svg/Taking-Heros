package com.mintegral.msdk.b;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UnitSetting.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private String a;
    private String b;
    private List<Integer> c;
    private long d;
    private int e = 1;
    private int f;
    private List<Integer> g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private long n;
    private String o;
    private int p;
    private long q;
    private long r;
    private int s;
    private int t;
    private int u;
    private String v;
    private String w;

    public final int a() {
        return this.u;
    }

    public final int b() {
        return this.s;
    }

    public final int c() {
        return this.t;
    }

    public final long d() {
        return this.q;
    }

    public final long e() {
        return this.r;
    }

    public final String f() {
        return this.o;
    }

    public final int g() {
        return this.p;
    }

    public final long h() {
        return this.n;
    }

    public final int i() {
        return this.l;
    }

    public final int j() {
        return this.m;
    }

    public final int k() {
        return this.k;
    }

    public final String l() {
        return this.w;
    }

    public final String m() {
        return this.v;
    }

    public final int n() {
        return this.h;
    }

    public final int o() {
        return this.i;
    }

    public final int p() {
        return this.j;
    }

    public final String toString() {
        String str;
        String str2 = "";
        if (this.c != null && this.c.size() > 0) {
            Iterator<Integer> it = this.c.iterator();
            while (true) {
                str = str2;
                if (!it.hasNext()) {
                    break;
                }
                str2 = str + it.next() + ",";
            }
            str2 = str;
        }
        return "offset = " + this.e + " unitId = " + this.a + " fbPlacementId = " + this.b + str2;
    }

    public final String q() {
        return this.b;
    }

    public final List<Integer> r() {
        return this.c;
    }

    public final List<Integer> s() {
        return this.g;
    }

    public static d a(String str) {
        d dVar;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            dVar = new d();
            try {
                JSONObject jSONObject = new JSONObject(str);
                dVar.a = jSONObject.optString("unitId");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adSourceList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                    }
                    dVar.c = arrayList;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i2)));
                    }
                    dVar.g = arrayList2;
                }
                dVar.h = jSONObject.optInt("tpqn");
                dVar.i = jSONObject.optInt("aqn");
                dVar.j = jSONObject.optInt("acn");
                dVar.k = jSONObject.optInt("wt");
                dVar.f = jSONObject.optInt(CampaignEx.JSON_KEY_TTC_TYPE);
                dVar.b = jSONObject.optString("fbPlacementId");
                dVar.d = jSONObject.optLong("current_time");
                dVar.e = jSONObject.optInt("offset");
                dVar.v = jSONObject.optString("admobUnitId");
                dVar.w = jSONObject.optString("myTargetSlotId");
                dVar.n = jSONObject.optLong("dlct", 3600L);
                dVar.l = jSONObject.optInt("autoplay", 1);
                dVar.m = jSONObject.optInt("dlnet", 2);
                dVar.o = jSONObject.optString("no_offer");
                dVar.p = jSONObject.optInt("cb_type");
                dVar.q = jSONObject.optLong("clct", 86400L);
                dVar.r = jSONObject.optLong("clcq", 300L);
                dVar.s = jSONObject.optInt("ready_rate", 100);
                dVar.t = jSONObject.optInt(AppLovinEventTypes.USER_VIEWED_CONTENT, 1);
                dVar.u = jSONObject.optInt("impt", 0);
                return dVar;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            dVar = null;
        }
        e.printStackTrace();
        return dVar;
    }

    public final long t() {
        return this.d;
    }

    public final int u() {
        return this.e;
    }

    public static d b(String str) {
        d dVar = new d();
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(8);
        dVar.f = 2;
        dVar.e = 1;
        dVar.a = str;
        dVar.c = arrayList;
        dVar.g = arrayList2;
        dVar.h = 1;
        dVar.j = -2;
        dVar.i = -2;
        dVar.k = 5;
        dVar.n = 3600L;
        dVar.m = 2;
        dVar.l = 1;
        dVar.s = 100;
        dVar.t = 1;
        dVar.u = 0;
        return dVar;
    }

    public static d c(String str) {
        d dVar = new d();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            dVar.c = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(30);
            dVar.g = arrayList2;
            dVar.a = str;
            dVar.f = 2;
            dVar.e = 1;
            dVar.h = 1;
            dVar.j = -2;
            dVar.i = -2;
            dVar.k = 5;
            dVar.n = 3600L;
            dVar.m = 2;
            dVar.l = 3;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dVar;
    }

    public static d d(String str) {
        d dVar = new d();
        try {
            dVar.a = str;
            dVar.f = 2;
            dVar.e = 1;
            dVar.h = 1;
            dVar.j = 10;
            dVar.i = 20;
            dVar.k = 5;
            dVar.p = 3;
            dVar.q = 86400L;
            dVar.r = 300L;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dVar;
    }

    public static d e(String str) {
        d dVar = new d();
        try {
            dVar.a = str;
            dVar.f = 2;
            dVar.e = 1;
            dVar.h = 1;
            dVar.k = 5;
            dVar.f = 2;
            dVar.j = 1;
            dVar.i = 1;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dVar;
    }

    public static Queue<Integer> a(List<Integer> list) {
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (Integer num : list) {
                        if (num != null) {
                            linkedList.add(num);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }

    public final Queue<Integer> b(List<Integer> list) {
        LinkedList linkedList = new LinkedList();
        try {
            if (this.c != null && this.c.size() > 0) {
                for (Integer num : list) {
                    if (num != null) {
                        linkedList.add(Integer.valueOf(num.intValue() * 1000));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return linkedList;
    }
}
