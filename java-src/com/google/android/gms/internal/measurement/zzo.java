package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo extends zzza<zzo> {
    public zzn[] zzqf = zzn.zzj();
    public zzl zzqg = null;
    public String zzqh = "";

    public zzo() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzo)) {
            return false;
        }
        zzo zzoVar = (zzo) obj;
        if (!zzze.equals(this.zzqf, zzoVar.zzqf)) {
            return false;
        }
        if (this.zzqg == null) {
            if (zzoVar.zzqg != null) {
                return false;
            }
        } else if (!this.zzqg.equals(zzoVar.zzqg)) {
            return false;
        }
        if (this.zzqh == null) {
            if (zzoVar.zzqh != null) {
                return false;
            }
        } else if (!this.zzqh.equals(zzoVar.zzqh)) {
            return false;
        }
        if (this.zzcfc == null || this.zzcfc.isEmpty()) {
            return zzoVar.zzcfc == null || zzoVar.zzcfc.isEmpty();
        }
        return this.zzcfc.equals(zzoVar.zzcfc);
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + zzze.hashCode(this.zzqf);
        zzl zzlVar = this.zzqg;
        int iHashCode3 = ((this.zzqh == null ? 0 : this.zzqh.hashCode()) + (((zzlVar == null ? 0 : zzlVar.hashCode()) + (iHashCode2 * 31)) * 31)) * 31;
        if (this.zzcfc != null && !this.zzcfc.isEmpty()) {
            iHashCode = this.zzcfc.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.zzqf != null && this.zzqf.length > 0) {
            for (int i = 0; i < this.zzqf.length; i++) {
                zzn zznVar = this.zzqf[i];
                if (zznVar != null) {
                    zzyyVar.zza(1, zznVar);
                }
            }
        }
        if (this.zzqg != null) {
            zzyyVar.zza(2, this.zzqg);
        }
        if (this.zzqh != null && !this.zzqh.equals("")) {
            zzyyVar.zzb(3, this.zzqh);
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzf = super.zzf();
        if (this.zzqf != null && this.zzqf.length > 0) {
            for (int i = 0; i < this.zzqf.length; i++) {
                zzn zznVar = this.zzqf[i];
                if (zznVar != null) {
                    iZzf += zzyy.zzb(1, zznVar);
                }
            }
        }
        if (this.zzqg != null) {
            iZzf += zzyy.zzb(2, this.zzqg);
        }
        if (this.zzqh != null && !this.zzqh.equals("")) {
            return iZzf + zzyy.zzc(3, this.zzqh);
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
                case 10:
                    int iZzb = zzzj.zzb(zzyxVar, 10);
                    int length = this.zzqf == null ? 0 : this.zzqf.length;
                    zzn[] zznVarArr = new zzn[iZzb + length];
                    if (length != 0) {
                        System.arraycopy(this.zzqf, 0, zznVarArr, 0, length);
                    }
                    while (length < zznVarArr.length - 1) {
                        zznVarArr[length] = new zzn();
                        zzyxVar.zza(zznVarArr[length]);
                        zzyxVar.zzug();
                        length++;
                    }
                    zznVarArr[length] = new zzn();
                    zzyxVar.zza(zznVarArr[length]);
                    this.zzqf = zznVarArr;
                    break;
                case 18:
                    if (this.zzqg == null) {
                        this.zzqg = new zzl();
                    }
                    zzyxVar.zza(this.zzqg);
                    break;
                case 26:
                    this.zzqh = zzyxVar.readString();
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
