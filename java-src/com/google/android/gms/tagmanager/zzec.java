package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzec implements zzfw {
    private final /* synthetic */ zzeb zzbdl;

    zzec(zzeb zzebVar) {
        this.zzbdl = zzebVar;
    }

    @Override // com.google.android.gms.tagmanager.zzfw
    public final void zza(zzbw zzbwVar) {
        this.zzbdl.zze(zzbwVar.zzom());
    }

    @Override // com.google.android.gms.tagmanager.zzfw
    public final void zzb(zzbw zzbwVar) {
        this.zzbdl.zze(zzbwVar.zzom());
        zzdi.v(new StringBuilder(57).append("Permanent failure dispatching hitId: ").append(zzbwVar.zzom()).toString());
    }

    @Override // com.google.android.gms.tagmanager.zzfw
    public final void zzc(zzbw zzbwVar) {
        long jZzon = zzbwVar.zzon();
        if (jZzon == 0) {
            this.zzbdl.zze(zzbwVar.zzom(), this.zzbdl.zzrz.currentTimeMillis());
        } else {
            if (jZzon + 14400000 >= this.zzbdl.zzrz.currentTimeMillis()) {
                return;
            }
            this.zzbdl.zze(zzbwVar.zzom());
            zzdi.v(new StringBuilder(47).append("Giving up on failed hitId: ").append(zzbwVar.zzom()).toString());
        }
    }
}
