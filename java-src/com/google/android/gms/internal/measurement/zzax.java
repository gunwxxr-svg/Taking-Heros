package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzax implements Thread.UncaughtExceptionHandler {
    private final /* synthetic */ zzaw zzwp;

    zzax(zzaw zzawVar) {
        this.zzwp = zzawVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        zzcp zzcpVarZzcn = this.zzwp.zzcn();
        if (zzcpVarZzcn != null) {
            zzcpVarZzcn.zze("Job execution failed", th);
        }
    }
}
