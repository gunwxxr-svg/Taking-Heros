package com.outfit7.promo.news.manual;

import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsData;
import com.outfit7.promo.news.NewsPreparer;

/* JADX INFO: loaded from: classes5.dex */
public class ManualNewsContext extends NewsContext {
    private ManualNewsButtonsPreparer buttonsPreparer;
    private int lastNextShownCreativePosition;
    private int openCount;

    public ManualNewsContext(NewsData data, NewsPreparer preparer, ManualNewsButtonsPreparer buttonsPreparer) {
        super(data, preparer);
        this.buttonsPreparer = buttonsPreparer;
    }

    @Override // com.outfit7.promo.news.NewsContext
    public String toString() {
        return String.format("[ManualNewsContext: OpenCount=%d, LastNextShownCreativePosition=%d, Data=%s]", Integer.valueOf(this.openCount), Integer.valueOf(this.lastNextShownCreativePosition), getData());
    }

    public int getOpenCount() {
        return this.openCount;
    }

    public void setOpenCount(int openCount) {
        this.openCount = openCount;
    }

    public ManualNewsButtonsPreparer getButtonsPreparer() {
        return this.buttonsPreparer;
    }

    public int getLastNextShownCreativePosition() {
        return this.lastNextShownCreativePosition;
    }

    public void setLastNextShownCreativePosition(int lastNextShownCreativePosition) {
        this.lastNextShownCreativePosition = lastNextShownCreativePosition;
    }
}
