package com.applovin.impl.adview;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class bb implements View.OnClickListener {
    final /* synthetic */ az a;

    bb(az azVar) {
        this.a = azVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.a.y.performClick();
    }
}
