package com.mintegral.msdk.video.module.a.a;

/* JADX INFO: compiled from: ProxyOnNotifyListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends f {
    protected com.mintegral.msdk.video.module.a.a b;

    public i(com.mintegral.msdk.video.module.a.a aVar) {
        this.b = aVar;
    }

    @Override // com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public void a(int i, Object obj) {
        super.a(i, obj);
        if (this.b != null) {
            this.b.a(i, obj);
        }
    }
}
