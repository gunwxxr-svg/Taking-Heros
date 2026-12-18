package com.smaato.soma.internal.utilities;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.mopub.mobileads.VastResourceXmlManager;
import com.my.target.bj;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdType;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.exception.ParserException;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.internal.extensions.Extension;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.vast.CompanionAd;
import com.smaato.soma.internal.vast.VASTAd;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes4.dex */
public class ReceivedBannerXMLParser implements ParserInterface {
    private static final List<String> ACCEPTED_VIDEO_TYPES = null;
    private static final String ERROR_MESSAGE = "Error during the XML parsing. Can't find the response tag.";
    private static final String TAG = "ReceivedBannerXMLParser";

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/utilities/ReceivedBannerXMLParser;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/utilities/ReceivedBannerXMLParser;-><clinit>()V");
            safedk_ReceivedBannerXMLParser_clinit_6d7c8ff631c6c7cb8ba25efe631b4c39();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/utilities/ReceivedBannerXMLParser;-><clinit>()V");
        }
    }

    static void safedk_ReceivedBannerXMLParser_clinit_6d7c8ff631c6c7cb8ba25efe631b4c39() {
        ACCEPTED_VIDEO_TYPES = Arrays.asList("video/mp4", "video/3gpp", "video/3gp", "video/m4v", "video/mov");
    }

    @Override // com.smaato.soma.internal.utilities.ParserInterface
    public ReceivedBannerInterface doParsing(InputStream in, String sci) throws ParserException {
        return doParsing(in, null, sci);
    }

    private ReceivedBannerInterface doParsing(InputStream in, VASTAd vastAd, String sci) throws ParserException {
        try {
            return doXMLParsing(in, vastAd, sci);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            throw new ParserException("Error during the XML parsing.", ErrorCode.PARSING_ERROR);
        }
    }

    private ReceivedBannerInterface doXMLParsing(InputStream in, VASTAd vastAd, String sci) throws ParserConfigurationException, SAXException, IOException, ParserException {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setCoalescing(true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Element entry = null;
        Document dom = db.parse(in);
        if (dom != null) {
            entry = dom.getDocumentElement();
        }
        if (entry == null) {
            Debugger.showLog(new LogMessage(TAG, ERROR_MESSAGE, 1, DebugCategory.WARNING));
            throw new ParserException(ERROR_MESSAGE, ErrorCode.PARSING_ERROR);
        }
        ReceivedBanner banner = new ReceivedBanner();
        banner.setSci(sci);
        return entry.getNodeName().equals(bj.fE) ? parseVASTResponse(entry, vastAd, banner) : parseXMLErrorResponse(entry, banner);
    }

    private ReceivedBannerInterface parseXMLErrorResponse(Element entry, ReceivedBanner banner) {
        NodeList mErrorCodeList = entry.getElementsByTagName("code");
        if (mErrorCodeList.getLength() > 0) {
            Element mErrorCode = (Element) mErrorCodeList.item(0);
            if (mErrorCode.getFirstChild() != null) {
                String mErrorCodeValue = mErrorCode.getFirstChild().getNodeValue();
                banner.setErrorCode(ErrorCode.getValueForString(mErrorCodeValue));
            }
        }
        NodeList mErrorMessageList = entry.getElementsByTagName(CampaignEx.JSON_KEY_DESC);
        if (mErrorMessageList.getLength() > 0) {
            Element mErrorMessage = (Element) mErrorMessageList.item(0);
            if (mErrorMessage.getFirstChild() != null) {
                String mErrorMessageValue = mErrorMessage.getFirstChild().getNodeValue();
                banner.setErrorMessage(mErrorMessageValue);
            }
        }
        return banner;
    }

    private ReceivedBannerInterface parseVASTResponse(Element entry, VASTAd vastAd, ReceivedBanner banner) {
        HttpURLConnection connection;
        if (vastAd == null) {
            vastAd = new VASTAd();
        }
        vastAd.addImpressionTrackers(parseElementByTag(entry, bj.fJ));
        vastAd.addErrorUrls(parseElementByTag(entry, "Error"));
        vastAd.setDuration(getStrippedNodeValue(getFirstElementByTagName(bj.fN, entry)));
        List<Map.Entry<String, String>> trackings = parseTrackings(entry);
        for (Map.Entry<String, String> e : trackings) {
            vastAd.addTrackingEvent(e.getKey(), e.getValue());
        }
        vastAd.setVideoClickThrough(getStrippedNodeValue(getFirstElementByTagName(bj.fT, entry)));
        vastAd.addVideoClickTrackings(parseElementByTag(entry, bj.fU));
        String mediaFileUrl = parseMediaFile(entry);
        if (mediaFileUrl != null) {
            vastAd.setVideoURL(mediaFileUrl);
            banner.setErrorCode(ErrorCode.NO_ERROR);
        } else {
            banner.setErrorCode(ErrorCode.NO_AD_AVAILABLE);
        }
        List<CompanionAd> companionAds = parseCompanionAds(entry);
        if (!companionAds.isEmpty()) {
            vastAd.setCompanionAd(companionAds.get(companionAds.size() - 1));
        }
        String vastAdTagUrl = parseWrapper(entry);
        if (vastAdTagUrl != null) {
            try {
                URL url = new URL(vastAdTagUrl);
                if (RequestsBuilder.getInstance().getProxy() == null) {
                    connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url);
                } else {
                    connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url, RequestsBuilder.getInstance().getProxy());
                }
                connection.setRequestMethod(Values.GET);
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                connection.setRequestProperty(Values.USER_AGENT, RequestsBuilder.getInstance().getUserAgent());
                SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
                InputStream responseBody = SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(connection);
                return doParsing(responseBody, vastAd, connection.getHeaderField(Values.SCI_HEAD));
            } catch (Exception e2) {
            }
        }
        List<Extension> extensions = parseExtensions(entry);
        vastAd.setExtensions(extensions);
        banner.setExtensions(extensions);
        banner.setVastAd(vastAd);
        banner.setAdType(AdType.VAST);
        return banner;
    }

    private static Node getFirstElementByTagName(String tagName, Element parent) {
        if (parent != null) {
            return parent.getElementsByTagName(tagName).item(0);
        }
        return null;
    }

    private static String getStrippedNodeValue(Node element) {
        String result;
        if (element == null || element.getFirstChild() == null || (result = element.getFirstChild().getNodeValue()) == null) {
            return null;
        }
        return StringUtils.removeWhiteSpace(result);
    }

    private static List<Extension> parseExtensions(Element entry) {
        List<Extension> result = new ArrayList<>();
        NodeList extensionsElements = entry.getElementsByTagName(bj.fY);
        for (int i = 0; i < extensionsElements.getLength(); i++) {
            Element extensionElement = (Element) extensionsElements.item(i);
            if (BaseAdManager.AD_PROVIDER_SMAATO.equals(extensionElement.getAttribute("AdServer"))) {
                result.add(parseExtension(extensionElement));
            }
        }
        return result;
    }

    private static Extension parseExtension(Element entry) {
        Element nameElement = (Element) getFirstElementByTagName(SchemaSymbols.ATTVAL_NAME, entry);
        String name = getStrippedNodeValue(nameElement);
        String script = null;
        Map<String, String> conf = new HashMap<>();
        Element scriptElement = (Element) getFirstElementByTagName("Script", entry);
        if (scriptElement != null) {
            script = getStrippedNodeValue(scriptElement);
        }
        Element confElement = (Element) getFirstElementByTagName("Conf", entry);
        if (confElement != null) {
            for (int j = 0; j < confElement.getChildNodes().getLength(); j++) {
                Node child = confElement.getChildNodes().item(j);
                if (child.getNodeType() == 1) {
                    Element confItem = (Element) child;
                    conf.put(confItem.getTagName(), getStrippedNodeValue(confItem));
                }
            }
        }
        return new Extension(name, script, conf);
    }

    private static String parseWrapper(Element entry) {
        Element wrapper = (Element) getFirstElementByTagName(bj.fI, entry);
        if (wrapper != null) {
            return getStrippedNodeValue(getFirstElementByTagName(bj.fF, wrapper));
        }
        return null;
    }

    private static List<CompanionAd> parseCompanionAds(Element entry) {
        List<CompanionAd> result = new ArrayList<>();
        NodeList mCompanionList = entry.getElementsByTagName(bj.gy);
        for (int i = 0; i < mCompanionList.getLength(); i++) {
            Element companion = (Element) mCompanionList.item(i);
            result.add(parseCompanionAd(companion));
        }
        return result;
    }

    private static CompanionAd parseCompanionAd(Element companion) {
        CompanionAd companionAd = new CompanionAd();
        companionAd.setWidth(Integer.parseInt(companion.getAttribute("width")));
        companionAd.setHeight(Integer.parseInt(companion.getAttribute("height")));
        Element htmlResourceElement = (Element) getFirstElementByTagName("HTMLResource", companion);
        Element staticResourceElement = (Element) getFirstElementByTagName("StaticResource", companion);
        if (staticResourceElement != null && staticResourceElement.getAttribute(VastResourceXmlManager.CREATIVE_TYPE).contains("image/")) {
            companionAd.setStaticResource(getStrippedNodeValue(staticResourceElement));
        } else if (htmlResourceElement != null) {
            companionAd.setHTMLResource(getStrippedNodeValue(htmlResourceElement));
        }
        NodeList elementTrackingEvents = companion.getElementsByTagName(bj.fP);
        for (int j = 0; j < elementTrackingEvents.getLength(); j++) {
            Element tracking = (Element) elementTrackingEvents.item(j);
            String trackingUrl = getStrippedNodeValue(tracking);
            if (trackingUrl != null && tracking.getAttribute("event").equals("creativeView")) {
                companionAd.getEvents().add(trackingUrl);
            }
        }
        companionAd.setCompanionClickThrough(getStrippedNodeValue(getFirstElementByTagName(bj.fV, companion)));
        return companionAd;
    }

    private static List<String> parseElementByTag(Element entry, String tagName) {
        List<String> result = new ArrayList<>();
        NodeList nodeList = entry.getElementsByTagName(tagName);
        for (int i = 0; i < nodeList.getLength(); i++) {
            String url = getStrippedNodeValue(nodeList.item(i));
            if (url != null) {
                result.add(url);
            }
        }
        return result;
    }

    private static List<Map.Entry<String, String>> parseTrackings(Element entry) {
        List<Map.Entry<String, String>> result = new ArrayList<>();
        NodeList mTrackingList = entry.getElementsByTagName(bj.fP);
        for (int i = 0; i < mTrackingList.getLength(); i++) {
            Element element = (Element) mTrackingList.item(i);
            String event = element.getAttribute("event");
            String url = getStrippedNodeValue(element);
            if (url != null && !event.isEmpty()) {
                result.add(new AbstractMap.SimpleEntry<>(event, url));
            }
        }
        return result;
    }

    private static String parseMediaFile(Element entry) {
        NodeList mediaFileList = entry.getElementsByTagName(bj.fR);
        int lowestBitrate = Integer.MAX_VALUE;
        String result = null;
        for (int i = 0; i < mediaFileList.getLength(); i++) {
            Element element = (Element) mediaFileList.item(i);
            String url = getStrippedNodeValue(element);
            String videoType = element.getAttribute("type");
            if (ACCEPTED_VIDEO_TYPES.contains(videoType)) {
                String bitrate = element.getAttribute("bitrate");
                if (!bitrate.isEmpty() && Integer.valueOf(bitrate).intValue() < lowestBitrate) {
                    result = url;
                    lowestBitrate = Integer.valueOf(bitrate).intValue();
                }
            }
        }
        return result;
    }
}
