package com.outfit7.promo.news.manual;

import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsCreativeData;
import com.outfit7.promo.news.NewsData;
import com.outfit7.promo.news.OnNewsPreparer;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandler;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandlerPool;
import com.outfit7.talkingfriends.task.TaskFeedback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ManualNewsButtonsPreparer {
    protected final String TAG = getClass().getSimpleName();
    public List<ManualNewsButtonHandler> buttonHandlers;
    public String cacheDirPath;
    public ManualNewsEventReporter eventReporter;
    public PromoCreativeImageHandlerPool imageHandlerPool;
    public NewsData newsData;

    public void init() {
        this.buttonHandlers = new ArrayList(this.newsData.getCreatives().size());
        for (int i = 0; i < this.newsData.getCreatives().size(); i++) {
            NewsCreativeData c = (NewsCreativeData) this.newsData.getCreatives().get(i);
            ManualNewsButtonHandler handler = createHandler(c);
            if (handler != null) {
                this.buttonHandlers.add(handler);
            }
        }
    }

    protected ManualNewsButtonHandler createHandler(NewsCreativeData creative) {
        if (creative.isAdvertisedAppInstalled()) {
            return null;
        }
        ManualNewsButtonHandler handler = new ManualNewsButtonHandler((ManualNewsCreativeData) creative, this.imageHandlerPool, this.cacheDirPath);
        registerHandlerEvents(handler);
        return handler;
    }

    protected void registerHandlerEvents(final ManualNewsButtonHandler handler) {
        if (this.eventReporter != null) {
            handler.getButtonImageHandler().addCreativeHandlerCallback(new OnNewsPreparer() { // from class: com.outfit7.promo.news.manual.ManualNewsButtonsPreparer.1
                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onCacheReadError(PromoCreativeImageHandler h, Exception e) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImageCacheReadError(handler, e);
                }

                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onZeroCacheReadError(PromoCreativeImageHandler h) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImageZeroCacheReadError(handler);
                }

                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onCacheWriteError(PromoCreativeImageHandler h, int fileSize, Exception e) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImageCacheWriteError(handler, fileSize, e);
                }

                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onDownloadStart(PromoCreativeImageHandler h) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImageDownloadStart(handler);
                }

                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onDownloadError(PromoCreativeImageHandler h, Exception e) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImageDownloadError(handler, e);
                }

                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onPrepareStart(PromoCreativeImageHandler h) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImagePrepareStart(handler);
                }

                @Override // com.outfit7.promo.news.OnNewsPreparer
                public void onPrepareFinish(PromoCreativeImageHandler h, boolean fromCache) {
                    ManualNewsButtonsPreparer.this.eventReporter.onButtonImagePrepareFinish(handler, fromCache);
                }
            });
        }
    }

    public void startPreparingHandlers(OnButtonPreparer doneCallback) {
        for (int i = 0; i < this.buttonHandlers.size(); i++) {
            ManualNewsButtonHandler h = this.buttonHandlers.get(i);
            checkAndStartPreparingHandler(h, doneCallback, false);
        }
    }

    public void startPreparingHandlerForShow(ManualNewsButtonHandler handler, OnButtonPreparer doneCallback) {
        checkAndStartPreparingHandler(handler, doneCallback, true);
    }

    protected boolean checkAndStartPreparingHandler(final ManualNewsButtonHandler handler, final OnButtonPreparer doneCallback, boolean force) {
        if (!handler.canPrepare(force)) {
            return false;
        }
        TaskFeedback callback = new TaskFeedback() { // from class: com.outfit7.promo.news.manual.ManualNewsButtonsPreparer.2
            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onStart() {
                ManualNewsButtonsPreparer.this.onHandlerPreparingStart(handler);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onCancel() {
                ManualNewsButtonsPreparer.this.onHandlerPreparingCancel(handler, doneCallback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onFinish(Object result) {
                ManualNewsButtonsPreparer.this.onHandlerPreparingFinish(handler, doneCallback);
            }

            @Override // com.outfit7.talkingfriends.task.TaskFeedback
            public void onError(Exception e) {
                ManualNewsButtonsPreparer.this.onHandlerPreparingError(e, handler, doneCallback);
            }
        };
        handler.prepareAsync(callback, force);
        return true;
    }

    protected void onHandlerPreparingStart(ManualNewsButtonHandler handler) {
        Logger.debug(this.TAG, "Started button: '%s'", (Object) handler);
    }

    protected void onHandlerPreparingCancel(ManualNewsButtonHandler handler, OnButtonPreparer doneCallback) {
        Logger.debug(this.TAG, "Canceled button: '%s'", (Object) handler);
        callDoneCallback(doneCallback, handler);
    }

    protected void onHandlerPreparingFinish(ManualNewsButtonHandler handler, OnButtonPreparer doneCallback) {
        Logger.debug(this.TAG, "Finished button: '%s'", (Object) handler);
        callDoneCallback(doneCallback, handler);
    }

    protected void onHandlerPreparingError(Exception e, ManualNewsButtonHandler handler, OnButtonPreparer doneCallback) {
        Logger.warning(this.TAG, "Error button: '%s'", handler, e);
        callDoneCallback(doneCallback, handler);
    }

    protected void callDoneCallback(OnButtonPreparer callback, ManualNewsButtonHandler handler) {
        if (callback != null) {
            callback.onButtonPreparerDone(handler);
        }
    }

    public ManualNewsButtonHandler getButtonHandler(ManualNewsCreativeData creative) {
        for (int i = 0; i < this.buttonHandlers.size(); i++) {
            ManualNewsButtonHandler h = this.buttonHandlers.get(i);
            if (h.getCreativeData() == creative) {
                return h;
            }
        }
        return null;
    }

    public List<ManualNewsButtonHandler> getButtonHandlers() {
        return this.buttonHandlers;
    }

    public void setNewsData(NewsData newsData) {
        this.newsData = newsData;
    }

    public void setEventReporter(ManualNewsEventReporter eventReporter) {
        this.eventReporter = eventReporter;
    }

    public void setImageHandlerPool(PromoCreativeImageHandlerPool imageHandlerPool) {
        this.imageHandlerPool = imageHandlerPool;
    }

    public void setCacheDirPath(String cacheDirPath) {
        this.cacheDirPath = cacheDirPath;
    }
}
