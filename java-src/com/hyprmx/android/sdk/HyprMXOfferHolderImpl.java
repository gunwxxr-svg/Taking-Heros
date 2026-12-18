package com.hyprmx.android.sdk;

import com.hyprmx.android.sdk.api.data.OfferToPreload;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.api.data.Requirement;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl;
import com.hyprmx.android.sdk.utility.Utils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okhttp3.hyprmx.Response;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXOfferHolderImpl implements ApiHelper.OnComplete<OffersAvailableResponse>, HyprMXOfferHolder {
    boolean a;
    long b;
    OffersAvailableResponse c;
    int d;
    private final Map<String, String> e = new HashMap(3);
    private boolean f;

    HyprMXOfferHolderImpl() {
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void addToRequiredInformation(String key, String value) {
        Utils.assertRunningOnMainThread();
        this.e.put(key, value);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffers(String requestContext) {
        Utils.assertRunningOnMainThread();
        requestOffers(requestContext, null, null, null, null, null);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffers(String requestContext, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        requestOffers(requestContext, null, null, null, null, onCanShowAdListener);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffersFromPrequal(OnOffersAvailableBaseImpl listener, String requestContext, OffersAvailableResponse offersAvailableResponse) {
        Utils.assertRunningOnMainThread();
        requestOffers(requestContext, null, null, listener, null, null, offersAvailableResponse);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffers(String requestContext, String offerId, String viewingId) {
        Utils.assertRunningOnMainThread();
        requestOffers(requestContext, offerId, viewingId, null, null, null);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffers(OnOffersAvailableBaseImpl listener, List<HyprMXReward> rewards, String requestContext) {
        Utils.assertRunningOnMainThread();
        requestOffers(requestContext, null, null, listener, rewards, null);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffers(String requestContext, String offerId, String viewingId, OnOffersAvailableBaseImpl onOffersAvailableListener, List<HyprMXReward> rewards, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        requestOffers(requestContext, offerId, viewingId, onOffersAvailableListener, rewards, onCanShowAdListener, this.c);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void requestOffers(final String requestContext, String offerId, String viewingId, OnOffersAvailableBaseImpl onOffersAvailableListener, List<HyprMXReward> rewards, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener, OffersAvailableResponse offersAvailableResponse) {
        Utils.assertRunningOnMainThread();
        if (rewards == null) {
            rewards = HyprMXHelper.getInstance().getRewardsList();
        }
        if (DependencyHolder.a().c.getOfferCacheMap() == null) {
            HyprMXLog.d("Preloaded offers has not finished loading yet");
            return;
        }
        if (onOffersAvailableListener == null) {
            onOffersAvailableListener = new OnOffersAvailableBaseImpl() { // from class: com.hyprmx.android.sdk.HyprMXOfferHolderImpl.1
                @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl
                public final void onError(int statusCode, Exception error) {
                    HyprMXLog.e("Error in offers available request with context: " + requestContext, error);
                }
            };
        }
        String rewardToken = null;
        if (offersAvailableResponse != null && offersAvailableResponse.getOffer() != null && offersAvailableResponse.getOffer().relayPromiseToken) {
            rewardToken = offersAvailableResponse.getOffer().getRewardToken();
        }
        DependencyHolder.a().b.requestOffers(cloneRequiredInformation(), rewards, requestContext, offerId, viewingId, rewardToken, this, onOffersAvailableListener, onCanShowAdListener);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public OffersAvailableResponse getCurrentOffers() {
        Utils.assertRunningOnMainThread();
        return this.c;
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void offerHasBeenShown() {
        Utils.assertRunningOnMainThread();
        this.c = null;
        this.a = false;
        this.b = 0L;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.hyprmx.android.sdk.ApiHelper.OnComplete
    public void onSuccess(OffersAvailableResponse result, Response response, OnOffersAvailableBaseImpl onOffersAvailableListener, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        this.c = result;
        this.e.clear();
        this.b = System.currentTimeMillis();
        OffersAvailableResponse offersAvailableResponse = this.c;
        Utils.assertRunningOnMainThread();
        List<Requirement> list = offersAvailableResponse.requiredInformation;
        this.a = (offersAvailableResponse.offers != null && offersAvailableResponse.offers.size() > 0) || (list != null && list.size() > 0);
        if (offersAvailableResponse.getOffer() != null && offersAvailableResponse.getOffer().getTransactionId() == null) {
            offersAvailableResponse.getOffer().setTransactionId(UUID.randomUUID().toString());
        }
        if (onOffersAvailableListener != null) {
            if (this.a) {
                if (offersAvailableResponse.getOffer() != null && offersAvailableResponse.getOffer().type.equals("mraid") && offersAvailableResponse.getOffer().preloadPlayerUrl != null && offersAvailableResponse.getOffer().webviewTimeout > 0) {
                    DependencyHolder.a().d.preloadMraidOffer(offersAvailableResponse.getOffer(), HyprMXHelper.getContext(), com.hyprmx.android.sdk.activity.DependencyHolder.getInstance().getWebView(HyprMXHelper.getContext()));
                } else {
                    DependencyHolder.a().d.clearPreloadedMraidOffer(false);
                }
                onOffersAvailableListener.onOffersAvailable(offersAvailableResponse);
            } else {
                onOffersAvailableListener.onNoOffersAvailable(offersAvailableResponse);
            }
        }
        if (this.f && onCanShowAdListener != null) {
            onCanShowAdListener.onCanShowAd(this.a);
        }
        List<OfferToPreload> list2 = this.c.offersToPreload;
        if (list2 != null && list2.size() > 0) {
            DependencyHolder.a().c.handleOffersToPreloadDirective(list2);
        }
        this.d = this.c.inventoryCacheTimeoutInSecs * 1000;
        HyprMXViewUtilities.preloadRequiredImages(this.c);
    }

    @Override // com.hyprmx.android.sdk.ApiHelper.OnComplete, com.hyprmx.android.sdk.HyprMXOfferHolder
    public void onFailure(int resultCode, Exception error, OnOffersAvailableBaseImpl onOffersAvailableListener, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.e("Failed to receive offer: " + error.getMessage());
        this.c = null;
        this.a = false;
        onOffersAvailableListener.onError(resultCode, error);
        if (this.f && onCanShowAdListener != null) {
            onCanShowAdListener.onCanShowAd(false);
        }
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public HashMap<String, String> cloneRequiredInformation() {
        Utils.assertRunningOnMainThread();
        HashMap<String, String> map = new HashMap<>(this.e.size());
        for (String str : this.e.keySet()) {
            map.put(str, this.e.get(str));
        }
        return map;
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public boolean cacheInventoryTimeValid() {
        Utils.assertRunningOnMainThread();
        return this.b > 0 && System.currentTimeMillis() - this.b <= ((long) this.d);
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void resetCacheTimeout() {
        this.b = 0L;
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public void canShowAd(HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        this.f = true;
        if (Utils.isBuildVersionUnsupported()) {
            HyprMXLog.v("Request failed because HyprMX SDK supports api 19 and above.");
            onCanShowAdListener.onCanShowAd(false);
        } else {
            if (cacheInventoryTimeValid()) {
                onCanShowAdListener.onCanShowAd(this.a);
                return;
            }
            this.b = 0L;
            this.a = false;
            requestOffers(ApiHelperImpl.INVENTORY_CHECK, onCanShowAdListener);
        }
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public boolean isOfferAvailable() {
        Utils.assertRunningOnMainThread();
        return this.a;
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder
    public boolean isCanShowAdInitiated() {
        Utils.assertRunningOnMainThread();
        return this.f;
    }
}
