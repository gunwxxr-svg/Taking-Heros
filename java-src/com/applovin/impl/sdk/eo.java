package com.applovin.impl.sdk;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
class eo implements ai<String> {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ String b;
    final /* synthetic */ en c;

    eo(en enVar, AtomicReference atomicReference, String str) {
        this.c = enVar;
        this.a = atomicReference;
        this.b = str;
    }

    @Override // com.applovin.impl.sdk.ai
    public void a(int i) {
        this.c.e.e(this.c.c, "Failed to load resource from '" + this.b + "'");
    }

    @Override // com.applovin.impl.sdk.ai
    public void a(String str, int i) {
        this.a.set(str);
    }
}
