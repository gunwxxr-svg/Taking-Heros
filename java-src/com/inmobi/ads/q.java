package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.inmobi.rendering.RenderView;
import com.integralads.avid.library.inmobi.deferred.AvidDeferredAdSessionListener;
import com.integralads.avid.library.inmobi.session.AbstractAvidAdSession;
import com.integralads.avid.library.inmobi.session.AvidAdSessionManager;
import com.integralads.avid.library.inmobi.session.AvidDisplayAdSession;
import com.integralads.avid.library.inmobi.session.AvidVideoAdSession;
import com.integralads.avid.library.inmobi.session.ExternalAvidAdSessionContext;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: IasTrackedHtmlAd.java */
/* JADX INFO: loaded from: classes2.dex */
public class q extends bv {
    private static final String d = null;

    @NonNull
    private final WeakReference<Activity> e;

    @NonNull
    private final bw f;

    @NonNull
    private final AbstractAvidAdSession<WebView> g;
    private final boolean h;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/q;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/q;-><clinit>()V");
            safedk_q_clinit_8168e3faf36b98cf5add1d07d76f5b27();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/q;-><clinit>()V");
        }
    }

    public static void safedk_AbstractAvidAdSession_endSession_b72ed6d8f648938c4deadbb7f2ed9dd6(AbstractAvidAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->endSession()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->endSession()V");
            p0.endSession();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->endSession()V");
        }
    }

    public static AvidDeferredAdSessionListener safedk_AbstractAvidAdSession_getAvidDeferredAdSessionListener_c4d9bcc41c583a3f1cb9d7154fefa0e6(AbstractAvidAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;");
        AvidDeferredAdSessionListener avidDeferredAdSessionListener = p0.getAvidDeferredAdSessionListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;");
        return avidDeferredAdSessionListener;
    }

    public static void safedk_AbstractAvidAdSession_registerAdView_2da6d43247a49771c2f6959c615ee217(AbstractAvidAdSession p0, View p1, Activity p2) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
            p0.registerAdView(p1, p2);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        }
    }

    public static void safedk_AbstractAvidAdSession_registerFriendlyObstruction_dc5538c5790ee98addd6795aeea0638a(AbstractAvidAdSession p0, View p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
            p0.registerFriendlyObstruction(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
        }
    }

    public static void safedk_AbstractAvidAdSession_unregisterAdView_2ffeebec5484e1753a5e9b62dcc109b7(AbstractAvidAdSession p0, View p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->unregisterAdView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->unregisterAdView(Landroid/view/View;)V");
            p0.unregisterAdView(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AbstractAvidAdSession;->unregisterAdView(Landroid/view/View;)V");
        }
    }

    public static AvidDisplayAdSession safedk_AvidAdSessionManager_startAvidDisplayAdSession_f2ce911544c455a5aa69c6c9c7a42dc3(Context p0, ExternalAvidAdSessionContext p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidDisplayAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidDisplayAdSession;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return (AvidDisplayAdSession) DexBridge.generateEmptyObject("Lcom/integralads/avid/library/inmobi/session/AvidDisplayAdSession;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidDisplayAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidDisplayAdSession;");
        AvidDisplayAdSession avidDisplayAdSessionStartAvidDisplayAdSession = AvidAdSessionManager.startAvidDisplayAdSession(p0, p1);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidDisplayAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidDisplayAdSession;");
        return avidDisplayAdSessionStartAvidDisplayAdSession;
    }

    public static AvidVideoAdSession safedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897(Context p0, ExternalAvidAdSessionContext p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidVideoAdSession;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return (AvidVideoAdSession) DexBridge.generateEmptyObject("Lcom/integralads/avid/library/inmobi/session/AvidVideoAdSession;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidVideoAdSession;");
        AvidVideoAdSession avidVideoAdSessionStartAvidVideoAdSession = AvidAdSessionManager.startAvidVideoAdSession(p0, p1);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidVideoAdSession;");
        return avidVideoAdSessionStartAvidVideoAdSession;
    }

    public static void safedk_AvidDeferredAdSessionListener_recordReadyEvent_202963f308cc7474eaef45ba3774852b(AvidDeferredAdSessionListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
            p0.recordReadyEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
        }
    }

    public static ExternalAvidAdSessionContext safedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209(String p0, boolean p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        ExternalAvidAdSessionContext externalAvidAdSessionContext = new ExternalAvidAdSessionContext(p0, p1);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        return externalAvidAdSessionContext;
    }

    static void safedk_q_clinit_8168e3faf36b98cf5add1d07d76f5b27() {
        d = q.class.getSimpleName();
    }

    public q(@NonNull AdContainer adContainer, @NonNull Activity activity, @NonNull bw bwVar, @NonNull AbstractAvidAdSession<WebView> abstractAvidAdSession, boolean z) {
        super(adContainer);
        this.e = new WeakReference<>(activity);
        this.f = bwVar;
        this.g = abstractAvidAdSession;
        this.h = z;
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a() {
        return this.f.a();
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.f.c();
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            Activity activity = this.e.get();
            b.k kVar = this.f.c().o;
            if (activity != null && kVar.j) {
                if (this.a instanceof ad) {
                    ad adVar = (ad) this.a;
                    if (adVar.s() != null) {
                        a(activity, adVar.s(), viewArr);
                    }
                } else {
                    View viewB = this.f.b();
                    if (viewB != null) {
                        a(activity, (WebView) viewB, viewArr);
                    }
                }
            }
        } catch (Exception e) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e.getMessage());
        } finally {
            this.f.a(viewArr);
        }
    }

    private void a(Activity activity, WebView webView, @Nullable View[] viewArr) {
        if (viewArr != null) {
            for (View view : viewArr) {
                safedk_AbstractAvidAdSession_registerFriendlyObstruction_dc5538c5790ee98addd6795aeea0638a(this.g, view);
            }
        }
        safedk_AbstractAvidAdSession_registerAdView_2da6d43247a49771c2f6959c615ee217(this.g, webView, activity);
        if (this.h && safedk_AbstractAvidAdSession_getAvidDeferredAdSessionListener_c4d9bcc41c583a3f1cb9d7154fefa0e6(this.g) != null) {
            safedk_AvidDeferredAdSessionListener_recordReadyEvent_202963f308cc7474eaef45ba3774852b(safedk_AbstractAvidAdSession_getAvidDeferredAdSessionListener_c4d9bcc41c583a3f1cb9d7154fefa0e6(this.g));
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(int i) {
        this.f.a(i);
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
        this.f.a(context, i);
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        super.e();
        try {
            this.e.clear();
        } catch (Exception e) {
            new StringBuilder("Exception in destroy with message : ").append(e.getMessage());
        } finally {
            this.f.e();
        }
    }

    @Nullable
    static AbstractAvidAdSession<WebView> a(@Nullable Context context, boolean z, @NonNull String str, @Nullable RenderView renderView) {
        AbstractAvidAdSession<WebView> abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897;
        ExternalAvidAdSessionContext externalAvidAdSessionContextSafedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209 = safedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209("7.1.0", z);
        switch (str) {
            case "nonvideo":
                abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897 = safedk_AvidAdSessionManager_startAvidDisplayAdSession_f2ce911544c455a5aa69c6c9c7a42dc3(context, externalAvidAdSessionContextSafedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209);
                break;
            case "video":
                abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897 = safedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897(context, externalAvidAdSessionContextSafedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209);
                break;
            case "unknown":
            default:
                abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897 = null;
                break;
        }
        if (abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897 != null) {
            if (context instanceof Activity) {
                safedk_AbstractAvidAdSession_registerAdView_2da6d43247a49771c2f6959c615ee217(abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897, renderView, (Activity) context);
            } else {
                safedk_AbstractAvidAdSession_registerAdView_2da6d43247a49771c2f6959c615ee217(abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897, renderView, null);
            }
        }
        return abstractAvidAdSessionSafedk_AvidAdSessionManager_startAvidVideoAdSession_4fff77fb683f6d3b60564cdbbd92f897;
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
        View viewS;
        try {
            if (this.a instanceof ad) {
                viewS = ((ad) this.a).s();
            } else {
                viewS = (WebView) this.f.b();
            }
            safedk_AbstractAvidAdSession_unregisterAdView_2ffeebec5484e1753a5e9b62dcc109b7(this.g, viewS);
            safedk_AbstractAvidAdSession_endSession_b72ed6d8f648938c4deadbb7f2ed9dd6(this.g);
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
        } finally {
            this.f.d();
        }
    }
}
