package com.google.obf;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class bs {
    private static final int a = ea.c("OggS");

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        public int a;
        public int b;
    }

    public static int a(byte b2, int i, int i2) {
        return (b2 >> i2) & (255 >>> (8 - i));
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b {
        public int a;
        public int b;
        public long c;
        public long d;
        public long e;
        public long f;
        public int g;
        public int h;
        public int i;
        public final int[] j = new int[255];

        public void a() {
            this.a = 0;
            this.b = 0;
            this.c = 0L;
            this.d = 0L;
            this.e = 0L;
            this.f = 0L;
            this.g = 0;
            this.h = 0;
            this.i = 0;
        }
    }

    public static void a(ak akVar) throws InterruptedException, IOException {
        byte[] bArr = new byte[2048];
        int length = bArr.length;
        while (true) {
            if (akVar.d() != -1 && akVar.c() + ((long) length) > akVar.d() && (length = (int) (akVar.d() - akVar.c())) < 4) {
                throw new EOFException();
            }
            akVar.b(bArr, 0, length, false);
            for (int i = 0; i < length - 3; i++) {
                if (bArr[i] == 79 && bArr[i + 1] == 103 && bArr[i + 2] == 103 && bArr[i + 3] == 83) {
                    akVar.b(i);
                    return;
                }
            }
            akVar.b(length - 3);
        }
    }

    public static boolean a(ak akVar, b bVar, dw dwVar, boolean z) throws InterruptedException, IOException {
        dwVar.a();
        bVar.a();
        if (!(akVar.d() == -1 || akVar.d() - akVar.b() >= 27) || !akVar.b(dwVar.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        }
        if (dwVar.k() != a) {
            if (z) {
                return false;
            }
            throw new s("expected OggS capture pattern at begin of page");
        }
        bVar.a = dwVar.f();
        if (bVar.a != 0) {
            if (z) {
                return false;
            }
            throw new s("unsupported bit stream revision");
        }
        bVar.b = dwVar.f();
        bVar.c = dwVar.p();
        bVar.d = dwVar.l();
        bVar.e = dwVar.l();
        bVar.f = dwVar.l();
        bVar.g = dwVar.f();
        dwVar.a();
        bVar.h = bVar.g + 27;
        akVar.c(dwVar.a, 0, bVar.g);
        for (int i = 0; i < bVar.g; i++) {
            bVar.j[i] = dwVar.f();
            bVar.i += bVar.j[i];
        }
        return true;
    }

    public static void a(b bVar, int i, a aVar) {
        aVar.b = 0;
        aVar.a = 0;
        while (aVar.b + i < bVar.g) {
            int[] iArr = bVar.j;
            int i2 = aVar.b;
            aVar.b = i2 + 1;
            int i3 = iArr[i2 + i];
            aVar.a += i3;
            if (i3 != 255) {
                return;
            }
        }
    }
}
