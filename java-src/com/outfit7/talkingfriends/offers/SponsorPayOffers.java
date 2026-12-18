package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import mf.org.apache.xerces.impl.Constants;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SponsorPayOffers extends OfferProvider {
    private static final String TAG = Logger.createTag(SponsorPayOffers.class);
    private boolean isStarted;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public SponsorPayOffers() {
        this.providerID = OffersCommon.OFFER_PROVIDER_SPONSORPAY;
        this.canPreload = true;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class JSONResponse {
        String code;
        int count;
        Information information;
        String message;
        Offer[] offers;
        int pages;

        private JSONResponse() {
        }

        /* JADX INFO: loaded from: classes.dex */
        private static class Information {
            String app_name;
            int appid;
            String country;
            String language;
            String support_url;
            String virtual_currency;

            private Information() {
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        private static class Offer {
            String link;
            OfferType[] offer_types;
            int payout;
            String required_actions;
            String teaser;
            Thumbnail thumbnail;
            TimeToPayout time_to_payout;
            String title;

            private Offer() {
            }

            /* JADX INFO: loaded from: classes4.dex */
            private static class OfferType {
                int offer_type_id;
                String readable;

                private OfferType() {
                }
            }

            /* JADX INFO: loaded from: classes.dex */
            private static class Thumbnail {
                String hires;
                String lowres;

                private Thumbnail() {
                }
            }

            /* JADX INFO: loaded from: classes4.dex */
            private static class TimeToPayout {
                int amount;
                String readable;

                private TimeToPayout() {
                }
            }
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
        if (AdParams.SponsorPay.appID == null) {
            return;
        }
        Map<String, String> params = new TreeMap<>();
        params.put("appid", isInTestMode() ? AdParams.SponsorPay.testAppID : AdParams.SponsorPay.appID);
        params.put(Constants.LOCALE_PROPERTY, Locale.getDefault().getLanguage());
        params.put("timestamp", "" + (System.currentTimeMillis() / 1000));
        params.put(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (adInfo.canUse) {
            if (adInfo.ID != null) {
                params.put(ApiHelperImpl.PARAM_UID, adInfo.ID);
                params.put("google_ad_id", adInfo.ID);
                params.put("google_ad_id_limited_tracking_enabled", "" + adInfo.isLAT);
                params.put("android_id", "");
                params.put("device_id", "");
            } else {
                params.put(ApiHelperImpl.PARAM_UID, getUserID());
                params.put("android_id", Util.getAndroidId(this.main));
                TelephonyManager mTelephonyMgr = (TelephonyManager) this.main.getSystemService("phone");
                String imei = mTelephonyMgr.getDeviceId();
                if (imei == null || imei.equals("") || imei.equals("000000000000000") || imei.equals("0")) {
                    imei = "";
                }
                params.put("device_id", imei);
            }
            try {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    sb.append(entry.getKey()).append(com.ironsource.sdk.constants.Constants.RequestParameters.EQUAL).append(entry.getValue()).append(com.ironsource.sdk.constants.Constants.RequestParameters.AMPERSAND);
                }
                sb.append(isInTestMode() ? AdParams.SponsorPay.testApiKey : AdParams.SponsorPay.apiKey);
                MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                md.update(sb.toString().getBytes());
                params.put("hashkey", Util.convToHex(md.digest()));
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry<String, String> entry2 : params.entrySet()) {
                    sb2.append(entry2.getKey()).append(com.ironsource.sdk.constants.Constants.RequestParameters.EQUAL).append(entry2.getValue()).append(com.ironsource.sdk.constants.Constants.RequestParameters.AMPERSAND);
                }
                sb2.setLength(sb2.length() - 1);
                String req = "http://api.sponsorpay.com/feed/v1/offers.json?" + ((Object) sb2);
                Logger.debug("==010==", "req = %s", (Object) req);
                HttpClient httpClient = new DefaultHttpClient();
                try {
                    HttpUriRequest request = new HttpGet("http://api.sponsorpay.com/feed/v1/offers.json?" + ((Object) sb2));
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==010==", "statusLine = %s", (Object) statusLine);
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
                        String s = EntityUtils.toString(entity);
                        try {
                            JSONResponse json = (JSONResponse) new Gson().fromJson(s, JSONResponse.class);
                            if (json != null && json.offers != null) {
                                for (JSONResponse.Offer offer : json.offers) {
                                    if (offer.payout >= this.minPoints) {
                                        try {
                                            Uri.parse(offer.link);
                                            int reward = offer.payout;
                                            if (isInTestMode() || reward / Offers.getOffersCallback().offersPointsDivisor() > 0) {
                                                offers.add(new OfferProvider.Offer().setTitle(offer.title).setRequiredAction(offer.required_actions).setLink(offer.link).setThumb(offer.thumbnail.lowres).setPoints(reward));
                                            }
                                        } catch (Throwable th) {
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            Logger.error(TAG, "", (Throwable) e);
                        }
                        entity.consumeContent();
                        httpClient.getConnectionManager().shutdown();
                    } catch (Throwable th2) {
                        entity.consumeContent();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    httpClient.getConnectionManager().shutdown();
                    throw th3;
                }
            } catch (IOException e2) {
                Logger.error(TAG, "", (Throwable) e2);
            } catch (NoSuchAlgorithmException e3) {
                Logger.error(TAG, "", (Throwable) e3);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void spendPoints(int points) {
        clearCache();
    }

    private void updateStartOfferTime() {
        try {
            SharedPreferences settings = this.main.getSharedPreferences("offers", 0);
            SharedPreferences.Editor editor = settings.edit();
            long now = System.currentTimeMillis();
            editor.putLong("sponsorpay.lastStartOffer", now);
            editor.apply();
        } catch (Throwable th) {
        }
    }

    private boolean haveStartedAnOfferBefore() {
        try {
            SharedPreferences settings = this.main.getSharedPreferences("offers", 0);
            long lastStartOfferTime = settings.getLong("sponsorpay.lastStartOffer", 0L);
            return lastStartOfferTime != 0;
        } catch (Throwable th) {
            return false;
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void startOffer(OfferProvider.Offer offer) {
        super.startOffer(offer);
        updateStartOfferTime();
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
}
