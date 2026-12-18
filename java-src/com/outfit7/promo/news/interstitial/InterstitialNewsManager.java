package com.outfit7.promo.news.interstitial;

import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsManager;
import com.outfit7.promo.news.NewsPreparer;
import com.outfit7.promo.news.NewsProvider;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialNewsManager extends NewsManager {
    private static final String KEY_PC_INTERSTITIAL = "pIU";
    private InterstitialNewsData interstitialNewsData;
    private InterstitialNewsDataParser interstitialNewsDataParser;
    private boolean isNewsPending;
    private String promoUrl;
    private long requestTimestamp;

    @Override // com.outfit7.promo.news.NewsManager
    public void init() {
        super.init();
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void initNewsData(JSONObject dataJ, Date dataTimestamp, boolean freshData) {
        Logger.debug("InterstititalNewsManager", String.format("Initing interstitital data (timestamp=%s, fresh=%b)...", dataTimestamp.toString(), Boolean.valueOf(freshData)));
        JSONObject jsonObject = dataJ.optJSONObject("pc");
        if (jsonObject != null) {
            this.promoUrl = parsePromoUrl(jsonObject);
        }
    }

    public void fetchInterstitial() {
        Logger.debug(this.TAG, "Fetch started for interstititals");
        if (isNewsReady()) {
            NewsProvider.readyToShow();
        } else if (!this.isNewsPending || this.requestTimestamp <= System.currentTimeMillis() - 3600000) {
            this.isNewsPending = true;
            this.requestTimestamp = System.currentTimeMillis();
            sendInterstititalRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getInterstititalConfiguration(String promoUrl) {
        return promoUrl + "&uid=" + FunNetworks.getUDID() + "&platform=" + FunNetworks.getPlatformUrlPath() + "&appId=" + FunNetworks.getPackageName() + "&v=" + FunNetworks.getVersion() + "&lv=" + FunNetworks.LIBRARY_VERSION + "&rts=0&plv=" + FunNetworks.plv + "&f=iC";
    }

    public void sendInterstititalRequest() {
        if (this.promoUrl != null && !this.promoUrl.isEmpty()) {
            ((InterstitialNewsEventReporter) getNewsEventReporter()).onInterstitialConfigrationRequest();
            Thread thread = new Thread() { // from class: com.outfit7.promo.news.interstitial.InterstitialNewsManager.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    MyHttpResponse response = null;
                    try {
                        response = RESTClient.getResponse(InterstitialNewsManager.getInterstititalConfiguration(InterstitialNewsManager.this.promoUrl));
                        if (response.getResponse() != null) {
                            InputStream is = response.getResponse();
                            String contentEncoding = response.getHeaderContentEncoding();
                            if (contentEncoding != null && contentEncoding.equalsIgnoreCase(RESTClient.GZIP)) {
                                is = new GZIPInputStream(is);
                            }
                            String s = new String(InterstitialNewsManager.this.readBytes(is));
                            InterstitialNewsManager.this.handleResponse(s);
                        }
                    } catch (Exception e) {
                        Logger.debug(InterstitialNewsManager.this.TAG, "Failed to parse interstitial response", (Throwable) e);
                        NewsProvider.loadFailed();
                    } finally {
                        if (response != null) {
                            response.closeConnection();
                        }
                    }
                }
            };
            thread.start();
        } else {
            Logger.debug(this.TAG, "Interstitial promo url null or empty");
            NewsProvider.loadFailed();
        }
    }

    public InterstitialNewsDataParser getInterstitialNewsDataParser() {
        return this.interstitialNewsDataParser;
    }

    public void setInterstitialNewsDataParser(InterstitialNewsDataParser interstitialNewsDataParser) {
        this.interstitialNewsDataParser = interstitialNewsDataParser;
    }

    public byte[] readBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            int len = inputStream.read(buffer);
            if (len != -1) {
                byteBuffer.write(buffer, 0, len);
            } else {
                return byteBuffer.toByteArray();
            }
        }
    }

    public String parsePromoUrl(JSONObject dataJ) {
        Logger.debug(this.TAG, "Parsing promo interstitial configuration url");
        String promoUrl = dataJ.optString(KEY_PC_INTERSTITIAL);
        return promoUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResponse(String responseString) {
        try {
            Logger.debug(this.TAG, "Parsing promo interstitial url response");
            JSONObject responeJson = new JSONObject(responseString);
            try {
                JSONArray creativesJ = responeJson.optJSONArray("iC");
                if (creativesJ == null) {
                    NewsProvider.loadFailed();
                } else {
                    JSONObject creativesObj = creativesJ.optJSONObject(0);
                    this.interstitialNewsData = (InterstitialNewsData) this.interstitialNewsDataParser.parseData(creativesObj);
                    if (this.interstitialNewsData == null) {
                        NewsProvider.loadFailed();
                    } else {
                        NewsPreparer preparer = new NewsPreparer();
                        preparer.setNewsData(this.interstitialNewsData);
                        preparer.setEventReporter(getNewsEventReporter());
                        preparer.setImageHandlerPool(getImageHandlerPool());
                        preparer.setCacheDirPath(getCacheDirPath());
                        preparer.init();
                        InterstitialNewsContext context = new InterstitialNewsContext(this.interstitialNewsData, preparer);
                        setCurrentNewsContext(context);
                        setNewsReady(getCurrentNewsContext(), false, true);
                        prepareNewsCreatives(getCurrentNewsContext());
                    }
                }
            } catch (JSONException e) {
                Logger.debug(this.TAG, "Parsing promo interstitial configuration url");
                NewsProvider.loadFailed();
            }
        } catch (JSONException e2) {
        }
    }

    @Override // com.outfit7.promo.news.NewsManager
    protected void onNewsDone(NewsContext context) {
        super.onNewsDone(context);
        if (isNewsReady()) {
            NewsProvider.readyToShow();
        } else {
            NewsProvider.loadFailed();
        }
        this.isNewsPending = false;
    }
}
