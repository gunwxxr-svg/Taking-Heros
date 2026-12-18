package com.google.android.gms.tagmanager;

import android.annotation.TargetApi;
import android.util.LruCache;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(12)
final class zzdb<K, V> implements zzp<K, V> {
    private LruCache<K, V> zzbcz;

    zzdb(int i, zzs<K, V> zzsVar) {
        this.zzbcz = new zzdc(this, 1048576, zzsVar);
    }

    @Override // com.google.android.gms.tagmanager.zzp
    public final void zza(K k, V v) {
        this.zzbcz.put(k, v);
    }

    @Override // com.google.android.gms.tagmanager.zzp
    public final V get(K k) {
        return this.zzbcz.get(k);
    }
}
