package com.mintegral.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: UnitCacheCtroller.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    private com.mintegral.msdk.videocommon.listener.a d;
    private ExecutorService h;
    private String j;
    private com.mintegral.msdk.videocommon.e.c k;
    private int m;
    private List<CampaignEx> b = new ArrayList();
    private boolean c = true;
    private d e = new d() { // from class: com.mintegral.msdk.videocommon.download.k.1
        @Override // com.mintegral.msdk.videocommon.download.d
        public final void a(long j, int i) {
            if (i == 5 || i == 4) {
                k.a(k.this);
                k.this.c();
            }
            if (i == 2) {
                k.a(k.this);
            }
        }
    };
    private CopyOnWriteArrayList<Map<String, a>> f = new CopyOnWriteArrayList<>();
    private long i = 3600;
    private int l = 2;
    com.mintegral.msdk.b.d a = null;
    private Context g = com.mintegral.msdk.base.controller.a.d().i();

    static /* synthetic */ boolean a(k kVar) {
        kVar.c = true;
        return true;
    }

    public k(List<CampaignEx> list, ExecutorService executorService, String str, int i) {
        this.m = 1;
        if (this.b != null && list != null) {
            this.b.addAll(list);
        }
        this.h = executorService;
        this.j = str;
        this.m = i;
        b(this.b);
    }

    public final void a(com.mintegral.msdk.videocommon.listener.a aVar) {
        this.d = aVar;
    }

    public final void a(List<CampaignEx> list) {
        if (this.b != null && list != null) {
            this.b.addAll(list);
        }
        b(this.b);
    }

    private void b(List<CampaignEx> list) {
        int i;
        boolean z;
        if (list == null) {
            return;
        }
        if (this.f != null) {
            try {
                synchronized (this.f) {
                    System.currentTimeMillis();
                    for (int i2 = 0; i2 < this.f.size(); i2 = i + 1) {
                        Map<String, a> map = this.f.get(i2);
                        Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                        i = i2;
                        while (it.hasNext()) {
                            a value = it.next().getValue();
                            if (value != null && value.k() != null && value.a()) {
                                value.l();
                                this.f.remove(map);
                                i--;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.d("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
        switch (this.m) {
            case 1:
                try {
                    if (!TextUtils.isEmpty(this.j)) {
                        com.mintegral.msdk.b.b.a();
                        this.a = com.mintegral.msdk.b.b.c(com.mintegral.msdk.base.controller.a.d().k(), this.j);
                        if (this.a == null) {
                            this.a = com.mintegral.msdk.b.d.b(this.j);
                        }
                        if (this.a != null) {
                            this.i = this.a.h();
                            this.l = this.a.j();
                        }
                    }
                } catch (Exception e) {
                    com.mintegral.msdk.base.utils.h.d("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                    return;
                }
                break;
            case 2:
                try {
                    if (!TextUtils.isEmpty(this.j)) {
                        com.mintegral.msdk.b.b.a();
                        com.mintegral.msdk.b.d dVarC = com.mintegral.msdk.b.b.c(com.mintegral.msdk.base.controller.a.d().k(), this.j);
                        if (dVarC == null) {
                            dVarC = com.mintegral.msdk.b.d.c(this.j);
                        }
                        if (dVarC != null) {
                            this.i = dVarC.h();
                            this.l = dVarC.j();
                        }
                    }
                } catch (Exception e2) {
                    com.mintegral.msdk.base.utils.h.d("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                    return;
                }
                break;
            case 3:
                try {
                    Class.forName("com.mintegral.msdk.videocommon.e.a");
                    com.mintegral.msdk.videocommon.e.b.a();
                    com.mintegral.msdk.videocommon.e.a aVarB = com.mintegral.msdk.videocommon.e.b.b();
                    if (aVarB == null) {
                        com.mintegral.msdk.videocommon.e.b.a();
                        com.mintegral.msdk.videocommon.e.b.c();
                    }
                    if (aVarB != null) {
                        this.i = aVarB.g();
                    }
                    if (!TextUtils.isEmpty(this.j)) {
                        com.mintegral.msdk.videocommon.e.b.a();
                        this.k = com.mintegral.msdk.videocommon.e.b.a(com.mintegral.msdk.base.controller.a.d().k(), this.j);
                    }
                    if (this.k != null) {
                        this.l = this.k.D();
                    }
                } catch (Exception e3) {
                    com.mintegral.msdk.base.utils.h.d("UnitCacheCtroller", "make sure your had put reward jar into your project");
                    return;
                }
                break;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            CampaignEx campaignEx = list.get(i3);
            if (campaignEx != null && ((b(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && this.f != null)) {
                synchronized (this.f) {
                    try {
                        Iterator<Map<String, a>> it2 = this.f.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Map<String, a> next = it2.next();
                                if (next != null && next.containsKey(campaignEx.getId())) {
                                    a aVar = next.get(campaignEx.getId());
                                    aVar.a(campaignEx);
                                    aVar.a(false);
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                        if (!z) {
                            a aVar2 = new a(this.g, campaignEx, this.h, this.j);
                            aVar2.b(this.m);
                            HashMap map2 = new HashMap();
                            map2.put(campaignEx.getId(), aVar2);
                            this.f.add(map2);
                        }
                    } catch (Throwable th2) {
                    }
                }
            }
        }
        if (this.b != null && this.b.size() > 0) {
            this.b.clear();
        }
    }

    private boolean a(CampaignEx campaignEx) {
        try {
            if (com.mintegral.msdk.base.b.f.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).b(campaignEx.getId(), this.j) == null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("UnitCacheCtroller", th.getMessage(), th);
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    public final a a() {
        boolean z;
        if (this.f != null) {
            try {
                synchronized (this.f) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i = 0;
                    while (i < this.f.size()) {
                        Map<String, a> map = this.f.get(i);
                        Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            a value = it.next().getValue();
                            if (value == null || value.k() == null) {
                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready task 或者 campaign为空 continue");
                            } else {
                                CampaignEx campaignExK = value.k();
                                if (a(campaignExK)) {
                                    com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready checkCampainExpired continue");
                                } else {
                                    String str = campaignExK.getendcard_url();
                                    String videoUrlEncode = campaignExK.getVideoUrlEncode();
                                    String strD = "";
                                    if (campaignExK != null && campaignExK.getRewardTemplateMode() != null) {
                                        strD = campaignExK.getRewardTemplateMode().d();
                                    }
                                    CampaignEx.b rewardTemplateMode = campaignExK.getRewardTemplateMode();
                                    if (this.m == 3) {
                                        com.mintegral.msdk.base.utils.h.a("UnitCacheCtroller", "check template" + strD);
                                        if (!TextUtils.isEmpty(strD)) {
                                            com.mintegral.msdk.base.utils.h.a("UnitCacheCtroller", "check template 下载情况：" + g.a().a(strD));
                                            if (com.mintegral.msdk.videocommon.a.a(campaignExK) == null) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                        } else {
                                            z = true;
                                        }
                                        if (!z) {
                                            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready template false continue");
                                        } else if (c(str)) {
                                            if (value.a()) {
                                                value.l();
                                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready endcard下载完 但是offer展示过 continue");
                                            } else if (t.a(videoUrlEncode)) {
                                                if (a(rewardTemplateMode)) {
                                                    com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "endcard为基准 endcard和图片下载完成 videourl为空不用下载 return task");
                                                    return value;
                                                }
                                            } else if (a(value, f()) && a(rewardTemplateMode)) {
                                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "endcard为基准 endcard 图片 和 videourl 下载完成 return task");
                                                return value;
                                            }
                                        }
                                    }
                                    boolean zJ = value.j();
                                    int iH = value.h();
                                    com.mintegral.msdk.base.utils.h.a("UnitCacheCtroller", "isready unit state:" + iH);
                                    if (iH == 5) {
                                        if (value.a()) {
                                            value.l();
                                            this.f.remove(map);
                                            i--;
                                            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready state == DownLoadConstant.DOWNLOAD_DONE 但是offer展示过 continue");
                                        } else if (!zJ) {
                                            value.i();
                                            if (this.m == 2) {
                                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready ==========done but isEffectivePath:" + zJ + " is feed" + this.m);
                                                return value;
                                            }
                                            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready !isEffectivePath continue");
                                        } else {
                                            if (b(str) && a(rewardTemplateMode)) {
                                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready videourl为基准 state＝done endcard 图片 和 videourl 下载完成 return task");
                                                return value;
                                            }
                                            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready done but continue");
                                            return null;
                                        }
                                    } else {
                                        long jB = value.b();
                                        if (value.h() == 1) {
                                            Runnable runnableE = value.e();
                                            if (jCurrentTimeMillis - jB > this.i * 1000 || runnableE == null) {
                                                value.a("download timeout");
                                                value.o();
                                                this.f.remove(map);
                                                i--;
                                                if (this.m == 1 || this.m == 3) {
                                                    com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready download !timeout continue");
                                                }
                                            }
                                        }
                                        if (this.m == 2) {
                                            if (value.a()) {
                                                value.l();
                                                this.f.remove(map);
                                                i--;
                                            } else {
                                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "==========isready ad_type is :" + this.m);
                                                return value;
                                            }
                                        } else if (iH == 4 || iH == 2) {
                                            this.f.remove(map);
                                            value.o();
                                            i--;
                                            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready stop continue");
                                        } else {
                                            if (iH == 1) {
                                                if (value.a()) {
                                                    com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready run 已经被展示过 continue");
                                                } else if (!MIntegralConstans.IS_DOWANLOAD_FINSH_PLAY && a(value, f()) && b(str) && a(rewardTemplateMode)) {
                                                    com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready  IS_DOWANLOAD_FINSH_PLAY is :" + MIntegralConstans.IS_DOWANLOAD_FINSH_PLAY);
                                                    return value;
                                                }
                                            }
                                            if (this.m == 3 && a(value, f()) && b(str) && a(rewardTemplateMode)) {
                                                com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "isready ad_type == CommonConst.REWARD_VIDEO_AD_TYPE ready_rate 三个条件is true");
                                                return value;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i++;
                    }
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c("UnitCacheCtroller", th.getMessage(), th);
            }
        }
        return null;
    }

    public static boolean a(a aVar, int i) {
        long jM = aVar.m();
        long jD = aVar.d();
        com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "=========downloaded_file_size:" + jM + "--file_size:" + jD + "---ready_rate:" + i + "--getVideoUrlEncode:" + aVar.k().getVideoUrlEncode());
        if (i == 0) {
            if (aVar.k() != null && !TextUtils.isEmpty(aVar.k().getVideoUrlEncode())) {
                return true;
            }
        } else if (jD > 0 && jM * 100 >= jD * ((long) i)) {
            if (i != 100 || aVar.h() == 5) {
                return true;
            }
            aVar.o();
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x000e, code lost:
    
        com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "checkEndcardDownload endcardUrl return false");
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean b(java.lang.String r3) {
        /*
            r0 = 1
            boolean r1 = com.mintegral.msdk.base.utils.t.a(r3)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto Lf
            java.lang.String r1 = "UnitCacheCtroller"
            java.lang.String r2 = "checkEndcardDownload endcardUrl is null return true"
            com.mintegral.msdk.base.utils.h.b(r1, r2)     // Catch: java.lang.Throwable -> L1d
        Le:
            return r0
        Lf:
            boolean r1 = c(r3)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L27
            java.lang.String r1 = "UnitCacheCtroller"
            java.lang.String r2 = "checkEndcardDownload endcardUrl done return true"
            com.mintegral.msdk.base.utils.h.b(r1, r2)     // Catch: java.lang.Throwable -> L1d
            goto Le
        L1d:
            r0 = move-exception
            java.lang.String r1 = "UnitCacheCtroller"
            java.lang.String r2 = r0.getMessage()
            com.mintegral.msdk.base.utils.h.c(r1, r2, r0)
        L27:
            java.lang.String r0 = "UnitCacheCtroller"
            java.lang.String r1 = "checkEndcardDownload endcardUrl return false"
            com.mintegral.msdk.base.utils.h.b(r0, r1)
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mintegral.msdk.videocommon.download.k.b(java.lang.String):boolean");
    }

    private static boolean c(String str) {
        if (t.b(g.a().a(str))) {
            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "endcard zip 下载完成 return true endcardUrl:" + str);
            return true;
        }
        if (t.b(h.a.a.a(str))) {
            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "endcard url 源码 下载完成 return true endcardUrl:" + str);
            return true;
        }
        com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "checkEndcardZipOrSourceDownLoad endcardUrl return false endcardUrl:" + str);
        return false;
    }

    private static boolean a(CampaignEx.b bVar) {
        try {
            i.a();
            boolean zA = i.a(bVar);
            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "checkImageListDownload checkImageState:" + zA);
            return zA;
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("UnitCacheCtroller", th.getMessage(), th);
            com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "checkImageListDownload checkImageState:false");
            return false;
        }
    }

    public final a b() {
        try {
            return a();
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public final a a(String str) {
        if (this.f != null) {
            synchronized (this.f) {
                try {
                    for (Map<String, a> map : this.f) {
                        if (map != null && map.containsKey(str)) {
                            return map.get(str);
                        }
                    }
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.d("UnitCacheCtroller", "failed to get campaignTast by cid");
                }
            }
        }
        return null;
    }

    private static boolean a(CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList) {
        try {
            for (Map<String, a> map : copyOnWriteArrayList) {
                if (map != null) {
                    Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().h() == 1) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public final void d() {
        if (this.f != null) {
            try {
                synchronized (this.f) {
                    for (Map<String, a> map : this.f) {
                        if (map != null) {
                            Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                a value = it.next().getValue();
                                if (value != null && value.h() == 1 && value.g()) {
                                    com.mintegral.msdk.base.utils.h.b("UnitCacheCtroller", "暂停所有下载");
                                    value.a("playing and stop download");
                                    value.o();
                                    this.f.remove(map);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
    }

    public final CopyOnWriteArrayList<Map<String, a>> e() {
        return this.f;
    }

    private static boolean b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getPlayable_ads_without_video() == 2) {
                    return true;
                }
            } catch (Throwable th) {
                if (MIntegralConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    private int f() {
        try {
            if (this.k == null) {
                this.k = com.mintegral.msdk.videocommon.e.b.d();
            }
            return this.k.q();
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    public final void c() {
        int i;
        if (this.f != null) {
            try {
                synchronized (this.f) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i2 = 0;
                    while (i2 < this.f.size()) {
                        Map<String, a> map = this.f.get(i2);
                        Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            a value = it.next().getValue();
                            if (value != null) {
                                if (jCurrentTimeMillis - value.b() > this.i * 1000 && value.h() == 1) {
                                    value.a("download timeout");
                                    value.o();
                                    this.f.remove(map);
                                    i2--;
                                }
                                if (value.h() == 1 || value.h() == 5 || value.h() == 0) {
                                    i = i2;
                                } else {
                                    value.o();
                                    this.f.remove(map);
                                    i = i2 - 1;
                                }
                                i2 = i;
                            }
                        }
                        i2++;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (this.f != null) {
            try {
                synchronized (this.f) {
                    if (!a(this.f)) {
                        this.c = true;
                    }
                    for (Map<String, a> map2 : this.f) {
                        if (map2 != null) {
                            Iterator<Map.Entry<String, a>> it2 = map2.entrySet().iterator();
                            while (it2.hasNext()) {
                                a value2 = it2.next().getValue();
                                if (value2 != null && !value2.a()) {
                                    if (this.m == 2) {
                                        this.c = true;
                                    }
                                    int iH = value2.h();
                                    CampaignEx campaignExK = value2.k();
                                    if (campaignExK != null && iH == 0) {
                                        c cVar = c.getInstance();
                                        campaignExK.getId();
                                        iH = cVar.a(campaignExK.getVideoUrlEncode(), value2.n());
                                    }
                                    value2.a(this.d);
                                    if (iH != 1 && iH != 5 && iH != 4) {
                                        if (com.mintegral.msdk.base.utils.c.n(this.g) == 9 || this.l != 2) {
                                            if (this.l != 3) {
                                                if (iH == 2 || this.c) {
                                                    this.c = false;
                                                    value2.b(this.e);
                                                    int iF = f();
                                                    if (this.m == 1) {
                                                        if (this.a == null) {
                                                            this.a = com.mintegral.msdk.b.d.b(this.j);
                                                        }
                                                        iF = this.a.b();
                                                    }
                                                    value2.a(iF);
                                                    value2.f();
                                                    if (this.m == 3) {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
