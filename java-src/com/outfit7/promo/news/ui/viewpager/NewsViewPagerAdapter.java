package com.outfit7.promo.news.ui.viewpager;

import android.app.Activity;
import android.support.v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsInteraction;
import com.outfit7.promo.news.OnNewsController;
import com.outfit7.promo.news.OnNewsPageController;
import com.outfit7.promo.news.OnNewsViewController;
import com.outfit7.promo.news.ui.NewsPageFragment;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NewsViewPagerAdapter extends PagerAdapter implements OnNewsPageController {
    public static boolean IS_INITIALIZED;
    public static int LOOPS_COUNT = 500;
    private boolean autoAdjustView;
    private OnNewsController callback;
    private NewsPageFragment currVisiblePage;
    private NewsPageFragment currVisiblePanoramicPage;
    private int currVisiblePosition;
    private List<NewsCreativeHandler> listNews;
    private Activity newsActivity;
    private NewsContext newsContext;
    private NewsInteraction newsInteraction;
    private OnNewsViewController viewCallback;

    public NewsViewPagerAdapter(Activity activity, NewsInteraction interaction, NewsContext context, List<NewsCreativeHandler> list, OnNewsController cback) {
        IS_INITIALIZED = false;
        this.newsActivity = activity;
        this.listNews = list;
        this.newsInteraction = interaction;
        this.newsContext = context;
        this.callback = cback;
        this.currVisiblePosition = -1;
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        if (object instanceof NewsPageFragment) {
            return ((NewsPageFragment) object).isViewFromObject(view);
        }
        return false;
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        if (!IS_INITIALIZED) {
            return null;
        }
        NewsPageFragment fragment = new NewsPageFragment(this.newsActivity, this.newsInteraction, this.newsContext, this.listNews.get(getRealPosition(position)), this.callback);
        if (this.autoAdjustView && this.viewCallback != null) {
            fragment.setPageCallback(this);
            fragment.setAutoAdjustView(true);
        } else if (this.viewCallback != null) {
            fragment.setPageCallback(this);
        }
        fragment.createView(this.newsActivity.getLayoutInflater(), container);
        return fragment;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.listNews.size() * LOOPS_COUNT;
    }

    public int getRealPosition(int position) {
        return position % this.listNews.size();
    }

    public List<NewsCreativeHandler> getItems() {
        return this.listNews;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        if (object != null && (object instanceof NewsPageFragment)) {
            ((NewsPageFragment) object).invalidatePanoramic();
            ((NewsPageFragment) object).releasePlayer(false);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup container, int position, Object object) {
        if (object != null && (object instanceof NewsPageFragment) && position != this.currVisiblePosition) {
            if (this.currVisiblePanoramicPage != null && this.currVisiblePanoramicPage != object) {
                this.currVisiblePanoramicPage.invalidatePanoramic();
            }
            ((NewsPageFragment) object).setUserVisibleHint(true);
            this.currVisiblePosition = position;
            if (this.currVisiblePage != null && this.currVisiblePage != ((NewsPageFragment) object)) {
                this.currVisiblePage.setUserVisibleHint(false);
            }
            this.currVisiblePage = (NewsPageFragment) object;
            setPrimaryPageReady(this.currVisiblePage);
        }
    }

    public void setViewCallback(OnNewsViewController viewCallback) {
        this.viewCallback = viewCallback;
    }

    @Override // com.outfit7.promo.news.OnNewsPageController
    public void onCreativeSet(NewsPageFragment page) {
        if (page == this.currVisiblePage) {
            setPrimaryPageReady(page);
        }
    }

    @Override // com.outfit7.promo.news.OnNewsPageController
    public void onPanoramicCreativeSet(NewsPageFragment page) {
        if (this.currVisiblePanoramicPage != null && this.currVisiblePanoramicPage != page) {
            this.currVisiblePanoramicPage.invalidatePanoramic();
        }
        this.currVisiblePanoramicPage = page;
        if (page != null && this.viewCallback != null) {
            this.viewCallback.onPrimaryPage(page);
        }
    }

    private void setPrimaryPageReady(NewsPageFragment page) {
        if (page != null && this.viewCallback != null) {
            this.viewCallback.onPrimaryPage(page);
        }
    }

    public void setAutoAdjustView(boolean autoAdjustView) {
        this.autoAdjustView = autoAdjustView;
    }
}
