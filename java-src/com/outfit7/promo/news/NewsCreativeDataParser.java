package com.outfit7.promo.news;

import android.util.Base64;
import com.outfit7.promo.news.creative.PromoCreativeData;
import com.outfit7.promo.news.creative.PromoCreativeDataParser;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NewsCreativeDataParser extends PromoCreativeDataParser {
    private NewsButtonType defaultButtonType = NewsButtonType.LILA;

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    @Override // com.outfit7.promo.news.creative.PromoCreativeDataParser
    public void parseCreativeData(PromoCreativeData data, JSONObject dataJ, int position) {
        super.parseCreativeData(data, dataJ, position);
        NewsCreativeData ndata = (NewsCreativeData) data;
        int newsId = dataJ.optInt("nID");
        String advertisedAppId = dataJ.optString("aAId");
        String buttonTextS = dataJ.optString("bT");
        String buttonTypeS = dataJ.optString("bTy");
        String cvmS = dataJ.optString("cVM");
        String buttonText = parseButtonText(buttonTextS, dataJ);
        NewsButtonType buttonType = parseButtonType(buttonTypeS, this.defaultButtonType);
        boolean panoramicView = parseCreativeViewMode(cvmS);
        ndata.setNewsId(newsId);
        ndata.setAdvertisedAppId(advertisedAppId);
        ndata.setButtonText(buttonText);
        ndata.setButtonType(buttonType);
        ndata.setPanoramicView(panoramicView);
    }

    protected String parseButtonText(String encodedText, JSONObject dataJ) {
        if (!safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(encodedText)) {
            return null;
        }
        try {
            byte[] buttonTextB = Base64.decode(encodedText, 0);
            return new String(buttonTextB, Charset.forName("UTF-8"));
        } catch (Exception e) {
            callOnButtonTextParseError(dataJ, e);
            return null;
        }
    }

    protected NewsButtonType parseButtonType(String typeS, NewsButtonType defaultType) {
        if (typeS != null) {
            switch (typeS) {
                case "sky":
                    return NewsButtonType.SKY;
                case "blue":
                    return NewsButtonType.BLUE;
                case "bluewhite":
                    return NewsButtonType.BLUE_WHITE;
                case "bluegradient":
                    return NewsButtonType.BLUE_GRADIENT;
                case "bluered":
                    return NewsButtonType.BLUE_RED;
                case "deepblue":
                    return NewsButtonType.DEEP_BLUE;
                case "darkblue":
                    return NewsButtonType.DARK_BLUE;
                case "navyblue":
                    return NewsButtonType.NAVY_BLUE;
                case "pink":
                    return NewsButtonType.PINK;
                case "pinkwhite":
                    return NewsButtonType.PINK_WHITE;
                case "lila":
                    return NewsButtonType.LILA;
                case "violet":
                    return NewsButtonType.VIOLET;
                case "violetwhite":
                    return NewsButtonType.VIOLET_WHITE;
                case "red":
                    return NewsButtonType.RED;
                case "lightred":
                    return NewsButtonType.LIGHT_RED;
                case "bordeaux":
                    return NewsButtonType.BORDEAUX;
                case "wine":
                    return NewsButtonType.WINE;
                case "yellow":
                    return NewsButtonType.YELLOW;
                case "gold":
                    return NewsButtonType.GOLD;
                case "white":
                    return NewsButtonType.WHITE;
                case "whitered":
                    return NewsButtonType.WHITE_RED;
                case "whiteblack":
                    return NewsButtonType.WHITE_BLACK;
                case "grey":
                    return NewsButtonType.GREY;
                case "orange":
                    return NewsButtonType.ORANGE;
                case "green":
                    return NewsButtonType.GREEN;
                case "tomgreen":
                    return NewsButtonType.TOM_GREEN;
                case "black":
                    return NewsButtonType.BLACK;
                case "nobutton":
                    return NewsButtonType.NO_BUTTON;
                default:
                    return defaultType;
            }
        }
        return defaultType;
    }

    private void callOnButtonTextParseError(JSONObject dataJ, Exception e) {
        ArrayList<OnCreativeDataParser> callbacksCopy = new ArrayList<>();
        synchronized (this.callbacks) {
            callbacksCopy.addAll(this.callbacks);
        }
        for (OnCreativeDataParser callback : callbacksCopy) {
            callback.onButtonTextParseError(dataJ, e);
        }
    }

    protected boolean parseCreativeViewMode(String cvmS) {
        if (cvmS == null) {
            return false;
        }
        return cvmS.equals("panoramicView");
    }
}
