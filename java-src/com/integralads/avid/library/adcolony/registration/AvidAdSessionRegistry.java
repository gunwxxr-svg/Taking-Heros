package com.integralads.avid.library.adcolony.registration;

import android.view.View;
import com.integralads.avid.library.adcolony.session.AbstractAvidAdSession;
import com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSession;
import com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSessionListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class AvidAdSessionRegistry implements InternalAvidAdSessionListener {
    private static AvidAdSessionRegistry a;
    private AvidAdSessionRegistryListener d;
    private final HashMap<String, InternalAvidAdSession> b = new HashMap<>();
    private final HashMap<String, AbstractAvidAdSession> c = new HashMap<>();
    private int e = 0;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/registration/AvidAdSessionRegistry;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/registration/AvidAdSessionRegistry;-><clinit>()V");
            safedk_AvidAdSessionRegistry_clinit_666cf9c8ad4e635832f750ee0bc237ab();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/registration/AvidAdSessionRegistry;-><clinit>()V");
        }
    }

    static void safedk_AvidAdSessionRegistry_clinit_666cf9c8ad4e635832f750ee0bc237ab() {
        a = new AvidAdSessionRegistry();
    }

    public static AvidAdSessionRegistry getInstance() {
        return a;
    }

    public AvidAdSessionRegistryListener getListener() {
        return this.d;
    }

    public void setListener(AvidAdSessionRegistryListener listener) {
        this.d = listener;
    }

    public void registerAvidAdSession(AbstractAvidAdSession avidAdSession, InternalAvidAdSession internalAvidAdSession) {
        this.c.put(avidAdSession.getAvidAdSessionId(), avidAdSession);
        this.b.put(avidAdSession.getAvidAdSessionId(), internalAvidAdSession);
        internalAvidAdSession.setListener(this);
        if (this.c.size() == 1 && this.d != null) {
            this.d.registryHasSessionsChanged(this);
        }
    }

    public Collection<InternalAvidAdSession> getInternalAvidAdSessions() {
        return this.b.values();
    }

    public Collection<AbstractAvidAdSession> getAvidAdSessions() {
        return this.c.values();
    }

    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    public boolean hasActiveSessions() {
        return this.e > 0;
    }

    public AbstractAvidAdSession findAvidAdSessionById(String avidAdSessionId) {
        return this.c.get(avidAdSessionId);
    }

    public InternalAvidAdSession findInternalAvidAdSessionById(String avidAdSessionId) {
        return this.b.get(avidAdSessionId);
    }

    public InternalAvidAdSession findInternalAvidAdSessionByView(View view) {
        for (InternalAvidAdSession internalAvidAdSession : this.b.values()) {
            if (internalAvidAdSession.doesManageView(view)) {
                return internalAvidAdSession;
            }
        }
        return null;
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSessionListener
    public void sessionDidEnd(InternalAvidAdSession session) {
        this.c.remove(session.getAvidAdSessionId());
        this.b.remove(session.getAvidAdSessionId());
        session.setListener(null);
        if (this.c.size() == 0 && this.d != null) {
            this.d.registryHasSessionsChanged(this);
        }
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSessionListener
    public void sessionHasBecomeActive(InternalAvidAdSession session) {
        this.e++;
        if (this.e == 1 && this.d != null) {
            this.d.registryHasActiveSessionsChanged(this);
        }
    }

    @Override // com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSessionListener
    public void sessionHasResignedActive(InternalAvidAdSession session) {
        this.e--;
        if (this.e == 0 && this.d != null) {
            this.d.registryHasActiveSessionsChanged(this);
        }
    }
}
