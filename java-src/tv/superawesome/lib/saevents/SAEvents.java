package tv.superawesome.lib.saevents;

import android.app.Application;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.VideoView;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.sasession.session.ISASession;

/* JADX INFO: loaded from: classes4.dex */
public class SAEvents {
    private SAMoatModule moatModule;
    private SAServerModule serverModule;
    private SAVASTModule vastModule;
    private SAViewableModule viewableModule;

    public void setAd(Context context, ISASession session, SAAd ad) {
        this.serverModule = new SAServerModule(context, ad, session);
        this.vastModule = new SAVASTModule(context, ad);
        this.moatModule = new SAMoatModule(ad, true);
        this.viewableModule = new SAViewableModule();
    }

    public void unsetAd() {
        this.serverModule = null;
        this.vastModule = null;
        this.moatModule = null;
        this.viewableModule = null;
    }

    public void triggerClickEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerClickEvent(null);
        }
    }

    public void triggerImpressionEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerImpressionEvent(null);
        }
    }

    public void triggerViewableImpressionEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerViewableImpressionEvent(null);
        }
    }

    public void triggerPgOpenEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerPgOpenEvent(null);
        }
    }

    public void triggerPgCloseEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerPgCloseEvent(null);
        }
    }

    public void triggerPgFailEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerPgFailEvent(null);
        }
    }

    public void triggerPgSuccessEvent() {
        if (this.serverModule != null) {
            this.serverModule.triggerPgSuccessEvent(null);
        }
    }

    public String getVASTClickThroughEvent() {
        return this.vastModule != null ? this.vastModule.getVASTClickThroughEvent() : "";
    }

    public void triggerVASTClickThroughEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVastClickThroughEvent(null);
        }
    }

    public void triggerVASTErrorEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTErrorEvent(null);
        }
    }

    public void triggerVASTImpressionEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTImpressionEvent(null);
        }
    }

    public void triggerVASTCreativeViewEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTCreativeViewEvent(null);
        }
    }

    public void triggerVASTStartEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTStartEvent(null);
        }
    }

    public void triggerVASTFirstQuartileEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTFirstQuartileEvent(null);
        }
    }

    public void triggerVASTMidpointEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTMidpointEvent(null);
        }
    }

    public void triggerVASTThirdQuartileEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTThirdQuartileEvent(null);
        }
    }

    public void triggerVASTCompleteEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTCompleteEvent(null);
        }
    }

    public void triggerVASTClickTrackingEvent() {
        if (this.vastModule != null) {
            this.vastModule.triggerVASTClickTrackingEvent(null);
        }
    }

    public boolean isChildInRect(ViewGroup layout) {
        return this.viewableModule != null && this.viewableModule.isChildInRect(layout);
    }

    public void checkViewableStatusForDisplay(ViewGroup layout, SAViewableModule.Listener listener) {
        if (this.viewableModule != null) {
            this.viewableModule.checkViewableStatusForDisplay(layout, listener);
        }
    }

    public void checkViewableStatusForVideo(ViewGroup layout, SAViewableModule.Listener listener) {
        if (this.viewableModule != null) {
            this.viewableModule.checkViewableStatusForVideo(layout, listener);
        }
    }

    public static void initMoat(Application application, boolean loggingEnabled) {
        SAMoatModule.initMoat(application, loggingEnabled);
    }

    public String startMoatTrackingForDisplay(WebView view) {
        return this.moatModule != null ? this.moatModule.startMoatTrackingForDisplay(view) : "";
    }

    public boolean stopMoatTrackingForDisplay() {
        return this.moatModule == null || this.moatModule.stopMoatTrackingForDisplay();
    }

    public boolean startMoatTrackingForVideoPlayer(VideoView videoView, int duration) {
        return this.moatModule == null || this.moatModule.startMoatTrackingForVideoPlayer(videoView, duration);
    }

    public boolean sendMoatPlayingEvent(int position) {
        return this.moatModule == null || this.moatModule.sendPlayingEvent(position);
    }

    public boolean sendMoatStartEvent(int position) {
        return this.moatModule == null || this.moatModule.sendStartEvent(position);
    }

    public boolean sendMoatFirstQuartileEvent(int position) {
        return this.moatModule == null || this.moatModule.sendFirstQuartileEvent(position);
    }

    public boolean sendMoatMidpointEvent(int position) {
        return this.moatModule == null || this.moatModule.sendMidpointEvent(position);
    }

    public boolean sendMoatThirdQuartileEvent(int position) {
        return this.moatModule == null || this.moatModule.sendThirdQuartileEvent(position);
    }

    public boolean sendMoatCompleteEvent(int position) {
        return this.moatModule == null || this.moatModule.sendCompleteEvent(position);
    }

    public boolean stopMoatTrackingForVideoPlayer() {
        return this.moatModule == null || this.moatModule.stopMoatTrackingForVideoPlayer();
    }

    public void disableMoatLimiting() {
        if (this.moatModule != null) {
            this.moatModule.disableMoatLimiting();
        }
    }

    public SAServerModule getServerModule() {
        return this.serverModule;
    }

    public SAVASTModule getVastModule() {
        return this.vastModule;
    }

    public SAMoatModule getMoatModule() {
        return this.moatModule;
    }

    public SAViewableModule getViewableModule() {
        return this.viewableModule;
    }
}
