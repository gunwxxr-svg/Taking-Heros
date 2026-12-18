package com.outfit7.promo.news.auto;

import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsEventReporter;

/* JADX INFO: loaded from: classes4.dex */
public class AutoNewsEventReporter extends NewsEventReporter {
    @Override // com.outfit7.promo.news.NewsEventReporter
    protected String getNewsType() {
        return "auto";
    }

    public void onNewsAlreadyShown() {
        Logger.debug(this.TAG, "onNewsAlreadyShown()");
        if (areNewsEventsActive("promo-main")) {
            BigQueryEvent event = createPromoBuilder("already-shown", "promo-main").setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }
}
