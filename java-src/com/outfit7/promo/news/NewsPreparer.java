package com.outfit7.promo.news;

import com.outfit7.promo.news.creative.image.PromoCreativeImageHandler;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes.dex */
public class NewsPreparer {
    protected final String TAG = getClass().getSimpleName();
    private String cacheDirPath;
    private List<NewsCreativeHandler> creativeHandlers;
    private NewsEventReporter eventReporter;
    private PromoCreativeImageHandlerPool imageHandlerPool;
    protected boolean isStarted;
    private NewsData newsData;
    private OnNewsPrepared newsPreparedCallback;
    protected volatile int preparingHandlerCount;

    public static void safedk_Assert_state_776a5a37016f72257e962a7b1d772956(boolean p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->state(ZLjava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->state(ZLjava/lang/String;)V");
            Assert.state(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->state(ZLjava/lang/String;)V");
        }
    }

    public void init() {
        this.creativeHandlers = new ArrayList(this.newsData.getCreatives().size());
        for (int i = 0; i < this.newsData.getCreatives().size(); i++) {
            NewsCreativeData c = (NewsCreativeData) this.newsData.getCreatives().get(i);
            NewsCreativeHandler handler = createHandler(c);
            if (handler != null) {
                this.creativeHandlers.add(handler);
            }
        }
    }

    protected NewsCreativeHandler createHandler(NewsCreativeData creative) {
        if (creative.isAdvertisedAppInstalled()) {
            return null;
        }
        NewsCreativeHandler handler = new NewsCreativeHandler(creative, this.imageHandlerPool, this.cacheDirPath);
        registerHandlerEvents(handler);
        return handler;
    }

    protected void registerHandlerEvents(final NewsCreativeHandler handler) {
        if (this.eventReporter != null) {
            if (handler.getBackgroundImageHandler() != null) {
                handler.getBackgroundImageHandler().addCreativeHandlerCallback(new OnNewsPreparer() { // from class: com.outfit7.promo.news.NewsPreparer.1
                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onCacheReadError(PromoCreativeImageHandler h, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageCacheReadError(handler, false, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onZeroCacheReadError(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImageZeroCacheReadError(handler, false);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onCacheWriteError(PromoCreativeImageHandler h, int fileSize, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageCacheWriteError(handler, false, fileSize, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onDownloadStart(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImageDownloadStart(handler, false);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onDownloadError(PromoCreativeImageHandler h, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageDownloadError(handler, false, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onPrepareStart(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImagePrepareStart(handler, false);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onPrepareFinish(PromoCreativeImageHandler h, boolean fromCache) {
                        NewsPreparer.this.eventReporter.onCreativeImagePrepareFinish(handler, false, fromCache);
                    }
                });
            }
            if (handler.getOverlayImageHandler() != null) {
                handler.getOverlayImageHandler().addCreativeHandlerCallback(new OnNewsPreparer() { // from class: com.outfit7.promo.news.NewsPreparer.2
                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onCacheReadError(PromoCreativeImageHandler h, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageCacheReadError(handler, true, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onZeroCacheReadError(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImageZeroCacheReadError(handler, true);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onCacheWriteError(PromoCreativeImageHandler h, int fileSize, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageCacheWriteError(handler, true, fileSize, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onDownloadStart(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImageDownloadStart(handler, true);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onDownloadError(PromoCreativeImageHandler h, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageDownloadError(handler, true, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onPrepareStart(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImagePrepareStart(handler, true);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onPrepareFinish(PromoCreativeImageHandler h, boolean fromCache) {
                        NewsPreparer.this.eventReporter.onCreativeImagePrepareFinish(handler, true, fromCache);
                    }
                });
            }
            if (handler.getVideoHandler() != null) {
                handler.getVideoHandler().addCreativeHandlerCallback(new OnNewsPreparer() { // from class: com.outfit7.promo.news.NewsPreparer.3
                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onCacheReadError(PromoCreativeImageHandler h, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageCacheReadError(handler, false, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onZeroCacheReadError(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImageZeroCacheReadError(handler, false);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onCacheWriteError(PromoCreativeImageHandler h, int fileSize, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageCacheWriteError(handler, false, fileSize, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onDownloadStart(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImageDownloadStart(handler, false);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onDownloadError(PromoCreativeImageHandler h, Exception e) {
                        NewsPreparer.this.eventReporter.onCreativeImageDownloadError(handler, false, e);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onPrepareStart(PromoCreativeImageHandler h) {
                        NewsPreparer.this.eventReporter.onCreativeImagePrepareStart(handler, false);
                    }

                    @Override // com.outfit7.promo.news.OnNewsPreparer
                    public void onPrepareFinish(PromoCreativeImageHandler h, boolean fromCache) {
                        NewsPreparer.this.eventReporter.onCreativeImagePrepareFinish(handler, false, fromCache);
                    }
                });
            }
        }
    }

    public void startPreparingHandlers(OnNewsPrepared callback) {
        safedk_Assert_state_776a5a37016f72257e962a7b1d772956(!this.isStarted, "Already started");
        this.isStarted = true;
        this.newsPreparedCallback = callback;
        continuePreparingFirstHandlers(false);
    }

    public void startPreparingHandlersForOpen() {
        continuePreparingFirstHandlers(true);
    }

    public void startPreparingHandlerForShow(NewsCreativeHandler handler) {
        checkAndStartPreparingHandler(handler, true, true);
    }

    protected void continuePreparingFirstHandlers(boolean openMode) {
        if (!shouldPreloadCreatives(openMode)) {
            callDoneCallback();
            return;
        }
        boolean firstHandlerDone = true;
        boolean allDone = true;
        synchronized (this) {
            for (int i = 0; i < this.creativeHandlers.size(); i++) {
                NewsCreativeHandler h = this.creativeHandlers.get(i);
                if (i == 0) {
                    firstHandlerDone = h.isDone();
                }
                if (!h.isDone()) {
                    allDone = false;
                    break;
                }
            }
        }
        if (firstHandlerDone && isFirstDoneCreativeEnough()) {
            callDoneCallback();
            if (!shouldPreloadAllCreatives(openMode)) {
                return;
            }
        }
        if (allDone) {
            callDoneCallback();
        } else {
            startPreparingFirstHandlers(openMode);
        }
    }

    protected void callDoneCallback() {
        OnNewsPrepared callback;
        synchronized (this) {
            callback = this.newsPreparedCallback;
            this.newsPreparedCallback = null;
        }
        if (callback != null) {
            callback.onPreparerDone();
        }
    }

    protected void startPreparingFirstHandlers(boolean openMode) {
        for (int i = 0; i < this.creativeHandlers.size(); i++) {
            NewsCreativeHandler h = this.creativeHandlers.get(i);
            checkAndStartPreparingHandler(h, openMode, false);
        }
    }

    protected boolean checkAndStartPreparingHandler(final NewsCreativeHandler handler, final boolean openMode, boolean force) {
        int preparingCount = this.preparingHandlerCount;
        com.outfit7.funnetworks.util.Logger.verbose(this.TAG, String.format("Checking handler %s (preparing=%d, max=%d): %s", handler, Integer.valueOf(preparingCount), Integer.valueOf(getNewsData().getMaxConcurrentPrepare()), handler.getCreativeData().getId()));
        if ((!force && preparingCount >= this.newsData.getMaxConcurrentPrepare()) || !handler.canPrepare(force)) {
            return false;
        }
        com.outfit7.funnetworks.util.Logger.verbose(this.TAG, "Trying handler: '%s'", (Object) handler.getCreativeData().getId());
        TaskFeedback callback = new TaskFeedback() { // from class: com.outfit7.promo.news.NewsPreparer.4
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
                NewsPreparer.this.onHandlerPreparingStart(handler, openMode);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
                NewsPreparer.this.onHandlerPreparingCancel(handler, openMode);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(Object result) {
                NewsPreparer.this.onHandlerPreparingFinish(handler, openMode);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
                NewsPreparer.this.onHandlerPreparingError(e, handler, openMode);
            }
        };
        handler.prepareAsync(callback, force);
        return true;
    }

    protected void onHandlerPreparingStart(NewsCreativeHandler handler, boolean openMode) {
        this.preparingHandlerCount++;
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Started handler: '%s' --- '%s' --- '%s'", handler.getCreativeData().getId(), Boolean.valueOf(openMode), handler);
    }

    protected void onHandlerPreparingCancel(NewsCreativeHandler handler, boolean openMode) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Canceled handler: '%s' --- '%s' --- '%s'", handler.getCreativeData().getId(), Boolean.valueOf(openMode), handler);
        this.preparingHandlerCount--;
        continuePreparingFirstHandlers(openMode);
    }

    protected void onHandlerPreparingFinish(NewsCreativeHandler handler, boolean openMode) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Finished handler: '%s' --- '%s' --- '%s'", handler.getCreativeData().getId(), Boolean.valueOf(openMode), handler);
        this.preparingHandlerCount--;
        continuePreparingFirstHandlers(openMode);
    }

    protected void onHandlerPreparingError(Exception e, NewsCreativeHandler handler, boolean openMode) {
        com.outfit7.funnetworks.util.Logger.warning(this.TAG, "Error handler: '%s' --- '%s' --- '%s'", handler.getCreativeData().getId(), Boolean.valueOf(openMode), handler, e);
        this.preparingHandlerCount--;
        continuePreparingFirstHandlers(openMode);
    }

    protected boolean isFirstDoneCreativeEnough() {
        return this.newsData.getPrecacheStrategy() != NewsPrecacheStrategy.ALL;
    }

    protected boolean shouldPreloadCreatives(boolean openMode) {
        switch (this.newsData.getPrecacheStrategy()) {
            case NONE:
                return false;
            case ALL_ON_OPEN:
                return openMode;
            case FIRST:
            case FIRST_THEN_OPEN:
            case FIRST_THEN_ALL:
            case ALL:
                return true;
            default:
                throw new IllegalArgumentException("Unknown NewsData.PrecacheStrategy: " + this.newsData.getPrecacheStrategy());
        }
    }

    protected boolean shouldPreloadAllCreatives(boolean openMode) {
        switch (this.newsData.getPrecacheStrategy()) {
            case NONE:
            case FIRST:
                return false;
            case ALL_ON_OPEN:
            case FIRST_THEN_OPEN:
                return openMode;
            case FIRST_THEN_ALL:
            case ALL:
                return true;
            default:
                throw new IllegalArgumentException("Unknown NewsData.PrecacheStrategy: " + this.newsData.getPrecacheStrategy());
        }
    }

    public List<NewsCreativeHandler> getCreativeHandlers() {
        return this.creativeHandlers;
    }

    public NewsData getNewsData() {
        return this.newsData;
    }

    public void setNewsData(NewsData newsData) {
        this.newsData = newsData;
    }

    public void setEventReporter(NewsEventReporter eventReporter) {
        this.eventReporter = eventReporter;
    }

    public void setImageHandlerPool(PromoCreativeImageHandlerPool imageHandlerPool) {
        this.imageHandlerPool = imageHandlerPool;
    }

    public void setCacheDirPath(String cacheDirPath) {
        this.cacheDirPath = cacheDirPath;
    }
}
