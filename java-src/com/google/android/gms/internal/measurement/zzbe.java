package com.google.android.gms.internal.measurement;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes4.dex */
final class zzbe implements Runnable {
    private final /* synthetic */ ComponentName val$name;
    private final /* synthetic */ zzbc zzxe;

    zzbe(zzbc zzbcVar, ComponentName componentName) {
        this.zzxe = zzbcVar;
        this.val$name = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzxe.zzxa.onServiceDisconnected(this.val$name);
    }
}
