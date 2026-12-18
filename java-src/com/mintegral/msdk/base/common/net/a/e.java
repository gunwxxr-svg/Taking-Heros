package com.mintegral.msdk.base.common.net.a;

import com.mintegral.msdk.base.utils.h;
import org.apache.http.HttpEntity;

/* JADX INFO: compiled from: CommonTextResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e extends com.mintegral.msdk.base.common.net.d<String> {
    @Override // com.mintegral.msdk.base.common.net.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(String str) {
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public void a(int i) {
    }

    @Override // com.mintegral.msdk.base.common.net.g
    public final /* synthetic */ Object b(HttpEntity httpEntity) throws Exception {
        String strC = c(httpEntity);
        h.a("TextResponseHandler", strC);
        return strC;
    }
}
