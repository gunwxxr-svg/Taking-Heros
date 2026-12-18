package com.outfit7.promo.news;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.ui.dialog.ImmersiveDialog;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;
import com.outfit7.promo.news.auto.AutoNewsCreativeDataParser;
import com.outfit7.promo.news.auto.AutoNewsDataParser;
import com.outfit7.promo.news.auto.AutoNewsEventReporter;
import com.outfit7.promo.news.auto.AutoNewsInteraction;
import com.outfit7.promo.news.auto.AutoNewsManager;
import com.outfit7.promo.news.creative.image.PromoCreativeImageCachePool;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;
import com.outfit7.promo.news.interstitial.InterstitialNewsCreativeDataParser;
import com.outfit7.promo.news.interstitial.InterstitialNewsDataParser;
import com.outfit7.promo.news.interstitial.InterstitialNewsEventReporter;
import com.outfit7.promo.news.interstitial.InterstitialNewsInteraction;
import com.outfit7.promo.news.interstitial.InterstitialNewsManager;
import com.outfit7.promo.news.manual.ManualNewsButtonHandler;
import com.outfit7.promo.news.manual.ManualNewsCreativeDataParser;
import com.outfit7.promo.news.manual.ManualNewsData;
import com.outfit7.promo.news.manual.ManualNewsDataParser;
import com.outfit7.promo.news.manual.ManualNewsEventReporter;
import com.outfit7.promo.news.manual.ManualNewsInteraction;
import com.outfit7.promo.news.manual.ManualNewsManager;
import com.outfit7.promo.news.manual.ManualNewsPlacementPolicy;
import com.outfit7.promo.news.ui.NewsPagerController;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;

/* JADX INFO: loaded from: classes3.dex */
public class NewsPlugin implements EventListener, OnNewsController {
    public static final String PROMO_LIB_VERSION = "2.1.8";
    private static final String TAG = "NewsPlugin";
    protected AutoNewsCreativeDataParser autoNewsCreativeDataParser;
    protected AutoNewsDataParser autoNewsDataParser;
    protected AutoNewsEventReporter autoNewsEventReporter;
    protected AutoNewsInteraction autoNewsInteraction;
    protected AutoNewsManager autoNewsManager;
    protected AutoNewsSoftViewHelper autoNewsSoftViewHelper;
    protected BigQueryTracker bqTracker;
    protected OnNewsPluginController controller;
    protected ManualNewsButtonHandler currentButtonHandler;
    protected boolean firstSceneInitPending;
    protected GridDataEventReporter gridDataEventReporter;
    protected InterstitialNewsCreativeDataParser interstitialNewsCreativeDataParser;
    protected InterstitialNewsDataParser interstitialNewsDataParser;
    protected InterstitialNewsEventReporter interstitialNewsEventReporter;
    protected InterstitialNewsInteraction interstitialNewsInteraction;
    protected InterstitialNewsManager interstitialNewsManager;
    protected InterstitialNewsSoftViewHelper interstitialNewsSoftViewHelper;
    protected Activity main;
    protected ManualNewsCreativeDataParser manualNewsCreativeDataParser;
    protected ManualNewsDataParser manualNewsDataParser;
    protected ManualNewsEventReporter manualNewsEventReporter;
    protected ManualNewsInteraction manualNewsInteraction;
    protected ManualNewsManager manualNewsManager;
    protected ManualNewsSoftViewHelper manualNewsSoftViewHelper;
    protected boolean newSessionPending;
    protected NewsGridDataProxy newsGridDataProxy;
    protected NewsHelper newsHelper;
    protected NewsPagerController newsPager;
    protected View newsPagerLayout;
    protected PromoCreativeImageCachePool promoCreativeImageCachePool;
    protected PromoCreativeImageHandlerPool promoCreativeImageHandlerPool;
    private Dialog shownDialog;
    protected boolean newsEnabled = false;
    protected boolean pendingGridReady = false;

