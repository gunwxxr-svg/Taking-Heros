package com.mintegral.msdk.base.entity;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: VideoReportData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n {
    private String A;
    private String a;
    private int b;
    private String c;
    private int d;
    private int e;
    private int f;
    private String g;
    private String h;
    private int i;
    private String j;
    private int k;
    private int l;
    private int m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String z;

    public final String a() {
        return this.z;
    }

    public final void a(String str) {
        this.z = str;
    }

    public final String b() {
        return this.y;
    }

    public final void b(String str) {
        this.y = str;
    }

    public final String c() {
        return this.x;
    }

    public final String d() {
        return this.w;
    }

    public final String e() {
        return this.A;
    }

    public final void c(String str) {
        this.A = str;
    }

    public final String f() {
        return this.q;
    }

    public final void d(String str) {
        this.q = str;
    }

    public final void e(String str) {
        this.s = str;
    }

    public n() {
        this.m = 0;
    }

    public n(String str, int i, int i2, String str2, int i3, int i4, String str3) {
        this.m = 0;
        this.a = str;
        this.b = i;
        this.c = str3;
        this.f = i2;
        this.g = str2;
        this.l = i3;
        this.m = i4;
    }

    public n(String str, int i, String str2, String str3, String str4) {
        this.m = 0;
        this.a = str;
        this.c = str4;
        this.b = i;
        this.g = str2;
        this.h = str3;
    }

    public n(String str, int i, int i2, String str2, int i3, String str3, int i4, String str4) {
        this.m = 0;
        this.a = str;
        this.b = i;
        this.c = str4;
        this.f = i2;
        this.g = str2;
        this.i = i3;
        this.j = str3;
        this.k = i4;
    }

    public n(Context context, CampaignEx campaignEx, int i, String str, int i2, int i3) {
        this.m = 0;
        switch (i3) {
            case 1:
                this.a = "2000022";
                break;
            case 2:
                this.a = "2000025";
                break;
            case 3:
                this.a = "2000022";
                break;
        }
        this.b = com.mintegral.msdk.base.utils.c.n(context);
        this.c = com.mintegral.msdk.base.utils.c.a(context, this.b);
        this.f = campaignEx.getVideoLength();
        this.g = campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl();
        this.i = i;
        this.j = str;
        this.k = i2 == 0 ? campaignEx.getVideoSize() : i2;
    }

    public n(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        this.m = 0;
        this.a = str;
        this.t = str2;
        this.r = str3;
        this.u = str4;
        this.o = str5;
        this.p = str6;
        this.b = i;
        this.c = str7;
    }

    public n(String str) {
        this.m = 0;
        this.v = str;
    }

    public n(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.m = 0;
        this.a = str;
        this.i = i;
        this.j = str2;
        this.x = str3;
        this.p = str4;
        this.o = str5;
        this.h = str6;
        this.w = str7;
    }

    public final String g() {
        return this.n;
    }

    public final void f(String str) {
        this.n = str;
    }

    public final String h() {
        return this.o;
    }

    public final void g(String str) {
        this.o = str;
    }

    public final String i() {
        return this.p;
    }

    public final void h(String str) {
        this.p = str;
    }

    public final String j() {
        return this.a;
    }

    public final void i(String str) {
        this.a = str;
    }

    public final int k() {
        return this.e;
    }

    public final int l() {
        return this.f;
    }

    public final String m() {
        return this.g;
    }

    public final String n() {
        return this.h;
    }

    public final void j(String str) {
        this.h = str;
    }

    public final String o() {
        return this.j;
    }

    public final int p() {
        return this.k;
    }

    public final int q() {
        return this.b;
    }

    public final void a(int i) {
        this.b = i;
    }

    public final String r() {
        return this.c;
    }

    public final void k(String str) {
        this.c = str;
    }

    public final int s() {
        return this.d;
    }

    public final int t() {
        return this.i;
    }

    public final void b(int i) {
        this.i = i;
    }

    public static String a(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b + Constants.RequestParameters.AMPERSAND).append("network_str=" + nVar.c + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("video_url=" + nVar.y + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("offer_url=" + nVar.g).append("\n");
            } else {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("video_url=" + nVar.y + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("offer_url=" + nVar.g).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String b(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b + Constants.RequestParameters.AMPERSAND).append("network_str=" + nVar.c + Constants.RequestParameters.AMPERSAND).append("result=" + nVar.i + Constants.RequestParameters.AMPERSAND).append("duration=" + nVar.j + Constants.RequestParameters.AMPERSAND).append("video_size=" + nVar.k + Constants.RequestParameters.AMPERSAND).append("video_length=" + nVar.f + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("video_url=" + nVar.y + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("offer_url=" + nVar.g).append("\n");
            } else {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("result=" + nVar.i + Constants.RequestParameters.AMPERSAND).append("duration=" + nVar.j + Constants.RequestParameters.AMPERSAND).append("video_size=" + nVar.k + Constants.RequestParameters.AMPERSAND).append("video_length=" + nVar.f + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("video_url=" + nVar.y + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("offer_url=" + nVar.g).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String c(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("result=" + nVar.i + Constants.RequestParameters.AMPERSAND).append("duration=" + nVar.j + Constants.RequestParameters.AMPERSAND).append("endcard_url=" + nVar.x + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("ad_type=" + nVar.A + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("type=" + nVar.w).append("\n");
        }
        return stringBuffer.toString();
    }

    public static String d(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b + Constants.RequestParameters.AMPERSAND).append("result=" + nVar.i + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("template_url=" + nVar.q + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("\n");
            } else {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("result=" + nVar.i + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("template_url=" + nVar.q + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String e(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("image_url=" + nVar.z + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("\n");
            } else {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("cid=" + nVar.p + Constants.RequestParameters.AMPERSAND).append("image_url=" + nVar.z + Constants.RequestParameters.AMPERSAND).append("reason=" + nVar.h + Constants.RequestParameters.AMPERSAND).append("rid=" + nVar.n + Constants.RequestParameters.AMPERSAND).append("unit_id=" + nVar.o + Constants.RequestParameters.AMPERSAND).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String a(n nVar) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b + Constants.RequestParameters.AMPERSAND).append("network_str=" + nVar.c + Constants.RequestParameters.AMPERSAND).append("video_length=" + nVar.f + Constants.RequestParameters.AMPERSAND);
                stringBuffer.append("ctype=" + nVar.m + Constants.RequestParameters.AMPERSAND);
            } else {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("video_length=" + nVar.f + Constants.RequestParameters.AMPERSAND);
                stringBuffer.append("ctype=" + nVar.m + Constants.RequestParameters.AMPERSAND);
            }
            if (!TextUtils.isEmpty(nVar.g)) {
                stringBuffer.append("offer_url=" + URLEncoder.encode(nVar.g, AudienceNetworkActivity.WEBVIEW_ENCODING) + Constants.RequestParameters.AMPERSAND);
            }
            stringBuffer.append("time=" + nVar.l);
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(n nVar) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("error=" + com.mintegral.msdk.base.utils.l.d(nVar.s) + Constants.RequestParameters.AMPERSAND).append("template_url=" + com.mintegral.msdk.base.utils.l.d(nVar.q) + Constants.RequestParameters.AMPERSAND).append("unit_id=" + com.mintegral.msdk.base.utils.l.d(nVar.o) + Constants.RequestParameters.AMPERSAND).append("cid=" + com.mintegral.msdk.base.utils.l.d(nVar.p) + Constants.RequestParameters.AMPERSAND).append("network_str=" + nVar.c + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b);
            } else {
                stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("error=" + com.mintegral.msdk.base.utils.l.d(nVar.s) + Constants.RequestParameters.AMPERSAND).append("template_url=" + com.mintegral.msdk.base.utils.l.d(nVar.q) + Constants.RequestParameters.AMPERSAND).append("unit_id=" + com.mintegral.msdk.base.utils.l.d(nVar.o) + Constants.RequestParameters.AMPERSAND).append("cid=" + com.mintegral.msdk.base.utils.l.d(nVar.p) + Constants.RequestParameters.AMPERSAND);
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String c(n nVar) {
        if (nVar != null) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                    stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("event=" + com.mintegral.msdk.base.utils.l.d(nVar.t) + Constants.RequestParameters.AMPERSAND).append("template=" + com.mintegral.msdk.base.utils.l.d(nVar.r) + Constants.RequestParameters.AMPERSAND).append("layout=" + com.mintegral.msdk.base.utils.l.d(nVar.u) + Constants.RequestParameters.AMPERSAND).append("unit_id=" + com.mintegral.msdk.base.utils.l.d(nVar.o) + Constants.RequestParameters.AMPERSAND).append("cid=" + com.mintegral.msdk.base.utils.l.d(nVar.p) + Constants.RequestParameters.AMPERSAND).append("network_str=" + nVar.c + Constants.RequestParameters.AMPERSAND).append("network_type=" + nVar.b);
                } else {
                    stringBuffer.append("key=" + nVar.a + Constants.RequestParameters.AMPERSAND).append("event=" + com.mintegral.msdk.base.utils.l.d(nVar.t) + Constants.RequestParameters.AMPERSAND).append("template=" + com.mintegral.msdk.base.utils.l.d(nVar.r) + Constants.RequestParameters.AMPERSAND).append("layout=" + com.mintegral.msdk.base.utils.l.d(nVar.u) + Constants.RequestParameters.AMPERSAND).append("unit_id=" + com.mintegral.msdk.base.utils.l.d(nVar.o) + Constants.RequestParameters.AMPERSAND).append("cid=" + com.mintegral.msdk.base.utils.l.d(nVar.p) + Constants.RequestParameters.AMPERSAND);
                }
                return stringBuffer.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static String f(List<n> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator<n> it = list.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append(it.next().v).append("\n");
                    }
                    return stringBuffer.toString();
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c("VideoReportData", th.getMessage(), th);
            }
        }
        return null;
    }

    public final String toString() {
        return "RewardReportData [key=" + this.a + ", networkType=" + this.b + ", isCompleteView=" + this.d + ", watchedMillis=" + this.e + ", videoLength=" + this.f + ", offerUrl=" + this.g + ", reason=" + this.h + ", result=" + this.i + ", duration=" + this.j + ", videoSize=" + this.k + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
