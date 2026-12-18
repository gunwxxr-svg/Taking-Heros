package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.eq;
import com.tapjoy.internal.et;
import com.tapjoy.internal.ez;
import com.tapjoy.internal.fh;
import com.tapjoy.internal.fu;
import com.tapjoy.internal.fx;
import com.tapjoy.internal.gb;
import com.tapjoy.internal.gg;
import com.vungle.warren.ui.VungleActivity;
import java.io.Serializable;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class TJPlacement {
    TJPlacementListener a;
    private TJCorePlacement b;
    private TJPlacementListener c;
    private TJPlacementVideoListener d;
    private String e;
    public String pushId;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.m);
        TapJoyCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    @Deprecated
    public TJPlacement(Context activityContext, String placementName, TJPlacementListener listener) {
        TJCorePlacement tJCorePlacementA = TJPlacementManager.a(placementName);
        tJCorePlacementA = tJCorePlacementA == null ? TJPlacementManager.a(placementName, "", "", false) : tJCorePlacementA;
        tJCorePlacementA.setContext(activityContext);
        a(tJCorePlacementA, listener);
    }

    TJPlacement(TJCorePlacement corePlacement, TJPlacementListener listener) {
        a(corePlacement, listener);
    }

    private void a(TJCorePlacement tJCorePlacement, TJPlacementListener tJPlacementListener) {
        this.b = tJCorePlacement;
        this.e = UUID.randomUUID().toString();
        this.c = tJPlacementListener;
        this.a = tJPlacementListener != null ? (TJPlacementListener) eq.a(tJPlacementListener, TJPlacementListener.class) : null;
        FiveRocksIntegration.addPlacementCallback(getName(), this);
    }

    public TJPlacementListener getListener() {
        return this.c;
    }

    public void setVideoListener(TJPlacementVideoListener videoListener) {
        this.d = videoListener;
    }

    public TJPlacementVideoListener getVideoListener() {
        return this.d;
    }

    public String getName() {
        return this.b.getPlacementData() != null ? this.b.getPlacementData().getPlacementName() : "";
    }

    public boolean isContentReady() {
        boolean zIsContentReady = this.b.isContentReady();
        ez ezVar = this.b.f;
        if (zIsContentReady) {
            ezVar.a(4);
        } else {
            ezVar.a(2);
        }
        return zIsContentReady;
    }

    public boolean isContentAvailable() {
        this.b.f.a(1);
        return this.b.isContentAvailable();
    }

    public void setMediationId(String mediationId) {
        this.b.q = mediationId;
    }

    public void requestContent() {
        String name = getName();
        TapjoyLog.i("TJPlacement", "requestContent() called for placement " + name);
        fh.a("TJPlacement.requestContent").a(VungleActivity.PLACEMENT_EXTRA, name).a("placement_type", this.b.c.getPlacementType());
        if (!TapjoyConnectCore.isConnected()) {
            fh.b("TJPlacement.requestContent").b("not connected").c();
            a(new TJError(0, "SDK not connected -- connect must be called first with a successful callback"));
            return;
        }
        if (this.b.getContext() == null) {
            fh.b("TJPlacement.requestContent").b("no context").c();
            a(new TJError(0, "Context is null -- TJPlacement requires a valid Context."));
            return;
        }
        if (ct.c(name)) {
            fh.b("TJPlacement.requestContent").b("invalid name").c();
            a(new TJError(0, "Invalid placement name -- TJPlacement requires a valid placement name."));
            return;
        }
        try {
            TJCorePlacement tJCorePlacement = this.b;
            if (this == null) {
                tJCorePlacement.a(TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(0, "Cannot request content from a NULL placement"));
            } else {
                tJCorePlacement.a("REQUEST", this);
                if (tJCorePlacement.e - SystemClock.elapsedRealtime() > 0) {
                    TapjoyLog.d(TJCorePlacement.a, "Content has not expired yet for " + tJCorePlacement.c.getPlacementName());
                    if (tJCorePlacement.l) {
                        fh.b("TJPlacement.requestContent").a("content_type", tJCorePlacement.b()).a("from", "cache").c();
                        tJCorePlacement.k = false;
                        tJCorePlacement.a(this);
                        tJCorePlacement.c();
                    } else {
                        fh.b("TJPlacement.requestContent").a("content_type", "none").a("from", "cache").c();
                        tJCorePlacement.a(this);
                    }
                } else {
                    if (tJCorePlacement.l) {
                        fh.c("TJPlacement.requestContent").a("was_available", (Object) true);
                    }
                    if (tJCorePlacement.m) {
                        fh.c("TJPlacement.requestContent").a("was_ready", (Object) true);
                    }
                    if (ct.c(tJCorePlacement.p)) {
                        tJCorePlacement.a();
                    } else {
                        HashMap map = new HashMap();
                        map.put(TJAdUnitConstants.PARAM_PLACEMENT_MEDIATION_AGENT, tJCorePlacement.p);
                        map.put(TJAdUnitConstants.PARAM_PLACEMENT_MEDIATION_ID, tJCorePlacement.q);
                        tJCorePlacement.a(tJCorePlacement.c.getMediationURL(), map);
                    }
                }
            }
        } finally {
            fh.d("TJPlacement.requestContent");
        }
    }

    public void showContent() {
        int i = 1;
        TapjoyLog.i("TJPlacement", "showContent() called for placement " + getName());
        TJCorePlacement tJCorePlacement = this.b;
        fh.a("TJPlacement.showContent").a(VungleActivity.PLACEMENT_EXTRA, tJCorePlacement.c.getPlacementName()).a("placement_type", tJCorePlacement.c.getPlacementType()).a("content_type", tJCorePlacement.b());
        ez ezVar = tJCorePlacement.f;
        ezVar.a(8);
        et etVar = ezVar.a;
        if (etVar != null) {
            etVar.a();
        }
        if (!this.b.isContentAvailable()) {
            TapjoyLog.e("TJPlacement", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "No placement content available. Can not show content for non-200 placement."));
            fh.b("TJPlacement.showContent").b("no content").c();
            return;
        }
        try {
            final TJCorePlacement tJCorePlacement2 = this.b;
            if (this == null) {
                tJCorePlacement2.a(TapjoyErrorMessage.ErrorType.SDK_ERROR, new TJError(0, "Cannot show content from a NULL placement"));
            } else if (TapjoyConnectCore.isFullScreenViewOpen()) {
                TapjoyLog.w(TJCorePlacement.a, "Only one view can be presented at a time.");
                fh.b("TJPlacement.showContent").b("another content showing").c();
            } else {
                if (TapjoyConnectCore.isViewOpen()) {
                    TapjoyLog.w(TJCorePlacement.a, "Will close N2E content.");
                    TJPlacementManager.dismissContentShowing(false);
                }
                tJCorePlacement2.a("SHOW", this);
                fh.a aVarD = fh.d("TJPlacement.showContent");
                if (tJCorePlacement2.g.isPrerendered()) {
                    aVarD.a("prerendered", (Object) true);
                }
                if (tJCorePlacement2.isContentReady()) {
                    aVarD.a("content_ready", (Object) true);
                }
                tJCorePlacement2.f.d = aVarD;
                final String string = UUID.randomUUID().toString();
                if (tJCorePlacement2.i == null) {
                    tJCorePlacement2.c.setContentViewId(string);
                    Intent intent = new Intent(tJCorePlacement2.b, (Class<?>) TJAdUnitActivity.class);
                    safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA, tJCorePlacement2.c);
                    safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(tJCorePlacement2.b, intent);
                } else {
                    tJCorePlacement2.i.f = string;
                    if (tJCorePlacement2.i != null) {
                        if (tJCorePlacement2.i instanceof fx) {
                            i = 3;
                        } else {
                            i = tJCorePlacement2.i instanceof gg ? 2 : 0;
                        }
                    }
                    TapjoyConnectCore.viewWillOpen(string, i);
                    tJCorePlacement2.i.e = new fu() { // from class: com.tapjoy.TJCorePlacement.4
                        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, b.m);
                            TapJoyCameraBridge.activityStartActivity(p0, p1);
                        }

                        public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                        }

                        public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
                        }

                        @Override // com.tapjoy.internal.fu
                        public final void a(Context context, String str, String str2) {
                            if (str2 == null) {
                                TJCorePlacement.this.c.setRedirectURL(str);
                            } else {
                                TJCorePlacement.this.c.setBaseURL(str);
                                TJCorePlacement.this.c.setHttpResponse(str2);
                            }
                            TJCorePlacement.this.c.setHasProgressSpinner(true);
                            TJCorePlacement.this.c.setContentViewId(string);
                            Intent intent2 = new Intent(TJCorePlacement.this.b, (Class<?>) TJAdUnitActivity.class);
                            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent2, TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA, TJCorePlacement.this.c);
                            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent2, 268435456);
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                        }
                    };
                    gb.a(new Runnable() { // from class: com.tapjoy.TJCorePlacement.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            TJCorePlacement.this.i.a(gb.a().p, TJCorePlacement.this.f);
                        }
                    });
                }
                tJCorePlacement2.e = 0L;
                tJCorePlacement2.l = false;
                tJCorePlacement2.m = false;
            }
        } finally {
            fh.d("TJPlacement.showContent");
        }
    }

    public void setMediationName(String mediationName) {
        TapjoyLog.d("TJPlacement", "setMediationName=" + mediationName);
        if (!ct.c(mediationName)) {
            Context context = this.b != null ? this.b.getContext() : null;
            this.b = TJPlacementManager.a(getName(), mediationName, "", false);
            TJCorePlacement tJCorePlacement = this.b;
            tJCorePlacement.p = mediationName;
            tJCorePlacement.n = mediationName;
            tJCorePlacement.c.setPlacementType(mediationName);
            tJCorePlacement.c.setMediationURL(TapjoyConnectCore.getPlacementURL() + "v1/apps/" + TapjoyConnectCore.getAppID() + "/mediation_content?");
            if (context != null) {
                this.b.setContext(context);
            }
        }
    }

    public void setAdapterVersion(String adapterVersion) {
        this.b.o = adapterVersion;
    }

    public static void dismissContent() {
        boolean z = false;
        if ("true".equals(TapjoyConnectCore.getConnectFlagValue("TJC_OPTION_DISMISS_CONTENT_ALL"))) {
            z = true;
        }
        TJPlacementManager.dismissContentShowing(z);
    }

    public String getGUID() {
        return this.e;
    }

    private void a(TJError tJError) {
        this.b.a(this, TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, tJError);
    }
}
