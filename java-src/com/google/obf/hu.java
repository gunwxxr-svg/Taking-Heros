package com.google.obf;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.player.AdProgressProvider;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public interface hu extends AdErrorEvent.AdErrorListener, AdProgressProvider {
    void a();

    void a(com.google.ads.interactivemedia.v3.impl.data.b bVar);

    void a(boolean z);

    boolean a(hj.c cVar, com.google.ads.interactivemedia.v3.impl.data.l lVar);

    void b();

    boolean b(hj.c cVar, com.google.ads.interactivemedia.v3.impl.data.l lVar);

    void c();

    void d();

    boolean e();
}
