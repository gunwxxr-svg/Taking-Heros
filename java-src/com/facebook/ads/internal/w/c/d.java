package com.facebook.ads.internal.w.c;

import android.graphics.Bitmap;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import mf.org.apache.xerces.xs.XSSimpleTypeDefinition;

/* JADX INFO: loaded from: classes2.dex */
class d implements com.facebook.ads.internal.w.c.a {
    private static final short[] a = null;
    private static final byte[] b = null;

    private static class a implements Callable<Void> {
        private final int[] a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;

        public a(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = iArr;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            d.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            return null;
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/c/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/c/d;-><clinit>()V");
            safedk_d_clinit_124394df7430ae6fe479b76036538b1e();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/c/d;-><clinit>()V");
        }
    }

    d() {
    }

    static /* synthetic */ void a(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i - 1;
        int i8 = i2 - 1;
        int i9 = (i3 * 2) + 1;
        short s = a[i3];
        byte b2 = b[i3];
        int[] iArr2 = new int[i9];
        if (i6 != 1) {
            if (i6 == 2) {
                int i10 = ((i5 + 1) * i) / i4;
                for (int i11 = (i5 * i) / i4; i11 < i10; i11++) {
                    long j = 0;
                    long j2 = 0;
                    long j3 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    long j6 = 0;
                    for (int i12 = 0; i12 <= i3; i12++) {
                        iArr2[i12] = iArr[i11];
                        j6 += (long) (((iArr[i11] >>> 16) & 255) * (i12 + 1));
                        j5 += (long) (((iArr[i11] >>> 8) & 255) * (i12 + 1));
                        j4 += (long) ((iArr[i11] & 255) * (i12 + 1));
                        j3 += (long) ((iArr[i11] >>> 16) & 255);
                        j2 += (long) ((iArr[i11] >>> 8) & 255);
                        j += (long) (iArr[i11] & 255);
                    }
                    long j7 = 0;
                    long j8 = 0;
                    long j9 = 0;
                    int i13 = i11;
                    for (int i14 = 1; i14 <= i3; i14++) {
                        if (i14 <= i8) {
                            i13 += i;
                        }
                        iArr2[i14 + i3] = iArr[i13];
                        j6 += (long) (((iArr[i13] >>> 16) & 255) * ((i3 + 1) - i14));
                        j5 += (long) (((iArr[i13] >>> 8) & 255) * ((i3 + 1) - i14));
                        j4 += (long) ((iArr[i13] & 255) * ((i3 + 1) - i14));
                        j9 += (long) ((iArr[i13] >>> 16) & 255);
                        j8 += (long) ((iArr[i13] >>> 8) & 255);
                        j7 += (long) (iArr[i13] & 255);
                    }
                    int i15 = i3 > i8 ? i8 : i3;
                    int i16 = (i15 * i) + i11;
                    int i17 = 0;
                    int i18 = i11;
                    int i19 = i3;
                    int i20 = i15;
                    while (i17 < i2) {
                        iArr[i18] = (int) (((long) (iArr[i18] & (-16777216))) | ((((((long) s) * j6) >>> b2) & 255) << 16) | ((((((long) s) * j5) >>> b2) & 255) << 8) | (((((long) s) * j4) >>> b2) & 255));
                        i18 += i;
                        long j10 = j6 - j3;
                        long j11 = j5 - j2;
                        long j12 = j4 - j;
                        int i21 = (i19 + i9) - i3;
                        if (i21 >= i9) {
                            i21 -= i9;
                        }
                        long j13 = j3 - ((long) ((iArr2[i21] >>> 16) & 255));
                        long j14 = j2 - ((long) ((iArr2[i21] >>> 8) & 255));
                        long j15 = j - ((long) (iArr2[i21] & 255));
                        if (i20 < i8) {
                            i16 += i;
                            i20++;
                        }
                        iArr2[i21] = iArr[i16];
                        long j16 = j9 + ((long) ((iArr[i16] >>> 16) & 255));
                        long j17 = j8 + ((long) ((iArr[i16] >>> 8) & 255));
                        long j18 = j7 + ((long) (iArr[i16] & 255));
                        j6 = j10 + j16;
                        j5 = j11 + j17;
                        j4 = j12 + j18;
                        int i22 = i19 + 1;
                        if (i22 >= i9) {
                            i22 = 0;
                        }
                        j3 = j13 + ((long) ((iArr2[i22] >>> 16) & 255));
                        j2 = j14 + ((long) ((iArr2[i22] >>> 8) & 255));
                        j = j15 + ((long) (iArr2[i22] & 255));
                        j9 = j16 - ((long) ((iArr2[i22] >>> 16) & 255));
                        j8 = j17 - ((long) ((iArr2[i22] >>> 8) & 255));
                        j7 = j18 - ((long) (iArr2[i22] & 255));
                        i17++;
                        i19 = i22;
                    }
                }
                return;
            }
            return;
        }
        int i23 = (i5 * i2) / i4;
        int i24 = ((i5 + 1) * i2) / i4;
        while (true) {
            int i25 = i23;
            if (i25 >= i24) {
                return;
            }
            int i26 = i * i25;
            long j19 = 0;
            long j20 = 0;
            long j21 = 0;
            long j22 = 0;
            long j23 = 0;
            long j24 = 0;
            for (int i27 = 0; i27 <= i3; i27++) {
                iArr2[i27] = iArr[i26];
                j24 += (long) (((iArr[i26] >>> 16) & 255) * (i27 + 1));
                j23 += (long) (((iArr[i26] >>> 8) & 255) * (i27 + 1));
                j22 += (long) ((iArr[i26] & 255) * (i27 + 1));
                j21 += (long) ((iArr[i26] >>> 16) & 255);
                j20 += (long) ((iArr[i26] >>> 8) & 255);
                j19 += (long) (iArr[i26] & 255);
            }
            long j25 = 0;
            long j26 = 0;
            long j27 = 0;
            for (int i28 = 1; i28 <= i3; i28++) {
                if (i28 <= i7) {
                    i26++;
                }
                iArr2[i28 + i3] = iArr[i26];
                j24 += (long) (((iArr[i26] >>> 16) & 255) * ((i3 + 1) - i28));
                j23 += (long) (((iArr[i26] >>> 8) & 255) * ((i3 + 1) - i28));
                j22 += (long) ((iArr[i26] & 255) * ((i3 + 1) - i28));
                j27 += (long) ((iArr[i26] >>> 16) & 255);
                j26 += (long) ((iArr[i26] >>> 8) & 255);
                j25 += (long) (iArr[i26] & 255);
            }
            int i29 = i3 > i7 ? i7 : i3;
            int i30 = (i25 * i) + i29;
            int i31 = i25 * i;
            int i32 = 0;
            int i33 = i3;
            int i34 = i29;
            while (i32 < i) {
                iArr[i31] = (int) (((long) (iArr[i31] & (-16777216))) | ((((((long) s) * j24) >>> b2) & 255) << 16) | ((((((long) s) * j23) >>> b2) & 255) << 8) | (((((long) s) * j22) >>> b2) & 255));
                i31++;
                long j28 = j24 - j21;
                long j29 = j23 - j20;
                long j30 = j22 - j19;
                int i35 = (i33 + i9) - i3;
                if (i35 >= i9) {
                    i35 -= i9;
                }
                long j31 = j21 - ((long) ((iArr2[i35] >>> 16) & 255));
                long j32 = j20 - ((long) ((iArr2[i35] >>> 8) & 255));
                long j33 = j19 - ((long) (iArr2[i35] & 255));
                if (i34 < i7) {
                    i30++;
                    i34++;
                }
                iArr2[i35] = iArr[i30];
                long j34 = j27 + ((long) ((iArr[i30] >>> 16) & 255));
                long j35 = j26 + ((long) ((iArr[i30] >>> 8) & 255));
                long j36 = j25 + ((long) (iArr[i30] & 255));
                j24 = j28 + j34;
                j23 = j29 + j35;
                j22 = j30 + j36;
                int i36 = i33 + 1;
                if (i36 >= i9) {
                    i36 = 0;
                }
                j21 = j31 + ((long) ((iArr2[i36] >>> 16) & 255));
                j20 = j32 + ((long) ((iArr2[i36] >>> 8) & 255));
                j19 = j33 + ((long) (iArr2[i36] & 255));
                j27 = j34 - ((long) ((iArr2[i36] >>> 16) & 255));
                j26 = j35 - ((long) ((iArr2[i36] >>> 8) & 255));
                j25 = j36 - ((long) (iArr2[i36] & 255));
                i32++;
                i33 = i36;
            }
            i23 = i25 + 1;
        }
    }

