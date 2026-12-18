package com.integralads.avid.library.adcolony.session.internal;

import android.content.Context;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.webkit.WebView;
import com.integralads.avid.library.adcolony.deferred.AvidDeferredAdSessionListener;
import com.integralads.avid.library.adcolony.deferred.AvidDeferredAdSessionListenerImpl;
import com.integralads.avid.library.adcolony.session.ExternalAvidAdSessionContext;
import com.integralads.avid.library.adcolony.session.internal.jsbridge.AvidBridgeManager;
import com.integralads.avid.library.adcolony.session.internal.jsbridge.AvidWebViewManager;
import com.integralads.avid.library.adcolony.utils.AvidJSONUtil;
import com.integralads.avid.library.adcolony.utils.AvidTimestamp;
import com.integralads.avid.library.adcolony.weakreference.AvidView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InternalAvidAdSession<T extends View> implements AvidBridgeManager.AvidBridgeManagerListener {
    private final InternalAvidAdSessionContext a;
    private AvidBridgeManager b;
    private AvidWebViewManager c;
    private AvidView<T> d;
    private AvidDeferredAdSessionListenerImpl e;
    private InternalAvidAdSessionListener f;
    private boolean g;
    private boolean h;
    private final ObstructionsWhiteList i;
    private a j;
    private double k;

    public abstract MediaType getMediaType();

    public abstract SessionType getSessionType();

    public abstract WebView getWebView();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/session/internal/InternalAvidAdSession$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/internal/InternalAvidAdSession$a;-><clinit>()V");
            safedk_InternalAvidAdSession$a_clinit_1561a2c7b2c9e381e44ca60c25038736();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/internal/InternalAvidAdSession$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }

        static void safedk_InternalAvidAdSession$a_clinit_1561a2c7b2c9e381e44ca60c25038736() {
            a = new a("AD_STATE_IDLE", 0);
            b = new a("AD_STATE_VISIBLE", 1);
            c = new a("AD_STATE_HIDDEN", 2);
            d = new a[]{a, b, c};
        }
    }

    public InternalAvidAdSession(Context context, String avidAdSessionId, ExternalAvidAdSessionContext avidAdSessionContext) {
        this.a = new InternalAvidAdSessionContext(context, avidAdSessionId, getSessionType().toString(), getMediaType().toString(), avidAdSessionContext);
        this.b = new AvidBridgeManager(this.a);
        this.b.setListener(this);
        this.c = new AvidWebViewManager(this.a, this.b);
        this.d = new AvidView<>(null);
        this.g = !avidAdSessionContext.isDeferred();
        if (!this.g) {
            this.e = new AvidDeferredAdSessionListenerImpl(this, this.b);
        }
        this.i = new ObstructionsWhiteList();
        c();
    }

    public String getAvidAdSessionId() {
        return this.a.getAvidAdSessionId();
    }

    public ExternalAvidAdSessionContext getAvidAdSessionContext() {
        return this.a.getAvidAdSessionContext();
    }

    public T getView() {
        return this.d.get();
    }

    public AvidDeferredAdSessionListener getAvidDeferredAdSessionListener() {
        return this.e;
    }

    public InternalAvidAdSessionListener getListener() {
        return this.f;
    }

    public void setListener(InternalAvidAdSessionListener listener) {
        this.f = listener;
    }

    public boolean isEmpty() {
        return this.d.isEmpty();
    }

    public boolean isActive() {
        return this.h;
    }

    public boolean isReady() {
        return this.g;
    }

    public AvidBridgeManager getAvidBridgeManager() {
        return this.b;
    }

    public ObstructionsWhiteList getObstructionsWhiteList() {
        return this.i;
    }

    public void registerAdView(T adView) {
        if (!doesManageView(adView)) {
            c();
            this.d.set(adView);
            onViewRegistered();
            sessionStateCanBeChanged();
        }
    }

    public void unregisterAdView(T adView) {
        if (doesManageView(adView)) {
            c();
            cleanupViewState();
            this.d.set(null);
            onViewUnregistered();
            sessionStateCanBeChanged();
        }
    }

    public boolean doesManageView(View view) {
        return this.d.contains(view);
    }

    public void onStart() {
    }

    public void onEnd() {
        cleanupViewState();
        if (this.e != null) {
            this.e.destroy();
        }
        this.b.destroy();
        this.c.destroy();
        this.g = false;
        sessionStateCanBeChanged();
        if (this.f != null) {
            this.f.sessionDidEnd(this);
        }
    }

    public void onReady() {
        this.g = true;
        sessionStateCanBeChanged();
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.jsbridge.AvidBridgeManager.AvidBridgeManagerListener
    public void avidBridgeManagerDidInjectAvidJs() {
        sessionStateCanBeChanged();
    }

    public void setScreenMode(boolean isScreenOn) {
        if (isActive()) {
            this.b.publishAppState(isScreenOn ? "active" : "inactive");
        }
    }

    public void publishNativeViewStateCommand(String viewStateCommand, double timestamp) {
        if (timestamp > this.k) {
            this.b.callAvidbridge(viewStateCommand);
            this.j = a.b;
        }
    }

    public void publishEmptyNativeViewStateCommand(String viewStateCommand, double timestamp) {
        if (timestamp > this.k && this.j != a.c) {
            this.b.callAvidbridge(viewStateCommand);
            this.j = a.c;
        }
    }

    protected void cleanupViewState() {
        if (isActive()) {
            this.b.publishNativeViewState(AvidJSONUtil.getEmptyTreeJSONObject().toString());
        }
    }

    protected void onViewRegistered() {
    }

    protected void onViewUnregistered() {
    }

    protected void updateWebViewManager() {
        this.c.setWebView(getWebView());
    }

    protected void sessionStateCanBeChanged() {
        boolean z = this.b.isActive() && this.g && !isEmpty();
        if (this.h != z) {
            setActive(z);
        }
    }

    protected void setActive(boolean isActive) {
        this.h = isActive;
        if (this.f != null) {
            if (isActive) {
                this.f.sessionHasBecomeActive(this);
            } else {
                this.f.sessionHasResignedActive(this);
            }
        }
    }

    private void c() {
        this.k = AvidTimestamp.getCurrentTime();
        this.j = a.a;
    }

    @VisibleForTesting
    void a(AvidBridgeManager avidBridgeManager) {
        this.b = avidBridgeManager;
    }

    @VisibleForTesting
    a a() {
        return this.j;
    }

    @VisibleForTesting
    double b() {
        return this.k;
    }

    @VisibleForTesting
    void a(AvidWebViewManager avidWebViewManager) {
        this.c = avidWebViewManager;
    }
}
