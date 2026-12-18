package com.smaato.soma.internal.utilities;

import android.support.annotation.NonNull;
import com.smaato.soma.AdType;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.exception.ParserException;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.internal.extensions.Extension;
import com.smaato.soma.internal.nativead.BannerNativeAd;
import com.smaato.soma.mediation.MediationNetworkInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ReceivedBannerJSONParser implements ParserInterface {
    private static final String CLIENTSIDEMEDIATION = "CLIENTSIDEMEDIATION";
    private static final String SNAST = "SNAST";
    private static final String TAG = "ReceivedBannerJSONParser";
    private static final String adtext = "adtext";
    private static final String adtitle = "adtitle";
    private static final String adunitid = "adunitid";
    private static final String appid = "appid";
    private static final String beacons = "beacons";
    private static final String classname = "classname";
    private static final String clickurl = "clickurl";
    private static final String ctatext = "ctatext";
    private static final String customdata = "customdata";
    private static final String errorcode = "errorcode";
    private static final String errormessage = "errormessage";
    private static final String height = "height";
    private static final String iconimage = "iconimage";
    private static final String impression = "impression";
    private static final String link = "link";
    private static final String mainimage = "mainimage";
    private static final String mediadata = "mediadata";
    private static final String methodname = "methodname";
    private static final String name = "name";
    private static final String networks = "networks";
    private static final String passback = "passback";
    private static final String priority = "priority";
    private static final String sessionid = "sessionid";
    private static final String starrating = "starrating";
    private static final String status = "status";
    private static final String target = "target";
    private static final String type = "type";
    private static final String url = "url";
    private static final String width = "width";

    @Override // com.smaato.soma.internal.utilities.ParserInterface
    public ReceivedBannerInterface doParsing(InputStream in, String sci) throws ParserException {
        try {
            JSONObject jsonResponse = readJSON(in);
            if (jsonResponse == null) {
                return null;
            }
            ReceivedBanner banner = new ReceivedBanner();
            banner.setSci(sci);
            if (jsonResponse.optJSONArray(networks) != null && jsonResponse.optJSONArray(networks).length() > 0) {
                return parseMediationResponse(jsonResponse, banner);
            }
            return parseRegularResponse(jsonResponse, banner);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new ParserException("Error during the JSON parsing.", ErrorCode.PARSING_ERROR);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    /* JADX WARN: Code duplicated, block: B:22:0x0087  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[LOOP:0: B:31:0x00bd->B:33:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:1: B:59:0x0168->B:68:?, LOOP_END, SYNTHETIC] */
    private ReceivedBannerInterface parseRegularResponse(JSONObject jsonResponse, @NonNull ReceivedBanner banner) throws JSONException {
        JSONArray beaconsArray;
        JSONArray extensionArray;
        JSONObject snast;
        BannerNativeAd nativeAd;
        List<String> valueList;
        int i;
        if (!StringUtils.isEmpty(jsonResponse.optString("type"))) {
            String mAdTypeAttribute = jsonResponse.optString("type");
            if (mAdTypeAttribute != null && mAdTypeAttribute.equals(CLIENTSIDEMEDIATION)) {
                banner.setErrorCode(ErrorCode.NO_AD_AVAILABLE);
                banner.setErrorMessage("no Ad available");
            } else {
                banner.setAdType(AdType.getValueForString(mAdTypeAttribute));
                if (!StringUtils.isEmpty(jsonResponse.optString("sessionid"))) {
                    banner.setSessionId(jsonResponse.optString("sessionid"));
                }
                if (!StringUtils.isEmpty(jsonResponse.optString("status"))) {
                    banner.setStatus(BannerStatus.getValueForString(StringUtils.removeWhiteSpace(jsonResponse.optString("status"))));
                }
                if (!StringUtils.isEmpty(jsonResponse.optString(mediadata))) {
                    banner.setRichMediaData(jsonResponse.optString(mediadata));
                }
                if (!StringUtils.isEmpty(jsonResponse.optString(adtext))) {
                    banner.setAdText(jsonResponse.optString(adtext));
                }
                if (!StringUtils.isEmpty(jsonResponse.optString("link"))) {
                    banner.setImageUrl(StringUtils.removeWhiteSpace(jsonResponse.optString("link")));
                }
                beaconsArray = jsonResponse.optJSONArray(beacons);
                if (beaconsArray != null) {
                    valueList = new ArrayList<>();
                    for (i = 0; i < beaconsArray.length(); i++) {
                        valueList.add(StringUtils.removeWhiteSpace(beaconsArray.optString(i)));
                    }
                    banner.setBeacons(valueList);
                }
                if (!StringUtils.isEmpty(jsonResponse.optString(errorcode))) {
                    banner.setErrorCode(ErrorCode.getValueForString(jsonResponse.optString(errorcode)));
                }
                if (!StringUtils.isEmpty(jsonResponse.optString(errormessage))) {
                    banner.setErrorMessage(jsonResponse.optString(errormessage));
                }
                if (!StringUtils.isEmpty(jsonResponse.optString(target))) {
                    banner.setClickUrl(StringUtils.removeWhiteSpace(jsonResponse.optString(target)));
                }
                extensionArray = jsonResponse.optJSONArray("extensions");
                if (extensionArray != null) {
                    banner.setExtensions(parseExtensions(extensionArray));
                }
                snast = jsonResponse.optJSONObject(SNAST);
                if (snast != null) {
                    nativeAd = parseNativeResponse(snast);
                    if (banner.getBeacons() != null) {
                        nativeAd.setBeacons(new Vector<>(banner.getBeacons()));
                    }
                    if (banner.getExtensions() != null) {
                        for (Extension extension : banner.getExtensions()) {
                            if (extension.getName().equalsIgnoreCase("moat")) {
                                nativeAd.setMoatParams(extension.getConf());
                                break;
                            }
                        }
                    }
                    banner.setNativeAd(nativeAd);
                    banner.setAdType(AdType.NATIVE);
                }
            }
        } else {
            if (!StringUtils.isEmpty(jsonResponse.optString("sessionid"))) {
                banner.setSessionId(jsonResponse.optString("sessionid"));
            }
            if (!StringUtils.isEmpty(jsonResponse.optString("status"))) {
                banner.setStatus(BannerStatus.getValueForString(StringUtils.removeWhiteSpace(jsonResponse.optString("status"))));
            }
            if (!StringUtils.isEmpty(jsonResponse.optString(mediadata))) {
                banner.setRichMediaData(jsonResponse.optString(mediadata));
            }
            if (!StringUtils.isEmpty(jsonResponse.optString(adtext))) {
                banner.setAdText(jsonResponse.optString(adtext));
            }
            if (!StringUtils.isEmpty(jsonResponse.optString("link"))) {
                banner.setImageUrl(StringUtils.removeWhiteSpace(jsonResponse.optString("link")));
            }
            beaconsArray = jsonResponse.optJSONArray(beacons);
            if (beaconsArray != null && beaconsArray.length() > 0) {
                valueList = new ArrayList<>();
                while (i < beaconsArray.length()) {
                    valueList.add(StringUtils.removeWhiteSpace(beaconsArray.optString(i)));
                }
                banner.setBeacons(valueList);
            }
            if (!StringUtils.isEmpty(jsonResponse.optString(errorcode))) {
                banner.setErrorCode(ErrorCode.getValueForString(jsonResponse.optString(errorcode)));
            }
            if (!StringUtils.isEmpty(jsonResponse.optString(errormessage))) {
                banner.setErrorMessage(jsonResponse.optString(errormessage));
            }
            if (!StringUtils.isEmpty(jsonResponse.optString(target))) {
                banner.setClickUrl(StringUtils.removeWhiteSpace(jsonResponse.optString(target)));
            }
            extensionArray = jsonResponse.optJSONArray("extensions");
            if (extensionArray != null && extensionArray.length() > 0) {
                banner.setExtensions(parseExtensions(extensionArray));
            }
            snast = jsonResponse.optJSONObject(SNAST);
            if (snast != null) {
                nativeAd = parseNativeResponse(snast);
                if (banner.getBeacons() != null && banner.getBeacons().size() > 0) {
                    nativeAd.setBeacons(new Vector<>(banner.getBeacons()));
                }
                if (banner.getExtensions() != null) {
                    while (r8.hasNext()) {
                        if (extension.getName().equalsIgnoreCase("moat")) {
                            nativeAd.setMoatParams(extension.getConf());
                            break;
                        }
                    }
                }
                banner.setNativeAd(nativeAd);
                banner.setAdType(AdType.NATIVE);
            }
        }
        return banner;
    }

    private List<Extension> parseExtensions(JSONArray extensions) throws JSONException {
        List<Extension> result = new ArrayList<>();
        for (int i = 0; i < extensions.length(); i++) {
            JSONObject extension = extensions.getJSONObject(i);
            String name2 = extension.optString("name");
            String script = extension.optString("script");
            HashMap<String, String> confMap = null;
            JSONObject conf = extension.optJSONObject("conf");
            if (conf != null) {
                confMap = new HashMap<>();
                Iterator<String> confKeys = conf.keys();
                while (confKeys.hasNext()) {
                    String key = confKeys.next();
                    confMap.put(key, conf.optString(key));
                }
            }
            result.add(new Extension(name2, script, confMap));
        }
        return result;
    }

    private BannerNativeAd parseNativeResponse(JSONObject snastObject) throws JSONException {
        BannerNativeAd nativeAd = new BannerNativeAd();
        if (!StringUtils.isEmpty(snastObject.optString(adtitle))) {
            nativeAd.setTitle(snastObject.optString(adtitle));
        }
        if (!StringUtils.isEmpty(snastObject.optString(adtext))) {
            nativeAd.setText(snastObject.optString(adtext));
        }
        JSONArray iconJArray = snastObject.optJSONArray(iconimage);
        if (iconJArray != null && iconJArray.length() > 0 && !StringUtils.isEmpty(((JSONObject) iconJArray.get(0)).optString("url"))) {
            nativeAd.setIconImageUrl(((JSONObject) iconJArray.get(0)).optString("url"));
        }
        JSONArray mainImageJA = snastObject.optJSONArray(mainimage);
        if (mainImageJA != null && mainImageJA.length() > 0) {
            List<String> mainImageUrls = new ArrayList<>();
            for (int i = 0; i < mainImageJA.length(); i++) {
                String mainImageUrl = mainImageJA.getJSONObject(i).optString("url");
                if (!StringUtils.isEmpty(mainImageUrl)) {
                    mainImageUrls.add(mainImageUrl);
                }
            }
            if (mainImageUrls.size() > 0) {
                nativeAd.setMainImageUrl(mainImageUrls.get(0));
                nativeAd.addCarouselImages(mainImageUrls);
            }
        }
        if (!StringUtils.isEmpty(snastObject.optString(clickurl))) {
            nativeAd.setClickToActionUrl(StringUtils.removeWhiteSpace(snastObject.optString(clickurl)));
        }
        if (!StringUtils.isEmpty(snastObject.optString(starrating))) {
            nativeAd.setStarrating((float) snastObject.optDouble(starrating));
        }
        if (!StringUtils.isEmpty(snastObject.optString("ctatext"))) {
            nativeAd.setClickToActionText(snastObject.optString("ctatext"));
        }
        return nativeAd;
    }

    private ReceivedBanner parseMediationResponse(JSONObject jsonResponse, @NonNull ReceivedBanner banner) {
        try {
            String mSessionIdValue = jsonResponse.optString("sessionid");
            if (mSessionIdValue != null) {
                banner.setSessionId(mSessionIdValue);
            }
            String mURLstr = jsonResponse.optString(passback);
            if (mURLstr != null) {
                banner.setPassbackUrl(StringUtils.removeWhiteSpace(mURLstr));
            }
            JSONArray jsonNetworkArray = jsonResponse.optJSONArray(networks);
            if (jsonNetworkArray != null && jsonNetworkArray.length() > 0) {
                TreeMap<Integer, MediationNetworkInfo> networkMap = new TreeMap<>();
                for (int i = 0; i < jsonNetworkArray.length(); i++) {
                    JSONObject jsonNetwork = jsonNetworkArray.optJSONObject(i);
                    MediationNetworkInfo mediationNetworkInfo = new MediationNetworkInfo();
                    if (jsonNetwork != null) {
                        if (!jsonNetwork.optString("name").isEmpty()) {
                            mediationNetworkInfo.setName(jsonNetwork.optString("name"));
                        }
                        if (!jsonNetwork.optString(appid).isEmpty()) {
                            mediationNetworkInfo.setAppid(StringUtils.removeWhiteSpace(jsonNetwork.optString(appid)));
                        }
                        if (!jsonNetwork.optString(adunitid).isEmpty()) {
                            mediationNetworkInfo.setAdunitid(StringUtils.removeWhiteSpace(jsonNetwork.optString(adunitid)));
                        }
                        if (!jsonNetwork.optString("impression").isEmpty()) {
                            mediationNetworkInfo.setImpressionUrl(StringUtils.removeWhiteSpace(jsonNetwork.optString("impression")));
                        }
                        if (!jsonNetwork.optString(clickurl).isEmpty()) {
                            mediationNetworkInfo.setClickUrl(StringUtils.removeWhiteSpace(jsonNetwork.optString(clickurl)));
                        }
                        if (!jsonNetwork.optString(classname).isEmpty()) {
                            mediationNetworkInfo.setClassName(StringUtils.removeWhiteSpace(jsonNetwork.optString(classname)));
                        }
                        if (!StringUtils.isEmpty(jsonNetwork.optString(methodname))) {
                            mediationNetworkInfo.setMethodName(StringUtils.removeWhiteSpace(jsonNetwork.optString(methodname)));
                        }
                        mediationNetworkInfo.setPriority(jsonNetwork.optInt(priority));
                        mediationNetworkInfo.setHeight(jsonNetwork.optInt("height"));
                        mediationNetworkInfo.setWidth(jsonNetwork.optInt("width"));
                        if (!jsonNetwork.optString(customdata).isEmpty()) {
                            mediationNetworkInfo.setServerBundle(JsonParser.jsonStringToMap(jsonNetwork.optString(customdata)));
                        }
                    }
                    networkMap.put(Integer.valueOf(mediationNetworkInfo.getPriority()), mediationNetworkInfo);
                }
                banner.setNetworkInfoMap(networkMap);
                banner.setAdType(AdType.ALL);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return banner;
    }

    private JSONObject readJSON(InputStream in) {
        if (in == null) {
            return null;
        }
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = reader.readLine();
                if (line != null) {
                    sb.append(line).append("\n");
                } else {
                    in.close();
                    String jsonString = sb.toString();
                    JSONObject jSONObject = new JSONObject(jsonString);
                    Debugger.showLog(new LogMessage(TAG, "JSON string==" + jsonString, 1, DebugCategory.DEBUG));
                    return jSONObject;
                }
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "Error converting result", 1, DebugCategory.ERROR));
            return null;
        }
    }
}
