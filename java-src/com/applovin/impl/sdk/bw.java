package com.applovin.impl.sdk;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
class bw implements DialogInterface.OnClickListener {
    final /* synthetic */ bv a;

    bw(bv bvVar) {
        this.a = bvVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a.b.dismiss();
    }
}
