package com.google.android.gms.tagmanager;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzap implements zzaq {
    private final /* synthetic */ DataLayer zzbax;

    zzap(DataLayer dataLayer) {
        this.zzbax = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzaq
    public final void zzd(List<DataLayer.zza> list) {
        for (DataLayer.zza zzaVar : list) {
            this.zzbax.zzh(DataLayer.zzk(zzaVar.mKey, zzaVar.mValue));
        }
        this.zzbax.zzbaw.countDown();
    }
}
