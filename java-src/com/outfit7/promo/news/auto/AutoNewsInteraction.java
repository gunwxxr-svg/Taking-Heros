package com.outfit7.promo.news.auto;

import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsInteraction;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class AutoNewsInteraction extends NewsInteraction {
    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean opened(NewsContext context) {
        boolean validContext = super.opened(context);
        Date time = getUpcomingCreativeHandler(context).getCreativeData().getTimestamp();
        AutoNewsManager manager = (AutoNewsManager) getNewsManager();
        manager.setNewsShown(context, true);
        manager.setLastNewsShownTime(time);
        return validContext;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean closed(NewsContext context) {
        boolean validContext = super.closed(context);
        AutoNewsManager manager = (AutoNewsManager) getNewsManager();
        manager.setNewsReady(context, false, true);
        return validContext;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public void dumpAllStatus() {
        AutoNewsManager manager = (AutoNewsManager) getNewsManager();
        Logger.info(this.TAG, String.format("Auto news pending=%b, ready=%b, lastShownSessionId=%d, lastShownTime=%s", Boolean.valueOf(manager.isNewsPending()), Boolean.valueOf(manager.isNewsReady()), Integer.valueOf(manager.getLastNewsShownSessionId()), manager.getLastNewsShownTime()));
        super.dumpAllStatus();
    }
}
