package com.mintegral.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.k;
import com.my.target.be;
import java.net.URI;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: WebViewSpiderLoader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends c implements com.mintegral.msdk.base.common.e.a.b {
    private d c;
    private CommonJumpLoader.JumpLoaderResult d;
    private boolean f;
    private Context g;
    private com.mintegral.msdk.base.common.e.b h;
    private e.a i;
    private boolean k;
    private boolean a = false;
    private long b = 0;
    private boolean e = true;
    private Handler j = new Handler(Looper.getMainLooper());

    static /* synthetic */ boolean f(g gVar) {
        gVar.a = true;
        return true;
    }

    public g(Context context, boolean z) {
        this.g = context;
        this.k = z;
        if (z) {
            this.h = new com.mintegral.msdk.base.common.e.b(context, 1);
        } else {
            this.h = new com.mintegral.msdk.base.common.e.b(context);
        }
    }

    public final void a(String str, d dVar, boolean z, String str2, String str3, String str4, com.mintegral.msdk.rover.d dVar2, CampaignEx campaignEx, boolean z2, boolean z3) {
        this.c = dVar;
        this.f = z;
        this.h.a(new a(this.g, str, str2, str3, str4, dVar2, campaignEx, z2, z3), this);
    }

    @Override // com.mintegral.msdk.click.c
    public final void b() {
        this.e = false;
    }

    /* JADX INFO: compiled from: WebViewSpiderLoader.java */
    private class a extends com.mintegral.msdk.base.common.e.a {
        private final Context c;
        private String d;
        private String e;
        private String f;
        private String g;
        private com.mintegral.msdk.rover.d k;
        private CampaignEx l;
        private boolean m;
        private boolean n;
        private final Semaphore b = new Semaphore(0);
        private f.a o = new f.a() { // from class: com.mintegral.msdk.click.g.a.1
            @Override // com.mintegral.msdk.click.f.a
            public final boolean a(String str) {
                boolean zA = a.this.a(str);
                a.a(a.this, false, true, str, "");
                if (zA) {
                    a();
                }
                return zA;
            }

            @Override // com.mintegral.msdk.click.f.a
            public final boolean b(String str) {
                boolean zA = a.this.a(str);
                a.a(a.this, false, true, str, "");
                if (zA) {
                    a.a(a.this, true, true, str, "");
                    a();
                }
                return zA;
            }

            @Override // com.mintegral.msdk.click.f.a
            public final boolean c(String str) {
                a.a(a.this, false, false, str, "");
                return false;
            }

            @Override // com.mintegral.msdk.click.f.a
            public final void a(String str, String str2) {
                a.this.a(str);
                g.this.d.setContent(str2);
                a.a(a.this, true, false, str, be.a.eD);
                a();
            }

            private void a() {
                synchronized (g.this) {
                    g.this.d.setSuccess(true);
                    a.a(a.this);
                }
            }

            @Override // com.mintegral.msdk.click.f.a
            public final void a(String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    g.this.d.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    g.this.d.setContent(str3);
                }
                a.this.a(str);
                a.a(a.this, true, false, str, str2);
                a();
            }
        };

        public a(Context context, String str, String str2, String str3, String str4, com.mintegral.msdk.rover.d dVar, CampaignEx campaignEx, boolean z, boolean z2) {
            this.c = context;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.k = dVar;
            this.l = campaignEx;
            this.m = z;
            this.n = z2;
        }

        private CommonJumpLoader.JumpLoaderResult a(String str, boolean z, boolean z2, CampaignEx campaignEx) {
            String str2;
            String scheme;
            String host;
            String str3;
            h.d("302", "startJavaHTTPSpider");
            if (g.this.f) {
                String strA = com.mintegral.msdk.b.a.a(this.c, str);
                if (!TextUtils.isEmpty(strA)) {
                    str = str + strA;
                }
            }
            if (this.l != null) {
                str = this.l.matchLoopback(str);
            }
            CommonJumpLoader.JumpLoaderResult jumpLoaderResult = new CommonJumpLoader.JumpLoaderResult();
            e eVar = new e();
            String scheme2 = "";
            String host2 = "";
            try {
                if (!b(str)) {
                    URI uriCreate = URI.create(str);
                    scheme2 = uriCreate.getScheme();
                    host2 = uriCreate.getHost();
                }
                str2 = scheme2;
            } catch (Exception e) {
                str2 = scheme2;
            }
            int i = 0;
            String str4 = host2;
            String str5 = str2;
            String str6 = str;
            while (i < 10) {
                if (!g.this.e) {
                    return null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                g.this.i = eVar.a(str6, z, z2, campaignEx);
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                if (g.this.i != null) {
                    if (!TextUtils.isEmpty(g.this.i.h)) {
                        jumpLoaderResult.setUrl(str6);
                        jumpLoaderResult.setExceptionMsg(g.this.i.h);
                        jumpLoaderResult.setType(1);
                        jumpLoaderResult.setHeader(g.this.i.a());
                        jumpLoaderResult.setSuccess(false);
                        if (this.k == null) {
                            break;
                        }
                        this.k.b(str6, com.mintegral.msdk.rover.a.c, iCurrentTimeMillis, g.this.i.f, g.this.i.toString(), g.this.i.h);
                        break;
                    }
                    jumpLoaderResult.setSuccess(true);
                    if (this.k != null) {
                        this.k.a(str6, com.mintegral.msdk.rover.a.c, iCurrentTimeMillis, g.this.i.f, g.this.i.toString(), g.this.i.h);
                    }
                    int i2 = g.this.i.f;
                    if (i2 == 301 || i2 == 302 || i2 == 307) {
                        jumpLoaderResult.setIs302Jump(true);
                        if (!TextUtils.isEmpty(g.this.i.a)) {
                            String strMatchLoopback = g.this.i.a;
                            if (b(strMatchLoopback)) {
                                if (strMatchLoopback.startsWith("/") && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str4)) {
                                    strMatchLoopback = str5 + "://" + str4 + strMatchLoopback;
                                    host = null;
                                    str3 = null;
                                } else {
                                    jumpLoaderResult.setjumpDone(true);
                                    jumpLoaderResult.setUrl(strMatchLoopback);
                                    break;
                                }
                            } else if (b(strMatchLoopback)) {
                                host = str4;
                                str3 = str5;
                            } else {
                                try {
                                    URI uriCreate2 = URI.create(strMatchLoopback);
                                    scheme = uriCreate2.getScheme();
                                    try {
                                        host = uriCreate2.getHost();
                                        str3 = scheme;
                                    } catch (Exception e2) {
                                        host = str4;
                                        str3 = scheme;
                                    }
                                } catch (Exception e3) {
                                    scheme = str5;
                                }
                            }
                            if (!k.a.a(strMatchLoopback)) {
                                if (g.this.f) {
                                    String strA2 = com.mintegral.msdk.b.a.a(this.c, strMatchLoopback);
                                    if (!TextUtils.isEmpty(strA2)) {
                                        strMatchLoopback = strMatchLoopback + strA2;
                                    }
                                }
                                if (this.l != null) {
                                    strMatchLoopback = this.l.matchLoopback(strMatchLoopback);
                                }
                                i++;
                                str4 = host;
                                str5 = str3;
                                str6 = strMatchLoopback;
                            } else {
                                jumpLoaderResult.setjumpDone(true);
                                jumpLoaderResult.setUrl(strMatchLoopback);
                                break;
                            }
                        } else {
                            jumpLoaderResult.setjumpDone(true);
                            jumpLoaderResult.setUrl(str6);
                            break;
                        }
                    } else {
                        if (g.this.i.f == 200) {
                            jumpLoaderResult.setjumpDone(true);
                            jumpLoaderResult.setUrl(str6);
                            jumpLoaderResult.setContent(g.this.i.g == null ? null : g.this.i.g);
                            break;
                        }
                        jumpLoaderResult.setjumpDone(false);
                        jumpLoaderResult.setUrl(str6);
                        break;
                    }
                } else {
                    jumpLoaderResult.setUrl(str6);
                    jumpLoaderResult.setSuccess(false);
                    if (this.k == null) {
                        break;
                    }
                    this.k.b(str6, com.mintegral.msdk.rover.a.c, iCurrentTimeMillis, 0, "", "headerFiled is null");
                    break;
                }
            }
            return jumpLoaderResult;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(String str) {
            if (this.l != null) {
                this.l.getLinkType();
            }
            if (k.a.a(str)) {
                g.this.d.setCode(1);
                g.this.d.setUrl(str);
                g.this.d.setjumpDone(true);
                return true;
            }
            if (c(str)) {
                g.this.d.setCode(3);
                g.this.d.setUrl(str);
                g.this.d.setjumpDone(true);
                return true;
            }
            g.this.d.setCode(2);
            g.this.d.setUrl(str);
            return false;
        }

        private static boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        private static boolean c(String str) {
            return !TextUtils.isEmpty(str) && str.toLowerCase().contains("apk");
        }

        @Override // com.mintegral.msdk.base.common.e.a
        public final void a() {
            g.this.d = new CommonJumpLoader.JumpLoaderResult();
            g.this.d.setUrl(this.d);
            g.this.d = a(this.d, this.m, this.n, this.l);
            if (!TextUtils.isEmpty(g.this.d.getExceptionMsg())) {
                g.this.d.setSuccess(true);
            }
            if (g.this.e && g.this.d.isSuccess()) {
                if (g.this.i != null) {
                    g.this.d.setStatusCode(g.this.i.f);
                }
                if (!c(g.this.d.getUrl()) && !k.a.a(g.this.d.getUrl()) && 200 == g.this.i.f && !TextUtils.isEmpty(g.this.d.getContent()) && !g.this.d.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
                    g.this.d.setType(2);
                    if (!TextUtils.isEmpty(g.this.d.getContent())) {
                        Log.e("302", "startWebViewHtmlParser");
                        new f(g.this.k).a(this.e, this.f, this.g, this.c, g.this.d.getUrl(), g.this.d.getContent(), this.o);
                        h.d("302", "startWebViewHtmlParser");
                    } else {
                        h.a("302", "startWebViewSpider");
                        try {
                            new f(g.this.k).a(this.e, this.f, this.g, this.c, g.this.d.getUrl(), this.o);
                        } catch (Exception e) {
                            h.d("TAG", "webview spider start error");
                        }
                    }
                    this.b.acquireUninterruptibly();
                    return;
                }
                if (this.k != null) {
                    this.k.a(g.this.d.getUrl(), com.mintegral.msdk.rover.a.c, 0, "", "");
                }
                if (g.this.i != null) {
                    g.this.d.setType(1);
                    g.this.d.setExceptionMsg(g.this.i.h);
                    g.this.d.setStatusCode(g.this.i.f);
                    g.this.d.setHeader(g.this.i.a());
                    g.this.d.setContent(g.this.i.g);
                }
                a(g.this.d.getUrl());
            }
        }

        @Override // com.mintegral.msdk.base.common.e.a
        public final void b() {
        }

        static /* synthetic */ void a(a aVar, boolean z, boolean z2, String str, String str2) {
            int i;
            long j = g.this.b;
            if (j == 0) {
                g.this.b = System.currentTimeMillis();
                i = 0;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                i = (int) (jCurrentTimeMillis - j);
                g.this.b = jCurrentTimeMillis;
            }
            if (z) {
                if (z2) {
                    if (aVar.k != null && !g.this.a) {
                        g.f(g.this);
                        aVar.k.a(str, com.mintegral.msdk.rover.a.d, i, "", str2);
                        return;
                    }
                    return;
                }
                if (aVar.k != null && !g.this.a) {
                    g.f(g.this);
                    aVar.k.b(str, com.mintegral.msdk.rover.a.d, i, 0, "", str2);
                    return;
                }
                return;
            }
            if (aVar.k == null) {
                return;
            }
            aVar.k.a(str, com.mintegral.msdk.rover.a.d, i, 0, "", str2);
        }

        static /* synthetic */ void a(a aVar) {
            aVar.b.release();
        }
    }

    @Override // com.mintegral.msdk.base.common.e.a.b
    public final void a(int i) {
        if (i == com.mintegral.msdk.base.common.e.a.EnumC0110a.e && this.e) {
            this.j.post(new Runnable() { // from class: com.mintegral.msdk.click.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (g.this.c != null) {
                        if (g.this.d.isSuccess()) {
                            g.this.c.a(g.this.d);
                        } else {
                            g.this.c.a(g.this.d, g.this.d.getMsg());
                        }
                    }
                }
            });
        }
    }
}
