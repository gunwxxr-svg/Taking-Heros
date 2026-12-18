package com.integralads.avid.library.adcolony;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.VisibleForTesting;
import com.integralads.avid.library.adcolony.registration.AvidAdSessionRegistry;
import com.integralads.avid.library.adcolony.session.internal.InternalAvidAdSession;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class AvidStateWatcher {
    public static final String CONTEXT_AVID_AD_SESSION_ID = "avidAdSessionId";
    public static final String CONTEXT_AVID_LIBRARY_VERSION = "avidLibraryVersion";
    public static final String CONTEXT_BUNDLE_IDENTIFIER = "bundleIdentifier";
    public static final String CONTEXT_PARTNER = "partner";
    public static final String CONTEXT_PARTNER_VERSION = "partnerVersion";
    private static AvidStateWatcher a;
    private Context b;
    private BroadcastReceiver c;
    private boolean d;
    private boolean e;
    private AvidStateWatcherListener f;

    /* JADX INFO: loaded from: classes4.dex */
    public interface AvidStateWatcherListener {
        void onAppStateChanged(boolean z);
    }

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/AvidStateWatcher;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/AvidStateWatcher;-><clinit>()V");
            safedk_AvidStateWatcher_clinit_fccde8732cc825ed5f4484355407f2fd();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/AvidStateWatcher;-><clinit>()V");
        }
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    static void safedk_AvidStateWatcher_clinit_fccde8732cc825ed5f4484355407f2fd() {
        a = new AvidStateWatcher();
    }

    public static AvidStateWatcher getInstance() {
        return a;
    }

    public void init(Context context) {
        c();
        this.b = context;
        b();
    }

    public void start() {
        this.d = true;
        d();
    }

    public void stop() {
        c();
        this.b = null;
        this.d = false;
        this.e = false;
        this.f = null;
    }

    public boolean isActive() {
        return !this.e;
    }

    public AvidStateWatcherListener getStateWatcherListener() {
        return this.f;
    }

    public void setStateWatcherListener(AvidStateWatcherListener stateWatcherListener) {
        this.f = stateWatcherListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (this.e != z) {
            this.e = z;
            if (this.d) {
                d();
                if (this.f != null) {
                    this.f.onAppStateChanged(isActive());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.integralads.avid.library.adcolony.AvidStateWatcher$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ AvidStateWatcher a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(AvidStateWatcher avidStateWatcher) {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/adcolony/AvidStateWatcher;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(avidStateWatcher, startTimeStats);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/adcolony/AvidStateWatcher;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.integralads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_AvidStateWatcher$1_onReceive_5b6b2f2899d451e9d57442e58f041b80(context, intent);
                startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(AvidStateWatcher p1, StartTimeStats p2) {
            Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/adcolony/AvidStateWatcher;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.integralads|Lcom/integralads/avid/library/adcolony/AvidStateWatcher$1;-><init>(Lcom/integralads/avid/library/adcolony/AvidStateWatcher;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        public void safedk_AvidStateWatcher$1_onReceive_5b6b2f2899d451e9d57442e58f041b80(Context p0, Intent p1) {
            KeyguardManager keyguardManager;
            if (p1 != null) {
                if ("android.intent.action.SCREEN_OFF".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                    this.a.b(true);
                    return;
                }
                if ("android.intent.action.USER_PRESENT".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                    this.a.b(false);
                } else if ("android.intent.action.SCREEN_ON".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1)) && (keyguardManager = (KeyguardManager) p0.getSystemService("keyguard")) != null && !keyguardManager.inKeyguardRestrictedInputMode()) {
                    this.a.b(false);
                }
            }
        }
    }

    private void b() {
        this.c = new AnonymousClass1(this);
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.SCREEN_OFF");
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.SCREEN_ON");
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.USER_PRESENT");
        this.b.registerReceiver(this.c, intentFilter);
    }

    private void c() {
        if (this.b != null && this.c != null) {
            this.b.unregisterReceiver(this.c);
            this.c = null;
        }
    }

    private void d() {
        boolean z = !this.e;
        Iterator<InternalAvidAdSession> it = AvidAdSessionRegistry.getInstance().getInternalAvidAdSessions().iterator();
        while (it.hasNext()) {
            it.next().setScreenMode(z);
        }
    }

    @VisibleForTesting
    BroadcastReceiver a() {
        return this.c;
    }

    @VisibleForTesting
    void a(boolean z) {
        this.e = z;
    }
}
