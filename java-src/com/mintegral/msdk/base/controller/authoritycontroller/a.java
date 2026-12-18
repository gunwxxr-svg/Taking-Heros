package com.mintegral.msdk.base.controller.authoritycontroller;

import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.b.b;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SDKAuthorityController.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static volatile a c;
    public CallBackForDeveloper b;
    public ArrayList<String> a = new ArrayList<>();
    private AuthorityInfoBean d = new AuthorityInfoBean();

    private a() {
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GENERAL_DATA).equals("")) {
            this.d.b(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_DEVICE_ID).equals("")) {
            this.d.c(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GPS).equals("")) {
            this.d.d(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITYIMEIMAC).equals("")) {
            this.d.e(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_ANDROID_ID).equals("")) {
            this.d.f(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APPLIST).equals("")) {
            this.d.g(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_DOWNLOAD).equals("")) {
            this.d.h(1);
        }
        if (com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_PROGRESS).equals("")) {
            this.d.i(1);
        }
        this.a.add(MIntegralConstans.AUTHORITY_GENERAL_DATA);
        this.a.add(MIntegralConstans.AUTHORITY_DEVICE_ID);
        this.a.add(MIntegralConstans.AUTHORITY_GPS);
        this.a.add(MIntegralConstans.AUTHORITYIMEIMAC);
        this.a.add(MIntegralConstans.AUTHORITY_ANDROID_ID);
        this.a.add(MIntegralConstans.AUTHORITY_APPLIST);
        this.a.add(MIntegralConstans.AUTHORITY_APP_DOWNLOAD);
        this.a.add(MIntegralConstans.AUTHORITY_APP_PROGRESS);
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public final void a(String str, int i) {
        if (this.d != null) {
            if (str.equals(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                this.d.b(i);
                return;
            }
            if (str.equals(MIntegralConstans.AUTHORITY_DEVICE_ID)) {
                this.d.c(i);
                return;
            }
            if (str.equals(MIntegralConstans.AUTHORITY_GPS)) {
                this.d.d(i);
                return;
            }
            if (str.equals(MIntegralConstans.AUTHORITYIMEIMAC)) {
                this.d.e(i);
                return;
            }
            if (str.equals(MIntegralConstans.AUTHORITY_ANDROID_ID)) {
                this.d.f(i);
                return;
            }
            if (str.equals(MIntegralConstans.AUTHORITY_APPLIST)) {
                this.d.g(i);
                return;
            }
            if (str.equals(MIntegralConstans.AUTHORITY_APP_DOWNLOAD)) {
                this.d.h(i);
            } else if (str.equals(MIntegralConstans.AUTHORITY_APP_PROGRESS)) {
                this.d.i(i);
            } else if (str.equals(MIntegralConstans.AUTHORITY_ALL_INFO)) {
                this.d.a(i);
            }
        }
    }

    public final AuthorityInfoBean b() {
        return this.d != null ? this.d : new AuthorityInfoBean().a(1);
    }

    private static int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return Integer.parseInt(com.mintegral.msdk.base.a.a.a.a().a(str));
    }

    private static int d(String str) {
        b.a();
        com.mintegral.msdk.b.a aVarB = b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            b.a();
            aVarB = b.b();
        }
        if (str.equals(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            return aVarB.f();
        }
        if (str.equals(MIntegralConstans.AUTHORITY_DEVICE_ID)) {
            return aVarB.h();
        }
        if (str.equals(MIntegralConstans.AUTHORITY_GPS)) {
            return aVarB.aH();
        }
        if (str.equals(MIntegralConstans.AUTHORITYIMEIMAC)) {
            return aVarB.am();
        }
        if (str.equals(MIntegralConstans.AUTHORITY_ANDROID_ID)) {
            return aVarB.ao();
        }
        if (str.equals(MIntegralConstans.AUTHORITY_APPLIST)) {
            return aVarB.I();
        }
        if (str.equals(MIntegralConstans.AUTHORITY_APP_DOWNLOAD)) {
            return aVarB.Q();
        }
        if (!str.equals(MIntegralConstans.AUTHORITY_APP_PROGRESS)) {
            return -1;
        }
        return aVarB.A();
    }

    public static boolean a(String str) {
        boolean z;
        b.a();
        com.mintegral.msdk.b.a aVarB = b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            b.a();
            aVarB = b.b();
        }
        int iJ = aVarB.j();
        if (iJ == 0) {
            z = c(str) == 1 && d(str) == 1;
        } else {
            z = iJ == 1 && d(str) == 1;
        }
        if (str.equals(MIntegralConstans.AUTHORITY_APPLIST) || str.equals(MIntegralConstans.AUTHORITY_APP_PROGRESS)) {
            return (c(str) == 1) && (d(str) != 0);
        }
        return z;
    }

    public static String c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MIntegralConstans.AUTHORITY_GENERAL_DATA, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GENERAL_DATA));
            jSONObject.put(MIntegralConstans.AUTHORITY_DEVICE_ID, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_DEVICE_ID));
            jSONObject.put(MIntegralConstans.AUTHORITY_GPS, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_GPS));
            jSONObject.put(MIntegralConstans.AUTHORITYIMEIMAC, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITYIMEIMAC));
            jSONObject.put(MIntegralConstans.AUTHORITY_ANDROID_ID, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_ANDROID_ID));
            jSONObject.put(MIntegralConstans.AUTHORITY_APPLIST, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APPLIST));
            jSONObject.put(MIntegralConstans.AUTHORITY_APP_DOWNLOAD, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_DOWNLOAD));
            jSONObject.put(MIntegralConstans.AUTHORITY_APP_PROGRESS, com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.AUTHORITY_APP_PROGRESS));
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public final void b(String str) {
        try {
            if (this.d != null && str != null) {
                JSONObject jSONObject = new JSONObject(str);
                this.d.b(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_GENERAL_DATA)));
                this.d.c(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_DEVICE_ID)));
                this.d.d(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_GPS)));
                this.d.e(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITYIMEIMAC)));
                this.d.f(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_ANDROID_ID)));
                this.d.g(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_APPLIST)));
                this.d.h(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_APP_DOWNLOAD)));
                this.d.i(Integer.parseInt(jSONObject.getString(MIntegralConstans.AUTHORITY_APP_PROGRESS)));
                if (this.d != null) {
                    this.b.onAuthorityInfoBean(this.d);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final String d() {
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.a.size()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("keyname", String.valueOf(this.a.get(i2)));
                    jSONObject.put("client_status", c(this.a.get(i2)));
                    jSONObject.put("server_status", d(this.a.get(i2)));
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                i = i2 + 1;
            } else {
                return jSONArray.toString();
            }
        }
    }
}
