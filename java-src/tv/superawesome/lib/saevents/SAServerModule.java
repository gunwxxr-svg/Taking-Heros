package tv.superawesome.lib.saevents;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import tv.superawesome.lib.saevents.events.SAClickEvent;
import tv.superawesome.lib.saevents.events.SAImpressionEvent;
import tv.superawesome.lib.saevents.events.SAPGCloseEvent;
import tv.superawesome.lib.saevents.events.SAPGFailEvent;
import tv.superawesome.lib.saevents.events.SAPGOpenEvent;
import tv.superawesome.lib.saevents.events.SAPGSuccessEvent;
import tv.superawesome.lib.saevents.events.SAServerEvent;
import tv.superawesome.lib.saevents.events.SAViewableImpressionEvent;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.sasession.session.ISASession;

/* JADX INFO: loaded from: classes2.dex */
public class SAServerModule {
    private SAClickEvent clickEvent;
    private SAImpressionEvent impressionEvent;
    private SAPGCloseEvent sapgCloseEvent;
    private SAPGFailEvent sapgFailEvent;
    private SAPGOpenEvent sapgOpenEvent;
    private SAPGSuccessEvent sapgSuccessEvent;
    private SAViewableImpressionEvent viewableImpressionEvent;

    public SAServerModule(Context context, SAAd ad, ISASession session) {
        this(context, ad, session, Executors.newSingleThreadExecutor(), 15000, false);
    }

    public SAServerModule(Context context, SAAd ad, ISASession session, Executor executor, int timeout, boolean isDebug) {
        this.clickEvent = null;
        this.impressionEvent = null;
        this.viewableImpressionEvent = null;
        this.sapgOpenEvent = null;
        this.sapgCloseEvent = null;
        this.sapgFailEvent = null;
        this.sapgSuccessEvent = null;
        this.clickEvent = new SAClickEvent(context, ad, session, executor, timeout, isDebug);
        this.impressionEvent = new SAImpressionEvent(context, ad, session, executor, timeout, isDebug);
        this.viewableImpressionEvent = new SAViewableImpressionEvent(context, ad, session, executor, timeout, isDebug);
        this.sapgOpenEvent = new SAPGOpenEvent(context, ad, session, executor, timeout, isDebug);
        this.sapgCloseEvent = new SAPGCloseEvent(context, ad, session, executor, timeout, isDebug);
        this.sapgFailEvent = new SAPGFailEvent(context, ad, session, executor, timeout, isDebug);
        this.sapgSuccessEvent = new SAPGSuccessEvent(context, ad, session, executor, timeout, isDebug);
    }

    public void triggerClickEvent(SAServerEvent.Listener listener) {
        if (this.clickEvent != null) {
            this.clickEvent.triggerEvent(listener);
        }
    }

    public void triggerImpressionEvent(SAServerEvent.Listener listener) {
        if (this.impressionEvent != null) {
            this.impressionEvent.triggerEvent(listener);
        }
    }

    public void triggerViewableImpressionEvent(SAServerEvent.Listener listener) {
        if (this.viewableImpressionEvent != null) {
            this.viewableImpressionEvent.triggerEvent(listener);
        }
    }

    public void triggerPgOpenEvent(SAServerEvent.Listener listener) {
        if (this.sapgOpenEvent != null) {
            this.sapgOpenEvent.triggerEvent(listener);
        }
    }

    public void triggerPgCloseEvent(SAServerEvent.Listener listener) {
        if (this.sapgCloseEvent != null) {
            this.sapgCloseEvent.triggerEvent(listener);
        }
    }

    public void triggerPgFailEvent(SAServerEvent.Listener listener) {
        if (this.sapgFailEvent != null) {
            this.sapgFailEvent.triggerEvent(listener);
        }
    }

    public void triggerPgSuccessEvent(SAServerEvent.Listener listener) {
        if (this.sapgSuccessEvent != null) {
            this.sapgSuccessEvent.triggerEvent(listener);
        }
    }

    public SAClickEvent getClickEvent() {
        return this.clickEvent;
    }

    public SAImpressionEvent getImpressionEvent() {
        return this.impressionEvent;
    }

    public SAViewableImpressionEvent getViewableImpressionEvent() {
        return this.viewableImpressionEvent;
    }

    public SAPGOpenEvent getSapgOpenEvent() {
        return this.sapgOpenEvent;
    }

    public SAPGCloseEvent getSapgCloseEvent() {
        return this.sapgCloseEvent;
    }

    public SAPGFailEvent getSapgFailEvent() {
        return this.sapgFailEvent;
    }

    public SAPGSuccessEvent getSapgSuccessEvent() {
        return this.sapgSuccessEvent;
    }
}
