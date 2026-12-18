package com.appnext.base.b;

import android.text.TextUtils;
import java.util.Date;
import java.util.List;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static boolean c(com.appnext.base.a.b.c cVar) {
        if (cVar == null) {
            return false;
        }
        int i = i.cE().getInt(cVar.getKey() + i.ka, 0);
        try {
            return i >= Integer.parseInt(cVar.bd()) || i == 0;
        } catch (NumberFormatException e) {
            com.appnext.base.b.a(e);
            return true;
        }
    }

    private static List<com.appnext.base.a.b.b> ar(String str) {
        try {
            return com.appnext.base.a.a.aM().aP().ae(str);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    public static boolean as(String str) {
        List<com.appnext.base.a.b.b> listAr = ar(str);
        return listAr == null || listAr.size() == 0;
    }

    public static JSONObject a(String str, Date date, c.a aVar) {
        String strAC = h.cD().aC(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", k.b(strAC, aVar));
            jSONObject.put(SchemaSymbols.ATTVAL_DATE, k.a(date));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public static String a(List<com.appnext.base.a.b.b> list, c.a aVar) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (com.appnext.base.a.b.b bVar : list) {
                if (bVar.aY() == null || bVar.aY().isEmpty()) {
                    return "";
                }
                jSONArray.put(a(bVar.aY(), bVar.aZ(), aVar));
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
        return jSONArray.toString();
    }

    public static void at(String str) {
        if (str != null) {
            i.cE().putInt(str + i.ka, 0);
        }
    }

    public static void au(String str) {
        i.cE().putLong(str + i.jY, System.currentTimeMillis());
        String str2 = str + i.ka;
        i.cE().putInt(str2, i.cE().getInt(str2, 0) + 1);
    }

    public static JSONArray a(List<com.appnext.base.a.b.b> list, boolean z) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (com.appnext.base.a.b.b bVar : list) {
                String strAY = bVar.aY();
                if (!strAY.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.appnext.base.a.c.d.gD, bVar.aX());
                    jSONObject.put("type", bVar.getType());
                    if (z) {
                        strAY = h.cD().aB(strAY);
                    }
                    jSONObject.put(com.appnext.base.a.c.d.gE, strAY);
                    jSONObject.put(com.appnext.base.a.c.d.gG, bVar.getDataType());
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            return null;
        }
    }

    public static long c(String str, String str2, c.a aVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1L;
        }
        try {
            return com.appnext.base.a.a.aM().aP().a(new com.appnext.base.a.b.b(str, str2, aVar.getType()));
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return -1L;
        }
    }

    public static long c(JSONArray jSONArray) {
        if (jSONArray == null) {
            return -1L;
        }
        try {
            return com.appnext.base.a.a.aM().aP().a(jSONArray);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return -1L;
        }
    }

    public static boolean a(String str, Map<String, String> map) {
        return k.b(str, map);
    }
}
