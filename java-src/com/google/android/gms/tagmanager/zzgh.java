package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class zzgh extends zzbq {
    public zzgh(String str, String... strArr) {
        super(str, strArr);
    }

    public abstract void zzg(Map<String, com.google.android.gms.internal.measurement.zzp> map);

    @Override // com.google.android.gms.tagmanager.zzbq
    public boolean zznb() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        zzg(map);
        return zzgj.zzqg();
    }
}
