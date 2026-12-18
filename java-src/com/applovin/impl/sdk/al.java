package com.applovin.impl.sdk;

import android.webkit.WebView;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
class al implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ CountDownLatch b;
    final /* synthetic */ ak c;

    al(ak akVar, AtomicReference atomicReference, CountDownLatch countDownLatch) {
        this.c = akVar;
        this.a = atomicReference;
        this.b = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.set(new WebView(this.c.d).getSettings().getUserAgentString());
        } catch (Throwable th) {
            this.c.c.e("DataCollector", "Unable to collect user agent string", th);
        } finally {
            this.b.countDown();
        }
    }
}
