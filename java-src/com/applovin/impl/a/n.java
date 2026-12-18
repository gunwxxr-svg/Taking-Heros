package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.gh;
import com.applovin.impl.sdk.gj;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdk;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class n {
    private static DateFormat a;
    private static Random b;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/n;-><clinit>()V");
            safedk_n_clinit_85c7ebb50a9f57ca6eec482dc7354802();
            startTimeStats.stopMeasure("Lcom/applovin/impl/a/n;-><clinit>()V");
        }
    }

    public static Uri a(String str, long j, Uri uri, h hVar, AppLovinSdk appLovinSdk) {
        if (!URLUtil.isValidUrl(str)) {
            appLovinSdk.getLogger().e("VastUtils", "Unable to replace macros in invalid URL string.");
            return null;
        }
        try {
            String strReplace = str.replace("[ERRORCODE]", Integer.toString(hVar.a()));
            if (j >= 0) {
                strReplace = strReplace.replace("[CONTENTPLAYHEAD]", a(j));
            }
            if (uri != null) {
                strReplace = strReplace.replace("[ASSETURI]", uri.toString());
            }
            return Uri.parse(strReplace.replace("[CACHEBUSTING]", a()).replace("[TIMESTAMP]", b()));
        } catch (Throwable th) {
            appLovinSdk.getLogger().e("VastUtils", "Unable to replace macros in URL string " + str, th);
            return null;
        }
    }

    public static h a(a aVar) {
        if (b(aVar) || c(aVar)) {
            return null;
        }
        return h.c;
    }

    private static String a() {
        return Integer.toString(10000000 + b.nextInt(89999999));
    }

    private static String a(long j) {
        return j > 0 ? String.format("%02d:%02d:%02d.000", Long.valueOf(TimeUnit.SECONDS.toHours(j)), Long.valueOf(TimeUnit.SECONDS.toMinutes(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % TimeUnit.MINUTES.toSeconds(1L))) : "00:00:00.000";
    }

    public static String a(g gVar) {
        gj gjVarC;
        if (gVar == null) {
            throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
        }
        List<gj> listB = gVar.b();
        int size = gVar.b().size();
        if (size <= 0 || (gjVarC = listB.get(size - 1).c(bj.fF)) == null) {
            return null;
        }
        return gjVarC.c();
    }

    public static String a(gj gjVar, String str, String str2) {
        gj gjVarB = gjVar.b(str);
        if (gjVarB == null) {
            return str2;
        }
        String strC = gjVarB.c();
        return gh.isValidString(strC) ? strC : str2;
    }

    private static Set<l> a(g gVar, AppLovinSdk appLovinSdk) {
        if (gVar == null) {
            return null;
        }
        List<gj> listB = gVar.b();
        Set<l> hashSet = new HashSet<>(listB.size());
        Iterator<gj> it = listB.iterator();
        while (true) {
            Set<l> set = hashSet;
            if (!it.hasNext()) {
                appLovinSdk.getLogger().d("VastUtils", "Retrieved " + set.size() + " top level error trackers: " + set);
                return set;
            }
            gj next = it.next();
            gj gjVarC = next.c(bj.fI);
            if (gjVarC == null) {
                gjVarC = next.c(bj.fH);
            }
            hashSet = gjVarC != null ? a(set, gjVarC.a("Error"), gVar, appLovinSdk) : a(set, next.a("Error"), gVar, appLovinSdk);
        }
    }

    private static Set<l> a(Set<l> set, List<gj> list, g gVar, AppLovinSdk appLovinSdk) {
        if (list != null) {
            Iterator<gj> it = list.iterator();
            while (it.hasNext()) {
                l lVarA = l.a(it.next(), gVar, appLovinSdk);
                if (lVarA != null) {
                    set.add(lVarA);
                }
            }
        }
        return set;
    }

    public static void a(g gVar, AppLovinAdLoadListener appLovinAdLoadListener, h hVar, int i, AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
        }
        gh.a(appLovinAdLoadListener, gVar.g(), i, appLovinSdkImpl);
        a(a(gVar, appLovinSdkImpl), hVar, appLovinSdkImpl);
    }

    public static void a(gj gjVar, Map<String, Set<l>> map, g gVar, AppLovinSdk appLovinSdk) {
        List<gj> listA;
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        }
        if (gjVar == null) {
            appLovinSdk.getLogger().e("VastUtils", "Unable to render event trackers; null node provided");
            return;
        }
        if (map == null) {
            appLovinSdk.getLogger().e("VastUtils", "Unable to render event trackers; null event trackers provided");
            return;
        }
        gj gjVarB = gjVar.b(bj.fO);
        if (gjVarB == null || (listA = gjVarB.a(bj.fP)) == null) {
            return;
        }
        for (gj gjVar2 : listA) {
            String str = gjVar2.b().get("event");
            if (gh.isValidString(str)) {
                l lVarA = l.a(gjVar2, gVar, appLovinSdk);
                if (lVarA != null) {
                    Set<l> set = map.get(str);
                    if (set != null) {
                        set.add(lVarA);
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(lVarA);
                        map.put(str, hashSet);
                    }
                }
            } else {
                appLovinSdk.getLogger().e("VastUtils", "Could not find event for tracking node = " + gjVar2);
            }
        }
    }

    public static void a(List<gj> list, Set<l> set, g gVar, AppLovinSdk appLovinSdk) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        }
        if (list == null) {
            appLovinSdk.getLogger().e("VastUtils", "Unable to render trackers; null nodes provided");
            return;
        }
        if (set == null) {
            appLovinSdk.getLogger().e("VastUtils", "Unable to render trackers; null trackers provided");
            return;
        }
        Iterator<gj> it = list.iterator();
        while (it.hasNext()) {
            l lVarA = l.a(it.next(), gVar, appLovinSdk);
            if (lVarA != null) {
                set.add(lVarA);
            }
        }
    }

    public static void a(Set<l> set, long j, Uri uri, h hVar, AppLovinSdkImpl appLovinSdkImpl) {
        if (appLovinSdkImpl == null) {
            throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        }
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator<l> it = set.iterator();
        while (it.hasNext()) {
            Uri uriA = a(it.next().b(), j, uri, hVar, appLovinSdkImpl);
            if (uriA != null) {
                appLovinSdkImpl.getPersistentPostbackManager().a(uriA.toString(), null, false);
            }
        }
    }

    public static void a(Set<l> set, h hVar, AppLovinSdkImpl appLovinSdkImpl) {
        a(set, -1L, (Uri) null, hVar, appLovinSdkImpl);
    }

    public static void a(Set<l> set, AppLovinSdkImpl appLovinSdkImpl) {
        a(set, -1L, (Uri) null, h.a, appLovinSdkImpl);
    }

    public static boolean a(gj gjVar) {
        if (gjVar == null) {
            throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
        }
        return gjVar.c(bj.fI) != null;
    }

    private static String b() {
        a.setTimeZone(TimeZone.getDefault());
        return a.format(new Date());
    }

    public static boolean b(a aVar) {
        o oVarA;
        List<r> listA;
        return (aVar == null || (oVarA = aVar.a()) == null || (listA = oVarA.a()) == null || listA.isEmpty()) ? false : true;
    }

    public static boolean b(gj gjVar) {
        if (gjVar == null) {
            throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
        }
        return gjVar.c(bj.fH) != null;
    }

    public static boolean c(a aVar) {
        f fVarE;
        i iVarB;
        if (aVar == null || (fVarE = aVar.e()) == null || (iVarB = fVarE.b()) == null) {
            return false;
        }
        return iVarB.b() != null || gh.isValidString(iVarB.c());
    }

    static void safedk_n_clinit_85c7ebb50a9f57ca6eec482dc7354802() {
        a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        b = new Random(System.currentTimeMillis());
    }
}
