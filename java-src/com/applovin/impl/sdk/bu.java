package com.applovin.impl.sdk;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
class bu implements DialogInterface.OnClickListener {
    final /* synthetic */ bs a;

    bu(bs bsVar) {
        this.a = bsVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a.b.skipVideo();
        this.a.a.b.resumeReportRewardTask();
    }
}
