package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzak extends zzfz {
    private static final String ID = com.google.android.gms.internal.measurement.zza.CONTAINS.toString();

    public zzak() {
        super(ID);
    }

    @Override // com.google.android.gms.tagmanager.zzfz
    protected final boolean zza(String str, String str2, Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        return str.contains(str2);
    }
}
