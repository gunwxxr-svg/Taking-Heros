package com.appnext.appnextsdk.API;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import com.appnext.core.AbstractC0332r;
import com.appnext.core.Ad;
import com.appnext.core.g;
import com.appnext.core.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.springframework.util.ClassUtils;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.appnext.core.c {
    private static b fo;
    private final int dL = 50;

    private b() {
    }

    public static b aC() {
        if (fo == null) {
            fo = new b();
        }
        return fo;
    }

    @Override // com.appnext.core.c
    protected String a(Context context, Ad ad, String str, ArrayList<Pair<String, String>> arrayList) {
        return com.appnext.a.a.f + "/offerWallApi.aspx?ext=t&type=json&igroup=sdk&m=1&osid=100&auid=" + ad.getAUID() + "&pimp=1&id=" + str + "&cnt=50&vid=" + ad.getVID() + "&tid=" + ad.getTID() + "&cat=" + ((AppnextAdRequest) ((Native) ad).getAdRequest()).getCategory() + "&pbk=" + ((AppnextAdRequest) ((Native) ad).getAdRequest()).getPostback() + "&vidmin=" + ((AppnextAdRequest) ((Native) ad).getAdRequest()).getMinVideoLength() + "&vidmax=" + ((AppnextAdRequest) ((Native) ad).getAdRequest()).getMaxVideoLength() + "&did=" + g.c(context, false) + "&devn=" + g.da() + "&dosv=" + Build.VERSION.SDK_INT + "&dct=" + g.aO(g.x(context)) + "&packageId=" + context.getPackageName() + "&lang=" + g.cB() + "&dcc=" + g.y(context) + "&rnd=" + new Random().nextInt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Context context, Ad ad, String str, com.appnext.core.c.a aVar, AppnextAdRequest appnextAdRequest) {
        ((Native) ad).setAdRequest(new AppnextAdRequest(appnextAdRequest));
        if (a(ad) && aVar != null) {
            a(ad, (ArrayList<com.appnext.core.AppnextAd>) cR().get(ad).cQ());
        }
        a(context, ad, str, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.appnext.core.c
    protected void a(Context context, Ad ad, com.appnext.core.a aVar) throws Exception {
        a(ad, (ArrayList<com.appnext.core.AppnextAd>) aVar.cQ());
    }

    @Override // com.appnext.core.c
    protected boolean a(Context context, i iVar) {
        AppnextAd appnextAd = new AppnextAd((com.appnext.core.AppnextAd) iVar);
        if (!a(context, appnextAd)) {
            return false;
        }
        if (appnextAd.getCampaignGoal().equals("new") && g.h(context, appnextAd.getAdPackage())) {
            return false;
        }
        return !appnextAd.getCampaignGoal().equals("existing") || g.h(context, appnextAd.getAdPackage());
    }

    @Override // com.appnext.core.c
    protected void a(Ad ad, String str, String str2) {
    }

    @Override // com.appnext.core.c
    protected boolean a(Ad ad) {
        return cR() != null && cR().containsKey(ad) && cR().get(ad).cP().longValue() + i(ad) > System.currentTimeMillis() && cR().get(ad).getState() == 2 && cR().get(ad).cQ() != null;
    }

    @Override // com.appnext.core.c
    protected boolean a(Context context, Ad ad, ArrayList<?> arrayList) {
        Iterator<?> it = arrayList.iterator();
        while (it.hasNext()) {
            com.appnext.core.AppnextAd appnextAd = (com.appnext.core.AppnextAd) it.next();
            if (!U(appnextAd.getBannerID()) && a(context, appnextAd)) {
                g.X("not shown " + appnextAd.getBannerID());
                return true;
            }
        }
        return false;
    }

    @Override // com.appnext.core.c
    protected <T> void a(String str, Ad ad, T t) {
    }

    @Override // com.appnext.core.c
    protected AbstractC0332r d(Ad ad) {
        return c.aD();
    }

    private void a(Ad ad, ArrayList<com.appnext.core.AppnextAd> arrayList) {
        ArrayList<?> arrayList2 = new ArrayList<>();
        for (com.appnext.core.AppnextAd appnextAd : arrayList) {
            if (!U(appnextAd.getBannerID())) {
                arrayList2.add(new AppnextAd(appnextAd));
            }
        }
        if (arrayList2.size() != 0) {
            for (a.C0011a c0011a : a.ay().f(arrayList)) {
                for (com.appnext.core.AppnextAd appnextAd2 : arrayList) {
                    if (c0011a.banner.equals(appnextAd2.getBannerID())) {
                        arrayList2.add(new AppnextAd(appnextAd2));
                    }
                }
            }
            cR().get(ad).a(arrayList2, false);
        }
    }

    private boolean a(Context context, AppnextAd appnextAd) {
        if (appnextAd.getCptList().equals("") || appnextAd.getCptList().equals(ClassUtils.ARRAY_SUFFIX)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(appnextAd.getCptList());
            for (int i = 0; i < jSONArray.length(); i++) {
                if (g.h(context, jSONArray.getString(i))) {
                    return true;
                }
            }
            return false;
        } catch (JSONException e) {
            g.c(e);
            return true;
        }
    }

    protected boolean U(String str) {
        return a.ay().S(str);
    }

    @Override // com.appnext.core.c
    protected void V(String str) {
        a.ay().az();
    }

    protected void W(String str) {
        a.ay().R(str);
    }
}
