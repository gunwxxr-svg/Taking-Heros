package com.outfit7.promo.news.manual;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsInteraction;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes5.dex */
public class ManualNewsInteraction extends NewsInteraction {
    public static void safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(boolean p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
            Assert.isTrue(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->isTrue(ZLjava/lang/String;)V");
        }
    }

    public boolean buttonTextureLoadFailed(NewsContext context, ManualNewsButtonHandler handler) {
        com.outfit7.funnetworks.util.Logger.debug(this.TAG, "News UI button texture loading failed handler: " + handler);
        validateNewsButtonHandler(context, handler);
        boolean validContext = getNewsManager().validateNewsContext(context);
        ((ManualNewsEventReporter) getNewsEventReporter()).onButtonTextureError(context, handler, validContext);
        return validContext;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean opened(NewsContext context) {
        boolean validContext = super.opened(context);
        if (!validContext) {
            return false;
        }
        ManualNewsManager manager = (ManualNewsManager) getNewsManager();
        ManualNewsContext mcontext = (ManualNewsContext) context;
        manager.setContextOpenCount(mcontext, mcontext.getOpenCount() + 1);
        return validContext;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean shown(NewsContext context, NewsCreativeHandler handler) {
        boolean validContext = super.shown(context, handler);
        if (!validContext) {
            return false;
        }
        ManualNewsData mdata = (ManualNewsData) context.getData();
        if (mdata.getShowPolicy() != ManualNewsShowPolicy.NONE) {
            ManualNewsContext mcontext = (ManualNewsContext) context;
            NewsCreativeHandler nextHandler = findNextCreativeHandler(mcontext);
            if (nextHandler == handler || nextHandler == null) {
                ManualNewsManager manager = (ManualNewsManager) getNewsManager();
                manager.setContextLastNextShownCreativePosition(mcontext, handler.getCreativeData().getPosition());
                return validContext;
            }
            return validContext;
        }
        return validContext;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public boolean closed(NewsContext context) {
        boolean validContext = super.closed(context);
        if (!validContext) {
            return false;
        }
        ManualNewsButtonHandler handler = getUpcomingButtonHandler(context);
        if (handler != null) {
            ManualNewsContext mcontext = (ManualNewsContext) context;
            mcontext.getButtonsPreparer().startPreparingHandlerForShow(handler, null);
            return validContext;
        }
        return validContext;
    }

    protected int validateNewsButtonHandler(NewsContext context, ManualNewsButtonHandler handler) {
        ManualNewsContext mcontext = (ManualNewsContext) context;
        int handlerI = mcontext.getButtonsPreparer().getButtonHandlers().indexOf(handler);
        safedk_Assert_isTrue_92bd3c0d48f469afc2d2e31131c79a88(handlerI != -1, String.format("Handler %s not found in context %s", handler, context));
        return handlerI;
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public NewsCreativeHandler getUpcomingCreativeHandler(NewsContext context) {
        ManualNewsData mdata = (ManualNewsData) context.getData();
        List<NewsCreativeHandler> handlers = context.getPreparer().getCreativeHandlers();
        if (mdata.getShowPolicy() == ManualNewsShowPolicy.NONE) {
            return handlers.get(0);
        }
        ManualNewsContext mcontext = (ManualNewsContext) context;
        NewsCreativeHandler nextHandler = findNextCreativeHandler(mcontext);
        if (nextHandler == null) {
            nextHandler = handlers.get(0);
        }
        return nextHandler;
    }

    public ManualNewsButtonHandler getUpcomingButtonHandler(NewsContext context) {
        ManualNewsContext mcontext = (ManualNewsContext) context;
        NewsCreativeHandler handler = getUpcomingCreativeHandler(context);
        return mcontext.getButtonsPreparer().getButtonHandler((ManualNewsCreativeData) handler.getCreativeData());
    }

    public ManualNewsButtonHandler getRecommendedUpcomingButtonHandler(NewsContext context) {
        ManualNewsButtonHandler handler = getUpcomingButtonHandler(context);
        ManualNewsContext mcontext = (ManualNewsContext) context;
        if (mcontext.getOpenCount() <= 0 && !handler.isDone()) {
            return null;
        }
        return handler;
    }

    protected NewsCreativeHandler findNextCreativeHandler(ManualNewsContext context) {
        List<NewsCreativeHandler> handlers = context.getPreparer().getCreativeHandlers();
        if (context.getLastNextShownCreativePosition() == 0) {
            return handlers.get(0);
        }
        for (int i = 0; i < handlers.size(); i++) {
            NewsCreativeHandler h = handlers.get(i);
            if (h.getCreativeData().getPosition() == context.getLastNextShownCreativePosition()) {
                if (i == handlers.size() - 1) {
                    return null;
                }
                return handlers.get(i + 1);
            }
        }
        return handlers.get(0);
    }

    public void buttonShown(ManualNewsButtonHandler handler) {
        if (handler.getCreativeData().getButtonImpressionUrl() != null) {
            ManualNewsManager manager = (ManualNewsManager) getNewsManager();
            boolean validImpression = manager.setButtonImpression(handler);
            if (validImpression) {
                makeImpressionToBackend(handler.getCreativeData().getButtonImpressionUrl());
            }
        }
    }

    public void buttonClicked(ManualNewsButtonHandler handler) {
        if (handler.getCreativeData().getButtonClickUrl() != null) {
            makeClickToBackend(handler.getCreativeData().getButtonClickUrl());
        }
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    public void dumpAllStatus() {
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Manual news ready: " + getNewsManager().isNewsReady());
        ManualNewsContext mcontext = (ManualNewsContext) getNewsManager().getCurrentNewsContext();
        if (mcontext == null) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "No context");
            return;
        }
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Open count: " + mcontext.getOpenCount());
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Last next-shown creative position: " + mcontext.getLastNextShownCreativePosition());
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Upcoming creative: " + getUpcomingCreativeHandler(mcontext));
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Upcoming button: " + getUpcomingButtonHandler(mcontext));
        List<NewsCreativeHandler> chs = mcontext.getPreparer().getCreativeHandlers();
        if (chs == null || chs.size() == 0) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "No creative handlers");
        } else {
            for (NewsCreativeHandler h : chs) {
                dumpCreativeHandlerStatus(h);
            }
        }
        List<ManualNewsButtonHandler> bhs = mcontext.getButtonsPreparer().getButtonHandlers();
        if (bhs == null || bhs.size() == 0) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "No button handlers");
            return;
        }
        for (ManualNewsButtonHandler h2 : bhs) {
            dumpButtonHandlerStatus(h2);
        }
    }

    public void dumpButtonHandlerStatus(ManualNewsButtonHandler handler) {
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "Checking button handler: " + handler);
        ManualNewsCreativeData data = handler.getCreativeData();
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "* Data: " + data);
        com.outfit7.funnetworks.util.Logger.info(this.TAG, "* Button Image Url: " + data.getButtonImageUrl());
        if (handler.isReady()) {
            com.outfit7.funnetworks.util.Logger.info(this.TAG, "** Ready");
            com.outfit7.funnetworks.util.Logger.info(this.TAG, String.format("*** Cache: %d kB %s", Integer.valueOf(handler.getButtonImageData().length / 1024), handler.getButtonImageHandler().getCache().getFilePath()));
        } else if (handler.isPreparing()) {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "** Preparing...");
        } else {
            com.outfit7.funnetworks.util.Logger.warning(this.TAG, "** Not prepared / Error");
        }
    }

    @Override // com.outfit7.promo.news.NewsInteraction
    protected String adjustBackendLink(String link) {
        String adjustedLink = super.adjustBackendLink(link);
        if (this.nonClassicEnabled && this.placementId != null) {
            String sep = Constants.RequestParameters.AMPERSAND;
            if (!link.contains("?")) {
                sep = "?";
            }
            StringBuilder sb = new StringBuilder(adjustedLink);
            sb.append(sep).append("o=").append(this.placementId.toLowerCase());
            return sb.toString();
        }
        return adjustedLink;
    }
}
