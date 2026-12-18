package com.smaato.soma.mediation;

import android.content.Context;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.interstitial.InterstitialAdListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MediationEventInterstitial {

    /* JADX INFO: loaded from: classes3.dex */
    public interface MediationEventInterstitialListener extends InterstitialAdListener {
        void onInterstitialClicked();

        void onInterstitialDismissed();

        void onInterstitialFailed(ErrorCode errorCode);

        void onInterstitialLoaded();

        void onInterstitialShown();

        void onLeaveApplication();
    }

    public abstract void onInvalidate();

    public abstract void showInterstitial();

    protected void loadMediationInterstitial(Context context, MediationEventInterstitialListener mediationEventInterstitialListener, Map<String, String> localExtras, MediationNetworkInfo mediationNetworkInfo) {
    }
}
