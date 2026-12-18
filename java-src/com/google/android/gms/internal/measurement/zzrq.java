package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrq extends zzza<zzrq> {
    public long zzbps = 0;
    public zzl zzqg = null;
    public zzo zzbpt = null;

    public zzrq() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzrq)) {
            return false;
        }
        zzrq zzrqVar = (zzrq) obj;
        if (this.zzbps != zzrqVar.zzbps) {
            return false;
        }
        if (this.zzqg == null) {
            if (zzrqVar.zzqg != null) {
                return false;
            }
        } else if (!this.zzqg.equals(zzrqVar.zzqg)) {
            return false;
        }
        if (this.zzbpt == null) {
            if (zzrqVar.zzbpt != null) {
                return false;
            }
        } else if (!this.zzbpt.equals(zzrqVar.zzbpt)) {
            return false;
        }
        if (this.zzcfc == null || this.zzcfc.isEmpty()) {
            return zzrqVar.zzcfc == null || zzrqVar.zzcfc.isEmpty();
        }
        return this.zzcfc.equals(zzrqVar.zzcfc);
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) (this.zzbps ^ (this.zzbps >>> 32)));
        zzl zzlVar = this.zzqg;
        int i = iHashCode2 * 31;
        int iHashCode3 = zzlVar == null ? 0 : zzlVar.hashCode();
        zzo zzoVar = this.zzbpt;
        int iHashCode4 = ((zzoVar == null ? 0 : zzoVar.hashCode()) + ((iHashCode3 + i) * 31)) * 31;
        if (this.zzcfc != null && !this.zzcfc.isEmpty()) {
            iHashCode = this.zzcfc.hashCode();
        }
        return iHashCode4 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        zzyyVar.zzi(1, this.zzbps);
        if (this.zzqg != null) {
            zzyyVar.zza(2, this.zzqg);
        }
        if (this.zzbpt != null) {
            zzyyVar.zza(3, this.zzbpt);
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzf = super.zzf() + zzyy.zzd(1, this.zzbps);
        if (this.zzqg != null) {
            iZzf += zzyy.zzb(2, this.zzqg);
        }
        if (this.zzbpt != null) {
            return iZzf + zzyy.zzb(3, this.zzbpt);
        }
        return iZzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzzg
    public final /* synthetic */ zzzg zza(zzyx zzyxVar) throws IOException {
        while (true) {
            int iZzug = zzyxVar.zzug();
            switch (iZzug) {
                case 0:
                    break;
                case 8:
                    this.zzbps = zzyxVar.zzuz();
                    break;
                case 18:
                    if (this.zzqg == null) {
                        this.zzqg = new zzl();
                    }
                    zzyxVar.zza(this.zzqg);
                    break;
                case 26:
                    if (this.zzbpt == null) {
                        this.zzbpt = new zzo();
                    }
                    zzyxVar.zza(this.zzbpt);
                    break;
                default:
                    if (!super.zza(zzyxVar, iZzug)) {
                    }
                    break;
            }
        }
        return this;
    }
}
