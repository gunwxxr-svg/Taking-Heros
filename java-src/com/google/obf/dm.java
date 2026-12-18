package com.google.obf;

import android.util.Pair;
import com.outfit7.engine.sound.SuperstarSound;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dm {
    private static final byte[] a = {0, 0, 0, 1};
    private static final int[] b = {96000, 88200, 64000, 48000, SuperstarSound.DEFAULT_SAMPLE_RATE, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static Pair<Integer, Integer> a(byte[] bArr) {
        int iC;
        dv dvVar = new dv(bArr);
        int iC2 = dvVar.c(5);
        int iC3 = dvVar.c(4);
        if (iC3 == 15) {
            iC = dvVar.c(24);
        } else {
            dl.a(iC3 < 13);
            iC = b[iC3];
        }
        int iC4 = dvVar.c(4);
        if (iC2 == 5 || iC2 == 29) {
            int iC5 = dvVar.c(4);
            if (iC5 == 15) {
                iC = dvVar.c(24);
            } else {
                dl.a(iC5 < 13);
                iC = b[iC5];
            }
            if (dvVar.c(5) == 22) {
                iC4 = dvVar.c(4);
            }
        }
        int i = c[iC4];
        dl.a(i != -1);
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(i));
    }

    public static byte[] a(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[a.length + i2];
        System.arraycopy(a, 0, bArr2, 0, a.length);
        System.arraycopy(bArr, i, bArr2, a.length, i2);
        return bArr2;
    }
}
