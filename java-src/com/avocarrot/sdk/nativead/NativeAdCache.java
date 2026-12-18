package com.avocarrot.sdk.nativead;

import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import com.avocarrot.sdk.base.cache.WeakRefAdCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Keep
class NativeAdCache extends WeakRefAdCache<NativeAdAdSourceWrapper> {
    NativeAdCache(@NonNull Map<String, WeakReference<NativeAdAdSourceWrapper>> map) {
        super(map);
    }

    @NonNull
    static NativeAdCache getDefault() {
        return new NativeAdCache(new HashMap());
    }
}
