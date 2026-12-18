package com.mintegral.msdk.video.js.b;

import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.NativeListener;
import com.my.target.m;

/* JADX INFO: compiled from: DefaultJSCommon.java */
/* JADX INFO: loaded from: classes4.dex */
public class b implements com.mintegral.msdk.video.js.b {
    protected String b;
    protected com.mintegral.msdk.videocommon.e.c c;
    protected com.mintegral.msdk.click.a d;
    protected boolean a = false;
    public com.mintegral.msdk.video.js.b.a e = new a();
    protected int f = 2;

    @Override // com.mintegral.msdk.video.js.b
    public final void a(int i) {
        this.f = i;
    }

    @Override // com.mintegral.msdk.video.js.b
    public final boolean a() {
        return this.a;
    }

    @Override // com.mintegral.msdk.video.js.b
    public final void b() {
        this.a = true;
    }

    @Override // com.mintegral.msdk.video.js.b
    public final void a(String str) {
        com.mintegral.msdk.base.utils.h.a("js", "setUnitId:" + str);
        this.b = str;
    }

    @Override // com.mintegral.msdk.video.js.b
    public final void a(com.mintegral.msdk.video.js.b.a aVar) {
        com.mintegral.msdk.base.utils.h.a("js", "setTrackingListener:" + aVar);
        this.e = aVar;
    }

    @Override // com.mintegral.msdk.video.js.b
    public final void a(com.mintegral.msdk.videocommon.e.c cVar) {
        com.mintegral.msdk.base.utils.h.a("js", "setSetting:" + cVar);
        this.c = cVar;
    }

    @Override // com.mintegral.msdk.video.js.b
    public final void e() {
        com.mintegral.msdk.base.utils.h.a("js", "release");
        if (this.d != null) {
            this.d.a();
            this.d.a((NativeListener.NativeTrackingListener) null);
            this.d.b();
        }
    }

    @Override // com.mintegral.msdk.video.js.b
    public void a(int i, String str) {
        com.mintegral.msdk.base.utils.h.a("js", "statistics,type:" + i + ",json:" + str);
    }

    @Override // com.mintegral.msdk.video.js.b
    public void f() {
    }

    @Override // com.mintegral.msdk.video.js.b
    public String c() {
        com.mintegral.msdk.base.utils.h.a("js", m.at);
        return "{}";
    }

    @Override // com.mintegral.msdk.video.js.c
    public void b(int i, String str) {
        com.mintegral.msdk.base.utils.h.a("js", "click:type" + i + ",pt:" + str);
    }

    @Override // com.mintegral.msdk.video.js.c
    public void c(int i, String str) {
        com.mintegral.msdk.base.utils.h.a("js", "handlerH5Exception,code=" + i + ",msg:" + str);
    }

    @Override // com.mintegral.msdk.video.js.b
    public void d() {
        com.mintegral.msdk.base.utils.h.a("js", "finish");
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.video.js.b.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultJSCommon.java */
    /* JADX INFO: loaded from: classes2.dex */
    public static class C0128b implements com.mintegral.msdk.video.js.b.a {
        private com.mintegral.msdk.video.js.b a;
        private com.mintegral.msdk.video.js.b.a b;

        public C0128b(com.mintegral.msdk.video.js.b bVar, com.mintegral.msdk.video.js.b.a aVar) {
            this.a = bVar;
            this.b = aVar;
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final boolean onInterceptDefaultLoadingDialog() {
            return this.b != null && this.b.onInterceptDefaultLoadingDialog();
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onShowLoading(Campaign campaign) {
            if (this.b != null) {
                this.b.onShowLoading(campaign);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onDismissLoading(Campaign campaign) {
            if (this.b != null) {
                this.b.onDismissLoading(campaign);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onStartRedirection(Campaign campaign, String str) {
            if (this.b != null) {
                this.b.onStartRedirection(campaign, str);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onFinishRedirection(Campaign campaign, String str) {
            if (this.b != null) {
                this.b.onFinishRedirection(campaign, str);
            }
            if (this.a != null) {
                this.a.d();
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onRedirectionFailed(Campaign campaign, String str) {
            if (this.b != null) {
                this.b.onRedirectionFailed(campaign, str);
            }
            if (this.a != null) {
                this.a.d();
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadStart(Campaign campaign) {
            if (this.b != null) {
                this.b.onDownloadStart(campaign);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadFinish(Campaign campaign) {
            if (this.b != null) {
                this.b.onDownloadFinish(campaign);
            }
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public final void onDownloadProgress(int i) {
            if (this.b != null) {
                this.b.onDownloadProgress(i);
            }
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public final void a() {
            if (this.b != null) {
                this.b.a();
            }
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public final void b() {
            if (this.b != null) {
                this.b.b();
            }
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public final void a(int i, String str) {
            if (this.b != null) {
                this.b.a(i, str);
            }
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public final void c() {
            if (this.b != null) {
                this.b.c();
            }
        }
    }

    /* JADX INFO: compiled from: DefaultJSCommon.java */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a implements com.mintegral.msdk.video.js.b.a {
        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            com.mintegral.msdk.base.utils.h.a("js", "onInterceptDefaultLoadingDialog");
            return false;
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
            com.mintegral.msdk.base.utils.h.a("js", "onShowLoading,campaign:" + campaign);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
            com.mintegral.msdk.base.utils.h.a("js", "onDismissLoading,campaign:" + campaign);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            com.mintegral.msdk.base.utils.h.a("js", "onStartRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            com.mintegral.msdk.base.utils.h.a("js", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            com.mintegral.msdk.base.utils.h.a("js", "onFinishRedirection,campaign:" + campaign + ",url:" + str);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
            com.mintegral.msdk.base.utils.h.a("js", "onDownloadStart,campaign:" + campaign);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
            com.mintegral.msdk.base.utils.h.a("js", "onDownloadFinish,campaign:" + campaign);
        }

        @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i) {
            com.mintegral.msdk.base.utils.h.a("js", "onDownloadProgress,progress:" + i);
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public void a() {
            com.mintegral.msdk.base.utils.h.a("js", "onInitSuccess");
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public void b() {
            com.mintegral.msdk.base.utils.h.a("js", "onStartInstall");
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public void a(int i, String str) {
            com.mintegral.msdk.base.utils.h.a("js", "onH5Error,code:" + i + "，msg:" + str);
        }

        @Override // com.mintegral.msdk.video.js.b.a
        public void c() {
            com.mintegral.msdk.base.utils.h.a("js", "videoLocationReady");
        }
    }
}
