package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyx {
    private final byte[] buffer;
    private int zzbuh;
    private int zzbun;
    private int zzbup;
    private final int zzcev;
    private final int zzcew;
    private int zzcex;
    private int zzcey;
    private zzuo zzcez;
    private int zzbuq = Integer.MAX_VALUE;
    private int zzbui = 64;
    private int zzbuj = 67108864;

    public static zzyx zzn(byte[] bArr) {
        return zzj(bArr, 0, bArr.length);
    }

    public static zzyx zzj(byte[] bArr, int i, int i2) {
        return new zzyx(bArr, 0, i2);
    }

    public final int zzug() throws IOException {
        if (this.zzcey == this.zzcex) {
            this.zzbup = 0;
            return 0;
        }
        this.zzbup = zzuy();
        if (this.zzbup == 0) {
            throw new zzzf("Protocol message contained an invalid tag (zero).");
        }
        return this.zzbup;
    }

    public final void zzan(int i) throws zzzf {
        if (this.zzbup != i) {
            throw new zzzf("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final boolean zzao(int i) throws IOException {
        int iZzug;
        switch (i & 7) {
            case 0:
                zzuy();
                return true;
            case 1:
                zzvb();
                return true;
            case 2:
                zzas(zzuy());
                return true;
            case 3:
                break;
            case 4:
                return false;
            case 5:
                zzva();
                return true;
            default:
                throw new zzzf("Protocol message tag had invalid wire type.");
        }
        do {
            iZzug = zzug();
            if (iZzug != 0) {
            }
            zzan(((i >>> 3) << 3) | 4);
            return true;
        } while (zzao(iZzug));
        zzan(((i >>> 3) << 3) | 4);
        return true;
    }

    public final boolean zzum() throws IOException {
        return zzuy() != 0;
    }

    public final String readString() throws IOException {
        int iZzuy = zzuy();
        if (iZzuy < 0) {
            throw zzzf.zzyx();
        }
        if (iZzuy > this.zzcex - this.zzcey) {
            throw zzzf.zzyw();
        }
        String str = new String(this.buffer, this.zzcey, iZzuy, zzze.UTF_8);
        this.zzcey = iZzuy + this.zzcey;
        return str;
    }

    public final void zza(zzzg zzzgVar, int i) throws IOException {
        if (this.zzbuh >= this.zzbui) {
            throw zzzf.zzyz();
        }
        this.zzbuh++;
        zzzgVar.zza(this);
        zzan((i << 3) | 4);
        this.zzbuh--;
    }

    public final void zza(zzzg zzzgVar) throws IOException {
        int iZzuy = zzuy();
        if (this.zzbuh >= this.zzbui) {
            throw zzzf.zzyz();
        }
        int iZzaq = zzaq(iZzuy);
        this.zzbuh++;
        zzzgVar.zza(this);
        zzan(0);
        this.zzbuh--;
        zzar(iZzaq);
    }

    public final int zzuy() throws IOException {
        byte bZzvd = zzvd();
        if (bZzvd < 0) {
            int i = bZzvd & 127;
            byte bZzvd2 = zzvd();
            if (bZzvd2 >= 0) {
                return i | (bZzvd2 << 7);
            }
            int i2 = i | ((bZzvd2 & 127) << 7);
            byte bZzvd3 = zzvd();
            if (bZzvd3 >= 0) {
                return i2 | (bZzvd3 << 14);
            }
            int i3 = i2 | ((bZzvd3 & 127) << 14);
            byte bZzvd4 = zzvd();
            if (bZzvd4 >= 0) {
                return i3 | (bZzvd4 << 21);
            }
            int i4 = i3 | ((bZzvd4 & 127) << 21);
            byte bZzvd5 = zzvd();
            int i5 = i4 | (bZzvd5 << 28);
            if (bZzvd5 < 0) {
                for (int i6 = 0; i6 < 5; i6++) {
                    if (zzvd() >= 0) {
                        return i5;
                    }
                }
                throw zzzf.zzyy();
            }
            return i5;
        }
        return bZzvd;
    }

    public final long zzuz() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzvd = zzvd();
            j |= ((long) (bZzvd & 127)) << i;
            if ((bZzvd & 128) == 0) {
                return j;
            }
        }
        throw zzzf.zzyy();
    }

    public final int zzva() throws IOException {
        return (zzvd() & 255) | ((zzvd() & 255) << 8) | ((zzvd() & 255) << 16) | ((zzvd() & 255) << 24);
    }

    public final long zzvb() throws IOException {
        byte bZzvd = zzvd();
        return ((((long) zzvd()) & 255) << 8) | (((long) bZzvd) & 255) | ((((long) zzvd()) & 255) << 16) | ((((long) zzvd()) & 255) << 24) | ((((long) zzvd()) & 255) << 32) | ((((long) zzvd()) & 255) << 40) | ((((long) zzvd()) & 255) << 48) | ((((long) zzvd()) & 255) << 56);
    }

    private zzyx(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzcev = i;
        int i3 = i + i2;
        this.zzcex = i3;
        this.zzcew = i3;
        this.zzcey = i;
    }

    public final <T extends zzvm<T, ?>> T zza(zzxd<T> zzxdVar) throws IOException {
        try {
            if (this.zzcez == null) {
                this.zzcez = zzuo.zzd(this.buffer, this.zzcev, this.zzcew);
            }
            int iZzux = this.zzcez.zzux();
            int i = this.zzcey - this.zzcev;
            if (iZzux > i) {
                throw new IOException(String.format("CodedInputStream read ahead of CodedInputByteBufferNano: %s > %s", Integer.valueOf(iZzux), Integer.valueOf(i)));
            }
            this.zzcez.zzas(i - iZzux);
            this.zzcez.zzap(this.zzbui - this.zzbuh);
            T t = (T) this.zzcez.zza(zzxdVar, zzuz.zzvp());
            zzao(this.zzbup);
            return t;
        } catch (zzvt e) {
            throw new zzzf("", e);
        }
    }

    public final int zzaq(int i) throws zzzf {
        if (i < 0) {
            throw zzzf.zzyx();
        }
        int i2 = this.zzcey + i;
        int i3 = this.zzbuq;
        if (i2 > i3) {
            throw zzzf.zzyw();
        }
        this.zzbuq = i2;
        zzvc();
        return i3;
    }

    private final void zzvc() {
        this.zzcex += this.zzbun;
        int i = this.zzcex;
        if (i > this.zzbuq) {
            this.zzbun = i - this.zzbuq;
            this.zzcex -= this.zzbun;
        } else {
            this.zzbun = 0;
        }
    }

    public final void zzar(int i) {
        this.zzbuq = i;
        zzvc();
    }

    public final int zzyr() {
        if (this.zzbuq == Integer.MAX_VALUE) {
            return -1;
        }
        return this.zzbuq - this.zzcey;
    }

    public final int getPosition() {
        return this.zzcey - this.zzcev;
    }

    public final byte[] zzs(int i, int i2) {
        if (i2 == 0) {
            return zzzj.zzcfx;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzcev + i, bArr, 0, i2);
        return bArr;
    }

    public final void zzby(int i) {
        zzt(i, this.zzbup);
    }

    final void zzt(int i, int i2) {
        if (i > this.zzcey - this.zzcev) {
            throw new IllegalArgumentException(new StringBuilder(50).append("Position ").append(i).append(" is beyond current ").append(this.zzcey - this.zzcev).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(24).append("Bad position ").append(i).toString());
        }
        this.zzcey = this.zzcev + i;
        this.zzbup = i2;
    }

    private final byte zzvd() throws IOException {
        if (this.zzcey == this.zzcex) {
            throw zzzf.zzyw();
        }
        byte[] bArr = this.buffer;
        int i = this.zzcey;
        this.zzcey = i + 1;
        return bArr[i];
    }

    private final void zzas(int i) throws IOException {
        if (i < 0) {
            throw zzzf.zzyx();
        }
        if (this.zzcey + i > this.zzbuq) {
            zzas(this.zzbuq - this.zzcey);
            throw zzzf.zzyw();
        }
        if (i <= this.zzcex - this.zzcey) {
            this.zzcey += i;
            return;
        }
        throw zzzf.zzyw();
    }
}
