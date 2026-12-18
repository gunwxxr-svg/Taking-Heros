package com.mintegral.msdk.video.js.a;

import com.mintegral.msdk.video.js.b.f;
import com.mintegral.msdk.video.js.d;
import com.mintegral.msdk.video.js.e;
import com.mintegral.msdk.video.js.g;
import com.mintegral.msdk.video.js.h;

/* JADX INFO: compiled from: DefaultJSFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements b {
    protected com.mintegral.msdk.video.js.a a;
    protected com.mintegral.msdk.video.js.b b;
    protected h c;
    protected e d;
    protected d e;
    protected g f;

    @Override // com.mintegral.msdk.video.js.a.b
    public com.mintegral.msdk.video.js.a getActivityProxy() {
        if (this.a == null) {
            this.a = new com.mintegral.msdk.video.js.b.a();
        }
        return this.a;
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public com.mintegral.msdk.video.js.b getJSCommon() {
        if (this.b == null) {
            this.b = new com.mintegral.msdk.video.js.b.b();
        }
        return this.b;
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public h getJSVideoModule() {
        if (this.c == null) {
            this.c = new f();
        }
        return this.c;
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public e getJSNotifyProxy() {
        if (this.d == null) {
            this.d = new com.mintegral.msdk.video.js.b.d();
        }
        return this.d;
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public d getJSContainerModule() {
        if (this.e == null) {
            this.e = new com.mintegral.msdk.video.js.b.c();
        }
        return this.e;
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public g getIJSRewardVideoV1() {
        if (this.f == null) {
            this.f = new com.mintegral.msdk.video.js.b.e();
        }
        return this.f;
    }
}
