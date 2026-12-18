package com.mintegral.msdk.mtgnative.c;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.adapter.MyTargetAdapter;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.entity.i;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.out.AdMobClickListener;
import com.mintegral.msdk.out.AdapterListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.PreloadListener;
import com.my.target.aa;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativePreloadController.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static int D;
    private static int E;
    private static final String d = null;
    private static Map<String, Map<Long, Object>> e;
    private static Map<String, Boolean> f;
    private static Map<String, i> g;
    private static Map<String, Integer> h;
    private static Map<String, Integer> i;
    private static c j;
    private List<Integer> A;
    private List<Integer> B;
    private boolean C;
    private boolean F;
    private int G;
    private int H;
    protected List<Integer> c;
    private com.mintegral.msdk.b.c k;
    private com.mintegral.msdk.base.common.d.a l;
    private com.mintegral.msdk.click.a m;
    private com.mintegral.msdk.b.d n;
    private String o;
    private Handler p;
    private e r;
    private com.mintegral.msdk.base.entity.f s;
    private boolean t;
    private boolean u;
    private com.mintegral.msdk.base.b.i w;
    private Map<String, Object> x;
    private MyTargetAdapter y;
    private com.mintegral.msdk.base.adapter.a z;
    Queue<Integer> a = null;
    Queue<Long> b = null;
    private int q = 0;
    private String v = "";
    private Map<String, Boolean> J = new HashMap();
    private com.mintegral.msdk.base.common.e.b I = new com.mintegral.msdk.base.common.e.b(com.mintegral.msdk.base.controller.a.d().i());

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/c/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/c/c;-><clinit>()V");
            safedk_c_clinit_7c3d210a3ca0fb333ee4fb85ca481701();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/c/c;-><clinit>()V");
        }
    }

    static /* synthetic */ boolean c(c cVar) {
        cVar.F = true;
        return true;
    }

    static void safedk_c_clinit_7c3d210a3ca0fb333ee4fb85ca481701() {
        d = c.class.getSimpleName();
        e = new HashMap();
        f = new HashMap();
        g = new HashMap();
        h = new HashMap();
        i = new HashMap();
        j = null;
        D = -1;
        E = -2;
    }

    public c() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.p = new Handler() { // from class: com.mintegral.msdk.mtgnative.c.c.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
            }
        };
    }

    public final void a(Map<String, Object> map, int i2, AdMobClickListener adMobClickListener) {
        int iU;
        List<Campaign> listB;
        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA;
        List<Campaign> listB2;
        Object obj;
        try {
            this.x = map;
            this.F = false;
            if (!map.containsKey(MIntegralConstans.PROPERTIES_UNIT_ID)) {
                h.c(d, "preload error,make sure you have unitid");
                return;
            }
            String str = (String) map.get(MIntegralConstans.PROPERTIES_UNIT_ID);
            if (e.containsKey(((i2 + 1) % 2) + "_" + str) && !e.containsKey(i2 + "_" + str)) {
                h.d(d, "An id can have only one AD form");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                h.c(d, "preload error,make sure you have correct unitid");
                return;
            }
            if (map.containsKey(MIntegralConstans.PREIMAGE)) {
                this.C = ((Boolean) map.get(MIntegralConstans.PREIMAGE)).booleanValue();
            }
            if (map.containsKey(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE) && (map.get(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE) instanceof Boolean)) {
                this.u = ((Boolean) map.get(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE)).booleanValue();
            }
            if (this.m == null) {
                this.m = new com.mintegral.msdk.click.a(com.mintegral.msdk.base.controller.a.d().i(), str);
            } else {
                this.m.a(str);
            }
            if (map.containsKey(MIntegralConstans.PROPERTIES_AD_FRAME_NUM)) {
                this.q = ((Integer) map.get(MIntegralConstans.PROPERTIES_AD_FRAME_NUM)).intValue();
            }
            if (map.containsKey(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY)) {
                this.o = (String) map.get(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY);
            }
            if (map.containsKey(MIntegralConstans.FB_MEDIA_CACHE_FLAG)) {
                this.t = ((Boolean) map.get(MIntegralConstans.FB_MEDIA_CACHE_FLAG)).booleanValue();
            }
            if (f.containsKey(str) && f.get(str).booleanValue()) {
                Map<String, Map<Long, Object>> map2 = e;
                Map<Long, Object> map3 = map2.get(i2 + "_" + str);
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (map3 != null && map3.size() > 0) {
                    Long next = map3.keySet().iterator().next();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (aVarB == null) {
                        com.mintegral.msdk.b.b.a();
                        aVarB = com.mintegral.msdk.b.b.b();
                    }
                    if (jCurrentTimeMillis - next.longValue() >= aVarB.az() * 1000) {
                        map2.remove(str);
                    } else if (i2 == 1) {
                        return;
                    }
                }
            }
            f.put(str, true);
            this.H = 1;
            try {
                if (map.containsKey("ad_num")) {
                    this.H = ((Integer) map.get("ad_num")).intValue();
                    if (this.H <= 0) {
                        this.H = 1;
                    }
                    if (this.H > 10) {
                        this.H = 10;
                    }
                }
            } catch (Exception e2) {
                h.d(d, "ADNUM MUST BE INTEGER");
            }
            h.put(str, Integer.valueOf(this.H));
            com.mintegral.msdk.a.a.a aVar = null;
            if (map.containsKey(MIntegralConstans.PRELOAD_RESULT_LISTENER) && (obj = map.get(MIntegralConstans.PRELOAD_RESULT_LISTENER)) != null) {
                aVar = new com.mintegral.msdk.a.a.a((PreloadListener) obj);
            }
            String str2 = null;
            String str3 = null;
            if (map.containsKey("app_id") && map.containsKey(MIntegralConstans.APP_KEY) && map.containsKey(MIntegralConstans.KEY_WORD)) {
                str2 = (String) map.get("app_id");
                str3 = (String) map.get(MIntegralConstans.APP_KEY);
            }
            if (this.k == null) {
                this.k = new com.mintegral.msdk.b.c();
            }
            this.k.a(com.mintegral.msdk.base.controller.a.d().i(), str2, str3, str);
            com.mintegral.msdk.b.b.a();
            this.n = com.mintegral.msdk.b.b.c(str2, str);
            if (this.n == null) {
                this.n = com.mintegral.msdk.b.d.b(str);
            }
            this.A = this.n.r();
            this.c = this.n.s();
            this.B = this.n.s();
            if (this.A != null && this.A.size() > 0) {
                this.a = new LinkedList();
                Iterator<Integer> it = this.A.iterator();
                while (it.hasNext()) {
                    this.a.add(it.next());
                }
                if (this.B != null && this.B.size() > 0) {
                    this.b = new LinkedList();
                    Iterator<Integer> it2 = this.B.iterator();
                    while (it2.hasNext()) {
                        this.b.add(Long.valueOf(it2.next().intValue() * 1000));
                    }
                }
                this.s = new com.mintegral.msdk.base.entity.f();
                this.s.b(str);
                if (this.A.contains(1) && i2 == 0) {
                    try {
                        a(1, this.c.get(this.A.indexOf(1)).intValue() * 1000, i2, str, false, aVar, adMobClickListener);
                        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA2 = com.mintegral.msdk.mtgnative.a.f.a(1);
                        if (bVarA2 != null && (listB2 = bVarA2.b(str, 0)) != null && listB2.size() > 0) {
                            a(true, aVar, (String) null);
                        }
                    } catch (Exception e3) {
                    }
                }
                a(i2, this.n, str, aVar, adMobClickListener);
                if (this.n == null) {
                    iU = 1;
                } else {
                    iU = this.n.u() * this.H;
                }
                i.put(str, Integer.valueOf(iU));
                try {
                    Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView");
                    Class.forName("com.mintegral.msdk.videocommon.download.c");
                    com.mintegral.msdk.mtgnative.c.d.a(com.mintegral.msdk.base.controller.a.d().i(), str);
                    com.mintegral.msdk.base.utils.e.b();
                    if (!TextUtils.isEmpty(str)) {
                        com.mintegral.msdk.base.b.f.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).c();
                        String str4 = null;
                        if (map.containsKey(MIntegralConstans.NATIVE_INFO)) {
                            str4 = (String) map.get(MIntegralConstans.NATIVE_INFO);
                        }
                        int iA = a(str4);
                        int i3 = iA <= 0 ? this.H : iA;
                        com.mintegral.msdk.b.b.a();
                        this.n = com.mintegral.msdk.b.b.c("", str);
                        if (this.n == null) {
                            this.n = com.mintegral.msdk.b.d.b(str);
                        }
                        this.A = this.n.r();
                        if (this.A == null || this.A.size() <= 0 || !this.A.contains(1) || (bVarA = com.mintegral.msdk.mtgnative.a.f.a(1)) == null) {
                            listB = null;
                        } else {
                            listB = bVarA.b(str, i3);
                        }
                        if (listB != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i4 = 0; i4 < listB.size(); i4++) {
                                CampaignEx campaignEx = (CampaignEx) listB.get(i4);
                                if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                    arrayList.add(campaignEx);
                                }
                            }
                            if (arrayList.size() > 0) {
                                Class<?> cls = Class.forName("com.mintegral.msdk.videocommon.download.c");
                                Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                                cls.getMethod("createUnitCache", Context.class, String.class, List.class, Integer.TYPE, Class.forName("com.mintegral.msdk.videocommon.listener.a")).invoke(objInvoke, com.mintegral.msdk.base.controller.a.d().i(), str, arrayList, 1, null);
                                cls.getMethod("load", String.class).invoke(objInvoke, str);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    h.d(d, "init cam cache failed");
                    return;
                }
            }
            if (aVar != null) {
                aVar.onPreloadFaild("don't have sorceList");
            }
        } catch (Exception e4) {
            h.d(d, com.mintegral.msdk.mtgnative.b.a.a(e4));
        }
    }

    private static int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i2);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e2) {
            h.d(d, com.mintegral.msdk.mtgnative.b.a.a(e2));
        }
        return 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void a(int i2, com.mintegral.msdk.b.d dVar, String str, com.mintegral.msdk.a.a.a aVar, AdMobClickListener adMobClickListener) {
        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA;
        List<Campaign> listB;
        if (this.a != null && this.a.size() > 0) {
            try {
                int iIntValue = this.a.poll().intValue();
                long jLongValue = MIntegralConstans.REQUEST_TIME_OUT;
                if (this.b != null && this.b.size() > 0) {
                    jLongValue = this.b.poll().longValue();
                }
                h.b(d, "preload start queue adsource = " + iIntValue);
                if (iIntValue != 1 && (bVarA = com.mintegral.msdk.mtgnative.a.f.a(iIntValue)) != null && (listB = bVarA.b(str, this.H)) != null && listB.size() > 0) {
                    a(true, aVar, (String) null);
                    return;
                }
                switch (iIntValue) {
                    case 1:
                        a(iIntValue, jLongValue, i2, str, true, aVar, adMobClickListener);
                        return;
                    case 2:
                        a(2, jLongValue, i2, str, aVar, false, adMobClickListener);
                        return;
                    case 3:
                        com.mintegral.msdk.base.controller.a.d().i();
                        com.mintegral.msdk.b.b.a();
                        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                        if (!((aVarB == null || !aVarB.aM()) ? true : l.a())) {
                            h.c(d, "make true you have facebook sdk in your project!");
                            a("make true you have facebook sdk in your project!", i2, str, aVar, adMobClickListener);
                            return;
                        }
                        return;
                    case 4:
                    case 5:
                    default:
                        a(iIntValue, jLongValue, i2, str, aVar, false, adMobClickListener);
                        return;
                    case 6:
                        try {
                            Class.forName("com.google.android.gms.ads.AdLoader");
                            Class.forName("com.google.android.gms.ads.formats.NativeCustomTemplateAd");
                            h.b(d, "START LOAD ADMOB");
                            this.z = new com.mintegral.msdk.base.adapter.a();
                            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
                            String strA = a(this.x);
                            String str2 = "both";
                            if (this.x.containsKey("admob_type")) {
                                str2 = (String) this.x.get("admob_type");
                            }
                            if (TextUtils.isEmpty(strA)) {
                                a(i2, dVar, str, aVar, adMobClickListener);
                                return;
                            }
                            if (!this.z.init(contextI, strA, str2, Boolean.valueOf(this.u))) {
                                h.c(d, "admob init error");
                                return;
                            }
                            int iN = dVar.n();
                            if (iN == D || iN == 0) {
                                a("The request was refused", i2, str, aVar, adMobClickListener);
                                return;
                            }
                            this.r = new e(this.s);
                            this.r.c((int) jLongValue);
                            a aVar2 = new a();
                            aVar2.a(i2);
                            aVar2.a(str);
                            aVar2.a(aVar);
                            d dVar2 = new d(6, aVar2, i2, str);
                            aVar2.a(dVar2);
                            dVar2.a(aVar);
                            dVar2.a(str);
                            aVar2.a(adMobClickListener);
                            dVar2.a(adMobClickListener);
                            this.z.a(this.r);
                            if (!this.z.loadAd(aVar2)) {
                                h.c(d, "admob load error");
                                return;
                            }
                            if (this.l == null) {
                                this.l = new com.mintegral.msdk.base.common.d.a(com.mintegral.msdk.base.controller.a.d().i());
                            }
                            this.l.a(6, str);
                            this.p.postDelayed(dVar2, jLongValue);
                            return;
                        } catch (Exception e2) {
                            h.c(d, "make true you have google service in your project!");
                            a("make true you have admob sdk in your project!", i2, str, aVar, adMobClickListener);
                            return;
                        }
                    case 7:
                        try {
                            h.d(aa.i.bm, "======mytarget---try");
                            Class.forName("ru.mail.android.mytarget.nativeads.NativePromoAd");
                            Class.forName("ru.mail.android.mytarget.nativeads.views.ContentStreamAdView");
                            Context contextI2 = com.mintegral.msdk.base.controller.a.d().i();
                            String strL = null;
                            if (this.x.containsKey(MIntegralConstans.ID_MY_TARGET_AD_UNITID)) {
                                strL = (String) this.x.get(MIntegralConstans.ID_MY_TARGET_AD_UNITID);
                                if (this.n != null && !TextUtils.isEmpty(this.n.l())) {
                                    strL = this.n.l();
                                }
                            }
                            this.y = new MyTargetAdapter();
                            if (TextUtils.isEmpty(strL)) {
                                a(i2, dVar, str, aVar, adMobClickListener);
                            } else if (!this.y.init(contextI2, strL)) {
                                Log.e(d, "myTaget init error");
                            } else {
                                int iN2 = dVar.n();
                                if (iN2 == D || iN2 == 0) {
                                    a("The request was refused", i2, str, aVar, adMobClickListener);
                                } else {
                                    b bVar = new b();
                                    bVar.a(i2);
                                    bVar.a(str);
                                    bVar.a(aVar);
                                    this.r = new e(this.s);
                                    this.r.c((int) jLongValue);
                                    d dVar3 = new d(7, bVar, i2, str);
                                    dVar3.a(aVar);
                                    dVar3.a(str);
                                    bVar.a(dVar3);
                                    bVar.a(adMobClickListener);
                                    dVar3.a(adMobClickListener);
                                    if (!this.y.loadAd(bVar)) {
                                        h.c(d, "myTarget load error");
                                    } else {
                                        if (this.l == null) {
                                            this.l = new com.mintegral.msdk.base.common.d.a(com.mintegral.msdk.base.controller.a.d().i());
                                        }
                                        this.l.a(7, str);
                                        this.p.postDelayed(dVar3, jLongValue);
                                    }
                                }
                            }
                            h.d(aa.i.bm, "======mytarget+++try");
                            break;
                        } catch (Exception e3) {
                            h.d(aa.i.bm, "======catch---catch");
                            h.c(d, "make true you have mytarget sdk in your project!");
                            a("make true you have mytarget sdk in your project!", i2, str, aVar, adMobClickListener);
                        }
                        h.d(aa.i.bm, "======mytarget");
                        return;
                }
                h.d(d, "queue poll exception");
            } catch (Throwable th) {
                h.d(d, "queue poll exception");
            }
        }
    }

    /* JADX INFO: compiled from: NativePreloadController.java */
    /* JADX INFO: loaded from: classes3.dex */
    public class b implements com.mintegral.msdk.base.common.e.c, AdapterListener {
        private boolean b = false;
        private Runnable c;
        private int d;
        private String e;
        private com.mintegral.msdk.a.a.a f;
        private AdMobClickListener g;

        public b() {
        }

        public final void a(AdMobClickListener adMobClickListener) {
            this.g = adMobClickListener;
        }

        public final void a(com.mintegral.msdk.a.a.a aVar) {
            this.f = aVar;
        }

        public final void a(String str) {
            this.e = str;
        }

        public final void a(int i) {
            this.d = i;
        }

        @Override // com.mintegral.msdk.base.common.e.c
        public final void a_() {
            this.b = true;
        }

        public final void a(Runnable runnable) {
            this.c = runnable;
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onAdClicked(Campaign campaign) {
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onAdLoaded(final List<Campaign> list) {
            c.a(true, this.f, (String) null);
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (b.this.c != null) {
                        h.b(c.d, "REMOVE CANCEL TASK ON onAdLoaded");
                        c.this.p.removeCallbacks(b.this.c);
                    }
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        boolean z2 = false;
                        for (Campaign campaign : list) {
                            c.a(c.this.C, campaign);
                            CampaignEx campaignEx = (CampaignEx) campaign;
                            if (l.a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx.getPackageName())) {
                                if (com.mintegral.msdk.base.controller.a.c() != null) {
                                    com.mintegral.msdk.base.controller.a.c().add(new com.mintegral.msdk.base.entity.e(campaignEx.getId(), campaignEx.getPackageName()));
                                    z2 = true;
                                }
                            } else {
                                arrayList.add(campaignEx);
                            }
                        }
                        if (z2) {
                            com.mintegral.msdk.base.controller.a.d().f();
                        }
                        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(7);
                        if (bVarA != null) {
                            bVarA.a(b.this.e, arrayList);
                        }
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onError(final String str) {
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!b.this.b) {
                        if (b.this.c != null) {
                            h.b(c.d, "REMOVE CANCEL TASK ON onError");
                            c.this.p.removeCallbacks(b.this.c);
                        }
                        c.this.a(str, b.this.d, b.this.e, b.this.f, b.this.g);
                    }
                    if ((Looper.myLooper() != null) & z) {
                        Looper.loop();
                    }
                }
            }));
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onFrameAdLoaded(final List<Frame> list) {
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (!MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                        z = false;
                    } else {
                        Looper.prepare();
                        z = true;
                    }
                    if (!b.this.b && b.this.c != null) {
                        h.b(c.d, "REMOVE CANCEL TASK ON onAdLoaded");
                        c.this.p.removeCallbacks(b.this.c);
                    }
                    if (list != null && list.size() > 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Iterator<CampaignEx> it2 = ((Frame) it.next()).getCampaigns().iterator();
                            while (it2.hasNext()) {
                                c.a(c.this.C, it2.next());
                            }
                        }
                        HashMap map = new HashMap();
                        map.put(Long.valueOf(System.currentTimeMillis()), list);
                        if (c.e.containsKey("1_" + b.this.e)) {
                            c.e.remove("1_" + b.this.e);
                        }
                        c.e.put("1_" + b.this.e, map);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    private String a(Map<String, Object> map) {
        String str;
        if (map != null) {
            try {
                if (map.size() <= 0 || !map.containsKey(MIntegralConstans.ID_ADMOB_UNITID)) {
                    str = null;
                } else {
                    str = (String) map.get(MIntegralConstans.ID_ADMOB_UNITID);
                }
            } catch (Exception e2) {
                return null;
            }
        } else {
            str = null;
        }
        try {
            if (this.n != null && !TextUtils.isEmpty(this.n.m())) {
                return this.n.m();
            }
            return str;
        } catch (Exception e3) {
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02f7 A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x031e A[Catch: Exception -> 0x0176, LOOP:2: B:114:0x0318->B:116:0x031e, LOOP_END, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0332 A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x03bd A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03cc A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x049f A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x04d8 A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:164:0x04fd A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0516  */
    /* JADX WARN: Code duplicated, block: B:167:0x051b A[Catch: Exception -> 0x0176, TRY_LEAVE, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x052b  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a1 A[Catch: Exception -> 0x0176, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02d1 A[Catch: Exception -> 0x0176, LOOP:1: B:97:0x02cf->B:98:0x02d1, LOOP_END, TryCatch #3 {Exception -> 0x0176, blocks: (B:2:0x0000, B:4:0x0052, B:6:0x005e, B:8:0x006a, B:10:0x0076, B:12:0x0082, B:14:0x0091, B:15:0x009e, B:17:0x00ac, B:18:0x00b9, B:20:0x00c7, B:21:0x00d3, B:23:0x00d9, B:24:0x00e3, B:26:0x0103, B:27:0x010c, B:34:0x0156, B:37:0x015e, B:39:0x0168, B:41:0x016e, B:45:0x018a, B:47:0x0190, B:51:0x01a7, B:53:0x01b1, B:55:0x01b7, B:57:0x01c1, B:58:0x01ca, B:60:0x01d0, B:61:0x01e6, B:63:0x01f4, B:65:0x0206, B:66:0x021a, B:69:0x0227, B:71:0x022d, B:73:0x023d, B:75:0x0245, B:76:0x024b, B:79:0x0252, B:81:0x025a, B:84:0x0262, B:86:0x0270, B:88:0x0278, B:90:0x02a1, B:92:0x02b0, B:94:0x02b7, B:96:0x02cd, B:98:0x02d1, B:106:0x02f1, B:108:0x02f7, B:109:0x0300, B:111:0x030e, B:113:0x0314, B:114:0x0318, B:116:0x031e, B:117:0x032c, B:119:0x0332, B:120:0x033b, B:122:0x0346, B:124:0x0352, B:125:0x0355, B:128:0x035e, B:130:0x0368, B:131:0x0372, B:135:0x0383, B:136:0x039a, B:138:0x03bd, B:139:0x03c6, B:141:0x03cc, B:143:0x03d8, B:145:0x03e6, B:146:0x0409, B:148:0x0415, B:150:0x0423, B:151:0x0446, B:152:0x044e, B:156:0x04a2, B:158:0x04d8, B:159:0x04de, B:167:0x051b, B:155:0x049f, B:164:0x04fd, B:160:0x04ec, B:161:0x04f2, B:101:0x02dc, B:102:0x02e8, B:31:0x0144), top: B:184:0x0000 }] */
    public final void a(int i2, long j2, int i3, String str, com.mintegral.msdk.a.a.a aVar, boolean z, AdMobClickListener adMobClickListener) {
        int i4;
        int i5;
        com.mintegral.msdk.b.a aVarB;
        JSONArray jSONArray;
        List<Long> listG;
        int iA;
        C0123c c0123c;
        com.mintegral.msdk.base.common.e.a aVarA;
        i iVar;
        Iterator<Long> it;
        JSONArray jSONArray2;
        long[] jArrC;
        int i6;
        int i7;
        JSONException jSONException;
        int i8;
        int i9;
        List<Campaign> listB;
        List<Campaign> listB2;
        String str2;
        try {
            com.mintegral.msdk.base.b.f.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).c();
            int iO = this.n.o();
            int iP = this.n.p();
            h.b(d, "START LOAD MTG MVNATIVE");
            com.mintegral.msdk.mtgnative.d.a.a aVar2 = new com.mintegral.msdk.mtgnative.d.a.a(com.mintegral.msdk.base.controller.a.d().i());
            com.mintegral.msdk.base.common.net.l lVar = new com.mintegral.msdk.base.common.net.l();
            String strK = com.mintegral.msdk.base.controller.a.d().k();
            String strL = com.mintegral.msdk.base.controller.a.d().l();
            if (this.x != null && this.x.containsKey("app_id") && this.x.containsKey(MIntegralConstans.APP_KEY) && this.x.containsKey(MIntegralConstans.KEY_WORD) && this.x.get(MIntegralConstans.KEY_WORD) != null) {
                if (this.x.get("app_id") instanceof String) {
                    strK = (String) this.x.get("app_id");
                }
                if (this.x.get(MIntegralConstans.APP_KEY) instanceof String) {
                    strL = (String) this.x.get(MIntegralConstans.APP_KEY);
                }
                if (!(this.x.get(MIntegralConstans.KEY_WORD) instanceof String)) {
                    str2 = null;
                } else {
                    str2 = (String) this.x.get(MIntegralConstans.KEY_WORD);
                }
                if (!TextUtils.isEmpty(str2)) {
                    lVar.a("smart", com.mintegral.msdk.base.utils.a.b(str2));
                }
            }
            String str3 = strL;
            lVar.a("app_id", strK);
            lVar.a(MIntegralConstans.PROPERTIES_UNIT_ID, str);
            lVar.a("req_type", "1");
            if (!TextUtils.isEmpty(this.o)) {
                lVar.a(be.a.CATEGORY, this.o);
            }
            lVar.a("sign", CommonMD5.getMD5(strK + str3));
            lVar.a("only_impression", "1");
            int iIntValue = h.get(str).intValue();
            if (iO == D || iO == 0 || iIntValue == 0) {
                a("The request was refused", i3, str, aVar, adMobClickListener);
                return;
            }
            if (i3 == 0) {
                com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(i2);
                if (z) {
                    if (bVarA != null && (listB2 = bVarA.b(str, iIntValue)) != null && listB2.size() > 0) {
                        a(true, aVar, (String) null);
                        return;
                    } else {
                        if (this.F) {
                            a("", i3, str, aVar, adMobClickListener);
                            return;
                        }
                        return;
                    }
                }
                if (i2 != 1 && bVarA != null && (listB = bVarA.b(str, iIntValue)) != null && listB.size() > 0) {
                    a(true, aVar, (String) null);
                    return;
                }
            }
            if (iIntValue != 0) {
                lVar.a("ad_num", String.valueOf(iIntValue));
            }
            if (this.q != 0) {
                lVar.a("frame_num", new StringBuilder().append(this.q).toString());
            }
            int iOptInt = 0;
            if (this.x.containsKey(MIntegralConstans.NATIVE_INFO)) {
                String string = (String) this.x.get(MIntegralConstans.NATIVE_INFO);
                if (TextUtils.isEmpty(string)) {
                    i7 = 0;
                    i5 = 0;
                } else {
                    h.d(d, "nativeinfo" + string);
                    try {
                        JSONArray jSONArray3 = new JSONArray(string);
                        if (jSONArray3.length() <= 0) {
                            i8 = 0;
                        } else {
                            int i10 = 0;
                            int iOptInt2 = 0;
                            while (i10 < jSONArray3.length()) {
                                try {
                                    JSONObject jSONObject = (JSONObject) jSONArray3.opt(i10);
                                    int iOptInt3 = jSONObject.optInt("id", 0);
                                    if (2 == iOptInt3) {
                                        iOptInt = jSONObject.optInt("ad_num");
                                        if (iO > 0) {
                                            jSONObject.put("ad_num", iO);
                                        }
                                    } else if (3 == iOptInt3) {
                                        iOptInt2 = jSONObject.optInt("ad_num");
                                        if (iO > 0) {
                                            jSONObject.put("ad_num", iO);
                                        }
                                    }
                                    i10++;
                                    iOptInt2 = iOptInt2;
                                } catch (JSONException e2) {
                                    jSONException = e2;
                                    i8 = iOptInt2;
                                    h.d(d, com.mintegral.msdk.mtgnative.b.a.a(jSONException));
                                    i9 = i8;
                                    i5 = iOptInt;
                                    lVar.a(MIntegralConstans.NATIVE_INFO, string);
                                    i7 = i9;
                                    i4 = i7;
                                    iO = iIntValue;
                                    lVar.a("ad_num", String.valueOf(iO));
                                    lVar.a("ping_mode", "1");
                                    com.mintegral.msdk.b.b.a();
                                    aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                                    if (!com.mintegral.msdk.mtgnative.c.b.a(this.x)) {
                                        h.b(d, "没有param 参数 要传exclude_ids");
                                        jSONArray2 = new JSONArray();
                                        if (aVarB != null) {
                                            for (long j3 : jArrC) {
                                                jSONArray2.put(j3);
                                            }
                                        }
                                        if (jSONArray2.length() > 0) {
                                            lVar.a("exclude_ids", l.a(jSONArray2));
                                        }
                                    }
                                    jSONArray = new JSONArray();
                                    com.mintegral.msdk.base.controller.a.d();
                                    listG = com.mintegral.msdk.base.controller.a.g();
                                    if (listG != null) {
                                        it = listG.iterator();
                                        while (it.hasNext()) {
                                            jSONArray.put(it.next().longValue());
                                        }
                                    }
                                    if (jSONArray.length() > 0) {
                                        lVar.a("install_ids", l.a(jSONArray));
                                    }
                                    if (g.containsKey(str)) {
                                        iA = 0;
                                    } else {
                                        iA = 0;
                                    }
                                    if (i2 == 1) {
                                        lVar.a("ttc_ids", this.v);
                                    }
                                    if (!this.x.containsKey(MIntegralConstans.NATIVE_INFO)) {
                                        if (i2 == 1) {
                                            lVar.a("tnum", new StringBuilder().append(this.H).toString());
                                        }
                                    } else if (i2 == 1) {
                                        lVar.a("tnum", new StringBuilder().append(this.H).toString());
                                    }
                                    lVar.a("offset", String.valueOf(iA));
                                    lVar.a("ad_type", "42");
                                    lVar.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(i2));
                                    if (!TextUtils.isEmpty(com.mintegral.msdk.mtgnative.c.b.a(str))) {
                                        lVar.a("display_cids", com.mintegral.msdk.mtgnative.c.b.a(str));
                                    }
                                    if (Build.VERSION.SDK_INT >= 14) {
                                        if (this.x.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH)) {
                                            lVar.a("video_width", new StringBuilder().append(((Integer) this.x.get(MIntegralConstans.NATIVE_VIDEO_WIDTH)).intValue()).toString());
                                        }
                                        if (this.x.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT)) {
                                            lVar.a("video_height", new StringBuilder().append(((Integer) this.x.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT)).intValue()).toString());
                                        }
                                        lVar.a("video_version", MIntegralConstans.NATIVE_VIDEO_VERSION);
                                    }
                                    this.r = new e(this.s);
                                    this.r.a(1);
                                    this.r.c((int) j2);
                                    c0123c = new C0123c(i2);
                                    c0123c.a(str);
                                    c0123c.g(iIntValue);
                                    c0123c.e(i5);
                                    c0123c.f(i4);
                                    c0123c.d(iP);
                                    c0123c.a(adMobClickListener);
                                    c0123c.a((com.mintegral.msdk.base.common.e.d) this.r);
                                    c0123c.a(aVar);
                                    if (i2 == 1) {
                                        c0123c.f();
                                    } else {
                                        c0123c.f();
                                    }
                                    c0123c.a(com.mintegral.msdk.mtgnative.c.b.b(this.x));
                                    d dVar = new d(1, c0123c, i3, str);
                                    c0123c.a((Runnable) dVar);
                                    c0123c.h(i3);
                                    dVar.a(aVar);
                                    dVar.a(adMobClickListener);
                                    dVar.a(z);
                                    dVar.a(str);
                                    aVarA = null;
                                    if (i3 == 0) {
                                        if (i3 == 1) {
                                            aVarA = aVar2.a(com.mintegral.msdk.mtgnative.b.a.b, lVar, c0123c);
                                        }
                                    } else {
                                        aVarA = aVar2.a(com.mintegral.msdk.mtgnative.b.a.a, lVar, c0123c);
                                    }
                                    dVar.a(aVarA);
                                    this.p.postDelayed(dVar, j2);
                                }
                            }
                            i8 = iOptInt2;
                        }
                        try {
                            this.G = Math.max(iOptInt, i8);
                            string = jSONArray3.toString();
                            i9 = i8;
                            i5 = iOptInt;
                        } catch (JSONException e3) {
                            jSONException = e3;
                            h.d(d, com.mintegral.msdk.mtgnative.b.a.a(jSONException));
                            i9 = i8;
                            i5 = iOptInt;
                        }
                    } catch (JSONException e4) {
                        jSONException = e4;
                        i8 = 0;
                    }
                    lVar.a(MIntegralConstans.NATIVE_INFO, string);
                    i7 = i9;
                }
                i4 = i7;
                iO = iIntValue;
            } else if (iO == E || iO == 0) {
                i4 = 0;
                iO = iIntValue;
                i5 = 0;
            } else {
                i4 = 0;
                i5 = 0;
            }
            lVar.a("ad_num", String.valueOf(iO));
            lVar.a("ping_mode", "1");
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (!com.mintegral.msdk.mtgnative.c.b.a(this.x)) {
                h.b(d, "没有param 参数 要传exclude_ids");
                jSONArray2 = new JSONArray();
                if (aVarB != null && aVarB.aE() == 1 && (jArrC = com.mintegral.msdk.base.b.l.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).c()) != null) {
                    while (i6 < r7) {
                        jSONArray2.put(j3);
                    }
                }
                if (jSONArray2.length() > 0) {
                    lVar.a("exclude_ids", l.a(jSONArray2));
                }
            }
            jSONArray = new JSONArray();
            com.mintegral.msdk.base.controller.a.d();
            listG = com.mintegral.msdk.base.controller.a.g();
            if (listG != null && listG.size() > 0) {
                it = listG.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().longValue());
                }
            }
            if (jSONArray.length() > 0) {
                lVar.a("install_ids", l.a(jSONArray));
            }
            if (g.containsKey(str) || (iVar = g.get(str)) == null) {
                iA = 0;
            } else {
                switch (i2) {
                    case 1:
                        iA = iVar.b();
                        break;
                    case 2:
                        iA = iVar.a();
                        break;
                    default:
                        iA = iVar.b();
                        break;
                }
            }
            if (i2 == 1 && !TextUtils.isEmpty(this.v)) {
                lVar.a("ttc_ids", this.v);
            }
            if (!this.x.containsKey(MIntegralConstans.NATIVE_INFO) && i2 == 1) {
                lVar.a("tnum", new StringBuilder().append(this.G).toString());
            } else if (i2 == 1) {
                lVar.a("tnum", new StringBuilder().append(this.H).toString());
            }
            lVar.a("offset", String.valueOf(iA));
            lVar.a("ad_type", "42");
            lVar.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(i2));
            if (!TextUtils.isEmpty(com.mintegral.msdk.mtgnative.c.b.a(str))) {
                lVar.a("display_cids", com.mintegral.msdk.mtgnative.c.b.a(str));
            }
            if (Build.VERSION.SDK_INT >= 14) {
                if (this.x.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH) && (this.x.get(MIntegralConstans.NATIVE_VIDEO_WIDTH) instanceof Integer)) {
                    lVar.a("video_width", new StringBuilder().append(((Integer) this.x.get(MIntegralConstans.NATIVE_VIDEO_WIDTH)).intValue()).toString());
                }
                if (this.x.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT) && (this.x.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT) instanceof Integer)) {
                    lVar.a("video_height", new StringBuilder().append(((Integer) this.x.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT)).intValue()).toString());
                }
                lVar.a("video_version", MIntegralConstans.NATIVE_VIDEO_VERSION);
            }
            this.r = new e(this.s);
            this.r.a(1);
            this.r.c((int) j2);
            c0123c = new C0123c(i2);
            c0123c.a(str);
            c0123c.g(iIntValue);
            c0123c.e(i5);
            c0123c.f(i4);
            c0123c.d(iP);
            c0123c.a(adMobClickListener);
            c0123c.a((com.mintegral.msdk.base.common.e.d) this.r);
            c0123c.a(aVar);
            if (i2 == 1 || z) {
                c0123c.f();
            }
            c0123c.a(com.mintegral.msdk.mtgnative.c.b.b(this.x));
            d dVar2 = new d(1, c0123c, i3, str);
            c0123c.a((Runnable) dVar2);
            c0123c.h(i3);
            dVar2.a(aVar);
            dVar2.a(adMobClickListener);
            dVar2.a(z);
            dVar2.a(str);
            aVarA = null;
            if (i3 == 0) {
                if (i3 == 1) {
                    aVarA = aVar2.a(com.mintegral.msdk.mtgnative.b.a.b, lVar, c0123c);
                }
            } else {
                aVarA = aVar2.a(com.mintegral.msdk.mtgnative.b.a.a, lVar, c0123c);
            }
            dVar2.a(aVarA);
            this.p.postDelayed(dVar2, j2);
        } catch (Exception e5) {
            h.d(d, com.mintegral.msdk.mtgnative.b.a.a(e5));
            h.d(d, e5.getMessage());
        }
    }

    public static void a(int i2, String str) {
        i iVar;
        int iIntValue;
        if (g.containsKey(str)) {
            iVar = g.get(str);
        } else {
            iVar = new i();
        }
        int iIntValue2 = h.get(str).intValue();
        if (!i.containsKey(str)) {
            iIntValue = 1;
        } else {
            iIntValue = i.get(str).intValue();
        }
        switch (i2) {
            case 1:
                int iB = iVar.b() + iIntValue2;
                if (iB > iIntValue) {
                    iB = 0;
                }
                iVar.b(iB);
                break;
            case 2:
                int iA = iVar.a() + iIntValue2;
                iVar.a(iA <= iIntValue ? iA : 0);
                break;
        }
        g.put(str, iVar);
    }

    public static void b(int i2, String str) {
        if (g.containsKey(str)) {
            i iVar = g.get(str);
            switch (i2) {
                case 1:
                    iVar.b(0);
                    break;
                case 2:
                    iVar.a(0);
                    break;
            }
            g.put(str, iVar);
        }
    }

    /* JADX INFO: compiled from: NativePreloadController.java */
    /* JADX INFO: loaded from: classes3.dex */
    public class a implements com.mintegral.msdk.base.common.e.c, AdapterListener {
        private boolean b = false;
        private Runnable c;
        private int d;
        private String e;
        private com.mintegral.msdk.a.a.a f;
        private AdMobClickListener g;

        public a() {
        }

        public final void a(AdMobClickListener adMobClickListener) {
            this.g = adMobClickListener;
        }

        public final void a(com.mintegral.msdk.a.a.a aVar) {
            this.f = aVar;
        }

        public final void a(String str) {
            this.e = str;
        }

        public final void a(int i) {
            this.d = i;
        }

        @Override // com.mintegral.msdk.base.common.e.c
        public final void a_() {
            this.b = true;
        }

        public final void a(Runnable runnable) {
            this.c = runnable;
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onAdClicked(Campaign campaign) {
            if (this.g != null) {
                this.g.onAdMobClickListener(campaign);
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onAdLoaded(final List<Campaign> list) {
            c.a(true, this.f, (String) null);
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a.this.c != null) {
                        h.b(c.d, "REMOVE CANCEL TASK ON onAdLoaded");
                        c.this.p.removeCallbacks(a.this.c);
                    }
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        boolean z2 = false;
                        for (Campaign campaign : list) {
                            CampaignEx campaignEx = (CampaignEx) campaign;
                            c.a(c.this.C, campaign);
                            if (l.a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx.getPackageName())) {
                                if (com.mintegral.msdk.base.controller.a.c() != null) {
                                    com.mintegral.msdk.base.controller.a.c().add(new com.mintegral.msdk.base.entity.e(campaignEx.getId(), campaignEx.getPackageName()));
                                    z2 = true;
                                }
                            } else {
                                arrayList.add(campaignEx);
                            }
                        }
                        if (z2) {
                            com.mintegral.msdk.base.controller.a.d().f();
                        }
                        new HashMap().put(Long.valueOf(System.currentTimeMillis()), arrayList);
                        if (c.e.containsKey(a.this.d + "_" + a.this.e)) {
                            c.e.remove(a.this.d + "_" + a.this.e);
                        }
                        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(6);
                        if (bVarA != null) {
                            bVarA.a(a.this.e, arrayList);
                        }
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onError(final String str) {
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (!MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                        z = false;
                    } else {
                        Looper.prepare();
                        z = true;
                    }
                    if (!a.this.b) {
                        if (a.this.c != null) {
                            h.b(c.d, "REMOVE CANCEL TASK ON onError");
                            c.this.p.removeCallbacks(a.this.c);
                        }
                        c.this.a(str, a.this.d, a.this.e, a.this.f, a.this.g);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onFrameAdLoaded(final List<Frame> list) {
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (!MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                        z = false;
                    } else {
                        Looper.prepare();
                        z = true;
                    }
                    if (!a.this.b && a.this.c != null) {
                        h.b(c.d, "REMOVE CANCEL TASK ON onAdLoaded");
                        c.this.p.removeCallbacks(a.this.c);
                    }
                    if (list != null && list.size() > 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Iterator<CampaignEx> it2 = ((Frame) it.next()).getCampaigns().iterator();
                            while (it2.hasNext()) {
                                c.a(c.this.C, it2.next());
                            }
                        }
                        HashMap map = new HashMap();
                        map.put(Long.valueOf(System.currentTimeMillis()), list);
                        if (c.e.containsKey("1_" + a.this.e)) {
                            c.e.remove("1_" + a.this.e);
                        }
                        c.e.put("1_" + a.this.e, map);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.mtgnative.c.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NativePreloadController.java */
    /* JADX INFO: loaded from: classes3.dex */
    public class C0123c extends com.mintegral.msdk.mtgnative.d.a.b implements com.mintegral.msdk.base.common.e.c {
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private String g;
        private AdMobClickListener h;
        private com.mintegral.msdk.base.common.e.d j;
        private Runnable l;
        private com.mintegral.msdk.a.a.a n;
        private List<String> i = null;
        private boolean k = false;
        private boolean m = true;

        public final void a(AdMobClickListener adMobClickListener) {
            this.h = adMobClickListener;
        }

        public final void a(String str) {
            this.g = str;
        }

        public final void a(List<String> list) {
            this.i = list;
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void a(long j) {
            super.a(j);
            if (this.j != null) {
                this.j.a(String.valueOf(j));
            }
        }

        public final void d(int i) {
            this.f = i;
        }

        public final void e(int i) {
            this.d = i;
        }

        public final void f(int i) {
            this.e = i;
        }

        public final void g(int i) {
            this.c = i;
        }

        public C0123c(int i) {
            this.b = i;
        }

        public final void a(com.mintegral.msdk.base.common.e.d dVar) {
            this.j = dVar;
        }

        public final void a(com.mintegral.msdk.a.a.a aVar) {
            this.n = aVar;
        }

        public final void f() {
            this.m = true;
        }

        @Override // com.mintegral.msdk.base.common.e.c
        public final void a_() {
            this.k = true;
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void a(final CampaignUnit campaignUnit) {
            c.c(c.this);
            c.a(true, this.n, (String) null);
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                        Looper.prepare();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (C0123c.this.l != null) {
                        h.b(c.d, "REMOVE CANCEL TASK ON SUCCESS");
                        c.this.p.removeCallbacks(C0123c.this.l);
                    }
                    h.d(c.d, "onSuccess");
                    l.a((List<CampaignEx>) campaignUnit.getAds());
                    if (c.e.containsKey("0_" + C0123c.this.g)) {
                        c.e.remove("0_" + C0123c.this.g);
                    }
                    if (C0123c.this.j != null && campaignUnit.getAds().size() > 0) {
                        C0123c.this.j.b(campaignUnit.getAds().size());
                        C0123c.this.j.a();
                    }
                    if (C0123c.this.f > 0) {
                        if (campaignUnit.ads.size() > C0123c.this.f) {
                            C0123c.this.c = C0123c.this.f;
                        } else {
                            C0123c.this.c = campaignUnit.ads.size();
                        }
                    } else if (C0123c.this.f == -1) {
                        C0123c.this.c = 0;
                    } else if (C0123c.this.f == -3) {
                        C0123c.this.c = campaignUnit.ads.size();
                    } else if (C0123c.this.f == -2) {
                        if (campaignUnit.getTemplate() == 3) {
                            if (C0123c.this.e != 0) {
                                C0123c.this.c = C0123c.this.e;
                            }
                        } else if (C0123c.this.d != 0) {
                            C0123c.this.c = C0123c.this.d;
                        }
                        if (C0123c.this.c <= 0) {
                            C0123c.this.c = ((Integer) c.h.get(C0123c.this.g)).intValue();
                        }
                    }
                    if (campaignUnit.ads.size() < C0123c.this.c) {
                        C0123c.this.c = campaignUnit.ads.size();
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z2 = false;
                    for (int i = 0; i < campaignUnit.ads.size(); i++) {
                        CampaignEx campaignEx = campaignUnit.ads.get(i);
                        campaignEx.setCampaignUnitId(C0123c.this.g);
                        boolean zA = l.a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx.getPackageName());
                        if (zA && com.mintegral.msdk.base.controller.a.c() != null) {
                            com.mintegral.msdk.base.controller.a.c().add(new com.mintegral.msdk.base.entity.e(campaignEx.getId(), campaignEx.getPackageName()));
                            z2 = true;
                        }
                        if (arrayList.size() < C0123c.this.c && campaignEx.getOfferType() != 99) {
                            if (!zA) {
                                arrayList.add(campaignEx);
                                if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                    arrayList2.add(campaignEx);
                                }
                            } else if (l.a(campaignEx)) {
                                arrayList.add(campaignEx);
                                if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                    arrayList2.add(campaignEx);
                                }
                            }
                        }
                        c.a(c.this.C, campaignEx);
                    }
                    c.a(arrayList2, C0123c.this.g);
                    if (z2) {
                        com.mintegral.msdk.base.controller.a.d().f();
                    }
                    com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1);
                    if (bVarA != null) {
                        bVarA.a(C0123c.this.g, arrayList);
                    }
                    c.a(C0123c.this.b, C0123c.this.g);
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void a(final int i, final String str) {
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (!MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                        z = false;
                    } else {
                        Looper.prepare();
                        z = true;
                    }
                    if (!C0123c.this.k) {
                        if (C0123c.this.l != null) {
                            h.b(c.d, "REMOVE CANCEL TASK ON onFailed");
                            c.this.p.removeCallbacks(C0123c.this.l);
                        }
                        if (C0123c.this.g() == 1 || C0123c.this.m) {
                            c.this.a(str, C0123c.this.g(), C0123c.this.g, C0123c.this.n, C0123c.this.h);
                        }
                    } else if (C0123c.this.m) {
                        c.this.a(str, C0123c.this.g(), C0123c.this.g, C0123c.this.n, C0123c.this.h);
                    }
                    if (i == -1) {
                        c.b(C0123c.this.b, C0123c.this.g);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }

        public final void a(Runnable runnable) {
            this.l = runnable;
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void b(final List<Frame> list) {
            c.a(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.c.3
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (!MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                        z = false;
                    } else {
                        Looper.prepare();
                        z = true;
                    }
                    if (!C0123c.this.k && C0123c.this.l != null) {
                        h.b(c.d, "REMOVE CANCEL TASK ON onAdLoaded");
                        c.this.p.removeCallbacks(C0123c.this.l);
                    }
                    if (C0123c.this.j != null && list.size() > 0) {
                        C0123c.this.j.b(list.size());
                        C0123c.this.j.a();
                    }
                    if (list != null && list.size() > 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Iterator<CampaignEx> it2 = ((Frame) it.next()).getCampaigns().iterator();
                            while (it2.hasNext()) {
                                c.a(c.this.C, it2.next());
                            }
                        }
                        HashMap map = new HashMap();
                        map.put(Long.valueOf(System.currentTimeMillis()), list);
                        if (c.e.containsKey("1_" + C0123c.this.g)) {
                            c.e.remove("1_" + C0123c.this.g);
                        }
                        c.e.put("1_" + C0123c.this.g, map);
                    }
                    if (Looper.myLooper() != null && z) {
                        Looper.loop();
                    }
                }
            }));
        }
    }

    public final void a(String str, int i2, String str2, com.mintegral.msdk.a.a.a aVar, AdMobClickListener adMobClickListener) {
        Log.e(d, str);
        try {
            if ((this.a != null && this.a.size() <= 0) || this.a == null) {
                a(false, aVar, str);
            } else {
                a(i2, this.n, str2, aVar, adMobClickListener);
            }
        } catch (Exception e2) {
            if (MIntegralConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: NativePreloadController.java */
    /* JADX INFO: loaded from: classes3.dex */
    public class d implements Runnable {
        private int b;
        private com.mintegral.msdk.base.common.e.c c;
        private com.mintegral.msdk.base.common.e.a d;
        private int e;
        private String f;
        private com.mintegral.msdk.a.a.a g;
        private boolean h = false;
        private AdMobClickListener i;

        public final void a(AdMobClickListener adMobClickListener) {
            this.i = adMobClickListener;
        }

        public final void a(boolean z) {
            this.h = z;
        }

        public final void a(com.mintegral.msdk.a.a.a aVar) {
            this.g = aVar;
        }

        public final void a(String str) {
            this.f = str;
        }

        public d(int i, com.mintegral.msdk.base.common.e.c cVar, int i2, String str) {
            this.b = i;
            this.c = cVar;
            this.e = i2;
            this.f = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h.b(c.d, "cancel task adsource is = " + this.b);
            this.c.a_();
            switch (this.b) {
                case 1:
                    c.c(c.this);
                    if (this.h || this.e == 1) {
                        c.this.a("REQUEST_TIMEOUT", this.e, this.f, this.g, this.i);
                        return;
                    }
                    return;
                case 2:
                    c.this.a("REQUEST_TIMEOUT", this.e, this.f, this.g, this.i);
                    if (this.d != null) {
                    }
                    return;
                case 3:
                case 4:
                case 5:
                default:
                    return;
                case 6:
                    c.this.a("REQUEST_TIMEOUT", this.e, this.f, this.g, this.i);
                    if (c.this.z != null && this.e == 1) {
                        c.this.z.b();
                    }
                    break;
                case 7:
                    break;
            }
            c.this.a("REQUEST_TIMEOUT", this.e, this.f, this.g, this.i);
            if (c.this.y != null && this.e == 1) {
                c.this.y.b();
            }
        }

        public final void a(com.mintegral.msdk.base.common.e.a aVar) {
            this.d = aVar;
        }
    }

    public static Map<String, Map<Long, Object>> a() {
        return e;
    }

    public static Map<String, Boolean> b() {
        return f;
    }

    public static Map<String, i> c() {
        return g;
    }

    public static Map<String, Integer> d() {
        return h;
    }

    public static Map<String, Integer> e() {
        return i;
    }

    private void a(final int i2, final long j2, final int i3, final String str, final boolean z, final com.mintegral.msdk.a.a.a aVar, final AdMobClickListener adMobClickListener) {
        final UUID uuidL = com.mintegral.msdk.base.utils.c.l();
        if (uuidL == null) {
            this.J.put(str + "_" + z + "_ttc", false);
            this.J.put(str + "_" + z + "_post", false);
        } else {
            this.J.put(uuidL + str + "_" + z + "_ttc", false);
            this.J.put(uuidL + str + "_" + z + "_post", false);
        }
        final com.mintegral.msdk.base.common.e.a aVar2 = new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.mtgnative.c.c.2
            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                if (c.this.w == null) {
                    c.this.w = com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i());
                }
                com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(c.this.w);
                dVarA.c();
                c.this.v = dVarA.a(str);
                if (c.this.J != null && !c.this.J.isEmpty()) {
                    if (uuidL == null && c.this.J.containsKey(str + "_" + z + "_ttc")) {
                        c.this.J.put(str + "_" + z + "_ttc", true);
                    } else if (uuidL != null && c.this.J.containsKey(uuidL + str + "_" + z + "_ttc")) {
                        c.this.J.put(uuidL + str + "_" + z + "_ttc", true);
                    }
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        this.p.postDelayed(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.mtgnative.c.c.3
            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                boolean zBooleanValue = false;
                if (c.this.J != null && !c.this.J.isEmpty()) {
                    if (c.this.J.containsKey(str + "_" + z + "_ttc")) {
                        zBooleanValue = ((Boolean) c.this.J.get(str + "_" + z + "_ttc")).booleanValue();
                        c.this.J.remove(str + "_" + z + "_ttc");
                    }
                    if (c.this.J.containsKey(uuidL + str + "_" + z + "_ttc")) {
                        zBooleanValue = ((Boolean) c.this.J.get(uuidL + str + "_" + z + "_ttc")).booleanValue();
                        c.this.J.remove(uuidL + str + "_" + z + "_ttc");
                    }
                }
                if (!zBooleanValue) {
                    c.this.p.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c.this.J != null && !c.this.J.isEmpty()) {
                                if (c.this.J.containsKey(str + "_" + z + "_post")) {
                                    c.this.J.put(str + "_" + z + "_post", true);
                                }
                                if (c.this.J.containsKey(uuidL + str + "_" + z + "_post")) {
                                    c.this.J.put(uuidL + str + "_" + z + "_post", true);
                                }
                            }
                            if (c.this.I != null) {
                                c.this.I.a(aVar2);
                            }
                            c cVar = c.this;
                            int i4 = i2;
                            long j3 = j2;
                            int i5 = i3;
                            com.mintegral.msdk.b.d unused = c.this.n;
                            cVar.a(i4, j3, i5, str, aVar, z, adMobClickListener);
                        }
                    });
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        }, 90000L);
        com.mintegral.msdk.base.common.e.a.b bVar = new com.mintegral.msdk.base.common.e.a.b() { // from class: com.mintegral.msdk.mtgnative.c.c.4
            @Override // com.mintegral.msdk.base.common.e.a.b
            public final void a(int i4) {
                if (i4 == com.mintegral.msdk.base.common.e.a.EnumC0110a.e) {
                    c.this.p.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.c.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean zBooleanValue = false;
                            if (c.this.J != null && !c.this.J.isEmpty()) {
                                if (c.this.J.containsKey(str + "_" + z + "_post")) {
                                    zBooleanValue = ((Boolean) c.this.J.get(str + "_" + z + "_post")).booleanValue();
                                    c.this.J.remove(str + "_" + z + "_post");
                                }
                                if (c.this.J.containsKey(uuidL + str + "_" + z + "_post")) {
                                    zBooleanValue = ((Boolean) c.this.J.get(uuidL + str + "_" + z + "_post")).booleanValue();
                                    c.this.J.remove(uuidL + str + "_" + z + "_post");
                                }
                            }
                            if (!zBooleanValue) {
                                c cVar = c.this;
                                int i5 = i2;
                                long j3 = j2;
                                int i6 = i3;
                                com.mintegral.msdk.b.d unused = c.this.n;
                                cVar.a(i5, j3, i6, str, aVar, z, adMobClickListener);
                            }
                        }
                    });
                }
            }
        };
        if (this.I == null) {
            this.I = new com.mintegral.msdk.base.common.e.b(com.mintegral.msdk.base.controller.a.d().i());
        }
        if (this.I != null) {
            this.I.a(aVar2, bVar);
        }
    }

    public static void a(boolean z, com.mintegral.msdk.a.a.a aVar, String str) {
        if (z) {
            if (aVar != null && !aVar.a()) {
                aVar.b();
                aVar.onPreloadSucceed();
                return;
            }
            return;
        }
        if (aVar != null && !aVar.a()) {
            aVar.b();
            aVar.onPreloadFaild(str);
        }
    }

    public static void a(boolean z, Campaign campaign) {
        if (campaign != null) {
            if (z && campaign.getIconDrawable() == null) {
                campaign.loadIconUrlAsyncWithBlock(null);
            }
            if (z && campaign.getBigDrawable() == null) {
                campaign.loadImageUrlAsyncWithBlock(null);
            }
        }
    }

    public static void a(Thread thread) {
        if (!MIntegralConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            MintegralThreadBridge.threadStart(thread);
        }
    }

    static /* synthetic */ void a(List list, String str) {
        try {
            if (list.size() > 0) {
                try {
                    Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView");
                    Class.forName("com.mintegral.msdk.videocommon.download.c");
                    Class<?> cls = Class.forName("com.mintegral.msdk.videocommon.download.c");
                    Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                    if (objInvoke != null) {
                        cls.getMethod("createUnitCache", Context.class, String.class, List.class, Integer.TYPE, Class.forName("com.mintegral.msdk.videocommon.listener.a")).invoke(objInvoke, com.mintegral.msdk.base.controller.a.d().i(), str, list, 1, null);
                        cls.getMethod("load", String.class).invoke(objInvoke, str);
                    }
                } catch (Exception e2) {
                    h.d(d, "please import the videocommon aar");
                }
            } else {
                h.b(d, "onload 不用下载视频素材 size为0");
            }
        } catch (Exception e3) {
            h.d(d, com.mintegral.msdk.mtgnative.b.a.a(e3));
        }
    }
}
