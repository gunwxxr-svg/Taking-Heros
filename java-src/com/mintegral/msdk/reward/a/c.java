package com.mintegral.msdk.reward.a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.k;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.o;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.reward.player.MTGRewardVideoActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.springframework.util.ResourceUtils;

/* JADX INFO: compiled from: RewardMVVideoAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.mintegral.msdk.reward.a.a {
    private Context b;
    private String c;
    private int d;
    private int e;
    private int f;
    private boolean g;
    private String h;
    private String i;
    private com.mintegral.msdk.reward.a.d j;
    private com.mintegral.msdk.reward.a.b k;
    private com.mintegral.msdk.videocommon.e.c l;
    private i m;
    private boolean q;
    private boolean n = false;
    private boolean o = false;
    public List<CampaignEx> a = new ArrayList();
    private int p = 2;
    private Handler r = new Handler(Looper.getMainLooper()) { // from class: com.mintegral.msdk.reward.a.c.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler id获取成功 开始load mTtcIds:" + c.this.h + "  mExcludes:" + c.this.i);
                        c.this.d();
                        break;
                    case 2:
                        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler id获取超时  开始load mTtcIds:" + c.this.h + "  mExcludes:" + c.this.i);
                        c.this.d();
                        break;
                    case 3:
                        if (c.this.k != null) {
                            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler 数据load成功");
                            c.this.k.b();
                        }
                        sendEmptyMessageDelayed(5, 60000L);
                        break;
                    case 4:
                        if (c.this.k != null) {
                            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler 数据load失败");
                            c.this.k.a("数据load失败");
                        }
                        break;
                    case 5:
                        if (c.this.k != null) {
                            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "资源请求超时");
                            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "adapter 177");
                            if (c.this.c()) {
                                c.this.k.a();
                            } else {
                                c.this.k.a("资源请求超时");
                            }
                        }
                        break;
                    case 6:
                        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler res数据load成功0");
                        if (c.this.k != null) {
                            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler res数据load成功1");
                            c.this.k.a();
                        }
                        break;
                    case 8:
                        if (c.this.k != null) {
                            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "adapter 202");
                            if (c.this.c()) {
                                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler endcard源码下载成功 isready为true");
                                c.this.k.a();
                            }
                        }
                        break;
                    case 9:
                    case 16:
                        try {
                            int i2 = message.what;
                            Object[] objArr = (Object[]) message.obj;
                            CampaignEx campaignEx = (CampaignEx) objArr[0];
                            String str = (String) objArr[1];
                            String str2 = (String) objArr[2];
                            com.mintegral.msdk.videocommon.e.c cVar = (com.mintegral.msdk.videocommon.e.c) objArr[3];
                            if (campaignEx != null && !TextUtils.isEmpty(str)) {
                                c.a(c.this, campaignEx, str, i2, str2, cVar);
                                break;
                            }
                        } catch (Exception e2) {
                            return;
                        }
                        break;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    };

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

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static /* synthetic */ boolean m(c cVar) {
        cVar.n = true;
        return true;
    }

    static /* synthetic */ boolean n(c cVar) {
        cVar.o = true;
        return true;
    }

    public final void a(boolean z) {
        this.q = z;
    }

    public final void a(int i2) {
        this.p = i2;
    }

    public final String a() {
        return this.c;
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static class f implements Runnable {
        private CampaignEx a;
        private String b;
        private String c;
        private com.mintegral.msdk.videocommon.e.c d;
        private int e;
        private int f;
        private c g;

        public f(CampaignEx campaignEx, String str, String str2, com.mintegral.msdk.videocommon.e.c cVar, int i, int i2, c cVar2) {
            this.a = campaignEx;
            this.b = str;
            this.c = str2;
            this.d = cVar;
            this.e = i;
            this.f = i2;
            this.g = cVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "retry load template url = " + this.b);
                com.mintegral.msdk.videocommon.a.C0131a c0131a = new com.mintegral.msdk.videocommon.a.C0131a();
                WindVaneWebView windVaneWebView = new WindVaneWebView(com.mintegral.msdk.base.controller.a.d().i());
                c0131a.a(windVaneWebView);
                com.mintegral.msdk.video.js.b.h hVar = new com.mintegral.msdk.video.js.b.h(null, this.a);
                hVar.a(this.e);
                hVar.a(this.c);
                hVar.a(this.d);
                windVaneWebView.setWebViewListener(new j(c0131a, this.a, this.g, null, null));
                windVaneWebView.setObject(hVar);
                switch (this.f) {
                    case 9:
                        MintegralNetworkBridge.webviewLoadDataWithBaseURL(windVaneWebView, this.a.getRewardTemplateMode().d(), this.b, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                        break;
                    case 16:
                        MintegralNetworkBridge.webviewLoadUrl(windVaneWebView, this.b);
                        break;
                }
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static class j extends com.mintegral.msdk.mtgjscommon.b.a {
        private c a;
        private com.mintegral.msdk.videocommon.a.C0131a b;
        private CampaignEx c;
        private boolean d;
        private boolean e;
        private f f;
        private Handler g;

        public j(com.mintegral.msdk.videocommon.a.C0131a c0131a, CampaignEx campaignEx, c cVar, f fVar, Handler handler) {
            this.b = c0131a;
            if (cVar != null) {
                this.a = cVar;
            }
            this.c = campaignEx;
            this.f = fVar;
            this.g = handler;
        }

        @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
        public final void d() {
            if (!this.e) {
                if (this.f != null && this.g != null) {
                    this.g.removeCallbacks(this.f);
                }
                if (this.b != null) {
                    this.b.c();
                }
                com.mintegral.msdk.videocommon.a.a(this.c.getRequestIdNotice(), this.b);
                try {
                    com.mintegral.msdk.base.utils.h.d("WindVaneWebView", "TempalteWindVaneWebviewClient tempalte load SUCCESS");
                    if (this.a != null) {
                        synchronized (this.a) {
                            com.mintegral.msdk.base.utils.h.d("WindVaneWebView", "adapter 341");
                            if (this.a != null && this.a.c()) {
                                com.mintegral.msdk.base.utils.h.d("WindVaneWebView", "TempalteWindVaneWebviewClient tempalte load  callback success");
                                if (this.a.r != null) {
                                    this.a.r.sendEmptyMessage(6);
                                    this.a.r.removeMessages(5);
                                    this.a = null;
                                }
                            }
                        }
                    } else {
                        com.mintegral.msdk.base.utils.h.d("WindVaneWebView", "TempalteWindVaneWebviewClient tempalte load SUCCESS  mRewardMVVideoAdapter is null");
                    }
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.c("WindVaneWebView", th.getMessage(), th);
                }
                this.e = true;
            }
        }

        @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
        public final void a(WebView webView, String str) {
            super.a(webView, str);
            if (!this.d) {
                com.mintegral.msdk.mtgjscommon.windvane.g.a();
                com.mintegral.msdk.mtgjscommon.windvane.g.a(webView, "onJSBridgeConnected", "");
                this.d = true;
            }
        }

        /* JADX WARN: Bottom block not found for handler: Throwable -> 0x0025 */
        /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
        
            return;
         */
        @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(android.webkit.WebView r4, int r5, java.lang.String r6, java.lang.String r7) {
            /*
                r3 = this;
                super.a(r4, r5, r6, r7)
                java.lang.String r0 = "WindVaneWebView"
                java.lang.String r1 = "TempalteWindVaneWebviewClient tempalte load failed"
                com.mintegral.msdk.base.utils.h.d(r0, r1)     // Catch: java.lang.Throwable -> L25
                com.mintegral.msdk.reward.a.c r0 = r3.a     // Catch: java.lang.Throwable -> L25
                if (r0 == 0) goto L21
                com.mintegral.msdk.reward.a.c r1 = r3.a     // Catch: java.lang.Throwable -> L25
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L25
                java.lang.String r0 = "WindVaneWebView"
                java.lang.String r2 = "TempalteWindVaneWebviewClient tempalte load callback failed"
                com.mintegral.msdk.base.utils.h.d(r0, r2)     // Catch: java.lang.Throwable -> L22
                com.mintegral.msdk.reward.a.c r0 = r3.a     // Catch: java.lang.Throwable -> L22
                com.mintegral.msdk.reward.a.c.a(r0, r6, r7)     // Catch: java.lang.Throwable -> L22
                r0 = 0
                r3.a = r0     // Catch: java.lang.Throwable -> L22
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            L21:
                return
            L22:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
                throw r0     // Catch: java.lang.Throwable -> L25
            L25:
                r0 = move-exception
                java.lang.String r1 = "WindVaneWebView"
                java.lang.String r2 = r0.getMessage()
                com.mintegral.msdk.base.utils.h.c(r1, r2, r0)
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mintegral.msdk.reward.a.c.j.a(android.webkit.WebView, int, java.lang.String, java.lang.String):void");
        }
    }

    public c(Context context, String str) {
        try {
            this.b = context.getApplicationContext();
            this.c = str;
            b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b() {
        try {
            String strK = com.mintegral.msdk.base.controller.a.d().k();
            com.mintegral.msdk.videocommon.e.b.a();
            this.l = com.mintegral.msdk.videocommon.e.b.a(strK, this.c);
            if (this.l == null) {
                this.l = com.mintegral.msdk.videocommon.e.b.d();
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    public final boolean c() {
        boolean zB;
        try {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "进来 isReady");
            com.mintegral.msdk.videocommon.download.c cVar = com.mintegral.msdk.videocommon.download.c.getInstance();
            if (!t.b(this.c) || cVar == null) {
                zB = false;
            } else {
                h();
                List<CampaignEx> listA = com.mintegral.msdk.videocommon.a.a.a().a(this.c, 1);
                if (listA == null || listA.size() <= 0) {
                    zB = false;
                } else {
                    cVar.createUnitCache(this.b, this.c, listA, 3, new a(this));
                    zB = cVar.b(this.c);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "isReady 出错");
        }
        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "结果 isReady：" + zB);
        return zB;
    }

    public final void a(com.mintegral.msdk.reward.a.d dVar, String str, String str2, int i2) {
        try {
            this.j = dVar;
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "show 进来");
            if (this.b == null || t.a(this.c)) {
                if (this.j != null) {
                    this.j.a("context or unitid is null");
                }
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "show context munitid null");
                return;
            }
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "show isReady true 打开播放器页面");
            Intent intent = new Intent(this.b, (Class<?>) MTGRewardVideoActivity.class);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "unitId", this.c);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "reward", str);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "mute", i2);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, MTGRewardVideoActivity.INTENT_ISIV, this.q);
            if (!TextUtils.isEmpty(str2)) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "userId", str2);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.b, intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            if (this.j != null) {
                this.j.a("show failed");
            }
        }
    }

    public final void a(int i2, int i3, boolean z) {
        this.e = i2;
        this.f = i3;
        this.g = z;
        if (this.b == null || t.a(this.c) || this.l == null) {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "load 第一步参数为空 返回失败");
            f();
            return;
        }
        try {
            if (com.mintegral.msdk.base.common.a.c.a != null && com.mintegral.msdk.base.common.a.c.a.size() > 0) {
                com.mintegral.msdk.base.common.a.c.a.clear();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            k.a(com.mintegral.msdk.base.b.i.a(this.b)).b(this.c);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "load 开始清除过期数据");
        h();
        List<CampaignEx> listI = i();
        if (listI != null && listI.size() > 0) {
            com.mintegral.msdk.base.utils.h.a("RewardMVVideoAdapter", "==本地campaign条数 大于0");
            e(listI);
            d(listI);
            if (listI.size() >= this.l.w()) {
                a(listI);
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "load 本地已有缓存 返回load成功 vcn：" + this.l.w());
                e();
                return;
            }
            a(listI, this.c, this.l);
        }
        MintegralThreadBridge.threadStart(new Thread(new h()));
        if (this.r != null) {
            this.m = new i();
            this.r.postDelayed(this.m, 90000L);
        } else {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "handler 为空 直接load");
            d();
        }
    }

    public final void d() {
        int i2;
        int i3;
        try {
            if (this.b == null || t.a(this.c) || this.l == null) {
                f();
                return;
            }
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "load 开始准备请求参数");
            String strK = com.mintegral.msdk.base.controller.a.d().k();
            String md5 = CommonMD5.getMD5(com.mintegral.msdk.base.controller.a.d().k() + com.mintegral.msdk.base.controller.a.d().l());
            if (this.g) {
                i2 = 2;
            } else {
                i2 = 3;
            }
            int iU = 0;
            if (this.l == null) {
                i3 = 0;
            } else {
                int iS = this.l.s();
                iU = this.l.u();
                i3 = iS;
            }
            String str = this.i;
            String str2 = this.h;
            String strM = m();
            String strN = n();
            this.d = j();
            String strL = l();
            int i4 = this.e;
            int i5 = this.q ? 287 : 94;
            l lVar = new l();
            o.a(lVar, "app_id", strK);
            o.a(lVar, MIntegralConstans.PROPERTIES_UNIT_ID, this.c);
            o.a(lVar, "sign", md5);
            o.a(lVar, "req_type", String.valueOf(i2));
            o.a(lVar, "ad_num", String.valueOf(i3));
            StringBuilder sb = new StringBuilder();
            if (this.q) {
                iU = 1;
            }
            o.a(lVar, "tnum", sb.append(iU).toString());
            o.a(lVar, "only_impression", "1");
            o.a(lVar, "ping_mode", "1");
            o.a(lVar, "ttc_ids", str2);
            o.a(lVar, "display_cids", strM);
            o.a(lVar, "exclude_ids", str);
            o.a(lVar, "install_ids", strN);
            o.a(lVar, CampaignEx.JSON_KEY_AD_SOURCE_ID, String.valueOf(i4));
            o.a(lVar, "session_id", strL);
            o.a(lVar, "ad_type", String.valueOf(i5));
            o.a(lVar, "offset", new StringBuilder().append(this.d).toString());
            new com.mintegral.msdk.reward.e.b(this.b).a(com.mintegral.msdk.base.common.a.h, lVar, new com.mintegral.msdk.reward.e.a() { // from class: com.mintegral.msdk.reward.a.c.2
                @Override // com.mintegral.msdk.reward.e.a
                public final void a(CampaignUnit campaignUnit) {
                    try {
                        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onLoadCompaginSuccess 数据刚请求回来");
                        c.a(c.this, campaignUnit);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onLoadCompaginSuccess 数据刚请求失败");
                        c.this.f();
                        c.this.k();
                    }
                }

                @Override // com.mintegral.msdk.reward.e.a
                public final void a(int i6, String str3) {
                    com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", str3);
                    com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onLoadCompaginFailed load失败 errorCode:" + i6 + " msg:" + str3);
                    c.this.f();
                    c.this.k();
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
            f();
            k();
        }
    }

    private void e() {
        if (this.r != null) {
            this.r.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.r != null) {
            this.r.sendEmptyMessage(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g() {
        String strA;
        int i2 = 0;
        try {
            com.mintegral.msdk.b.b.a();
            com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            JSONArray jSONArray = new JSONArray();
            if (aVarB != null && aVarB.aE() == 1) {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "excludes cfc:" + aVarB.aE());
                long[] jArrC = com.mintegral.msdk.base.b.l.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).c();
                if (jArrC != null) {
                    for (long j2 : jArrC) {
                        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "excludes campaignIds:" + jArrC);
                        jSONArray.put(j2);
                    }
                }
            }
            List<String> listO = o();
            try {
                if (listO != null && listO.size() > 0) {
                    while (true) {
                        int i3 = i2;
                        if (i3 >= listO.size()) {
                            break;
                        }
                        String str = listO.get(i3);
                        if (t.b(str)) {
                            try {
                                jSONArray.put(Long.parseLong(str));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        i2 = i3 + 1;
                        e = e;
                        strA = "";
                        e.printStackTrace();
                        return strA;
                    }
                }
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "get excludes:" + strA);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
            if (jSONArray.length() <= 0) {
                strA = "";
            } else {
                strA = com.mintegral.msdk.base.utils.l.a(jSONArray);
            }
        } catch (Exception e4) {
            e = e4;
            strA = "";
        }
        return strA;
    }

    private void h() {
        if (com.mintegral.msdk.videocommon.a.a.a() != null) {
            com.mintegral.msdk.videocommon.e.b.a();
            com.mintegral.msdk.videocommon.a.a.a().a(com.mintegral.msdk.videocommon.e.b.b().e(), this.c);
        }
    }

    private List<CampaignEx> i() {
        try {
            if (com.mintegral.msdk.videocommon.a.a.a() == null) {
                return null;
            }
            return com.mintegral.msdk.videocommon.a.a.a().a(this.c, this.e);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.mintegral.msdk.reward.a.a
    public final void a(com.mintegral.msdk.reward.a.b bVar) {
        if (bVar != null) {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "======set listener is not null");
        } else {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "======set listener is  null");
        }
        this.k = bVar;
    }

    private static void a(CampaignEx campaignEx) {
        try {
            com.mintegral.msdk.videocommon.a.a aVarA = com.mintegral.msdk.videocommon.a.a.a();
            if (aVarA != null) {
                aVarA.a(campaignEx);
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    private void a(List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            for (CampaignEx campaignEx : list) {
                if (!TextUtils.isEmpty(campaignEx.getEndScreenUrl())) {
                    com.mintegral.msdk.videocommon.download.g.a().b(campaignEx.getEndScreenUrl());
                }
                if (campaignEx.getRewardTemplateMode() != null) {
                    CampaignEx.b rewardTemplateMode = campaignEx.getRewardTemplateMode();
                    if (!TextUtils.isEmpty(rewardTemplateMode.c())) {
                        if (rewardTemplateMode.c().contains(".zip")) {
                            com.mintegral.msdk.videocommon.download.g.a().a(rewardTemplateMode.c(), new g(campaignEx, this, this.c, FetchService.ACTION_REMOVE, this.l, false));
                        } else {
                            com.mintegral.msdk.videocommon.download.g.a().b(rewardTemplateMode.c());
                        }
                    }
                    if (!TextUtils.isEmpty(rewardTemplateMode.d())) {
                        if (rewardTemplateMode.d().contains(".zip")) {
                            com.mintegral.msdk.videocommon.download.g.a().a(rewardTemplateMode.d(), new g(campaignEx, this, this.c, 859, this.l, false));
                        } else {
                            com.mintegral.msdk.videocommon.download.g.a().a(rewardTemplateMode.d(), new C0125c(this, campaignEx, this.c, this.l));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.reward.a.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static class C0125c implements com.mintegral.msdk.videocommon.download.g.a {
        private CampaignEx a;
        private String b;
        private com.mintegral.msdk.videocommon.e.c c;
        private c d;

        public C0125c(c cVar, CampaignEx campaignEx, String str, com.mintegral.msdk.videocommon.e.c cVar2) {
            this.a = campaignEx;
            this.b = str;
            this.c = cVar2;
            this.d = cVar;
        }

        @Override // com.mintegral.msdk.videocommon.download.g.a
        public final void a(String str) {
            if (this.d != null) {
                this.d.a(this.a, str, this.b, this.c);
            }
        }

        @Override // com.mintegral.msdk.videocommon.download.g.a
        public final void a(String str, String str2) {
            if (this.d != null) {
                c.a(this.d, "TemplateUrl source download failed", str);
            }
        }
    }

    private void b(List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            for (CampaignEx campaignEx : list) {
                String str = campaignEx.getendcard_url();
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains(".zip") && str.contains("md5filename")) {
                        com.mintegral.msdk.videocommon.download.g.a().a(str, new g(campaignEx, this, this.c, 497, this.l, TextUtils.isEmpty(com.mintegral.msdk.videocommon.download.j.a().a(str))));
                    } else {
                        com.mintegral.msdk.videocommon.download.g.a().a(str, new e(this, campaignEx, this.c, TextUtils.isEmpty(com.mintegral.msdk.videocommon.download.h.a().a(str))));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static final class e implements com.mintegral.msdk.videocommon.download.g.a {
        private c a;
        private CampaignEx b;
        private long c = System.currentTimeMillis();
        private String d;
        private boolean e;

        public e(c cVar, CampaignEx campaignEx, String str, boolean z) {
            this.e = true;
            this.d = str;
            this.a = cVar;
            this.b = campaignEx;
            this.e = z;
        }

        @Override // com.mintegral.msdk.videocommon.download.g.a
        public final void a(String str) {
            try {
                if (this.a.r != null) {
                    com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "H5SourceDownloadListener 源码下载成功 cid:" + this.b.getId() + "  url:" + str);
                    this.a.r.removeMessages(5);
                    this.a.r.sendEmptyMessage(8);
                }
                if (this.e) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                    u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
                    n nVar = new n("2000043", 20, String.valueOf(jCurrentTimeMillis), str, this.b.getId(), this.d, "", "2");
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.c("1");
                    uVarA.a(nVar);
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
            }
        }

        @Override // com.mintegral.msdk.videocommon.download.g.a
        public final void a(String str, String str2) {
            try {
                com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "H5SourceDownloadListener 源码下载失败 cid:" + this.b.getId() + "  url:" + str);
                if (this.b != null) {
                    com.mintegral.msdk.videocommon.a.a.a().a(this.b);
                }
                if (this.a != null) {
                    c.a(this.a, "H5 源码下载失败", str);
                }
                if (this.e) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                    u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
                    n nVar = new n("2000043", 21, String.valueOf(jCurrentTimeMillis), str, this.b.getId(), this.d, "url download failed", "2");
                    nVar.f(this.b.getRequestIdNotice());
                    nVar.c("1");
                    uVarA.a(nVar);
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
            }
        }
    }

    private void a(List<CampaignEx> list, String str, com.mintegral.msdk.videocommon.e.c cVar) {
        if (list != null) {
            try {
                for (CampaignEx campaignEx : list) {
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().d())) {
                        com.mintegral.msdk.videocommon.a.C0131a c0131aA = com.mintegral.msdk.videocommon.a.a(campaignEx);
                        if (c0131aA == null) {
                            a(campaignEx, campaignEx.getRewardTemplateMode().d(), str, cVar);
                        } else if (c0131aA.a() != null && c0131aA.a().getParent() != null) {
                            com.mintegral.msdk.videocommon.a.b(campaignEx);
                            a(campaignEx, campaignEx.getRewardTemplateMode().d(), str, cVar);
                        }
                    }
                }
            } catch (Exception e2) {
                if (MIntegralConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, String str2, com.mintegral.msdk.videocommon.e.c cVar) {
        int i2 = 16;
        try {
            if (!TextUtils.isEmpty(str)) {
                Object[] objArr = new Object[4];
                if (str.contains(ResourceUtils.URL_PROTOCOL_ZIP)) {
                    str = com.mintegral.msdk.videocommon.download.j.a().a(str);
                } else {
                    String strA = com.mintegral.msdk.videocommon.download.h.a().a(str);
                    if (!TextUtils.isEmpty(strA)) {
                        i2 = 9;
                        str = strA;
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = i2;
                objArr[0] = campaignEx;
                objArr[1] = str;
                objArr[2] = str2;
                objArr[3] = cVar;
                messageObtain.obj = objArr;
                this.r.sendMessage(messageObtain);
            }
        } catch (Exception e2) {
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static final class g implements com.mintegral.msdk.videocommon.download.g.c {
        private CampaignEx a;
        private c b;
        private long c = System.currentTimeMillis();
        private String d;
        private int e;
        private com.mintegral.msdk.videocommon.e.c f;
        private boolean g;

        public g(CampaignEx campaignEx, c cVar, String str, int i, com.mintegral.msdk.videocommon.e.c cVar2, boolean z) {
            this.e = 0;
            this.g = true;
            this.d = str;
            this.a = campaignEx;
            this.e = i;
            this.f = cVar2;
            if (cVar != null) {
                this.b = cVar;
            }
            this.g = z;
        }

        @Override // com.mintegral.msdk.videocommon.download.g.c
        public final void a(String str) {
            n nVar = null;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
                if (this.e == 497) {
                    if (this.g) {
                        nVar = new n("2000043", 1, String.valueOf(jCurrentTimeMillis), str, this.a.getId(), this.d, "", "1");
                        nVar.f(this.a.getRequestIdNotice());
                        nVar.c("1");
                    }
                } else if (this.e == 859) {
                    nVar = new n();
                    nVar.i("2000045");
                    if (this.b != null) {
                        this.b.a(this.a, str, this.d, this.f);
                        Context context = this.b.b;
                        if (context != null) {
                            nVar.a(com.mintegral.msdk.base.utils.c.n(context.getApplicationContext()));
                        }
                    }
                    nVar.b(1);
                    if (this.a != null) {
                        nVar.h(this.a.getId());
                        nVar.f(this.a.getRequestIdNotice());
                    }
                    nVar.d(str);
                    nVar.j("");
                    nVar.g(this.d);
                } else if (this.e == 313) {
                    return;
                }
                uVarA.a(nVar);
                com.mintegral.msdk.videocommon.download.i.a().b(str);
                com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "RewardZipDownloadListener ZIP SUCCESS:" + str);
                if (this.b != null && this.e != 859) {
                    synchronized (this.b) {
                        try {
                            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "adapter 1286");
                            if (this.b.c() && this.b.r != null) {
                                this.b.r.sendEmptyMessage(6);
                                this.b.r.removeMessages(5);
                                this.b = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th2.getMessage(), th2);
            }
        }

        @Override // com.mintegral.msdk.videocommon.download.g.c
        public final void a(String str, String str2) {
            n nVar;
            Context context;
            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "RewardZipDownloadListener ZIP failed:" + str2);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
                u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
                if (this.e == 497) {
                    if (this.g) {
                        nVar = new n("2000043", 3, String.valueOf(jCurrentTimeMillis), str2, this.a.getId(), this.d, "zip download failed", "1");
                        nVar.f(this.a.getRequestIdNotice());
                        nVar.c("1");
                    } else {
                        nVar = null;
                    }
                } else if (this.e == 859) {
                    nVar = new n();
                    nVar.i("2000045");
                    if (this.b != null && (context = this.b.b) != null) {
                        nVar.a(com.mintegral.msdk.base.utils.c.n(context.getApplicationContext()));
                    }
                    nVar.b(3);
                    if (this.a != null) {
                        nVar.h(this.a.getId());
                        nVar.f(this.a.getRequestIdNotice());
                    }
                    nVar.d(str2);
                    nVar.j(str);
                    nVar.g(this.d);
                } else {
                    if (this.e == 313) {
                        return;
                    }
                    nVar = null;
                }
                uVarA.a(nVar);
                if (this.a != null) {
                    com.mintegral.msdk.videocommon.a.a.a().a(this.a);
                }
                if (this.b != null) {
                    com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "RewardZipDownloadListener ZIP failed:" + str2);
                    c.a(this.b, str, str2);
                }
            } catch (Exception e) {
                try {
                    if (this.b != null) {
                        this.b.k.a("clear error info failed");
                    }
                } catch (Throwable th) {
                    com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
                }
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", e.getMessage(), e);
            }
            if (this.b != null) {
                this.b = null;
            }
        }
    }

    private void c(List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            for (CampaignEx campaignEx : list) {
                if (!TextUtils.isEmpty(campaignEx.getIconUrl())) {
                    com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).a(campaignEx.getIconUrl(), new b(this, campaignEx, this.c));
                }
                if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                    com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).a(campaignEx.getImageUrl(), new b(this, campaignEx, this.c));
                }
            }
        }
    }

    private void d(List<CampaignEx> list) {
        List<CampaignEx.b.a> listE;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (CampaignEx campaignEx : list) {
                        if (campaignEx.getRewardTemplateMode() != null && campaignEx.getRewardTemplateMode().e() != null && (listE = campaignEx.getRewardTemplateMode().e()) != null) {
                            for (CampaignEx.b.a aVar : listE) {
                                if (aVar != null && aVar.b != null) {
                                    for (String str : aVar.b) {
                                        if (t.b(str)) {
                                            com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).a(str, new d(this, campaignEx, this.c));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                if (MIntegralConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static final class d implements com.mintegral.msdk.base.common.c.c {
        private c a;
        private CampaignEx b;
        private String c;

        public d(c cVar, CampaignEx campaignEx, String str) {
            if (cVar != null) {
                this.a = cVar;
            }
            this.b = campaignEx;
            this.c = str;
        }

        @Override // com.mintegral.msdk.base.common.c.c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                com.mintegral.msdk.videocommon.download.i.a();
                com.mintegral.msdk.videocommon.download.i.c(str);
                com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "DownTemplateImgCommonImageLoaderListener IMAGE SUCCESS" + str);
                if (this.a != null) {
                    synchronized (this.a) {
                        try {
                            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "adapter 1433");
                            if (this.a.c() && this.a.r != null) {
                                this.a.r.sendEmptyMessage(6);
                                this.a.r.removeMessages(5);
                                this.a = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th2.getMessage(), th2);
            }
        }

        @Override // com.mintegral.msdk.base.common.c.c
        public final void onFailedLoad(String str, String str2) {
            try {
                if (this.a != null) {
                    synchronized (this.a) {
                        com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "DownTemplateImgCommonImageLoaderListener IMAGE failed");
                        c.a(this.c, this.b, str);
                        c.a(this.a, str, str2);
                        this.a = null;
                    }
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static final class b implements com.mintegral.msdk.base.common.c.c {
        private c a;
        private CampaignEx b;
        private String c;

        public b(c cVar, CampaignEx campaignEx, String str) {
            if (cVar != null) {
                this.a = cVar;
            }
            this.b = campaignEx;
            this.c = str;
        }

        @Override // com.mintegral.msdk.base.common.c.c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
        }

        @Override // com.mintegral.msdk.base.common.c.c
        public final void onFailedLoad(String str, String str2) {
            if (this.a != null) {
                c.a(this.c, this.b, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        boolean z;
        int iU;
        ArrayList arrayList = new ArrayList();
        try {
            com.mintegral.msdk.base.utils.l.a((List<CampaignEx>) campaignUnit.getAds());
            int i2 = (this.l == null || (iU = this.l.u()) <= 0) ? 1 : iU;
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                ArrayList<CampaignEx> ads = campaignUnit.getAds();
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 总共返回 的compaign有：" + ads.size());
                for (int i3 = 0; i3 < ads.size() && i3 < i2; i3++) {
                    CampaignEx campaignEx = ads.get(i3);
                    if (campaignEx != null && campaignEx.getOfferType() != 99) {
                        if (b(campaignEx)) {
                            if (t.a(campaignEx.getendcard_url())) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else if (t.a(campaignEx.getVideoUrlEncode())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            if (!com.mintegral.msdk.base.utils.l.a(this.b, campaignEx.getPackageName())) {
                                arrayList.add(campaignEx);
                            } else if (com.mintegral.msdk.base.utils.l.a(campaignEx)) {
                                arrayList.add(campaignEx);
                            }
                        }
                    }
                }
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 返回有以下带有视频素材的compaign：" + arrayList.size());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    private void e(List<CampaignEx> list) {
        try {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "===准备下载");
            if (list != null && list.size() > 0) {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 开始下载视频素材 size:" + list.size());
                this.a.clear();
                this.a.addAll(list);
                com.mintegral.msdk.videocommon.download.i.a().a(list, this.c);
                if (com.mintegral.msdk.videocommon.download.c.getInstance() != null) {
                    com.mintegral.msdk.videocommon.download.c.getInstance().createUnitCache(this.b, this.c, list, 3, new a(this));
                    com.mintegral.msdk.videocommon.download.c.getInstance().load(this.c);
                }
            } else {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 不用下载视频素材 size为0");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    private static final class a implements com.mintegral.msdk.videocommon.listener.a {
        private c a;

        public a(c cVar) {
            if (cVar != null) {
                this.a = cVar;
            }
        }

        @Override // com.mintegral.msdk.videocommon.listener.a
        public final void a(String str) {
            try {
                com.mintegral.msdk.videocommon.download.i.a().a(str);
                com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "CommonVideoDownloadListener VIDEO SUCCESS");
                if (this.a != null) {
                    synchronized (this.a) {
                        try {
                            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "adapter 1613");
                            if (this.a != null && this.a.c()) {
                                com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "CommonVideoDownloadListener VIDEO SUCCESS callback success");
                                if (this.a.r != null) {
                                    this.a.r.sendEmptyMessage(6);
                                    this.a.r.removeMessages(5);
                                    this.a = null;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th2.getMessage(), th2);
            }
        }

        @Override // com.mintegral.msdk.videocommon.listener.a
        public final void a(String str, String str2) {
            try {
                if (this.a != null) {
                    synchronized (this.a) {
                        com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "CommonVideoDownloadListener VIDEO failed");
                        c.a(this.a, str, str2);
                        this.a = null;
                    }
                }
            } catch (Throwable th) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
            }
        }
    }

    private int j() {
        try {
            int iA = t.b(this.c) ? com.mintegral.msdk.reward.b.a.a(this.c) : 0;
            if (this.l == null || iA > this.l.B()) {
                return 0;
            }
            return iA;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        try {
            if (t.b(this.c)) {
                com.mintegral.msdk.reward.b.a.a(this.c, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static String l() {
        try {
            if (!t.b(com.mintegral.msdk.reward.b.a.a)) {
                return "";
            }
            return com.mintegral.msdk.reward.b.a.a;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private String m() {
        List<String> list;
        try {
            if (com.mintegral.msdk.base.common.a.c.b != null) {
                Map<String, List<String>> map = com.mintegral.msdk.base.common.a.c.b;
                if (t.b(this.c) && map.containsKey(this.c) && (list = map.get(this.c)) != null && list.size() > 0) {
                    return list.toString();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private static String n() {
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private List<String> o() {
        try {
            return k.a(com.mintegral.msdk.base.b.i.a(this.b)).a(this.c);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.mintegral.msdk.base.b.i iVarA;
            try {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====getTtcRunnable 开始获取 mTtcIds:" + c.this.h + "  mExcludes:" + c.this.i);
                if (c.this.b != null && (iVarA = com.mintegral.msdk.base.b.i.a(c.this.b)) != null) {
                    com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(iVarA);
                    dVarA.c();
                    c.this.h = dVarA.a(c.this.c);
                }
                c.this.i = c.this.g();
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====getTtcRunnable 获取完毕 mTtcIds:" + c.this.h + "  mExcludes:" + c.this.i);
                if (c.this.o) {
                    com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====getTtcRunnable 获取ttcid和excludeids超时 mIsGetTtcExcIdsTimeout：" + c.this.o + " mIsGetTtcExcIdsSuccess:" + c.this.n);
                    return;
                }
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====getTtcRunnable 获取ttcid和excludeids没有超时 mIsGetTtcExcIdsTimeout:" + c.this.o + " mIsGetTtcExcIdsSuccess:" + c.this.n);
                if (c.this.m != null) {
                    com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====getTtcRunnable 删除 获取ttcid的超时任务");
                    c.this.r.removeCallbacks(c.this.m);
                }
                c.m(c.this);
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====getTtcRunnable 给handler发送消息 mTtcIds:" + c.this.h + "  mExcludes:" + c.this.i);
                if (c.this.r != null) {
                    c.this.r.sendEmptyMessage(1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: RewardMVVideoAdapter.java */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "=====超时task 开始执行 mTtcIds:" + c.this.h + "  RewardMVVideoAdapter.this.mExcludes:" + c.this.i);
                if (c.this.n) {
                    com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "超时task 已经成功获取ttcid excludeids mIsGetTtcExcIdsTimeout:" + c.this.o + " mIsGetTtcExcIdsSuccess:" + c.this.n + "超时task不做处理");
                } else {
                    com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "获取ttcid excludeids超时 mIsGetTtcExcIdsTimeout:" + c.this.o + " mIsGetTtcExcIdsSuccess:" + c.this.n);
                    c.n(c.this);
                    if (c.this.r != null) {
                        c.this.r.sendEmptyMessage(2);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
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

    static /* synthetic */ void a(c cVar, CampaignEx campaignEx, String str, int i2, String str2, com.mintegral.msdk.videocommon.e.c cVar2) {
        try {
            com.mintegral.msdk.videocommon.a.C0131a c0131a = new com.mintegral.msdk.videocommon.a.C0131a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(com.mintegral.msdk.base.controller.a.d().i());
            c0131a.a(windVaneWebView);
            com.mintegral.msdk.video.js.b.h hVar = new com.mintegral.msdk.video.js.b.h(null, campaignEx);
            hVar.a(cVar.p);
            hVar.a(str2);
            hVar.a(cVar2);
            f fVar = new f(campaignEx, str, str2, cVar2, cVar.p, i2, cVar);
            windVaneWebView.setWebViewListener(new j(c0131a, campaignEx, cVar, fVar, cVar.r));
            windVaneWebView.setObject(hVar);
            switch (i2) {
                case 9:
                    MintegralNetworkBridge.webviewLoadDataWithBaseURL(windVaneWebView, campaignEx.getRewardTemplateMode().d(), str, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    break;
                case 16:
                    MintegralNetworkBridge.webviewLoadUrl(windVaneWebView, str);
                    break;
            }
            cVar.r.postDelayed(fVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        } catch (Exception e2) {
        }
    }

    static /* synthetic */ void a(c cVar, String str, String str2) {
        try {
            com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "====delCampaignFromDownLoadCampaignListByUrld");
            if (cVar.a != null && !TextUtils.isEmpty(str2)) {
                for (CampaignEx campaignEx : cVar.a) {
                    if (campaignEx != null) {
                        String videoUrlEncode = campaignEx.getVideoUrlEncode();
                        if (!TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                            cVar.a.remove(campaignEx);
                            a(campaignEx);
                            break;
                        }
                        String str3 = campaignEx.getendcard_url();
                        if (!TextUtils.isEmpty(str3) && str2.equals(str3)) {
                            cVar.a.remove(campaignEx);
                            a(campaignEx);
                            break;
                        }
                        CampaignEx.b rewardTemplateMode = campaignEx.getRewardTemplateMode();
                        if (rewardTemplateMode != null) {
                            List<CampaignEx.b.a> listE = rewardTemplateMode.e();
                            if (listE != null) {
                                for (CampaignEx.b.a aVar : listE) {
                                    if (aVar != null && aVar.b != null && aVar.b.contains(str2)) {
                                        cVar.a.remove(campaignEx);
                                        a(campaignEx);
                                        break;
                                    }
                                }
                            }
                            String strD = rewardTemplateMode.d();
                            if (!TextUtils.isEmpty(strD) && str2.equals(strD)) {
                                cVar.a.remove(campaignEx);
                                a(campaignEx);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (cVar.k != null && cVar.a != null && cVar.a.size() == 0) {
                    if (cVar.r != null) {
                        cVar.r.removeMessages(5);
                    }
                    com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "====del campaign and callback failed");
                    cVar.k.a(str);
                    return;
                }
                return;
            }
            if (cVar.k != null) {
                if (cVar.r != null) {
                    cVar.r.removeMessages(5);
                }
                com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "====del campaign and callback failed");
                cVar.k.a(str);
            }
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th.getMessage(), th);
            try {
                if (cVar.k != null) {
                    if (cVar.r != null) {
                        cVar.r.removeMessages(5);
                    }
                    com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "====del campaign and callback failed");
                    cVar.k.a(str);
                }
            } catch (Throwable th2) {
                com.mintegral.msdk.base.utils.h.c("RewardMVVideoAdapter", th2.getMessage(), th2);
            }
        }
    }

    static /* synthetic */ void a(c cVar, final CampaignUnit campaignUnit) {
        final List<CampaignEx> listA = cVar.a(campaignUnit);
        if (listA.size() > 0) {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload load成功 size:" + listA.size());
            cVar.e();
        } else {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload load失败 返回的compaign 没有带视频素材");
            cVar.f();
        }
        if (campaignUnit != null) {
            String sessionId = campaignUnit.getSessionId();
            if (t.b(sessionId)) {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload sessionId:" + sessionId);
                com.mintegral.msdk.reward.b.a.a = sessionId;
            }
        }
        try {
            if (listA.size() > 0) {
                cVar.d += listA.size();
            }
            if (cVar.l == null || cVar.d > cVar.l.B()) {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 重置offset为0");
                cVar.d = 0;
            }
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 算出 下次的offset是:" + cVar.d);
            if (t.b(cVar.c)) {
                com.mintegral.msdk.reward.b.a.a(cVar.c, cVar.d);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.reward.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "在子线程处理业务逻辑 开始");
                if (listA != null && listA.size() > 0) {
                    com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 把广告存在本地 size:" + listA.size());
                    String str = c.this.c;
                    List<CampaignEx> list = listA;
                    if (com.mintegral.msdk.videocommon.a.a.a() != null) {
                        com.mintegral.msdk.videocommon.a.a.a().a(str, list);
                    }
                }
                com.mintegral.msdk.base.b.l.a(com.mintegral.msdk.base.b.i.a(c.this.b)).d();
                if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    c.a(c.this, campaignUnit.getAds());
                }
                com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "在子线程处理业务逻辑 完成");
            }
        }));
        cVar.e(listA);
        cVar.b(listA);
        cVar.c(listA);
        cVar.a(listA);
        cVar.d(listA);
        com.mintegral.msdk.base.utils.h.d("RewardMVVideoAdapter", "adapter 905");
        if (!cVar.c() || cVar.k == null) {
            return;
        }
        cVar.k.a();
    }

    static /* synthetic */ void a(String str, CampaignEx campaignEx, String str2) {
        try {
            u uVarA = u.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i()));
            if (campaignEx == null) {
                com.mintegral.msdk.base.utils.h.a("RewardMVVideoAdapter", "campaign is null");
            } else {
                n nVar = new n();
                nVar.i("2000044");
                nVar.a(com.mintegral.msdk.base.utils.c.n(com.mintegral.msdk.base.controller.a.d().i()));
                nVar.h(campaignEx.getId());
                nVar.a(campaignEx.getImageUrl());
                nVar.f(campaignEx.getRequestIdNotice());
                nVar.g(str);
                nVar.j(str2);
                uVarA.a(nVar);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    static /* synthetic */ void a(c cVar, List list) {
        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 开始 更新本机已安装广告列表");
        if (cVar.b == null || list == null || list.size() == 0) {
            com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "onload 列表为空 不做更新本机已安装广告列表");
            return;
        }
        com.mintegral.msdk.base.b.l lVarA = com.mintegral.msdk.base.b.l.a(com.mintegral.msdk.base.b.i.a(cVar.b));
        boolean z = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list.get(i2);
            if (campaignEx != null) {
                if (com.mintegral.msdk.base.utils.l.a(cVar.b, campaignEx.getPackageName())) {
                    if (com.mintegral.msdk.base.controller.a.c() != null) {
                        com.mintegral.msdk.base.controller.a.c().add(new com.mintegral.msdk.base.entity.e(campaignEx.getId(), campaignEx.getPackageName()));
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
        com.mintegral.msdk.base.utils.h.b("RewardMVVideoAdapter", "更新安装列表");
        com.mintegral.msdk.base.controller.a.d().f();
    }
}
