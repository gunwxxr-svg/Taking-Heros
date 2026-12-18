package com.integralads.avid.library.inmobi;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.VisibleForTesting;
import com.integralads.avid.library.inmobi.registration.AvidAdSessionRegistry;
import com.integralads.avid.library.inmobi.session.internal.InternalAvidAdSession;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class AvidStateWatcher {
    public static final String CONTEXT_AVID_AD_SESSION_ID = "avidAdSessionId";
    public static final String CONTEXT_AVID_LIBRARY_VERSION = "avidLibraryVersion";
    public static final String CONTEXT_BUNDLE_IDENTIFIER = "bundleIdentifier";
    public static final String CONTEXT_PARTNER = "partner";
    public static final String CONTEXT_PARTNER_VERSION = "partnerVersion";
    private static AvidStateWatcher avidStateWatcher;
    private Context context;
    private boolean isScreenOff;
    private boolean isStarted;
    private BroadcastReceiver receiver;
    private AvidStateWatcherListener stateWatcherListener;

    /* JADX INFO: loaded from: classes2.dex */
    public interface AvidStateWatcherListener {
        void onAppStateChanged(boolean z);
    }

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/AvidStateWatcher;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/AvidStateWatcher;-><clinit>()V");
            safedk_AvidStateWatcher_clinit_4fc4b2835286b3b7710fef5884b183ae();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/AvidStateWatcher;-><clinit>()V");
        }
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    static void safedk_AvidStateWatcher_clinit_4fc4b2835286b3b7710fef5884b183ae() {
        avidStateWatcher = new AvidStateWatcher();
    }

    public static AvidStateWatcher getInstance() {
        return avidStateWatcher;
    }

    public void init(Context context) {
        unregisterReceiver();
        this.context = context;
        registerReceiver();
    }

    public void start() {
        this.isStarted = true;
        notifyScreenModeChanged();
    }

    public void stop() {
        unregisterReceiver();
        this.context = null;
        this.isStarted = false;
        this.isScreenOff = false;
        this.stateWatcherListener = null;
    }

    public boolean isActive() {
        return !this.isScreenOff;
    }

    public AvidStateWatcherListener getStateWatcherListener() {
        return this.stateWatcherListener;
    }

    public void setStateWatcherListener(AvidStateWatcherListener avidStateWatcherListener) {
        this.stateWatcherListener = avidStateWatcherListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenModeChanged(boolean z) {
        if (this.isScreenOff != z) {
            this.isScreenOff = z;
            if (this.isStarted) {
                notifyScreenModeChanged();
                if (this.stateWatcherListener != null) {
                    this.stateWatcherListener.onAppStateChanged(isActive());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.integralads.avid.library.inmobi.AvidStateWatcher$1, reason: invalid class name */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ AvidStateWatcher this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(AvidStateWatcher avidStateWatcher) {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/inmobi/AvidStateWatcher;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(avidStateWatcher, startTimeStats);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/inmobi/AvidStateWatcher;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.integralads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_AvidStateWatcher$1_onReceive_68f75c00a70cec058a84742f26d8e098(context, intent);
                startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(AvidStateWatcher p1, StartTimeStats p2) {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/inmobi/AvidStateWatcher;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.integralads|Lcom/integralads/avid/library/inmobi/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/inmobi/AvidStateWatcher;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_AvidStateWatcher$1_onReceive_68f75c00a70cec058a84742f26d8e098(Context p0, Intent p1) {
            KeyguardManager keyguardManager;
            if (p1 != null) {
                if ("android.intent.action.SCREEN_OFF".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                    this.this$0.onScreenModeChanged(true);
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                    this.this$0.onScreenModeChanged(false);
                } else if ("android.intent.action.SCREEN_ON".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1)) && (keyguardManager = (KeyguardManager) p0.getSystemService("keyguard")) != null && !keyguardManager.inKeyguardRestrictedInputMode()) {
                    this.this$0.onScreenModeChanged(false);
                }
            }
        }
    }

    private void registerReceiver() {
        this.receiver = new AnonymousClass1(this);
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.SCREEN_OFF");
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.SCREEN_ON");
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.USER_PRESENT");
        this.context.registerReceiver(this.receiver, intentFilter);
    }

    private void unregisterReceiver() {
        if (this.context != null && this.receiver != null) {
            this.context.unregisterReceiver(this.receiver);
            this.receiver = null;
        }
    }

    private void notifyScreenModeChanged() {
        boolean z = !this.isScreenOff;
        Iterator<InternalAvidAdSession> it = AvidAdSessionRegistry.getInstance().getInternalAvidAdSessions().iterator();
        while (it.hasNext()) {
            it.next().setScreenMode(z);
        }
    }

    @VisibleForTesting
    BroadcastReceiver getReceiver() {
        return this.receiver;
    }

    @VisibleForTesting
    void setScreenOff(boolean z) {
        this.isScreenOff = z;
    }
}
