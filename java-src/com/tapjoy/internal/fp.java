package com.tapjoy.internal;

import android.app.Activity;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class fp {
    public static void a(Activity activity) {
        gb gbVarA = gb.a();
        if (!fy.a(activity, "onActivityStart: The given activity was null")) {
            return;
        }
        fy.c("onActivityStart");
        d.a(activity.getApplication());
        d.b(activity);
        if (!gbVarA.b("onActivityStart") || !gbVarA.e()) {
            return;
        }
        fv.b(activity);
    }

    public static void b(Activity activity) {
        gb gbVarA = gb.a();
        if (!fy.a(activity, "onActivityStop: The given activity was null")) {
            return;
        }
        fy.c("onActivityStop");
        d.c(activity);
        if (!gbVarA.b("onActivityStop") || d.b()) {
            return;
        }
        gbVarA.h.a();
    }

    public static void a() {
        gb gbVarA = gb.a();
        if (!gbVarA.b("startSession") || !gbVarA.e()) {
            return;
        }
        fv.b(null);
    }

    public static void b() {
        gb gbVarA = gb.a();
        if (!gbVarA.b("endSession")) {
            return;
        }
        gbVarA.h.a();
    }

    public static void a(String str, String str2, String str3, String str4, long j) {
        gb gbVarA = gb.a();
        if (!gbVarA.c("trackEvent") || !fy.a(str2, "trackEvent: name was null")) {
            return;
        }
        LinkedHashMap linkedHashMapB = null;
        if (j != 0) {
            linkedHashMapB = cx.b();
            linkedHashMapB.put("value", Long.valueOf(j));
        }
        gbVarA.g.a(str, str2, str3, str4, linkedHashMapB);
        fy.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2, String str7, long j3) {
        gb gbVarA = gb.a();
        if (!gbVarA.c("trackEvent") || !fy.a(str2, "trackEvent: name was null")) {
            return;
        }
        LinkedHashMap linkedHashMapB = cx.b();
        if (str5 != null && j != 0) {
            linkedHashMapB.put(str5, Long.valueOf(j));
        }
        if (str6 != null && j2 != 0) {
            linkedHashMapB.put(str6, Long.valueOf(j2));
        }
        if (str7 != null && j3 != 0) {
            linkedHashMapB.put(str7, Long.valueOf(j3));
        }
        if (linkedHashMapB.isEmpty()) {
            linkedHashMapB = null;
        }
        gbVarA.g.a(str, str2, str3, str4, linkedHashMapB);
        fy.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
    }

    public static void a(String str, String str2, String str3, String str4) {
        gb gbVarA = gb.a();
        if (gbVarA.b("trackPurchase")) {
            try {
                g gVar = new g(str);
                String strB = fw.b(gVar.a);
                String strB2 = fw.b(gVar.f);
                if (strB == null || strB2 == null) {
                    fy.a("trackPurchase", "skuDetails", "insufficient fields");
                    return;
                }
                if (strB2.length() != 3) {
                    fy.a("trackPurchase", "skuDetails", "invalid currency code");
                    return;
                }
                String strB3 = fw.b(str2);
                String strB4 = fw.b(str3);
                if (strB3 != null) {
                    if (strB4 != null) {
                        try {
                            h hVar = new h(strB3);
                            if (ct.c(hVar.a) || ct.c(hVar.b) || ct.c(hVar.c) || hVar.d == 0) {
                                fy.a("trackPurchase", "purchaseData", "insufficient fields");
                            }
                        } catch (IOException e) {
                            fy.a("trackPurchase", "purchaseData", "invalid PurchaseData JSON");
                        }
                    } else {
                        fy.a("trackPurchase", "dataSignature", "is null, skipping purchase validation");
                    }
                } else if (strB4 != null) {
                    fy.a("trackPurchase", "purchaseData", "is null. skipping purchase validation");
                }
                gbVarA.g.a(strB, strB2.toUpperCase(Locale.US), gVar.g / 1000000.0d, strB3, strB4, fw.b(str4));
                if (strB3 != null && strB4 != null) {
                    fy.a("trackPurchase with purchaseData called");
                } else {
                    fy.a("trackPurchase without purchaseData called");
                }
            } catch (IOException e2) {
                fy.a("trackPurchase", "skuDetails", "invalid SkuDetails JSON");
            }
        }
    }
}
