package com.outfit7.promo.news.manual;

import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsEventReporter;

/* JADX INFO: loaded from: classes2.dex */
public class ManualNewsEventReporter extends NewsEventReporter {
    protected static final String BQ_EVENT_GID_PROMO_BTN = "promo-button";

    @Override // com.outfit7.promo.news.NewsEventReporter
    protected String getNewsType() {
        return "manual";
    }

    public void onButtonImageCacheReadError(ManualNewsButtonHandler handler, Exception error) {
        Logger.warning(this.TAG, "onButtonImageCacheReadError: '%s'", handler, error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-cache-read-error", BQ_EVENT_GID_PROMO_BTN).setP2(error.getMessage()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonImageZeroCacheReadError(ManualNewsButtonHandler handler) {
        Logger.warning(this.TAG, "onButtonImageZeroCacheReadError: '%s'", (Object) handler);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-cache-read-error", BQ_EVENT_GID_PROMO_BTN).setP2("Zero data").setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonImageCacheWriteError(ManualNewsButtonHandler handler, int fileSizeB, Exception error) {
        Logger.warning(this.TAG, "onButtonImageCacheWriteError: '%s' --- '%d'", handler, Integer.valueOf(fileSizeB), error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-cache-write-error", BQ_EVENT_GID_PROMO_BTN).setP2(error.getMessage()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonImageDownloadStart(ManualNewsButtonHandler handler) {
        Logger.debug(this.TAG, "onButtonImageDownloadStart: '%s'", (Object) handler);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-download-start", BQ_EVENT_GID_PROMO_BTN).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonImageDownloadError(ManualNewsButtonHandler handler, Exception error) {
        Logger.warning(this.TAG, "onButtonImageDownloadError: '%s'", handler, error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-download-error", BQ_EVENT_GID_PROMO_BTN).setP2(error.getMessage()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonImagePrepareStart(ManualNewsButtonHandler handler) {
        Logger.debug(this.TAG, "onButtonImagePrepareStart: '%s'", (Object) handler);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-prepare-start", BQ_EVENT_GID_PROMO_BTN).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonImagePrepareFinish(ManualNewsButtonHandler handler, boolean fromCache) {
        Logger.debug(this.TAG, "onButtonImagePrepareFinish: '%s' --- '%s", handler, Boolean.valueOf(fromCache));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-image-prepare-finish", BQ_EVENT_GID_PROMO_BTN).setP4(Long.valueOf(fromCache ? 0L : 1L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onButtonTextureError(NewsContext newsContext, ManualNewsButtonHandler handler, boolean validContext) {
        Logger.warning(this.TAG, "onButtonTextureError: '%s' --- '%s' --- '%s' ", newsContext, handler, Boolean.valueOf(validContext));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_BTN)) {
            BigQueryEvent event = createPromoBuilder("button-texture-error", BQ_EVENT_GID_PROMO_BTN).setP4(Long.valueOf(validContext ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }
}
