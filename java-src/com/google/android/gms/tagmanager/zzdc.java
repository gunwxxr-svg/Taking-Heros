package com.google.android.gms.tagmanager;

import android.util.LruCache;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes2.dex */
final class zzdc<K, V> extends LruCache<K, V> {
    private final /* synthetic */ zzs zzbda;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdc(zzdb zzdbVar, int i, zzs zzsVar) {
        super(i);
        this.zzbda = zzsVar;
    }

    @Override // android.util.LruCache
    protected final int sizeOf(K k, V v) {
        return this.zzbda.sizeOf(k, v);
    }
}
