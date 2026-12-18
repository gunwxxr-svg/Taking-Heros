package com.google.android.gms.analytics;

import android.util.Log;
import java.util.concurrent.FutureTask;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes4.dex */
final class zzm<T> extends FutureTask<T> {
    private final /* synthetic */ zzk.zza zzsu;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzm(zzk.zza zzaVar, Runnable runnable, Object obj) {
        super(runnable, obj);
        this.zzsu = zzaVar;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = zzk.this.zzsr;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        } else if (Log.isLoggable("GAv4", 6)) {
            String strValueOf = String.valueOf(th);
            Log.e("GAv4", new StringBuilder(String.valueOf(strValueOf).length() + 37).append("MeasurementExecutor: job failed with ").append(strValueOf).toString());
        }
        super.setException(th);
    }
}
