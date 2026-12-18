package com.google.android.gms.analytics;

import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class zzj<T extends zzj> {
    private final zzk zzsj;
    protected final zzg zzsk;
    private final List<zzh> zzsl;

    @VisibleForTesting
    protected zzj(zzk zzkVar, Clock clock) {
        Preconditions.checkNotNull(zzkVar);
        this.zzsj = zzkVar;
        this.zzsl = new ArrayList();
        zzg zzgVar = new zzg(this, clock);
        zzgVar.zzab();
        this.zzsk = zzgVar;
    }

    public zzg zzm() {
        zzg zzgVarZzs = this.zzsk.zzs();
        zzd(zzgVarZzs);
        return zzgVarZzs;
    }

    protected void zza(zzg zzgVar) {
    }

    protected final void zzd(zzg zzgVar) {
        Iterator<zzh> it = this.zzsl.iterator();
        while (it.hasNext()) {
            it.next().zza(this, zzgVar);
        }
    }

    protected final zzk zzac() {
        return this.zzsj;
    }
}
