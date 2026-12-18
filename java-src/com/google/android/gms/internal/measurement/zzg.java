package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class zza extends zzza<zza> {
        public static final zzzb<zzp, zza> zzpt = zzzb.zza(11, zza.class, 810);
        private static final zza[] zzpu = new zza[0];
        public int[] zzpv = zzzj.zzcax;
        public int[] zzpw = zzzj.zzcax;
        public int[] zzpx = zzzj.zzcax;
        private int zzpy = 0;
        public int[] zzpz = zzzj.zzcax;
        public int zzqa = 0;
        private int zzqb = 0;

        public zza() {
            this.zzcfc = null;
            this.zzcfm = -1;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            if (zzze.equals(this.zzpv, zzaVar.zzpv) && zzze.equals(this.zzpw, zzaVar.zzpw) && zzze.equals(this.zzpx, zzaVar.zzpx) && this.zzpy == zzaVar.zzpy && zzze.equals(this.zzpz, zzaVar.zzpz) && this.zzqa == zzaVar.zzqa && this.zzqb == zzaVar.zzqb) {
                if (this.zzcfc == null || this.zzcfc.isEmpty()) {
                    return zzaVar.zzcfc == null || zzaVar.zzcfc.isEmpty();
                }
                return this.zzcfc.equals(zzaVar.zzcfc);
            }
            return false;
        }

        public final int hashCode() {
            return ((this.zzcfc == null || this.zzcfc.isEmpty()) ? 0 : this.zzcfc.hashCode()) + ((((((((((((((((getClass().getName().hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + zzze.hashCode(this.zzpv)) * 31) + zzze.hashCode(this.zzpw)) * 31) + zzze.hashCode(this.zzpx)) * 31) + this.zzpy) * 31) + zzze.hashCode(this.zzpz)) * 31) + this.zzqa) * 31) + this.zzqb) * 31);
        }

        @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
        public final void zza(zzyy zzyyVar) throws IOException {
            if (this.zzpv != null && this.zzpv.length > 0) {
                for (int i = 0; i < this.zzpv.length; i++) {
                    zzyyVar.zzd(1, this.zzpv[i]);
                }
            }
            if (this.zzpw != null && this.zzpw.length > 0) {
                for (int i2 = 0; i2 < this.zzpw.length; i2++) {
                    zzyyVar.zzd(2, this.zzpw[i2]);
                }
            }
            if (this.zzpx != null && this.zzpx.length > 0) {
                for (int i3 = 0; i3 < this.zzpx.length; i3++) {
                    zzyyVar.zzd(3, this.zzpx[i3]);
                }
            }
            if (this.zzpy != 0) {
                zzyyVar.zzd(4, this.zzpy);
            }
            if (this.zzpz != null && this.zzpz.length > 0) {
                for (int i4 = 0; i4 < this.zzpz.length; i4++) {
                    zzyyVar.zzd(5, this.zzpz[i4]);
                }
            }
            if (this.zzqa != 0) {
                zzyyVar.zzd(6, this.zzqa);
            }
            if (this.zzqb != 0) {
                zzyyVar.zzd(7, this.zzqb);
            }
            super.zza(zzyyVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzza, com.google.android.gms.internal.measurement.zzzg
        protected final int zzf() {
            int iZzh;
            int iZzf = super.zzf();
            if (this.zzpv == null || this.zzpv.length <= 0) {
                iZzh = iZzf;
            } else {
                int iZzbc = 0;
                for (int i = 0; i < this.zzpv.length; i++) {
                    iZzbc += zzyy.zzbc(this.zzpv[i]);
                }
                iZzh = iZzf + iZzbc + (this.zzpv.length * 1);
            }
            if (this.zzpw != null && this.zzpw.length > 0) {
                int iZzbc2 = 0;
                for (int i2 = 0; i2 < this.zzpw.length; i2++) {
                    iZzbc2 += zzyy.zzbc(this.zzpw[i2]);
                }
                iZzh = iZzh + iZzbc2 + (this.zzpw.length * 1);
            }
            if (this.zzpx != null && this.zzpx.length > 0) {
                int iZzbc3 = 0;
                for (int i3 = 0; i3 < this.zzpx.length; i3++) {
                    iZzbc3 += zzyy.zzbc(this.zzpx[i3]);
                }
                iZzh = iZzh + iZzbc3 + (this.zzpx.length * 1);
            }
            if (this.zzpy != 0) {
                iZzh += zzyy.zzh(4, this.zzpy);
            }
            if (this.zzpz != null && this.zzpz.length > 0) {
                int iZzbc4 = 0;
                for (int i4 = 0; i4 < this.zzpz.length; i4++) {
                    iZzbc4 += zzyy.zzbc(this.zzpz[i4]);
                }
                iZzh = iZzh + iZzbc4 + (this.zzpz.length * 1);
            }
            if (this.zzqa != 0) {
                iZzh += zzyy.zzh(6, this.zzqa);
            }
            if (this.zzqb != 0) {
                return iZzh + zzyy.zzh(7, this.zzqb);
            }
            return iZzh;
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
                        int length = this.zzpv == null ? 0 : this.zzpv.length;
                        int[] iArr = new int[iZzb + length];
                        if (length != 0) {
                            System.arraycopy(this.zzpv, 0, iArr, 0, length);
                        }
                        while (length < iArr.length - 1) {
                            iArr[length] = zzyxVar.zzuy();
                            zzyxVar.zzug();
                            length++;
                        }
                        iArr[length] = zzyxVar.zzuy();
                        this.zzpv = iArr;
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
                        int length2 = this.zzpv == null ? 0 : this.zzpv.length;
                        int[] iArr2 = new int[i + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzpv, 0, iArr2, 0, length2);
                        }
                        while (length2 < iArr2.length) {
                            iArr2[length2] = zzyxVar.zzuy();
                            length2++;
                        }
                        this.zzpv = iArr2;
                        zzyxVar.zzar(iZzaq);
                        break;
                    case 16:
                        int iZzb2 = zzzj.zzb(zzyxVar, 16);
                        int length3 = this.zzpw == null ? 0 : this.zzpw.length;
                        int[] iArr3 = new int[iZzb2 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.zzpw, 0, iArr3, 0, length3);
                        }
                        while (length3 < iArr3.length - 1) {
                            iArr3[length3] = zzyxVar.zzuy();
                            zzyxVar.zzug();
                            length3++;
                        }
                        iArr3[length3] = zzyxVar.zzuy();
                        this.zzpw = iArr3;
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
                        int length4 = this.zzpw == null ? 0 : this.zzpw.length;
                        int[] iArr4 = new int[i2 + length4];
                        if (length4 != 0) {
                            System.arraycopy(this.zzpw, 0, iArr4, 0, length4);
                        }
                        while (length4 < iArr4.length) {
                            iArr4[length4] = zzyxVar.zzuy();
                            length4++;
                        }
                        this.zzpw = iArr4;
                        zzyxVar.zzar(iZzaq2);
                        break;
                    case 24:
                        int iZzb3 = zzzj.zzb(zzyxVar, 24);
                        int length5 = this.zzpx == null ? 0 : this.zzpx.length;
                        int[] iArr5 = new int[iZzb3 + length5];
                        if (length5 != 0) {
                            System.arraycopy(this.zzpx, 0, iArr5, 0, length5);
                        }
                        while (length5 < iArr5.length - 1) {
                            iArr5[length5] = zzyxVar.zzuy();
                            zzyxVar.zzug();
                            length5++;
                        }
                        iArr5[length5] = zzyxVar.zzuy();
                        this.zzpx = iArr5;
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
                        int length6 = this.zzpx == null ? 0 : this.zzpx.length;
                        int[] iArr6 = new int[i3 + length6];
                        if (length6 != 0) {
                            System.arraycopy(this.zzpx, 0, iArr6, 0, length6);
                        }
                        while (length6 < iArr6.length) {
                            iArr6[length6] = zzyxVar.zzuy();
                            length6++;
                        }
                        this.zzpx = iArr6;
                        zzyxVar.zzar(iZzaq3);
                        break;
                    case 32:
                        this.zzpy = zzyxVar.zzuy();
                        break;
                    case 40:
                        int iZzb4 = zzzj.zzb(zzyxVar, 40);
                        int length7 = this.zzpz == null ? 0 : this.zzpz.length;
                        int[] iArr7 = new int[iZzb4 + length7];
                        if (length7 != 0) {
                            System.arraycopy(this.zzpz, 0, iArr7, 0, length7);
                        }
                        while (length7 < iArr7.length - 1) {
                            iArr7[length7] = zzyxVar.zzuy();
                            zzyxVar.zzug();
                            length7++;
                        }
                        iArr7[length7] = zzyxVar.zzuy();
                        this.zzpz = iArr7;
                        break;
                    case 42:
                        int iZzaq4 = zzyxVar.zzaq(zzyxVar.zzuy());
                        int position4 = zzyxVar.getPosition();
                        int i4 = 0;
                        while (zzyxVar.zzyr() > 0) {
                            zzyxVar.zzuy();
                            i4++;
                        }
                        zzyxVar.zzby(position4);
                        int length8 = this.zzpz == null ? 0 : this.zzpz.length;
                        int[] iArr8 = new int[i4 + length8];
                        if (length8 != 0) {
                            System.arraycopy(this.zzpz, 0, iArr8, 0, length8);
                        }
                        while (length8 < iArr8.length) {
                            iArr8[length8] = zzyxVar.zzuy();
                            length8++;
                        }
                        this.zzpz = iArr8;
                        zzyxVar.zzar(iZzaq4);
                        break;
                    case 48:
                        this.zzqa = zzyxVar.zzuy();
                        break;
                    case 56:
                        this.zzqb = zzyxVar.zzuy();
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
}
