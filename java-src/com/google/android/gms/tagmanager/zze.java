package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zze extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.ADVERTISER_ID.toString();
    private final zza zzayw;

    public zze(Context context) {
        this(zza.zzn(context));
    }

    @VisibleForTesting
    private zze(zza zzaVar) {
        super(ID, new String[0]);
        this.zzayw = zzaVar;
        this.zzayw.zzmv();
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzmv = this.zzayw.zzmv();
        return strZzmv == null ? zzgj.zzqg() : zzgj.zzj(strZzmv);
    }
}
