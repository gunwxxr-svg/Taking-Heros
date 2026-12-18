package com.google.obf;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
final class cs {
    private final dw a = new dw(8);
    private int b;

    public boolean a(ak akVar) throws InterruptedException, IOException {
        long jD = akVar.d();
        int i = (int) ((jD == -1 || jD > PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : jD);
        akVar.c(this.a.a, 0, 4);
        long jK = this.a.k();
        this.b = 4;
        while (jK != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            akVar.c(this.a.a, 0, 1);
            jK = ((jK << 8) & (-256)) | ((long) (this.a.a[0] & 255));
        }
        long jB = b(akVar);
        long j = this.b;
        if (jB == Long.MIN_VALUE) {
            return false;
        }
        if (jD != -1 && j + jB >= jD) {
            return false;
        }
        while (this.b < j + jB) {
            if (b(akVar) == Long.MIN_VALUE) {
                return false;
            }
            long jB2 = b(akVar);
            if (jB2 < 0 || jB2 > 2147483647L) {
                return false;
            }
            if (jB2 != 0) {
                akVar.c((int) jB2);
                this.b = (int) (jB2 + ((long) this.b));
            }
        }
        return ((long) this.b) == jB + j;
    }

    private long b(ak akVar) throws InterruptedException, IOException {
        akVar.c(this.a.a, 0, 1);
        int i = this.a.a[0] & 255;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int i2 = 0;
        int i3 = 128;
        while ((i & i3) == 0) {
            i3 >>= 1;
            i2++;
        }
        int i4 = (i3 ^ (-1)) & i;
        akVar.c(this.a.a, 1, i2);
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 << 8) + (this.a.a[i5 + 1] & 255);
        }
        this.b += i2 + 1;
        return i4;
    }
}
