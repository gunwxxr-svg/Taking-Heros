package com.outfit7.promo.news.interstitial;

import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsEventReporter;
import com.outfit7.promo.news.NewsProvider;

/* JADX INFO: loaded from: classes2.dex */
public class InterstitialNewsEventReporter extends NewsEventReporter {
    @Override // com.outfit7.promo.news.NewsEventReporter
    protected String getNewsType() {
        return "interstitial";
    }

    public void onInterstitialConfigrationRequest() {
        if (areNewsEventsActive("promo-main")) {
            BigQueryEvent event = createPromoBuilder("request", "promo-main").setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    @Override // com.outfit7.promo.news.NewsEventReporter
    public void onCreativeClick(NewsContext newsContext, NewsCreativeHandler handler, boolean validContext) {
        super.onCreativeClick(newsContext, handler, validContext);
        NewsProvider.onNewsClick();
    }
}
