package com.google.android.gms.tagmanager;

import com.ironsource.sdk.constants.Constants;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzee extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.PLATFORM.toString();
    private static final com.google.android.gms.internal.measurement.zzp zzbdo = zzgj.zzj(Constants.JAVASCRIPT_INTERFACE_NAME);

    public zzee() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        return zzbdo;
    }
}
