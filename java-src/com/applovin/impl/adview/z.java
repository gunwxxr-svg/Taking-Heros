package com.applovin.impl.adview;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
class z implements View.OnLongClickListener {
    final /* synthetic */ n a;

    z(n nVar) {
        this.a = nVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        n.a(this.a).d("AdWebView", "Received a LongClick event.");
        return true;
    }
}
