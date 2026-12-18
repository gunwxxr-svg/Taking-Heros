package com.hyprmx.android.sdk;

import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import com.hyprmx.android.sdk.api.data.AssetCacheEntity;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.utility.CacheSerializer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class DependencyHolder {
    private static DependencyHolder f;
    HyprMXOfferHolder a;
    ApiHelper b;
    CacheManager c;
    MraidPreloadManager d;
    Executor e;
    private TelephonyManager g;

    static DependencyHolder a() {
        if (f == null) {
            f = new DependencyHolder();
        }
        return f;
    }

    static CacheManager b() {
        return new CacheManagerImpl(new Handler(Looper.getMainLooper()), new CacheSerializer(OfferCacheEntity.class, HyprMXHelper.getContext(), CacheSerializer.HYPRMX_VAST_CACHE_NAME), new CacheSerializer(AssetCacheEntity.class, HyprMXHelper.getContext(), CacheSerializer.HYPRMX_ASSET_CACHE_NAME));
    }

    static HyprMXOfferHolder c() {
        return new HyprMXOfferHolderImpl();
    }

    static ApiHelper d() {
        return new ApiHelperImpl(new Handler(Looper.getMainLooper()));
    }

    final TelephonyManager e() {
        if (this.g == null) {
            this.g = (TelephonyManager) HyprMXHelper.getContext().getSystemService("phone");
        }
        return this.g;
    }
}
