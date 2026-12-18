package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzte extends zzoe {
    private final /* synthetic */ zzst zzbnw;

    zzte(zzst zzstVar) {
        this.zzbnw = zzstVar;
    }

    @Override // com.google.android.gms.internal.ads.zzod
    public final void zza(zzoa zzoaVar) throws RemoteException {
        this.zzbnw.zzxo.add(new zztf(this, zzoaVar));
    }
}
