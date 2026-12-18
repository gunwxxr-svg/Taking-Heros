package com.mintegral.msdk.videocommon.e;

import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardUnitSetting.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static i u;
    private String a;
    private List<com.mintegral.msdk.videocommon.b.b> b;
    private long c;
    private int d;
    private int e;
    private int f;
    private int g;
    private double h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o = 0;
    private int p = 0;
    private int q = -1;
    private int r = -1;
    private int s = -1;
    private int t;
    private int v;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/e/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/e/c;-><clinit>()V");
            safedk_c_clinit_6d9daab75e3efe951db4ef3ff95593f5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/e/c;-><clinit>()V");
        }
    }

    public final int a() {
        return this.o;
    }

    public final void b() {
        this.o = 0;
    }

    public final int c() {
        return this.p;
    }

    public final void d() {
        this.p = 0;
    }

    public final int e() {
        return this.q;
    }

    public final void f() {
        this.q = -1;
    }

    public final int g() {
        return this.r;
    }

    public final void h() {
        this.r = 1;
    }

    public final int i() {
        return this.s;
    }

    public final void j() {
        this.s = -1;
    }

    static void safedk_c_clinit_6d9daab75e3efe951db4ef3ff95593f5() {
        u = null;
    }

    public final int k() {
        return this.t;
    }

    public final void l() {
        this.t = 1;
    }

    public final int m() {
        return this.v;
    }

    public final void n() {
        this.v = 1;
    }

    public final void o() {
        this.l = 3;
    }

    public final void p() {
        this.m = 80;
    }

    public final int q() {
        return this.n;
    }

    public final void r() {
        this.n = 100;
    }

    public final int s() {
        return this.e;
    }

    public final void t() {
        this.e = 1;
    }

    public final int u() {
        return this.f;
    }

    public final void v() {
        this.f = 1;
    }

    public final int w() {
        return this.g;
    }

    public final void x() {
        this.g = 1;
    }

    public final void y() {
        this.h = 1.0d;
    }

    public final double z() {
        return this.h;
    }

    public final void A() {
        this.i = 2;
    }

    public final int B() {
        return this.j;
    }

    public final void C() {
        this.j = 1;
    }

    public final int D() {
        return this.k;
    }

    public final void E() {
        this.k = 1;
    }

    public final void F() {
        this.d = 1;
    }

    public final long G() {
        return this.c;
    }

    public final List<com.mintegral.msdk.videocommon.b.b> H() {
        return this.b;
    }

    public final Queue<Integer> I() {
        Exception e;
        LinkedList linkedList = null;
        try {
            if (this.b == null || this.b.size() <= 0) {
                return null;
            }
            LinkedList linkedList2 = new LinkedList();
            int i = 0;
            while (true) {
                try {
                    int i2 = i;
                    if (i2 >= this.b.size()) {
                        return linkedList2;
                    }
                    linkedList2.add(Integer.valueOf(this.b.get(i2).a()));
                    i = i2 + 1;
                } catch (Exception e2) {
                    e = e2;
                    linkedList = linkedList2;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        e.printStackTrace();
        return linkedList;
    }

    public final Queue<Integer> J() {
        Exception e;
        LinkedList linkedList = null;
        try {
            if (this.b == null || this.b.size() <= 0) {
                return null;
            }
            LinkedList linkedList2 = new LinkedList();
            int i = 0;
            while (true) {
                try {
                    int i2 = i;
                    if (i2 >= this.b.size()) {
                        return linkedList2;
                    }
                    linkedList2.add(Integer.valueOf(this.b.get(i2).b()));
                    i = i2 + 1;
                } catch (Exception e2) {
                    e = e2;
                    linkedList = linkedList2;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        e.printStackTrace();
        return linkedList;
    }

    public static c a(String str) {
        Exception e;
        JSONObject jSONObjectOptJSONObject;
        c cVar = null;
        if (u == null) {
            u = i.a(com.mintegral.msdk.base.controller.a.d().i());
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("unitId");
                    if (!TextUtils.isEmpty(strOptString)) {
                        c cVar2 = new c();
                        try {
                            List<com.mintegral.msdk.videocommon.b.b> listA = com.mintegral.msdk.videocommon.b.b.a(jSONObjectOptJSONObject.optJSONArray("adSourceList"));
                            cVar2.a = strOptString;
                            cVar2.b = listA;
                            cVar2.d = jSONObjectOptJSONObject.optInt("callbackType");
                            int iOptInt = jSONObjectOptJSONObject.optInt("aqn", 1);
                            if (iOptInt <= 0) {
                                iOptInt = 1;
                            }
                            cVar2.e = iOptInt;
                            int iOptInt2 = jSONObjectOptJSONObject.optInt("acn", 1);
                            if (iOptInt2 < 0) {
                                iOptInt2 = 1;
                            }
                            cVar2.f = iOptInt2;
                            cVar2.g = jSONObjectOptJSONObject.optInt("vcn", 5);
                            cVar2.h = jSONObjectOptJSONObject.optDouble("cbp", 1.0d);
                            cVar2.i = jSONObjectOptJSONObject.optInt(CampaignEx.JSON_KEY_TTC_TYPE, 2);
                            cVar2.j = jSONObjectOptJSONObject.optInt("offset", 5);
                            cVar2.k = jSONObjectOptJSONObject.optInt("dlnet", 2);
                            cVar2.v = jSONObjectOptJSONObject.optInt("endscreen_type", 1);
                            cVar2.l = jSONObjectOptJSONObject.optInt("tv_start", 3);
                            cVar2.m = jSONObjectOptJSONObject.optInt("tv_end", 80);
                            cVar2.n = jSONObjectOptJSONObject.optInt("ready_rate", 100);
                            cVar2.c = jSONObject.optLong("current_time");
                            cVar2.o = jSONObjectOptJSONObject.optInt("orientation", 0);
                            cVar2.p = jSONObjectOptJSONObject.optInt("daily_play_cap", 0);
                            cVar2.q = jSONObjectOptJSONObject.optInt("video_skip_time", -1);
                            cVar2.r = jSONObjectOptJSONObject.optInt("video_skip_result", 1);
                            cVar2.s = jSONObjectOptJSONObject.optInt("video_interactive_type", -1);
                            cVar2.t = jSONObjectOptJSONObject.optInt("close_button_delay", 1);
                            return cVar2;
                        } catch (Exception e2) {
                            e = e2;
                            cVar = cVar2;
                            e.printStackTrace();
                            return cVar;
                        }
                    }
                }
                return null;
            } catch (Exception e3) {
                e = e3;
            }
        }
        return cVar;
    }

    public final String K() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.a);
            jSONObject.put("callbackType", this.d);
            if (this.b != null && this.b.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.mintegral.msdk.videocommon.b.b bVar : this.b) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", bVar.a());
                    jSONObject2.put(be.a.eD, bVar.b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.e);
            jSONObject.put("acn", this.f);
            jSONObject.put("vcn", this.g);
            jSONObject.put("cbp", this.h);
            jSONObject.put(CampaignEx.JSON_KEY_TTC_TYPE, this.i);
            jSONObject.put("offset", this.j);
            jSONObject.put("dlnet", this.k);
            jSONObject.put("tv_start", this.l);
            jSONObject.put("tv_end", this.m);
            jSONObject.put("ready_rate", this.n);
            jSONObject.put("endscreen_type", this.v);
            jSONObject.put("daily_play_cap", this.p);
            jSONObject.put("video_skip_time", this.q);
            jSONObject.put("video_skip_result", this.r);
            jSONObject.put("video_interactive_type", this.s);
            jSONObject.put("orientation", this.o);
            jSONObject.put("close_button_delay", this.t);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
