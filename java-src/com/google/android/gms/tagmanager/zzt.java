package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzt extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.CONSTANT.toString();
    private static final String VALUE = com.google.android.gms.internal.measurement.zzb.VALUE.toString();

    public static String zznd() {
        return ID;
    }

    public zzt() {
        super(ID, VALUE);
    }

    public static String zzne() {
        return VALUE;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        return map.get(VALUE);
    }
}
