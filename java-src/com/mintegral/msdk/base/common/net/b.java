package com.mintegral.msdk.base.common.net;

import android.content.Context;

/* JADX INFO: compiled from: CommonBaseAsyncHttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends c {
    public abstract void a();

    public b(Context context) {
        super(context);
        a();
    }

    public b(Context context, int i) {
        super(context, i);
        a();
    }

    @Override // com.mintegral.msdk.base.common.net.c
    protected final void a(d<?> dVar) {
        dVar.e();
    }
}
