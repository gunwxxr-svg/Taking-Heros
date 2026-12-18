package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzxh implements zzwr {
    private final int flags;
    private final String info;
    private final Object[] zzcba;
    private final zzwt zzcbd;

    zzxh(zzwt zzwtVar, String str, Object[] objArr) {
        this.zzcbd = zzwtVar;
        this.info = str;
        this.zzcba = objArr;
        int i = 1;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.flags = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            int i4 = i + 1;
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 55296) {
                this.flags = (cCharAt2 << i3) | i2;
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i = i4;
            }
        }
    }

    final String zzxp() {
        return this.info;
    }

    final Object[] zzxq() {
        return this.zzcba;
    }

    @Override // com.google.android.gms.internal.measurement.zzwr
    public final zzwt zzxi() {
        return this.zzcbd;
    }

    @Override // com.google.android.gms.internal.measurement.zzwr
    public final int zzxg() {
        return (this.flags & 1) == 1 ? zzvm.zze.zzbzb : zzvm.zze.zzbzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzwr
    public final boolean zzxh() {
        return (this.flags & 2) == 2;
    }
}
