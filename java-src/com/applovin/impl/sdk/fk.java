package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes2.dex */
class fk implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ fj a;

    fk(fj fjVar) {
        this.a = fjVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.a.a.c.e("TaskManager", "Caught unhandled exception", th);
    }
}