    static void safedk_d_clinit_124394df7430ae6fe479b76036538b1e() {
        a = new short[]{XSSimpleTypeDefinition.FACET_TOTALDIGITS, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 456, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 328, 456, 335, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 405, 328, 271, 456, 388, 335, 292, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 454, 405, 364, 328, 298, 271, 496, 456, 420, 388, 360, 335, 312, 292, 273, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 482, 454, 428, 405, 383, 364, 345, 328, 312, 298, 284, 271, 259, 496, 475, 456, 437, 420, 404, 388, 374, 360, 347, 335, 323, 312, 302, 292, 282, 273, 265, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 497, 482, 468, 454, 441, 428, 417, 405, 394, 383, 373, 364, 354, 345, 337, 328, 320, 312, 305, 298, 291, 284, 278, 271, 265, 259, 507, 496, 485, 475, 465, 456, 446, 437, 428, 420, 412, 404, 396, 388, 381, 374, 367, 360, 354, 347, 341, 335, 329, 323, 318, 312, 307, 302, 297, 292, 287, 282, 278, 273, 269, 265, 261, XSSimpleTypeDefinition.FACET_TOTALDIGITS, 505, 497, 489, 482, 475, 468, 461, 454, 447, 441, 435, 428, 422, 417, 411, 405, 399, 394, 389, 383, 378, 373, 368, 364, 359, 354, 350, 345, 341, 337, 332, 328, 324, 320, 316, 312, 309, 305, 301, 298, 294, 291, 287, 284, 281, 278, 274, 271, 268, 265, 262, 259, 257, 507, 501, 496, 491, 485, 480, 475, 470, 465, 460, 456, 451, 446, 442, 437, 433, 428, 424, 420, 416, 412, 408, 404, 400, 396, 392, 388, 385, 381, 377, 374, 370, 367, 363, 360, 357, 354, 350, 347, 344, 341, 338, 335, 332, 329, 326, 323, 320, 318, 315, 312, 310, 307, 304, 302, 299, 297, 294, 292, 289, 287, 285, 282, 280, 278, 275, 273, 271, 269, 267, 265, 263, 261, 259};
        b = new byte[]{9, 11, 12, 13, 13, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24};
    }

    @Override // com.facebook.ads.internal.w.c.a
    public Bitmap a(Bitmap bitmap, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        try {
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int i = f.a;
            ArrayList arrayList = new ArrayList(i);
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new a(iArr, width, height, (int) f, i, i2, 1));
                arrayList2.add(new a(iArr, width, height, (int) f, i, i2, 2));
            }
            try {
                f.b.invokeAll(arrayList);
                try {
                    f.b.invokeAll(arrayList2);
                    try {
                        return Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_8888);
                    } catch (OutOfMemoryError e) {
                        return null;
                    }
                } catch (InterruptedException e2) {
                    return null;
                }
            } catch (InterruptedException e3) {
                return null;
            }
        } catch (OutOfMemoryError e4) {
            return null;
        }
    }
}
