package com.outfit7.talkingfriends.offers;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Offers implements OffersCommon {
    public static final String OFFER_ACTION_GC = "gc";
    public static final String OFFER_ACTION_UNLOCK = "unlock";
    private static Handler handler;
    public static OfferProvider provider;
    private static final String TAG = Logger.createTag(Offers.class);
    public static final String[] PROVIDER_NAMES = {"Grid defined", OffersCommon.OFFER_PROVIDER_NO_OFFER, OffersCommon.OFFER_PROVIDER_TOKENADS};
    private static Object checkRewardMonitor = new Object();
    private static Map<String, Integer> exchangeRateDenominators = new HashMap();
    private static final HandlerThread handlerThread = new HandlerThread("OffersHandlerThread");

    public static class JSONResponse {
        public String offersProvider = "";
        public int offersProviderMinPoints;
    }

    static {
        handlerThread.start();
        handler = new Handler(handlerThread.getLooper());
    }

    public static void setCurrActionIsGC() {
        setCurrAction("gc");
    }

    public static void setCurrActionIsUnlock() {
        setCurrAction(OFFER_ACTION_UNLOCK);
    }

    private static void setCurrAction(String currAction) {
        Context context = AdManager.getAdManagerCallback().getActivity();
        SharedPreferences settings = context.getSharedPreferences(AdManager.getAdManagerCallback().getSharedPreferencesName(), 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString("offers.currAction", currAction);
        editor.apply();
    }

    private static String getCurrAction() {
        Context context = AdManager.getAdManagerCallback().getActivity();
        SharedPreferences settings = context.getSharedPreferences(AdManager.getAdManagerCallback().getSharedPreferencesName(), 0);
        return settings.getString("offers.currAction", OFFER_ACTION_UNLOCK);
    }

    private static void setCurrProvider(String provider2) {
        Context context = AdManager.getAdManagerCallback().getActivity();
        SharedPreferences settings = context.getSharedPreferences(AdManager.getAdManagerCallback().getSharedPreferencesName(), 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putString("offers.currProvider", provider2);
        editor.apply();
    }

    private static String getCurrProvider() {
        Context context = AdManager.getAdManagerCallback().getActivity();
        SharedPreferences settings = context.getSharedPreferences(AdManager.getAdManagerCallback().getSharedPreferencesName(), 0);
        return settings.getString("offers.currProvider", "");
    }

    public static boolean wasLastActionUnlock() {
        return getCurrAction().equals(OFFER_ACTION_UNLOCK);
    }

    public static boolean wasLastActionGC() {
        return getCurrAction().equals("gc");
    }

    private static synchronized void checkReward() {
        checkReward(false);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.outfit7.talkingfriends.offers.Offers$1] */
    private static synchronized void checkReward(final boolean startSession) {
        if (provider != null) {
            new Thread() { // from class: com.outfit7.talkingfriends.offers.Offers.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (Offers.checkRewardMonitor) {
                        try {
                            if (startSession) {
                                Offers.provider.startSession();
                            }
                            if (Offers.provider.canCheckReward()) {
                                Offers.provider.checkRewards();
                            }
                        } catch (NullPointerException e) {
                        }
                    }
                }
            }.start();
        }
    }

    public static synchronized void registerExchangeRateDenominator(String offersProvider, int exchangeRateDenominator) {
        exchangeRateDenominators.put(offersProvider, Integer.valueOf(exchangeRateDenominator));
    }

    public static synchronized void init(Context context) {
        if (!AdManager.getAdManagerCallback().useOffers()) {
            provider = new NoOffers();
        } else {
            OfferProvider currProvider = provider;
            checkReward();
            JSONResponse jsonResponse = null;
            try {
                jsonResponse = (JSONResponse) Util.JSONToObj(AdManager.getAdManagerCallback().getActivity(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
            } catch (IOException e) {
            }
            if (jsonResponse == null) {
                jsonResponse = new JSONResponse();
            }
            String providerName = jsonResponse.offersProvider;
            int overrideMinPoints = -1;
            Logger.debug("==090==", "Grid offers provider is %s", (Object) providerName);
            SharedPreferences settings = AdManager.getAdManagerCallback().getPreferences();
            String selectedProvider = settings.getString("offerProvidersManualList", "Grid defined");
            if (!"Grid defined".equalsIgnoreCase(selectedProvider)) {
                providerName = selectedProvider;
                overrideMinPoints = 1;
            }
            Logger.debug("==090==", "Setting offers provider to %s", (Object) providerName);
            if (currProvider == null || !currProvider.getProviderID().equals(providerName)) {
                if (currProvider != null) {
                    currProvider.finish();
                }
                if (providerName.equals(OffersCommon.OFFER_PROVIDER_TOKENADS)) {
                    provider = new TokenAdsOffers();
                } else {
                    provider = new NoOffers();
                }
                if (!getCurrProvider().equals(providerName)) {
                    setCurrAction("");
                    setCurrProvider(providerName);
                }
                if (overrideMinPoints == -1) {
                    overrideMinPoints = jsonResponse.offersProviderMinPoints;
                }
                provider.setMinPoints(overrideMinPoints);
                Logger.debug(TAG, "Offer provider id: %s, min points: ", provider.getProviderID(), Integer.valueOf(overrideMinPoints));
                if (exchangeRateDenominators.containsKey(provider.providerID)) {
                    provider.setExchangeRateDenominator(exchangeRateDenominators.get(provider.providerID).intValue());
                }
                checkReward(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.outfit7.talkingfriends.offers.Offers$2] */
    public static synchronized void onResume() {
        if (provider != null) {
            checkReward();
            new Thread() { // from class: com.outfit7.talkingfriends.offers.Offers.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Offers.provider.onResume();
                }
            }.start();
        }
    }

    public static synchronized void loadOffers(final String offerID, final OfferProvider.OfferListener listener) {
        if (provider != null) {
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.offers.Offers.3
                @Override // java.lang.Runnable
                public void run() {
                    Offers.provider.loadOffers(offerID, listener);
                }
            });
        }
    }

    public static synchronized void preloadOffers(String offerID, OfferProvider.OfferListener listener) {
        if (provider != null && provider.canPreload()) {
            loadOffers(offerID, listener);
        }
    }

    public static OffersCallback getOffersCallback() {
        return (OffersCallback) AdManager.getAdManagerCallback().getActivity();
    }

    public static synchronized boolean startUI() {
        return provider == null ? false : provider.startUI();
    }

    public static synchronized boolean hasOwnUI() {
        return provider == null ? false : provider.hasOwnUI();
    }

    public static synchronized boolean usePointsDivisor() {
        return provider == null ? false : provider.usePointsDivisor();
    }
}
