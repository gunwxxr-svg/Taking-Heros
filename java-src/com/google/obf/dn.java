package com.google.obf;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.outfit7.engine.sound.SuperstarSound;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dn {
    private static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, SuperstarSound.DEFAULT_SAMPLE_RATE, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] c = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final dv d = new dv();

    public static q a(byte[] bArr, String str, long j, String str2) {
        dv dvVar = d;
        dvVar.a(bArr);
        dvVar.b(60);
        int i = a[dvVar.c(6)];
        int i2 = b[dvVar.c(4)];
        int iC = dvVar.c(5);
        int i3 = iC >= c.length ? -1 : (c[iC] * 1000) / 2;
        dvVar.b(10);
        return q.a(str, MimeTypes.AUDIO_DTS, i3, -1, j, i + (dvVar.c(2) > 0 ? 1 : 0), i2, null, str2);
    }

    public static int a(byte[] bArr) {
        return ((((bArr[4] & 1) << 6) | ((bArr[5] & 252) >> 2)) + 1) * 32;
    }

    public static int a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        return ((((byteBuffer.get(iPosition + 5) & 252) >> 2) | ((byteBuffer.get(iPosition + 4) & 1) << 6)) + 1) * 32;
    }

    public static int b(byte[] bArr) {
        return (((bArr[5] & 2) << 12) | ((bArr[6] & 255) << 4) | ((bArr[7] & 240) >> 4)) + 1;
    }
}
