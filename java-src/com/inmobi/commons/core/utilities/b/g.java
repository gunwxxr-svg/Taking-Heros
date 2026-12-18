package com.inmobi.commons.core.utilities.b;

import android.location.Location;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: PublisherProvidedUserInfoDao.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private static int a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static int h;
    private static String i;
    private static String j;
    private static String k;
    private static String l;
    private static Location m;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b/g;-><clinit>()V");
            safedk_g_clinit_a76beb4bc765209ad02007ce3cb27b3b();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_a76beb4bc765209ad02007ce3cb27b3b() {
        a = Integer.MIN_VALUE;
        h = Integer.MIN_VALUE;
    }

    public static String a() {
        return com.inmobi.commons.core.d.c.a("user_info_store");
    }

    public static void b() {
        a(a);
        a(b);
        b(c);
        c(d);
        d(e);
        e(f);
        f(g);
        b(h);
        g(i);
        h(j);
        i(k);
        j(l);
        a(m);
    }

    public static void a(int i2) {
        if (com.inmobi.commons.a.a.a() && i2 != Integer.MIN_VALUE) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_age", i2);
        } else {
            a = i2;
        }
    }

    public static void a(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_age_group", str);
        } else {
            b = str;
        }
    }

    public static void b(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_area_code", str);
        } else {
            c = str;
        }
    }

    public static void c(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_post_code", str);
        } else {
            d = str;
        }
    }

    public static void d(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_city_code", str);
        } else {
            e = str;
        }
    }

    public static void e(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_state_code", str);
        } else {
            f = str;
        }
    }

    public static void f(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_country_code", str);
        } else {
            g = str;
        }
    }

    public static void b(int i2) {
        if (com.inmobi.commons.a.a.a() && i2 != Integer.MIN_VALUE) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_yob", i2);
        } else {
            h = i2;
        }
    }

    public static void g(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_gender", str);
        } else {
            i = str;
        }
    }

    public static void h(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_education", str);
        } else {
            j = str;
        }
    }

    public static void i(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_language", str);
        } else {
            k = str;
        }
    }

    public static void j(String str) {
        if (com.inmobi.commons.a.a.a() && str != null) {
            com.inmobi.commons.core.d.c.b("user_info_store").a("user_interest", str);
        } else {
            l = str;
        }
    }

    public static Location c() {
        if (m != null) {
            return m;
        }
        String strC = com.inmobi.commons.core.d.c.b("user_info_store").c("user_location");
        if (strC == null) {
            return null;
        }
        Location location = new Location("");
        try {
            String[] strArrSplit = strC.split(",");
            location.setLatitude(Double.parseDouble(strArrSplit[0]));
            location.setLongitude(Double.parseDouble(strArrSplit[1]));
            location.setAccuracy(Float.parseFloat(strArrSplit[2]));
            location.setTime(Long.parseLong(strArrSplit[3]));
        } catch (ArrayIndexOutOfBoundsException e2) {
            location = null;
        } catch (NumberFormatException e3) {
            location = null;
        }
        return location;
    }

    public static void a(Location location) {
        if (!com.inmobi.commons.a.a.a() || location == null) {
            m = location;
            return;
        }
        com.inmobi.commons.core.d.c.b("user_info_store").a("user_location", location.getLatitude() + "," + location.getLongitude() + "," + ((int) location.getAccuracy()) + "," + location.getTime());
    }

    public static HashMap<String, String> d() {
        int iD;
        int iD2;
        String strC;
        String strC2;
        String strC3;
        String strTrim;
        String strC4;
        String strC5;
        String strC6;
        String strC7;
        String strC8;
        String strC9;
        String strC10;
        HashMap<String, String> map = new HashMap<>();
        if (a != Integer.MIN_VALUE) {
            iD = a;
        } else {
            iD = com.inmobi.commons.core.d.c.b("user_info_store").d("user_age");
        }
        if (iD != Integer.MIN_VALUE && iD > 0) {
            map.put("u-age", String.valueOf(iD));
        }
        if (h != Integer.MIN_VALUE) {
            iD2 = h;
        } else {
            iD2 = com.inmobi.commons.core.d.c.b("user_info_store").d("user_yob");
        }
        if (iD2 != Integer.MIN_VALUE && iD2 > 0) {
            map.put("u-yearofbirth", String.valueOf(iD2));
        }
        if (e != null) {
            strC = e;
        } else {
            strC = com.inmobi.commons.core.d.c.b("user_info_store").c("user_city_code");
        }
        if (f != null) {
            strC2 = f;
        } else {
            strC2 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_state_code");
        }
        if (g != null) {
            strC3 = g;
        } else {
            strC3 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_country_code");
        }
        if (strC == null || strC.trim().length() == 0) {
            strTrim = "";
        } else {
            strTrim = strC.trim();
        }
        if (strC2 != null && strC2.trim().length() != 0) {
            strTrim = strTrim + "-" + strC2.trim();
        }
        if (strC3 != null && strC3.trim().length() != 0) {
            strTrim = strTrim + "-" + strC3.trim();
        }
        if (strTrim != null && strTrim.trim().length() != 0) {
            map.put("u-location", strTrim);
        }
        if (b != null) {
            strC4 = b;
        } else {
            strC4 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_age_group");
        }
        if (strC4 != null) {
            map.put("u-agegroup", strC4.toString().toLowerCase(Locale.ENGLISH));
        }
        if (c != null) {
            strC5 = c;
        } else {
            strC5 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_area_code");
        }
        if (strC5 != null) {
            map.put("u-areacode", strC5);
        }
        if (d != null) {
            strC6 = d;
        } else {
            strC6 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_post_code");
        }
        if (strC6 != null) {
            map.put("u-postalcode", strC6);
        }
        if (i != null) {
            strC7 = i;
        } else {
            strC7 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_gender");
        }
        if (strC7 != null) {
            map.put("u-gender", strC7);
        }
        if (j != null) {
            strC8 = j;
        } else {
            strC8 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_education");
        }
        if (strC8 != null) {
            map.put("u-education", strC8);
        }
        if (k != null) {
            strC9 = k;
        } else {
            strC9 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_language");
        }
        if (strC9 != null) {
            map.put("u-language", strC9);
        }
        if (l != null) {
            strC10 = l;
        } else {
            strC10 = com.inmobi.commons.core.d.c.b("user_info_store").c("user_interest");
        }
        if (strC10 != null) {
            map.put("u-interests", strC10);
        }
        return map;
    }
}
