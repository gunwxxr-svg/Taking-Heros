package com.outfit7.promo.news;

import com.outfit7.promo.news.creative.PromoCreativeHandler;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;

/* JADX INFO: loaded from: classes4.dex */
public class NewsCreativeHandler extends PromoCreativeHandler {
    public NewsCreativeData getNewsCreativeData() {
        return (NewsCreativeData) super.getCreativeData();
    }

    public NewsCreativeHandler(NewsCreativeData data, PromoCreativeImageHandlerPool pool, String cacheDirPath) {
        super(data, pool, cacheDirPath);
    }
}
