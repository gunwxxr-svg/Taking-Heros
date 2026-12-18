package com.outfit7.promo.news.interstitial;

import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsData;
import com.outfit7.promo.news.NewsPreparer;

/* JADX INFO: loaded from: classes3.dex */
public class InterstitialNewsContext extends NewsContext {
    private int lastNextShownCreativePosition;

    public InterstitialNewsContext(NewsData data, NewsPreparer preparer) {
        super(data, preparer);
    }

    public int getLastNextShownCreativePosition() {
        return this.lastNextShownCreativePosition;
    }

    public void setLastNextShownCreativePosition(int lastNextShownCreativePosition) {
        this.lastNextShownCreativePosition = lastNextShownCreativePosition;
    }
}
