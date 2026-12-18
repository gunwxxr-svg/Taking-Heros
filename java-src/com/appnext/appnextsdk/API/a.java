package com.appnext.appnextsdk.API;

import android.content.Context;
import android.content.SharedPreferences;
import com.my.target.ah;
import java.util.ArrayList;
import java.util.Collections;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.util.ClassUtils;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static a fj;
    private int ec = 6;
    private SharedPreferences fk;
    private ArrayList<C0011a> fl;

    private a() {
    }

    public void init(Context context) {
        this.fk = context.getSharedPreferences("native_ads_cap", 0);
        this.fl = aB();
    }

    public static synchronized a ay() {
        if (fj == null) {
            fj = new a();
        }
        return fj;
    }

    public void R(String str) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.fl.size()) {
                if (this.fl.get(i2).banner.equals(str) || System.currentTimeMillis() - ((long) (3600000 * this.ec)) > this.fl.get(i2).fm) {
                    this.fl.remove(i2);
                }
                i = i2 + 1;
            } else {
                C0011a c0011a = new C0011a();
                c0011a.banner = str;
                c0011a.fm = System.currentTimeMillis();
                this.fl.add(c0011a);
                e(this.fl);
                return;
            }
        }
    }

    private void e(ArrayList<C0011a> arrayList) {
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < arrayList.size()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ah.a.cH, arrayList.get(i2).banner);
                    jSONObject.put(SchemaSymbols.ATTVAL_DATE, arrayList.get(i2).fm);
                    jSONArray.put(jSONObject);
                } catch (Throwable th) {
                }
                i = i2 + 1;
            } else {
                this.fk.edit().putString(SchemaSymbols.ATTVAL_LIST, jSONArray.toString()).apply();
                return;
            }
        }
    }

    public boolean S(String str) {
        for (int i = 0; i < this.fl.size(); i++) {
            if (this.fl.get(i).banner.equals(str) && System.currentTimeMillis() - ((long) (3600000 * this.ec)) < this.fl.get(i).fm) {
                return true;
            }
        }
        return false;
    }

    public void az() {
        this.fl.clear();
        this.fk.edit().clear().apply();
    }

    public int aA() {
        int i = 0;
        for (int i2 = 0; i2 < this.fl.size(); i2++) {
            if (System.currentTimeMillis() - ((long) (3600000 * this.ec)) < this.fl.get(i2).fm) {
                i++;
            }
        }
        return i;
    }

    public void c(int i) {
        this.ec = i;
    }

    public ArrayList<C0011a> f(ArrayList<com.appnext.core.AppnextAd> arrayList) {
        ArrayList<C0011a> arrayList2 = new ArrayList<>();
        for (com.appnext.core.AppnextAd appnextAd : arrayList) {
            if (S(appnextAd.getBannerID())) {
                C0011a c0011a = new C0011a();
                c0011a.banner = appnextAd.getBannerID();
                c0011a.fm = T(appnextAd.getBannerID());
                arrayList2.add(c0011a);
            }
        }
        Collections.sort(arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: com.appnext.appnextsdk.API.a$a, reason: collision with other inner class name */
    public class C0011a implements Comparable<C0011a> {
        String banner;
        long fm = 0;

        public C0011a() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0011a c0011a) {
            return (int) (this.fm - c0011a.fm);
        }
    }

    private long T(String str) {
        for (C0011a c0011a : this.fl) {
            if (c0011a.banner.equals(str)) {
                return c0011a.fm;
            }
        }
        return -1L;
    }

    private ArrayList<C0011a> aB() {
        ArrayList<C0011a> arrayList = new ArrayList<>();
        try {
            JSONArray jSONArray = new JSONArray(this.fk.getString(SchemaSymbols.ATTVAL_LIST, ClassUtils.ARRAY_SUFFIX));
            for (int i = 0; i < jSONArray.length(); i++) {
                C0011a c0011a = new C0011a();
                c0011a.banner = jSONArray.getJSONObject(i).getString(ah.a.cH);
                c0011a.fm = jSONArray.getJSONObject(i).getLong(SchemaSymbols.ATTVAL_DATE);
                arrayList.add(c0011a);
            }
        } catch (Throwable th) {
        }
        return arrayList;
    }
}
