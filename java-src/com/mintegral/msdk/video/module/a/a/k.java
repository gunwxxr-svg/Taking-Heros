package com.mintegral.msdk.video.module.a.a;

import android.text.TextUtils;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.t;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: StatisticsOnNotifyListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends f {
    protected boolean a;
    protected CampaignEx b;
    protected com.mintegral.msdk.videocommon.download.a c;
    protected com.mintegral.msdk.videocommon.b.c d;
    protected String e;
    protected com.mintegral.msdk.video.module.a.a f;
    private boolean g = false;
    private boolean h = false;

    public k(CampaignEx campaignEx, com.mintegral.msdk.videocommon.download.a aVar, com.mintegral.msdk.videocommon.b.c cVar, String str, com.mintegral.msdk.video.module.a.a aVar2) {
        this.f = new f();
        if (campaignEx != null && t.b(str) && aVar != null && aVar2 != null) {
            this.b = campaignEx;
            this.e = str;
            this.c = aVar;
            this.d = cVar;
            this.f = aVar2;
            this.a = true;
        }
    }

    @Override // com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public void a(int i, Object obj) {
        super.a(i, obj);
        this.f.a(i, obj);
    }

    public final void a(int i) {
        if (this.b != null) {
            switch (i) {
                case 1:
                case 2:
                    com.mintegral.msdk.video.module.b.a.a(com.mintegral.msdk.base.controller.a.d().i(), this.b, i);
                    break;
            }
        }
    }

    public final void b(int i) {
        if (this.b != null) {
            String noticeUrl = this.b.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (i == 1 || i == 2) {
                if (noticeUrl.contains("endscreen_type")) {
                    if (i == 2) {
                        if (noticeUrl.contains("endscreen_type=1")) {
                            noticeUrl = noticeUrl.replace("endscreen_type=1", "endscreen_type=2");
                        }
                    } else if (noticeUrl.contains("endscreen_type=2")) {
                        noticeUrl = noticeUrl.replace("endscreen_type=2", "endscreen_type=1");
                    }
                } else {
                    StringBuilder sb = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb.append("&endscreen_type=").append(i);
                    } else {
                        sb.append("?endscreen_type=").append(i);
                    }
                    noticeUrl = sb.toString();
                }
                this.b.setNoticeUrl(noticeUrl);
            }
        }
    }

    public final void a() {
        try {
            if (this.a && this.b != null && t.b(this.e) && com.mintegral.msdk.base.controller.a.d().i() != null) {
                com.mintegral.msdk.base.b.k kVarA = com.mintegral.msdk.base.b.k.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
                com.mintegral.msdk.base.entity.c cVar = new com.mintegral.msdk.base.entity.c();
                cVar.a(System.currentTimeMillis());
                cVar.b(this.e);
                cVar.a(this.b.getId());
                kVarA.a(cVar);
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("NotifyListener", th.getMessage(), th);
        }
    }

    public final void b() {
        try {
            if (this.a && this.b != null && t.b(this.e)) {
                com.mintegral.msdk.videocommon.a.a.a().a(this.b, this.e);
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("NotifyListener", th.getMessage(), th);
        }
    }

    protected final void c() {
        if (this.c != null) {
            this.c.b(true);
        }
    }

    protected final void d() {
        try {
            if (this.a && !TextUtils.isEmpty(this.b.getOnlyImpressionURL()) && com.mintegral.msdk.base.common.a.c.a != null && !com.mintegral.msdk.base.common.a.c.a.containsKey(this.b.getOnlyImpressionURL()) && !this.h) {
                com.mintegral.msdk.base.common.a.c.a.put(this.b.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                com.mintegral.msdk.click.a.a(com.mintegral.msdk.base.controller.a.d().i(), this.b, this.e, this.b.getOnlyImpressionURL(), false, true);
                b();
                this.h = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected final void e() {
        try {
            if (this.a && !this.g && !TextUtils.isEmpty(this.b.getImpressionURL())) {
                this.g = true;
                com.mintegral.msdk.click.a.a(com.mintegral.msdk.base.controller.a.d().i(), this.b, this.e, this.b.getImpressionURL(), false, true);
                com.mintegral.msdk.video.module.b.a.a(com.mintegral.msdk.base.controller.a.d().i(), this.b);
                MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.video.module.a.a.k.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            com.mintegral.msdk.base.b.l.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).b(k.this.b.getId());
                        } catch (Throwable th) {
                            com.mintegral.msdk.base.utils.h.c("NotifyListener", th.getMessage(), th);
                        }
                    }
                }));
                try {
                    if (this.a && com.mintegral.msdk.base.common.a.c.b != null && !TextUtils.isEmpty(this.b.getId())) {
                        if (com.mintegral.msdk.base.common.a.c.b.containsKey(this.e) && !TextUtils.isEmpty(this.b.getId())) {
                            List<String> list = com.mintegral.msdk.base.common.a.c.b.get(this.e);
                            if (list.size() == 20) {
                                list.remove(0);
                            }
                            list.add(this.b.getId());
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.b.getId());
                        com.mintegral.msdk.base.common.a.c.b.put(this.e, arrayList);
                    }
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.c("NotifyListener", th.getMessage(), th);
                }
            }
        } catch (Throwable th2) {
            com.mintegral.msdk.base.utils.h.c("NotifyListener", th2.getMessage(), th2);
        }
    }

    protected final void f() {
        try {
            if (this.a && this.c != null) {
                if (this.c.k() != null && !TextUtils.isEmpty(this.c.k().getVideoUrlEncode())) {
                    com.mintegral.msdk.base.b.t.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).b(this.c.k().getVideoUrlEncode());
                }
                if (!TextUtils.isEmpty(this.c.c())) {
                    File file = new File(this.c.c());
                    if (MintegralFilesBridge.fileExists(file) && file.isFile() && MintegralFilesBridge.fileDelete(file)) {
                        com.mintegral.msdk.base.utils.h.a("NotifyListener", "DEL File :" + file.getAbsolutePath());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected final void a(String str) {
        try {
            if (this.a) {
                u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
                com.mintegral.msdk.base.entity.n nVar = null;
                if (!TextUtils.isEmpty(this.b.getNoticeUrl())) {
                    int iN = com.mintegral.msdk.base.utils.c.n(com.mintegral.msdk.base.controller.a.d().i());
                    nVar = new com.mintegral.msdk.base.entity.n("2000021", iN, this.b.getNoticeUrl(), str, com.mintegral.msdk.base.utils.c.a(com.mintegral.msdk.base.controller.a.d().i(), iN));
                } else if (!TextUtils.isEmpty(this.b.getClickURL())) {
                    int iN2 = com.mintegral.msdk.base.utils.c.n(com.mintegral.msdk.base.controller.a.d().i());
                    nVar = new com.mintegral.msdk.base.entity.n("2000021", iN2, this.b.getClickURL(), str, com.mintegral.msdk.base.utils.c.a(com.mintegral.msdk.base.controller.a.d().i(), iN2));
                }
                if (nVar != null) {
                    nVar.h(this.b.getId());
                    nVar.b(this.b.getVideoUrlEncode());
                    nVar.j(str);
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.g(this.e);
                    uVarA.a(nVar);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
