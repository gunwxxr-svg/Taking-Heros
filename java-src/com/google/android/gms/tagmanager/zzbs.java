package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbs extends zzdy {
    private static final String ID = com.google.android.gms.internal.measurement.zza.GREATER_EQUALS.toString();

    public zzbs() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzdy
    protected final boolean zza(zzgi zzgiVar, zzgi zzgiVar2, Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        return zzgiVar.compareTo(zzgiVar2) >= 0;
    }
}
