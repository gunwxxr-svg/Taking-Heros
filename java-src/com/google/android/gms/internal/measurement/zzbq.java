package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class zzbq implements Callable<String> {
    private final /* synthetic */ zzbo zzye;

    zzbq(zzbo zzboVar) {
        this.zzye = zzboVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.zzye.zzdu();
    }
}
