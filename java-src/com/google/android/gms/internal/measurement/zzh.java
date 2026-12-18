package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh extends zzza<zzh> {
    private static volatile zzh[] zzod;
    public int[] zzoe = zzzj.zzcax;
    private int zzof = 0;
    private int name = 0;
    private boolean zzog = false;
    private boolean zzoh = false;

    public static zzh[] zze() {
        if (zzod == null) {
            synchronized (zzze.zzcfl) {
                if (zzod == null) {
                    zzod = new zzh[0];
                }
            }
        }
        return zzod;
    }

    public zzh() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        if (zzze.equals(this.zzoe, zzhVar.zzoe) && this.zzof == zzhVar.zzof && this.name == zzhVar.name && this.zzog == zzhVar.zzog && this.zzoh == zzhVar.zzoh) {
            if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                return zzhVar.zzcfc == null || zzhVar.zzcfc.isEmpty();
            }
            return this.zzcfc.equals(zzhVar.zzcfc);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzcfc == null || this.zzcfc.isEmpty()) ? 0 : this.zzcfc.hashCode()) + (((((this.zzog ? 1231 : 1237) + ((((((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + zzze.hashCode(this.zzoe)) * 31) + this.zzof) * 31) + this.name) * 31)) * 31) + (this.zzoh ? 1231 : 1237)) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.zzoh) {
            zzyyVar.zzb(1, this.zzoh);
        }
        zzyyVar.zzd(2, this.zzof);
        if (this.zzoe != null && this.zzoe.length > 0) {
            for (int i = 0; i < this.zzoe.length; i++) {
                zzyyVar.zzd(3, this.zzoe[i]);
            }
        }
        if (this.name != 0) {
            zzyyVar.zzd(4, this.name);
        }
        if (this.zzog) {
            zzyyVar.zzb(6, this.zzog);
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzh;
        int i;
        int iZzbc = 0;
        int iZzf = super.zzf();
        if (this.zzoh) {
            iZzf += zzyy.zzbb(1) + 1;
        }
        int iZzh2 = iZzf + zzyy.zzh(2, this.zzof);
        if (this.zzoe == null || this.zzoe.length <= 0) {
            iZzh = iZzh2;
        } else {
            int i2 = 0;
            while (true) {
                i = iZzbc;
                if (i2 >= this.zzoe.length) {
                    break;
                }
                iZzbc = zzyy.zzbc(this.zzoe[i2]) + i;
                i2++;
            }
            iZzh = iZzh2 + i + (this.zzoe.length * 1);
        }
        if (this.name != 0) {
            iZzh += zzyy.zzh(4, this.name);
        }
        if (this.zzog) {
            return iZzh + zzyy.zzbb(6) + 1;
        }
        return iZzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzzg
    public final /* synthetic */ zzzg zza(zzyx zzyxVar) throws IOException {
        while (true) {
            int iZzug = zzyxVar.zzug();
            switch (iZzug) {
                case 0:
                    break;
                case 8:
                    this.zzoh = zzyxVar.zzum();
                    break;
                case 16:
                    this.zzof = zzyxVar.zzuy();
                    break;
                case 24:
                    int iZzb = zzzj.zzb(zzyxVar, 24);
                    int length = this.zzoe == null ? 0 : this.zzoe.length;
                    int[] iArr = new int[iZzb + length];
                    if (length != 0) {
                        System.arraycopy(this.zzoe, 0, iArr, 0, length);
                    }
                    while (length < iArr.length - 1) {
                        iArr[length] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length++;
                    }
                    iArr[length] = zzyxVar.zzuy();
                    this.zzoe = iArr;
                    break;
                case 26:
                    int iZzaq = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position = zzyxVar.getPosition();
                    int i = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i++;
                    }
                    zzyxVar.zzby(position);
                    int length2 = this.zzoe == null ? 0 : this.zzoe.length;
                    int[] iArr2 = new int[i + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.zzoe, 0, iArr2, 0, length2);
                    }
                    while (length2 < iArr2.length) {
                        iArr2[length2] = zzyxVar.zzuy();
                        length2++;
                    }
                    this.zzoe = iArr2;
                    zzyxVar.zzar(iZzaq);
                    break;
                case 32:
                    this.name = zzyxVar.zzuy();
                    break;
                case 48:
                    this.zzog = zzyxVar.zzum();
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
