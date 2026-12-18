package com.applovin.impl.sdk;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
class bm implements DialogInterface.OnClickListener {
    final /* synthetic */ bl a;

    bm(bl blVar) {
        this.a = blVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.a.b.f.schedule(new bn(this), 200L);
    }
}
