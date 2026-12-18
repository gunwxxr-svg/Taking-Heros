package com.applovin.impl.adview;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
class d implements Runnable {
    final /* synthetic */ AdViewControllerImpl a;

    d(AdViewControllerImpl adViewControllerImpl) {
        this.a = adViewControllerImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.d();
        if (this.a.b == null || this.a.l == null || this.a.l.getParent() != null) {
            return;
        }
        ViewGroup viewGroup = this.a.b;
        n nVar = this.a.l;
        if (nVar != null) {
            viewGroup.addView(nVar);
        }
        AdViewControllerImpl.b(this.a.l, this.a.p.getSize());
    }
}
