package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.ironsource.sdk.constants.Constants;
import com.my.target.bg;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes3.dex */
public class AarkiOffers extends OfferProvider {
    private static final String TAG = Logger.createTag(AarkiOffers.class);

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public AarkiOffers() {
        this.providerID = OffersCommon.OFFER_PROVIDER_AARKI;
        this.canPreload = true;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void setMinPoints(int points) {
        this.minPoints = 1;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
        try {
            HttpClient httpClient = new DefaultHttpClient();
            try {
                O7AdInfo adInfo = AdManager.getAdInfo(this.main);
                if (!adInfo.canUse) {
                    httpClient.getConnectionManager().shutdown();
                    return;
                }
                Map<String, String> params = new TreeMap<>();
                if (adInfo.ID != null) {
                    params.put("advertising_id", adInfo.ID);
                    params.put("tracking_limited", adInfo.isLAT ? "y" : "n");
                } else {
                    params.put("phone_id", getUserID());
                }
                params.put("currency_in_reward", "n");
                params.put(bg.a.fs, isInTestMode() ? AdParams.Aarki.testPlacement : AdParams.Aarki.placement);
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    sb.append(entry.getKey()).append(Constants.RequestParameters.EQUAL).append(entry.getValue()).append(Constants.RequestParameters.AMPERSAND);
                }
                sb.setLength(sb.length() - 1);
                String req = "http://a.archyads.net/offers?" + ((Object) sb);
                Logger.debug("==330==", "req = %s", (Object) req);
                HttpGet request = new HttpGet(req);
                HttpResponse response = httpClient.execute(request);
                StatusLine statusLine = response.getStatusLine();
                Logger.debug("==010==", "aarki statusLine = %s", (Object) statusLine);
                if (statusLine.getStatusCode() != 200) {
                    httpClient.getConnectionManager().shutdown();
                    return;
                }
                HttpEntity entity = response.getEntity();
                if (entity == null) {
                    httpClient.getConnectionManager().shutdown();
                    return;
                }
                try {
                    String s = EntityUtils.toString(entity, "UTF-8");
                    Logger.debug("==010==", "aarki s = %s", (Object) s);
                    try {
                        JSONResponse[] jsonOffers = (JSONResponse[]) new Gson().fromJson(s, JSONResponse[].class);
                        if (jsonOffers != null) {
                            for (JSONResponse offer : jsonOffers) {
                                try {
                                    int reward = parseReward(offer.reward);
                                    if (isInTestMode() || reward / Offers.getOffersCallback().offersPointsDivisor() > 0) {
                                        offers.add(new OfferProvider.Offer().setTitle(offer.name).setLink(offer.url).setThumb(offer.image_url).setRequiredAction(offer.ad_copy).setPoints(reward));
                                    }
                                } catch (Exception e) {
                                    Logger.warning(TAG, e.getMessage(), (Throwable) e);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        Logger.error(TAG, e2.getMessage(), (Throwable) e2);
                    }
                    entity.consumeContent();
                    httpClient.getConnectionManager().shutdown();
                } catch (Throwable th) {
                    entity.consumeContent();
                    throw th;
                }
            } catch (Throwable th2) {
                httpClient.getConnectionManager().shutdown();
                throw th2;
            }
        } catch (IOException e3) {
            Logger.error(TAG, e3.getMessage(), (Throwable) e3);
        }
    }

    private int parseReward(String reward) {
        return Integer.parseInt(reward);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class JSONResponse implements NonObfuscatable {
        String ad_copy;
        float gross_payout;
        String image_url;
        boolean install;
        String name;
        float payout;
        boolean purchase;
        String reward;
        String url;

        private JSONResponse() {
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void startOffer(OfferProvider.Offer offer) {
        super.startOffer(offer);
        Uri uri = Uri.parse(offer.link);
        Intent launchOffer = new Intent("android.intent.action.VIEW", uri);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.main, launchOffer);
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public boolean usePointsDivisor() {
        if (isInTestMode()) {
            return false;
        }
        return super.usePointsDivisor();
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    void checkRewards() {
        if (!isInTestMode()) {
            super.checkRewards();
        } else {
            int points = getO7Points(getProviderID(), getUserID(), AdParams.Aarki.testAppPackage);
            AdManager.getAdManagerCallback().gotPoints(this, points);
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void spendPoints(int points) {
        if (isInTestMode()) {
            clearCache();
            spendO7Points(points, getProviderID(), getUserID(), AdParams.Aarki.testAppPackage);
        } else {
            super.spendPoints(points);
        }
    }
}
