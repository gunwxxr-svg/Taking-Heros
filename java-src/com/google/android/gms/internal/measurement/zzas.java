package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class zzas implements Callable<Void> {
    private final /* synthetic */ zzal zzvs;

    zzas(zzal zzalVar) {
        this.zzvs = zzalVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Void call() throws Exception {
        this.zzvs.zzvq.zzdl();
        return null;
    }
}
