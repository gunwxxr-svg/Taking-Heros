package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zztf implements zzts {
    private final /* synthetic */ zzoa zzbnz;

    zztf(zzte zzteVar, zzoa zzoaVar) {
        this.zzbnz = zzoaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzts
    public final void zzb(zztt zzttVar) throws RemoteException {
        if (zzttVar.zzbof != null) {
            zzttVar.zzbof.zza(this.zzbnz);
        }
    }
}
