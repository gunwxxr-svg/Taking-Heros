package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk extends zzza<zzk> {
    private static volatile zzk[] zzor;
    public int key = 0;
    public int value = 0;

    public static zzk[] zzh() {
        if (zzor == null) {
            synchronized (zzze.zzcfl) {
                if (zzor == null) {
                    zzor = new zzk[0];
                }
            }
        }
        return zzor;
    }

    public zzk() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzk)) {
            return false;
        }
        zzk zzkVar = (zzk) obj;
        if (this.key == zzkVar.key && this.value == zzkVar.value) {
            if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                return zzkVar.zzcfc == null || zzkVar.zzcfc.isEmpty();
            }
            return this.zzcfc.equals(zzkVar.zzcfc);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzcfc == null || this.zzcfc.isEmpty()) ? 0 : this.zzcfc.hashCode()) + ((((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.key) * 31) + this.value) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        zzyyVar.zzd(1, this.key);
        zzyyVar.zzd(2, this.value);
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        return super.zzf() + zzyy.zzh(1, this.key) + zzyy.zzh(2, this.value);
    }

    @Override // com.google.android.gms.internal.measurement.zzzg
    public final /* synthetic */ zzzg zza(zzyx zzyxVar) throws IOException {
        while (true) {
            int iZzug = zzyxVar.zzug();
            switch (iZzug) {
                case 0:
                    break;
                case 8:
                    this.key = zzyxVar.zzuy();
                    break;
                case 16:
                    this.value = zzyxVar.zzuy();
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
