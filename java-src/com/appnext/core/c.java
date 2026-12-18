package com.appnext.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    private static int kG;
    private final HashMap<Ad, com.appnext.core.a> kH = new HashMap<>();

    public interface a {
        <T> void a(T t);

        void error(String str);
    }

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/c;-><clinit>()V");
            safedk_c_clinit_7e52961464c45e90bfd5a95533b3f3d3();
            startTimeStats.stopMeasure("Lcom/appnext/core/c;-><clinit>()V");
        }
    }

    protected abstract String a(Context context, Ad ad, String str, ArrayList<Pair<String, String>> arrayList);

    protected abstract void a(Context context, Ad ad, com.appnext.core.a aVar) throws Exception;

    protected abstract void a(Ad ad, String str, String str2);

    protected abstract <T> void a(String str, Ad ad, T t);

    protected abstract boolean a(Context context, Ad ad, ArrayList<?> arrayList);

    protected abstract boolean a(Context context, i iVar);

    protected abstract AbstractC0332r d(Ad ad);

    static void safedk_c_clinit_7e52961464c45e90bfd5a95533b3f3d3() {
        kG = 200;
    }

    public void a(Context context, Ad ad, String str, a aVar) {
        a(context, ad, str, aVar, true);
    }

    public void a(final Context context, final Ad ad, final String str, final a aVar, final boolean z) {
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (c.this.a(ad) || (c.this.b(ad) && c.this.c(ad))) {
                        c.this.a(context, ad, c.this.j(ad));
                    }
                } catch (Throwable th) {
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (c.this.a(ad) || (c.this.b(ad) && c.this.c(ad))) {
                                ArrayList<?> arrayListCQ = ((com.appnext.core.a) c.this.kH.get(ad)).cQ();
                                if (arrayListCQ.size() == 0) {
                                    aVar.error(AppnextError.NO_ADS);
                                    return;
                                } else {
                                    if (c.this.a(context, ad, arrayListCQ)) {
                                        if (aVar != null) {
                                            aVar.a(arrayListCQ);
                                            return;
                                        }
                                        return;
                                    }
                                    c.this.V(str);
                                }
                            }
                        } catch (Throwable th2) {
                            if (aVar != null) {
                                aVar.error(AppnextError.NO_ADS);
                            }
                        }
                        try {
                            if (!g.cZ().equals("")) {
                                c.this.b(context, ad, str, aVar, z);
                            } else {
                                g.v(context);
                                c.this.b(context, ad, str, aVar, z);
                            }
                        } catch (Throwable th3) {
                            if (aVar != null) {
                                aVar.error(AppnextError.NO_ADS);
                            }
                        }
                    }
                });
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final Context context, final Ad ad, final String str, final a aVar, final boolean z) {
        AppNextThreadBridge.threadStart(new Thread() { // from class: com.appnext.core.c.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                try {
                    ad.setSessionId(g.A(context));
                } catch (Throwable th) {
                }
                try {
                    synchronized (c.this.kH) {
                        if (c.this.kH.containsKey(ad) && ((com.appnext.core.a) c.this.kH.get(ad)).getState() == 1) {
                            if (aVar != null) {
                                ((com.appnext.core.a) c.this.kH.get(ad)).a(aVar);
                            }
                            return;
                        }
                        g.X("start loading ads");
                        com.appnext.core.a aVar2 = new com.appnext.core.a();
                        aVar2.a(aVar);
                        aVar2.setPlacementID(str);
                        aVar2.setState(1);
                        if (c.this.kH.containsKey(ad)) {
                            c.this.kH.remove(ad);
                        }
                        c.this.a(ad, aVar2);
                        try {
                            try {
                                try {
                                    ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
                                    String strA = c.this.a(context, ad, str, arrayList);
                                    g.X("AdsManager request url: " + strA);
                                    String strA2 = g.a(strA, arrayList, c.this.o());
                                    g.X(strA2);
                                    if (!strA2.equals("{}") && !c.this.h(strA2)) {
                                        try {
                                            ArrayList<? extends i> arrayListA = c.this.a(context, ad, strA2, c.kG);
                                            if (arrayListA == null) {
                                                c.this.a(AppnextError.NO_ADS, strA2, ad);
                                                return;
                                            }
                                            if (arrayListA.size() != 0) {
                                                ((com.appnext.core.a) c.this.kH.get(ad)).h(arrayListA);
                                                if (z) {
                                                    for (int i = 0; i < 3; i++) {
                                                        try {
                                                            c.this.a(context, ad, (com.appnext.core.a) c.this.kH.get(ad));
                                                            break;
                                                        } catch (Throwable th2) {
                                                            if (i == 2) {
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                }
                                                ((com.appnext.core.a) c.this.kH.get(ad)).setState(2);
                                                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.c.2.1
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        try {
                                                            ((com.appnext.core.a) c.this.kH.get(ad)).i(((com.appnext.core.a) c.this.kH.get(ad)).cQ());
                                                            c.this.a(str, ad, ((com.appnext.core.a) c.this.kH.get(ad)).cQ());
                                                        } catch (Throwable th3) {
                                                            c.this.b(AppnextError.INTERNAL_ERROR, ad);
                                                        }
                                                    }
                                                });
                                                g.X("finished loading ads");
                                                return;
                                            }
                                            c.this.b(AppnextError.NO_ADS, ad);
                                            return;
                                        } catch (Throwable th3) {
                                            g.c(th3);
                                            c.this.a(AppnextError.INTERNAL_ERROR, g.b(th3), ad);
                                            return;
                                        }
                                    }
                                    c.this.a(AppnextError.NO_ADS, strA2, ad);
                                } catch (Throwable th4) {
                                    g.c(th4);
                                    c.this.a(AppnextError.INTERNAL_ERROR, g.b(th4), ad);
                                }
                            } catch (UnknownHostException e) {
                                g.c(e);
                                c.this.a(AppnextError.CONNECTION_ERROR, g.b(e), ad, 0);
                            }
                        } catch (SocketTimeoutException e2) {
                            g.c(e2);
                            c.this.a(AppnextError.TIMEOUT, g.b(e2), ad, 0);
                        }
                    }
                } catch (Throwable th5) {
                    g.X("finished custom after load with error " + g.b(th5));
                    c.this.b(th5.getMessage(), ad);
                }
            }
        });
    }

    protected boolean a(Ad ad) {
        try {
            return b(ad) && c(ad);
        } catch (Throwable th) {
            g.c(th);
            return false;
        }
    }

    protected boolean b(Ad ad) {
        return (this.kH == null || !this.kH.containsKey(ad) || this.kH.get(ad) == null || this.kH.get(ad).getState() != 2 || this.kH.get(ad).cQ() == null) ? false : true;
    }

    protected boolean c(Ad ad) {
        if (i(ad) == 0) {
            if (this.kH != null && this.kH.containsKey(ad) && this.kH.get(ad).cQ().size() == 0) {
                return this.kH.get(ad).cP().longValue() + 60000 > System.currentTimeMillis();
            }
            return false;
        }
        return this.kH != null && this.kH.containsKey(ad) && this.kH.get(ad).cP().longValue() + i(ad) > System.currentTimeMillis();
    }

    protected long i(Ad ad) {
        try {
            return d(ad).get("_cachingRequest") == null ? a(ad, "ads_caching_time_minutes") * 60000 : 1000 * a(ad, "_cachingRequest");
        } catch (Throwable th) {
            return a(ad, "ads_caching_time_minutes") * 60000;
        }
    }

    protected int o() {
        return 8000;
    }

    private long a(Ad ad, String str) {
        return Long.valueOf(d(ad).get(str)).longValue();
    }

    public void c(Context context, Ad ad, String str) {
        if (this.kH.containsKey(ad)) {
            this.kH.remove(ad);
        }
        b(context, ad, str, null, true);
    }

    protected ArrayList<? extends i> a(final Context context, Ad ad, String str, int i) throws JSONException {
        ArrayList<AppnextAd> arrayList = new ArrayList<>();
        final StringBuilder sb = new StringBuilder();
        JSONArray jSONArray = new JSONObject(str).getJSONArray("apps");
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= jSONArray.length()) {
                break;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i3);
            g.X(jSONObject.toString());
            try {
                AppnextAd appnextAdA = (AppnextAd) g(jSONObject.toString());
                appnextAdA.setAdID(arrayList.size());
                appnextAdA.setPlacementID(ad.getPlacementID());
                if (a(context, appnextAdA)) {
                    AppnextAd appnextAdB = b(arrayList, appnextAdA);
                    if (appnextAdB != null) {
                        arrayList.remove(appnextAdB);
                        appnextAdA = a(appnextAdB, appnextAdA);
                    }
                    arrayList.add(appnextAdA);
                } else {
                    sb.append(appnextAdA.getBannerID()).append(",");
                }
                if (arrayList.size() == i) {
                    break;
                }
                i2 = i3 + 1;
            } catch (Throwable th) {
                g.c(th);
            }
        }
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.c.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String string = sb.toString();
                    if (string.length() != 0) {
                        HashMap map = new HashMap();
                        String strU = g.u(context);
                        if (!strU.equals("")) {
                            map.put("aid", strU);
                            map.put("bids", string.substring(0, string.length() - 1));
                            g.a("https://admin.appnext.com/AdminService.asmx/bns", (HashMap<String, String>) map);
                        }
                    }
                } catch (Throwable th2) {
                    g.c(th2);
                }
            }
        }));
        return arrayList;
    }

    private AppnextAd a(AppnextAd appnextAd, AppnextAd appnextAd2) {
        if (appnextAd.getRevenueType().equals(appnextAd2.getRevenueType())) {
            return Float.parseFloat(appnextAd.getRevenueRate()) < Float.parseFloat(appnextAd2.getRevenueRate()) ? appnextAd2 : appnextAd;
        }
        return appnextAd.getRevenueType().equals("cpc") ? appnextAd : appnextAd2;
    }

    private AppnextAd b(ArrayList<AppnextAd> arrayList, AppnextAd appnextAd) {
        for (AppnextAd appnextAd2 : arrayList) {
            if (appnextAd2.getAdPackage().equals(appnextAd.getAdPackage())) {
                return appnextAd2;
            }
        }
        return null;
    }

    protected boolean h(String str) {
        try {
            return new JSONObject(str).has("rnd");
        } catch (Throwable th) {
            return true;
        }
    }

    protected String d(ArrayList<AppnextAd> arrayList) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<AppnextAd> it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(new JSONObject(it.next().getAdJSON()));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apps", jSONArray);
            return jSONObject.toString().replace("\u2028", "\\u2028").replace("\u2029", "\\u2029");
        } catch (Throwable th) {
            return "";
        }
    }

    protected void b(String str, Ad ad) {
        a(str, "", ad);
    }

    protected void a(String str, String str2, Ad ad) {
        a(str, str2, ad, 2);
    }

    protected void a(final String str, final String str2, final Ad ad, final int i) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.c.4
            @Override // java.lang.Runnable
            public void run() {
                com.appnext.core.a aVar = (com.appnext.core.a) c.this.kH.get(ad);
                if (aVar != null) {
                    if (aVar.cQ() == null) {
                        aVar.h(new ArrayList<>());
                    } else {
                        aVar.h(aVar.cQ());
                    }
                    aVar.setState(i);
                    aVar.aH(str);
                    c.this.a(ad, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2, aVar.getPlacementID());
                }
            }
        });
    }

    protected com.appnext.core.a j(Ad ad) {
        return this.kH.get(ad);
    }

    protected HashMap<Ad, com.appnext.core.a> cR() {
        return this.kH;
    }

    protected void a(Ad ad, com.appnext.core.a aVar) {
        this.kH.put(ad, aVar);
    }

    public String d(AppnextAd appnextAd) {
        return appnextAd.getAdJSON();
    }

    public i g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            AppnextAd appnextAd = (AppnextAd) n.a((Class<?>) AppnextAd.class, jSONObject);
            if (appnextAd != null) {
                appnextAd.setAdJSON(jSONObject.toString());
                if (appnextAd.getStoreRating().equals("")) {
                    appnextAd.setStoreRating("0");
                    return appnextAd;
                }
                return appnextAd;
            }
            return appnextAd;
        } catch (Throwable th) {
            return null;
        }
    }

    protected boolean c(String str, String str2) {
        return l.dg().r(str, str2);
    }

    protected void V(String str) {
        l.dg().aR(str);
    }

    protected void a(String str, Ad ad) {
        l.dg().q(str, ad.getPlacementID());
    }
}
