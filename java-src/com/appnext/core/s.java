package com.appnext.core;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.mopub.common.Constants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextCameraBridge;
import com.safedk.android.internal.partials.AppNextNetworkBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static final String cD = "error_no_market";
    private e click;
    private Context context;
    private j mt;
    private a mu;
    private String kS = "";
    private String guid = "";
    private String banner = "";
    private e.a mv = new e.a() { // from class: com.appnext.core.s.3
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.appnext");
            AppNextCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        @Override // com.appnext.core.e.a
        public void onMarket(String str) {
            AppnextAd appnextAdAd = s.this.mu.ad();
            Ad adAc = s.this.mu.ac();
            if (adAc != null) {
                Context context = adAc.getContext();
                if (appnextAdAd != null && context != null) {
                    if (!g.h(context, appnextAdAd.getAdPackage())) {
                        try {
                            if (!str.startsWith("market://details?id=" + appnextAdAd.getAdPackage()) && !str.startsWith(Constants.HTTP)) {
                                s.this.b(g.p("admin.appnext.com", "applink"), appnextAdAd.getBannerID(), adAc.getPlacementID(), adAc.getTID(), str, "SetROpenV1");
                            }
                        } catch (Throwable th) {
                        }
                        if (s.this.mt == null) {
                            s.this.mt = new j();
                        }
                        s.this.mt.a(appnextAdAd.getAdPackage(), str, g.p("admin.appnext.com", "applink"), appnextAdAd.getBannerID(), adAc.getPlacementID(), adAc.getTID(), adAc.getVID(), adAc.getAUID(), null);
                        s.this.mt.C(context);
                        try {
                            s.this.openLink(str);
                            return;
                        } catch (Throwable th2) {
                            s.this.mu.report(s.cD);
                            return;
                        }
                    }
                    if (!str.startsWith("market://")) {
                        try {
                            s.this.openLink(str);
                        } catch (Throwable th3) {
                            s.this.mu.report(s.cD);
                        }
                    } else {
                        try {
                            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(appnextAdAd.getAdPackage());
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(launchIntentForPackage, 268435456);
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, launchIntentForPackage);
                        } catch (Throwable th4) {
                            s.this.mu.report(s.cD);
                        }
                    }
                }
            }
        }

        @Override // com.appnext.core.e.a
        public void error(String str) {
            try {
                s.this.b(g.p("admin.appnext.com", "applink"), s.this.mu.ad().getBannerID(), s.this.mu.ac().getPlacementID(), s.this.mu.ac().getTID(), str, "SetDOpenV1");
            } catch (Throwable th) {
            }
            try {
                if (Boolean.parseBoolean(s.this.mu.ae().get("urlApp_protection"))) {
                    try {
                        s.this.openLink("market://details?id=" + s.this.mu.ad().getAdPackage());
                    } catch (Throwable th2) {
                        s.this.mu.report(s.cD);
                    }
                } else if (str != null) {
                    try {
                        s.this.openLink(str);
                    } catch (Throwable th3) {
                        s.this.mu.report(s.cD);
                    }
                }
            } catch (Throwable th4) {
            }
        }
    };

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        Ad ac();

        AppnextAd ad();

        AbstractC0332r ae();

        void report(String str);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.appnext");
        AppNextCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public s(Context context, a aVar) {
        this.context = context;
        this.click = e.s(context);
        this.mu = aVar;
    }

    public void b(String str, String str2, String str3, String str4, String str5, String str6) {
        this.click.a(str, str2, str3, str4, str5, str6);
    }

    public void a(final AppnextAd appnextAd, final String str, final e.a aVar) {
        if (this.click != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.s.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        s.this.click.a(str + "&device=" + g.da() + "&ox=0", appnextAd.getBannerID(), new e.a() { // from class: com.appnext.core.s.1.1
                            @Override // com.appnext.core.e.a
                            public void onMarket(String str2) {
                                s.this.kS = str2;
                                s.this.guid = g.p("admin.appnext.com", "applink");
                                s.this.banner = appnextAd.getBannerID();
                                if (aVar != null) {
                                    aVar.onMarket(str2);
                                }
                            }

                            @Override // com.appnext.core.e.a
                            public void error(String str2) {
                                s.this.kS = "";
                                s.this.guid = "";
                                s.this.banner = "";
                                if (aVar != null) {
                                    aVar.error(str2);
                                }
                            }
                        });
                    } catch (Throwable th) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.appnext.core.s$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ AppnextAd dW;
        final /* synthetic */ e.a mA;
        final /* synthetic */ String mB;
        final /* synthetic */ String mw;

        AnonymousClass2(String str, e.a aVar, AppnextAd appnextAd, String str2) {
            this.mw = str;
            this.mA = aVar;
            this.dW = appnextAd;
            this.mB = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!s.this.dk()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.s.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        s.this.mv.error(AnonymousClass2.this.mw + "&device=" + g.da());
                        if (AnonymousClass2.this.mA != null) {
                            AnonymousClass2.this.mA.error(AnonymousClass2.this.mw + "&device=" + g.da());
                        }
                    }
                });
            } else if (this.dW != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appnext.core.s.2.2
                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        BrandSafetyUtils.detectAdClick(p1, "com.appnext");
                        AppNextCameraBridge.activityStartActivity(p0, p1);
                    }

                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!s.this.kS.equals("") && s.this.kS.contains(AnonymousClass2.this.dW.getAdPackage())) {
                            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.s.2.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        g.a("https://admin.appnext.com/AdminService.asmx/SetRL?guid=" + s.this.guid + "&bid=" + s.this.banner + "&pid=" + AnonymousClass2.this.mB, (HashMap<String, String>) null);
                                    } catch (Throwable th) {
                                        g.c(th);
                                    }
                                }
                            }));
                            s.this.mv.onMarket(s.this.kS);
                            if (AnonymousClass2.this.mA != null) {
                                AnonymousClass2.this.mA.onMarket(s.this.kS);
                            }
                            return;
                        }
                        g.X("click url " + AnonymousClass2.this.mw);
                        String str = AnonymousClass2.this.mw + "&device=" + g.da();
                        switch (AnonymousClass2.this.dW.getWebview()) {
                            case "2":
                                try {
                                    s.this.mv.onMarket(str);
                                    if (AnonymousClass2.this.mA != null) {
                                        AnonymousClass2.this.mA.onMarket(str);
                                    }
                                    break;
                                } catch (Throwable th) {
                                    return;
                                }
                                break;
                            case "1":
                                Intent intent = new Intent(s.this.context, (Class<?>) ResultActivity.class);
                                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "url", str);
                                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "title", AnonymousClass2.this.dW.getAdTitle());
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(s.this.mu.ac().getContext(), intent);
                                if (AnonymousClass2.this.mA != null) {
                                    AnonymousClass2.this.mA.onMarket(str);
                                    break;
                                }
                                break;
                            case "0":
                            default:
                                s.this.click.a(str, AnonymousClass2.this.dW.getBannerID(), new e.a() { // from class: com.appnext.core.s.2.2.2
                                    @Override // com.appnext.core.e.a
                                    public void onMarket(String str2) {
                                        s.this.mv.onMarket(str2);
                                        if (AnonymousClass2.this.mA != null) {
                                            AnonymousClass2.this.mA.onMarket(str2);
                                        }
                                    }

                                    @Override // com.appnext.core.e.a
                                    public void error(String str2) {
                                        s.this.mv.error(str2);
                                        if (AnonymousClass2.this.mA != null) {
                                            AnonymousClass2.this.mA.error(str2);
                                        }
                                    }
                                }, Long.parseLong(s.this.mu.ae().get("resolve_timeout")) * 1000);
                                break;
                        }
                    }
                });
            }
        }
    }

    public void a(AppnextAd appnextAd, String str, String str2, e.a aVar) {
        AppNextThreadBridge.threadStart(new Thread(new AnonymousClass2(str, aVar, appnextAd, str2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openLink(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.mu.ac().getContext(), intent);
    }

    public void e(AppnextAd appnextAd) {
        this.click.e(appnextAd);
    }

    protected boolean dk() {
        try {
            if (this.context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
                g.a("http://www.appnext.com/myid.html", (HashMap<String, String>) null);
            } else {
                NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = AppNextNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) this.context.getSystemService("connectivity"));
                if (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !AppNextNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
                    throw new IOException();
                }
            }
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public void destroy() {
        try {
            if (this.mt != null) {
                this.mt.d(this.context);
            }
            this.mt = null;
        } catch (Throwable th) {
        }
        this.context = null;
        this.click.destroy();
    }
}
