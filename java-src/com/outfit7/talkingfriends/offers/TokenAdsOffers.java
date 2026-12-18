package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.io.StringReader;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public class TokenAdsOffers extends OfferProvider {
    private static final String TAG = Logger.createTag(TokenAdsOffers.class);
    private String userAgent;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public TokenAdsOffers() {
        this.providerID = OffersCommon.OFFER_PROVIDER_TOKENADS;
        this.canPreload = true;
        synchronized (this) {
            this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.offers.TokenAdsOffers.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (TokenAdsOffers.this) {
                        try {
                            TokenAdsOffers.this.userAgent = new WebView(TokenAdsOffers.this.main).getSettings().getUserAgentString();
                        } catch (Exception e) {
                        }
                        TokenAdsOffers.this.notify();
                    }
                }
            });
            try {
                if (!Util.isUiThread()) {
                    wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void setMinPoints(int points) {
        this.minPoints = 1;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (adInfo.canUse) {
            try {
                HttpClient httpClient = new DefaultHttpClient();
                try {
                    Map<String, String> params = new TreeMap<>();
                    if (adInfo.ID != null) {
                        params.put("client_id", adInfo.ID);
                        params.put("uuid", adInfo.ID);
                    } else {
                        params.put("client_id", getUserID());
                        params.put("uuid", getUserID());
                    }
                    params.put("UA", "2");
                    if (!TextUtils.isEmpty(this.userAgent)) {
                        params.put("userAgent", URLEncoder.encode(this.userAgent));
                    }
                    params.put("app_id", isInTestMode() ? AdParams.TokenAds.testAppID : AdParams.TokenAds.appID);
                    params.put("focus_cat", Values.VAST_VERSION);
                    int osVersion = getTokenAdsOsVersion();
                    if (osVersion != -1) {
                        params.put("os", osVersion + "");
                    }
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<String, String> entry : params.entrySet()) {
                        sb.append(entry.getKey()).append(Constants.RequestParameters.EQUAL).append(entry.getValue()).append(Constants.RequestParameters.AMPERSAND);
                    }
                    sb.setLength(sb.length() - 1);
                    String req = "http://offers.tokenads.com/show?style=xml&client_xml&" + ((Object) sb);
                    Logger.debug("==330==", "req = %s", (Object) req);
                    HttpUriRequest request = new HttpGet(req);
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==330==", "statusLine = %s", (Object) statusLine);
                    if (statusLine.getStatusCode() != 200) {
                        Logger.error("==330==", "status code is not 200, returning");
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
                        Logger.debug("==330==", "s = %s", (Object) s);
                        if (s != null) {
                            parse010(s, offers);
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
            } catch (IOException e) {
                Logger.error(TAG, "", (Throwable) e);
            }
        }
    }

    private void parse010(String s, List<OfferProvider.Offer> offers) {
        try {
            XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
            factory.setNamespaceAware(true);
            XmlPullParser xpp = factory.newPullParser();
            xpp.setInput(new StringReader(s));
            OfferProvider.Offer offer = null;
            LinkedList<String> tag = new LinkedList<>();
            for (int eventType = xpp.getEventType(); eventType != 1; eventType = xpp.next()) {
                if (eventType == 0) {
                    Logger.debug("==330==", "START_DOCUMENT");
                } else if (eventType == 2) {
                    Logger.debug("==330==", "START_TAG %s", (Object) xpp.getName());
                    tag.addLast(xpp.getName());
                    if (ApiHelperImpl.PARAM_OFFER.equals(xpp.getName())) {
                        offer = new OfferProvider.Offer();
                    }
                } else if (eventType == 3) {
                    Logger.debug("==330==", "END_TAG %s", (Object) xpp.getName());
                    if (ApiHelperImpl.PARAM_OFFER.equals(xpp.getName())) {
                        if (offer != null) {
                            offers.add(offer);
                        }
                        offer = null;
                    }
                    tag.removeLast();
                } else if (eventType == 4) {
                    Logger.debug("==330==", "TEXT %s", (Object) xpp.getText());
                    if (offer != null) {
                        if ("url".equals(tag.getLast())) {
                            offer.setLink(xpp.getText());
                        } else if ("sub2".equals(tag.getLast())) {
                            offer.setRequiredAction(xpp.getText());
                        } else if ("bin".equals(tag.getLast())) {
                            offer.setThumb(xpp.getText());
                        } else if ("title".equals(tag.getLast())) {
                            offer.setTitle(xpp.getText());
                        } else if ("tokens".equals(tag.getLast())) {
                            offer.setPoints(Integer.parseInt(xpp.getText()));
                        }
                    }
                }
            }
            Logger.debug("==330==", "END_DOCUMENT");
        } catch (Exception e) {
            Logger.debug("==330==", "", (Throwable) e);
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public boolean usePointsDivisor() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void startOffer(OfferProvider.Offer offer) {
        super.startOffer(offer);
        Uri uri = Uri.parse(offer.link);
        Intent launchOffer = new Intent("android.intent.action.VIEW", uri);
        try {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.main, launchOffer);
        } catch (Exception e) {
            Logger.error("==330==", "startOffer TokenAds", (Throwable) e);
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected int getPoints() {
        return !isInTestMode() ? super.getPoints() : getO7Points(getProviderID(), getUserID(), AdParams.TokenAds.testAppPackage);
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void spendPoints(int points) {
        if (!isInTestMode()) {
            super.spendPoints(points);
        }
        clearCache();
        spendO7Points(points, getProviderID(), getUserID(), AdParams.TokenAds.testAppPackage);
    }

    private int getTokenAdsOsVersion() {
        int tokenAdsOsVersion;
        int sdkVer = Build.VERSION.SDK_INT;
        if (sdkVer < 11) {
            tokenAdsOsVersion = -1;
        } else if (sdkVer < 14) {
            tokenAdsOsVersion = 2;
        } else if (sdkVer < 21) {
            tokenAdsOsVersion = 3;
        } else if (sdkVer < 23) {
            tokenAdsOsVersion = 8;
        } else {
            tokenAdsOsVersion = 10;
        }
        Logger.debug(TAG, "Using TokenAds OS mapping number: %s", (Object) Integer.valueOf(tokenAdsOsVersion));
        return tokenAdsOsVersion;
    }
}
