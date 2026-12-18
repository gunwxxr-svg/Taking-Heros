package tv.superawesome.lib.saevents;

import android.content.Context;
import com.hyprmx.android.sdk.ApiHelperImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import tv.superawesome.lib.saevents.events.SAServerEvent;
import tv.superawesome.lib.saevents.events.SAURLEvent;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.vastad.SAVASTEvent;

/* JADX INFO: loaded from: classes3.dex */
public class SAVASTModule {
    private SAURLEvent vastClickThrough;
    private List<SAURLEvent> vastClickTracking;
    private List<SAURLEvent> vastComplete;
    private List<SAURLEvent> vastCreativeView;
    private List<SAURLEvent> vastError;
    private List<SAURLEvent> vastFirstQuartile;
    private List<SAURLEvent> vastImpression;
    private List<SAURLEvent> vastMidpoint;
    private List<SAURLEvent> vastStart;
    private List<SAURLEvent> vastThirdQuartile;

    public SAVASTModule(Context context, SAAd ad) {
        this(context, ad, Executors.newSingleThreadExecutor(), 15000, false);
    }

    public SAVASTModule(Context context, SAAd ad, Executor executor, int timeout, boolean isDebug) {
        this.vastClickThrough = null;
        this.vastError = new ArrayList();
        this.vastImpression = new ArrayList();
        this.vastCreativeView = new ArrayList();
        this.vastStart = new ArrayList();
        this.vastFirstQuartile = new ArrayList();
        this.vastMidpoint = new ArrayList();
        this.vastThirdQuartile = new ArrayList();
        this.vastComplete = new ArrayList();
        this.vastClickTracking = new ArrayList();
        try {
            for (SAVASTEvent event : ad.creative.details.media.vastAd.events) {
                if (event.event.contains(ApiHelperImpl.PARAM_PRELOADED_OFFERS_CLICK_THROUGH_URL)) {
                    this.vastClickThrough = new SAURLEvent(context, event.URL, executor, timeout, isDebug);
                }
                if (event.event.contains("vast_error")) {
                    this.vastError.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_impression")) {
                    this.vastImpression.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_creativeView")) {
                    this.vastCreativeView.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_start")) {
                    this.vastStart.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_firstQuartile")) {
                    this.vastFirstQuartile.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_midpoint")) {
                    this.vastMidpoint.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_thirdQuartile")) {
                    this.vastThirdQuartile.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains("vast_complete")) {
                    this.vastComplete.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
                if (event.event.contains(ApiHelperImpl.PARAM_PRELOADED_OFFERS_CLICK_TRACKING_URL)) {
                    this.vastClickTracking.add(new SAURLEvent(context, event.URL, executor, timeout, isDebug));
                }
            }
        } catch (Exception e) {
        }
    }

    public String getVASTClickThroughEvent() {
        return this.vastClickThrough != null ? this.vastClickThrough.getUrl() : "";
    }

    public void triggerVastClickThroughEvent(SAServerEvent.Listener listener) {
        if (this.vastClickThrough != null) {
            this.vastClickThrough.triggerEvent(listener);
        }
    }

    public void triggerVASTErrorEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastError) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTImpressionEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastImpression) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTCreativeViewEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastCreativeView) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTStartEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastStart) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTFirstQuartileEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastFirstQuartile) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTMidpointEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastMidpoint) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTThirdQuartileEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastThirdQuartile) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTCompleteEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastComplete) {
            event.triggerEvent(listener);
        }
    }

    public void triggerVASTClickTrackingEvent(SAServerEvent.Listener listener) {
        for (SAURLEvent event : this.vastClickTracking) {
            event.triggerEvent(listener);
        }
    }

    public SAURLEvent getVastClickThrough() {
        return this.vastClickThrough;
    }

    public List<SAURLEvent> getVastError() {
        return this.vastError;
    }

    public List<SAURLEvent> getVastImpression() {
        return this.vastImpression;
    }

    public List<SAURLEvent> getVastCreativeView() {
        return this.vastCreativeView;
    }

    public List<SAURLEvent> getVastStart() {
        return this.vastStart;
    }

    public List<SAURLEvent> getVastFirstQuartile() {
        return this.vastFirstQuartile;
    }

    public List<SAURLEvent> getVastMidpoint() {
        return this.vastMidpoint;
    }

    public List<SAURLEvent> getVastThirdQuartile() {
        return this.vastThirdQuartile;
    }

    public List<SAURLEvent> getVastComplete() {
        return this.vastComplete;
    }

    public List<SAURLEvent> getVastClickTracking() {
        return this.vastClickTracking;
    }
}
