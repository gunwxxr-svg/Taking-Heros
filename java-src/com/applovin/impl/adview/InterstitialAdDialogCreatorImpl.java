package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.adview.InterstitialAdDialogCreator;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialAdDialogCreatorImpl implements InterstitialAdDialogCreator {
    private static final Object a = null;
    private static WeakReference<cc> b;
    private static WeakReference<Context> c;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/InterstitialAdDialogCreatorImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/InterstitialAdDialogCreatorImpl;-><clinit>()V");
            safedk_InterstitialAdDialogCreatorImpl_clinit_33adb1b75d2d391f684717e65a2da153();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/InterstitialAdDialogCreatorImpl;-><clinit>()V");
        }
    }

    static void safedk_InterstitialAdDialogCreatorImpl_clinit_33adb1b75d2d391f684717e65a2da153() {
        a = new Object();
        b = new WeakReference<>(null);
        c = new WeakReference<>(null);
    }

    @Override // com.applovin.adview.InterstitialAdDialogCreator
    public AppLovinInterstitialAdDialog createInterstitialAdDialog(AppLovinSdk appLovinSdk, Context context) {
        cc ccVar;
        if (appLovinSdk == null) {
            appLovinSdk = AppLovinSdk.getInstance(context);
        }
        synchronized (a) {
            ccVar = b.get();
            if (ccVar != null && ccVar.isShowing() && c.get() == context) {
                appLovinSdk.getLogger().w("InterstitialAdDialogCreator", "An interstitial dialog is already showing, returning it");
            } else {
                ccVar = new cc(appLovinSdk, context);
                b = new WeakReference<>(ccVar);
                c = new WeakReference<>(context);
            }
        }
        return ccVar;
    }
}
