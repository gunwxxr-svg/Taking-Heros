package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn extends zzza<zzn> {
    private static volatile zzn[] zzqc;
    public String name = "";
    private zzp zzqd = null;
    public zzj zzqe = null;

    public static zzn[] zzj() {
        if (zzqc == null) {
            synchronized (zzze.zzcfl) {
                if (zzqc == null) {
                    zzqc = new zzn[0];
                }
            }
        }
        return zzqc;
    }

    public zzn() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzn)) {
            return false;
        }
        zzn zznVar = (zzn) obj;
        if (this.name == null) {
            if (zznVar.name != null) {
                return false;
            }
        } else if (!this.name.equals(zznVar.name)) {
            return false;
        }
        if (this.zzqd == null) {
            if (zznVar.zzqd != null) {
                return false;
            }
        } else if (!this.zzqd.equals(zznVar.zzqd)) {
            return false;
        }
        if (this.zzqe == null) {
            if (zznVar.zzqe != null) {
                return false;
            }
        } else if (!this.zzqe.equals(zznVar.zzqe)) {
            return false;
        }
        if (this.zzcfc == null || this.zzcfc.isEmpty()) {
            return zznVar.zzcfc == null || zznVar.zzcfc.isEmpty();
        }
        return this.zzcfc.equals(zznVar.zzcfc);
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = (this.name == null ? 0 : this.name.hashCode()) + ((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
        zzp zzpVar = this.zzqd;
        int i = iHashCode2 * 31;
        int iHashCode3 = zzpVar == null ? 0 : zzpVar.hashCode();
        zzj zzjVar = this.zzqe;
        int iHashCode4 = ((zzjVar == null ? 0 : zzjVar.hashCode()) + ((iHashCode3 + i) * 31)) * 31;
        if (this.zzcfc != null && !this.zzcfc.isEmpty()) {
            iHashCode = this.zzcfc.hashCode();
        }
        return iHashCode4 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.name != null && !this.name.equals("")) {
            zzyyVar.zzb(1, this.name);
        }
        if (this.zzqd != null) {
            zzyyVar.zza(2, this.zzqd);
        }
        if (this.zzqe != null) {
            zzyyVar.zza(3, this.zzqe);
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzf = super.zzf();
        if (this.name != null && !this.name.equals("")) {
            iZzf += zzyy.zzc(1, this.name);
        }
        if (this.zzqd != null) {
            iZzf += zzyy.zzb(2, this.zzqd);
        }
        if (this.zzqe != null) {
            return iZzf + zzyy.zzb(3, this.zzqe);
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
                    this.name = zzyxVar.readString();
                    break;
                case 18:
                    if (this.zzqd == null) {
                        this.zzqd = new zzp();
                    }
                    zzyxVar.zza(this.zzqd);
                    break;
                case 26:
                    if (this.zzqe == null) {
                        this.zzqe = new zzj();
                    }
                    zzyxVar.zza(this.zzqe);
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
