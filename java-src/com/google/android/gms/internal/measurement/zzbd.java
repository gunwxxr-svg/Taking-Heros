package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzbd implements Runnable {
    private final /* synthetic */ zzcl zzxd;
    private final /* synthetic */ zzbc zzxe;

    zzbd(zzbc zzbcVar, zzcl zzclVar) {
        this.zzxe = zzbcVar;
        this.zzxd = zzclVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzxe.zzxa.isConnected()) {
            return;
        }
        this.zzxe.zzxa.zzr("Connected to service after a timeout");
        this.zzxe.zzxa.zza(this.zzxd);
    }
}
