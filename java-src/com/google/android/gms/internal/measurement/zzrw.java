package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzrw {
    private final String version;
    private final List<zzry> zzbol;
    private final Map<String, List<zzru>> zzbom;
    private final int zzph;

    private zzrw(List<zzry> list, Map<String, List<zzru>> map, String str, int i) {
        this.zzbol = Collections.unmodifiableList(list);
        this.zzbom = Collections.unmodifiableMap(map);
        this.version = str;
        this.zzph = i;
    }

    public static zzrx zzsr() {
        return new zzrx();
    }

    public final List<zzry> zzrw() {
        return this.zzbol;
    }

    public final String getVersion() {
        return this.version;
    }

    public final Map<String, List<zzru>> zzss() {
        return this.zzbom;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzbol);
        String strValueOf2 = String.valueOf(this.zzbom);
        return new StringBuilder(String.valueOf(strValueOf).length() + 17 + String.valueOf(strValueOf2).length()).append("Rules: ").append(strValueOf).append("  Macros: ").append(strValueOf2).toString();
    }
}
