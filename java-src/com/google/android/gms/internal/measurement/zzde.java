package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
final class zzde extends zzat implements zzbw<zzdf> {
    private final zzdf zzach;

    public zzde(zzaw zzawVar) {
        super(zzawVar);
        this.zzach = new zzdf();
    }

    @Override // com.google.android.gms.internal.measurement.zzbw
    public final void zzb(String str, String str2) {
        this.zzach.zzaco.put(str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzbw
    public final void zzc(String str, String str2) {
        if ("ga_trackingId".equals(str)) {
            this.zzach.zzaci = str2;
            return;
        }
        if ("ga_sampleFrequency".equals(str)) {
            try {
                this.zzach.zzacj = Double.parseDouble(str2);
                return;
            } catch (NumberFormatException e) {
                zzc("Error parsing ga_sampleFrequency value", str2, e);
                return;
            }
        }
        zzd("string configuration name not recognized", str);
    }

    @Override // com.google.android.gms.internal.measurement.zzbw
    public final void zza(String str, boolean z) {
        if ("ga_autoActivityTracking".equals(str)) {
            this.zzach.zzacl = z ? 1 : 0;
            return;
        }
        if ("ga_anonymizeIp".equals(str)) {
            this.zzach.zzacm = z ? 1 : 0;
        } else if ("ga_reportUncaughtExceptions".equals(str)) {
            this.zzach.zzacn = z ? 1 : 0;
        } else {
            zzd("bool configuration name not recognized", str);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzbw
    public final void zzb(String str, int i) {
        if ("ga_sessionTimeout".equals(str)) {
            this.zzach.zzack = i;
        } else {
            zzd("int configuration name not recognized", str);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzbw
    public final /* synthetic */ zzbu zzdv() {
        return this.zzach;
    }
}
