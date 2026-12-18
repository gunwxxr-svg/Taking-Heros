package com.mintegral.msdk.b;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.plus.PlusShare;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.p;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.k;
import com.mintegral.msdk.base.entity.l;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.s;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final String a = null;
    private static b b;
    private static HashMap<String, d> c;
    private static a d;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/b/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/b/b;-><clinit>()V");
            safedk_b_clinit_d48bb1adae75059f93d2cea66a578148();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/b/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_d48bb1adae75059f93d2cea66a578148() {
        a = b.class.getSimpleName();
        b = null;
        c = new HashMap<>();
        d = null;
    }

    private b() {
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b();
                }
            }
        }
        return b;
    }

    public static boolean a(String str) {
        a aVarB = b(str);
        if (aVarB != null) {
            long jAG = aVarB.aG() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAK = aVarB.aK() + jAG;
            if (jAK > jCurrentTimeMillis) {
                h.b(a, "app setting nexttime is not ready  [settingNextRequestTime= " + jAK + " currentTime = " + jCurrentTimeMillis + Constants.RequestParameters.RIGHT_BRACKETS);
                return false;
            }
        }
        h.b(a, "app setting timeout or not exists");
        return true;
    }

    public static boolean a(String str, int i, String str2) {
        a aVarB;
        try {
            a aVarB2 = b(str);
            if (aVarB2 == null) {
                a();
                aVarB = b();
            } else {
                aVarB = aVarB2;
            }
            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
            String str3 = str + "_" + i + "_" + str2;
            long jLongValue = ((Long) s.b(contextI, str3, 0L)).longValue();
            long jAk = aVarB.ak() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jLongValue + jAk > jCurrentTimeMillis) {
                return false;
            }
            s.a(contextI, str3, Long.valueOf(jCurrentTimeMillis));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static long a(String str, String str2) {
        String str3;
        List<String> listB;
        String str4 = "wall_style_" + str + "_" + str2;
        if (TextUtils.isEmpty(str2) && (listB = com.mintegral.msdk.base.a.a.a.a().b()) != null && listB.size() > 0) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= listB.size()) {
                    str3 = str4;
                    break;
                }
                str3 = listB.get(i2);
                if (str3.contains(str4.replace("null", ""))) {
                    break;
                }
                i = i2 + 1;
            }
        } else {
            str3 = str4;
            break;
        }
        String strA = com.mintegral.msdk.base.a.a.a.a().a(str3);
        try {
            if (!TextUtils.isEmpty(strA)) {
                long jOptLong = new JSONObject(strA).optLong("current_time");
                h.b(a, "lastGetTime" + jOptLong);
                return jOptLong;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return 0L;
    }

    public static void b(String str, String str2) {
        boolean z;
        com.mintegral.msdk.base.a.a.a.a().a(str, str2);
        a aVarF = a.f(str2);
        d = aVarF;
        if (aVarF != null) {
            try {
                if (aVarF.I() > 0) {
                    if (aVarF.M() != null && aVarF.M().size() > 0) {
                        if (aVarF.N() == 1) {
                            List<k> listA = p.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).a(aVarF.M().size());
                            ArrayList arrayList = new ArrayList();
                            if (listA != null && listA.size() > 0) {
                                int i = 0;
                                boolean z2 = false;
                                while (i < aVarF.M().size()) {
                                    if (listA.size() >= i + 1) {
                                        k kVar = listA.get(i);
                                        CampaignEx campaignEx = aVarF.M().get(i);
                                        campaignEx.setPackageName(kVar.a());
                                        campaignEx.setIex(1);
                                        campaignEx.setTs(kVar.c());
                                        String str3 = null;
                                        switch (kVar.b()) {
                                            case 1:
                                                str3 = "im";
                                                break;
                                            case 2:
                                                str3 = "if";
                                                break;
                                            case 3:
                                                str3 = "is";
                                                break;
                                        }
                                        campaignEx.setLabel(str3);
                                        campaignEx.setPkgSource(kVar.d());
                                        arrayList.add(campaignEx);
                                        kVar.a(0);
                                        z = true;
                                    } else {
                                        CampaignEx campaignEx2 = aVarF.M().get(i);
                                        campaignEx2.setIex(0);
                                        campaignEx2.setTs(0L);
                                        campaignEx2.setLabel("im");
                                        arrayList.add(campaignEx2);
                                        z = z2;
                                    }
                                    i++;
                                    z2 = z;
                                }
                                if (z2) {
                                    a(arrayList, 1);
                                    p.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).a(listA);
                                    return;
                                } else {
                                    a(arrayList, 0);
                                    return;
                                }
                            }
                            a(aVarF.M(), 0);
                            return;
                        }
                        a(aVarF.M(), 0);
                        return;
                    }
                    return;
                }
                com.mintegral.msdk.base.b.s.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).d();
            } catch (Exception e) {
                if (MIntegralConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static l a(List<CampaignEx> list, int i) {
        l lVar = new l();
        try {
            lVar.b(b(list, i));
            lVar.a(String.valueOf(i));
            if (com.mintegral.msdk.base.b.s.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).c() > 500) {
                com.mintegral.msdk.base.b.s.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).b("0");
            }
            com.mintegral.msdk.base.b.s.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).a(lVar);
        } catch (Exception e) {
        }
        return lVar;
    }

    private static String b(List<CampaignEx> list, int i) {
        String str = "key=2000041&iex=" + i + "&cal=";
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<CampaignEx> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(a(it.next()));
            }
            return str + com.mintegral.msdk.base.utils.a.b(jSONArray.toString());
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
            return str;
        }
    }

    private static JSONObject a(CampaignEx campaignEx) {
        JSONObject jSONObject;
        if (campaignEx == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("campaignid", campaignEx.getId());
                jSONObject.put("packageName", campaignEx.getPackageName());
                jSONObject.put("title", campaignEx.getAppName());
                jSONObject.put("cta", campaignEx.getAdCall());
                jSONObject.put(CampaignEx.JSON_KEY_DESC, campaignEx.getAppDesc());
                jSONObject.put("image_url", campaignEx.getImageUrl());
                jSONObject.put(CampaignEx.JSON_KEY_IMPRESSION_URL, campaignEx.getImpressionURL());
                jSONObject.put(CampaignEx.JSON_KEY_ST_IEX, campaignEx.getIex());
                jSONObject.put(CampaignEx.JSON_KEY_ST_TS, campaignEx.getTs());
                jSONObject.put(PlusShare.KEY_CALL_TO_ACTION_LABEL, campaignEx.getLabel());
                jSONObject.put("pkg_source", campaignEx.getPkgSource());
                return jSONObject;
            } catch (Exception e) {
                e = e;
                if (MIntegralConstans.DEBUG) {
                    e.printStackTrace();
                    return jSONObject;
                }
                return jSONObject;
            }
        } catch (Exception e2) {
            e = e2;
            jSONObject = null;
        }
    }

    public static a b(String str) {
        if (d == null) {
            try {
                d = a.f(com.mintegral.msdk.base.a.a.a.a().a(str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return d;
    }

    public static void a(Context context, String str) {
        try {
            Map<String, ?> all = context.getSharedPreferences("mintegral", 0).getAll();
            for (String str2 : all.keySet()) {
                if (str2.startsWith(str + "_")) {
                    c.put(str2, d.a((String) all.get(str2)));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static d c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = com.mintegral.msdk.base.controller.a.d().k();
        }
        String str3 = str + "_" + str2;
        d dVarA = null;
        if (c.containsKey(str3)) {
            return c.get(str3);
        }
        try {
            dVarA = d.a(com.mintegral.msdk.base.a.a.a.a().a(str3));
            c.put(str3, dVarA);
            return dVarA;
        } catch (Exception e) {
            e.printStackTrace();
            return dVarA;
        }
    }

    public static void a(String str, String str2, String str3) {
        String str4 = str + "_" + str2;
        com.mintegral.msdk.base.a.a.a.a().a(str4, str3);
        c.put(str4, d.a(str3));
    }

    public static a b() {
        a aVar = new a();
        aVar.e(Values.COUNTRY);
        aVar.aD();
        aVar.aF();
        aVar.aI();
        aVar.aL();
        aVar.aN();
        aVar.aA();
        aVar.aC();
        aVar.ay();
        aVar.av();
        aVar.af();
        aVar.ar();
        aVar.at();
        aVar.ab();
        aVar.ad();
        aVar.d("正在下载中,请稍后...");
        aVar.b("mintegral");
        aVar.r();
        aVar.al();
        aVar.Z();
        aVar.V();
        aVar.R();
        aVar.T();
        aVar.ap();
        aVar.ah();
        aVar.u();
        aVar.O();
        aVar.J();
        aVar.L();
        aVar.aj();
        aVar.w();
        aVar.y();
        aVar.B();
        aVar.c("pid");
        aVar.D();
        aVar.F();
        aVar.H();
        aVar.an();
        aVar.g();
        aVar.i();
        aVar.k();
        aVar.m();
        aVar.p();
        aVar.a(com.mintegral.msdk.b.a.a.a);
        aVar.d();
        aVar.b();
        return aVar;
    }
}
