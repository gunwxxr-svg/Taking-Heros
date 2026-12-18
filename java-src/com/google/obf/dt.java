package com.google.obf;

import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.outfit7.engine.sound.SuperstarSound;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dt {
    private static final String[] h = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] i = {SuperstarSound.DEFAULT_SAMPLE_RATE, 48000, 32000};
    private static final int[] j = {32, 64, 96, 128, GridNativeAdView.MIN_CELL_SIZE_IN_DP, PsExtractor.AUDIO_STREAM, 224, 256, 288, FetchService.ACTION_LOGGING, 352, 384, 416, 448};
    private static final int[] k = {32, 48, 56, 64, 80, 96, 112, 128, 144, GridNativeAdView.MIN_CELL_SIZE_IN_DP, 176, PsExtractor.AUDIO_STREAM, 224, 256};
    private static final int[] l = {32, 48, 56, 64, 80, 96, 112, 128, GridNativeAdView.MIN_CELL_SIZE_IN_DP, PsExtractor.AUDIO_STREAM, 224, 256, FetchService.ACTION_LOGGING, 384};
    private static final int[] m = {32, 40, 48, 56, 64, 80, 96, 112, 128, GridNativeAdView.MIN_CELL_SIZE_IN_DP, PsExtractor.AUDIO_STREAM, 224, 256, FetchService.ACTION_LOGGING};
    private static final int[] n = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, GridNativeAdView.MIN_CELL_SIZE_IN_DP};
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public static int a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = i[i6];
        if (i3 == 2) {
            i7 = i9 / 2;
        } else {
            i7 = i3 == 0 ? i9 / 4 : i9;
        }
        int i10 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? j[i5 - 1] : k[i5 - 1]) * 12000) / i7) + i10) * 4;
        }
        if (i3 == 3) {
            i8 = i4 == 2 ? l[i5 - 1] : m[i5 - 1];
        } else {
            i8 = n[i5 - 1];
        }
        if (i3 == 3) {
            return ((144000 * i8) / i7) + i10;
        }
        return (((i4 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000) * i8) / i7) + i10;
    }

    public static boolean a(int i2, dt dtVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) == -2097152 && (i3 = (i2 >>> 19) & 3) != 1 && (i4 = (i2 >>> 17) & 3) != 0) {
            int i8 = (i2 >>> 12) & 15;
            if (i8 == 0 || i8 == 15) {
                return false;
            }
            int i9 = (i2 >>> 10) & 3;
            if (i9 == 3) {
                return false;
            }
            int i10 = i[i9];
            if (i3 == 2) {
                i10 /= 2;
            } else if (i3 == 0) {
                i10 /= 4;
            }
            int i11 = (i2 >>> 9) & 1;
            if (i4 == 3) {
                i7 = i3 == 3 ? j[i8 - 1] : k[i8 - 1];
                i6 = (((i7 * 12000) / i10) + i11) * 4;
                i5 = 384;
            } else if (i3 == 3) {
                i7 = i4 == 2 ? l[i8 - 1] : m[i8 - 1];
                i5 = 1152;
                i6 = i11 + ((144000 * i7) / i10);
            } else {
                int i12 = n[i8 - 1];
                i5 = i4 == 1 ? 576 : 1152;
                i6 = i11 + (((i4 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000) * i12) / i10);
                i7 = i12;
            }
            dtVar.a(i3, h[3 - i4], i6, i10, ((i2 >> 6) & 3) == 3 ? 1 : 2, i7 * 1000, i5);
            return true;
        }
        return false;
    }

    private void a(int i2, String str, int i3, int i4, int i5, int i6, int i7) {
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }
}
