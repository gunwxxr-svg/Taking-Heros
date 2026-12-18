package com.mintegral.msdk.mtgnative.c;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.m;
import com.mintegral.msdk.base.utils.l;

/* JADX INFO: compiled from: RequestTimeListenerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements com.mintegral.msdk.base.common.e.d {
    private com.mintegral.msdk.base.entity.f a;
    private i b;
    private Context c = com.mintegral.msdk.base.controller.a.d().i();

    public e(com.mintegral.msdk.base.entity.f fVar) {
        this.b = null;
        this.a = fVar;
        this.b = i.a(this.c);
        if (this.a != null && this.c != null) {
            int iN = com.mintegral.msdk.base.utils.c.n(this.c);
            this.a.e(iN);
            this.a.c(com.mintegral.msdk.base.utils.c.a(this.c, iN));
            if (l.a()) {
                this.a.c(1);
            } else {
                this.a.c(2);
            }
        }
    }

    @Override // com.mintegral.msdk.base.common.e.d
    public final void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.a(str);
        }
    }

    @Override // com.mintegral.msdk.base.common.e.d
    public final void a(int i) {
        if (this.a != null) {
            this.a.a(i);
        }
    }

    public final void c(int i) {
        if (this.a != null) {
            this.a.d(i);
        }
    }

    @Override // com.mintegral.msdk.base.common.e.d
    public final void b(int i) {
        if (this.a != null) {
            this.a.b(i);
        }
    }

    @Override // com.mintegral.msdk.base.common.e.d
    public final void a() {
        if (this.a != null) {
            m.a(this.b).a(this.a);
        }
    }
}
