package com.applovin.impl.sdk;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
class fj implements ThreadFactory {
    final /* synthetic */ fh a;
    private final String b;

    public fj(fh fhVar, String str) {
        this.a = fhVar;
        this.b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "AppLovinSdk:" + this.b + ":" + gh.a(this.a.b.getSdkKey()));
        thread.setDaemon(true);
        thread.setPriority(10);
        thread.setUncaughtExceptionHandler(new fk(this));
        return thread;
    }
}
