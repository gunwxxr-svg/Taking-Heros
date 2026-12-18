package com.applovin.impl.sdk;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
class bo implements DialogInterface.OnClickListener {
    final /* synthetic */ bl a;

    bo(bl blVar) {
        this.a = blVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.a.b.b.a(this.a.a, this.a.b.e);
    }
}
