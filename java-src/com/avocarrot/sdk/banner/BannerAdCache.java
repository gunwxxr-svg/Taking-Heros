package com.avocarrot.sdk.banner;

import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import com.avocarrot.sdk.base.cache.WeakRefAdCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Keep
class BannerAdCache extends WeakRefAdCache<BannerAdAdSourceWrapper> {
    BannerAdCache(@NonNull Map<String, WeakReference<BannerAdAdSourceWrapper>> map) {
        super(map);
    }

    @NonNull
    static BannerAdCache getDefault() {
        return new BannerAdCache(new HashMap());
    }
}
