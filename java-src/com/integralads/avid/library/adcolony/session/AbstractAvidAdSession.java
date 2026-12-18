package com.integralads.avid.library.adcolony.session;

import android.app.Activity;
import android.view.View;
import com.integralads.avid.library.adcolony.AvidManager;
import com.integralads.avid.library.adcolony.deferred.AvidDeferredAdSessionListener;
import com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSession;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAvidAdSession<T extends View> {
    private String a = UUID.randomUUID().toString();

    public String getAvidAdSessionId() {
        return this.a;
    }

    public void registerAdView(T adView, Activity activity) {
        InternalAvidAdSession internalAvidAdSessionFindInternalAvidAdSessionById = AvidManager.getInstance().findInternalAvidAdSessionById(this.a);
        if (internalAvidAdSessionFindInternalAvidAdSessionById != null) {
            internalAvidAdSessionFindInternalAvidAdSessionById.registerAdView(adView);
        }
        AvidManager.getInstance().registerActivity(activity);
    }

    public void unregisterAdView(T adView) {
        InternalAvidAdSession internalAvidAdSessionFindInternalAvidAdSessionById = AvidManager.getInstance().findInternalAvidAdSessionById(this.a);
        if (internalAvidAdSessionFindInternalAvidAdSessionById != null) {
            internalAvidAdSessionFindInternalAvidAdSessionById.unregisterAdView(adView);
        }
    }

    public void endSession() {
        InternalAvidAdSession internalAvidAdSessionFindInternalAvidAdSessionById = AvidManager.getInstance().findInternalAvidAdSessionById(getAvidAdSessionId());
        if (internalAvidAdSessionFindInternalAvidAdSessionById != null) {
            internalAvidAdSessionFindInternalAvidAdSessionById.onEnd();
        }
    }

    public AvidDeferredAdSessionListener getAvidDeferredAdSessionListener() {
        InternalAvidAdSession internalAvidAdSessionFindInternalAvidAdSessionById = AvidManager.getInstance().findInternalAvidAdSessionById(getAvidAdSessionId());
        AvidDeferredAdSessionListener avidDeferredAdSessionListener = internalAvidAdSessionFindInternalAvidAdSessionById != null ? internalAvidAdSessionFindInternalAvidAdSessionById.getAvidDeferredAdSessionListener() : null;
        if (avidDeferredAdSessionListener == null) {
            throw new IllegalStateException("The AVID ad session is not deferred. Please ensure you are only using AvidDeferredAdSessionListener for deferred AVID ad session.");
        }
        return avidDeferredAdSessionListener;
    }

    public void registerFriendlyObstruction(View friendlyObstruction) {
        InternalAvidAdSession internalAvidAdSessionFindInternalAvidAdSessionById = AvidManager.getInstance().findInternalAvidAdSessionById(getAvidAdSessionId());
        if (internalAvidAdSessionFindInternalAvidAdSessionById != null) {
            internalAvidAdSessionFindInternalAvidAdSessionById.getObstructionsWhiteList().add(friendlyObstruction);
        }
    }
}
