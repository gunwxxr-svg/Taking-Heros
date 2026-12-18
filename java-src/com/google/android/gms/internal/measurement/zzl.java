package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl extends zzza<zzl> {
    private String[] zzos = zzzj.zzcfv;
    public String[] zzot = zzzj.zzcfv;
    public zzp[] zzou = zzp.zzk();
    public zzk[] zzov = zzk.zzh();
    public zzh[] zzow = zzh.zze();
    public zzh[] zzox = zzh.zze();
    public zzh[] zzoy = zzh.zze();
    public zzm[] zzoz = zzm.zzi();
    private String zzpa = "";
    private String zzpb = "";
    private String zzpc = "0";
    public String version = "";
    private zzc.zza zzpd = null;
    private float zzpe = 0.0f;
    private boolean zzpf = false;
    private String[] zzpg = zzzj.zzcfv;
    public int zzph = 0;

    public zzl() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzl)) {
            return false;
        }
        zzl zzlVar = (zzl) obj;
        if (zzze.equals(this.zzos, zzlVar.zzos) && zzze.equals(this.zzot, zzlVar.zzot) && zzze.equals(this.zzou, zzlVar.zzou) && zzze.equals(this.zzov, zzlVar.zzov) && zzze.equals(this.zzow, zzlVar.zzow) && zzze.equals(this.zzox, zzlVar.zzox) && zzze.equals(this.zzoy, zzlVar.zzoy) && zzze.equals(this.zzoz, zzlVar.zzoz)) {
            if (this.zzpa == null) {
                if (zzlVar.zzpa != null) {
                    return false;
                }
            } else if (!this.zzpa.equals(zzlVar.zzpa)) {
                return false;
            }
            if (this.zzpb == null) {
                if (zzlVar.zzpb != null) {
                    return false;
                }
            } else if (!this.zzpb.equals(zzlVar.zzpb)) {
                return false;
            }
            if (this.zzpc == null) {
                if (zzlVar.zzpc != null) {
                    return false;
                }
            } else if (!this.zzpc.equals(zzlVar.zzpc)) {
                return false;
            }
            if (this.version == null) {
                if (zzlVar.version != null) {
                    return false;
                }
            } else if (!this.version.equals(zzlVar.version)) {
                return false;
            }
            if (this.zzpd == null) {
                if (zzlVar.zzpd != null) {
                    return false;
                }
            } else if (!this.zzpd.equals(zzlVar.zzpd)) {
                return false;
            }
            if (Float.floatToIntBits(this.zzpe) == Float.floatToIntBits(zzlVar.zzpe) && this.zzpf == zzlVar.zzpf && zzze.equals(this.zzpg, zzlVar.zzpg) && this.zzph == zzlVar.zzph) {
                if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                    return zzlVar.zzcfc == null || zzlVar.zzcfc.isEmpty();
                }
                return this.zzcfc.equals(zzlVar.zzcfc);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = (this.version == null ? 0 : this.version.hashCode()) + (((this.zzpc == null ? 0 : this.zzpc.hashCode()) + (((this.zzpb == null ? 0 : this.zzpb.hashCode()) + (((this.zzpa == null ? 0 : this.zzpa.hashCode()) + ((((((((((((((((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + zzze.hashCode(this.zzos)) * 31) + zzze.hashCode(this.zzot)) * 31) + zzze.hashCode(this.zzou)) * 31) + zzze.hashCode(this.zzov)) * 31) + zzze.hashCode(this.zzow)) * 31) + zzze.hashCode(this.zzox)) * 31) + zzze.hashCode(this.zzoy)) * 31) + zzze.hashCode(this.zzoz)) * 31)) * 31)) * 31)) * 31);
        zzc.zza zzaVar = this.zzpd;
        int iHashCode3 = ((((((this.zzpf ? 1231 : 1237) + (((((zzaVar == null ? 0 : zzaVar.hashCode()) + (iHashCode2 * 31)) * 31) + Float.floatToIntBits(this.zzpe)) * 31)) * 31) + zzze.hashCode(this.zzpg)) * 31) + this.zzph) * 31;
        if (this.zzcfc != null && !this.zzcfc.isEmpty()) {
            iHashCode = this.zzcfc.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.zzot != null && this.zzot.length > 0) {
            for (int i = 0; i < this.zzot.length; i++) {
                String str = this.zzot[i];
                if (str != null) {
                    zzyyVar.zzb(1, str);
                }
            }
        }
        if (this.zzou != null && this.zzou.length > 0) {
            for (int i2 = 0; i2 < this.zzou.length; i2++) {
                zzp zzpVar = this.zzou[i2];
                if (zzpVar != null) {
                    zzyyVar.zza(2, zzpVar);
                }
            }
        }
        if (this.zzov != null && this.zzov.length > 0) {
            for (int i3 = 0; i3 < this.zzov.length; i3++) {
                zzk zzkVar = this.zzov[i3];
                if (zzkVar != null) {
                    zzyyVar.zza(3, zzkVar);
                }
            }
        }
        if (this.zzow != null && this.zzow.length > 0) {
            for (int i4 = 0; i4 < this.zzow.length; i4++) {
                zzh zzhVar = this.zzow[i4];
                if (zzhVar != null) {
                    zzyyVar.zza(4, zzhVar);
                }
            }
        }
        if (this.zzox != null && this.zzox.length > 0) {
            for (int i5 = 0; i5 < this.zzox.length; i5++) {
                zzh zzhVar2 = this.zzox[i5];
                if (zzhVar2 != null) {
                    zzyyVar.zza(5, zzhVar2);
                }
            }
        }
        if (this.zzoy != null && this.zzoy.length > 0) {
            for (int i6 = 0; i6 < this.zzoy.length; i6++) {
                zzh zzhVar3 = this.zzoy[i6];
                if (zzhVar3 != null) {
                    zzyyVar.zza(6, zzhVar3);
                }
            }
        }
        if (this.zzoz != null && this.zzoz.length > 0) {
            for (int i7 = 0; i7 < this.zzoz.length; i7++) {
                zzm zzmVar = this.zzoz[i7];
                if (zzmVar != null) {
                    zzyyVar.zza(7, zzmVar);
                }
            }
        }
        if (this.zzpa != null && !this.zzpa.equals("")) {
            zzyyVar.zzb(9, this.zzpa);
        }
        if (this.zzpb != null && !this.zzpb.equals("")) {
            zzyyVar.zzb(10, this.zzpb);
        }
        if (this.zzpc != null && !this.zzpc.equals("0")) {
            zzyyVar.zzb(12, this.zzpc);
        }
        if (this.version != null && !this.version.equals("")) {
            zzyyVar.zzb(13, this.version);
        }
        if (this.zzpd != null) {
            zzyyVar.zze(14, this.zzpd);
        }
        if (Float.floatToIntBits(this.zzpe) != Float.floatToIntBits(0.0f)) {
            zzyyVar.zza(15, this.zzpe);
        }
        if (this.zzpg != null && this.zzpg.length > 0) {
            for (int i8 = 0; i8 < this.zzpg.length; i8++) {
                String str2 = this.zzpg[i8];
                if (str2 != null) {
                    zzyyVar.zzb(16, str2);
                }
            }
        }
        if (this.zzph != 0) {
            zzyyVar.zzd(17, this.zzph);
        }
        if (this.zzpf) {
            zzyyVar.zzb(18, this.zzpf);
        }
        if (this.zzos != null && this.zzos.length > 0) {
            for (int i9 = 0; i9 < this.zzos.length; i9++) {
                String str3 = this.zzos[i9];
                if (str3 != null) {
                    zzyyVar.zzb(19, str3);
                }
            }
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int iZzbb;
        int iZzf = super.zzf();
        if (this.zzot == null || this.zzot.length <= 0) {
            iZzbb = iZzf;
        } else {
            int iZzfx = 0;
            int i = 0;
            for (int i2 = 0; i2 < this.zzot.length; i2++) {
                String str = this.zzot[i2];
                if (str != null) {
                    i++;
                    iZzfx += zzyy.zzfx(str);
                }
            }
            iZzbb = iZzf + iZzfx + (i * 1);
        }
        if (this.zzou != null && this.zzou.length > 0) {
            int iZzb = iZzbb;
            for (int i3 = 0; i3 < this.zzou.length; i3++) {
                zzp zzpVar = this.zzou[i3];
                if (zzpVar != null) {
                    iZzb += zzyy.zzb(2, zzpVar);
                }
            }
            iZzbb = iZzb;
        }
        if (this.zzov != null && this.zzov.length > 0) {
            int iZzb2 = iZzbb;
            for (int i4 = 0; i4 < this.zzov.length; i4++) {
                zzk zzkVar = this.zzov[i4];
                if (zzkVar != null) {
                    iZzb2 += zzyy.zzb(3, zzkVar);
                }
            }
            iZzbb = iZzb2;
        }
        if (this.zzow != null && this.zzow.length > 0) {
            int iZzb3 = iZzbb;
            for (int i5 = 0; i5 < this.zzow.length; i5++) {
                zzh zzhVar = this.zzow[i5];
                if (zzhVar != null) {
                    iZzb3 += zzyy.zzb(4, zzhVar);
                }
            }
            iZzbb = iZzb3;
        }
        if (this.zzox != null && this.zzox.length > 0) {
            int iZzb4 = iZzbb;
            for (int i6 = 0; i6 < this.zzox.length; i6++) {
                zzh zzhVar2 = this.zzox[i6];
                if (zzhVar2 != null) {
                    iZzb4 += zzyy.zzb(5, zzhVar2);
                }
            }
            iZzbb = iZzb4;
        }
        if (this.zzoy != null && this.zzoy.length > 0) {
            int iZzb5 = iZzbb;
            for (int i7 = 0; i7 < this.zzoy.length; i7++) {
                zzh zzhVar3 = this.zzoy[i7];
                if (zzhVar3 != null) {
                    iZzb5 += zzyy.zzb(6, zzhVar3);
                }
            }
            iZzbb = iZzb5;
        }
        if (this.zzoz != null && this.zzoz.length > 0) {
            int iZzb6 = iZzbb;
            for (int i8 = 0; i8 < this.zzoz.length; i8++) {
                zzm zzmVar = this.zzoz[i8];
                if (zzmVar != null) {
                    iZzb6 += zzyy.zzb(7, zzmVar);
                }
            }
            iZzbb = iZzb6;
        }
        if (this.zzpa != null && !this.zzpa.equals("")) {
            iZzbb += zzyy.zzc(9, this.zzpa);
        }
        if (this.zzpb != null && !this.zzpb.equals("")) {
            iZzbb += zzyy.zzc(10, this.zzpb);
        }
        if (this.zzpc != null && !this.zzpc.equals("0")) {
            iZzbb += zzyy.zzc(12, this.zzpc);
        }
        if (this.version != null && !this.version.equals("")) {
            iZzbb += zzyy.zzc(13, this.version);
        }
        if (this.zzpd != null) {
            iZzbb += zzut.zzc(14, this.zzpd);
        }
        if (Float.floatToIntBits(this.zzpe) != Float.floatToIntBits(0.0f)) {
            iZzbb += zzyy.zzbb(15) + 4;
        }
        if (this.zzpg != null && this.zzpg.length > 0) {
            int iZzfx2 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < this.zzpg.length; i10++) {
                String str2 = this.zzpg[i10];
                if (str2 != null) {
                    i9++;
                    iZzfx2 += zzyy.zzfx(str2);
                }
            }
            iZzbb = iZzbb + iZzfx2 + (i9 * 2);
        }
        if (this.zzph != 0) {
            iZzbb += zzyy.zzh(17, this.zzph);
        }
        if (this.zzpf) {
            iZzbb += zzyy.zzbb(18) + 1;
        }
        if (this.zzos != null && this.zzos.length > 0) {
            int iZzfx3 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < this.zzos.length; i12++) {
                String str3 = this.zzos[i12];
                if (str3 != null) {
                    i11++;
                    iZzfx3 += zzyy.zzfx(str3);
                }
            }
            return iZzbb + iZzfx3 + (i11 * 2);
        }
        return iZzbb;
    }

    @Override // com.google.android.gms.internal.measurement.zzzg
    public final /* synthetic */ zzzg zza(zzyx zzyxVar) throws IOException {
        while (true) {
            int iZzug = zzyxVar.zzug();
            switch (iZzug) {
                case 0:
                    break;
                case 10:
                    int iZzb = zzzj.zzb(zzyxVar, 10);
                    int length = this.zzot == null ? 0 : this.zzot.length;
                    String[] strArr = new String[iZzb + length];
                    if (length != 0) {
                        System.arraycopy(this.zzot, 0, strArr, 0, length);
                    }
                    while (length < strArr.length - 1) {
                        strArr[length] = zzyxVar.readString();
                        zzyxVar.zzug();
                        length++;
                    }
                    strArr[length] = zzyxVar.readString();
                    this.zzot = strArr;
                    break;
                case 18:
                    int iZzb2 = zzzj.zzb(zzyxVar, 18);
                    int length2 = this.zzou == null ? 0 : this.zzou.length;
                    zzp[] zzpVarArr = new zzp[iZzb2 + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.zzou, 0, zzpVarArr, 0, length2);
                    }
                    while (length2 < zzpVarArr.length - 1) {
                        zzpVarArr[length2] = new zzp();
                        zzyxVar.zza(zzpVarArr[length2]);
                        zzyxVar.zzug();
                        length2++;
                    }
                    zzpVarArr[length2] = new zzp();
                    zzyxVar.zza(zzpVarArr[length2]);
                    this.zzou = zzpVarArr;
                    break;
                case 26:
                    int iZzb3 = zzzj.zzb(zzyxVar, 26);
                    int length3 = this.zzov == null ? 0 : this.zzov.length;
                    zzk[] zzkVarArr = new zzk[iZzb3 + length3];
                    if (length3 != 0) {
                        System.arraycopy(this.zzov, 0, zzkVarArr, 0, length3);
                    }
                    while (length3 < zzkVarArr.length - 1) {
                        zzkVarArr[length3] = new zzk();
                        zzyxVar.zza(zzkVarArr[length3]);
                        zzyxVar.zzug();
                        length3++;
                    }
                    zzkVarArr[length3] = new zzk();
                    zzyxVar.zza(zzkVarArr[length3]);
                    this.zzov = zzkVarArr;
                    break;
                case 34:
                    int iZzb4 = zzzj.zzb(zzyxVar, 34);
                    int length4 = this.zzow == null ? 0 : this.zzow.length;
                    zzh[] zzhVarArr = new zzh[iZzb4 + length4];
                    if (length4 != 0) {
                        System.arraycopy(this.zzow, 0, zzhVarArr, 0, length4);
                    }
                    while (length4 < zzhVarArr.length - 1) {
                        zzhVarArr[length4] = new zzh();
                        zzyxVar.zza(zzhVarArr[length4]);
                        zzyxVar.zzug();
                        length4++;
                    }
                    zzhVarArr[length4] = new zzh();
                    zzyxVar.zza(zzhVarArr[length4]);
                    this.zzow = zzhVarArr;
                    break;
                case 42:
                    int iZzb5 = zzzj.zzb(zzyxVar, 42);
                    int length5 = this.zzox == null ? 0 : this.zzox.length;
                    zzh[] zzhVarArr2 = new zzh[iZzb5 + length5];
                    if (length5 != 0) {
                        System.arraycopy(this.zzox, 0, zzhVarArr2, 0, length5);
                    }
                    while (length5 < zzhVarArr2.length - 1) {
                        zzhVarArr2[length5] = new zzh();
                        zzyxVar.zza(zzhVarArr2[length5]);
                        zzyxVar.zzug();
                        length5++;
                    }
                    zzhVarArr2[length5] = new zzh();
                    zzyxVar.zza(zzhVarArr2[length5]);
                    this.zzox = zzhVarArr2;
                    break;
                case 50:
                    int iZzb6 = zzzj.zzb(zzyxVar, 50);
                    int length6 = this.zzoy == null ? 0 : this.zzoy.length;
                    zzh[] zzhVarArr3 = new zzh[iZzb6 + length6];
                    if (length6 != 0) {
                        System.arraycopy(this.zzoy, 0, zzhVarArr3, 0, length6);
                    }
                    while (length6 < zzhVarArr3.length - 1) {
                        zzhVarArr3[length6] = new zzh();
                        zzyxVar.zza(zzhVarArr3[length6]);
                        zzyxVar.zzug();
                        length6++;
                    }
                    zzhVarArr3[length6] = new zzh();
                    zzyxVar.zza(zzhVarArr3[length6]);
                    this.zzoy = zzhVarArr3;
                    break;
                case 58:
                    int iZzb7 = zzzj.zzb(zzyxVar, 58);
                    int length7 = this.zzoz == null ? 0 : this.zzoz.length;
                    zzm[] zzmVarArr = new zzm[iZzb7 + length7];
                    if (length7 != 0) {
                        System.arraycopy(this.zzoz, 0, zzmVarArr, 0, length7);
                    }
                    while (length7 < zzmVarArr.length - 1) {
                        zzmVarArr[length7] = new zzm();
                        zzyxVar.zza(zzmVarArr[length7]);
                        zzyxVar.zzug();
                        length7++;
                    }
                    zzmVarArr[length7] = new zzm();
                    zzyxVar.zza(zzmVarArr[length7]);
                    this.zzoz = zzmVarArr;
                    break;
                case 74:
                    this.zzpa = zzyxVar.readString();
                    break;
                case 82:
                    this.zzpb = zzyxVar.readString();
                    break;
                case 98:
                    this.zzpc = zzyxVar.readString();
                    break;
                case 106:
                    this.version = zzyxVar.readString();
                    break;
                case 114:
                    this.zzpd = (zzc.zza) zzyxVar.zza(zzc.zza.zza());
                    break;
                case 125:
                    this.zzpe = Float.intBitsToFloat(zzyxVar.zzva());
                    break;
                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                    int iZzb8 = zzzj.zzb(zzyxVar, TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                    int length8 = this.zzpg == null ? 0 : this.zzpg.length;
                    String[] strArr2 = new String[iZzb8 + length8];
                    if (length8 != 0) {
                        System.arraycopy(this.zzpg, 0, strArr2, 0, length8);
                    }
                    while (length8 < strArr2.length - 1) {
                        strArr2[length8] = zzyxVar.readString();
                        zzyxVar.zzug();
                        length8++;
                    }
                    strArr2[length8] = zzyxVar.readString();
                    this.zzpg = strArr2;
                    break;
                case 136:
                    this.zzph = zzyxVar.zzuy();
                    break;
                case 144:
                    this.zzpf = zzyxVar.zzum();
                    break;
                case 154:
                    int iZzb9 = zzzj.zzb(zzyxVar, 154);
                    int length9 = this.zzos == null ? 0 : this.zzos.length;
                    String[] strArr3 = new String[iZzb9 + length9];
                    if (length9 != 0) {
                        System.arraycopy(this.zzos, 0, strArr3, 0, length9);
                    }
                    while (length9 < strArr3.length - 1) {
                        strArr3[length9] = zzyxVar.readString();
                        zzyxVar.zzug();
                        length9++;
                    }
                    strArr3[length9] = zzyxVar.readString();
                    this.zzos = strArr3;
                    break;
                default:
                    if (!super.zza(zzyxVar, iZzug)) {
                    }
                    break;
            }
        }
        return this;
    }
}
