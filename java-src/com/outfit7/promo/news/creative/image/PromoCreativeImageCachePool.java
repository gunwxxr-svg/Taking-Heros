package com.outfit7.promo.news.creative.image;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes5.dex */
public class PromoCreativeImageCachePool {
    protected final HashMap<String, PromoCreativeImageCache> filePathCaches = new HashMap<>();

    public static void safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(String p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
            Assert.hasText(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    public PromoCreativeImageCache get(String filePath) {
        PromoCreativeImageCache promoCreativeImageCache;
        synchronized (this) {
            promoCreativeImageCache = this.filePathCaches.get(filePath);
        }
        return promoCreativeImageCache;
    }

    public void set(String filePath, PromoCreativeImageCache cache) {
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(filePath, "filePath must not be empty");
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(cache, "cache must not be null");
        synchronized (this) {
            this.filePathCaches.put(filePath, cache);
        }
    }

    public PromoCreativeImageCache getOrCreate(String filePath) {
        PromoCreativeImageCache cache;
        synchronized (this) {
            cache = get(filePath);
            if (cache == null) {
                cache = create(filePath);
                set(filePath, cache);
            }
        }
        return cache;
    }

    protected PromoCreativeImageCache create(String filePath) {
        return new PromoCreativeImageCache(filePath);
    }
}
