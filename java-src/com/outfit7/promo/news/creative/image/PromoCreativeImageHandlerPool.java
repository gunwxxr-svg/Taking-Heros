package com.outfit7.promo.news.creative.image;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes.dex */
public class PromoCreativeImageHandlerPool {
    private PromoCreativeImageCachePool cachePool;
    protected final HashMap<String, PromoCreativeImageHandler> urlHandlers = new HashMap<>();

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

    public PromoCreativeImageHandler get(String url) {
        PromoCreativeImageHandler promoCreativeImageHandler;
        synchronized (this) {
            promoCreativeImageHandler = this.urlHandlers.get(url);
        }
        return promoCreativeImageHandler;
    }

    public void set(String url, PromoCreativeImageHandler handler) {
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(url, "url must not be empty");
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(handler, "handler must not be null");
        synchronized (this) {
            this.urlHandlers.put(url, handler);
        }
    }

    public PromoCreativeImageHandler getOrCreate(String url, String cacheDirPath) {
        PromoCreativeImageHandler handler;
        synchronized (this) {
            handler = get(url);
            if (handler == null) {
                handler = create(url, cacheDirPath);
                set(url, handler);
            }
        }
        return handler;
    }

    protected PromoCreativeImageHandler create(String url, String cacheDirPath) {
        return new PromoCreativeImageHandler(this.cachePool, cacheDirPath, url);
    }

    public void setCachePool(PromoCreativeImageCachePool cachePool) {
        this.cachePool = cachePool;
    }
}
