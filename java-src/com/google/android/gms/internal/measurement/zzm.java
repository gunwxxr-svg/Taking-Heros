package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm extends zzza<zzm> {
    private static volatile zzm[] zzpi;
    public int[] zzpj = zzzj.zzcax;
    public int[] zzpk = zzzj.zzcax;
    public int[] zzpl = zzzj.zzcax;
    public int[] zzpm = zzzj.zzcax;
    public int[] zzpn = zzzj.zzcax;
    public int[] zzpo = zzzj.zzcax;
    public int[] zzpp = zzzj.zzcax;
    public int[] zzpq = zzzj.zzcax;
    public int[] zzpr = zzzj.zzcax;
    public int[] zzps = zzzj.zzcax;

    public static zzm[] zzi() {
        if (zzpi == null) {
            synchronized (zzze.zzcfl) {
                if (zzpi == null) {
                    zzpi = new zzm[0];
                }
            }
        }
        return zzpi;
    }

    public zzm() {
        this.zzcfc = null;
        this.zzcfm = -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzm)) {
            return false;
        }
        zzm zzmVar = (zzm) obj;
        if (zzze.equals(this.zzpj, zzmVar.zzpj) && zzze.equals(this.zzpk, zzmVar.zzpk) && zzze.equals(this.zzpl, zzmVar.zzpl) && zzze.equals(this.zzpm, zzmVar.zzpm) && zzze.equals(this.zzpn, zzmVar.zzpn) && zzze.equals(this.zzpo, zzmVar.zzpo) && zzze.equals(this.zzpp, zzmVar.zzpp) && zzze.equals(this.zzpq, zzmVar.zzpq) && zzze.equals(this.zzpr, zzmVar.zzpr) && zzze.equals(this.zzps, zzmVar.zzps)) {
            if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                return zzmVar.zzcfc == null || zzmVar.zzcfc.isEmpty();
            }
            return this.zzcfc.equals(zzmVar.zzcfc);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzcfc == null || this.zzcfc.isEmpty()) ? 0 : this.zzcfc.hashCode()) + ((((((((((((((((((((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + zzze.hashCode(this.zzpj)) * 31) + zzze.hashCode(this.zzpk)) * 31) + zzze.hashCode(this.zzpl)) * 31) + zzze.hashCode(this.zzpm)) * 31) + zzze.hashCode(this.zzpn)) * 31) + zzze.hashCode(this.zzpo)) * 31) + zzze.hashCode(this.zzpp)) * 31) + zzze.hashCode(this.zzpq)) * 31) + zzze.hashCode(this.zzpr)) * 31) + zzze.hashCode(this.zzps)) * 31);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    public final void zza(zzyy zzyyVar) throws IOException {
        if (this.zzpj != null && this.zzpj.length > 0) {
            for (int i = 0; i < this.zzpj.length; i++) {
                zzyyVar.zzd(1, this.zzpj[i]);
            }
        }
        if (this.zzpk != null && this.zzpk.length > 0) {
            for (int i2 = 0; i2 < this.zzpk.length; i2++) {
                zzyyVar.zzd(2, this.zzpk[i2]);
            }
        }
        if (this.zzpl != null && this.zzpl.length > 0) {
            for (int i3 = 0; i3 < this.zzpl.length; i3++) {
                zzyyVar.zzd(3, this.zzpl[i3]);
            }
        }
        if (this.zzpm != null && this.zzpm.length > 0) {
            for (int i4 = 0; i4 < this.zzpm.length; i4++) {
                zzyyVar.zzd(4, this.zzpm[i4]);
            }
        }
        if (this.zzpn != null && this.zzpn.length > 0) {
            for (int i5 = 0; i5 < this.zzpn.length; i5++) {
                zzyyVar.zzd(5, this.zzpn[i5]);
            }
        }
        if (this.zzpo != null && this.zzpo.length > 0) {
            for (int i6 = 0; i6 < this.zzpo.length; i6++) {
                zzyyVar.zzd(6, this.zzpo[i6]);
            }
        }
        if (this.zzpp != null && this.zzpp.length > 0) {
            for (int i7 = 0; i7 < this.zzpp.length; i7++) {
                zzyyVar.zzd(7, this.zzpp[i7]);
            }
        }
        if (this.zzpq != null && this.zzpq.length > 0) {
            for (int i8 = 0; i8 < this.zzpq.length; i8++) {
                zzyyVar.zzd(8, this.zzpq[i8]);
            }
        }
        if (this.zzpr != null && this.zzpr.length > 0) {
            for (int i9 = 0; i9 < this.zzpr.length; i9++) {
                zzyyVar.zzd(9, this.zzpr[i9]);
            }
        }
        if (this.zzps != null && this.zzps.length > 0) {
            for (int i10 = 0; i10 < this.zzps.length; i10++) {
                zzyyVar.zzd(10, this.zzps[i10]);
            }
        }
        super.zza(zzyyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
    protected final int zzf() {
        int length;
        int iZzf = super.zzf();
        if (this.zzpj == null || this.zzpj.length <= 0) {
            length = iZzf;
        } else {
            int iZzbc = 0;
            for (int i = 0; i < this.zzpj.length; i++) {
                iZzbc += zzyy.zzbc(this.zzpj[i]);
            }
            length = iZzf + iZzbc + (this.zzpj.length * 1);
        }
        if (this.zzpk != null && this.zzpk.length > 0) {
            int iZzbc2 = 0;
            for (int i2 = 0; i2 < this.zzpk.length; i2++) {
                iZzbc2 += zzyy.zzbc(this.zzpk[i2]);
            }
            length = length + iZzbc2 + (this.zzpk.length * 1);
        }
        if (this.zzpl != null && this.zzpl.length > 0) {
            int iZzbc3 = 0;
            for (int i3 = 0; i3 < this.zzpl.length; i3++) {
                iZzbc3 += zzyy.zzbc(this.zzpl[i3]);
            }
            length = length + iZzbc3 + (this.zzpl.length * 1);
        }
        if (this.zzpm != null && this.zzpm.length > 0) {
            int iZzbc4 = 0;
            for (int i4 = 0; i4 < this.zzpm.length; i4++) {
                iZzbc4 += zzyy.zzbc(this.zzpm[i4]);
            }
            length = length + iZzbc4 + (this.zzpm.length * 1);
        }
        if (this.zzpn != null && this.zzpn.length > 0) {
            int iZzbc5 = 0;
            for (int i5 = 0; i5 < this.zzpn.length; i5++) {
                iZzbc5 += zzyy.zzbc(this.zzpn[i5]);
            }
            length = length + iZzbc5 + (this.zzpn.length * 1);
        }
        if (this.zzpo != null && this.zzpo.length > 0) {
            int iZzbc6 = 0;
            for (int i6 = 0; i6 < this.zzpo.length; i6++) {
                iZzbc6 += zzyy.zzbc(this.zzpo[i6]);
            }
            length = length + iZzbc6 + (this.zzpo.length * 1);
        }
        if (this.zzpp != null && this.zzpp.length > 0) {
            int iZzbc7 = 0;
            for (int i7 = 0; i7 < this.zzpp.length; i7++) {
                iZzbc7 += zzyy.zzbc(this.zzpp[i7]);
            }
            length = length + iZzbc7 + (this.zzpp.length * 1);
        }
        if (this.zzpq != null && this.zzpq.length > 0) {
            int iZzbc8 = 0;
            for (int i8 = 0; i8 < this.zzpq.length; i8++) {
                iZzbc8 += zzyy.zzbc(this.zzpq[i8]);
            }
            length = length + iZzbc8 + (this.zzpq.length * 1);
        }
        if (this.zzpr != null && this.zzpr.length > 0) {
            int iZzbc9 = 0;
            for (int i9 = 0; i9 < this.zzpr.length; i9++) {
                iZzbc9 += zzyy.zzbc(this.zzpr[i9]);
            }
            length = length + iZzbc9 + (this.zzpr.length * 1);
        }
        if (this.zzps != null && this.zzps.length > 0) {
            int iZzbc10 = 0;
            for (int i10 = 0; i10 < this.zzps.length; i10++) {
                iZzbc10 += zzyy.zzbc(this.zzps[i10]);
            }
            return length + iZzbc10 + (this.zzps.length * 1);
        }
        return length;
    }

    @Override // com.google.android.gms.internal.measurement.zzzg
    public final /* synthetic */ zzzg zza(zzyx zzyxVar) throws IOException {
        while (true) {
            int iZzug = zzyxVar.zzug();
            switch (iZzug) {
                case 0:
                    break;
                case 8:
                    int iZzb = zzzj.zzb(zzyxVar, 8);
                    int length = this.zzpj == null ? 0 : this.zzpj.length;
                    int[] iArr = new int[iZzb + length];
                    if (length != 0) {
                        System.arraycopy(this.zzpj, 0, iArr, 0, length);
                    }
                    while (length < iArr.length - 1) {
                        iArr[length] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length++;
                    }
                    iArr[length] = zzyxVar.zzuy();
                    this.zzpj = iArr;
                    break;
                case 10:
                    int iZzaq = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position = zzyxVar.getPosition();
                    int i = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i++;
                    }
                    zzyxVar.zzby(position);
                    int length2 = this.zzpj == null ? 0 : this.zzpj.length;
                    int[] iArr2 = new int[i + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.zzpj, 0, iArr2, 0, length2);
                    }
                    while (length2 < iArr2.length) {
                        iArr2[length2] = zzyxVar.zzuy();
                        length2++;
                    }
                    this.zzpj = iArr2;
                    zzyxVar.zzar(iZzaq);
                    break;
                case 16:
                    int iZzb2 = zzzj.zzb(zzyxVar, 16);
                    int length3 = this.zzpk == null ? 0 : this.zzpk.length;
                    int[] iArr3 = new int[iZzb2 + length3];
                    if (length3 != 0) {
                        System.arraycopy(this.zzpk, 0, iArr3, 0, length3);
                    }
                    while (length3 < iArr3.length - 1) {
                        iArr3[length3] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length3++;
                    }
                    iArr3[length3] = zzyxVar.zzuy();
                    this.zzpk = iArr3;
                    break;
                case 18:
                    int iZzaq2 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position2 = zzyxVar.getPosition();
                    int i2 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i2++;
                    }
                    zzyxVar.zzby(position2);
                    int length4 = this.zzpk == null ? 0 : this.zzpk.length;
                    int[] iArr4 = new int[i2 + length4];
                    if (length4 != 0) {
                        System.arraycopy(this.zzpk, 0, iArr4, 0, length4);
                    }
                    while (length4 < iArr4.length) {
                        iArr4[length4] = zzyxVar.zzuy();
                        length4++;
                    }
                    this.zzpk = iArr4;
                    zzyxVar.zzar(iZzaq2);
                    break;
                case 24:
                    int iZzb3 = zzzj.zzb(zzyxVar, 24);
                    int length5 = this.zzpl == null ? 0 : this.zzpl.length;
                    int[] iArr5 = new int[iZzb3 + length5];
                    if (length5 != 0) {
                        System.arraycopy(this.zzpl, 0, iArr5, 0, length5);
                    }
                    while (length5 < iArr5.length - 1) {
                        iArr5[length5] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length5++;
                    }
                    iArr5[length5] = zzyxVar.zzuy();
                    this.zzpl = iArr5;
                    break;
                case 26:
                    int iZzaq3 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position3 = zzyxVar.getPosition();
                    int i3 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i3++;
                    }
                    zzyxVar.zzby(position3);
                    int length6 = this.zzpl == null ? 0 : this.zzpl.length;
                    int[] iArr6 = new int[i3 + length6];
                    if (length6 != 0) {
                        System.arraycopy(this.zzpl, 0, iArr6, 0, length6);
                    }
                    while (length6 < iArr6.length) {
                        iArr6[length6] = zzyxVar.zzuy();
                        length6++;
                    }
                    this.zzpl = iArr6;
                    zzyxVar.zzar(iZzaq3);
                    break;
                case 32:
                    int iZzb4 = zzzj.zzb(zzyxVar, 32);
                    int length7 = this.zzpm == null ? 0 : this.zzpm.length;
                    int[] iArr7 = new int[iZzb4 + length7];
                    if (length7 != 0) {
                        System.arraycopy(this.zzpm, 0, iArr7, 0, length7);
                    }
                    while (length7 < iArr7.length - 1) {
                        iArr7[length7] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length7++;
                    }
                    iArr7[length7] = zzyxVar.zzuy();
                    this.zzpm = iArr7;
                    break;
                case 34:
                    int iZzaq4 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position4 = zzyxVar.getPosition();
                    int i4 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i4++;
                    }
                    zzyxVar.zzby(position4);
                    int length8 = this.zzpm == null ? 0 : this.zzpm.length;
                    int[] iArr8 = new int[i4 + length8];
                    if (length8 != 0) {
                        System.arraycopy(this.zzpm, 0, iArr8, 0, length8);
                    }
                    while (length8 < iArr8.length) {
                        iArr8[length8] = zzyxVar.zzuy();
                        length8++;
                    }
                    this.zzpm = iArr8;
                    zzyxVar.zzar(iZzaq4);
                    break;
                case 40:
                    int iZzb5 = zzzj.zzb(zzyxVar, 40);
                    int length9 = this.zzpn == null ? 0 : this.zzpn.length;
                    int[] iArr9 = new int[iZzb5 + length9];
                    if (length9 != 0) {
                        System.arraycopy(this.zzpn, 0, iArr9, 0, length9);
                    }
                    while (length9 < iArr9.length - 1) {
                        iArr9[length9] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length9++;
                    }
                    iArr9[length9] = zzyxVar.zzuy();
                    this.zzpn = iArr9;
                    break;
                case 42:
                    int iZzaq5 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position5 = zzyxVar.getPosition();
                    int i5 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i5++;
                    }
                    zzyxVar.zzby(position5);
                    int length10 = this.zzpn == null ? 0 : this.zzpn.length;
                    int[] iArr10 = new int[i5 + length10];
                    if (length10 != 0) {
                        System.arraycopy(this.zzpn, 0, iArr10, 0, length10);
                    }
                    while (length10 < iArr10.length) {
                        iArr10[length10] = zzyxVar.zzuy();
                        length10++;
                    }
                    this.zzpn = iArr10;
                    zzyxVar.zzar(iZzaq5);
                    break;
                case 48:
                    int iZzb6 = zzzj.zzb(zzyxVar, 48);
                    int length11 = this.zzpo == null ? 0 : this.zzpo.length;
                    int[] iArr11 = new int[iZzb6 + length11];
                    if (length11 != 0) {
                        System.arraycopy(this.zzpo, 0, iArr11, 0, length11);
                    }
                    while (length11 < iArr11.length - 1) {
                        iArr11[length11] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length11++;
                    }
                    iArr11[length11] = zzyxVar.zzuy();
                    this.zzpo = iArr11;
                    break;
                case 50:
                    int iZzaq6 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position6 = zzyxVar.getPosition();
                    int i6 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i6++;
                    }
                    zzyxVar.zzby(position6);
                    int length12 = this.zzpo == null ? 0 : this.zzpo.length;
                    int[] iArr12 = new int[i6 + length12];
                    if (length12 != 0) {
                        System.arraycopy(this.zzpo, 0, iArr12, 0, length12);
                    }
                    while (length12 < iArr12.length) {
                        iArr12[length12] = zzyxVar.zzuy();
                        length12++;
                    }
                    this.zzpo = iArr12;
                    zzyxVar.zzar(iZzaq6);
                    break;
                case 56:
                    int iZzb7 = zzzj.zzb(zzyxVar, 56);
                    int length13 = this.zzpp == null ? 0 : this.zzpp.length;
                    int[] iArr13 = new int[iZzb7 + length13];
                    if (length13 != 0) {
                        System.arraycopy(this.zzpp, 0, iArr13, 0, length13);
                    }
                    while (length13 < iArr13.length - 1) {
                        iArr13[length13] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length13++;
                    }
                    iArr13[length13] = zzyxVar.zzuy();
                    this.zzpp = iArr13;
                    break;
                case 58:
                    int iZzaq7 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position7 = zzyxVar.getPosition();
                    int i7 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i7++;
                    }
                    zzyxVar.zzby(position7);
                    int length14 = this.zzpp == null ? 0 : this.zzpp.length;
                    int[] iArr14 = new int[i7 + length14];
                    if (length14 != 0) {
                        System.arraycopy(this.zzpp, 0, iArr14, 0, length14);
                    }
                    while (length14 < iArr14.length) {
                        iArr14[length14] = zzyxVar.zzuy();
                        length14++;
                    }
                    this.zzpp = iArr14;
                    zzyxVar.zzar(iZzaq7);
                    break;
                case 64:
                    int iZzb8 = zzzj.zzb(zzyxVar, 64);
                    int length15 = this.zzpq == null ? 0 : this.zzpq.length;
                    int[] iArr15 = new int[iZzb8 + length15];
                    if (length15 != 0) {
                        System.arraycopy(this.zzpq, 0, iArr15, 0, length15);
                    }
                    while (length15 < iArr15.length - 1) {
                        iArr15[length15] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length15++;
                    }
                    iArr15[length15] = zzyxVar.zzuy();
                    this.zzpq = iArr15;
                    break;
                case 66:
                    int iZzaq8 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position8 = zzyxVar.getPosition();
                    int i8 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i8++;
                    }
                    zzyxVar.zzby(position8);
                    int length16 = this.zzpq == null ? 0 : this.zzpq.length;
                    int[] iArr16 = new int[i8 + length16];
                    if (length16 != 0) {
                        System.arraycopy(this.zzpq, 0, iArr16, 0, length16);
                    }
                    while (length16 < iArr16.length) {
                        iArr16[length16] = zzyxVar.zzuy();
                        length16++;
                    }
                    this.zzpq = iArr16;
                    zzyxVar.zzar(iZzaq8);
                    break;
                case 72:
                    int iZzb9 = zzzj.zzb(zzyxVar, 72);
                    int length17 = this.zzpr == null ? 0 : this.zzpr.length;
                    int[] iArr17 = new int[iZzb9 + length17];
                    if (length17 != 0) {
                        System.arraycopy(this.zzpr, 0, iArr17, 0, length17);
                    }
                    while (length17 < iArr17.length - 1) {
                        iArr17[length17] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length17++;
                    }
                    iArr17[length17] = zzyxVar.zzuy();
                    this.zzpr = iArr17;
                    break;
                case 74:
                    int iZzaq9 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position9 = zzyxVar.getPosition();
                    int i9 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i9++;
                    }
                    zzyxVar.zzby(position9);
                    int length18 = this.zzpr == null ? 0 : this.zzpr.length;
                    int[] iArr18 = new int[i9 + length18];
                    if (length18 != 0) {
                        System.arraycopy(this.zzpr, 0, iArr18, 0, length18);
                    }
                    while (length18 < iArr18.length) {
                        iArr18[length18] = zzyxVar.zzuy();
                        length18++;
                    }
                    this.zzpr = iArr18;
                    zzyxVar.zzar(iZzaq9);
                    break;
                case 80:
                    int iZzb10 = zzzj.zzb(zzyxVar, 80);
                    int length19 = this.zzps == null ? 0 : this.zzps.length;
                    int[] iArr19 = new int[iZzb10 + length19];
                    if (length19 != 0) {
                        System.arraycopy(this.zzps, 0, iArr19, 0, length19);
                    }
                    while (length19 < iArr19.length - 1) {
                        iArr19[length19] = zzyxVar.zzuy();
                        zzyxVar.zzug();
                        length19++;
                    }
                    iArr19[length19] = zzyxVar.zzuy();
                    this.zzps = iArr19;
                    break;
                case 82:
                    int iZzaq10 = zzyxVar.zzaq(zzyxVar.zzuy());
                    int position10 = zzyxVar.getPosition();
                    int i10 = 0;
                    while (zzyxVar.zzyr() > 0) {
                        zzyxVar.zzuy();
                        i10++;
                    }
                    zzyxVar.zzby(position10);
                    int length20 = this.zzps == null ? 0 : this.zzps.length;
                    int[] iArr20 = new int[i10 + length20];
                    if (length20 != 0) {
                        System.arraycopy(this.zzps, 0, iArr20, 0, length20);
                    }
                    while (length20 < iArr20.length) {
                        iArr20[length20] = zzyxVar.zzuy();
                        length20++;
                    }
                    this.zzps = iArr20;
                    zzyxVar.zzar(iZzaq10);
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
