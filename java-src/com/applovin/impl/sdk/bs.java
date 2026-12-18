package com.applovin.impl.sdk;

import android.app.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
class bs implements Runnable {
    final /* synthetic */ bq a;

    bs(bq bqVar) {
        this.a = bqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.a.b);
        builder.setTitle((CharSequence) this.a.a.get(ee.ag));
        builder.setMessage((CharSequence) this.a.a.get(ee.ah));
        builder.setCancelable(false);
        builder.setPositiveButton((CharSequence) this.a.a.get(ee.aj), new bt(this));
        builder.setNegativeButton((CharSequence) this.a.a.get(ee.ai), new bu(this));
        this.a.c = builder.show();
    }
}
