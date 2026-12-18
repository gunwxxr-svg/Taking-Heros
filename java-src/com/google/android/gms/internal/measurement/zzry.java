package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzry {
    private final List<zzru> zzbop;
    private final List<zzru> zzboq;
    private final List<zzru> zzbor;
    private final List<zzru> zzbos;
    private final List<zzru> zzbpv;
    private final List<zzru> zzbpw;
    private final List<String> zzbpx;
    private final List<String> zzbpy;
    private final List<String> zzbpz;
    private final List<String> zzbqa;

    private zzry(List<zzru> list, List<zzru> list2, List<zzru> list3, List<zzru> list4, List<zzru> list5, List<zzru> list6, List<String> list7, List<String> list8, List<String> list9, List<String> list10) {
        this.zzbop = Collections.unmodifiableList(list);
        this.zzboq = Collections.unmodifiableList(list2);
        this.zzbor = Collections.unmodifiableList(list3);
        this.zzbos = Collections.unmodifiableList(list4);
        this.zzbpv = Collections.unmodifiableList(list5);
        this.zzbpw = Collections.unmodifiableList(list6);
        this.zzbpx = Collections.unmodifiableList(list7);
        this.zzbpy = Collections.unmodifiableList(list8);
        this.zzbpz = Collections.unmodifiableList(list9);
        this.zzbqa = Collections.unmodifiableList(list10);
    }

    public final List<zzru> zzsa() {
        return this.zzbop;
    }

    public final List<zzru> zzsb() {
        return this.zzboq;
    }

    public final List<zzru> zzsc() {
        return this.zzbor;
    }

    public final List<zzru> zzsd() {
        return this.zzbos;
    }

    public final List<zzru> zzsu() {
        return this.zzbpv;
    }

    public final List<zzru> zzsv() {
        return this.zzbpw;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzbop);
        String strValueOf2 = String.valueOf(this.zzboq);
        String strValueOf3 = String.valueOf(this.zzbor);
        String strValueOf4 = String.valueOf(this.zzbos);
        String strValueOf5 = String.valueOf(this.zzbpv);
        String strValueOf6 = String.valueOf(this.zzbpw);
        return new StringBuilder(String.valueOf(strValueOf).length() + 102 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length()).append("Positive predicates: ").append(strValueOf).append("  Negative predicates: ").append(strValueOf2).append("  Add tags: ").append(strValueOf3).append("  Remove tags: ").append(strValueOf4).append("  Add macros: ").append(strValueOf5).append("  Remove macros: ").append(strValueOf6).toString();
    }
}
