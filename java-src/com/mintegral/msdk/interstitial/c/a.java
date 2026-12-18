package com.mintegral.msdk.interstitial.c;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.b.d;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mintegral.msdk.out.InterstitialListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: InterstitialController.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static String a;
    public static Map<String, List<String>> b;
    public static Map<String, Integer> c;
    public static Map<String, Integer> d;
    public static Map<String, c> e;
    private Context g;
    private String h;
    private String i;
    private Handler j;
    private d k;
    private InterstitialListener l;
    private String f = "InterstitialController";
    private boolean m = false;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/c/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/interstitial/c/a;-><clinit>()V");
            safedk_a_clinit_0673a3460fecf85f61f838ced6baeb25();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/interstitial/c/a;-><clinit>()V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mintegral.msdk");
        MintegralCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_a_clinit_0673a3460fecf85f61f838ced6baeb25() {
        b = new HashMap();
        c = new HashMap();
        d = new HashMap();
        e = new HashMap();
    }

    public static void a(String str, int i) {
        try {
            if (c != null && !TextUtils.isEmpty(str)) {
                c.put(str, Integer.valueOf(i));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int a(String str) {
        Integer num;
        try {
            if (!TextUtils.isEmpty(str) && c != null && c.containsKey(str) && (num = c.get(str)) != null) {
                return num.intValue();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    public final void a(InterstitialListener interstitialListener) {
        this.l = interstitialListener;
    }

    public static void a(String str, String str2) {
        if (b == null) {
            b = new HashMap();
        }
        if (b.containsKey(str) && !TextUtils.isEmpty(str2)) {
            List<String> list = b.get(str);
            if (list.size() == 20) {
                list.remove(0);
            }
            list.add(str2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        if (b != null) {
            b.put(str, arrayList);
        }
    }

    public a() {
        try {
            this.j = new Handler(Looper.getMainLooper()) { // from class: com.mintegral.msdk.interstitial.c.a.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    if (message != null) {
                        switch (message.what) {
                            case 1:
                                if (a.this.l != null) {
                                    a.this.l.onInterstitialLoadSuccess();
                                    h.b(a.this.f, "handler 数据load成功");
                                }
                                break;
                            case 2:
                                if (a.this.l != null) {
                                    String str = "";
                                    if (message.obj != null && (message.obj instanceof String)) {
                                        str = (String) message.obj;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        str = "can't show because unknow error";
                                    }
                                    a.this.l.onInterstitialLoadFail(str);
                                    h.b(a.this.f, "handler 数据load失败:" + str);
                                }
                                break;
                            case 3:
                                if (a.this.l != null) {
                                    a.this.l.onInterstitialShowSuccess();
                                    h.b(a.this.f, "handler 数据show成功");
                                }
                                break;
                            case 4:
                                if (a.this.l != null) {
                                    String str2 = "";
                                    if (message.obj != null && (message.obj instanceof String)) {
                                        str2 = (String) message.obj;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        str2 = "can't show because unknow error";
                                    }
                                    a.this.l.onInterstitialShowFail(str2);
                                    h.b(a.this.f, "handler 数据show失败:" + str2);
                                }
                                break;
                            case 6:
                                if (a.this.l != null) {
                                    a.this.l.onInterstitialAdClick();
                                }
                                break;
                            case 7:
                                if (a.this.l != null) {
                                    a.this.l.onInterstitialClosed();
                                }
                                break;
                        }
                    }
                }
            };
        } catch (Exception e2) {
            try {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public final boolean a(Context context, Map<String, Object> map) {
        try {
            this.m = false;
            if (map == null) {
                h.c(this.f, "init error params==null");
                return false;
            }
            if (context == null) {
                h.c(this.f, "init context ==null");
                return false;
            }
            if (!map.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID) || !(map.get(MIntegralConstans.PROPERTIES_UNIT_ID) instanceof String)) {
                h.c(this.f, "init error,make sure you have unitid");
                return false;
            }
            if (map.containsKey(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY) && (map.get(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY) instanceof String)) {
                this.i = (String) map.get(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY);
            }
            this.h = (String) map.get(MIntegralConstans.PROPERTIES_UNIT_ID);
            this.g = context;
            this.m = true;
            return this.m;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.m = false;
        }
    }

    public final void a() {
        try {
            if (this.g == null) {
                b("context is null");
                h.b(this.f, "load context is null");
                return;
            }
            if (TextUtils.isEmpty(this.h)) {
                b("unitid is null");
                h.b(this.f, "load unitid is null");
                return;
            }
            if (!this.m) {
                b("init error");
                h.b(this.f, "load init error");
                return;
            }
            c();
            try {
                if (this.k != null) {
                    int iP = this.k.p();
                    int iU = this.k.u();
                    if (iP <= 0) {
                        iP = 1;
                    }
                    int i = (iU > 0 ? iU : 1) * iP;
                    if (d != null && !TextUtils.isEmpty(this.h)) {
                        d.put(this.h, Integer.valueOf(i));
                    }
                    h.b(this.f, "maxOffset:" + i + " apiCacheNum:" + iP + " mUnitId:" + this.h);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            a(false);
        } catch (Exception e3) {
            e3.printStackTrace();
            b("can't show because unknow error");
        }
    }

    public final void b() {
        try {
            if (this.g == null) {
                c("context is null");
                h.b(this.f, "show context is null");
            } else if (TextUtils.isEmpty(this.h)) {
                c("unitid is null");
                h.b(this.f, "show unitid is null");
            } else if (!this.m) {
                c("init error");
                h.b(this.f, "show init error");
            } else {
                c();
                b(true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            c("can't show because unknow error");
        }
    }

    private void c() {
        try {
            h.b(this.f, "initUnitSetting");
            try {
                new com.mintegral.msdk.b.c().a(this.g, null, null, this.h);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            com.mintegral.msdk.b.b.a();
            this.k = com.mintegral.msdk.b.b.c(com.mintegral.msdk.base.controller.a.d().k(), this.h);
            if (this.k == null) {
                this.k = d.e(this.h);
                h.b(this.f, "获取默认的unitsetting");
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void a(boolean z) {
        try {
            com.mintegral.msdk.interstitial.a.a aVar = new com.mintegral.msdk.interstitial.a.a(this.g, this.h, this.i, z);
            b bVar = new b(aVar);
            aVar.a(new C0117a(aVar, bVar));
            if (this.j != null) {
                this.j.postDelayed(bVar, 30000L);
            }
            aVar.b();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (!z) {
                b("can't show because unknow error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        try {
            h.b(this.f, "showInterstitial isShowCall:" + z);
            CampaignEx campaignExA = new com.mintegral.msdk.interstitial.a.a(this.g, this.h, this.i, true).a();
            if (campaignExA == null) {
                if (z) {
                    h.d(this.f, "showInterstitial 发现cmapaign为空 去load一遍=========");
                    a(true);
                    return;
                } else {
                    c("no ads available can show");
                    h.b(this.f, "showInterstitial 发现cmapaign为空");
                    return;
                }
            }
            c cVar = new c();
            if (e != null && !TextUtils.isEmpty(this.h)) {
                e.put(this.h, cVar);
            }
            Intent intent = new Intent(this.g, (Class<?>) MTGInterstitialActivity.class);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 67108864);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            if (!TextUtils.isEmpty(this.h)) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "unitId", this.h);
            }
            if (campaignExA != null) {
                safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, MTGInterstitialActivity.INTENT_CAMAPIGN, campaignExA);
            }
            if (this.g == null) {
                return;
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.g, intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.l != null) {
                c("can't show because unknow error");
            }
        }
    }

    /* JADX INFO: compiled from: InterstitialController.java */
    /* JADX INFO: loaded from: classes2.dex */
    public class b implements Runnable {
        private com.mintegral.msdk.interstitial.a.a b;

        public b(com.mintegral.msdk.interstitial.a.a aVar) {
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                h.d(a.this.f, "CommonCancelTimeTask");
                if (this.b != null) {
                    if (this.b.d()) {
                        a.this.c("load timeout");
                    } else if (a.this.l != null) {
                        a.this.b("load timeout");
                    }
                    this.b.a((C0117a) null);
                    this.b = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.interstitial.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InterstitialController.java */
    /* JADX INFO: loaded from: classes2.dex */
    public class C0117a {
        private com.mintegral.msdk.interstitial.a.a b;
        private b c;

        public C0117a(com.mintegral.msdk.interstitial.a.a aVar, b bVar) {
            this.b = aVar;
            this.c = bVar;
        }

        public final void a(boolean z) {
            try {
                if (this.c != null) {
                    if (a.this.j != null) {
                        a.this.j.removeCallbacks(this.c);
                    }
                    if (z) {
                        a.this.b(false);
                    } else if (a.this.l != null) {
                        a.e(a.this);
                    }
                    h.d(a.this.f, "onInterstitialLoadSuccess remove task ");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final void a(boolean z, String str) {
            try {
                if (this.b != null) {
                    this.b.a((C0117a) null);
                    this.b = null;
                }
                if (this.c != null) {
                    h.d(a.this.f, "LoadIntersInnerListener onIntersLoadFail remove task");
                    if (a.this.j != null) {
                        a.this.j.removeCallbacks(this.c);
                    }
                    if (z) {
                        if (a.this.l != null) {
                            a.this.c(str);
                        }
                    } else if (a.this.l != null) {
                        a.this.b(str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: InterstitialController.java */
    /* JADX INFO: loaded from: classes2.dex */
    public class c {
        public c() {
        }

        public final void a(String str) {
            try {
                a.this.c(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final void a() {
            try {
                a.f(a.this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final void b() {
            try {
                if (a.this.j != null) {
                    a.this.j.sendEmptyMessage(7);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final void c() {
            try {
                if (a.this.j != null) {
                    a.this.j.sendEmptyMessage(6);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            if (this.j != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 2;
                this.j.sendMessage(messageObtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        try {
            if (this.j != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 4;
                this.j.sendMessage(messageObtain);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static /* synthetic */ void e(a aVar) {
        if (aVar.j == null) {
            return;
        }
        aVar.j.sendEmptyMessage(1);
    }

    static /* synthetic */ void f(a aVar) {
        if (aVar.j == null) {
            return;
        }
        aVar.j.sendEmptyMessage(3);
    }
}
