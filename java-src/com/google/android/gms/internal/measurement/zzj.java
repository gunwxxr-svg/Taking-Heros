package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj extends zzza<zzj> {
    public zzp[] zzoo = zzp.zzk();
    public zzp[] zzop = zzp.zzk();
    public zzi[] zzoq = zzi.zzg();

    public zzj() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzj)) {
            return false;
        }
        zzj zzjVar = (zzj) obj;
        if (zzze.equals(this.zzoo, zzjVar.zzoo) && zzze.equals(this.zzop, zzjVar.zzop) && zzze.equals(this.zzoq, zzjVar.zzoq)) {
            if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                return zzjVar.zzcfc == null || zzjVar.zzcfc.isEmpty();
            }
            return this.zzcfc.equals(zzjVar.zzcfc);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzcfc == null || this.zzcfc.isEmpty()) ? 0 : this.zzcfc.hashCode()) + ((((((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + zzze.hashCode(this.zzoo)) * 31) + zzze.hashCode(this.zzop)) * 31) + zzze.hashCode(this.zzoq)) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.zzoo != null && this.zzoo.length > 0) {
            for (int i = 0; i < this.zzoo.length; i++) {
                zzp zzpVar = this.zzoo[i];
                if (zzpVar != null) {
                    zzyyVar.zza(1, zzpVar);
                }
            }
        }
        if (this.zzop != null && this.zzop.length > 0) {
            for (int i2 = 0; i2 < this.zzop.length; i2++) {
                zzp zzpVar2 = this.zzop[i2];
                if (zzpVar2 != null) {
                    zzyyVar.zza(2, zzpVar2);
                }
            }
        }
        if (this.zzoq != null && this.zzoq.length > 0) {
            for (int i3 = 0; i3 < this.zzoq.length; i3++) {
                zzi zziVar = this.zzoq[i3];
                if (zziVar != null) {
                    zzyyVar.zza(3, zziVar);
                }
            }
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzf = super.zzf();
        if (this.zzoo != null && this.zzoo.length > 0) {
            for (int i = 0; i < this.zzoo.length; i++) {
                zzp zzpVar = this.zzoo[i];
                if (zzpVar != null) {
                    iZzf += zzyy.zzb(1, zzpVar);
                }
            }
        }
        if (this.zzop != null && this.zzop.length > 0) {
            for (int i2 = 0; i2 < this.zzop.length; i2++) {
                zzp zzpVar2 = this.zzop[i2];
                if (zzpVar2 != null) {
                    iZzf += zzyy.zzb(2, zzpVar2);
                }
            }
        }
        if (this.zzoq != null && this.zzoq.length > 0) {
            for (int i3 = 0; i3 < this.zzoq.length; i3++) {
                zzi zziVar = this.zzoq[i3];
                if (zziVar != null) {
                    iZzf += zzyy.zzb(3, zziVar);
                }
            }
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
                    int length = this.zzoo == null ? 0 : this.zzoo.length;
                    zzp[] zzpVarArr = new zzp[iZzb + length];
                    if (length != 0) {
                        System.arraycopy(this.zzoo, 0, zzpVarArr, 0, length);
                    }
                    while (length < zzpVarArr.length - 1) {
                        zzpVarArr[length] = new zzp();
                        zzyxVar.zza(zzpVarArr[length]);
                        zzyxVar.zzug();
                        length++;
                    }
                    zzpVarArr[length] = new zzp();
                    zzyxVar.zza(zzpVarArr[length]);
                    this.zzoo = zzpVarArr;
                    break;
                case 18:
                    int iZzb2 = zzzj.zzb(zzyxVar, 18);
                    int length2 = this.zzop == null ? 0 : this.zzop.length;
                    zzp[] zzpVarArr2 = new zzp[iZzb2 + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.zzop, 0, zzpVarArr2, 0, length2);
                    }
                    while (length2 < zzpVarArr2.length - 1) {
                        zzpVarArr2[length2] = new zzp();
                        zzyxVar.zza(zzpVarArr2[length2]);
                        zzyxVar.zzug();
                        length2++;
                    }
                    zzpVarArr2[length2] = new zzp();
                    zzyxVar.zza(zzpVarArr2[length2]);
                    this.zzop = zzpVarArr2;
                    break;
                case 26:
                    int iZzb3 = zzzj.zzb(zzyxVar, 26);
                    int length3 = this.zzoq == null ? 0 : this.zzoq.length;
                    zzi[] zziVarArr = new zzi[iZzb3 + length3];
                    if (length3 != 0) {
                        System.arraycopy(this.zzoq, 0, zziVarArr, 0, length3);
                    }
                    while (length3 < zziVarArr.length - 1) {
                        zziVarArr[length3] = new zzi();
                        zzyxVar.zza(zziVarArr[length3]);
                        zzyxVar.zzug();
                        length3++;
                    }
                    zziVarArr[length3] = new zzi();
                    zzyxVar.zza(zziVarArr[length3]);
                    this.zzoq = zziVarArr;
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