    public NewsPlugin(Activity main) {
        this.main = main;
        this.newsHelper = new NewsHelper(this.main);
        EventBus.getInstance().addListener(-10, this);
        EventBus.getInstance().addListener(-1, this);
        EventBus.getInstance().addListener(-2, this);
        EventBus.getInstance().addListener(-26, this);
        EventBus.getInstance().addListener(-23, this);
        EventBus.getInstance().addListener(-24, this);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -26:
                Logger.debug(TAG, "MANUAL_NEWS_BUTTON_READY called");
                onButtonUpdate(eventData, false);
                break;
            case CommonEvents.NEWS_PENDING /* -24 */:
                Logger.debug(TAG, "NEWS_PENDING called");
                if (eventData != null) {
                    boolean pending = ((Boolean) eventData).booleanValue();
                    if (this.controller != null) {
                        this.controller.onAutoNewsPending(pending);
                    }
                }
                break;
            case CommonEvents.NEWS_READY /* -23 */:
                Logger.debug(TAG, "NEWS_READY called");
                if (this.autoNewsManager != null) {
                    boolean ready = this.autoNewsManager.isNewsReady();
                    if (this.controller != null) {
                        this.controller.onAutoNewsReady(ready);
                    }
                }
                if (this.manualNewsManager != null) {
                    String placementsS = this.manualNewsManager.getPlacementsReadyStateString();
                    if (this.controller != null) {
                        this.controller.onManualNewsReady(placementsS);
                    }
                }
                break;
            case -10:
                Logger.debug(TAG, "MAIN_ACTIVITY_ON_BACK_PRESSED called");
                onBackPressed();
                break;
            case -2:
                Logger.debug(TAG, "MAIN_ACTIVITY_ON_PAUSE called");
                break;
            case -1:
                Logger.debug(TAG, "MAIN_ACTIVITY_ON_RESUME called");
                break;
        }
    }

    @Override // com.outfit7.promo.news.OnNewsController
    public void onNewsClosed(NewsManager newsManager) {
        Logger.debug(TAG, "onNewsClosed, manual: '%s'", (Object) newsManager);
        boolean delayed = false;
        if (newsManager instanceof ManualNewsManager) {
            delayed = this.manualNewsInteraction.isNonClassicEnabled();
            this.manualNewsSoftViewHelper.hide();
            onButtonUpdate(null, true);
        } else if (newsManager instanceof AutoNewsManager) {
            this.autoNewsSoftViewHelper.hide();
        } else if (newsManager instanceof InterstitialNewsManager) {
            this.interstitialNewsSoftViewHelper.hide();
        }
        if (this.newsPagerLayout != null && this.newsPagerLayout.getParent() != null) {
            ((ViewGroup) this.newsPagerLayout.getParent()).removeView(this.newsPagerLayout);
        }
        this.newsPager = null;
        this.newsPagerLayout = null;
        if (this.shownDialog != null) {
            try {
                this.shownDialog.dismiss();
            } catch (Exception e) {
                Logger.debug(TAG, "Failed to dismiss dialog", (Throwable) e);
            }
        }
        this.shownDialog = null;
        if (delayed) {
            new Handler().postDelayed(new Runnable() { // from class: com.outfit7.promo.news.NewsPlugin.1
                @Override // java.lang.Runnable
                public void run() {
                    if (NewsPlugin.this.controller != null) {
                        NewsPlugin.this.controller.onNewsClosed(NewsPlugin.this.manualNewsManager);
                    }
                }
            }, 250L);
        } else if (this.controller != null) {
            this.controller.onNewsClosed(this.manualNewsManager);
        }
    }

    @Override // com.outfit7.promo.news.OnNewsController
    public void onNewsCreativeClicked(NewsInteraction interaction, NewsContext newsContext, NewsCreativeHandler handler) {
        interaction.clicked(newsContext, handler, this.main);
    }

    public void initNews(BigQueryTracker bqTracker) {
        initNews(null, bqTracker);
    }

    public void initNews(OnNewsPluginController controller, BigQueryTracker bqTracker) {
        this.controller = controller;
        this.bqTracker = bqTracker;
        Logger.debug(TAG, "init news started");
        createObjects();
        applyProperties();
        initObjects();
        this.newsEnabled = true;
        if (this.newSessionPending) {
            this.newSessionPending = false;
            onNewSession();
        }
        if (this.pendingGridReady) {
            onGridReady();
        }
        if (this.firstSceneInitPending) {
            this.firstSceneInitPending = false;
            onFirstSceneInit();
        }
        NewsProvider.setNewsPlugin(this);
    }

    public void onGridReady() {
        if (this.newsEnabled) {
            this.pendingGridReady = false;
            Logger.debug(TAG, "onGridReady");
            this.newsGridDataProxy.onGridReady();
        } else {
            Logger.debug(TAG, "onGridReady pending");
            this.pendingGridReady = true;
        }
    }

    public void onFirstSceneInit() {
        if (this.newsEnabled && this.gridDataEventReporter != null) {
            this.gridDataEventReporter.onFirstSceneInit();
        } else {
            this.firstSceneInitPending = true;
        }
    }

    public void onAppResume() {
        if (this.newsEnabled && this.gridDataEventReporter != null) {
            this.gridDataEventReporter.onAppResume();
        }
        boolean newSession = this.newsHelper.startSession();
        if (newSession) {
            if (this.newsEnabled) {
                onNewSession();
            } else {
                this.newSessionPending = true;
            }
        }
        if (this.newsPager != null) {
            this.newsPager.onResume();
        }
    }

    public void onAppPause(boolean quitting) {
        if (this.newsPager != null) {
            this.newsPager.onPause();
        }
        if (this.newsEnabled && this.gridDataEventReporter != null) {
            this.gridDataEventReporter.onAppPause(quitting);
        }
        if (!quitting) {
            this.newsHelper.endSession();
        }
    }

    protected void onNewSession() {
        if (this.autoNewsManager != null) {
            this.autoNewsManager.onNewSession();
        }
        if (this.gridDataEventReporter != null) {
            this.gridDataEventReporter.onNewSession();
        }
    }

    public void createObjects() {
        this.newsGridDataProxy = new NewsGridDataProxy();
        this.gridDataEventReporter = new GridDataEventReporter();
        this.autoNewsManager = new AutoNewsManager();
        this.autoNewsDataParser = new AutoNewsDataParser();
        this.autoNewsCreativeDataParser = new AutoNewsCreativeDataParser();
        this.autoNewsInteraction = new AutoNewsInteraction();
        this.autoNewsEventReporter = new AutoNewsEventReporter();
        this.autoNewsEventReporter.setContext(this.main);
        this.manualNewsManager = new ManualNewsManager();
        this.manualNewsDataParser = new ManualNewsDataParser();
        this.manualNewsCreativeDataParser = new ManualNewsCreativeDataParser();
        this.manualNewsInteraction = new ManualNewsInteraction();
        this.manualNewsEventReporter = new ManualNewsEventReporter();
        this.manualNewsEventReporter.setContext(this.main);
        this.interstitialNewsManager = new InterstitialNewsManager();
        this.interstitialNewsDataParser = new InterstitialNewsDataParser();
        this.interstitialNewsCreativeDataParser = new InterstitialNewsCreativeDataParser();
        this.interstitialNewsInteraction = new InterstitialNewsInteraction();
        this.interstitialNewsEventReporter = new InterstitialNewsEventReporter();
        this.interstitialNewsEventReporter.setContext(this.main);
        this.promoCreativeImageCachePool = new PromoCreativeImageCachePool();
        this.promoCreativeImageHandlerPool = new PromoCreativeImageHandlerPool();
        Logger.debug(TAG, "init news: objects created");
    }

    protected void applyProperties() {
        this.newsGridDataProxy.setGridDataEventReporter(this.gridDataEventReporter);
        this.newsGridDataProxy.setContext(this.main);
        this.gridDataEventReporter.setBigQueryTracker(this.bqTracker);
        this.gridDataEventReporter.setContext(this.main);
        this.autoNewsManager.setNewsGridDataProxy(this.newsGridDataProxy);
        this.autoNewsManager.setNewsDataParser(this.autoNewsDataParser);
        this.autoNewsManager.setNewsEventReporter(this.autoNewsEventReporter);
        this.autoNewsManager.setImageHandlerPool(this.promoCreativeImageHandlerPool);
        this.autoNewsManager.setContext(this.main);
        if (this.controller != null) {
            this.autoNewsManager.setClearNewsShown(this.controller.onAutoNewsResetOnStart());
        }
        this.autoNewsDataParser.setCreativeDataParser(this.autoNewsCreativeDataParser);
        this.autoNewsInteraction.setNewsManager(this.autoNewsManager);
        this.autoNewsInteraction.setNewsEventReporter(this.autoNewsEventReporter);
        this.autoNewsEventReporter.setNewsGridDataProxy(this.newsGridDataProxy);
        this.autoNewsEventReporter.setBigQueryTracker(this.bqTracker);
        this.manualNewsManager.setNewsGridDataProxy(this.newsGridDataProxy);
        this.manualNewsManager.setNewsDataParser(this.manualNewsDataParser);
        this.manualNewsManager.setNewsEventReporter(this.manualNewsEventReporter);
        this.manualNewsManager.setImageHandlerPool(this.promoCreativeImageHandlerPool);
        this.manualNewsManager.setContext(this.main);
        this.manualNewsDataParser.setCreativeDataParser(this.manualNewsCreativeDataParser);
        this.manualNewsInteraction.setNewsManager(this.manualNewsManager);
        this.manualNewsInteraction.setNewsEventReporter(this.manualNewsEventReporter);
        this.manualNewsEventReporter.setNewsGridDataProxy(this.newsGridDataProxy);
        this.manualNewsEventReporter.setBigQueryTracker(this.bqTracker);
        this.interstitialNewsManager.setNewsGridDataProxy(this.newsGridDataProxy);
        this.interstitialNewsManager.setNewsDataParser(this.interstitialNewsDataParser);
        this.interstitialNewsManager.setNewsEventReporter(this.interstitialNewsEventReporter);
        this.interstitialNewsManager.setImageHandlerPool(this.promoCreativeImageHandlerPool);
        this.interstitialNewsManager.setInterstitialNewsDataParser(this.interstitialNewsDataParser);
        this.interstitialNewsManager.setContext(this.main);
        this.interstitialNewsDataParser.setCreativeDataParser(this.interstitialNewsCreativeDataParser);
        this.interstitialNewsInteraction.setNewsManager(this.interstitialNewsManager);
        this.interstitialNewsInteraction.setNewsEventReporter(this.interstitialNewsEventReporter);
        this.interstitialNewsEventReporter.setNewsGridDataProxy(this.newsGridDataProxy);
        this.interstitialNewsEventReporter.setBigQueryTracker(this.bqTracker);
        this.promoCreativeImageHandlerPool.setCachePool(this.promoCreativeImageCachePool);
        Logger.debug(TAG, "init news: properties set");
    }

    protected void initObjects() {
        this.manualNewsSoftViewHelper = new ManualNewsSoftViewHelper(this.main, R.id.news_view_pager) { // from class: com.outfit7.promo.news.NewsPlugin.2
            @Override // com.outfit7.promo.news.ManualNewsSoftViewHelper, com.outfit7.funnetworks.ui.AbstractSoftViewHelper
            protected void showInternal() {
                super.showInternal();
                NewsPlugin.this.manualNewsInteraction.setNonClassicEnabled(this.nonClassicEnabled);
                NewsPlugin.this.manualNewsInteraction.setPlacementId(this.placementId);
                boolean opened = NewsPlugin.this.openNews(NewsPlugin.this.manualNewsManager, NewsPlugin.this.manualNewsInteraction);
                if (!opened && NewsPlugin.this.controller != null) {
                    NewsPlugin.this.controller.onNewsClosed(NewsPlugin.this.manualNewsManager);
                    NewsPlugin.this.controller.onNewsCanceled();
                }
            }

            @Override // com.outfit7.promo.news.ManualNewsSoftViewHelper
            public void hideImpl() {
                if (NewsPlugin.this.newsPager != null) {
                    NewsPlugin.this.newsPager.closeNewsPager();
                }
                NewsPlugin.this.manualNewsInteraction.setNonClassicEnabled(false);
                NewsPlugin.this.manualNewsInteraction.setPlacementId(null);
            }
        };
        this.autoNewsSoftViewHelper = new AutoNewsSoftViewHelper(this.main, R.id.news_view_pager) { // from class: com.outfit7.promo.news.NewsPlugin.3
            @Override // com.outfit7.promo.news.AutoNewsSoftViewHelper, com.outfit7.funnetworks.ui.AbstractSoftViewHelper
            protected void showInternal() {
                super.showInternal();
                boolean opened = NewsPlugin.this.openNews(NewsPlugin.this.autoNewsManager, NewsPlugin.this.autoNewsInteraction);
                if (!opened && NewsPlugin.this.controller != null) {
                    NewsPlugin.this.controller.onNewsClosed(NewsPlugin.this.autoNewsManager);
                    NewsPlugin.this.controller.onNewsCanceled();
                }
            }

            @Override // com.outfit7.promo.news.AutoNewsSoftViewHelper
            public void hideImpl() {
                if (NewsPlugin.this.newsPager != null) {
                    NewsPlugin.this.newsPager.closeNewsPager();
                }
            }
        };
        this.interstitialNewsSoftViewHelper = new InterstitialNewsSoftViewHelper(this.main, R.id.news_view_pager) { // from class: com.outfit7.promo.news.NewsPlugin.4
            @Override // com.outfit7.promo.news.InterstitialNewsSoftViewHelper, com.outfit7.funnetworks.ui.AbstractSoftViewHelper
            protected void showInternal() {
                super.showInternal();
                boolean opened = NewsPlugin.this.openNews(NewsPlugin.this.interstitialNewsManager, NewsPlugin.this.interstitialNewsInteraction);
                if (!opened) {
                    if (NewsPlugin.this.controller != null) {
                        NewsPlugin.this.controller.onNewsClosed(NewsPlugin.this.interstitialNewsManager);
                        NewsPlugin.this.controller.onNewsCanceled();
                    }
                    NewsProvider.showFailed();
                }
            }

            @Override // com.outfit7.promo.news.InterstitialNewsSoftViewHelper
            public void hideImpl() {
                if (NewsPlugin.this.newsPager != null) {
                    NewsPlugin.this.newsPager.closeNewsPager();
                }
            }
        };
        this.gridDataEventReporter.init();
        this.newsGridDataProxy.init();
        this.autoNewsManager.init();
        this.manualNewsManager.init();
        this.interstitialNewsManager.init();
        Logger.debug(TAG, "init news: objects initialized");
    }

    public void openManualNews() {
        Logger.debug(TAG, "openManualNews");
        if (this.manualNewsManager == null || !this.manualNewsManager.isNewsReady()) {
            if (this.controller != null) {
                this.controller.onNewsClosed(this.manualNewsManager);
                this.controller.onNewsCanceled();
                return;
            }
            return;
        }
        if (this.manualNewsInteraction != null && this.currentButtonHandler != null && this.currentButtonHandler.getCreativeData() != null) {
            this.manualNewsInteraction.buttonClicked(this.currentButtonHandler);
        }
        boolean res = openNewsDialog();
        if (!res) {
            if (this.controller != null) {
                this.controller.onNewsClosed(this.manualNewsManager);
                this.controller.onNewsCanceled();
                return;
            }
            return;
        }
        this.manualNewsSoftViewHelper.setDialog(this.shownDialog);
        this.manualNewsSoftViewHelper.show();
    }

    public void openManualNewsOnPlacement(String placement) {
        Logger.debug(TAG, "openManualNewsOnPlacement '%s'", (Object) placement);
        if (this.manualNewsManager == null || !this.manualNewsManager.isNewsReady()) {
            if (this.controller != null) {
                this.controller.onNewsClosed(this.manualNewsManager);
                this.controller.onNewsCanceled();
                return;
            }
            return;
        }
        this.manualNewsSoftViewHelper.showNonClassic(placement);
    }

    public void openAutoNews() {
        Logger.debug(TAG, "openAutoNews");
        if (this.autoNewsManager == null || !this.autoNewsManager.isNewsReady()) {
            if (this.controller != null) {
                this.controller.onNewsClosed(this.autoNewsManager);
                this.controller.onNewsCanceled();
                return;
            }
            return;
        }
        boolean res = openNewsDialog();
        if (!res) {
            if (this.controller != null) {
                this.controller.onNewsClosed(this.autoNewsManager);
                this.controller.onNewsCanceled();
                return;
            }
            return;
        }
        this.autoNewsSoftViewHelper.setDialog(this.shownDialog);
        this.autoNewsSoftViewHelper.show();
        if (this.controller != null) {
            this.controller.onAutoNewsReady(false);
        }
    }

    public void openInterstitialNews() {
        Logger.debug(TAG, "openAutoNews");
        if (this.interstitialNewsManager == null || !this.interstitialNewsManager.isNewsReady()) {
            NewsProvider.showFailed();
            return;
        }
        boolean res = openNewsDialog();
        if (!res) {
            if (this.controller != null) {
                this.controller.onNewsClosed(this.interstitialNewsManager);
                this.controller.onNewsCanceled();
            }
            NewsProvider.showFailed();
            return;
        }
        this.interstitialNewsSoftViewHelper.setDialog(this.shownDialog);
        this.interstitialNewsSoftViewHelper.show();
        NewsProvider.adShowSuccess();
    }

    public boolean onBackPressed() {
        if (this.newsEnabled) {
            if (this.manualNewsSoftViewHelper != null && this.manualNewsSoftViewHelper.isShown()) {
                Logger.debug(TAG, "Back pressed handled by manual news");
                this.manualNewsSoftViewHelper.onBackPressed();
                return true;
            }
            if (this.autoNewsSoftViewHelper != null && this.autoNewsSoftViewHelper.isShown()) {
                Logger.debug(TAG, "Back pressed handled by auto news");
                this.autoNewsSoftViewHelper.onBackPressed();
                return true;
            }
            if (this.interstitialNewsSoftViewHelper != null && this.interstitialNewsSoftViewHelper.isShown()) {
                Logger.debug(TAG, "Back pressed handled by interstitial news");
                this.interstitialNewsSoftViewHelper.onBackPressed();
                return true;
            }
        }
        Logger.debug(TAG, "Back pressed not handled");
        return false;
    }

    public void manualNewsButtonShown() {
    }

    protected boolean openNews(NewsManager manager, NewsInteraction newsInteraction) {
        boolean res = false;
        if (manager != null && manager.isNewsReady()) {
            try {
                Logger.debug(TAG, "Start to open news");
                this.newsPagerLayout = this.main.getLayoutInflater().inflate(R.layout.news_view_pager, (ViewGroup) null);
                this.newsPager = new NewsPagerController(this.main, this, this.newsPagerLayout, newsInteraction);
                ViewGroup.LayoutParams lp = new ViewGroup.LayoutParams(-1, -1);
                this.shownDialog.getWindow().addContentView(this.newsPagerLayout, lp);
                res = true;
                Logger.debug(TAG, "Done open news");
                return true;
            } catch (Exception e) {
                Logger.debug(TAG, "Failed to open news", (Throwable) e);
                return res;
            }
        }
        Logger.debug(TAG, "Failed to open news, not ready");
        return false;
    }

    protected boolean openNewsDialog() {
        try {
            this.shownDialog = new ImmersiveDialog(this.main, android.R.style.Theme.Black.NoTitleBar.Fullscreen) { // from class: com.outfit7.promo.news.NewsPlugin.5
                @Override // android.app.Dialog
                public void onBackPressed() {
                    NewsPlugin.this.onBackPressed();
                }

                @Override // android.app.Dialog, android.view.Window.Callback
                public void onWindowFocusChanged(boolean hasFocus) {
                    super.onWindowFocusChanged(hasFocus);
                    if (hasFocus && getOwnerActivity() != null && Build.VERSION.SDK_INT >= 19) {
                        getWindow().getDecorView().setSystemUiVisibility(getOwnerActivity().getWindow().getDecorView().getSystemUiVisibility());
                    }
                }
            };
            this.shownDialog.setContentView(R.layout.soft_view_placeholder);
            this.shownDialog.setCancelable(false);
            this.shownDialog.setOwnerActivity(this.main);
            this.shownDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.promo.news.NewsPlugin.6
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                    return keyCode == 84 && event.getRepeatCount() == 0;
                }
            });
            this.shownDialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            this.shownDialog.show();
            return true;
        } catch (Exception e) {
            Logger.debug(TAG, "Failed to open dialog", (Throwable) e);
            return false;
        }
    }

    protected void onButtonUpdate(Object buttonHandler, boolean force) {
        if (this.manualNewsInteraction != null) {
            if (buttonHandler == null && !force) {
                this.currentButtonHandler = null;
                if (this.controller != null) {
                    this.controller.onManualNewsBtnUpdate(null, null);
                    return;
                }
                return;
            }
            NewsContext newsContext = this.manualNewsInteraction.getNewsManager().getCurrentNewsContext();
            ManualNewsData newsData = newsContext == null ? null : (ManualNewsData) newsContext.getData();
            if (newsData != null && newsData.getPlacementPolicy() != null && !newsData.getPlacementPolicy().contains(ManualNewsPlacementPolicy.DEFAULT)) {
                Logger.debug(TAG, "Default placement not enabled");
                if (this.controller != null) {
                    this.controller.onManualNewsBtnUpdate(null, null);
                    return;
                }
                return;
            }
            ManualNewsButtonHandler handler = newsContext == null ? null : this.manualNewsInteraction.getRecommendedUpcomingButtonHandler(newsContext);
            if (handler == this.currentButtonHandler) {
                Logger.debug(TAG, "Same button handler");
                return;
            }
            this.currentButtonHandler = handler;
            Logger.debug(TAG, "New button handler");
            if (this.currentButtonHandler == null) {
                if (this.controller != null) {
                    this.controller.onManualNewsBtnUpdate(null, null);
                    return;
                }
                return;
            }
            Logger.debug(TAG, "New non-null button handler");
            String buttonImg = "default";
            String buttonEffect = handler.getCreativeData().getButtonEffect();
            if (this.currentButtonHandler.getButtonImageHandler() != null && this.currentButtonHandler.getButtonImageHandler().getCache().getFilePath() != null) {
                buttonImg = this.currentButtonHandler.getButtonImageHandler().getCache().getFilePath();
                try {
                    Bitmap gridBitmap = UnscaledBitmapLoader.decodeByteArray(this.currentButtonHandler.getButtonImageData());
                    if (gridBitmap == null) {
                        this.manualNewsInteraction.buttonTextureLoadFailed(newsContext, this.currentButtonHandler);
                        if (this.controller != null) {
                            this.controller.onManualNewsBtnUpdate("default", buttonEffect);
                            return;
                        }
                        return;
                    }
                } catch (Error ex) {
                    Logger.debug(TAG, "buttonTextureLoadFailed {0}", (Throwable) ex);
                } catch (Exception ex2) {
                    Logger.debug(TAG, "buttonTextureLoadFailed {0}", (Throwable) ex2);
                }
            }
            if (this.controller != null) {
                this.controller.onManualNewsBtnUpdate(buttonImg, buttonEffect);
                this.manualNewsInteraction.buttonShown(this.currentButtonHandler);
            }
        }
    }

    public void fetchInterstitialNews() {
        this.interstitialNewsManager.fetchInterstitial();
    }

    public ManualNewsInteraction getManualNewsInteraction() {
        return this.manualNewsInteraction;
    }
}
