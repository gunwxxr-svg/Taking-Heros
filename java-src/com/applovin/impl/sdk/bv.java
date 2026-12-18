package com.applovin.impl.sdk;

import android.app.AlertDialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes4.dex */
class bv implements Runnable {
    final /* synthetic */ bq a;

    bv(bq bqVar) {
        this.a = bqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a.b);
        builder.setTitle((CharSequence) this.a.a.get(ee.al));
        builder.setMessage((CharSequence) this.a.a.get(ee.am));
        builder.setCancelable(false);
        builder.setPositiveButton((CharSequence) this.a.a.get(ee.ao), (DialogInterface.OnClickListener) null);
        builder.setNegativeButton((CharSequence) this.a.a.get(ee.an), new bw(this));
        this.a.c = builder.show();
    }
}
