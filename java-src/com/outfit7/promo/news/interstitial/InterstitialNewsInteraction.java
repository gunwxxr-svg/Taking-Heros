package com.outfit7.promo.news.interstitial;

import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsInteraction;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class InterstitialNewsInteraction extends NewsInteraction {
    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean opened(NewsContext context) {
        boolean validContext = super.opened(context);
        if (!validContext) {
            return false;
        }
        return validContext;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public NewsCreativeHandler getUpcomingCreativeHandler(NewsContext context) {
        List<NewsCreativeHandler> handlers = context.getPreparer().getCreativeHandlers();
        return handlers.get(0);
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean closed(NewsContext context) {
        boolean validContext = super.closed(context);
        InterstitialNewsManager manager = (InterstitialNewsManager) getNewsManager();
        manager.setNewsReady(context, false, true);
        getNewsManager().clear(false);
        return validContext;
    }
}
