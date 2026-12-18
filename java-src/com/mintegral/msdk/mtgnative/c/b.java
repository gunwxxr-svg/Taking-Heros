package com.mintegral.msdk.mtgnative.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.adapter.MyTargetAdapter;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.k;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.out.AdapterListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.MtgNativeHandler;
import com.mintegral.msdk.out.NativeListener;
import com.mintegral.msdk.videocommon.download.j;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeController.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static Map<String, List<String>> F;
    private static boolean G;
    private static boolean ab;
    public static Map<String, Long> c;
    private static final String e = null;
    private static Handler r;
    private String A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private int H;
    private int I;
    private int J;
    private int K;
    private com.mintegral.msdk.mtgnative.c.e L;
    private com.mintegral.msdk.base.entity.f M;
    private boolean N;
    private com.mintegral.msdk.base.common.e.b O;
    private Map<String, Boolean> P;
    private List<com.mintegral.msdk.mtgnative.c.a> Q;
    private List<com.mintegral.msdk.mtgnative.c.a.InterfaceC0121a> R;
    private int S;
    private String T;
    private i U;
    private int V;
    private boolean W;
    private c X;
    private boolean Y;
    private boolean Z;
    protected List<Integer> a;
    private Timer aa;
    private com.mintegral.msdk.b.d ac;
    private long ad;
    private int ae;
    private int af;
    private boolean ag;
    private int ah;
    private int ai;
    private boolean aj;
    protected List<Integer> b;
    Map<String, Object> d;
    private com.mintegral.msdk.b.c f;
    private MtgNativeHandler g;
    private Context h;
    private String i;
    private Queue<Integer> j;
    private Queue<Long> k;
    private String l;
    private String m;
    private String n;
    private com.mintegral.msdk.base.adapter.a o;
    private String p;
    private MyTargetAdapter q;
    private com.mintegral.msdk.base.common.d.a s;
    private String t;
    private com.mintegral.msdk.click.a u;
    private int v;
    private int w;
    private int x;
    private int y;
    private String z;

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface d {
        void a();
    }

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/c/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/c/b;-><clinit>()V");
            safedk_b_clinit_fa126a63c6708c40c354d13f188daa9a();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/c/b;-><clinit>()V");
        }
    }

    static /* synthetic */ boolean b(b bVar) {
        bVar.D = true;
        return true;
    }

    static /* synthetic */ boolean i(b bVar) {
        bVar.ag = true;
        return true;
    }

    static /* synthetic */ boolean s(b bVar) {
        bVar.C = true;
        return true;
    }

    static void safedk_b_clinit_fa126a63c6708c40c354d13f188daa9a() {
        e = b.class.getSimpleName();
        F = new LinkedHashMap();
        c = new HashMap();
        ab = false;
    }

    public b() {
        this.v = 1;
        this.w = 1;
        this.x = -1;
        this.y = 0;
        this.z = "both";
        this.C = false;
        this.D = false;
        this.E = false;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.P = new HashMap();
        this.S = 1;
        this.T = "";
        this.V = 2;
    }

    public b(MtgNativeHandler mtgNativeHandler, Map<String, Object> map, Context context) {
        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA;
        List<Campaign> listB = null;
        this.v = 1;
        this.w = 1;
        this.x = -1;
        this.y = 0;
        this.z = "both";
        this.C = false;
        this.D = false;
        this.E = false;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.P = new HashMap();
        this.S = 1;
        this.T = "";
        this.V = 2;
        this.h = context;
        this.d = map;
        this.f = new com.mintegral.msdk.b.c();
        this.g = mtgNativeHandler;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.i = (String) map.get(MIntegralConstans.PROPERTIES_UNIT_ID);
        if (TextUtils.isEmpty(this.i)) {
            com.mintegral.msdk.base.utils.h.c(e, "load error,make sure you have correct unitid");
            return;
        }
        if (map.containsKey(MIntegralConstans.PREIMAGE)) {
            G = ((Boolean) map.get(MIntegralConstans.PREIMAGE)).booleanValue();
        }
        if (map.containsKey(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE) && (map.get(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE) instanceof Boolean)) {
            this.W = ((Boolean) map.get(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE)).booleanValue();
        }
        this.j = new LinkedList();
        this.k = new LinkedList();
        this.O = new com.mintegral.msdk.base.common.e.b(this.h);
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        r = new Handler() { // from class: com.mintegral.msdk.mtgnative.c.b.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    if (message.what == 0) {
                        b.this.s.a(message.arg1, (String) message.obj);
                    }
                    if (message.what == 1) {
                        b.b(b.this);
                        com.mintegral.msdk.base.utils.h.b(b.e, "time out return");
                        b bVar = b.this;
                        String str = b.this.i;
                        int unused = b.this.w;
                        List<Campaign> listB2 = bVar.b(str);
                        if (!b.this.C) {
                            com.mintegral.msdk.base.utils.h.b(b.e, "time out return isReturn = " + b.this.C);
                            b.this.a(listB2);
                        }
                    }
                } catch (Exception e2) {
                    com.mintegral.msdk.base.utils.h.d(b.e, com.mintegral.msdk.mtgnative.b.a.a(e2));
                }
            }
        };
        if (map.containsKey(MIntegralConstans.ID_FACE_BOOK_PLACEMENT)) {
            this.l = (String) map.get(MIntegralConstans.ID_FACE_BOOK_PLACEMENT);
        } else {
            this.l = com.mintegral.msdk.base.controller.a.d().j();
        }
        if (map.containsKey(MIntegralConstans.ID_ADMOB_UNITID)) {
            this.m = (String) map.get(MIntegralConstans.ID_ADMOB_UNITID);
        }
        if (map.containsKey("admob_type")) {
            this.z = (String) map.get("admob_type");
        }
        if (map.containsKey(MIntegralConstans.ID_MY_TARGET_AD_UNITID)) {
            this.n = (String) map.get(MIntegralConstans.ID_MY_TARGET_AD_UNITID);
        }
        if (map.containsKey(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY)) {
            this.A = (String) map.get(MIntegralConstans.PROPERTIES_API_REUQEST_CATEGORY);
        }
        if (map.containsKey(MIntegralConstans.FB_MEDIA_CACHE_FLAG)) {
            this.N = ((Boolean) map.get(MIntegralConstans.FB_MEDIA_CACHE_FLAG)).booleanValue();
        }
        try {
            if (!(com.mintegral.msdk.mtgnative.c.c.b().containsKey(this.i) ? com.mintegral.msdk.mtgnative.c.c.b().get(this.i).booleanValue() : false)) {
                if (map.containsKey("ad_num")) {
                    int iIntValue = ((Integer) map.get("ad_num")).intValue();
                    iIntValue = iIntValue <= 0 ? 1 : iIntValue;
                    iIntValue = iIntValue > 10 ? 10 : iIntValue;
                    this.w = iIntValue;
                    this.v = iIntValue;
                }
                if (map.containsKey(MIntegralConstans.PROPERTIES_AD_FRAME_NUM)) {
                    this.J = ((Integer) map.get(MIntegralConstans.PROPERTIES_AD_FRAME_NUM)).intValue();
                }
            } else if (com.mintegral.msdk.mtgnative.c.c.d().containsKey(this.i)) {
                this.w = com.mintegral.msdk.mtgnative.c.c.d().get(this.i).intValue();
                if (map.containsKey("ad_num")) {
                    int iIntValue2 = ((Integer) map.get("ad_num")).intValue();
                    this.H = iIntValue2;
                    this.v = iIntValue2;
                }
                if (map.containsKey(MIntegralConstans.PROPERTIES_AD_FRAME_NUM)) {
                    int iIntValue3 = ((Integer) map.get(MIntegralConstans.PROPERTIES_AD_FRAME_NUM)).intValue();
                    this.I = iIntValue3;
                    this.J = iIntValue3;
                }
            }
        } catch (Exception e2) {
            com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e2));
        }
        this.s = new com.mintegral.msdk.base.common.d.a(this.h);
        this.u = new com.mintegral.msdk.click.a(this.h, this.i);
        try {
            Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView");
            Class.forName("com.mintegral.msdk.videocommon.download.c");
            this.Z = true;
            if (this.d != null && (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH) || this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT) || map.containsKey(MIntegralConstans.NATIVE_VIDEO_SUPPORT))) {
                this.Y = true;
            }
            com.mintegral.msdk.mtgnative.c.d.a(this.h, this.i);
            com.mintegral.msdk.base.utils.e.b();
            if (!TextUtils.isEmpty(this.i)) {
                com.mintegral.msdk.base.b.f.a(i.a(this.h)).c();
                int iC = c(map.containsKey(MIntegralConstans.NATIVE_INFO) ? (String) map.get(MIntegralConstans.NATIVE_INFO) : null);
                String str = this.i;
                iC = iC <= 0 ? this.v : iC;
                com.mintegral.msdk.b.b.a();
                this.ac = com.mintegral.msdk.b.b.c("", str);
                if (this.ac == null) {
                    this.ac = com.mintegral.msdk.b.d.b(str);
                }
                this.a = this.ac.r();
                if (this.a != null && this.a.size() > 0 && this.a.contains(1) && (bVarA = com.mintegral.msdk.mtgnative.a.f.a(1)) != null) {
                    listB = bVarA.b(str, iC);
                }
                if (listB != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < listB.size(); i++) {
                        CampaignEx campaignEx = (CampaignEx) listB.get(i);
                        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                            arrayList.add(campaignEx);
                        }
                    }
                    if (arrayList.size() > 0) {
                        Class<?> cls = Class.forName("com.mintegral.msdk.videocommon.download.c");
                        Class<?> cls2 = Class.forName("com.mintegral.msdk.videocommon.listener.a");
                        Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                        cls.getMethod("createUnitCache", Context.class, String.class, List.class, Integer.TYPE, cls2).invoke(objInvoke, context, this.i, arrayList, 1, null);
                        cls.getMethod("load", String.class).invoke(objInvoke, this.i);
                    }
                }
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.d(e, "please import the nativex aar");
        }
    }

    private static int c(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e2) {
            com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e2));
        }
        return 0;
    }

    private static void a(String str, String str2) {
        if (F.containsKey(str)) {
            List<String> list = F.get(str);
            if (list.size() == 20) {
                list.remove(0);
            }
            list.add(str2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        F.put(str, arrayList);
    }

    public static String a(String str) {
        List<String> list = F.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.toString();
    }

    private void b(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.arg1 = i;
        messageObtain.obj = this.i;
        r.sendMessage(messageObtain);
    }

    public final void a(int i) {
        String str;
        String str2;
        this.C = false;
        this.D = false;
        this.E = false;
        this.ag = false;
        this.B = false;
        this.X = null;
        if (c != null && c.size() > 0) {
            c.clear();
        }
        if (!((com.mintegral.msdk.mtgnative.c.c.b() == null || !com.mintegral.msdk.mtgnative.c.c.b().containsKey(this.i)) ? false : com.mintegral.msdk.mtgnative.c.c.b().get(this.i).booleanValue()) || i != 1 || !c(i)) {
            if (this.d.containsKey("app_id") && this.d.containsKey(MIntegralConstans.APP_KEY) && this.d.containsKey(MIntegralConstans.KEY_WORD)) {
                str2 = (String) this.d.get("app_id");
                str = (String) this.d.get(MIntegralConstans.APP_KEY);
            } else {
                str = null;
                str2 = null;
            }
            this.f.a(this.h, str2, str, this.i);
            com.mintegral.msdk.b.b.a();
            this.ac = com.mintegral.msdk.b.b.c(str2, this.i);
            if (this.ac == null) {
                this.ac = com.mintegral.msdk.b.d.b(this.i);
            } else {
                if (!TextUtils.isEmpty(this.ac.q())) {
                    this.l = this.ac.q();
                }
                if (!TextUtils.isEmpty(this.ac.m())) {
                    this.m = this.ac.m();
                }
                if (!TextUtils.isEmpty(this.ac.l())) {
                    this.n = this.ac.l();
                }
            }
            com.mintegral.msdk.mtgnative.c.c.e().put(this.i, Integer.valueOf(this.ac.u() * this.w));
            this.a = this.ac.r();
            this.b = this.ac.s();
            this.af = this.ac.o();
            this.ae = this.ac.p();
            this.M = new com.mintegral.msdk.base.entity.f();
            this.M.b(this.i);
            this.w = this.v;
            if (this.a == null || this.a.size() == 0) {
                MtgNativeHandler.AdListenerProxy adListener = this.g.getAdListener();
                if (adListener != null) {
                    this.C = true;
                    adListener.onAdLoadError("don't have sorceList");
                    return;
                }
                return;
            }
            if (this.d.containsKey(MIntegralConstans.NATIVE_INFO) && this.p == null) {
                this.p = (String) this.d.get(MIntegralConstans.NATIVE_INFO);
                try {
                    if (this.p != null) {
                        JSONArray jSONArray = new JSONArray(this.p);
                        if (jSONArray.length() > 0) {
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                JSONObject jSONObject = (JSONObject) jSONArray.opt(i2);
                                int iOptInt = jSONObject.optInt("id", 0);
                                if (2 == iOptInt) {
                                    this.ah = jSONObject.optInt("ad_num");
                                    if (this.af > 0) {
                                        jSONObject.remove("ad_num");
                                        jSONObject.put("ad_num", this.af);
                                    }
                                } else if (3 == iOptInt) {
                                    this.ai = jSONObject.optInt("ad_num");
                                    if (this.af > 0) {
                                        jSONObject.remove("ad_num");
                                        jSONObject.put("ad_num", this.af);
                                    }
                                }
                            }
                        }
                        this.S = Math.max(this.ah, this.ai);
                        this.p = jSONArray.toString();
                    }
                } catch (JSONException e2) {
                    com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e2));
                }
            }
            if ((!this.a.contains(1) || this.a.get(0).intValue() == 1) && i == 0 && a(b(this.i))) {
                return;
            }
            this.aj = true;
            if (this.a.contains(1) && i == 0 && this.a.get(0).intValue() != 1) {
                int iIntValue = this.a.get(0).intValue();
                com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(iIntValue);
                if (iIntValue == 2 && this.d.containsKey(MIntegralConstans.NATIVE_INFO)) {
                    this.w = this.S;
                } else {
                    this.w = this.v;
                }
                if (bVarA != null && a(a(iIntValue, bVarA.b(this.i, this.w)))) {
                    return;
                }
                this.B = false;
                this.aj = false;
                try {
                    a(this.b.get(this.a.indexOf(1)).intValue() * 1000, i, false, this.i);
                } catch (Exception e3) {
                }
            }
            r.sendEmptyMessageDelayed(1, this.ac.k() * 1000);
            if (this.a != null && this.a.size() > 0) {
                if (this.j != null && this.j.size() > 0) {
                    com.mintegral.msdk.base.utils.h.b(e, "setRequestQueue clear requestqueue");
                    this.j.clear();
                }
                for (Integer num : this.a) {
                    if (this.j != null) {
                        this.j.add(num);
                    }
                }
            }
            if (this.b != null && this.b.size() > 0) {
                if (this.k != null && this.k.size() > 0) {
                    this.k.clear();
                }
                for (Integer num2 : this.b) {
                    if (this.k != null) {
                        this.k.add(Long.valueOf(num2.intValue() * 1000));
                    }
                }
            }
            d(i);
        }
    }

    private boolean c(int i) {
        int iMin;
        int i2;
        int iOptInt;
        int iOptInt2;
        MtgNativeHandler.AdListenerProxy adListener;
        int i3 = 0;
        if (!com.mintegral.msdk.mtgnative.c.c.b().containsKey(this.i) || !com.mintegral.msdk.mtgnative.c.c.b().get(this.i).booleanValue()) {
            return false;
        }
        Map<String, Map<Long, Object>> mapA = com.mintegral.msdk.mtgnative.c.c.a();
        Map<Long, Object> map = mapA.get(i + "_" + this.i);
        Integer num = com.mintegral.msdk.mtgnative.c.c.d().get(this.i);
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (num != null) {
            this.w = num.intValue();
        }
        if (map == null || map.size() <= 0) {
            return false;
        }
        Long next = map.keySet().iterator().next();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        if (jCurrentTimeMillis - next.longValue() >= aVarB.az() * 1000) {
            mapA.remove(i + "_" + this.i);
            return false;
        }
        if (i == 1) {
            List<Frame> list = (List) map.get(next);
            if (list == null || list.size() <= 0 || (adListener = this.g.getAdListener()) == null) {
                return false;
            }
            if (this.J >= list.size()) {
                mapA.remove(i + "_" + this.i);
                adListener.onAdFramesLoaded(list);
                return true;
            }
            if (this.J == 0) {
                return false;
            }
            List<Frame> listSubList = list.subList(0, this.I);
            adListener.onAdFramesLoaded(list);
            list.removeAll(listSubList);
            map.put(next, listSubList);
            ArrayList arrayList = new ArrayList();
            for (Frame frame : list) {
                if (i3 >= this.J) {
                    arrayList.add(frame);
                }
                i3++;
            }
            map.put(next, arrayList);
            mapA.put(i + "_" + this.i, map);
            adListener.onAdFramesLoaded(listSubList);
            return true;
        }
        List list2 = (List) map.get(next);
        if (list2 == null || list2.size() <= 0) {
            return false;
        }
        List<Campaign> arrayList2 = new ArrayList<>();
        if (((CampaignEx) list2.get(0)).getType() == 1) {
            if (TextUtils.isEmpty(this.p)) {
                iMin = Math.min(this.H, list2.size());
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(this.p);
                    if (jSONArray.length() > 0) {
                        i2 = 0;
                        iOptInt = 0;
                        int i4 = 0;
                        while (i4 < jSONArray.length()) {
                            JSONObject jSONObject = (JSONObject) jSONArray.opt(i4);
                            int iOptInt3 = jSONObject.optInt("id", 0);
                            if (2 == iOptInt3) {
                                iOptInt = jSONObject.optInt("ad_num");
                                iOptInt2 = i2;
                            } else {
                                iOptInt2 = 3 == iOptInt3 ? jSONObject.optInt("ad_num") : i2;
                            }
                            i4++;
                            i2 = iOptInt2;
                        }
                    } else {
                        i2 = 0;
                        iOptInt = 0;
                    }
                    if (3 == ((CampaignEx) list2.get(0)).getTemplate()) {
                        iMin = Math.min(i2, list2.size());
                    } else {
                        iMin = Math.min(iOptInt, list2.size());
                    }
                } catch (Exception e2) {
                    com.mintegral.msdk.base.utils.h.d(e, "load from catch error in get nativeinfo adnum");
                    iMin = 0;
                }
            }
            if (iMin <= 0) {
                return false;
            }
            Iterator it = list2.iterator();
            while (it.hasNext() && i3 != iMin) {
                CampaignEx campaignEx = (CampaignEx) it.next();
                campaignEx.getTemplate();
                arrayList2.add(campaignEx);
                it.remove();
                i3++;
            }
        } else {
            int iMin2 = Math.min(this.H, list2.size());
            if (iMin2 <= 0) {
                return false;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext() && i3 != iMin2) {
                CampaignEx campaignEx2 = (CampaignEx) it2.next();
                campaignEx2.getTemplate();
                arrayList2.add(campaignEx2);
                it2.remove();
                i3++;
            }
        }
        a(arrayList2);
        return true;
    }

    private void d(int i) {
        com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA;
        boolean zA = true;
        if (this.j != null && this.j.size() > 0) {
            int iIntValue = this.j.poll().intValue();
            this.ad = MIntegralConstans.REQUEST_TIME_OUT;
            if (this.k != null && this.k.size() > 0) {
                this.ad = this.k.poll().longValue();
            }
            com.mintegral.msdk.base.utils.h.b(e, "start queue adsource = " + iIntValue);
            long j = this.ad;
            if (i == 0 && (bVarA = com.mintegral.msdk.mtgnative.a.f.a(iIntValue)) != null) {
                if ((iIntValue == 1 || iIntValue == 2) && this.d.containsKey(MIntegralConstans.NATIVE_INFO)) {
                    this.w = this.S;
                } else {
                    this.w = this.v;
                }
                if (a(a(iIntValue, bVarA.b(this.i, this.w)))) {
                    return;
                }
            }
            this.B = false;
            switch (iIntValue) {
                case 1:
                    a(j, i, true, this.i);
                    break;
                case 2:
                    a(2, j, i);
                    break;
                case 3:
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB != null && aVarB.aM()) {
                        zA = l.a();
                    }
                    if (!zA) {
                        com.mintegral.msdk.base.utils.h.c(e, "do not install facebook app load api offer");
                        a("do not install facebook app load next offer", i);
                    }
                    break;
                case 4:
                case 5:
                default:
                    a(iIntValue, j, i);
                    break;
                case 6:
                    try {
                        Class.forName("com.google.android.gms.ads.AdLoader");
                        Class.forName("com.google.android.gms.ads.formats.NativeCustomTemplateAd");
                        com.mintegral.msdk.base.utils.h.b(e, "START LOAD ADMOB");
                        this.o = new com.mintegral.msdk.base.adapter.a();
                        if (!this.o.init(this.h, this.m, this.z, Boolean.valueOf(this.W))) {
                            com.mintegral.msdk.base.utils.h.c(e, "admob init error");
                            if (!this.C) {
                                a("admob init error", i);
                            }
                        } else {
                            a aVar = new a();
                            e eVar = new e(6, aVar, i);
                            this.L = new com.mintegral.msdk.mtgnative.c.e(this.M);
                            this.L.c((int) j);
                            this.o.a(this.L);
                            aVar.a(eVar);
                            aVar.a(i);
                            if (!this.o.loadAd(aVar) && !this.C) {
                                com.mintegral.msdk.base.utils.h.c(e, "admob init error");
                                a("admob init error", i);
                            } else {
                                b(6);
                                r.postDelayed(eVar, j);
                            }
                        }
                    } catch (Exception e2) {
                        com.mintegral.msdk.base.utils.h.c(e, "make true you have google play service in your project!");
                        a("make true you have google play service in your project!", i);
                        return;
                    }
                    break;
                case 7:
                    try {
                        Class.forName("ru.mail.android.mytarget.nativeads.NativePromoAd");
                        Class.forName("ru.mail.android.mytarget.nativeads.views.ContentStreamAdView");
                        com.mintegral.msdk.base.utils.h.b(e, "START LOAD myTarget");
                        this.q = new MyTargetAdapter();
                        if (!this.q.init(this.h, this.n)) {
                            com.mintegral.msdk.base.utils.h.c(e, "myTarget init error");
                            if (!this.C) {
                                a("myTarget init error", i);
                            }
                        } else {
                            C0122b c0122b = new C0122b();
                            this.L = new com.mintegral.msdk.mtgnative.c.e(this.M);
                            this.L.c((int) j);
                            this.q.a(this.L);
                            e eVar2 = new e(7, c0122b, i);
                            c0122b.a(eVar2);
                            c0122b.a(i);
                            if (!this.q.loadAd(c0122b)) {
                                com.mintegral.msdk.base.utils.h.c(e, "myTarget loadAd error");
                                if (!this.C) {
                                    a("myTarget loadAd error", i);
                                }
                            } else {
                                b(7);
                                r.postDelayed(eVar2, j);
                            }
                        }
                    } catch (Exception e3) {
                        com.mintegral.msdk.base.utils.h.c(e, "make true you have myTarget sdk  in your project!");
                        a("make true you have myTarget sdk  in your project!", i);
                        return;
                    }
                    break;
            }
            return;
        }
        if (!this.C && this.g.getAdListener() != null) {
            com.mintegral.msdk.base.utils.h.b(e, "no ad source return");
            this.C = true;
            this.g.getAdListener().onAdLoadError("no ad source");
        }
    }

    public final void a(String str, int i) {
        com.mintegral.msdk.base.utils.h.b(e, "request error msg = " + str);
        if ((this.j != null && this.j.size() <= 0) || this.j == null) {
            if (this.g.getAdListener() != null && !this.C) {
                this.C = true;
                this.g.getAdListener().onAdLoadError(str);
                com.mintegral.msdk.base.utils.h.b(e, "requestError return listener isReturn = " + this.C);
                return;
            }
            return;
        }
        com.mintegral.msdk.base.utils.h.b(e, "request queue in request error");
        d(i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e0 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02fa A[Catch: Exception -> 0x0325, all -> 0x033a, LOOP:0: B:106:0x02f8->B:107:0x02fa, LOOP_END, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x031c A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0320 A[Catch: Exception -> 0x0325, all -> 0x033a, TRY_LEAVE, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x033d A[Catch: Exception -> 0x0325, all -> 0x033a, TRY_ENTER, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0353  */
    /* JADX WARN: Code duplicated, block: B:125:0x0355 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0376 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x038d A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x039d A[Catch: Exception -> 0x0325, all -> 0x033a, LOOP:1: B:136:0x0397->B:138:0x039d, LOOP_END, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03b1 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03c6 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03f4 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0426 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x045a A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x045e A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0474 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x047e A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0490  */
    /* JADX WARN: Code duplicated, block: B:169:0x0493 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:173:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010b A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0122 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0132 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015a A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0180 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a8 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01cd A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e8 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0204 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0215 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x021f A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0256 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x028e A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02c2 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02d1 A[Catch: Exception -> 0x0325, all -> 0x033a, TryCatch #1 {Exception -> 0x0325, blocks: (B:4:0x0004, B:6:0x000e, B:8:0x001a, B:11:0x0024, B:15:0x003b, B:17:0x0061, B:19:0x0065, B:20:0x006b, B:22:0x006f, B:24:0x0073, B:25:0x0081, B:110:0x0306, B:27:0x0085, B:29:0x008a, B:30:0x008c, B:32:0x00c0, B:34:0x00ca, B:36:0x00d4, B:38:0x00de, B:40:0x00e8, B:42:0x00f4, B:43:0x00ff, B:45:0x010b, B:46:0x0116, B:48:0x0122, B:49:0x012c, B:51:0x0132, B:52:0x013c, B:54:0x015a, B:55:0x0161, B:58:0x0182, B:59:0x0196, B:61:0x01a8, B:62:0x01bc, B:64:0x01c4, B:66:0x01cd, B:68:0x01d1, B:70:0x01e8, B:72:0x01f0, B:73:0x01f8, B:75:0x0204, B:76:0x020f, B:78:0x0215, B:80:0x021f, B:82:0x022b, B:83:0x024c, B:85:0x0256, B:87:0x0262, B:88:0x0283, B:90:0x028e, B:92:0x029b, B:93:0x02a9, B:94:0x02b1, B:96:0x02c2, B:97:0x02c9, B:99:0x02d1, B:101:0x02e0, B:103:0x02e6, B:105:0x02f6, B:107:0x02fa, B:128:0x0370, B:130:0x0376, B:131:0x037f, B:133:0x038d, B:135:0x0393, B:136:0x0397, B:138:0x039d, B:139:0x03ab, B:141:0x03b1, B:142:0x03ba, B:144:0x03c6, B:146:0x03d8, B:148:0x03e4, B:151:0x03f4, B:169:0x0493, B:152:0x03fa, B:154:0x0426, B:155:0x042e, B:157:0x045a, B:170:0x049b, B:160:0x0462, B:162:0x0474, B:165:0x047e, B:166:0x0484, B:159:0x045e, B:125:0x0355, B:127:0x0359, B:123:0x033d, B:113:0x031c, B:115:0x0320), top: B:174:0x0004, outer: #0 }] */
    public final synchronized void a(int i, long j, int i2) {
        com.mintegral.msdk.mtgnative.d.a.a aVar;
        com.mintegral.msdk.base.common.net.l lVar;
        String strK;
        String strL;
        com.mintegral.msdk.b.a aVarB;
        JSONArray jSONArray;
        List<Long> listG;
        c cVar;
        com.mintegral.msdk.base.common.e.a aVarA;
        com.mintegral.msdk.base.entity.i iVar;
        Iterator<Long> it;
        JSONArray jSONArray2;
        long[] jArrC;
        int i3;
        String str;
        try {
            if (this.d.containsKey(MIntegralConstans.NATIVE_INFO)) {
                this.w = Math.max(this.ah, this.ai);
            }
            if (i2 == 0) {
                com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(i);
                if (this.B) {
                    if (bVarA == null || !a(a(1, bVarA.b(this.i, this.w)))) {
                        com.mintegral.msdk.base.utils.h.b(e, "isGetApiReulst = " + this.ag + " isReturn = " + this.C);
                        if (this.X != null && !this.ag) {
                            this.X.a(true);
                        }
                        if (this.ag && !this.C) {
                            com.mintegral.msdk.base.utils.h.b(e, "222222");
                            a("mtg load failed", i2);
                        }
                        if (this.aj) {
                            if (this.x == -1) {
                                this.x = i;
                            } else if (this.x != i) {
                                this.y = 0;
                            }
                            com.mintegral.msdk.base.b.f.a(i.a(this.h)).c();
                            com.mintegral.msdk.base.utils.h.b(e, "START LOAD MTG MVNATIVE");
                            aVar = new com.mintegral.msdk.mtgnative.d.a.a(this.h);
                            lVar = new com.mintegral.msdk.base.common.net.l();
                            strK = com.mintegral.msdk.base.controller.a.d().k();
                            strL = com.mintegral.msdk.base.controller.a.d().l();
                            if (this.d != null && this.d.containsKey("app_id") && this.d.containsKey(MIntegralConstans.APP_KEY) && this.d.containsKey(MIntegralConstans.KEY_WORD) && this.d.get(MIntegralConstans.KEY_WORD) != null) {
                                if (this.d.get("app_id") instanceof String) {
                                    strK = (String) this.d.get("app_id");
                                }
                                if (this.d.get(MIntegralConstans.APP_KEY) instanceof String) {
                                    strL = (String) this.d.get(MIntegralConstans.APP_KEY);
                                }
                                if (this.d.get(MIntegralConstans.KEY_WORD) instanceof String) {
                                    str = (String) this.d.get(MIntegralConstans.KEY_WORD);
                                } else {
                                    str = null;
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    lVar.a("smart", com.mintegral.msdk.base.utils.a.b(str));
                                }
                            }
                            String str2 = strL;
                            lVar.a("app_id", strK);
                            lVar.a(MIntegralConstans.PROPERTIES_UNIT_ID, this.i);
                            lVar.a("req_type", "2");
                            if (!TextUtils.isEmpty(this.A)) {
                                lVar.a(be.a.CATEGORY, this.A);
                            }
                            lVar.a("sign", CommonMD5.getMD5(strK + str2));
                            if (this.af <= 0 && i2 == 0) {
                                lVar.a("ad_num", new StringBuilder().append(this.af).toString());
                            } else {
                                lVar.a("ad_num", new StringBuilder().append(this.v).toString());
                            }
                            lVar.a("only_impression", "1");
                            lVar.a("ping_mode", "1");
                            if (this.J != 0) {
                                lVar.a("frame_num", new StringBuilder().append(this.J).toString());
                            }
                            if (!TextUtils.isEmpty(this.p)) {
                                lVar.a(MIntegralConstans.NATIVE_INFO, this.p);
                                if (i == 1 && !com.mintegral.msdk.click.a.a) {
                                    lVar.a("tnum", new StringBuilder().append(this.S).toString());
                                }
                            } else if (i == 1 && !com.mintegral.msdk.click.a.a) {
                                lVar.a("tnum", new StringBuilder().append(this.v).toString());
                            }
                            if (i == 1 && !TextUtils.isEmpty(this.T)) {
                                lVar.a("ttc_ids", this.T);
                            }
                            if (!TextUtils.isEmpty(a(this.i))) {
                                lVar.a("display_cids", a(this.i));
                            }
                            if (Build.VERSION.SDK_INT >= 14) {
                                if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH) && (this.d.get(MIntegralConstans.NATIVE_VIDEO_WIDTH) instanceof Integer)) {
                                    lVar.a("video_width", new StringBuilder().append(((Integer) this.d.get(MIntegralConstans.NATIVE_VIDEO_WIDTH)).intValue()).toString());
                                }
                                if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT) && (this.d.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT) instanceof Integer)) {
                                    lVar.a("video_height", new StringBuilder().append(((Integer) this.d.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT)).intValue()).toString());
                                }
                                if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_SUPPORT) && (this.d.get(MIntegralConstans.NATIVE_VIDEO_SUPPORT) instanceof Boolean)) {
                                    ((Boolean) this.d.get(MIntegralConstans.NATIVE_VIDEO_SUPPORT)).booleanValue();
                                }
                                lVar.a("video_version", MIntegralConstans.NATIVE_VIDEO_VERSION);
                            }
                            com.mintegral.msdk.b.b.a();
                            aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                            if (aVarB == null) {
                                com.mintegral.msdk.b.b.a();
                                aVarB = com.mintegral.msdk.b.b.b();
                            }
                            if (!a(this.d)) {
                                com.mintegral.msdk.base.utils.h.b(e, "没有param 参数 要传exclude_ids");
                                jSONArray2 = new JSONArray();
                                if (aVarB != null && aVarB.aE() == 1 && (jArrC = com.mintegral.msdk.base.b.l.a(i.a(this.h)).c()) != null) {
                                    for (long j2 : jArrC) {
                                        jSONArray2.put(j2);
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
                            if (com.mintegral.msdk.mtgnative.c.c.b().containsKey(this.i) && com.mintegral.msdk.mtgnative.c.c.b().get(this.i).booleanValue() && com.mintegral.msdk.mtgnative.c.c.c().get(this.i) != null && (iVar = com.mintegral.msdk.mtgnative.c.c.c().get(this.i)) != null) {
                                if (i == 1) {
                                    this.y = iVar.b();
                                } else if (i == 2) {
                                    this.y = iVar.a();
                                }
                            }
                            lVar.a("offset", new StringBuilder().append(this.y).toString());
                            lVar.a("ad_type", "42");
                            lVar.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(i));
                            if (!TextUtils.isEmpty(this.t)) {
                                lVar.a("session_id", this.t);
                            }
                            this.L = new com.mintegral.msdk.mtgnative.c.e(this.M);
                            this.L.a(1);
                            this.L.c((int) j);
                            cVar = new c();
                            cVar.a(b(this.d));
                            cVar.a((com.mintegral.msdk.base.common.e.d) this.L);
                            if (i == 1 || this.B) {
                                cVar.a(true);
                            } else {
                                this.X = cVar;
                                cVar.a(false);
                            }
                            e eVar = new e(1, cVar, i2);
                            cVar.a((Runnable) eVar);
                            cVar.h(i2);
                            if (i2 == 0) {
                                aVarA = aVar.a(com.mintegral.msdk.mtgnative.b.a.a, lVar, cVar);
                            } else {
                                aVarA = null;
                            }
                            if (i2 == 1) {
                                aVarA = aVar.a(com.mintegral.msdk.mtgnative.b.a.b, lVar, cVar);
                            }
                            eVar.a(aVarA);
                            r.postDelayed(eVar, j);
                        }
                    }
                } else if (i == 1 || bVarA == null || !a(a(i, bVarA.b(this.i, this.w)))) {
                    if (this.x == -1) {
                        this.x = i;
                    } else if (this.x != i) {
                        this.y = 0;
                    }
                    com.mintegral.msdk.base.b.f.a(i.a(this.h)).c();
                    com.mintegral.msdk.base.utils.h.b(e, "START LOAD MTG MVNATIVE");
                    aVar = new com.mintegral.msdk.mtgnative.d.a.a(this.h);
                    lVar = new com.mintegral.msdk.base.common.net.l();
                    strK = com.mintegral.msdk.base.controller.a.d().k();
                    strL = com.mintegral.msdk.base.controller.a.d().l();
                    if (this.d != null) {
                        if (this.d.get("app_id") instanceof String) {
                            strK = (String) this.d.get("app_id");
                        }
                        if (this.d.get(MIntegralConstans.APP_KEY) instanceof String) {
                            strL = (String) this.d.get(MIntegralConstans.APP_KEY);
                        }
                        if (this.d.get(MIntegralConstans.KEY_WORD) instanceof String) {
                            str = (String) this.d.get(MIntegralConstans.KEY_WORD);
                        } else {
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            lVar.a("smart", com.mintegral.msdk.base.utils.a.b(str));
                        }
                    }
                    String str3 = strL;
                    lVar.a("app_id", strK);
                    lVar.a(MIntegralConstans.PROPERTIES_UNIT_ID, this.i);
                    lVar.a("req_type", "2");
                    if (!TextUtils.isEmpty(this.A)) {
                        lVar.a(be.a.CATEGORY, this.A);
                    }
                    lVar.a("sign", CommonMD5.getMD5(strK + str3));
                    if (this.af <= 0) {
                        lVar.a("ad_num", new StringBuilder().append(this.v).toString());
                    } else {
                        lVar.a("ad_num", new StringBuilder().append(this.v).toString());
                    }
                    lVar.a("only_impression", "1");
                    lVar.a("ping_mode", "1");
                    if (this.J != 0) {
                        lVar.a("frame_num", new StringBuilder().append(this.J).toString());
                    }
                    if (!TextUtils.isEmpty(this.p)) {
                        lVar.a(MIntegralConstans.NATIVE_INFO, this.p);
                        if (i == 1) {
                            lVar.a("tnum", new StringBuilder().append(this.S).toString());
                        }
                    } else if (i == 1) {
                        lVar.a("tnum", new StringBuilder().append(this.v).toString());
                    }
                    if (i == 1) {
                        lVar.a("ttc_ids", this.T);
                    }
                    if (!TextUtils.isEmpty(a(this.i))) {
                        lVar.a("display_cids", a(this.i));
                    }
                    if (Build.VERSION.SDK_INT >= 14) {
                        if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH)) {
                            lVar.a("video_width", new StringBuilder().append(((Integer) this.d.get(MIntegralConstans.NATIVE_VIDEO_WIDTH)).intValue()).toString());
                        }
                        if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT)) {
                            lVar.a("video_height", new StringBuilder().append(((Integer) this.d.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT)).intValue()).toString());
                        }
                        if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_SUPPORT)) {
                            ((Boolean) this.d.get(MIntegralConstans.NATIVE_VIDEO_SUPPORT)).booleanValue();
                        }
                        lVar.a("video_version", MIntegralConstans.NATIVE_VIDEO_VERSION);
                    }
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB == null) {
                        com.mintegral.msdk.b.b.a();
                        aVarB = com.mintegral.msdk.b.b.b();
                    }
                    if (!a(this.d)) {
                        com.mintegral.msdk.base.utils.h.b(e, "没有param 参数 要传exclude_ids");
                        jSONArray2 = new JSONArray();
                        if (aVarB != null) {
                            while (i3 < r9) {
                                jSONArray2.put(j2);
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
                    if (com.mintegral.msdk.mtgnative.c.c.b().containsKey(this.i)) {
                        if (i == 1) {
                            this.y = iVar.b();
                        } else if (i == 2) {
                            this.y = iVar.a();
                        }
                    }
                    lVar.a("offset", new StringBuilder().append(this.y).toString());
                    lVar.a("ad_type", "42");
                    lVar.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(i));
                    if (!TextUtils.isEmpty(this.t)) {
                        lVar.a("session_id", this.t);
                    }
                    this.L = new com.mintegral.msdk.mtgnative.c.e(this.M);
                    this.L.a(1);
                    this.L.c((int) j);
                    cVar = new c();
                    cVar.a(b(this.d));
                    cVar.a((com.mintegral.msdk.base.common.e.d) this.L);
                    if (i == 1) {
                        cVar.a(true);
                    } else {
                        cVar.a(true);
                    }
                    e eVar2 = new e(1, cVar, i2);
                    cVar.a((Runnable) eVar2);
                    cVar.h(i2);
                    if (i2 == 0) {
                        aVarA = aVar.a(com.mintegral.msdk.mtgnative.b.a.a, lVar, cVar);
                    } else {
                        aVarA = null;
                    }
                    if (i2 == 1) {
                        aVarA = aVar.a(com.mintegral.msdk.mtgnative.b.a.b, lVar, cVar);
                    }
                    eVar2.a(aVarA);
                    r.postDelayed(eVar2, j);
                }
            } else {
                if (this.x == -1) {
                    this.x = i;
                } else if (this.x != i) {
                    this.y = 0;
                }
                com.mintegral.msdk.base.b.f.a(i.a(this.h)).c();
                com.mintegral.msdk.base.utils.h.b(e, "START LOAD MTG MVNATIVE");
                aVar = new com.mintegral.msdk.mtgnative.d.a.a(this.h);
                lVar = new com.mintegral.msdk.base.common.net.l();
                strK = com.mintegral.msdk.base.controller.a.d().k();
                strL = com.mintegral.msdk.base.controller.a.d().l();
                if (this.d != null) {
                    if (this.d.get("app_id") instanceof String) {
                        strK = (String) this.d.get("app_id");
                    }
                    if (this.d.get(MIntegralConstans.APP_KEY) instanceof String) {
                        strL = (String) this.d.get(MIntegralConstans.APP_KEY);
                    }
                    if (this.d.get(MIntegralConstans.KEY_WORD) instanceof String) {
                        str = (String) this.d.get(MIntegralConstans.KEY_WORD);
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        lVar.a("smart", com.mintegral.msdk.base.utils.a.b(str));
                    }
                }
                String str4 = strL;
                lVar.a("app_id", strK);
                lVar.a(MIntegralConstans.PROPERTIES_UNIT_ID, this.i);
                lVar.a("req_type", "2");
                if (!TextUtils.isEmpty(this.A)) {
                    lVar.a(be.a.CATEGORY, this.A);
                }
                lVar.a("sign", CommonMD5.getMD5(strK + str4));
                if (this.af <= 0) {
                    lVar.a("ad_num", new StringBuilder().append(this.v).toString());
                } else {
                    lVar.a("ad_num", new StringBuilder().append(this.v).toString());
                }
                lVar.a("only_impression", "1");
                lVar.a("ping_mode", "1");
                if (this.J != 0) {
                    lVar.a("frame_num", new StringBuilder().append(this.J).toString());
                }
                if (!TextUtils.isEmpty(this.p)) {
                    lVar.a(MIntegralConstans.NATIVE_INFO, this.p);
                    if (i == 1) {
                        lVar.a("tnum", new StringBuilder().append(this.S).toString());
                    }
                } else if (i == 1) {
                    lVar.a("tnum", new StringBuilder().append(this.v).toString());
                }
                if (i == 1) {
                    lVar.a("ttc_ids", this.T);
                }
                if (!TextUtils.isEmpty(a(this.i))) {
                    lVar.a("display_cids", a(this.i));
                }
                if (Build.VERSION.SDK_INT >= 14) {
                    if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_WIDTH)) {
                        lVar.a("video_width", new StringBuilder().append(((Integer) this.d.get(MIntegralConstans.NATIVE_VIDEO_WIDTH)).intValue()).toString());
                    }
                    if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_HEIGHT)) {
                        lVar.a("video_height", new StringBuilder().append(((Integer) this.d.get(MIntegralConstans.NATIVE_VIDEO_HEIGHT)).intValue()).toString());
                    }
                    if (this.d.containsKey(MIntegralConstans.NATIVE_VIDEO_SUPPORT)) {
                        ((Boolean) this.d.get(MIntegralConstans.NATIVE_VIDEO_SUPPORT)).booleanValue();
                    }
                    lVar.a("video_version", MIntegralConstans.NATIVE_VIDEO_VERSION);
                }
                com.mintegral.msdk.b.b.a();
                aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                }
                if (!a(this.d)) {
                    com.mintegral.msdk.base.utils.h.b(e, "没有param 参数 要传exclude_ids");
                    jSONArray2 = new JSONArray();
                    if (aVarB != null) {
                        while (i3 < r9) {
                            jSONArray2.put(j2);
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
                if (com.mintegral.msdk.mtgnative.c.c.b().containsKey(this.i)) {
                    if (i == 1) {
                        this.y = iVar.b();
                    } else if (i == 2) {
                        this.y = iVar.a();
                    }
                }
                lVar.a("offset", new StringBuilder().append(this.y).toString());
                lVar.a("ad_type", "42");
                lVar.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(i));
                if (!TextUtils.isEmpty(this.t)) {
                    lVar.a("session_id", this.t);
                }
                this.L = new com.mintegral.msdk.mtgnative.c.e(this.M);
                this.L.a(1);
                this.L.c((int) j);
                cVar = new c();
                cVar.a(b(this.d));
                cVar.a((com.mintegral.msdk.base.common.e.d) this.L);
                if (i == 1) {
                    cVar.a(true);
                } else {
                    cVar.a(true);
                }
                e eVar3 = new e(1, cVar, i2);
                cVar.a((Runnable) eVar3);
                cVar.h(i2);
                if (i2 == 0) {
                    aVarA = aVar.a(com.mintegral.msdk.mtgnative.b.a.a, lVar, cVar);
                } else {
                    aVarA = null;
                }
                if (i2 == 1) {
                    aVarA = aVar.a(com.mintegral.msdk.mtgnative.b.a.b, lVar, cVar);
                }
                eVar3.a(aVarA);
                r.postDelayed(eVar3, j);
            }
        } catch (Exception e2) {
            com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e2));
            com.mintegral.msdk.base.utils.h.d(e, e2.getMessage());
        }
    }

    public final void a(Campaign campaign, View view, List<View> list) throws ClassNotFoundException {
        Class<?> cls;
        try {
            if (campaign.getType() != 3) {
                if (campaign.getType() == 6) {
                    if (this.o != null) {
                        com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(this.i, campaign);
                        this.o.registerView(campaign, view);
                    }
                    this.s.a(campaign, campaign.getType(), this.i);
                    if (this.g.getAdListener() != null) {
                        this.g.getAdListener().onLoggingImpression(6);
                        return;
                    }
                    return;
                }
                if (campaign.getType() == 7) {
                    if (this.q != null) {
                        com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(this.i, campaign);
                        this.q.registerView(campaign, view);
                    }
                    this.s.a(campaign, campaign.getType(), this.i);
                    if (this.g.getAdListener() != null) {
                        this.g.getAdListener().onLoggingImpression(7);
                        return;
                    }
                    return;
                }
                if (this.g.getTrackingListener() != null) {
                    this.u.a(this.g.getTrackingListener());
                }
                com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(this.i, campaign);
                final CampaignEx campaignEx = (CampaignEx) campaign;
                try {
                    cls = Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView");
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.d("", "MTGMediaView can't found");
                    cls = null;
                }
                a(this.i, campaignEx.getId());
                if (campaignEx != null) {
                    if (view != null) {
                        if (cls == null || !cls.isInstance(view)) {
                            view.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.mtgnative.c.b.8
                                @Override // com.mintegral.msdk.widget.a
                                protected final void a() {
                                    com.mintegral.msdk.click.a unused = b.this.u;
                                    com.mintegral.msdk.click.a.a = false;
                                    b.this.u.a(campaignEx, b.this.g.getAdListener());
                                    b.a(b.this, campaignEx);
                                }
                            });
                        } else {
                            return;
                        }
                    }
                    if (list != null && list.size() > 0) {
                        for (View view2 : list) {
                            if (cls != null && cls.isInstance(view2)) {
                                break;
                            } else {
                                view2.setOnClickListener(new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.mtgnative.c.b.9
                                    @Override // com.mintegral.msdk.widget.a
                                    protected final void a() {
                                        com.mintegral.msdk.click.a unused = b.this.u;
                                        com.mintegral.msdk.click.a.a = false;
                                        b.this.u.a(campaignEx, b.this.g.getAdListener());
                                        b.a(b.this, campaignEx);
                                    }
                                });
                            }
                        }
                    }
                    if (!campaignEx.isReport()) {
                        a(campaignEx, view, list);
                        Log.e(e, "sendImpression" + campaignEx);
                    }
                }
            }
        } catch (Exception e2) {
            com.mintegral.msdk.base.utils.h.d(e, "registerview exception!");
        }
    }

    public final void a(Campaign campaign, View view) {
        try {
            if (campaign.getType() != 3) {
                if (campaign.getType() == 6) {
                    com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(this.i, campaign);
                    if (this.o != null) {
                        this.o.registerView(campaign, view);
                    } else {
                        this.o = new com.mintegral.msdk.base.adapter.a();
                        this.o.registerView(campaign, view);
                    }
                    this.s.a(campaign, campaign.getType(), this.i);
                    if (this.g.getAdListener() != null) {
                        this.g.getAdListener().onLoggingImpression(6);
                        return;
                    }
                    return;
                }
                if (campaign.getType() == 7) {
                    com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(this.i, campaign);
                    if (this.q != null) {
                        this.q.registerView(campaign, view);
                    } else {
                        this.q = new MyTargetAdapter();
                        this.q.registerView(campaign, view);
                    }
                    this.s.a(campaign, campaign.getType(), this.i);
                    if (this.g.getAdListener() != null) {
                        this.g.getAdListener().onLoggingImpression(7);
                        return;
                    }
                    return;
                }
                if (this.g.getTrackingListener() != null) {
                    this.u.a(this.g.getTrackingListener());
                }
                com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(this.i, campaign);
                final CampaignEx campaignEx = (CampaignEx) campaign;
                a(this.i, campaignEx.getId());
                if (campaignEx != null) {
                    com.mintegral.msdk.widget.a aVar = new com.mintegral.msdk.widget.a() { // from class: com.mintegral.msdk.mtgnative.c.b.10
                        @Override // com.mintegral.msdk.widget.a
                        protected final void a() {
                            com.mintegral.msdk.click.a unused = b.this.u;
                            com.mintegral.msdk.click.a.a = false;
                            b.this.u.a(campaignEx, b.this.g.getAdListener());
                            b.a(b.this, campaignEx);
                        }
                    };
                    try {
                        a(view, aVar, Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView"));
                    } catch (Throwable th) {
                        a(view, aVar, (Class) null);
                    }
                    if (!campaignEx.isReport()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        a(campaignEx, view, (List<View>) arrayList);
                        com.mintegral.msdk.base.utils.h.b(e, "sendImpression" + campaignEx);
                    }
                }
            }
        } catch (Exception e2) {
            com.mintegral.msdk.base.utils.h.d(e, "registerview exception!");
        }
    }

    private void a(CampaignEx campaignEx, View view, List<View> list) {
        try {
            com.mintegral.msdk.base.utils.h.d(e, "waitSomeTimeToReport start");
            int iA = 0;
            if (this.ac != null) {
                iA = this.ac.a();
            }
            g gVar = new g(campaignEx, view, list, this);
            if (r != null) {
                r.postDelayed(gVar, iA * 1000);
            }
        } catch (Exception e2) {
            com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e2));
        }
    }

    private void a(View view, View.OnClickListener onClickListener, Class cls) {
        try {
            if (view == null || onClickListener == null) {
                com.mintegral.msdk.base.utils.h.d("", "traverseView  subview or mOnClickListener is null");
                return;
            }
            if (cls == null || !cls.isInstance(view)) {
                view.setOnClickListener(onClickListener);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        a(viewGroup.getChildAt(i), onClickListener, cls);
                    }
                }
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.d("", "traverseView  failed");
        }
    }

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    private static class g extends com.mintegral.msdk.base.common.e.a {
        private CampaignEx a;
        private View b;
        private List<View> c;
        private b d;

        public g(CampaignEx campaignEx, View view, List<View> list, b bVar) {
            this.a = campaignEx;
            this.b = view;
            this.c = list;
            this.d = bVar;
        }

        @Override // com.mintegral.msdk.base.common.e.a
        public final void b() {
        }

        @Override // com.mintegral.msdk.base.common.e.a
        public final void a() {
            com.mintegral.msdk.base.utils.h.d(b.e, "waitSomeTimeToReport run");
            try {
                if (this.d != null) {
                    b.a(this.d, this.a, this.b, this.c);
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(b.e, com.mintegral.msdk.mtgnative.b.a.a(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(CampaignEx campaignEx) {
        if (!campaignEx.isReport()) {
            campaignEx.setReport(true);
            b(campaignEx);
            c(campaignEx);
            List<String> listA = com.mintegral.msdk.base.common.d.a.a(campaignEx);
            if (listA.size() != 0) {
                for (int i = 0; i < listA.size(); i++) {
                    String str = listA.get(i);
                    if (!TextUtils.isEmpty(str)) {
                        com.mintegral.msdk.click.a.a(this.h, campaignEx, this.i, str, false, false);
                    }
                }
            }
            if (this.g.getAdListener() != null) {
                this.g.getAdListener().onLoggingImpression(campaignEx.getType());
            }
        }
    }

    public final void b(Campaign campaign, View view) throws ClassNotFoundException {
        b(campaign, view, null);
    }

    public final void b(Campaign campaign, View view, List<View> list) throws ClassNotFoundException {
        Class<?> cls;
        if (campaign != null) {
            switch (campaign.getType()) {
                case 1:
                case 2:
                    try {
                        cls = Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView");
                    } catch (Throwable th) {
                        cls = null;
                    }
                    if (list != null && list.size() > 0) {
                        Iterator<View> it = list.iterator();
                        while (it.hasNext()) {
                            a(it.next(), cls);
                        }
                    } else if (view != null) {
                        a(view, cls);
                    }
                    break;
                case 6:
                    if (this.o == null) {
                        this.o = new com.mintegral.msdk.base.adapter.a();
                    }
                    this.o.unregisterView(campaign, view, list);
                    break;
                case 7:
                    if (this.q == null) {
                        this.q = new MyTargetAdapter();
                    }
                    this.q.unregisterView(campaign, view, list);
                    break;
            }
        }
    }

    private void a(View view, Class cls) {
        try {
            if (view == null) {
                com.mintegral.msdk.base.utils.h.d("", "traverseView  subview  is null");
                return;
            }
            if (cls == null || !cls.isInstance(view)) {
                view.setOnClickListener(null);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        a(viewGroup.getChildAt(i), cls);
                    }
                }
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.d("", "traverseView  failed");
        }
    }

    private synchronized void b(final CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.b.12
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.mintegral.msdk.base.b.l.a(i.a(b.this.h)).b(campaignEx.getId());
                    } catch (Exception e2) {
                        com.mintegral.msdk.base.utils.h.d(b.e, "campain can't insert db");
                    }
                }
            }));
            com.mintegral.msdk.click.a.a(this.h, campaignEx, this.i, campaignEx.getImpressionURL(), false, true);
        }
        if (!TextUtils.isEmpty(this.i) && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().l() != null) {
            com.mintegral.msdk.click.a.a(this.h, campaignEx, this.i, campaignEx.getNativeVideoTracking().l(), false);
        }
    }

    private synchronized void c(CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(campaignEx.getOnlyImpressionURL()) && c != null && !c.containsKey(campaignEx.getOnlyImpressionURL())) {
            c.put(campaignEx.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
            com.mintegral.msdk.click.a.a(this.h, campaignEx, this.i, campaignEx.getOnlyImpressionURL(), false, true);
        }
    }

    public final void a() {
        if (this.O != null) {
            this.O.a();
            this.O = null;
        }
        r.removeMessages(1);
        com.mintegral.msdk.base.common.net.a.b();
        this.u.b();
        try {
            if (this.h != null) {
                com.mintegral.msdk.base.common.c.b.a(this.h).c();
            }
            if (this.Q != null && this.Q.size() > 0) {
                Iterator<com.mintegral.msdk.mtgnative.c.a> it = this.Q.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
                this.Q.clear();
                this.Q = null;
            }
            if (this.R == null || this.R.size() <= 0) {
                return;
            }
            Iterator<com.mintegral.msdk.mtgnative.c.a.InterfaceC0121a> it2 = this.R.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            this.R.clear();
            this.R = null;
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    public class e implements Runnable {
        private int b;
        private com.mintegral.msdk.base.common.e.c c;
        private com.mintegral.msdk.base.common.e.a d;
        private int e;

        public e(int i, com.mintegral.msdk.base.common.e.c cVar, int i2) {
            this.b = i;
            this.c = cVar;
            this.e = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.mintegral.msdk.base.utils.h.b(b.e, "cancel task adsource is = " + this.b);
            this.c.a_();
            switch (this.b) {
                case 1:
                    b.i(b.this);
                    if (b.this.B || this.e == 1) {
                        b.this.a("REQUEST_TIMEOUT", this.e);
                    }
                    break;
                case 2:
                    if (!b.this.C || this.e == 1) {
                        b.this.a("REQUEST_TIMEOUT", this.e);
                    }
                    if (this.d != null) {
                    }
                    break;
                case 6:
                    if (!b.this.C || this.e == 1) {
                        b.this.a("REQUEST_TIMEOUT", this.e);
                    }
                    if (b.this.o != null && this.e == 1) {
                        b.this.o.b();
                        break;
                    }
                    break;
                case 7:
                    if (!b.this.C || this.e == 1) {
                        b.this.a("REQUEST_TIMEOUT", this.e);
                    }
                    if (b.this.q != null && this.e == 1) {
                        b.this.q.b();
                        break;
                    }
                    break;
            }
        }

        public final void a(com.mintegral.msdk.base.common.e.a aVar) {
            this.d = aVar;
        }
    }

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    public class c extends com.mintegral.msdk.mtgnative.d.a.b implements com.mintegral.msdk.base.common.e.c {
        private Runnable c;
        private com.mintegral.msdk.base.common.e.d d;
        private boolean b = false;
        private boolean e = true;
        private List<String> f = null;

        public c() {
        }

        public final void a(com.mintegral.msdk.base.common.e.d dVar) {
            this.d = dVar;
        }

        public final void a(boolean z) {
            this.e = z;
        }

        @Override // com.mintegral.msdk.base.common.e.c
        public final void a_() {
            this.b = true;
        }

        public final void a(List<String> list) {
            this.f = list;
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void a(long j) {
            super.a(j);
            if (this.d != null) {
                this.d.a(String.valueOf(j));
            }
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void a(CampaignUnit campaignUnit) {
            b.i(b.this);
            com.mintegral.msdk.base.b.l lVarA = com.mintegral.msdk.base.b.l.a(i.a(b.this.h));
            lVarA.d();
            if (this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON SUCCESS");
                b.r.removeCallbacks(this.c);
            }
            com.mintegral.msdk.base.utils.h.d(b.e, "onSuccess");
            l.a((List<CampaignEx>) campaignUnit.getAds());
            if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
                b.this.i = "0_" + b.this.i;
                com.mintegral.msdk.mtgnative.c.c.b(b.this.x, b.this.i);
                b.this.y = 0;
                return;
            }
            if (this.d != null) {
                this.d.b(campaignUnit.getAds().size());
                this.d.a();
            }
            b.this.t = campaignUnit.getSessionId();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (b.this.ae <= 0) {
                if (b.this.ae == -3) {
                    b.this.ae = campaignUnit.getAds().size();
                } else {
                    b.this.ae = b.this.w;
                }
                if (b.this.ah != 0 && campaignUnit.getTemplate() == 2) {
                    b.this.ae = b.this.ah;
                }
                if (b.this.ai != 0 && campaignUnit.getTemplate() == 3) {
                    b.this.ae = b.this.ai;
                }
            }
            boolean z = false;
            for (int i = 0; i < campaignUnit.getAds().size(); i++) {
                CampaignEx campaignEx = campaignUnit.getAds().get(i);
                campaignEx.setCampaignUnitId(b.this.i);
                if (b.G) {
                    campaignEx.loadIconUrlAsyncWithBlock(null);
                    campaignEx.loadImageUrlAsyncWithBlock(null);
                }
                if (campaignEx != null) {
                    boolean zA = l.a(b.this.h, campaignEx.getPackageName());
                    if (zA && com.mintegral.msdk.base.controller.a.c() != null) {
                        com.mintegral.msdk.base.controller.a.c().add(new com.mintegral.msdk.base.entity.e(campaignEx.getId(), campaignEx.getPackageName()));
                        z = true;
                    }
                    if (i < b.this.w && campaignEx.getOfferType() != 99) {
                        if (!zA) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList3.add(campaignEx);
                            }
                        } else if (l.a(campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList3.add(campaignEx);
                            }
                        }
                    }
                    if (i < b.this.ae && campaignEx.getOfferType() != 99 && (!zA || l.a(campaignEx))) {
                        arrayList2.add(campaignEx);
                    }
                    if (!lVarA.a(campaignEx.getId())) {
                        com.mintegral.msdk.base.entity.d dVar = new com.mintegral.msdk.base.entity.d();
                        dVar.a(campaignEx.getId());
                        dVar.a(campaignEx.getFca());
                        dVar.b(campaignEx.getFcb());
                        dVar.g();
                        dVar.e();
                        dVar.a(System.currentTimeMillis());
                        lVarA.a(dVar);
                    }
                }
            }
            b.b(b.this, arrayList3);
            if (z) {
                com.mintegral.msdk.base.controller.a.d().f();
            }
            int type = campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1;
            com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(type);
            if (bVarA != null) {
                bVarA.a(b.this.i, arrayList2);
            }
            if (arrayList.size() == 0) {
                if (b.this.B || type != 1) {
                    b.this.a("APP ALREADY INSTALLED", g());
                    return;
                }
                return;
            }
            if (b.this.B || type != 1) {
                b.this.a((List<Campaign>) b.this.a(type, arrayList));
            }
            if (!b.this.C && b.this.D && !b.this.B) {
                b.this.a((List<Campaign>) b.this.a(type, arrayList));
            }
            if (!com.mintegral.msdk.mtgnative.c.c.b().containsKey(b.this.i) || !com.mintegral.msdk.mtgnative.c.c.b().get(b.this.i).booleanValue()) {
                int iIntValue = com.mintegral.msdk.mtgnative.c.c.e().containsKey(b.this.i) ? com.mintegral.msdk.mtgnative.c.c.e().get(b.this.i).intValue() : 1;
                int i2 = b.this.w + b.this.y;
                b.this.y = i2 <= iIntValue ? i2 : 0;
                return;
            }
            com.mintegral.msdk.mtgnative.c.c.a(b.this.x, b.this.i);
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void a(int i, String str) {
            b.i(b.this);
            if (this.b) {
                if (!b.this.C && this.e) {
                    com.mintegral.msdk.base.utils.h.b(b.e, "onFailed onnative fail");
                    b.this.a(str, g());
                    return;
                }
                return;
            }
            if (i == -1) {
                com.mintegral.msdk.mtgnative.c.c.b(b.this.x, b.this.i);
                b.this.y = 0;
            }
            if (this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onFailed");
                b.r.removeCallbacks(this.c);
            }
            if (b.this.C) {
                return;
            }
            if (g() == 1 || this.e) {
                b.this.a(str, g());
            }
        }

        public final void a(Runnable runnable) {
            this.c = runnable;
        }

        @Override // com.mintegral.msdk.mtgnative.d.a.b
        public final void b(List<Frame> list) {
            if (!this.b) {
                if (this.c != null) {
                    com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdLoaded");
                    b.r.removeCallbacks(this.c);
                }
                if (list == null || list.size() == 0) {
                    if (b.this.g.getAdListener() != null) {
                        b.s(b.this);
                        b.this.g.getAdListener().onAdLoadError("frame is empty");
                        return;
                    }
                    return;
                }
                if (this.d != null) {
                    this.d.b(list.size());
                    this.d.a();
                }
                Iterator<Frame> it = list.iterator();
                while (it.hasNext()) {
                    List<CampaignEx> campaigns = it.next().getCampaigns();
                    if (campaigns == null || campaigns.size() == 0) {
                        if (b.this.g.getAdListener() != null) {
                            b.s(b.this);
                            b.this.g.getAdListener().onAdLoadError("ads in frame is empty");
                            return;
                        }
                        return;
                    }
                    for (CampaignEx campaignEx : campaigns) {
                        if (b.G) {
                            campaignEx.loadImageUrlAsyncWithBlock(null);
                            campaignEx.loadIconUrlAsyncWithBlock(null);
                        }
                    }
                }
                if (b.this.g.getAdListener() != null) {
                    b.this.g.getAdListener().onAdFramesLoaded(list);
                }
            }
        }
    }

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    public class a implements com.mintegral.msdk.base.common.e.c, AdapterListener {
        private boolean b = false;
        private Runnable c;
        private int d;

        public a() {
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
            if (!this.b && this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdClicked");
                b.r.removeCallbacks(this.c);
            }
            if (b.this.g.getAdListener() != null) {
                b.this.g.getAdListener().onAdClick(campaign);
                b.this.s.a(campaign, b.this.i);
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onAdLoaded(List<Campaign> list) {
            if (this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdLoaded");
                b.r.removeCallbacks(this.c);
            }
            for (Campaign campaign : list) {
                if (b.G && campaign.getIconDrawable() == null) {
                    campaign.loadIconUrlAsyncWithBlock(null);
                }
                if (b.G && campaign.getBigDrawable() == null) {
                    campaign.loadImageUrlAsyncWithBlock(null);
                }
            }
            com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(6);
            if (bVarA != null) {
                bVarA.a(b.this.i, list);
            }
            if (!b.this.C) {
                b.this.a(list);
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onError(String str) {
            if (this.b) {
                if (!b.this.C) {
                    b.this.a(str, this.d);
                    return;
                }
                return;
            }
            if (this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onError");
                b.r.removeCallbacks(this.c);
            }
            if (this.d == 1 || !b.this.C) {
                b.this.a(str, this.d);
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onFrameAdLoaded(List<Frame> list) {
            if (!this.b) {
                if (this.c != null) {
                    com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdLoaded");
                    b.r.removeCallbacks(this.c);
                }
                Iterator<Frame> it = list.iterator();
                while (it.hasNext()) {
                    for (CampaignEx campaignEx : it.next().getCampaigns()) {
                        if (b.G) {
                            campaignEx.loadImageUrlAsyncWithBlock(null);
                            campaignEx.loadIconUrlAsyncWithBlock(null);
                        }
                    }
                }
                if (b.this.g.getAdListener() != null) {
                    b.this.g.getAdListener().onAdFramesLoaded(list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.mtgnative.c.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    public class C0122b implements com.mintegral.msdk.base.common.e.c, AdapterListener {
        private boolean b = false;
        private Runnable c;
        private int d;

        public C0122b() {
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
            if (!this.b) {
                if (this.c != null) {
                    com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdClicked");
                    b.r.removeCallbacks(this.c);
                }
                if (b.this.g.getAdListener() != null) {
                    b.this.g.getAdListener().onAdClick(campaign);
                }
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onAdLoaded(List<Campaign> list) {
            if (this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdLoaded");
                b.r.removeCallbacks(this.c);
            }
            for (Campaign campaign : list) {
                if (b.G && campaign.getIconDrawable() == null) {
                    campaign.loadIconUrlAsyncWithBlock(null);
                }
                if (b.G && campaign.getBigDrawable() == null) {
                    campaign.loadImageUrlAsyncWithBlock(null);
                }
            }
            com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(7);
            if (bVarA != null) {
                bVarA.a(b.this.i, list);
            }
            if (!b.this.C) {
                b.this.a(list);
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onError(String str) {
            if (this.b) {
                if (!b.this.C) {
                    b.this.a(str, this.d);
                    return;
                }
                return;
            }
            if (this.c != null) {
                com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onError");
                b.r.removeCallbacks(this.c);
            }
            if (this.d == 1 || !b.this.C) {
                b.this.a(str, this.d);
            }
        }

        @Override // com.mintegral.msdk.out.AdapterListener
        public final void onFrameAdLoaded(List<Frame> list) {
            if (!this.b) {
                if (this.c != null) {
                    com.mintegral.msdk.base.utils.h.b(b.e, "REMOVE CANCEL TASK ON onAdLoaded");
                    b.r.removeCallbacks(this.c);
                }
                Iterator<Frame> it = list.iterator();
                while (it.hasNext()) {
                    for (CampaignEx campaignEx : it.next().getCampaigns()) {
                        if (b.G) {
                            campaignEx.loadImageUrlAsyncWithBlock(null);
                            campaignEx.loadIconUrlAsyncWithBlock(null);
                        }
                    }
                }
                if (b.this.g.getAdListener() != null) {
                    b.this.g.getAdListener().onAdFramesLoaded(list);
                }
            }
        }
    }

    public final List<Campaign> b(String str) {
        List<Campaign> listA;
        int i;
        int i2;
        List<Campaign> list = null;
        if (this.a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.a);
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                listA = list;
                break;
            }
            com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA = com.mintegral.msdk.mtgnative.a.f.a(((Integer) arrayList.get(i3)).intValue());
            if (bVarA != null) {
                if ((((Integer) arrayList.get(i3)).intValue() == 1 || ((Integer) arrayList.get(i3)).intValue() == 2) && this.d.containsKey(MIntegralConstans.NATIVE_INFO)) {
                    i2 = this.S;
                } else {
                    i2 = this.v;
                }
                listA = a(((Integer) arrayList.get(i3)).intValue(), bVarA.b(str, i2));
                if (listA != null) {
                    break;
                }
            } else {
                listA = list;
            }
            i3++;
            list = listA;
        }
        if (listA == null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                com.mintegral.msdk.mtgnative.a.b<String, List<Campaign>> bVarA2 = com.mintegral.msdk.mtgnative.a.f.a(((Integer) arrayList.get(i4)).intValue());
                if ((((Integer) arrayList.get(i4)).intValue() == 1 || ((Integer) arrayList.get(i4)).intValue() == 2) && this.d.containsKey(MIntegralConstans.NATIVE_INFO)) {
                    i = this.S;
                } else {
                    i = this.v;
                }
                listA = a(((Integer) arrayList.get(i4)).intValue(), bVarA2.a(str, i));
                if (listA != null) {
                    return listA;
                }
            }
            return listA;
        }
        return listA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(final List<Campaign> list) {
        final int template;
        if (list == null || list.size() <= 0) {
            return false;
        }
        final MtgNativeHandler.AdListenerProxy adListener = this.g.getAdListener();
        if (adListener != null) {
            CampaignEx campaignEx = (CampaignEx) list.get(0);
            if (campaignEx != null) {
                template = campaignEx.getTemplate();
            } else {
                template = 2;
            }
            com.mintegral.msdk.base.b.l lVarA = com.mintegral.msdk.base.b.l.a(i.a(this.h));
            lVarA.d();
            for (int i = 0; i < list.size(); i++) {
                CampaignEx campaignEx2 = (CampaignEx) list.get(i);
                if (!lVarA.a(campaignEx2.getId())) {
                    com.mintegral.msdk.base.entity.d dVar = new com.mintegral.msdk.base.entity.d();
                    dVar.a(campaignEx2.getId());
                    dVar.a(campaignEx2.getFca());
                    dVar.b(campaignEx2.getFcb());
                    dVar.g();
                    dVar.e();
                    dVar.a(System.currentTimeMillis());
                    lVarA.a(dVar);
                }
            }
            int type = campaignEx.getType();
            if (this.Z && this.Y && type != 3 && type != 6 && type != 7) {
                if (f().c() == 3) {
                    final List<Campaign> listB = b(list);
                    if (list != null && list.size() > 0) {
                        a(list, new d() { // from class: com.mintegral.msdk.mtgnative.c.b.13
                            @Override // com.mintegral.msdk.mtgnative.c.b.d
                            public final void a() {
                                List listA = b.a(b.this, listB, true);
                                if (listA == null || listA.size() <= 0) {
                                    b.this.a(adListener, "has no ads");
                                } else {
                                    b.this.a((List<Campaign>) listA, template, adListener);
                                }
                            }
                        });
                    } else {
                        a(adListener, "has no ads");
                    }
                } else {
                    ArrayList arrayList = null;
                    if (list != null) {
                        for (Campaign campaign : list) {
                            if (campaign instanceof CampaignEx) {
                                CampaignEx campaignEx3 = (CampaignEx) campaign;
                                if (TextUtils.isEmpty(campaignEx3.getImageUrl()) && !TextUtils.isEmpty(campaignEx3.getVideoUrlEncode())) {
                                    ArrayList arrayList2 = arrayList == null ? new ArrayList() : arrayList;
                                    arrayList2.add(campaign);
                                    arrayList = arrayList2;
                                }
                            }
                        }
                    }
                    if (arrayList != null && arrayList.size() > 0) {
                        a(arrayList, new d() { // from class: com.mintegral.msdk.mtgnative.c.b.14
                            @Override // com.mintegral.msdk.mtgnative.c.b.d
                            public final void a() {
                                List listA = b.a(b.this, list, false);
                                if (listA == null || listA.size() <= 0) {
                                    b.this.a(adListener, "has no ads");
                                } else {
                                    b.this.a((List<Campaign>) listA, template, adListener);
                                }
                            }
                        });
                    } else {
                        a(list, template, adListener);
                    }
                }
            } else {
                a(list, template, adListener);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final List<Campaign> list, final int i, final NativeListener.NativeAdListener nativeAdListener) {
        r.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.b.15
            @Override // java.lang.Runnable
            public final void run() {
                b.s(b.this);
                nativeAdListener.onAdLoaded(list, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final NativeListener.NativeAdListener nativeAdListener, final String str) {
        r.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.b.2
            @Override // java.lang.Runnable
            public final void run() {
                nativeAdListener.onAdLoadError(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Campaign> a(int i, List<Campaign> list) {
        if (i == 1 && this.d.containsKey(MIntegralConstans.NATIVE_INFO) && list != null && list.size() > 0) {
            CampaignEx campaignEx = (CampaignEx) list.get(0);
            int template = campaignEx != null ? campaignEx.getTemplate() : 1;
            if (template == 2) {
                if (list != null && list.size() >= this.ah) {
                    return list.subList(0, this.ah);
                }
                return list;
            }
            if (template == 3 && list != null && list.size() >= this.ai) {
                return list.subList(0, this.ai);
            }
            return list;
        }
        return list;
    }

    private void a(final long j, final int i, final boolean z, final String str) {
        final UUID uuidL = com.mintegral.msdk.base.utils.c.l();
        if (uuidL == null) {
            this.P.put(str + "_" + z + "_ttc", false);
            this.P.put(str + "_" + z + "_post", false);
        } else {
            this.P.put(uuidL + str + "_" + z + "_ttc", false);
            this.P.put(uuidL + str + "_" + z + "_post", false);
        }
        final com.mintegral.msdk.base.common.e.a aVar = new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.mtgnative.c.b.3
            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                if (b.this.U == null) {
                    b.this.U = i.a(b.this.h);
                }
                com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(b.this.U);
                dVarA.c();
                b.this.T = dVarA.a(str);
                if (b.this.P != null && !b.this.P.isEmpty()) {
                    if (uuidL == null && b.this.P.containsKey(str + "_" + z + "_ttc")) {
                        b.this.P.put(str + "_" + z + "_ttc", true);
                    } else if (uuidL != null && b.this.P.containsKey(uuidL + str + "_" + z + "_ttc")) {
                        b.this.P.put(uuidL + str + "_" + z + "_ttc", true);
                    }
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        r.postDelayed(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.mtgnative.c.b.4
            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                boolean zBooleanValue = false;
                if (b.this.P != null && !b.this.P.isEmpty()) {
                    if (b.this.P.containsKey(str + "_" + z + "_ttc")) {
                        zBooleanValue = ((Boolean) b.this.P.get(str + "_" + z + "_ttc")).booleanValue();
                        b.this.P.remove(str + "_" + z + "_ttc");
                    }
                    if (b.this.P.containsKey(uuidL + str + "_" + z + "_ttc")) {
                        zBooleanValue = ((Boolean) b.this.P.get(uuidL + str + "_" + z + "_ttc")).booleanValue();
                        b.this.P.remove(uuidL + str + "_" + z + "_ttc");
                    }
                }
                if (!zBooleanValue) {
                    b.r.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.b.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.P != null && !b.this.P.isEmpty()) {
                                if (b.this.P.containsKey(str + "_" + z + "_post")) {
                                    b.this.P.put(str + "_" + z + "_post", true);
                                }
                                if (b.this.P.containsKey(uuidL + str + "_" + z + "_post")) {
                                    b.this.P.put(uuidL + str + "_" + z + "_post", true);
                                }
                            }
                            if (z) {
                                b.this.B = true;
                            } else {
                                b.this.B = false;
                            }
                            if (b.this.O != null) {
                                b.this.O.a(aVar);
                            }
                            b.this.a(1, j, i);
                        }
                    });
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        }, 90000L);
        com.mintegral.msdk.base.common.e.a.b bVar = new com.mintegral.msdk.base.common.e.a.b() { // from class: com.mintegral.msdk.mtgnative.c.b.5
            @Override // com.mintegral.msdk.base.common.e.a.b
            public final void a(int i2) {
                if (i2 == com.mintegral.msdk.base.common.e.a.EnumC0110a.e) {
                    b.r.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.c.b.5.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (z) {
                                b.this.B = true;
                            }
                            boolean zBooleanValue = false;
                            if (b.this.P != null && !b.this.P.isEmpty()) {
                                if (b.this.P.containsKey(str + "_" + z + "_post")) {
                                    zBooleanValue = ((Boolean) b.this.P.get(str + "_" + z + "_post")).booleanValue();
                                    b.this.P.remove(str + "_" + z + "_post");
                                }
                                if (b.this.P.containsKey(uuidL + str + "_" + z + "_post")) {
                                    zBooleanValue = ((Boolean) b.this.P.get(uuidL + str + "_" + z + "_post")).booleanValue();
                                    b.this.P.remove(uuidL + str + "_" + z + "_post");
                                }
                            }
                            if (!zBooleanValue) {
                                b.this.a(1, j, i);
                            }
                        }
                    });
                }
            }
        };
        if (this.O == null) {
            this.O = new com.mintegral.msdk.base.common.e.b(this.h);
        }
        if (this.O != null) {
            this.O.a(aVar, bVar);
        }
    }

    public static boolean a(Map<String, Object> map) {
        if (map != null) {
            try {
                if (map.containsKey("app_id") && map.containsKey(MIntegralConstans.APP_KEY) && map.containsKey(MIntegralConstans.KEY_WORD) && map.get(MIntegralConstans.KEY_WORD) != null) {
                    com.mintegral.msdk.base.utils.h.b(e, "有smart 参数");
                    return true;
                }
            } catch (Exception e2) {
                com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e2));
            }
        }
        com.mintegral.msdk.base.utils.h.b(e, "木有smart 参数");
        return false;
    }

    public static List<String> b(Map<String, Object> map) {
        ArrayList arrayList;
        try {
            if (map.get(MIntegralConstans.KEY_WORD) instanceof String) {
                String str = (String) map.get(MIntegralConstans.KEY_WORD);
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() == 0) {
                    return null;
                }
                arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(TtmlNode.TAG_P);
                            if (TextUtils.isEmpty(strOptString)) {
                                continue;
                            } else {
                                arrayList.add(strOptString);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e));
                    }
                }
                com.mintegral.msdk.base.utils.h.d(e, com.mintegral.msdk.mtgnative.b.a.a(e));
            } else {
                arrayList = null;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    private static class f implements com.mintegral.msdk.videocommon.download.g.a {
        private String a;
        private CampaignEx b;
        private long c = System.currentTimeMillis();
        private boolean d;

        public f(String str, CampaignEx campaignEx, boolean z) {
            this.d = true;
            this.a = str;
            this.b = campaignEx;
            this.d = z;
        }

        @Override // com.mintegral.msdk.videocommon.download.g.a
        public final void a(String str) {
            try {
                if (this.d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                    u uVarA = u.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
                    n nVar = new n("2000043", 20, String.valueOf(jCurrentTimeMillis), str, this.b.getId(), this.a, "", "2");
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.c("1");
                    uVarA.a(nVar);
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(b.e, com.mintegral.msdk.mtgnative.b.a.a(e));
            }
        }

        @Override // com.mintegral.msdk.videocommon.download.g.a
        public final void a(String str, String str2) {
            try {
                if (this.d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                    u uVarA = u.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
                    n nVar = new n("2000043", 21, String.valueOf(jCurrentTimeMillis), str, this.b.getId(), this.a, str2, "2");
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.c("1");
                    uVarA.a(nVar);
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(b.e, com.mintegral.msdk.mtgnative.b.a.a(e));
            }
        }
    }

    /* JADX INFO: compiled from: NativeController.java */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class h implements com.mintegral.msdk.videocommon.download.g.c {
        String a;
        CampaignEx b;
        private long c = System.currentTimeMillis();
        private boolean d;

        public h(String str, CampaignEx campaignEx, boolean z) {
            this.d = true;
            this.a = str;
            this.b = campaignEx;
            this.d = z;
        }

        @Override // com.mintegral.msdk.videocommon.download.g.c
        public final void a(String str) {
            try {
                if (this.d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                    u uVarA = u.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
                    n nVar = new n("2000043", 1, String.valueOf(jCurrentTimeMillis), str, this.b.getId(), this.a, "", "1");
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.c("2");
                    uVarA.a(nVar);
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(b.e, com.mintegral.msdk.mtgnative.b.a.a(e));
            }
        }

        @Override // com.mintegral.msdk.videocommon.download.g.c
        public final void a(String str, String str2) {
            try {
                if (this.d) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                    u uVarA = u.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
                    n nVar = new n("2000043", 3, String.valueOf(jCurrentTimeMillis), str2, this.b.getId(), this.a, str, "1");
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.c("2");
                    uVarA.a(nVar);
                }
            } catch (Exception e) {
                com.mintegral.msdk.base.utils.h.d(b.e, com.mintegral.msdk.mtgnative.b.a.a(e));
            }
        }
    }

    public static void b() {
        com.mintegral.msdk.base.utils.e.a();
    }

    public static void a(String str, CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(str) && campaignEx != null && com.mintegral.msdk.base.controller.a.d().i() != null) {
            k kVarA = k.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
            com.mintegral.msdk.base.entity.c cVar = new com.mintegral.msdk.base.entity.c();
            cVar.a(System.currentTimeMillis());
            cVar.b(str);
            cVar.a(campaignEx.getId());
            kVarA.a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mintegral.msdk.b.d f() {
        com.mintegral.msdk.b.b.a();
        this.ac = com.mintegral.msdk.b.b.c("", this.i);
        if (this.ac == null) {
            this.ac = com.mintegral.msdk.b.d.b(this.i);
        }
        return this.ac;
    }

    private List<Campaign> b(List<Campaign> list) {
        if (list != null) {
            CampaignEx campaignEx = null;
            for (int size = list.size() - 1; size >= 0; size--) {
                try {
                    campaignEx = (CampaignEx) list.get(size);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                    Campaign campaignRemove = list.remove(size);
                    com.mintegral.msdk.mtgnative.a.f.a(campaignEx.getType()).a(this.i, campaignRemove);
                    com.mintegral.msdk.base.utils.h.a(e, "remove no videoURL ads:" + campaignRemove);
                }
            }
        }
        return list;
    }

    private void a(final List<Campaign> list, final d dVar) {
        g();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.aa = new Timer();
        this.aa.schedule(new TimerTask() { // from class: com.mintegral.msdk.mtgnative.c.b.7
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                com.mintegral.msdk.base.utils.h.a(b.e, "search campain status");
                if (System.currentTimeMillis() - jCurrentTimeMillis < 60000) {
                    int iN = com.mintegral.msdk.base.utils.c.n(b.this.h);
                    int iJ = b.this.f().j();
                    if (iN != 9 && iJ == 2) {
                        dVar.a();
                        b.this.g();
                        return;
                    }
                    if (iJ == 3) {
                        dVar.a();
                        b.this.g();
                        return;
                    }
                    Iterator it = list.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        com.mintegral.msdk.videocommon.download.a aVarA = com.mintegral.msdk.videocommon.download.c.getInstance().a(b.this.i, ((Campaign) it.next()).getId());
                        z = aVarA != null && com.mintegral.msdk.videocommon.download.k.a(aVarA, b.this.f().b());
                    }
                    if (z) {
                        dVar.a();
                        b.this.g();
                        return;
                    }
                    return;
                }
                dVar.a();
                b.this.g();
            }
        }, 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.aa != null) {
            this.aa.cancel();
            this.aa = null;
        }
    }

    static /* synthetic */ void a(b bVar, CampaignEx campaignEx) {
        if (campaignEx.isReportClick()) {
            return;
        }
        campaignEx.setReportClick(true);
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().h() == null) {
            return;
        }
        com.mintegral.msdk.click.a.a(bVar.h, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().h(), false);
    }

    static /* synthetic */ void a(b bVar, final CampaignEx campaignEx, View view, List list) {
        try {
            com.mintegral.msdk.base.utils.h.d(e, "trackView start");
            com.mintegral.msdk.mtgnative.c.a.InterfaceC0121a interfaceC0121a = new com.mintegral.msdk.mtgnative.c.a.InterfaceC0121a() { // from class: com.mintegral.msdk.mtgnative.c.b.11
                @Override // com.mintegral.msdk.mtgnative.c.a.InterfaceC0121a
                public final void a(ArrayList<View> arrayList) {
                    com.mintegral.msdk.base.utils.h.d(b.e, "trackView onVisibilityChanged");
                    if (arrayList.size() > 0) {
                        com.mintegral.msdk.base.utils.h.d(b.e, "trackView send");
                        b.this.a(campaignEx);
                    }
                }
            };
            com.mintegral.msdk.mtgnative.c.a aVar = new com.mintegral.msdk.mtgnative.c.a(list, interfaceC0121a, new Handler(Looper.getMainLooper()));
            aVar.a(view);
            if (bVar.Q != null) {
                bVar.Q.add(aVar);
            }
            if (bVar.R != null) {
                bVar.R.add(interfaceC0121a);
            }
        } catch (Exception e2) {
        }
    }

    static /* synthetic */ void b(b bVar, List list) {
        try {
            if (list.size() > 0) {
                com.mintegral.msdk.base.utils.h.b(e, "===创建下载任务");
                try {
                    Class.forName("com.mintegral.msdk.nativex.view.MTGMediaView");
                    Class.forName("com.mintegral.msdk.videocommon.download.c");
                    Class<?> cls = Class.forName("com.mintegral.msdk.videocommon.download.c");
                    Class<?> cls2 = Class.forName("com.mintegral.msdk.videocommon.listener.a");
                    Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                    if (objInvoke != null) {
                        cls.getMethod("createUnitCache", Context.class, String.class, List.class, Integer.TYPE, cls2).invoke(objInvoke, bVar.h, bVar.i, list, 1, null);
                        cls.getMethod("load", String.class).invoke(objInvoke, bVar.i);
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        CampaignEx campaignEx = (CampaignEx) it.next();
                        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getImageUrl())) {
                            com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).a(campaignEx.getImageUrl(), new com.mintegral.msdk.base.common.c.c() { // from class: com.mintegral.msdk.mtgnative.c.b.6
                                @Override // com.mintegral.msdk.base.common.c.c
                                public final void onSuccessLoad(Bitmap bitmap, String str) {
                                }

                                @Override // com.mintegral.msdk.base.common.c.c
                                public final void onFailedLoad(String str, String str2) {
                                }
                            });
                        }
                        try {
                            Class.forName("com.mintegral.msdk.videocommon.download.g");
                            String str = campaignEx.getendcard_url();
                            if (!TextUtils.isEmpty(str)) {
                                if (str.contains(".zip") && str.contains("md5filename")) {
                                    com.mintegral.msdk.videocommon.download.g.a().a(str, new h(bVar.i, campaignEx, TextUtils.isEmpty(j.a().a(str))));
                                } else {
                                    com.mintegral.msdk.videocommon.download.g.a().a(str, new f(bVar.i, campaignEx, TextUtils.isEmpty(com.mintegral.msdk.videocommon.download.h.a().a(str))));
                                }
                            }
                        } catch (Exception e2) {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.d(e, "please import the videocommon and nativex aar");
                    return;
                }
            }
            com.mintegral.msdk.base.utils.h.b(e, "onload 不用下载视频素材 size为0");
        } catch (Throwable th2) {
            if (MIntegralConstans.DEBUG) {
                th2.printStackTrace();
            }
        }
    }

    static /* synthetic */ List a(b bVar, List list, boolean z) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Campaign campaign = (Campaign) list.get(size);
                com.mintegral.msdk.videocommon.download.a aVarA = com.mintegral.msdk.videocommon.download.c.getInstance().a(bVar.i, campaign.getId());
                if (z) {
                    if (aVarA == null || !com.mintegral.msdk.videocommon.download.k.a(aVarA, bVar.f().b())) {
                        com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(bVar.i, (Campaign) list.remove(size));
                    }
                } else if (campaign instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    if (TextUtils.isEmpty(campaignEx.getImageUrl()) && !TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) && (aVarA == null || !com.mintegral.msdk.videocommon.download.k.a(aVarA, bVar.f().b()))) {
                        com.mintegral.msdk.mtgnative.a.f.a(campaign.getType()).a(bVar.i, (Campaign) list.remove(size));
                    }
                }
            }
        }
        return list;
    }
}
