package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzru {
    private final zzp zzbfg;
    private final Map<String, zzp> zzbon;

    private zzru(Map<String, zzp> map, zzp zzpVar) {
        this.zzbon = map;
        this.zzbfg = zzpVar;
    }

    public static zzrv zzsp() {
        return new zzrv();
    }

    public final void zza(String str, zzp zzpVar) {
        this.zzbon.put(str, zzpVar);
    }

    public final Map<String, zzp> zzry() {
        return Collections.unmodifiableMap(this.zzbon);
    }

    public final zzp zzpm() {
        return this.zzbfg;
    }

    public final String toString() {
        String strValueOf = String.valueOf(Collections.unmodifiableMap(this.zzbon));
        String strValueOf2 = String.valueOf(this.zzbfg);
        return new StringBuilder(String.valueOf(strValueOf).length() + 32 + String.valueOf(strValueOf2).length()).append("Properties: ").append(strValueOf).append(" pushAfterEvaluate: ").append(strValueOf2).toString();
    }
}
