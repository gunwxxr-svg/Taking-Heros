package com.applovin.impl.adview;

import android.app.Activity;
import android.content.Context;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.adview.InterstitialAdDialogCreator;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class MediatedInterstitialAdDialogCreatorImpl implements InterstitialAdDialogCreator {
    private static final Object a = null;
    private static WeakReference<cj> b;
    private static WeakReference<Context> c;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/MediatedInterstitialAdDialogCreatorImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/MediatedInterstitialAdDialogCreatorImpl;-><clinit>()V");
            safedk_MediatedInterstitialAdDialogCreatorImpl_clinit_3c511c80cbf13295281fb4fc2f115a87();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/MediatedInterstitialAdDialogCreatorImpl;-><clinit>()V");
        }
    }

    static void safedk_MediatedInterstitialAdDialogCreatorImpl_clinit_3c511c80cbf13295281fb4fc2f115a87() {
        a = new Object();
        b = new WeakReference<>(null);
        c = new WeakReference<>(null);
    }

    @Override // com.applovin.adview.InterstitialAdDialogCreator
    public AppLovinInterstitialAdDialog createInterstitialAdDialog(AppLovinSdk appLovinSdk, Context context) {
        cj cjVar;
        if (!(context instanceof Activity)) {
            throw new IllegalArgumentException("Specified context is not an activity");
        }
        if (appLovinSdk == null) {
            appLovinSdk = AppLovinSdk.getInstance(context);
        }
        synchronized (a) {
            cjVar = b.get();
            if (cjVar != null && cjVar.isShowing() && c.get() == context) {
                appLovinSdk.getLogger().w("InterstitialAdDialogCreator", "An interstitial dialog is already showing, returning it");
            } else {
                cj cjVar2 = new cj(appLovinSdk, (Activity) context);
                b = new WeakReference<>(cjVar2);
                c = new WeakReference<>(context);
                cjVar = cjVar2;
            }
        }
        return cjVar;
    }
}
