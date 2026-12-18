package com.bee7.sdk.ads;

import android.content.Context;
import com.bee7.sdk.common.OnEnableChangeListener;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.bee7.sdk.publisher.appoffer.AppOffersModelEvent;
import com.bee7.sdk.publisher.appoffer.AppOffersModelListener;
import java.net.URL;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Bee7Ads {
    private static Bee7Ads instance;
    private final String TAG = "Bee7Ads";
    private Bee7AdsCallbacks callbacks;
    private boolean started;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Bee7AdsCallbacks {
        void onAdsLoaded(String str);

        void onOpenAdUrl(String str);
    }

    private static Bee7Ads getInstance() {
        Bee7Ads bee7Ads;
        synchronized (Bee7Ads.class) {
            if (instance == null) {
                instance = new Bee7Ads();
            }
            bee7Ads = instance;
        }
        return bee7Ads;
    }

    public static void loadAds(Context context, String apiKey, Bee7AdsCallbacks callbacks) {
        getInstance().init(context, apiKey, callbacks);
    }

    public static void onAdImpression(String adId) {
        getInstance().adImpression(adId);
    }

    public static void onAdClick(String adId) {
        getInstance().adClick(adId);
    }

    private void init(Context context, String apiKey, Bee7AdsCallbacks callbacks) {
        if (!this.started && apiKey != null) {
            this.started = true;
            this.callbacks = callbacks;
            DefaultPublisher.getInstance().setContext(context);
            DefaultPublisher.getInstance().setApiKey(apiKey);
            DefaultPublisher.getInstance().setOnEnableChangeListener(new OnEnableChangeListener() { // from class: com.bee7.sdk.ads.Bee7Ads.1
                @Override // com.bee7.sdk.common.OnEnableChangeListener
                public void onEnableChange(boolean enabled) {
                    Logger.debug("Bee7Ads", "Publisher enabled {0}", Boolean.valueOf(enabled));
                    if (enabled) {
                        Bee7Ads.this.prepareAds();
                    }
                }
            });
            DefaultPublisher.getInstance().getAppOffersModel().addAppOffersModelListener(new AppOffersModelListener() { // from class: com.bee7.sdk.ads.Bee7Ads.2
                @Override // com.bee7.sdk.publisher.appoffer.AppOffersModelListener
                public void onAppOffersChange(AppOffersModelEvent event) {
                    Logger.debug("Bee7Ads", "onAppOffersChange", new Object[0]);
                    if (DefaultPublisher.getInstance().isEnabled()) {
                        Bee7Ads.this.prepareAds();
                    }
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffersModelListener
                public void onAppOffersRewardActive() {
                }
            });
            DefaultPublisher.getInstance().start(new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.ads.Bee7Ads.3
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(Boolean result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(Boolean result) {
                    if (DefaultPublisher.getInstance().isEnabled()) {
                        Bee7Ads.this.prepareAds();
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                }
            });
        }
    }

    private void adImpression(String adId) {
        if (this.started) {
            DefaultPublisher.getInstance().onAppOffersImpression(adId);
        }
    }

    private void adClick(String adId) {
        if (this.started) {
            DefaultPublisher.getInstance().resolveAdClick(adId, new TaskFeedback<String>() { // from class: com.bee7.sdk.ads.Bee7Ads.4
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    if (Bee7Ads.this.callbacks != null) {
                        Bee7Ads.this.callbacks.onOpenAdUrl(null);
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(String result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(String result) {
                    if (Bee7Ads.this.callbacks != null) {
                        Bee7Ads.this.callbacks.onOpenAdUrl(result);
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    if (Bee7Ads.this.callbacks != null) {
                        Bee7Ads.this.callbacks.onOpenAdUrl(null);
                    }
                }
            });
        } else if (this.callbacks != null) {
            this.callbacks.onOpenAdUrl(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareAds() {
        if (this.callbacks != null) {
            List<AppOffer> offers = DefaultPublisher.getInstance().getAppOffersModel().getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.ANY);
            if (offers == null && offers.isEmpty()) {
                this.callbacks.onAdsLoaded(null);
                return;
            }
            JSONArray res = new JSONArray();
            for (AppOffer offer : offers) {
                if (offer.getState() != AppOffer.State.CONNECTED && !offer.isInnerApp() && offer.getOfferType() != FrequencyCappingConfiguration.OfferType.CROSS_PROMO && !Utils.isAppInstalled(DefaultPublisher.getInstance().getContext(), offer.getId())) {
                    try {
                        JSONObject ad = new JSONObject();
                        ad.putOpt("aId", offer.getId());
                        String name = offer.getLocalizedName();
                        if (name != null) {
                            ad.put("n", name);
                            URL icon = offer.getIconUrl(AppOffer.IconUrlSize.LARGE);
                            if (icon == null) {
                                icon = offer.getIconUrl(AppOffer.IconUrlSize.SMALL);
                            }
                            if (icon != null) {
                                ad.put("icU", icon.toString());
                                if (offer.getVideoUrl() != null) {
                                    ad.putOpt("vU", offer.getVideoUrl());
                                }
                                if (offer.getCreativeUrl() != null) {
                                    ad.put("vcU", offer.getCreativeUrl());
                                }
                                res.put(ad);
                            }
                        }
                    } catch (Exception e) {
                        Logger.debug("Bee7Ads", e, "", new Object[0]);
                    }
                }
            }
            this.callbacks.onAdsLoaded(res.toString());
        }
    }
}
