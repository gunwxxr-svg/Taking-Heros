package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi extends zzza<zzi> {
    private static volatile zzi[] zzoi;
    public String zzoj = "";
    public long zzok = 0;
    public long zzol = 2147483647L;
    public boolean zzom = false;
    public long zzon = 0;

    public static zzi[] zzg() {
        if (zzoi == null) {
            synchronized (zzze.zzcfl) {
                if (zzoi == null) {
                    zzoi = new zzi[0];
                }
            }
        }
        return zzoi;
    }

    public zzi() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzi)) {
            return false;
        }
        zzi zziVar = (zzi) obj;
        if (this.zzoj == null) {
            if (zziVar.zzoj != null) {
                return false;
            }
        } else if (!this.zzoj.equals(zziVar.zzoj)) {
            return false;
        }
        if (this.zzok == zziVar.zzok && this.zzol == zziVar.zzol && this.zzom == zziVar.zzom && this.zzon == zziVar.zzon) {
            if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                return zziVar.zzcfc == null || zziVar.zzcfc.isEmpty();
            }
            return this.zzcfc.equals(zziVar.zzcfc);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((this.zzom ? 1231 : 1237) + (((((((this.zzoj == null ? 0 : this.zzoj.hashCode()) + ((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31) + ((int) (this.zzok ^ (this.zzok >>> 32)))) * 31) + ((int) (this.zzol ^ (this.zzol >>> 32)))) * 31)) * 31) + ((int) (this.zzon ^ (this.zzon >>> 32)))) * 31;
        if (this.zzcfc != null && !this.zzcfc.isEmpty()) {
            iHashCode = this.zzcfc.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.zzoj != null && !this.zzoj.equals("")) {
            zzyyVar.zzb(1, this.zzoj);
        }
        if (this.zzok != 0) {
            zzyyVar.zzi(2, this.zzok);
        }
        if (this.zzol != 2147483647L) {
            zzyyVar.zzi(3, this.zzol);
        }
        if (this.zzom) {
            zzyyVar.zzb(4, this.zzom);
        }
        if (this.zzon != 0) {
            zzyyVar.zzi(5, this.zzon);
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzf = super.zzf();
        if (this.zzoj != null && !this.zzoj.equals("")) {
            iZzf += zzyy.zzc(1, this.zzoj);
        }
        if (this.zzok != 0) {
            iZzf += zzyy.zzd(2, this.zzok);
        }
        if (this.zzol != 2147483647L) {
            iZzf += zzyy.zzd(3, this.zzol);
        }
        if (this.zzom) {
            iZzf += zzyy.zzbb(4) + 1;
        }
        if (this.zzon != 0) {
            return iZzf + zzyy.zzd(5, this.zzon);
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
                    this.zzoj = zzyxVar.readString();
                    break;
                case 16:
                    this.zzok = zzyxVar.zzuz();
                    break;
                case 24:
                    this.zzol = zzyxVar.zzuz();
                    break;
                case 32:
                    this.zzom = zzyxVar.zzum();
                    break;
                case 40:
                    this.zzon = zzyxVar.zzuz();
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
