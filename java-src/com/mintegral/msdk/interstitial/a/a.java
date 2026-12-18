package com.mintegral.msdk.interstitial.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.b.d;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.entity.e;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.o;
import com.my.target.be;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: IntersAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private Context a;
    private String b;
    private int c;
    private boolean d;
    private int e;
    private String f;
    private String g;
    private String h;
    private com.mintegral.msdk.interstitial.c.a.C0117a i;
    private d j;
    private Handler k;
    private b l;
    private boolean m = false;
    private boolean n = false;

    static /* synthetic */ boolean m(a aVar) {
        aVar.m = true;
        return true;
    }

    static /* synthetic */ boolean n(a aVar) {
        aVar.n = true;
        return true;
    }

    public a(Context context, String str, String str2, boolean z) {
        this.a = context;
        this.b = str;
        this.h = str2;
        this.d = z;
        String strK = com.mintegral.msdk.base.controller.a.d().k();
        com.mintegral.msdk.b.b.a();
        this.j = com.mintegral.msdk.b.b.c(strK, str);
        if (this.j == null) {
            h.b("IntersAdapter", "获取默认的unitsetting");
            this.j = d.e(this.b);
        }
        this.k = new Handler(Looper.getMainLooper()) { // from class: com.mintegral.msdk.interstitial.a.a.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    switch (message.what) {
                        case 1:
                            h.b("IntersAdapter", "handler id获取成功 开始load mTtcIds:" + a.this.f + "  mExcludes:" + a.this.g);
                            a.this.c();
                            break;
                        case 2:
                            h.b("IntersAdapter", "handler id获取超时  开始load mTtcIds:" + a.this.f + "  mExcludes:" + a.this.g);
                            a.this.c();
                            break;
                        case 3:
                            if (a.this.i != null) {
                                h.b("IntersAdapter", "handler 数据load成功");
                                a.this.i.a(a.this.d);
                            }
                            break;
                        case 4:
                            if (a.this.i != null) {
                                h.b("IntersAdapter", "handler 数据load失败");
                                if (message.obj != null && (message.obj instanceof String)) {
                                    a.this.i.a(a.this.d, (String) message.obj);
                                }
                            }
                            break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x000a, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mintegral.msdk.base.entity.CampaignEx a() {
        /*
            r7 = this;
            r1 = 0
            java.lang.String r0 = r7.b     // Catch: java.lang.Exception -> L7c
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto Lb
            r0 = r1
        La:
            return r0
        Lb:
            r7.h()     // Catch: java.lang.Exception -> L7c
            java.util.List r3 = r7.i()     // Catch: java.lang.Exception -> L7c
            if (r3 == 0) goto L1a
            int r0 = r3.size()     // Catch: java.lang.Exception -> L7c
            if (r0 > 0) goto L23
        L1a:
            java.lang.String r0 = "IntersAdapter"
            java.lang.String r2 = "adapter allCamp is null"
            com.mintegral.msdk.base.utils.h.b(r0, r2)     // Catch: java.lang.Exception -> L7c
            r0 = r1
            goto La
        L23:
            r0 = 0
            r2 = r0
        L25:
            int r0 = r3.size()     // Catch: java.lang.Exception -> L7c
            if (r2 >= r0) goto L87
            java.lang.Object r0 = r3.get(r2)     // Catch: java.lang.Exception -> L7c
            com.mintegral.msdk.base.entity.CampaignEx r0 = (com.mintegral.msdk.base.entity.CampaignEx) r0     // Catch: java.lang.Exception -> L7c
            java.lang.String r4 = "IntersAdapter"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7c
            java.lang.String r6 = "html url:"
            r5.<init>(r6)     // Catch: java.lang.Exception -> L7c
            java.lang.String r6 = r0.getHtmlUrl()     // Catch: java.lang.Exception -> L7c
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Exception -> L7c
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L7c
            com.mintegral.msdk.base.utils.h.a(r4, r5)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L89
            java.lang.String r4 = r0.getHtmlUrl()     // Catch: java.lang.Exception -> L7c
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L7c
            if (r4 != 0) goto L89
            java.lang.String r2 = r0.getHtmlUrl()     // Catch: java.lang.Exception -> L7c
            java.lang.String r3 = "IntersAdapter"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7c
            java.lang.String r5 = "adapter htmlurl:"
            r4.<init>(r5)     // Catch: java.lang.Exception -> L7c
            java.lang.StringBuilder r2 = r4.append(r2)     // Catch: java.lang.Exception -> L7c
            java.lang.String r4 = " id:"
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.lang.Exception -> L7c
            java.lang.String r4 = r0.getId()     // Catch: java.lang.Exception -> L7c
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.lang.Exception -> L7c
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L7c
            com.mintegral.msdk.base.utils.h.b(r3, r2)     // Catch: java.lang.Exception -> L7c
            goto La
        L7c:
            r0 = move-exception
            r0.printStackTrace()
            java.lang.String r0 = "IntersAdapter"
            java.lang.String r2 = "==getIntersAvaCampaign 获取campaign 出错"
            com.mintegral.msdk.base.utils.h.d(r0, r2)
        L87:
            r0 = r1
            goto La
        L89:
            int r0 = r2 + 1
            r2 = r0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mintegral.msdk.interstitial.a.a.a():com.mintegral.msdk.base.entity.CampaignEx");
    }

    public final void b() {
        if (this.a == null) {
            a("context is null");
            return;
        }
        if (TextUtils.isEmpty(this.b)) {
            a("unitid is null");
            return;
        }
        if (this.j == null) {
            a("unitSetting is null please call load");
            return;
        }
        int iO = this.j.o();
        if (iO <= 0) {
            h.b("IntersAdapter", "aqn为-1和0 不请求 直接返回失败 apiRepNum：" + iO);
            a("controller don't request ad");
            return;
        }
        h.b("IntersAdapter", "load 开始清除过期数据");
        h();
        List<CampaignEx> listI = i();
        if (listI != null && listI.size() > 0) {
            h.b("IntersAdapter", "load 本地已有缓存数量：" + listI.size());
            f();
            return;
        }
        MintegralThreadBridge.threadStart(new Thread(new RunnableC0116a()));
        if (this.k != null) {
            this.l = new b();
            this.k.postDelayed(this.l, 90000L);
        } else {
            h.b("IntersAdapter", "handler 为空 直接load");
            c();
        }
    }

    public final void c() {
        int i;
        try {
            if (this.a == null) {
                a("context is null");
                return;
            }
            if (TextUtils.isEmpty(this.b)) {
                a("unitid is null");
                return;
            }
            if (this.j == null) {
                a("unitSetting is null please call load");
                return;
            }
            h.b("IntersAdapter", "load 开始准备请求参数");
            String strK = com.mintegral.msdk.base.controller.a.d().k();
            String md5 = CommonMD5.getMD5(com.mintegral.msdk.base.controller.a.d().k() + com.mintegral.msdk.base.controller.a.d().l());
            if (this.d) {
                i = 3;
            } else {
                i = 2;
            }
            this.e = 1;
            if (this.j.p() > 0) {
                this.e = this.j.p();
            }
            int iO = this.j.o() > 0 ? this.j.o() : 1;
            String str = this.g;
            String str2 = this.f;
            String strN = n();
            String strO = o();
            this.c = k();
            String strM = m();
            if (TextUtils.isEmpty(this.h)) {
                this.h = "0";
            }
            l lVar = new l();
            o.a(lVar, "app_id", strK);
            o.a(lVar, MIntegralConstans.PROPERTIES_UNIT_ID, this.b);
            o.a(lVar, "sign", md5);
            o.a(lVar, be.a.CATEGORY, this.h);
            o.a(lVar, "req_type", String.valueOf(i));
            o.a(lVar, "ad_num", String.valueOf(iO));
            o.a(lVar, "tnum", new StringBuilder().append(this.e).toString());
            o.a(lVar, "only_impression", "1");
            o.a(lVar, "ping_mode", "1");
            o.a(lVar, "ttc_ids", str2);
            o.a(lVar, "display_cids", strN);
            o.a(lVar, "exclude_ids", str);
            o.a(lVar, "install_ids", strO);
            o.a(lVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
            o.a(lVar, "session_id", strM);
            o.a(lVar, "ad_type", "279");
            o.a(lVar, "offset", new StringBuilder().append(this.c).toString());
            new com.mintegral.msdk.interstitial.d.a(this.a).a(com.mintegral.msdk.base.common.a.h, lVar, new com.mintegral.msdk.interstitial.d.b() { // from class: com.mintegral.msdk.interstitial.a.a.2
                @Override // com.mintegral.msdk.interstitial.d.b
                public final void a(CampaignUnit campaignUnit) {
                    try {
                        h.b("IntersAdapter", "onLoadCompaginSuccess 数据刚请求回来");
                        a.a(a.this, campaignUnit);
                    } catch (Exception e) {
                        e.printStackTrace();
                        h.b("IntersAdapter", "onLoadCompaginSuccess 数据刚请求失败");
                        a.this.a("can't show because unknow error");
                        a.this.l();
                    }
                }

                @Override // com.mintegral.msdk.interstitial.d.b
                public final void a(int i2, String str3) {
                    h.d("IntersAdapter", str3);
                    h.b("IntersAdapter", "onLoadCompaginFailed load失败 errorCode:" + i2 + " msg:" + str3);
                    a.this.a(str3);
                    a.this.l();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            a("can't show because unknow error");
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.k != null) {
            this.k.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            if (this.k != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 4;
                this.k.sendMessage(messageObtain);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g() {
        String strA = "";
        try {
            com.mintegral.msdk.b.b.a();
            com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            JSONArray jSONArray = new JSONArray();
            if (aVarB != null && aVarB.aE() == 1) {
                h.b("IntersAdapter", "excludes cfc:" + aVarB.aE());
                long[] jArrC = com.mintegral.msdk.base.b.l.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).c();
                if (jArrC != null) {
                    for (long j : jArrC) {
                        h.b("IntersAdapter", "excludes campaignIds:" + jArrC);
                        jSONArray.put(j);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                strA = com.mintegral.msdk.base.utils.l.a(jSONArray);
            }
            h.b("IntersAdapter", "get excludes:" + strA);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return strA;
    }

    private void h() {
        try {
            if (com.mintegral.msdk.interstitial.b.a.a() != null) {
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                }
                com.mintegral.msdk.interstitial.b.a.a().a(aVarB.az() * 1000, this.b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private List<CampaignEx> i() {
        try {
            if (com.mintegral.msdk.interstitial.b.a.a() == null) {
                return null;
            }
            return com.mintegral.msdk.interstitial.b.a.a().a(this.b);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void a(com.mintegral.msdk.interstitial.c.a.C0117a c0117a) {
        this.i = c0117a;
    }

    private List<CampaignEx> a(List<CampaignEx> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    h.b("IntersAdapter", "onload 总共返回 的compaign有：" + list.size());
                    int iP = this.j.p();
                    for (int i = 0; i < list.size() && i < this.e && arrayList.size() < iP; i++) {
                        CampaignEx campaignEx = list.get(i);
                        if (campaignEx != null && campaignEx.getOfferType() == 1 && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                            h.b("IntersAdapter", "offertype=1 但是videourl为空");
                        } else if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getHtmlUrl()) && campaignEx.getOfferType() != 99) {
                            if (!com.mintegral.msdk.base.utils.l.a(this.a, campaignEx.getPackageName())) {
                                arrayList.add(campaignEx);
                            } else if (com.mintegral.msdk.base.utils.l.a(campaignEx)) {
                                arrayList.add(campaignEx);
                            }
                        }
                    }
                    h.b("IntersAdapter", "onload 返回有以下有效的compaign：" + arrayList.size());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    private int j() {
        try {
            Map<String, Integer> map = com.mintegral.msdk.interstitial.c.a.d;
            int iIntValue = (TextUtils.isEmpty(this.b) || map == null || !map.containsKey(this.b)) ? 1 : map.get(this.b).intValue();
            if (iIntValue <= 0) {
                return 1;
            }
            return iIntValue;
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    private int k() {
        int i = 0;
        try {
            int iA = !TextUtils.isEmpty(this.b) ? com.mintegral.msdk.interstitial.c.a.a(this.b) : 0;
            i = iA <= j() ? iA : 0;
            h.b("IntersAdapter", "getCurrentOffset:" + i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            if (!TextUtils.isEmpty(this.b)) {
                com.mintegral.msdk.interstitial.c.a.a(this.b, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String m() {
        try {
            if (TextUtils.isEmpty(com.mintegral.msdk.interstitial.c.a.a)) {
                return "";
            }
            return com.mintegral.msdk.interstitial.c.a.a;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private String n() {
        List<String> list;
        try {
            if (com.mintegral.msdk.interstitial.c.a.b != null) {
                Map<String, List<String>> map = com.mintegral.msdk.interstitial.c.a.b;
                if (!TextUtils.isEmpty(this.b) && map.containsKey(this.b) && (list = map.get(this.b)) != null && list.size() > 0) {
                    return list.toString();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    private static String o() {
        try {
            JSONArray jSONArray = new JSONArray();
            com.mintegral.msdk.base.controller.a.d();
            List<Long> listG = com.mintegral.msdk.base.controller.a.g();
            if (listG != null && listG.size() > 0) {
                Iterator<Long> it = listG.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().longValue());
                }
            }
            if (jSONArray.length() > 0) {
                return com.mintegral.msdk.base.utils.l.a(jSONArray);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.interstitial.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IntersAdapter.java */
    /* JADX INFO: loaded from: classes3.dex */
    public class RunnableC0116a implements Runnable {
        public RunnableC0116a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVarA;
            try {
                h.b("IntersAdapter", "=====getTtcRunnable 开始获取 mTtcIds:" + a.this.f + "  mExcludes:" + a.this.g);
                if (a.this.a != null && (iVarA = i.a(a.this.a)) != null) {
                    com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(iVarA);
                    dVarA.c();
                    a.this.f = dVarA.a(a.this.b);
                }
                a.this.g = a.g();
                h.b("IntersAdapter", "=====getTtcRunnable 获取完毕 mTtcIds:" + a.this.f + "  mExcludes:" + a.this.g);
                if (a.this.n) {
                    h.b("IntersAdapter", "=====getTtcRunnable 获取ttcid和excludeids超时 mIsGetTtcExcIdsTimeout：" + a.this.n + " mIsGetTtcExcIdsSuccess:" + a.this.m);
                    return;
                }
                h.b("IntersAdapter", "=====getTtcRunnable 获取ttcid和excludeids没有超时 mIsGetTtcExcIdsTimeout:" + a.this.n + " mIsGetTtcExcIdsSuccess:" + a.this.m);
                if (a.this.l != null) {
                    h.b("IntersAdapter", "=====getTtcRunnable 删除 获取ttcid的超时任务");
                    a.this.k.removeCallbacks(a.this.l);
                }
                a.m(a.this);
                h.b("IntersAdapter", "=====getTtcRunnable 给handler发送消息 mTtcIds:" + a.this.f + "  mExcludes:" + a.this.g);
                if (a.this.k != null) {
                    a.this.k.sendEmptyMessage(1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: IntersAdapter.java */
    /* JADX INFO: loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                h.b("IntersAdapter", "=====超时task 开始执行 mTtcIds:" + a.this.f + "  mExcludes:" + a.this.g);
                if (a.this.m) {
                    h.b("IntersAdapter", "超时task 已经成功获取ttcid excludeids mIsGetTtcExcIdsTimeout:" + a.this.n + " mIsGetTtcExcIdsSuccess:" + a.this.m + "超时task不做处理");
                } else {
                    h.b("IntersAdapter", "获取ttcid excludeids超时 mIsGetTtcExcIdsTimeout:" + a.this.n + " mIsGetTtcExcIdsSuccess:" + a.this.m);
                    a.n(a.this);
                    if (a.this.k != null) {
                        a.this.k.sendEmptyMessage(2);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final boolean d() {
        return this.d;
    }

    static /* synthetic */ void a(a aVar, CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
            aVar.a("no server ads available");
            return;
        }
        final ArrayList<CampaignEx> ads = campaignUnit.getAds();
        final List<CampaignEx> listA = aVar.a(ads);
        if (campaignUnit != null) {
            String sessionId = campaignUnit.getSessionId();
            if (!TextUtils.isEmpty(sessionId)) {
                h.b("IntersAdapter", "onload sessionId:" + sessionId);
                com.mintegral.msdk.interstitial.c.a.a = sessionId;
            }
        }
        try {
            h.b("IntersAdapter", "onload offset相加前 " + aVar.c + " mTnum:" + aVar.e);
            aVar.c += aVar.e;
            int iJ = aVar.j();
            if (aVar.c > iJ) {
                h.b("IntersAdapter", "onload 重置offset为0 :" + iJ);
                aVar.c = 0;
            }
            h.b("IntersAdapter", "onload 算出 下次的offset是:" + aVar.c);
            if (!TextUtils.isEmpty(aVar.b)) {
                com.mintegral.msdk.interstitial.c.a.a(aVar.b, aVar.c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (ads != null && ads.size() > 0) {
            h.b("IntersAdapter", "在主线程 开始处理vba");
            if (ads == null || ads.size() == 0 || aVar.j == null || aVar.a == null) {
                h.b("IntersAdapter", "处理vba null retun");
            }
        }
        com.mintegral.msdk.base.utils.l.a((List<CampaignEx>) ads);
        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.interstitial.a.a.3
            @Override // java.lang.Runnable
            public final void run() {
                h.b("IntersAdapter", "在子线程处理业务逻辑 开始");
                if (listA != null && listA.size() > 0) {
                    h.d("IntersAdapter", "onload load成功 size:" + listA.size());
                    h.b("IntersAdapter", "onload 把广告存在本地 size:" + listA.size());
                    a.a(a.this.b, listA);
                    a.this.f();
                } else {
                    h.d("IntersAdapter", "onload load失败 size:0");
                    a.this.a("no ads available");
                }
                com.mintegral.msdk.base.b.l.a(i.a(a.this.a)).d();
                if (ads != null && ads.size() > 0) {
                    a.a(a.this, ads);
                }
                h.b("IntersAdapter", "在子线程处理业务逻辑 完成");
            }
        }));
    }

    static /* synthetic */ void a(String str, List list) {
        if (com.mintegral.msdk.interstitial.b.a.a() != null) {
            com.mintegral.msdk.interstitial.b.a aVarA = com.mintegral.msdk.interstitial.b.a.a();
            try {
                if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        aVarA.b((CampaignEx) it.next(), str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static /* synthetic */ void a(a aVar, List list) {
        h.b("IntersAdapter", "onload 开始 更新本机已安装广告列表");
        if (aVar.a == null || list == null || list.size() == 0) {
            h.b("IntersAdapter", "onload 列表为空 不做更新本机已安装广告列表");
            return;
        }
        com.mintegral.msdk.base.b.l lVarA = com.mintegral.msdk.base.b.l.a(i.a(aVar.a));
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i);
            if (campaignEx != null) {
                if (com.mintegral.msdk.base.utils.l.a(aVar.a, campaignEx.getPackageName())) {
                    if (com.mintegral.msdk.base.controller.a.c() != null) {
                        com.mintegral.msdk.base.controller.a.c().add(new e(campaignEx.getId(), campaignEx.getPackageName()));
                        z = true;
                    }
                } else if (lVarA != null && !lVarA.a(campaignEx.getId())) {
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
        if (!z) {
            return;
        }
        h.b("IntersAdapter", "更新安装列表");
        com.mintegral.msdk.base.controller.a.d().f();
    }
}
