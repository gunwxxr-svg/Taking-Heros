package com.outfit7.promo.news;

import android.content.Context;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.promo.news.creative.PromoCreativeData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.springframework.util.Assert;
import org.springframework.util.FileCopyUtils;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class NewsInteraction {
    protected final String TAG = getClass().getSimpleName();
    private int backendCallTimeoutMs = 30000;
    private int creativeImpressionCallBits;
    private NewsEventReporter newsEventReporter;
    private NewsManager newsManager;
    protected boolean nonClassicEnabled;
    protected String placementId;
    private boolean shouldUiCloseOnPause;

    public static void safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(boolean p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
            Assert.isTrue(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
        }
    }

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    public boolean opened(final NewsContext context) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI opened");
        boolean validContext = this.newsManager.validateNewsContext(context);
        this.shouldUiCloseOnPause = false;
        this.creativeImpressionCallBits = 0;
        this.newsEventReporter.onNewsOpen(context, validContext);
        Thread thread = new Thread(new Runnable() { // from class: com.outfit7.promo.news.NewsInteraction.1
            @Override // java.lang.Runnable
            public void run() {
                context.getPreparer().startPreparingHandlersForOpen();
            }
        });
        thread.start();
        return validContext;
    }

    public boolean textureLoadFailed(NewsContext context, NewsCreativeHandler handler, boolean overlayImage) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI texture loading failed handler: '%s'", (Object) handler);
        validateNewsCreativeHandler(context, handler);
        boolean validContext = this.newsManager.validateNewsContext(context);
        this.newsEventReporter.onCreativeTextureError(context, handler, overlayImage, validContext);
        return validContext;
    }

    public boolean shown(final NewsContext context, final NewsCreativeHandler handler) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI shown handler: '%s'", (Object) handler);
        validateNewsCreativeHandler(context, handler);
        boolean validContext = this.newsManager.validateNewsContext(context);
        String typeSuffix = "&cT=static";
        this.shouldUiCloseOnPause = false;
        this.newsEventReporter.onCreativeShow(context, handler, validContext);
        Thread thread = new Thread(new Runnable() { // from class: com.outfit7.promo.news.NewsInteraction.2
            @Override // java.lang.Runnable
            public void run() {
                context.getPreparer().startPreparingHandlerForShow(handler);
            }
        });
        thread.start();
        if (handler.getVideoHandler() != null && handler.getVideoHandler().isReady()) {
            typeSuffix = "&cT=video";
        }
        checkAndMakeImpressionToBackend(handler.getCreativeData(), typeSuffix);
        return validContext;
    }

    public void videoStarted(NewsContext context, NewsCreativeHandler handler) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News video started");
        this.newsEventReporter.onVideoStarted(context, handler);
    }

    public void videoCompleted(NewsContext context, int percent, NewsCreativeHandler handler) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News video completed: '%d'", (Object) Integer.valueOf(percent));
        this.newsEventReporter.onVideoCompleted(context, percent, handler);
    }

    public void videoClicked(NewsContext context, int percent, NewsCreativeHandler handler) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News video clicked: '%d'", (Object) Integer.valueOf(percent));
        this.newsEventReporter.onVideoClicked(context, percent, handler);
    }

    public void videoClosed(NewsContext context, int percent, NewsCreativeHandler handler) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News video closed: '%d'", (Object) Integer.valueOf(percent));
        this.newsEventReporter.onVideoClosed(context, percent, handler);
    }

    protected boolean checkAndMakeImpressionToBackend(PromoCreativeData creative, String suffix) {
        if (!safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(creative.getImpressionUrl())) {
            return false;
        }
        int position = 1 << creative.getPosition();
        boolean firstShow = (this.creativeImpressionCallBits & position) != position;
        if (!firstShow) {
            return false;
        }
        makeImpressionToBackend(creative.getImpressionUrl() + suffix);
        this.creativeImpressionCallBits |= position;
        return true;
    }

    protected void makeImpressionToBackend(String impressionUrl) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Making impression to BE with URL: '%s'", (Object) impressionUrl);
        callBackend(impressionUrl, "Error in impression response");
    }

    public boolean clicked(NewsContext newsContext, NewsCreativeHandler handler, Context context) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI was clicked inside from handler: '%s'", (Object) handler);
        validateNewsCreativeHandler(newsContext, handler);
        boolean validContext = this.newsManager.validateNewsContext(newsContext);
        this.shouldUiCloseOnPause = newsContext.getData().isShouldCloseOnClick();
        this.newsEventReporter.onCreativeClick(newsContext, handler, validContext);
        String typeSuffix = "&cT=static";
        if (handler.getVideoHandler() != null && handler.getVideoHandler().isReady()) {
            typeSuffix = "&cT=video";
        }
        String clickUrl = handler.getCreativeData().getClickUrl() + typeSuffix;
        String actionUrl = handler.getCreativeData().getActionUrl();
        if (safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(actionUrl)) {
            makeClickToBackend(clickUrl);
            makeAction(actionUrl, context);
        } else {
            makeAction(clickUrl, context);
        }
        return validContext;
    }

    protected void makeClickToBackend(String clickUrl) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Making click to BE with URL: '%s'", (Object) clickUrl);
        callBackend(clickUrl, "Error in click response");
    }

    protected void makeAction(String actionUrl, Context context) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "Opening URL: '%s'", (Object) actionUrl);
        Util.openURL(actionUrl, context);
    }

    public boolean shouldCloseOnPause(NewsContext context) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI should close itself on pause: '%s'", (Object) Boolean.valueOf(this.shouldUiCloseOnPause));
        return this.shouldUiCloseOnPause;
    }

    public boolean closed(NewsContext context) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI close/back button clicked");
        boolean validContext = this.newsManager.validateNewsContext(context);
        this.shouldUiCloseOnPause = false;
        this.creativeImpressionCallBits = 0;
        this.newsEventReporter.onNewsClose(context, validContext);
        return validContext;
    }

    protected int validateNewsCreativeHandler(NewsContext context, NewsCreativeHandler handler) {
        int handlerI = context.getPreparer().getCreativeHandlers().indexOf(handler);
        safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(handlerI != -1, String.format("Handler %s not found in context %s", handler, context));
        return handlerI;
    }

    public NewsCreativeHandler getUpcomingCreativeHandler(NewsContext context) {
        return context.getPreparer().getCreativeHandlers().get(0);
    }

    protected void callBackend(final String link, final String errorText) {
        Thread thread = new Thread(new Runnable() { // from class: com.outfit7.promo.news.NewsInteraction.3
            public static int safedk_FileCopyUtils_copy_114a599b1720ab6f90dbc8d900f3baa7(InputStream p0, OutputStream p1) throws IOException {
                Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/InputStream;Ljava/io/OutputStream;)I");
                if (!DexBridge.isSDKEnabled("org.springframework")) {
                    return 0;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/InputStream;Ljava/io/OutputStream;)I");
                int iCopy = FileCopyUtils.copy(p0, p1);
                startTimeStats.stopMeasure("Lorg/springframework/util/FileCopyUtils;->copy(Ljava/io/InputStream;Ljava/io/OutputStream;)I");
                return iCopy;
            }

            @Override // java.lang.Runnable
            public void run() {
                HttpURLConnection urlConnection = null;
                try {
                    URL url = new URL(NewsInteraction.this.adjustBackendLink(link));
                    urlConnection = (HttpURLConnection) url.openConnection();
                    urlConnection.setReadTimeout(NewsInteraction.this.backendCallTimeoutMs);
                    urlConnection.setConnectTimeout(NewsInteraction.this.backendCallTimeoutMs);
                    urlConnection.setRequestProperty("USER-AGENT", "");
                    int code = urlConnection.getResponseCode();
                    if (code > 400) {
                        InputStream in = urlConnection.getErrorStream();
                        ByteArrayOutputStream bos = new ByteArrayOutputStream();
                        safedk_FileCopyUtils_copy_114a599b1720ab6f90dbc8d900f3baa7(in, bos);
                        String error = new String(bos.toByteArray());
                        if (!error.isEmpty()) {
                            com.outfit7.funnetworks.util.Logger.warning(NewsInteraction.this.TAG, errorText + ": " + error);
                        }
                    }
                } catch (Exception e) {
                    if (urlConnection != null) {
                        urlConnection.disconnect();
                    }
                    com.outfit7.funnetworks.util.Logger.warning(NewsInteraction.this.TAG, errorText, (Throwable) e);
                } finally {
                    if (urlConnection != null) {
                        urlConnection.disconnect();
                    }
                }
            }
        });
        thread.start();
    }

    protected String adjustBackendLink(String link) {
        return link;
    }

    public NewsManager getNewsManager() {
        return this.newsManager;
    }

    public void setNewsManager(NewsManager newsManager) {
        this.newsManager = newsManager;
    }

    public NewsEventReporter getNewsEventReporter() {
        return this.newsEventReporter;
    }

    public void setNewsEventReporter(NewsEventReporter newsEventReporter) {
        this.newsEventReporter = newsEventReporter;
    }

    public boolean isNonClassicEnabled() {
        return this.nonClassicEnabled;
    }

    public void setNonClassicEnabled(boolean nonClassicEnabled) {
        this.nonClassicEnabled = nonClassicEnabled;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public void setPlacementId(String placementId) {
        this.placementId = placementId;
    }

    public void dumpAllStatus() {
        NewsContext context = this.newsManager.getCurrentNewsContext();
        if (context == null) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "No context");
            return;
        }
        List<NewsCreativeHandler> handlers = context.getPreparer().getCreativeHandlers();
        if (handlers == null || handlers.isEmpty()) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "No handlers");
            return;
        }
        for (NewsCreativeHandler h : handlers) {
            dumpCreativeHandlerStatus(h);
        }
    }

    public void dumpCreativeHandlerStatus(NewsCreativeHandler handler) {
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Checking creative handler: '%s'", (Object) handler);
        NewsCreativeData data = handler.getNewsCreativeData();
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "* Data: '%s'", (Object) data);
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "* Button: '%s' text: '%s'", data.getButtonType(), data.getButtonText());
        if (handler.isReady()) {
            com.outfit7.funnetworks.util.Logger.info(this.TAG, "** Ready");
            com.outfit7.funnetworks.util.Logger.info(this.TAG, "** Background Image: '%s'", (Object) data.getBackgroundImagePosition());
            com.outfit7.funnetworks.util.Logger.info(this.TAG, "*** Url: '%s'", (Object) data.getBackgroundImageUrl());
            com.outfit7.funnetworks.util.Logger.info(this.TAG, "*** Cache: '%d' kB '%s'", Integer.valueOf(handler.getBackgroundImageData().length / 1024), handler.getBackgroundImageHandler().getCache().getFilePath());
            if (handler.shouldUseOverlayImage()) {
                com.outfit7.funnetworks.util.Logger.info(this.TAG, "** Overlay Image: '%s'", (Object) data.getOverlayImagePosition());
                com.outfit7.funnetworks.util.Logger.info(this.TAG, "*** Url: '%s'", (Object) data.getOverlayImageUrl());
                com.outfit7.funnetworks.util.Logger.info(this.TAG, "*** Cache: '%d' kB '%s'", Integer.valueOf(handler.getOverlayImageData().length / 1024), handler.getOverlayImageHandler().getCache().getFilePath());
                return;
            }
            return;
        }
        if (handler.isPreparing()) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "** Preparing...");
        } else {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "** Not prepared / Error");
        }
    }
}
