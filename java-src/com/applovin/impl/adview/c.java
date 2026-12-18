package com.applovin.impl.adview;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
class c implements DialogInterface.OnDismissListener {
    final /* synthetic */ b a;

    c(b bVar) {
        this.a = bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.a.a.contractAd();
    }
}
