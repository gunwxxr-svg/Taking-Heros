package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.talkingfriends.W3iSessionManager;
import com.outfit7.talkingfriends.clips.ClipProvider;
import com.outfit7.talkingfriends.offers.OfferProvider;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public interface AdInterfaces {

    /* JADX INFO: loaded from: classes2.dex */
    public interface AdLabelListener {
        void adLabelHeightChanged(int i);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface AdManagerCallback {
        void addFindContentIntercept(BaseAdManager.FindContentIntercept findContentIntercept);

        void addOnBackPressedListener(BaseAdManager.OnBackPressedListener onBackPressedListener);

        void addOnWindowFocusChangedListener(BaseAdManager.OnWindowFocusChangedListener onWindowFocusChangedListener);

        void addStartActivityIntercept(BaseAdManager.StartActivityIntercept startActivityIntercept);

        boolean canShowInterstitial();

        boolean canShowPremium();

        void clipLoaded(String str);

        void decMenuDisabled();

        void forceGridCheck();

        Activity getActivity();

        AdManager getAdManager();

        String getAppName();

        int getExchangeRate(String str);

        int getFloaterID();

        Interstitial getInterstitial();

        SharedPreferences getPreferences();

        String getPreferencesName();

        int getPremiumID();

        String getSharedPreferencesName();

        String getUserAgent();

        W3iSessionManager getW3iSessionManager();

        void gotClipPoints(ClipProvider clipProvider, int i);

        void gotMiscPoints(String str, int i);

        void gotPoints(OfferProvider offerProvider, int i);

        void houseAdClicked();

        boolean ignoreInterstitialLoadInterval();

        void incMenuDisabled();

        void interstitialLoaded();

        void interstitialShown();

        boolean isAppSoftPaused();

        boolean isFloater(Set<String> set);

        boolean isInDebugMode();

        boolean isRecording();

        void logEvent(String str, Object... objArr);

        void logFirebaseEvent(String str, Bundle bundle);

        boolean positionInKeywords(String str, Set<String> set);

        void premiumShown();

        void removeFindContentIntercept(BaseAdManager.FindContentIntercept findContentIntercept);

        void removeOnBackPressedListener(BaseAdManager.OnBackPressedListener onBackPressedListener);

        void removeOnWindowFocusChangedListener(BaseAdManager.OnWindowFocusChangedListener onWindowFocusChangedListener);

        void removeOtherViews();

        void removeStartActivityIntercept(BaseAdManager.StartActivityIntercept startActivityIntercept);

        void setOnBackPressedListener(BaseAdManager.OnBackPressedListener onBackPressedListener);

        void setupBackground(boolean z);

        boolean shouldStartAdsImmediately();

        void softPause();

        void softResume();

        void startDrawing();

        void stopDrawing();

        boolean useOffers();

        boolean wardrobeItemExists(String str);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface FindContentIntercept {
        View findContentView(ViewGroup viewGroup);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface FloaterListener {
        void floaterHidden();

        void floaterShown();
    }

    public interface OnBackPressedListener {
        boolean onBackPressed();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnWindowFocusChangedListener {
        void onWindowFocusChanged(boolean z);
    }

    public interface StartActivityIntercept {
        boolean startActivityForResult(Intent intent, int i);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface UnityAdManagerCallback {
        void interstitialWasClosed();

        void interstitialWasNotShown();
    }
}
