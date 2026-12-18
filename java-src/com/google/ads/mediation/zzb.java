package com.google.ads.mediation;

/* JADX INFO: loaded from: classes4.dex */
final class zzb extends com.google.android.gms.ads.reward.zza {
    private final /* synthetic */ AbstractAdViewAdapter zzhd;

    zzb(AbstractAdViewAdapter abstractAdViewAdapter) {
        this.zzhd = abstractAdViewAdapter;
    }

    @Override // com.google.android.gms.ads.reward.zza
    public final void zzt() {
        if (AbstractAdViewAdapter.zzb(this.zzhd) == null || AbstractAdViewAdapter.zza(this.zzhd) == null) {
            return;
        }
        AbstractAdViewAdapter.zza(this.zzhd).zzc(AbstractAdViewAdapter.zzb(this.zzhd).zzba());
    }
}
