package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class zzbp implements Callable<String> {
    private final /* synthetic */ zzbo zzye;

    zzbp(zzbo zzboVar) {
        this.zzye = zzboVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.zzye.zzdt();
    }
}
