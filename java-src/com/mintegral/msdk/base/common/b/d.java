package com.mintegral.msdk.base.common.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MIntegralDirContext.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends b {
    public d(String str) {
        super(str);
    }

    @Override // com.mintegral.msdk.base.common.b.b
    protected final List<a> b() {
        ArrayList arrayList = new ArrayList();
        a(arrayList, c.b, "Movies").a(c.c, ".Mintegral_VC");
        a aVarA = a(arrayList, c.d, ".mintegral700");
        aVarA.a(c.f, "img");
        aVarA.a(c.e, "res");
        aVarA.a(c.g, "html");
        aVarA.a(c.h, "apk");
        a(arrayList, c.i, "crashinfo");
        return arrayList;
    }
}
