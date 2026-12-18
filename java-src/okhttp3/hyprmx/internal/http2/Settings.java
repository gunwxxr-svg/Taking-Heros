package okhttp3.hyprmx.internal.http2;

/* JADX INFO: loaded from: classes3.dex */
public final class Settings {
    int a;
    final int[] b = new int[10];

    final Settings a(int i, int i2) {
        if (i >= 0 && i < this.b.length) {
            this.a = (1 << i) | this.a;
            this.b[i] = i2;
        }
        return this;
    }

    final boolean a(int i) {
        return ((1 << i) & this.a) != 0;
    }

    final int a() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    final int b() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    final void a(Settings settings) {
        for (int i = 0; i < 10; i++) {
            if (settings.a(i)) {
                a(i, settings.b[i]);
            }
        }
    }
}
