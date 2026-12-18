package com.applovin.impl.sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class cu implements Runnable {
    final /* synthetic */ Map a;
    final /* synthetic */ ct b;

    cu(ct ctVar, Map map) {
        this.b = ctVar;
        this.a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.b.e.a(this.a);
            this.b.b.initialize(this.b.e, this.b.c, this.b.c.getInitializationActivity());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
