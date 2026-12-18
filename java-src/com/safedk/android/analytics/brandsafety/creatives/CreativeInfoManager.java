package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.creatives.a.d;
import com.safedk.android.analytics.brandsafety.creatives.a.e;
import com.safedk.android.analytics.brandsafety.creatives.a.f;
import com.safedk.android.analytics.brandsafety.creatives.a.g;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.internal.SafeDKSource;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.SDKDependancy;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public class CreativeInfoManager {
    private static final String a = "CreativeInfoManager";
    private static final List<String> b = new ArrayList();
    private static TreeMap<String, a> adNetworkDiscoveries = new TreeMap<>();
    private static ConcurrentHashMap<String, c> c = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<Integer, c> d = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, c> e = new ConcurrentHashMap<>();
    private static ExecutorService f = Executors.newSingleThreadExecutor();

    private static void init() {
        adNetworkDiscoveries.put(com.safedk.android.utils.b.g, new com.safedk.android.analytics.brandsafety.creatives.a.a());
        adNetworkDiscoveries.put(com.safedk.android.utils.b.a, new com.safedk.android.analytics.brandsafety.creatives.a.b());
        adNetworkDiscoveries.put("com.facebook.ads", new com.safedk.android.analytics.brandsafety.creatives.a.c());
        adNetworkDiscoveries.put("com.mopub", new e());
        adNetworkDiscoveries.put(com.safedk.android.utils.b.e, new d());
        adNetworkDiscoveries.put("com.unity3d.ads", new f());
        adNetworkDiscoveries.put(com.safedk.android.utils.b.b, new g());
    }

    static {
        init();
    }

    public static WebResourceResponse onWebViewResponse(String sdkPackageName, String url, WebResourceResponse response) {
        return a(sdkPackageName, url, response);
    }

    public static WebResourceResponse a(String str, String str2, WebResourceResponse webResourceResponse) {
        try {
            boolean zC = com.safedk.android.analytics.a.d.b().c(str2);
            a aVar = adNetworkDiscoveries.get(str);
            if (zC || (aVar != null && aVar.a(str2))) {
                if (webResourceResponse == null) {
                    webResourceResponse = new WebResourceResponse("text/javascript", "UTF-8", new com.safedk.android.internal.d(str, str2, new URL(str2).openStream(), null));
                } else {
                    webResourceResponse.setData(new com.safedk.android.internal.d(str, str2, webResourceResponse.getData(), null));
                }
                Logger.d(a, "following webView response " + str2 + " wrapping input stream in response: " + webResourceResponse);
            }
        } catch (Throwable th) {
        }
        return webResourceResponse;
    }

    public static InputStream a(String str, String str2, InputStream inputStream, Map<String, List<String>> map) {
        boolean zC = com.safedk.android.analytics.a.d.b().c(str2);
        a aVar = adNetworkDiscoveries.get(str);
        if (zC || (aVar != null && aVar.a(str2))) {
            Logger.d(a, "following input stream for url " + str2);
            return new com.safedk.android.internal.d(str, str2, inputStream, map);
        }
        a(aVar, str, str2);
        return inputStream;
    }

    @SDKDependancy(packageName = "okio")
    public static BufferedSource a(String str, String str2, BufferedSource bufferedSource, int i) {
        a aVar = adNetworkDiscoveries.get(str);
        if (aVar != null && aVar.a(str2)) {
            Logger.d(a, "following source stream for url " + str2);
            return SafeDKSource.create(bufferedSource, i);
        }
        a(aVar, str, str2);
        return bufferedSource;
    }

    public static OutputStream a(String str, String str2, OutputStream outputStream) {
        boolean zC = com.safedk.android.analytics.a.d.b().c(str2);
        a aVar = adNetworkDiscoveries.get(str);
        if (zC || (aVar != null && aVar.b(str2))) {
            Logger.d(a, "following output stream for url " + str2);
            return new com.safedk.android.internal.e(str, str2, outputStream);
        }
        return outputStream;
    }

    public static boolean a(String str) {
        a aVar = adNetworkDiscoveries.get(str);
        if (aVar == null) {
            return false;
        }
        return aVar.a();
    }

    public static void onResourceLoaded(String sdkPackageName, WebView webView, final String resource) {
        try {
            final String strJ = BrandSafetyUtils.j(webView.toString());
            Logger.d(a, "onResourceLoaded() sdk: " + sdkPackageName + ", address: " + strJ + " resource: " + resource);
            final a aVar = adNetworkDiscoveries.get(sdkPackageName);
            if (aVar != null && aVar.c(resource)) {
                f.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String str;
                        try {
                            Pair<String, String> pairA = aVar.a(resource, resource);
                            if (pairA != null && (str = (String) pairA.first) != null) {
                                Logger.d(CreativeInfoManager.a, "adId = " + str);
                                c cVar = (c) CreativeInfoManager.c.remove(str);
                                if (cVar != null) {
                                    if (cVar.f() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                                        Logger.d(CreativeInfoManager.a, "clickUrl = " + cVar.h());
                                        CreativeInfoManager.b(cVar, c.i);
                                        cVar.b(CreativeInfoManager.d);
                                    } else {
                                        Logger.d(CreativeInfoManager.a, "Linking adId " + str + " to web view " + strJ);
                                        cVar.b(strJ);
                                        CreativeInfoManager.e.put(strJ, cVar);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            new com.safedk.android.analytics.a.c().b(th);
                            Logger.e(CreativeInfoManager.a, th.getMessage());
                        }
                    }
                });
                c(sdkPackageName, resource, resource);
            }
        } catch (Throwable th) {
            new com.safedk.android.analytics.a.c().b(th);
            Logger.e(a, th.getMessage());
        }
    }

    public static void a(String str, String str2) {
        a(adNetworkDiscoveries.get(str), str, str2);
    }

    private static void a(a aVar, String str, String str2) {
        if (aVar != null && aVar.c(str2)) {
            Logger.d(a, "following readUrl: " + str2);
            c(str, str2, str2);
        }
    }

    public static void a(final String str, final String str2, final String str3, final Map<String, List<String>> map) {
        Logger.d(a, "onAdFetched package: " + str + " url: " + str2);
        f.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.2
            /* JADX WARN: Code duplicated, block: B:30:0x00d2 A[Catch: Throwable -> 0x00a0, TRY_LEAVE, TryCatch #1 {Throwable -> 0x00a0, blocks: (B:3:0x0001, B:5:0x000d, B:6:0x0021, B:8:0x002f, B:10:0x003b, B:14:0x0044, B:15:0x0049, B:17:0x004f, B:19:0x005c, B:21:0x0062, B:30:0x00d2, B:27:0x00b5), top: B:38:0x0001 }] */
            /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                boolean zB = false;
                try {
                    if (com.safedk.android.analytics.a.d.b().c(str2)) {
                        com.safedk.android.analytics.a.d.b().a(new Exception(CreativeInfoManager.a), str3, str2, map);
                    }
                    a aVar = (a) CreativeInfoManager.adNetworkDiscoveries.get(str);
                    if (aVar != null) {
                        List<c> listA = aVar.a(str2, str3, map);
                        z = listA == null || listA.size() == 0;
                        if (listA != null) {
                            zB = z;
                            for (c cVar : listA) {
                                try {
                                    CreativeInfoManager.d(cVar.g());
                                } catch (Throwable th) {
                                }
                                if (!cVar.e()) {
                                    CreativeInfoManager.c.put(cVar.g(), cVar);
                                    cVar.a(CreativeInfoManager.d);
                                    zB |= cVar.b();
                                    Logger.d("Creativeinfo", "creative info " + zB + " CI=" + cVar.toString());
                                }
                            }
                        }
                        if (z) {
                            com.safedk.android.analytics.a.d.b().a(new Exception(CreativeInfoManager.a), str3, str, str2, map);
                        }
                    }
                    Logger.d(CreativeInfoManager.a, "no discovery object found for SDK " + str);
                    z = zB;
                    if (z) {
                        com.safedk.android.analytics.a.d.b().a(new Exception(CreativeInfoManager.a), str3, str, str2, map);
                    }
                } catch (Throwable th2) {
                    try {
                        new com.safedk.android.analytics.a.c().b(th2);
                        Logger.e(CreativeInfoManager.a, th2.getMessage());
                    } catch (Throwable th3) {
                    }
                }
            }
        });
    }

    public static void a(final String str, final String str2, final String str3) {
        Logger.d(a, "onDataLoadedToWebView " + str2 + "package: " + str3);
        f.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a aVar = (a) CreativeInfoManager.adNetworkDiscoveries.get(str3);
                    if (aVar != null) {
                        int iD = aVar.d(str);
                        Logger.d(CreativeInfoManager.a, String.format("hashcode: %s .contentHashCodeToCreatives size: %s", Integer.valueOf(iD), Integer.valueOf(CreativeInfoManager.d.size())));
                        if (iD == 0) {
                            Logger.d(CreativeInfoManager.a, "hashcode 0, with value: " + str);
                        }
                        c cVar = (c) CreativeInfoManager.d.get(Integer.valueOf(iD));
                        if (cVar != null) {
                            if (cVar.f().equals(BrandSafetyUtils.AdType.INTERSTITIAL)) {
                                CreativeInfoManager.b(cVar, c.h);
                                return;
                            }
                            String strJ = BrandSafetyUtils.j(str2);
                            if (TextUtils.isEmpty(strJ)) {
                                Logger.d(CreativeInfoManager.a, "webview address is empty - can't link creative info to webview");
                            }
                            Logger.d(CreativeInfoManager.a, "Linking " + iD + " to web view " + strJ);
                            cVar.b(strJ);
                            CreativeInfoManager.e.put(strJ, cVar);
                        }
                    }
                } catch (Throwable th) {
                    new com.safedk.android.analytics.a.c().b(th);
                    Logger.e(CreativeInfoManager.a, th.getMessage());
                }
            }
        });
    }

    public static void b(String str, String str2, String str3) {
        Logger.d(a, "onOutputStreamWriteCompleted " + str + " , " + str2);
        if (str.length() > 20) {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                Logger.d(a, stackTraceElement.toString());
            }
        }
        c(str, str2, str3);
    }

    public static c b(String str) {
        c cVarRemove = e.remove(str);
        if (cVarRemove != null) {
            c.remove(cVarRemove.g());
            cVarRemove.b(d);
        }
        return cVarRemove;
    }

    private static void c(final String str, final String str2, final String str3) {
        f.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    boolean zC = com.safedk.android.analytics.a.d.b().c(str2);
                    a aVar = (a) CreativeInfoManager.adNetworkDiscoveries.get(str);
                    if (aVar != null) {
                        Pair<String, String> pairA = aVar.a(str3, str2);
                        if (pairA != null) {
                            String str4 = (String) pairA.first;
                            String str5 = (String) pairA.second;
                            Logger.d(CreativeInfoManager.a, "adId = " + str4);
                            c cVar = (c) CreativeInfoManager.c.remove(str4);
                            if (cVar != null) {
                                if (str5 != null) {
                                    cVar.d(str5);
                                } else {
                                    c cVarC = cVar.c();
                                    Logger.d(CreativeInfoManager.a, "clickUrl = " + cVarC.h());
                                    if (cVarC.f() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                                        CreativeInfoManager.b(cVarC, c.i);
                                        cVarC.b(CreativeInfoManager.d);
                                    }
                                }
                            } else {
                                Logger.d(CreativeInfoManager.a, "no pre-fetched data for adId");
                            }
                        }
                    } else {
                        Logger.d(CreativeInfoManager.a, "no discovery object for SDK " + str);
                    }
                    if (zC) {
                        com.safedk.android.analytics.a.d.b().a(new Exception(CreativeInfoManager.a), str3, str2, (Map<String, List<String>>) null);
                    }
                } catch (Throwable th) {
                    new com.safedk.android.analytics.a.c().b(th);
                    Logger.e(CreativeInfoManager.a, th.getMessage());
                }
            }
        });
    }

    public static c a(String str, Set<String> set) {
        try {
            a aVar = adNetworkDiscoveries.get(str);
            if (aVar != null) {
                Pair<String, List<String>> pairA = aVar.a(set);
                if (pairA != null) {
                    String str2 = (String) pairA.first;
                    List<String> list = (List) pairA.second;
                    Collections.sort(list);
                    Logger.d(a, "adId = " + str2);
                    c cVarRemove = c.remove(str2);
                    if (cVarRemove != null) {
                        c cVarC = cVarRemove.c();
                        cVarC.a(list);
                        Logger.d(a, "clickUrl = " + cVarC.h());
                        if (cVarC.f() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                            cVarC.b(d);
                            return cVarC;
                        }
                        return cVarC;
                    }
                    Logger.d(a, "no pre-fetched data for adId");
                }
            } else {
                Logger.d(a, "no discovery object for SDK " + str);
            }
        } catch (Throwable th) {
            new com.safedk.android.analytics.a.c().b(th);
            Logger.e(a, th.getMessage());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(c cVar, String str) {
        InterstitialFinder interstitialFinderP = SafeDK.getInstance().p();
        if (interstitialFinderP != null) {
            interstitialFinderP.a(cVar, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str) {
        c cVarRemove = c.remove(str);
        if (cVarRemove != null) {
            cVarRemove.b(d);
            cVarRemove.c(e);
        }
    }
}
