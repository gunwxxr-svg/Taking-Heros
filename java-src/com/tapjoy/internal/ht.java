package com.tapjoy.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class ht implements hu, hv, Cloneable {
    private static final byte[] c = null;
    ia a;
    long b;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ht;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ht;-><clinit>()V");
            safedk_ht_clinit_e1025b44e5129258f570aab89055b633();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ht;-><clinit>()V");
        }
    }

    static void safedk_ht_clinit_e1025b44e5129258f570aab89055b633() {
        c = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    }

    @Override // com.tapjoy.internal.hu
    public final hu a() {
        return this;
    }

    @Override // com.tapjoy.internal.hv
    public final boolean b() {
        return this.b == 0;
    }

    @Override // com.tapjoy.internal.hv
    public final void a(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // com.tapjoy.internal.hv
    public final byte c() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        ia iaVar = this.a;
        int i = iaVar.b;
        int i2 = iaVar.c;
        int i3 = i + 1;
        byte b = iaVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = iaVar.a();
            ib.a(iaVar);
        } else {
            iaVar.b = i3;
        }
        return b;
    }

    public final int d() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        ia iaVar = this.a;
        int i = iaVar.b;
        int i2 = iaVar.c;
        if (i2 - i < 4) {
            return ((c() & 255) << 24) | ((c() & 255) << 16) | ((c() & 255) << 8) | (c() & 255);
        }
        byte[] bArr = iaVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = iaVar.a();
            ib.a(iaVar);
            return i9;
        }
        iaVar.b = i8;
        return i9;
    }

    @Override // com.tapjoy.internal.hv
    public final int e() {
        return ig.a(d());
    }

    @Override // com.tapjoy.internal.hv
    public final hw b(long j) {
        return new hw(g(j));
    }

    @Override // com.tapjoy.internal.hv
    public final String c(long j) {
        Charset charset = ig.a;
        ig.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        ia iaVar = this.a;
        if (((long) iaVar.b) + j > iaVar.c) {
            return new String(g(j), charset);
        }
        String str = new String(iaVar.a, iaVar.b, (int) j, charset);
        iaVar.b = (int) (((long) iaVar.b) + j);
        this.b -= j;
        if (iaVar.b != iaVar.c) {
            return str;
        }
        this.a = iaVar.a();
        ib.a(iaVar);
        return str;
    }

    public final byte[] g() {
        try {
            return g(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    private byte[] g(long j) throws EOFException {
        ig.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    private void a(byte[] bArr) throws EOFException {
        int iMin;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < bArr.length) {
                int length = bArr.length - i2;
                ig.a(bArr.length, i2, length);
                ia iaVar = this.a;
                if (iaVar == null) {
                    iMin = -1;
                } else {
                    iMin = Math.min(length, iaVar.c - iaVar.b);
                    System.arraycopy(iaVar.a, iaVar.b, bArr, i2, iMin);
                    iaVar.b += iMin;
                    this.b -= (long) iMin;
                    if (iaVar.b == iaVar.c) {
                        this.a = iaVar.a();
                        ib.a(iaVar);
                    }
                }
                if (iMin == -1) {
                    throw new EOFException();
                }
                i = iMin + i2;
            } else {
                return;
            }
        }
    }

    @Override // com.tapjoy.internal.hv
    public final void d(long j) throws EOFException {
        while (j > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, this.a.c - this.a.b);
            this.b -= (long) iMin;
            j -= (long) iMin;
            ia iaVar = this.a;
            iaVar.b = iMin + iaVar.b;
            if (this.a.b == this.a.c) {
                ia iaVar2 = this.a;
                this.a = iaVar2.a();
                ib.a(iaVar2);
            }
        }
    }

    @Override // com.tapjoy.internal.hu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ht b(hw hwVar) {
        if (hwVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        hwVar.a(this);
        return this;
    }

    @Override // com.tapjoy.internal.hu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ht b(String str) {
        int length = str.length();
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (length < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + length + " < 0");
        }
        if (length > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + length + " > " + str.length());
        }
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                ia iaVarC = c(1);
                byte[] bArr = iaVarC.a;
                int i2 = iaVarC.c - i;
                int iMin = Math.min(length, 8192 - i2);
                int i3 = i + 1;
                bArr[i + i2] = (byte) cCharAt;
                while (i3 < iMin) {
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i3 + i2] = (byte) cCharAt2;
                    i3++;
                }
                int i4 = (i3 + i2) - iaVarC.c;
                iaVarC.c += i4;
                this.b += (long) i4;
                i = i3;
            } else if (cCharAt < 2048) {
                e((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                e((cCharAt & '?') | 128);
                i++;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                e((cCharAt >> '\f') | 224);
                e(((cCharAt >> 6) & 63) | 128);
                e((cCharAt & '?') | 128);
                i++;
            } else {
                char cCharAt3 = i + 1 < length ? str.charAt(i + 1) : (char) 0;
                if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                    e(63);
                    i++;
                } else {
                    int i5 = ((cCharAt3 & 9215) | ((cCharAt & 10239) << 10)) + 65536;
                    e((i5 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                    e(((i5 >> 12) & 63) | 128);
                    e(((i5 >> 6) & 63) | 128);
                    e((i5 & 63) | 128);
                    i += 2;
                }
            }
        }
        return this;
    }

    public final ht a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        ig.a(bArr.length, 0L, i2);
        int i3 = i2 + 0;
        while (i < i3) {
            ia iaVarC = c(1);
            int iMin = Math.min(i3 - i, 8192 - iaVarC.c);
            System.arraycopy(bArr, i, iaVarC.a, iaVarC.c, iMin);
            i += iMin;
            iaVarC.c = iMin + iaVarC.c;
        }
        this.b += (long) i2;
        return this;
    }

    @Override // com.tapjoy.internal.hu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ht e(int i) {
        ia iaVarC = c(1);
        byte[] bArr = iaVarC.a;
        int i2 = iaVarC.c;
        iaVarC.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.tapjoy.internal.hu
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ht d(int i) {
        int iA = ig.a(i);
        ia iaVarC = c(4);
        byte[] bArr = iaVarC.a;
        int i2 = iaVarC.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((iA >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((iA >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((iA >>> 8) & 255);
        bArr[i5] = (byte) (iA & 255);
        iaVarC.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // com.tapjoy.internal.hu
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ht f(long j) {
        long jA = ig.a(j);
        ia iaVarC = c(8);
        byte[] bArr = iaVarC.a;
        int i = iaVarC.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((jA >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((jA >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((jA >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((jA >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((jA >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((jA >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((jA >>> 8) & 255);
        bArr[i8] = (byte) (jA & 255);
        iaVarC.c = i8 + 1;
        this.b += 8;
        return this;
    }

    final ia c(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        if (this.a == null) {
            this.a = ib.a();
            ia iaVar = this.a;
            ia iaVar2 = this.a;
            ia iaVar3 = this.a;
            iaVar2.g = iaVar3;
            iaVar.f = iaVar3;
            return iaVar3;
        }
        ia iaVar4 = this.a.g;
        if (iaVar4.c + i > 8192 || !iaVar4.e) {
            return iaVar4.a(ib.a());
        }
        return iaVar4;
    }

    @Override // com.tapjoy.internal.id
    public final void a(ht htVar, long j) {
        ia iaVarA;
        if (htVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (htVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        ig.a(htVar.b, 0L, j);
        while (j > 0) {
            if (j < htVar.a.c - htVar.a.b) {
                ia iaVar = this.a != null ? this.a.g : null;
                if (iaVar != null && iaVar.e) {
                    if ((((long) iaVar.c) + j) - ((long) (iaVar.d ? 0 : iaVar.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        htVar.a.a(iaVar, (int) j);
                        htVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                ia iaVar2 = htVar.a;
                int i = (int) j;
                if (i <= 0 || i > iaVar2.c - iaVar2.b) {
                    throw new IllegalArgumentException();
                }
                if (i >= 1024) {
                    iaVarA = new ia(iaVar2);
                } else {
                    iaVarA = ib.a();
                    System.arraycopy(iaVar2.a, iaVar2.b, iaVarA.a, 0, i);
                }
                iaVarA.c = iaVarA.b + i;
                iaVar2.b = i + iaVar2.b;
                iaVar2.g.a(iaVarA);
                htVar.a = iaVarA;
            }
            ia iaVar3 = htVar.a;
            long j2 = iaVar3.c - iaVar3.b;
            htVar.a = iaVar3.a();
            if (this.a == null) {
                this.a = iaVar3;
                ia iaVar4 = this.a;
                ia iaVar5 = this.a;
                ia iaVar6 = this.a;
                iaVar5.g = iaVar6;
                iaVar4.f = iaVar6;
            } else {
                ia iaVarA2 = this.a.g.a(iaVar3);
                if (iaVarA2.g == iaVarA2) {
                    throw new IllegalStateException();
                }
                if (iaVarA2.g.e) {
                    int i2 = iaVarA2.c - iaVarA2.b;
                    if (i2 <= (iaVarA2.g.d ? 0 : iaVarA2.g.b) + (8192 - iaVarA2.g.c)) {
                        iaVarA2.a(iaVarA2.g, i2);
                        iaVarA2.a();
                        ib.a(iaVarA2);
                    }
                }
            }
            htVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // com.tapjoy.internal.ie
    public final long b(ht htVar, long j) {
        if (htVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.b == 0) {
            return -1L;
        }
        if (j > this.b) {
            j = this.b;
        }
        htVar.a(this, j);
        return j;
    }

    @Override // com.tapjoy.internal.id, java.io.Flushable
    public final void flush() {
    }

    @Override // com.tapjoy.internal.id, java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.ie
    public final void close() {
    }

    public final boolean equals(Object o) {
        long j = 0;
        if (this == o) {
            return true;
        }
        if (!(o instanceof ht)) {
            return false;
        }
        ht htVar = (ht) o;
        if (this.b != htVar.b) {
            return false;
        }
        if (this.b == 0) {
            return true;
        }
        ia iaVar = this.a;
        ia iaVar2 = htVar.a;
        int i = iaVar.b;
        int i2 = iaVar2.b;
        while (j < this.b) {
            long jMin = Math.min(iaVar.c - i, iaVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (iaVar.a[i] != iaVar2.a[i2]) {
                    return false;
                }
                i3++;
                i2 = i5;
                i = i4;
            }
            if (i == iaVar.c) {
                iaVar = iaVar.f;
                i = iaVar.b;
            }
            if (i2 == iaVar2.c) {
                iaVar2 = iaVar2.f;
                i2 = iaVar2.b;
            }
            j += jMin;
        }
        return true;
    }

    public final int hashCode() {
        ia iaVar = this.a;
        if (iaVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = iaVar.c;
            for (int i3 = iaVar.b; i3 < i2; i3++) {
                i = (i * 31) + iaVar.a[i3];
            }
            iaVar = iaVar.f;
        } while (iaVar != this.a);
        return i;
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final ht clone() {
        ht htVar = new ht();
        if (this.b == 0) {
            return htVar;
        }
        htVar.a = new ia(this.a);
        ia iaVar = htVar.a;
        ia iaVar2 = htVar.a;
        ia iaVar3 = htVar.a;
        iaVar2.g = iaVar3;
        iaVar.f = iaVar3;
        for (ia iaVar4 = this.a.f; iaVar4 != this.a; iaVar4 = iaVar4.f) {
            htVar.a.g.a(new ia(iaVar4));
        }
        htVar.b = this.b;
        return htVar;
    }

    @Override // com.tapjoy.internal.hv
    public final long f() {
        long jD;
        if (this.b < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        ia iaVar = this.a;
        int i = iaVar.b;
        int i2 = iaVar.c;
        if (i2 - i < 8) {
            jD = ((((long) d()) & 4294967295L) << 32) | (((long) d()) & 4294967295L);
        } else {
            byte[] bArr = iaVar.a;
            int i3 = i + 1;
            long j = (((long) bArr[i]) & 255) << 56;
            int i4 = i3 + 1;
            long j2 = ((((long) bArr[i3]) & 255) << 48) | j;
            int i5 = i4 + 1;
            long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
            int i6 = i5 + 1;
            long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
            int i7 = i6 + 1;
            long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
            int i8 = i7 + 1;
            long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            jD = (((long) bArr[i9]) & 255) | j6 | ((((long) bArr[i8]) & 255) << 8);
            this.b -= 8;
            if (i10 == i2) {
                this.a = iaVar.a();
                ib.a(iaVar);
            } else {
                iaVar.b = i10;
            }
        }
        return ig.a(jD);
    }

    public final String toString() {
        if (this.b > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
        }
        int i = (int) this.b;
        return (i == 0 ? hw.b : new ic(this, i)).toString();
    }
}
