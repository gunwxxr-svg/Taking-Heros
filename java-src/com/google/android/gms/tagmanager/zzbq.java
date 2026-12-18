package com.google.android.gms.tagmanager;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzbq {
    private final Set<String> zzbbx;
    private final String zzqn;

    public abstract com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map);

    public abstract boolean zznb();

    public String zzok() {
        return this.zzqn;
    }

    public zzbq(String str, String... strArr) {
        this.zzqn = str;
        this.zzbbx = new HashSet(strArr.length);
        for (String str2 : strArr) {
            this.zzbbx.add(str2);
        }
    }

    public Set<String> zzol() {
        return this.zzbbx;
    }

    final boolean zza(Set<String> set) {
        return set.containsAll(this.zzbbx);
    }
}
