package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzcb extends zzau {
    @VisibleForTesting
    zzcb(zzaw zzawVar) {
        super(zzawVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
    }

    public final zzac zzek() {
        zzcl();
        return zzca().zzae();
    }

    public final String zzel() {
        zzcl();
        zzac zzacVarZzek = zzek();
        int i = zzacVarZzek.zzuh;
        return new StringBuilder(23).append(i).append("x").append(zzacVarZzek.zzui).toString();
    }
}
