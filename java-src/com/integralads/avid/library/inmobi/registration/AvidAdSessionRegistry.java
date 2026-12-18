package com.integralads.avid.library.inmobi.registration;

import android.view.View;
import com.integralads.avid.library.inmobi.session.AbstractAvidAdSession;
import com.integralads.avid.library.inmobi.session.internal.InternalAvidAdSession;
import com.integralads.avid.library.inmobi.session.internal.InternalAvidAdSessionListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class AvidAdSessionRegistry implements InternalAvidAdSessionListener {
    private static AvidAdSessionRegistry instance;
    private AvidAdSessionRegistryListener listener;
    private final HashMap<String, InternalAvidAdSession> internalAvidAdSessions = new HashMap<>();
    private final HashMap<String, AbstractAvidAdSession> avidAdSessions = new HashMap<>();
    private int activeSessionCount = 0;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/registration/AvidAdSessionRegistry;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/registration/AvidAdSessionRegistry;-><clinit>()V");
            safedk_AvidAdSessionRegistry_clinit_2b21f301e9dd61ff9ad2212c7551798a();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/registration/AvidAdSessionRegistry;-><clinit>()V");
        }
    }

    static void safedk_AvidAdSessionRegistry_clinit_2b21f301e9dd61ff9ad2212c7551798a() {
        instance = new AvidAdSessionRegistry();
    }

    public static AvidAdSessionRegistry getInstance() {
        return instance;
    }

    public AvidAdSessionRegistryListener getListener() {
        return this.listener;
    }

    public void setListener(AvidAdSessionRegistryListener avidAdSessionRegistryListener) {
        this.listener = avidAdSessionRegistryListener;
    }

    public void registerAvidAdSession(AbstractAvidAdSession abstractAvidAdSession, InternalAvidAdSession internalAvidAdSession) {
        this.avidAdSessions.put(abstractAvidAdSession.getAvidAdSessionId(), abstractAvidAdSession);
        this.internalAvidAdSessions.put(abstractAvidAdSession.getAvidAdSessionId(), internalAvidAdSession);
        internalAvidAdSession.setListener(this);
        if (this.avidAdSessions.size() == 1 && this.listener != null) {
            this.listener.registryHasSessionsChanged(this);
        }
    }

    public Collection<InternalAvidAdSession> getInternalAvidAdSessions() {
        return this.internalAvidAdSessions.values();
    }

    public Collection<AbstractAvidAdSession> getAvidAdSessions() {
        return this.avidAdSessions.values();
    }

    public boolean isEmpty() {
        return this.avidAdSessions.isEmpty();
    }

    public boolean hasActiveSessions() {
        return this.activeSessionCount > 0;
    }

    public AbstractAvidAdSession findAvidAdSessionById(String str) {
        return this.avidAdSessions.get(str);
    }

    public InternalAvidAdSession findInternalAvidAdSessionById(String str) {
        return this.internalAvidAdSessions.get(str);
    }

    public InternalAvidAdSession findInternalAvidAdSessionByView(View view) {
        for (InternalAvidAdSession internalAvidAdSession : this.internalAvidAdSessions.values()) {
            if (internalAvidAdSession.doesManageView(view)) {
                return internalAvidAdSession;
            }
        }
        return null;
    }

    @Override // com.integralads.avid.library.inmobi.session.internal.InternalAvidAdSessionListener
    public void sessionDidEnd(InternalAvidAdSession internalAvidAdSession) {
        this.avidAdSessions.remove(internalAvidAdSession.getAvidAdSessionId());
        this.internalAvidAdSessions.remove(internalAvidAdSession.getAvidAdSessionId());
        internalAvidAdSession.setListener(null);
        if (this.avidAdSessions.size() == 0 && this.listener != null) {
            this.listener.registryHasSessionsChanged(this);
        }
    }

    @Override // com.integralads.avid.library.inmobi.session.internal.InternalAvidAdSessionListener
    public void sessionHasBecomeActive(InternalAvidAdSession internalAvidAdSession) {
        this.activeSessionCount++;
        if (this.activeSessionCount == 1 && this.listener != null) {
            this.listener.registryHasActiveSessionsChanged(this);
        }
    }

    @Override // com.integralads.avid.library.inmobi.session.internal.InternalAvidAdSessionListener
    public void sessionHasResignedActive(InternalAvidAdSession internalAvidAdSession) {
        this.activeSessionCount--;
        if (this.activeSessionCount == 0 && this.listener != null) {
            this.listener.registryHasActiveSessionsChanged(this);
        }
    }
}
