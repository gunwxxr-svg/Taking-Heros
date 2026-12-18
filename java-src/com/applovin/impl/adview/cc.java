package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.applovin.adview.AppLovinInterstitialActivity;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.gh;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinCameraBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
class cc implements AppLovinInterstitialAdDialog {
    public static volatile boolean d;
    public static volatile boolean e;
    private static final Map<String, cc> f = null;
    private static volatile boolean p;
    protected final String a;
    protected final AppLovinSdkImpl b;
    protected final WeakReference<Context> c;
    private final com.applovin.impl.sdk.g g;
    private volatile AppLovinAdLoadListener h;
    private volatile AppLovinAdDisplayListener i;
    private volatile AppLovinAdVideoPlaybackListener j;
    private volatile AppLovinAdClickListener k;
    private volatile com.applovin.impl.sdk.ar l;
    private volatile com.applovin.impl.sdk.at m;
    private volatile aq n;
    private volatile String o;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cc;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cc;-><clinit>()V");
            safedk_cc_clinit_214e1875081dd2eb12a3039fd69024ee();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cc;-><clinit>()V");
        }
    }

    cc(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.b = (AppLovinSdkImpl) appLovinSdk;
        this.a = UUID.randomUUID().toString();
        this.g = new com.applovin.impl.sdk.g();
        this.c = new WeakReference<>(context);
        d = true;
        e = false;
    }

    public static cc a(String str) {
        return f.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        AppLovinSdkUtils.runOnUiThread(new cg(this, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        Intent intent = new Intent(context, (Class<?>) AppLovinInterstitialActivity.class);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, az.KEY_WRAPPER_ID, this.a);
        AppLovinInterstitialActivity.lastKnownWrapper = this;
        if (context instanceof Activity) {
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                ((Activity) context).overridePendingTransition(0, 0);
            } catch (Throwable th) {
                this.b.getLogger().e("InterstitialAdDialogWrapper", "Unable to remove pending transition animations", th);
            }
        } else {
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
        a(true);
    }

    private void a(com.applovin.impl.sdk.ar arVar, String str, Context context) {
        f.put(this.a, this);
        this.l = arVar;
        this.o = str;
        this.m = this.l != null ? this.l.w() : com.applovin.impl.sdk.at.a;
        if (!this.l.b() && this.l.d() != null && !this.b.getFileManager().a(this.l.d().getLastPathSegment(), context)) {
            if (!(this.l instanceof com.applovin.impl.a.a)) {
                this.b.getLogger().e("InterstitialAdDialogWrapper", "Cached video removed from local filesystem for internal ad. Failing ad show.");
                a(arVar);
                return;
            }
            com.applovin.impl.a.r rVarC = ((com.applovin.impl.a.a) this.l).c();
            if (rVarC == null) {
                this.b.getLogger().e("InterstitialAdDialogWrapper", "Cached video removed from local filesystem for VAST ad and source uri not found. Failing ad show.");
                a(arVar);
                return;
            } else {
                this.b.getLogger().e("InterstitialAdDialogWrapper", "Cached video removed from local filesystem for VAST ad. Setting videoUri to source: " + rVarC.a());
                rVarC.a(rVarC.a());
            }
        }
        if (!com.applovin.impl.sdk.ae.a((Class<?>) AppLovinInterstitialActivity.class, context)) {
            this.b.getLogger().userError("AppLovinInterstitialAdDialog", "Unable to launch ad.");
            a(arVar);
        } else {
            long jMax = Math.max(0L, new ei(this.b).K());
            this.b.getLogger().d("InterstitialAdDialogWrapper", "Presenting ad with delay of " + jMax);
            new Handler(context.getMainLooper()).postDelayed(new ce(this, context), jMax);
        }
    }

    private void a(com.applovin.impl.sdk.co coVar, String str, Activity activity) {
        this.b.getMediationService().showAd(coVar, str, activity, this.g);
    }

    private void a(AppLovinAd appLovinAd) {
        if (this.i != null) {
            this.i.adHidden(appLovinAd);
        }
        p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AppLovinAd appLovinAd) {
        AppLovinSdkUtils.runOnUiThread(new cf(this, appLovinAd));
    }

    private Context i() {
        if (this.c != null) {
            return this.c.get();
        }
        return null;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.g);
        AppLovinCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_cc_clinit_214e1875081dd2eb12a3039fd69024ee() {
        f = Collections.synchronizedMap(new HashMap());
        d = false;
        e = false;
    }

    public AppLovinSdk a() {
        return this.b;
    }

    public void a(aq aqVar) {
        this.n = aqVar;
    }

    protected void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.b.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
    }

    public void a(boolean z) {
        p = z;
    }

    public AppLovinAd b() {
        return this.l;
    }

    public AppLovinAdVideoPlaybackListener c() {
        return this.j;
    }

    public AppLovinAdDisplayListener d() {
        return this.i;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void dismiss() {
        AppLovinSdkUtils.runOnUiThread(new ch(this));
    }

    public AppLovinAdClickListener e() {
        return this.k;
    }

    public com.applovin.impl.sdk.at f() {
        return this.m;
    }

    public String g() {
        return this.o;
    }

    public void h() {
        d = false;
        e = true;
        f.remove(this.a);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public boolean isAdReadyToDisplay() {
        return this.b.getAdService().hasPreloadedAd(AppLovinAdSize.INTERSTITIAL);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public boolean isShowing() {
        return p;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.k = appLovinAdClickListener;
        this.g.a(appLovinAdClickListener);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.i = appLovinAdDisplayListener;
        this.g.a(appLovinAdDisplayListener);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.h = appLovinAdLoadListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.j = appLovinAdVideoPlaybackListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void show() {
        show(null);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void show(String str) {
        a(new cd(this, str));
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd) {
        showAndRender(appLovinAd, null);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd, String str) {
        ei eiVar = new ei(this.b);
        if (isShowing() && !eiVar.ai()) {
            this.b.getLogger().userError("AppLovinInterstitialAdDialog", "Attempted to show an interstitial while one is already displayed; ignoring.");
            return;
        }
        if (!gh.a(appLovinAd, this.b)) {
            a(appLovinAd);
            return;
        }
        Context contextI = i();
        if (contextI == null) {
            this.b.getLogger().e("InterstitialAdDialogWrapper", "Failed to show interstitial: stale activity reference provided");
            a(appLovinAd);
            return;
        }
        AppLovinAd appLovinAdA = gh.a(appLovinAd, (AppLovinSdk) this.b);
        if (appLovinAdA == null) {
            this.b.getLogger().e("InterstitialAdDialogWrapper", "Failed to show ad: " + appLovinAd);
            a(appLovinAd);
            return;
        }
        if (appLovinAdA instanceof com.applovin.impl.sdk.ar) {
            a((com.applovin.impl.sdk.ar) appLovinAdA, str, contextI);
            return;
        }
        if (!(appLovinAdA instanceof com.applovin.impl.sdk.co)) {
            this.b.getLogger().e("InterstitialAdDialogWrapper", "Failed to show interstitial: unknown ad type provided: '" + appLovinAdA + "'");
            a(appLovinAdA);
        } else if (contextI instanceof Activity) {
            a((com.applovin.impl.sdk.co) appLovinAdA, str, (Activity) contextI);
        } else {
            this.b.getLogger().userError("InterstitialAdDialogWrapper", "Failed to show interstitial: Activity required.");
            a(appLovinAdA);
        }
    }
}
