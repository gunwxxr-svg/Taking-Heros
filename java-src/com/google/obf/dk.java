package com.google.obf;

import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.engine.sound.SuperstarSound;
import com.tonyodev.fetch.FetchService;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dk {
    private static final int[] a = {1, 2, 3, 6};
    private static final int[] b = {48000, SuperstarSound.DEFAULT_SAMPLE_RATE, 32000};
    private static final int[] c = {24000, 22050, 16000};
    private static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, GridNativeAdView.MIN_CELL_SIZE_IN_DP, PsExtractor.AUDIO_STREAM, 224, 256, FetchService.ACTION_LOGGING, 384, 448, 512, 576, 640};
    private static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, IronSourceConstants.BANNER_RELOADED_AD_READY, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static q a(dw dwVar, String str, long j, String str2) {
        int i = b[(dwVar.f() & PsExtractor.AUDIO_STREAM) >> 6];
        int iF = dwVar.f();
        int i2 = d[(iF & 56) >> 3];
        if ((iF & 4) != 0) {
            i2++;
        }
        return q.a(str, "audio/ac3", -1, -1, j, i2, i, null, str2);
    }

    public static q b(dw dwVar, String str, long j, String str2) {
        dwVar.d(2);
        int i = b[(dwVar.f() & PsExtractor.AUDIO_STREAM) >> 6];
        int iF = dwVar.f();
        int i2 = d[(iF & 14) >> 1];
        if ((iF & 1) != 0) {
            i2++;
        }
        return q.a(str, "audio/eac3", -1, -1, j, i2, i, null, str2);
    }

    public static q a(dv dvVar, String str, long j, String str2) {
        dvVar.b(32);
        int iC = dvVar.c(2);
        dvVar.b(14);
        int iC2 = dvVar.c(3);
        if ((iC2 & 1) != 0 && iC2 != 1) {
            dvVar.b(2);
        }
        if ((iC2 & 4) != 0) {
            dvVar.b(2);
        }
        if (iC2 == 2) {
            dvVar.b(2);
        }
        return q.a(str, "audio/ac3", -1, -1, j, d[iC2] + (dvVar.b() ? 1 : 0), b[iC], null, str2);
    }

    public static q b(dv dvVar, String str, long j, String str2) {
        int i;
        dvVar.b(32);
        int iC = dvVar.c(2);
        if (iC == 3) {
            i = c[dvVar.c(2)];
        } else {
            dvVar.b(2);
            i = b[iC];
        }
        return q.a(str, "audio/eac3", -1, -1, j, d[dvVar.c(3)] + (dvVar.b() ? 1 : 0), i, null, str2);
    }

    public static int a(byte[] bArr) {
        return a((bArr[4] & 192) >> 6, bArr[4] & 63);
    }

    public static int b(byte[] bArr) {
        return (((bArr[2] & 7) << 8) + (bArr[3] & 255) + 1) * 2;
    }

    public static int a() {
        return 1536;
    }

    public static int c(byte[] bArr) {
        return (((bArr[4] & 192) >> 6) == 3 ? 6 : a[(bArr[4] & 48) >> 4]) * 256;
    }

    public static int a(ByteBuffer byteBuffer) {
        return (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) == 3 ? 6 : a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4]) * 256;
    }

    private static int a(int i, int i2) {
        int i3 = b[i];
        if (i3 == 44100) {
            return (f[i2 / 2] + (i2 % 2)) * 2;
        }
        int i4 = e[i2 / 2];
        if (i3 == 32000) {
            return i4 * 6;
        }
        return i4 * 4;
    }
}
