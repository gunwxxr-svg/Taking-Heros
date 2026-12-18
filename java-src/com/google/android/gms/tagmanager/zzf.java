package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzf extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.ADVERTISING_TRACKING_ENABLED.toString();
    private final zza zzayw;

    public zzf(Context context) {
        this(zza.zzn(context));
    }

    @VisibleForTesting
    private zzf(zza zzaVar) {
        super(ID, new String[0]);
        this.zzayw = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        return zzgj.zzj(Boolean.valueOf(!this.zzayw.isLimitAdTrackingEnabled()));
    }
}
