package com.applovin.impl.a;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
class p implements Comparator<r> {
    final /* synthetic */ o a;

    p(o oVar) {
        this.a = oVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(r rVar, r rVar2) {
        return Integer.compare(rVar.e(), rVar2.e());
    }
}
