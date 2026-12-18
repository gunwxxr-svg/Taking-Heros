package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends zzza<zzp> {
    private static volatile zzp[] zzqi;
    public int type = 1;
    public String string = "";
    public zzp[] zzqj = zzk();
    public zzp[] zzqk = zzk();
    public zzp[] zzql = zzk();
    public String zzqm = "";
    public String zzqn = "";
    public long zzqo = 0;
    public boolean zzqp = false;
    public zzp[] zzqq = zzk();
    public int[] zzqr = zzzj.zzcax;
    public boolean zzqs = false;

    private static int zzc(int i) {
        if (i <= 0 || i > 17) {
            throw new IllegalArgumentException(new StringBuilder(40).append(i).append(" is not a valid enum Escaping").toString());
        }
        return i;
    }

    public static zzp[] zzk() {
        if (zzqi == null) {
            synchronized (zzze.zzcfl) {
                if (zzqi == null) {
                    zzqi = new zzp[0];
                }
            }
        }
        return zzqi;
    }

    public zzp() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzp)) {
            return false;
        }
        zzp zzpVar = (zzp) obj;
        if (this.type != zzpVar.type) {
            return false;
        }
        if (this.string == null) {
            if (zzpVar.string != null) {
                return false;
            }
        } else if (!this.string.equals(zzpVar.string)) {
            return false;
        }
        if (zzze.equals(this.zzqj, zzpVar.zzqj) && zzze.equals(this.zzqk, zzpVar.zzqk) && zzze.equals(this.zzql, zzpVar.zzql)) {
            if (this.zzqm == null) {
                if (zzpVar.zzqm != null) {
                    return false;
                }
            } else if (!this.zzqm.equals(zzpVar.zzqm)) {
                return false;
            }
            if (this.zzqn == null) {
                if (zzpVar.zzqn != null) {
                    return false;
                }
            } else if (!this.zzqn.equals(zzpVar.zzqn)) {
                return false;
            }
            if (this.zzqo == zzpVar.zzqo && this.zzqp == zzpVar.zzqp && zzze.equals(this.zzqq, zzpVar.zzqq) && zzze.equals(this.zzqr, zzpVar.zzqr) && this.zzqs == zzpVar.zzqs) {
                if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                    return zzpVar.zzcfc == null || zzpVar.zzcfc.isEmpty();
                }
                return this.zzcfc.equals(zzpVar.zzcfc);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((((((this.zzqp ? 1231 : 1237) + (((((this.zzqn == null ? 0 : this.zzqn.hashCode()) + (((this.zzqm == null ? 0 : this.zzqm.hashCode()) + (((((((((this.string == null ? 0 : this.string.hashCode()) + ((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.type) * 31)) * 31) + zzze.hashCode(this.zzqj)) * 31) + zzze.hashCode(this.zzqk)) * 31) + zzze.hashCode(this.zzql)) * 31)) * 31)) * 31) + ((int) (this.zzqo ^ (this.zzqo >>> 32)))) * 31)) * 31) + zzze.hashCode(this.zzqq)) * 31) + zzze.hashCode(this.zzqr)) * 31) + (this.zzqs ? 1231 : 1237)) * 31;
        if (this.zzcfc != null && !this.zzcfc.isEmpty()) {
            iHashCode = this.zzcfc.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        zzyyVar.zzd(1, this.type);
        if (this.string != null && !this.string.equals("")) {
            zzyyVar.zzb(2, this.string);
        }
        if (this.zzqj != null && this.zzqj.length > 0) {
            for (int i = 0; i < this.zzqj.length; i++) {
                zzp zzpVar = this.zzqj[i];
                if (zzpVar != null) {
                    zzyyVar.zza(3, zzpVar);
                }
            }
        }
        if (this.zzqk != null && this.zzqk.length > 0) {
            for (int i2 = 0; i2 < this.zzqk.length; i2++) {
                zzp zzpVar2 = this.zzqk[i2];
                if (zzpVar2 != null) {
                    zzyyVar.zza(4, zzpVar2);
                }
            }
        }
        if (this.zzql != null && this.zzql.length > 0) {
            for (int i3 = 0; i3 < this.zzql.length; i3++) {
                zzp zzpVar3 = this.zzql[i3];
                if (zzpVar3 != null) {
                    zzyyVar.zza(5, zzpVar3);
                }
            }
        }
        if (this.zzqm != null && !this.zzqm.equals("")) {
            zzyyVar.zzb(6, this.zzqm);
        }
        if (this.zzqn != null && !this.zzqn.equals("")) {
            zzyyVar.zzb(7, this.zzqn);
        }
        if (this.zzqo != 0) {
            zzyyVar.zzi(8, this.zzqo);
        }
        if (this.zzqs) {
            zzyyVar.zzb(9, this.zzqs);
        }
        if (this.zzqr != null && this.zzqr.length > 0) {
            for (int i4 = 0; i4 < this.zzqr.length; i4++) {
                zzyyVar.zzd(10, this.zzqr[i4]);
            }
        }
        if (this.zzqq != null && this.zzqq.length > 0) {
            for (int i5 = 0; i5 < this.zzqq.length; i5++) {
                zzp zzpVar4 = this.zzqq[i5];
                if (zzpVar4 != null) {
                    zzyyVar.zza(11, zzpVar4);
                }
            }
        }
        if (this.zzqp) {
            zzyyVar.zzb(12, this.zzqp);
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzf = super.zzf() + zzyy.zzh(1, this.type);
        if (this.string != null && !this.string.equals("")) {
            iZzf += zzyy.zzc(2, this.string);
        }
        if (this.zzqj != null && this.zzqj.length > 0) {
            int iZzb = iZzf;
            for (int i = 0; i < this.zzqj.length; i++) {
                zzp zzpVar = this.zzqj[i];
                if (zzpVar != null) {
                    iZzb += zzyy.zzb(3, zzpVar);
                }
            }
            iZzf = iZzb;
        }
        if (this.zzqk != null && this.zzqk.length > 0) {
            int iZzb2 = iZzf;
            for (int i2 = 0; i2 < this.zzqk.length; i2++) {
                zzp zzpVar2 = this.zzqk[i2];
                if (zzpVar2 != null) {
                    iZzb2 += zzyy.zzb(4, zzpVar2);
                }
            }
            iZzf = iZzb2;
        }
        if (this.zzql != null && this.zzql.length > 0) {
            int iZzb3 = iZzf;
            for (int i3 = 0; i3 < this.zzql.length; i3++) {
                zzp zzpVar3 = this.zzql[i3];
                if (zzpVar3 != null) {
                    iZzb3 += zzyy.zzb(5, zzpVar3);
                }
            }
            iZzf = iZzb3;
        }
        if (this.zzqm != null && !this.zzqm.equals("")) {
            iZzf += zzyy.zzc(6, this.zzqm);
        }
        if (this.zzqn != null && !this.zzqn.equals("")) {
            iZzf += zzyy.zzc(7, this.zzqn);
        }
        if (this.zzqo != 0) {
            iZzf += zzyy.zzd(8, this.zzqo);
        }
        if (this.zzqs) {
            iZzf += zzyy.zzbb(9) + 1;
        }
        if (this.zzqr != null && this.zzqr.length > 0) {
            int iZzbc = 0;
            for (int i4 = 0; i4 < this.zzqr.length; i4++) {
                iZzbc += zzyy.zzbc(this.zzqr[i4]);
            }
            iZzf = iZzf + iZzbc + (this.zzqr.length * 1);
        }
        if (this.zzqq != null && this.zzqq.length > 0) {
            for (int i5 = 0; i5 < this.zzqq.length; i5++) {
                zzp zzpVar4 = this.zzqq[i5];
                if (zzpVar4 != null) {
                    iZzf += zzyy.zzb(11, zzpVar4);
                }
            }
        }
        if (this.zzqp) {
            return iZzf + zzyy.zzbb(12) + 1;
        }
        return iZzf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzzg
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzp zza(zzyx zzyxVar) throws IOException {
        while (true) {
            int iZzug = zzyxVar.zzug();
            switch (iZzug) {
                case 0:
                    break;
                case 8:
                    int position = zzyxVar.getPosition();
                    try {
                        int iZzuy = zzyxVar.zzuy();
                        if (iZzuy <= 0 || iZzuy > 8) {
                            throw new IllegalArgumentException(new StringBuilder(36).append(iZzuy).append(" is not a valid enum Type").toString());
                        }
                        this.type = iZzuy;
                    } catch (IllegalArgumentException e) {
                        zzyxVar.zzby(position);
                        zza(zzyxVar, iZzug);
                    }
                    break;
                case 18:
                    this.string = zzyxVar.readString();
                    break;
                case 26:
                    int iZzb = zzzj.zzb(zzyxVar, 26);
                    int length = this.zzqj == null ? 0 : this.zzqj.length;
                    zzp[] zzpVarArr = new zzp[iZzb + length];
                    if (length != 0) {
                        System.arraycopy(this.zzqj, 0, zzpVarArr, 0, length);
                    }
                    while (length < zzpVarArr.length - 1) {
                        zzpVarArr[length] = new zzp();
                        zzyxVar.zza(zzpVarArr[length]);
                        zzyxVar.zzug();
                        length++;
                    }
                    zzpVarArr[length] = new zzp();
                    zzyxVar.zza(zzpVarArr[length]);
                    this.zzqj = zzpVarArr;
                    break;
                case 34:
                    int iZzb2 = zzzj.zzb(zzyxVar, 34);
                    int length2 = this.zzqk == null ? 0 : this.zzqk.length;
                    zzp[] zzpVarArr2 = new zzp[iZzb2 + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.zzqk, 0, zzpVarArr2, 0, length2);
                    }
                    while (length2 < zzpVarArr2.length - 1) {
                        zzpVarArr2[length2] = new zzp();
                        zzyxVar.zza(zzpVarArr2[length2]);
                        zzyxVar.zzug();
                        length2++;
                    }
                    zzpVarArr2[length2] = new zzp();
                    zzyxVar.zza(zzpVarArr2[length2]);
                    this.zzqk = zzpVarArr2;
                    break;
                case 42:
                    int iZzb3 = zzzj.zzb(zzyxVar, 42);
                    int length3 = this.zzql == null ? 0 : this.zzql.length;
                    zzp[] zzpVarArr3 = new zzp[iZzb3 + length3];
                    if (length3 != 0) {
                        System.arraycopy(this.zzql, 0, zzpVarArr3, 0, length3);
                    }
                    while (length3 < zzpVarArr3.length - 1) {
                        zzpVarArr3[length3] = new zzp();
                        zzyxVar.zza(zzpVarArr3[length3]);
                        zzyxVar.zzug();
                        length3++;
                    }
                    zzpVarArr3[length3] = new zzp();
                    zzyxVar.zza(zzpVarArr3[length3]);
                    this.zzql = zzpVarArr3;
                    break;
                case 50:
                    this.zzqm = zzyxVar.readString();
                    break;
                case 58:
                    this.zzqn = zzyxVar.readString();
                    break;
                case 64:
                    this.zzqo = zzyxVar.zzuz();
                    break;
                case 72:
                    this.zzqs = zzyxVar.zzum();
                    break;
                case 80:
                    int iZzb4 = zzzj.zzb(zzyxVar, 80);
                    int[] iArr = new int[iZzb4];
                    int i = 0;
                    for (int i2 = 0; i2 < iZzb4; i2++) {
                        if (i2 != 0) {
                            zzyxVar.zzug();
                        }
                        int position2 = zzyxVar.getPosition();
                        try {
                            iArr[i] = zzc(zzyxVar.zzuy());
                            i++;
                        } catch (IllegalArgumentException e2) {
                            zzyxVar.zzby(position2);
                            zza(zzyxVar, iZzug);
                        }
                    }
                    if (i != 0) {
                        int length4 = this.zzqr == null ? 0 : this.zzqr.length;
                        if (length4 == 0 && i == iArr.length) {
                            this.zzqr = iArr;
                        } else {
                            int[] iArr2 = new int[length4 + i];
                            if (length4 != 0) {
                                System.arraycopy(this.zzqr, 0, iArr2, 0, length4);
                            }
                            System.arraycopy(iArr, 0, iArr2, length4, i);
                            this.zzqr = iArr2;
                        }
                    }
                    break;
                case 82:
                    int iZzaq = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position3 = zzyxVar.getPosition();
                    int i3 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        try {
                            zzc(zzyxVar.zzuy());
                            i3++;
                        } catch (IllegalArgumentException e3) {
                        }
                    }
                    if (i3 != 0) {
                        zzyxVar.zzby(position3);
                        int length5 = this.zzqr == null ? 0 : this.zzqr.length;
                        int[] iArr3 = new int[i3 + length5];
                        if (length5 != 0) {
                            System.arraycopy(this.zzqr, 0, iArr3, 0, length5);
                        }
                        while (zzyxVar.zzyr() > 0) {
                            int position4 = zzyxVar.getPosition();
                            try {
                                iArr3[length5] = zzc(zzyxVar.zzuy());
                                length5++;
                            } catch (IllegalArgumentException e4) {
                                zzyxVar.zzby(position4);
                                zza(zzyxVar, 80);
                            }
                        }
                        this.zzqr = iArr3;
                    }
                    zzyxVar.zzar(iZzaq);
                    break;
                case 90:
                    int iZzb5 = zzzj.zzb(zzyxVar, 90);
                    int length6 = this.zzqq == null ? 0 : this.zzqq.length;
                    zzp[] zzpVarArr4 = new zzp[iZzb5 + length6];
                    if (length6 != 0) {
                        System.arraycopy(this.zzqq, 0, zzpVarArr4, 0, length6);
                    }
                    while (length6 < zzpVarArr4.length - 1) {
                        zzpVarArr4[length6] = new zzp();
                        zzyxVar.zza(zzpVarArr4[length6]);
                        zzyxVar.zzug();
                        length6++;
                    }
                    zzpVarArr4[length6] = new zzp();
                    zzyxVar.zza(zzpVarArr4[length6]);
                    this.zzqq = zzpVarArr4;
                    break;
                case 96:
                    this.zzqp = zzyxVar.zzum();
                    break;
                default:
                    if (super.zza(zzyxVar, iZzug)) {
                    }
                    break;
            }
        }
        return this;
    }
}
