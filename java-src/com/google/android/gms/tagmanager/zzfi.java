package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.measurement.zzru;
import com.google.android.gms.internal.measurement.zzry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzfi {
    private zzru zzbfl;
    private final Set<zzry> zzbex = new HashSet();
    private final Map<zzry, List<zzru>> zzbfh = new HashMap();
    private final Map<zzry, List<String>> zzbfj = new HashMap();
    private final Map<zzry, List<zzru>> zzbfi = new HashMap();
    private final Map<zzry, List<String>> zzbfk = new HashMap();

    public final Set<zzry> zzpn() {
        return this.zzbex;
    }

    public final void zza(zzry zzryVar) {
        this.zzbex.add(zzryVar);
    }

    public final Map<zzry, List<zzru>> zzpo() {
        return this.zzbfh;
    }

    public final Map<zzry, List<String>> zzpp() {
        return this.zzbfj;
    }

    public final Map<zzry, List<String>> zzpq() {
        return this.zzbfk;
    }

    public final void zza(zzry zzryVar, zzru zzruVar) {
        List<zzru> arrayList = this.zzbfh.get(zzryVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.zzbfh.put(zzryVar, arrayList);
        }
        arrayList.add(zzruVar);
    }

    public final void zza(zzry zzryVar, String str) {
        List<String> arrayList = this.zzbfj.get(zzryVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.zzbfj.put(zzryVar, arrayList);
        }
        arrayList.add(str);
    }

    public final Map<zzry, List<zzru>> zzpr() {
        return this.zzbfi;
    }

    public final void zzb(zzry zzryVar, zzru zzruVar) {
        List<zzru> arrayList = this.zzbfi.get(zzryVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.zzbfi.put(zzryVar, arrayList);
        }
        arrayList.add(zzruVar);
    }

    public final void zzb(zzry zzryVar, String str) {
        List<String> arrayList = this.zzbfk.get(zzryVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.zzbfk.put(zzryVar, arrayList);
        }
        arrayList.add(str);
    }

    public final zzru zzps() {
        return this.zzbfl;
    }

    public final void zzb(zzru zzruVar) {
        this.zzbfl = zzruVar;
    }
}
