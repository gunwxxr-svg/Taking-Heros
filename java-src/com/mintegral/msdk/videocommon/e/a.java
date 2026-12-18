package com.mintegral.msdk.videocommon.e;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: RewardSetting.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private Map<String, Integer> a;
    private Map<String, com.mintegral.msdk.videocommon.b.c> b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;

    public final long a() {
        return this.c * 1000;
    }

    public final void b() {
        this.c = 43200L;
    }

    public final long c() {
        return this.d * 1000;
    }

    public final void d() {
        this.d = 5400L;
    }

    public final long e() {
        return this.e * 1000;
    }

    public final void f() {
        this.e = 3600L;
    }

    public final long g() {
        return this.f;
    }

    public final void h() {
        this.f = 3600L;
    }

    public final long i() {
        return this.g;
    }

    public final void j() {
        this.g = 5L;
    }

    public final long k() {
        return this.h;
    }

    public final Map<String, Integer> l() {
        if (this.a == null) {
            this.a = new HashMap();
            this.a.put("1", 1000);
            this.a.put("9", 1000);
            this.a.put("8", 1000);
        }
        return this.a;
    }

    public final void a(Map<String, Integer> map) {
        this.a = map;
    }

    public final Map<String, com.mintegral.msdk.videocommon.b.c> m() {
        return this.b;
    }

    public final void b(Map<String, com.mintegral.msdk.videocommon.b.c> map) {
        this.b = map;
    }

    public static a a(String str) {
        Exception e;
        a aVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            a aVar2 = new a();
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("caplist");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iIntValue = Integer.valueOf(jSONObjectOptJSONObject.optInt(next, 1000)).intValue();
                        if (!TextUtils.isEmpty(next)) {
                            if (!TextUtils.isEmpty(next) && iIntValue == 0) {
                                map.put(next, 1000);
                            } else {
                                map.put(next, Integer.valueOf(iIntValue));
                            }
                        }
                    }
                    aVar2.a = map;
                }
                aVar2.b = com.mintegral.msdk.videocommon.b.c.a(jSONObject.optJSONArray("reward"));
                aVar2.c = jSONObject.optLong("getpf", 43200L);
                aVar2.d = jSONObject.optLong("ruct", 5400L);
                aVar2.e = jSONObject.optLong("plct", 3600L);
                aVar2.f = jSONObject.optLong("dlct", 3600L);
                aVar2.g = jSONObject.optLong("vcct", 5L);
                aVar2.h = jSONObject.optLong("current_time");
                return aVar2;
            } catch (Exception e2) {
                e = e2;
                aVar = aVar2;
                e.printStackTrace();
                return aVar;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
