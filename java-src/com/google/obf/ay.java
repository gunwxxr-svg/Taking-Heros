package com.google.obf;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class ay {
    private static final int a = ea.c("ID3");
    private static final Charset[] b = {Charset.forName("ISO-8859-1"), Charset.forName("UTF-16LE"), Charset.forName("UTF-16BE"), Charset.forName("UTF-8")};

    public static an a(ak akVar) throws InterruptedException, IOException {
        dw dwVar = new dw(10);
        an anVarA = null;
        int i = 0;
        while (true) {
            akVar.c(dwVar.a, 0, 10);
            dwVar.c(0);
            if (dwVar.j() != a) {
                akVar.a();
                akVar.c(i);
                return anVarA;
            }
            int iF = dwVar.f();
            int iF2 = dwVar.f();
            int iF3 = dwVar.f();
            int iR = dwVar.r();
            if (anVarA == null && a(iF, iF2, iF3, iR)) {
                byte[] bArr = new byte[iR];
                akVar.c(bArr, 0, iR);
                anVarA = a(new dw(bArr), iF, iF3);
            } else {
                akVar.c(iR);
            }
            i += iR + 10;
        }
    }

    private static boolean a(int i, int i2, int i3, int i4) {
        return i2 != 255 && i >= 2 && i <= 4 && i4 <= 3145728 && (i != 2 || ((i3 & 63) == 0 && (i3 & 64) == 0)) && ((i != 3 || (i3 & 31) == 0) && (i != 4 || (i3 & 15) == 0));
    }

    private static an a(dw dwVar, int i, int i2) {
        an anVarA;
        int iS;
        b(dwVar, i, i2);
        dwVar.c(0);
        if (i == 3 && (i2 & 64) != 0) {
            if (dwVar.b() >= 4 && (iS = dwVar.s()) <= dwVar.b()) {
                if (iS >= 6) {
                    dwVar.d(2);
                    int iS2 = dwVar.s();
                    dwVar.c(4);
                    dwVar.b(dwVar.c() - iS2);
                    if (dwVar.b() < iS) {
                        return null;
                    }
                }
                dwVar.d(iS);
            }
            return null;
        }
        if (i == 4 && (i2 & 64) != 0) {
            if (dwVar.b() < 4) {
                return null;
            }
            int iR = dwVar.r();
            if (iR < 6 || iR > dwVar.b() + 4) {
                return null;
            }
            dwVar.c(iR);
        }
        while (true) {
            Pair<String, String> pairA = a(i, dwVar);
            if (pairA == null) {
                return null;
            }
            if (((String) pairA.first).length() > 3 && (anVarA = an.a(((String) pairA.first).substring(3), (String) pairA.second)) != null) {
                return anVarA;
            }
        }
    }

    private static Pair<String, String> a(int i, dw dwVar) {
        int iR;
        while (true) {
            if (i == 2) {
                if (dwVar.b() < 6) {
                    return null;
                }
                String strA = dwVar.a(3, Charset.forName(C.ASCII_NAME));
                if (strA.equals("\u0000\u0000\u0000") || (iR = dwVar.j()) == 0 || iR > dwVar.b()) {
                    return null;
                }
                if (strA.equals("COM")) {
                    break;
                }
                dwVar.d(iR);
            } else {
                if (dwVar.b() < 10) {
                    return null;
                }
                String strA2 = dwVar.a(4, Charset.forName(C.ASCII_NAME));
                if (!strA2.equals("\u0000\u0000\u0000\u0000")) {
                    iR = i == 4 ? dwVar.r() : dwVar.s();
                    if (iR != 0 && iR <= dwVar.b() - 2) {
                        int iG = dwVar.g();
                        if (!((i == 4 && (iG & 12) != 0) || (i == 3 && (iG & PsExtractor.AUDIO_STREAM) != 0)) && strA2.equals(CommentFrame.ID)) {
                            break;
                        }
                        dwVar.d(iR);
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            }
        }
        int iF = dwVar.f();
        if (iF < 0 || iF >= b.length) {
            return null;
        }
        String[] strArrSplit = dwVar.a(iR - 1, b[iF]).split("\u0000");
        return strArrSplit.length == 2 ? Pair.create(strArrSplit[0], strArrSplit[1]) : null;
    }

    private static boolean b(dw dwVar, int i, int i2) {
        if (i != 4) {
            if ((i2 & 128) != 0) {
                byte[] bArr = dwVar.a;
                int length = bArr.length;
                for (int i3 = 0; i3 + 1 < length; i3++) {
                    if ((bArr[i3] & 255) == 255 && bArr[i3 + 1] == 0) {
                        System.arraycopy(bArr, i3 + 2, bArr, i3 + 1, (length - i3) - 2);
                        length--;
                    }
                }
                dwVar.b(length);
            }
        } else if (a(dwVar, false)) {
            b(dwVar, false);
        } else {
            if (!a(dwVar, true)) {
                return false;
            }
            b(dwVar, true);
        }
        return true;
    }

    private static boolean a(dw dwVar, boolean z) {
        dwVar.c(0);
        while (dwVar.b() >= 10 && dwVar.m() != 0) {
            long jK = dwVar.k();
            if (!z) {
                if ((8421504 & jK) != 0) {
                    return false;
                }
                jK = (((jK >> 24) & 127) << 21) | (jK & 127) | (((jK >> 8) & 127) << 7) | (((jK >> 16) & 127) << 14);
            }
            if (jK > dwVar.b() - 2) {
                return false;
            }
            if ((dwVar.g() & 1) != 0 && dwVar.b() < 4) {
                return false;
            }
            dwVar.d((int) jK);
        }
        return true;
    }

    private static void b(dw dwVar, boolean z) {
        int i;
        int i2;
        int i3;
        dwVar.c(0);
        byte[] bArr = dwVar.a;
        while (dwVar.b() >= 10 && dwVar.m() != 0) {
            int iS = z ? dwVar.s() : dwVar.r();
            int iG = dwVar.g();
            if ((iG & 1) != 0) {
                int iD = dwVar.d();
                System.arraycopy(bArr, iD + 4, bArr, iD, dwVar.b() - 4);
                i2 = iS - 4;
                i = iG & (-2);
                dwVar.b(dwVar.c() - 4);
            } else {
                i = iG;
                i2 = iS;
            }
            if ((i & 2) != 0) {
                int iD2 = dwVar.d() + 1;
                int i4 = 0;
                int i5 = iD2;
                int i6 = iD2;
                while (i4 + 1 < i2) {
                    if ((bArr[i6 - 1] & 255) == 255 && bArr[i6] == 0) {
                        i6++;
                        i2--;
                    }
                    bArr[i5] = bArr[i6];
                    i4++;
                    i5++;
                    i6++;
                }
                dwVar.b(dwVar.c() - (i6 - i5));
                System.arraycopy(bArr, i6, bArr, i5, dwVar.b() - i6);
                i3 = i & (-3);
            } else {
                i3 = i;
            }
            if (i3 != iG || z) {
                int iD3 = dwVar.d() - 6;
                a(bArr, iD3, i2);
                bArr[iD3 + 4] = (byte) (i3 >> 8);
                bArr[iD3 + 5] = (byte) (i3 & 255);
            }
            dwVar.d(i2);
        }
    }

    private static void a(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) ((i2 >> 21) & 127);
        bArr[i + 1] = (byte) ((i2 >> 14) & 127);
        bArr[i + 2] = (byte) ((i2 >> 7) & 127);
        bArr[i + 3] = (byte) (i2 & 127);
    }
}
