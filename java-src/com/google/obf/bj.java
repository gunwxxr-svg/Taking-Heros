package com.google.obf;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bj {
    private static final int[] a = {ea.c("isom"), ea.c("iso2"), ea.c("iso3"), ea.c("iso4"), ea.c("iso5"), ea.c("iso6"), ea.c("avc1"), ea.c("hvc1"), ea.c("hev1"), ea.c("mp41"), ea.c("mp42"), ea.c("3g2a"), ea.c("3g2b"), ea.c("3gr6"), ea.c("3gs6"), ea.c("3ge6"), ea.c("3gg6"), ea.c("M4V "), ea.c("M4A "), ea.c("f4v "), ea.c("kddi"), ea.c("M4VP"), ea.c("qt  "), ea.c("MSNV")};

    public static boolean a(ak akVar) throws InterruptedException, IOException {
        return a(akVar, true);
    }

    public static boolean b(ak akVar) throws InterruptedException, IOException {
        return a(akVar, false);
    }

    private static boolean a(ak akVar, boolean z) throws InterruptedException, IOException {
        long jD = akVar.d();
        if (jD == -1 || jD > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            jD = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        int i = (int) jD;
        dw dwVar = new dw(64);
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        while (i2 < i) {
            int i3 = 8;
            akVar.c(dwVar.a, 0, 8);
            dwVar.c(0);
            long jK = dwVar.k();
            int iM = dwVar.m();
            if (jK == 1) {
                i3 = 16;
                akVar.c(dwVar.a, 8, 8);
                jK = dwVar.u();
            }
            if (jK < i3) {
                return false;
            }
            i2 += i3;
            if (iM != bc.B) {
                if (iM == bc.K || iM == bc.M) {
                    z3 = true;
                    break;
                }
                if ((((long) i2) + jK) - ((long) i3) >= i) {
                    break;
                }
                int i4 = (int) (jK - ((long) i3));
                int i5 = i2 + i4;
                if (iM == bc.a) {
                    if (i4 < 8) {
                        return false;
                    }
                    if (dwVar.e() < i4) {
                        dwVar.a(new byte[i4], i4);
                    }
                    akVar.c(dwVar.a, 0, i4);
                    int i6 = i4 / 4;
                    for (int i7 = 0; i7 < i6; i7++) {
                        if (i7 == 1) {
                            dwVar.d(4);
                        } else if (a(dwVar.m())) {
                            z2 = true;
                            break;
                        }
                    }
                    if (!z2) {
                        return false;
                    }
                } else if (i4 != 0) {
                    akVar.c(i4);
                }
                i2 = i5;
            }
        }
        return z2 && z == z3;
    }

    private static boolean a(int i) {
        if ((i >>> 8) == ea.c("3gp")) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
