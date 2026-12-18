package com.google.obf;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
abstract class bt {
    protected final dw a = new dw(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    protected final bq b = new bq();
    protected ar c;
    protected al d;

    bt() {
    }

    abstract int a(ak akVar, ao aoVar) throws InterruptedException, IOException;

    void a(al alVar, ar arVar) {
        this.d = alVar;
        this.c = arVar;
    }

    void b() {
        this.b.a();
        this.a.a();
    }
}
