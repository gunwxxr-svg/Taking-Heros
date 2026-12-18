package com.outfit7.promo.news;

import android.app.Activity;
import android.content.Context;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.util.Logger;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NewsEventReporter implements OnCreativeDataParser, OnNewsDataParser {
    protected static final String BQ_EVENT_GID_PROMO_CREATIVE = "promo-creative";
    protected static final String BQ_EVENT_GID_PROMO_DATA = "promo-data";
    protected static final String BQ_EVENT_GID_PROMO_MAIN = "promo-main";
    protected static final String BQ_EVENT_GID_PROMO_PARSE = "promo-parse";
    protected static final String BQ_EVENT_GID_PROMO_VIDEO = "promo-video";
    protected final String TAG = getClass().getSimpleName();
    protected BigQueryTracker bigQueryTracker;
    protected Context context;
    protected String lastShowSkipReason;
    private NewsGridDataProxy newsGridDataProxy;

    protected abstract String getNewsType();

    protected Date getDataTime() {
        return this.newsGridDataProxy.getDataTime();
    }

    public boolean areNewsEventsActive(String groupId) {
        return this.bigQueryTracker.isGroupActive(groupId);
    }

    protected BigQueryEvent.Builder createPromoBuilder(String eventId, String groupId) {
        return new BigQueryEvent.Builder(groupId, eventId);
    }

    public void onMissingNewsData() {
        Logger.warning(this.TAG, "onMissingNewsData()");
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_DATA)) {
            BigQueryEvent event = createPromoBuilder("data-missing", BQ_EVENT_GID_PROMO_DATA).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    @Override // com.outfit7.promo.news.OnNewsDataParser
    public void onNewsParseError(JSONObject dataJ, Exception error) {
        Logger.warning(this.TAG, "onNewsParseError: '%s'", dataJ, error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_PARSE)) {
            BigQueryEvent event = createPromoBuilder("parse-error", BQ_EVENT_GID_PROMO_PARSE).setP2(error.getMessage()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    @Override // com.outfit7.promo.news.OnCreativeDataParser
    public void onCreativeParseError(JSONObject dataJ, Exception error) {
        Logger.warning(this.TAG, "onCreativeParseError: '%s'", dataJ, error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_PARSE)) {
            BigQueryEvent event = createPromoBuilder("parse-error-creative", BQ_EVENT_GID_PROMO_PARSE).setP2(error.getMessage()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    @Override // com.outfit7.promo.news.OnCreativeDataParser
    public void onButtonTextParseError(JSONObject dataJ, Exception error) {
        Logger.warning(this.TAG, "onButtonTextParseError: '%s'", dataJ, error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_PARSE)) {
            BigQueryEvent event = createPromoBuilder("parse-error-buttontext", BQ_EVENT_GID_PROMO_PARSE).setP2(error.getMessage()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onNoValidCreatives(NewsData news) {
        Logger.debug(this.TAG, "onNoValidCreatives: '%s'", (Object) news);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("no-valid-creatives", BQ_EVENT_GID_PROMO_MAIN).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onPrepareCreativesStart(NewsData news) {
        Logger.debug(this.TAG, "onPrepareCreativesStart: '%s'", (Object) news);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("prepare-start", BQ_EVENT_GID_PROMO_MAIN).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onNewsReady(NewsData news, String appStateDescription) {
        Logger.debug(this.TAG, "onNewsReady: '%s'", (Object) news);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("show-ready", BQ_EVENT_GID_PROMO_MAIN).setP2(appStateDescription).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImageCacheReadError(NewsCreativeHandler handler, boolean overlayImage, Exception error) {
        Logger.warning(this.TAG, "onCreativeImageCacheReadError: '%s' --- '%s'", handler, Boolean.valueOf(overlayImage), error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-cache-read-error", BQ_EVENT_GID_PROMO_CREATIVE).setP2(error.getMessage()).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImageZeroCacheReadError(NewsCreativeHandler handler, boolean overlayImage) {
        Logger.warning(this.TAG, "onCreativeImageZeroCacheReadError: '%s' --- '%s'", handler, Boolean.valueOf(overlayImage));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-cache-read-error", BQ_EVENT_GID_PROMO_CREATIVE).setP2("Zero data").setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImageCacheWriteError(NewsCreativeHandler handler, boolean overlayImage, int fileSizeB, Exception error) {
        Logger.warning(this.TAG, "onCreativeImageCacheWriteError: '%s' --- '%s' --- '%d'", handler, Boolean.valueOf(overlayImage), Integer.valueOf(fileSizeB), error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-cache-write-error", BQ_EVENT_GID_PROMO_CREATIVE).setP2(error.getMessage()).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImageDownloadStart(NewsCreativeHandler handler, boolean overlayImage) {
        Logger.debug(this.TAG, "onCreativeImageDownloadStart: '%s' --- '%s'", handler, Boolean.valueOf(overlayImage));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-download-start", BQ_EVENT_GID_PROMO_CREATIVE).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImageDownloadError(NewsCreativeHandler handler, boolean overlayImage, Exception error) {
        Logger.warning(this.TAG, "onCreativeImageDownloadError: '%s' --- '%s", handler, Boolean.valueOf(overlayImage), error);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-download-error", BQ_EVENT_GID_PROMO_CREATIVE).setP2(error.getMessage()).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImagePrepareStart(NewsCreativeHandler handler, boolean overlayImage) {
        Logger.debug(this.TAG, "onCreativeImagePrepareStart: '%s' --- '%s'", handler, Boolean.valueOf(overlayImage));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-prepare-start", BQ_EVENT_GID_PROMO_CREATIVE).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeImagePrepareFinish(NewsCreativeHandler handler, boolean overlayImage, boolean fromCache) {
        Logger.debug(this.TAG, "onCreativeImagePrepareFinish: '%s' --- '%s' --- '%s'", handler, Boolean.valueOf(overlayImage), Boolean.valueOf(fromCache));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-image-prepare-finish", BQ_EVENT_GID_PROMO_CREATIVE).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP4(Long.valueOf(fromCache ? 0L : 1L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public String onShowSkip(NewsContext newsContext, String skipReason, boolean ignoreOnSamePreviousSkipReason) {
        if (ignoreOnSamePreviousSkipReason && skipReason.equals(this.lastShowSkipReason)) {
            return this.lastShowSkipReason;
        }
        Logger.debug(this.TAG, "onShowSkip: '%s' --- '%s'", newsContext, skipReason);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("show-skip", BQ_EVENT_GID_PROMO_MAIN).setP2(skipReason).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
        this.lastShowSkipReason = skipReason;
        return skipReason;
    }

    public void onNewsOpen(NewsContext newsContext, boolean validContext) {
        Logger.debug(this.TAG, "onNewsOpen: '%s' --- '%s'", newsContext, Boolean.valueOf(validContext));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("open", BQ_EVENT_GID_PROMO_MAIN).setP4(Long.valueOf(validContext ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeShow(NewsContext newsContext, NewsCreativeHandler handler, boolean validContext) {
        Logger.debug(this.TAG, "onCreativeShow: '%s' --- '%s' --- '%s'", newsContext, handler, Boolean.valueOf(validContext));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("creative-show", BQ_EVENT_GID_PROMO_MAIN).setP4(Long.valueOf(validContext ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeTextureError(NewsContext newsContext, NewsCreativeHandler handler, boolean overlayImage, boolean validContext) {
        Logger.warning(this.TAG, String.format("onCreativeTextureError(%s, %s, %b, %b)", newsContext, handler, Boolean.valueOf(overlayImage), Boolean.valueOf(validContext)));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_CREATIVE)) {
            BigQueryEvent event = createPromoBuilder("creative-texture-error", BQ_EVENT_GID_PROMO_CREATIVE).setP3(Long.valueOf(overlayImage ? 1L : 0L)).setP4(Long.valueOf(validContext ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onCreativeClick(NewsContext newsContext, NewsCreativeHandler handler, boolean validContext) {
        Logger.debug(this.TAG, "onCreativeClick: '%s' --- '%s' --- '%s'", newsContext, handler, Boolean.valueOf(validContext));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("creative-click", BQ_EVENT_GID_PROMO_MAIN).setP4(Long.valueOf(validContext ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onNewsClose(NewsContext newsContext, boolean validContext) {
        Logger.debug(this.TAG, "onNewsClose: '%s' --- '%s'", newsContext, Boolean.valueOf(validContext));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_MAIN)) {
            BigQueryEvent event = createPromoBuilder("close", BQ_EVENT_GID_PROMO_MAIN).setP4(Long.valueOf(validContext ? 1L : 0L)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onVideoStarted(NewsContext newsContext, NewsCreativeHandler handler) {
        Logger.debug(this.TAG, "onVideoStarted: '%s'", (Object) newsContext);
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_VIDEO)) {
            BigQueryEvent event = createPromoBuilder("video-started", BQ_EVENT_GID_PROMO_VIDEO).setP1(handler.getNewsCreativeData().getAdvertisedAppId()).setP2(handler.getCreativeData().getId()).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onVideoCompleted(NewsContext newsContext, int percent, NewsCreativeHandler handler) {
        Logger.debug(this.TAG, "onVideoCompleted: '%s' --- '%d'", newsContext, Integer.valueOf(percent));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_VIDEO)) {
            BigQueryEvent event = createPromoBuilder("video-completed", BQ_EVENT_GID_PROMO_VIDEO).setP1(handler.getNewsCreativeData().getAdvertisedAppId()).setP2(handler.getCreativeData().getId()).setP3(Long.valueOf(percent)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onVideoClicked(NewsContext newsContext, int percent, NewsCreativeHandler handler) {
        Logger.debug(this.TAG, "onVideoClicked: '%s' --- '%d'", newsContext, Integer.valueOf(percent));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_VIDEO)) {
            BigQueryEvent event = createPromoBuilder("video-clicked", BQ_EVENT_GID_PROMO_VIDEO).setP1(handler.getNewsCreativeData().getAdvertisedAppId()).setP2(handler.getCreativeData().getId()).setP3(Long.valueOf(percent)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void onVideoClosed(NewsContext newsContext, int percent, NewsCreativeHandler handler) {
        Logger.debug(this.TAG, "onVideoClosed: '%s' --- '%d'", newsContext, Integer.valueOf(percent));
        if (areNewsEventsActive(BQ_EVENT_GID_PROMO_VIDEO)) {
            BigQueryEvent event = createPromoBuilder("video-closed", BQ_EVENT_GID_PROMO_VIDEO).setP1(handler.getNewsCreativeData().getAdvertisedAppId()).setP2(handler.getCreativeData().getId()).setP3(Long.valueOf(percent)).setP5(getNewsType()).build(this.context);
            this.bigQueryTracker.addEvent(event);
        }
    }

    public void setBigQueryTracker(BigQueryTracker bigQueryTracker) {
        this.bigQueryTracker = bigQueryTracker;
    }

    public void setContext(Activity activity) {
        this.context = activity.getApplicationContext();
    }

    public void setNewsGridDataProxy(NewsGridDataProxy newsGridDataProxy) {
        this.newsGridDataProxy = newsGridDataProxy;
    }
}
