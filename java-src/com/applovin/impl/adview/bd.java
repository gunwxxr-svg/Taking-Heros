package com.applovin.impl.adview;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class bd implements View.OnClickListener {
    final /* synthetic */ az a;

    bd(az azVar) {
        this.a = azVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.a.toggleMute();
    }
}
