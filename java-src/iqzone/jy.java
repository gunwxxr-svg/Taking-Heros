package iqzone;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: FetchAction.java */
/* JADX INFO: loaded from: classes3.dex */
class jy extends jo<Object> {
    private final Object m;
    private js n;

    jy(ki picasso, kl data, int memoryPolicy, int networkPolicy, Object tag, String key, js callback) {
        super(picasso, null, data, memoryPolicy, networkPolicy, 0, null, key, tag, false);
        this.m = new Object();
        this.n = callback;
    }

    @Override // iqzone.jo
    void a(Bitmap result, ki.d from) {
        if (this.n != null) {
            this.n.a();
        }
    }

    @Override // iqzone.jo
    void a() {
        if (this.n != null) {
            this.n.b();
        }
    }

    @Override // iqzone.jo
    void b() {
        super.b();
        this.n = null;
    }

    @Override // iqzone.jo
    Object d() {
        return this.m;
    }
}
