package com.smaato.soma.internal.utilities;

import android.util.Xml;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.vast.CompanionAd;
import com.smaato.soma.internal.vast.VASTAd;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.TreeMap;
import mf.org.apache.xml.serialize.LineSeparator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class VASTParser {
    public static String TAG = null;
    private static final String VAST_ADTAGURI_TAG = "VASTAdTagURI";
    private static final String VAST_AD_TAG = "Ad";
    private static final String VAST_CLICKTHROUGH_TAG = "ClickThrough";
    private static final String VAST_CLICKTRACKING_TAG = "ClickTracking";
    private static final String VAST_COMPANION_ADS_TAG = "CompanionAds";
    private static final String VAST_COMPANION_CLICK_THROUGH_TAG = "CompanionClickThrough";
    private static final String VAST_COMPANION_CLICK_TRACKING_TAG = "CompanionClickTracking";
    private static final String VAST_COMPANION_TAG = "Companion";
    private static final String VAST_CREATIVES_TAG = "Creatives";
    private static final String VAST_CREATIVE_TAG = "Creative";
    private static final String VAST_DURATION_TAG = "Duration";
    private static final String VAST_HTML_RESOURCE_TAG = "HTMLResource";
    private static final String VAST_IMPRESSION_TAG = "Impression";
    private static final String VAST_INLINE_TAG = "InLine";
    private static final String VAST_LINEAR_TAG = "Linear";
    private static final String VAST_MEDIAFILES_TAG = "MediaFiles";
    private static final String VAST_MEDIAFILE_TAG = "MediaFile";
    private static final String VAST_NON_LINEAR_TAG = "NonLinearAds";
    private static final String VAST_START_TAG = "VAST";
    private static final String VAST_STATIC_RESOURCE_TAG = "StaticResource";
    private static final String VAST_TRACKINGEVENTS_TAG = "TrackingEvents";
    private static final String VAST_TRACKING_TAG = "Tracking";
    private static final String VAST_VERSION = "version";
    private static final String VAST_VIDEOCLICKS_TAG = "VideoClicks";
    private static final String VAST_WRAPPER_TAG = "Wrapper";
    private static final String namespace = null;
    VASTAd vastAd = null;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/utilities/VASTParser;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/utilities/VASTParser;-><clinit>()V");
            safedk_VASTParser_clinit_9a424d979cbe8fc34716240795be4403();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/utilities/VASTParser;-><clinit>()V");
        }
    }

    static void safedk_VASTParser_clinit_9a424d979cbe8fc34716240795be4403() {
        TAG = "VASTParser";
        namespace = null;
    }

    protected VASTAd parseVAST(InputStream inStream, VASTAd vastAd) throws XmlPullParserException, IOException {
        try {
            this.vastAd = vastAd;
            if (this.vastAd == null) {
                this.vastAd = new VASTAd();
            }
            XmlPullParser parser = Xml.newPullParser();
            parser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            parser.setInput(inStream, null);
            parser.nextTag();
            parser.require(2, namespace, "VAST");
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    if ("Ad".equals(name)) {
                        readAd(parser);
                    } else {
                        skip(parser);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            inStream.close();
        }
        return this.vastAd;
    }

    private String readText(XmlPullParser parser) throws XmlPullParserException, IOException {
        String result = "";
        try {
            if (parser.next() != 4) {
                return "";
            }
            result = clearString(parser.getText().trim());
            parser.nextTag();
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return result;
        }
    }

    private String readCData(XmlPullParser parser) throws XmlPullParserException, IOException {
        int eventType = parser.next();
        if (eventType != 5) {
            return "";
        }
        parser.nextToken();
        String result = parser.getText().trim();
        parser.nextTag();
        return result;
    }

    private void readAd(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "Ad");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name.equals("InLine")) {
                    Debugger.showLog(new LogMessage(TAG, "VAST file contains inline ad information.", 1, DebugCategory.DEBUG));
                    readInLine(p);
                }
                if (name.equals("Wrapper")) {
                    Debugger.showLog(new LogMessage(TAG, "VAST file contains inline ad information.", 1, DebugCategory.DEBUG));
                    readWrapper(p);
                }
            }
        }
    }

    private void readInLine(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "InLine");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name != null && name.equals("Impression")) {
                    p.require(2, null, "Impression");
                    this.vastAd.addImpressionTracker(readText(p));
                    p.require(3, null, "Impression");
                } else if (name != null && name.equals("Creatives")) {
                    readCreatives(p);
                } else {
                    skip(p);
                }
            }
        }
    }

    private void readWrapper(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "Wrapper");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name != null && name.equals("Impression")) {
                    p.require(2, null, "Impression");
                    this.vastAd.addImpressionTracker(readText(p));
                    p.require(3, null, "Impression");
                } else if (name != null && name.equals("Creatives")) {
                    readCreatives(p);
                } else if (name != null && name.equals("VASTAdTagURI")) {
                    getWrappedVast(p);
                } else {
                    skip(p);
                }
            }
        }
    }

    private VASTAd getWrappedVast(XmlPullParser p) throws XmlPullParserException, IOException {
        HttpURLConnection connection;
        p.require(2, null, "VASTAdTagURI");
        String strUrl = readText(p);
        p.require(3, null, "VASTAdTagURI");
        if (strUrl != null) {
            Debugger.showLog(new LogMessage(TAG, "VASTAdTagURI found is" + strUrl, 1, DebugCategory.DEBUG));
            try {
                URL url = new URL(strUrl);
                try {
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
                    return parseVAST(responseBody, this.vastAd);
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } else {
            Debugger.showLog(new LogMessage(TAG, "No listener set for wrapped VAST xml.", 1, DebugCategory.DEBUG));
        }
        return null;
    }

    private void readCreatives(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "Creatives");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name != null && name.equals("Creative")) {
                    readCreative(p);
                } else {
                    skip(p);
                }
            }
        }
    }

    private void readCreative(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "Creative");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name == null) {
                    skip(p);
                }
                if (name.equals("Linear")) {
                    Debugger.showLog(new LogMessage(TAG, "VAST Linear Tag.", 1, DebugCategory.DEBUG));
                    readLinear(p);
                } else if (name.equals("CompanionAds")) {
                    readCompanionAds(p);
                } else if (!name.equals(VAST_NON_LINEAR_TAG)) {
                    skip(p);
                }
            }
        }
    }

    private void readLinear(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "Linear");
        while (p.next() != 3) {
            String name = p.getName();
            if (p.getEventType() == 2) {
                if (name != null && name.equals("Duration")) {
                    p.require(2, null, "Duration");
                    this.vastAd.setDuration(readText(p));
                    p.require(3, null, "Duration");
                } else if (name != null && name.equals("TrackingEvents")) {
                    readTrackingEvents(p);
                } else if (name != null && name.equals("MediaFiles")) {
                    readMediaFiles(p);
                } else if (name != null && name.equals("VideoClicks")) {
                    readVideoClicks(p);
                } else {
                    skip(p);
                }
            }
        }
    }

    private void readVideoClicks(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "VideoClicks");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name != null && name.equals("ClickThrough")) {
                    p.require(2, null, "ClickThrough");
                    this.vastAd.setVideoClickThrough(readText(p));
                    p.require(3, null, "ClickThrough");
                } else if (name != null && name.equals("ClickTracking")) {
                    p.require(2, null, "ClickTracking");
                    this.vastAd.addVideoClickTracking(readText(p));
                    p.require(3, null, "ClickTracking");
                } else {
                    skip(p);
                }
            }
        }
    }

    private void readMediaFiles(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "MediaFiles");
        TreeMap<Integer, String> bitrateWithURL = new TreeMap<>();
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name != null && name.equals("MediaFile")) {
                    p.require(2, null, "MediaFile");
                    String mimeType = p.getAttributeValue(null, "type");
                    String bitrate = p.getAttributeValue(null, "bitrate");
                    String url = readText(p);
                    if (url != null) {
                        url = clearString(url.replaceAll("&amp;", Constants.RequestParameters.AMPERSAND).replaceAll("&lt;", "<").replaceAll("&gt;", ">"));
                    }
                    if (mimeType != null && (mimeType.equalsIgnoreCase("video/mp4") || mimeType.equalsIgnoreCase("video/3gpp") || mimeType.equalsIgnoreCase("video/m4v") || mimeType.equalsIgnoreCase("video/mov"))) {
                        try {
                            bitrateWithURL.put(Integer.valueOf(bitrate), url);
                        } catch (Exception e) {
                        }
                        if (bitrateWithURL != null && bitrateWithURL.firstEntry() != null && bitrateWithURL.firstEntry().getValue() != null) {
                            this.vastAd.setVideoURL(bitrateWithURL.firstEntry().getValue());
                        }
                    } else {
                        Debugger.showLog(new LogMessage(TAG, "No compatible mediafile found.", 1, DebugCategory.DEBUG));
                    }
                    p.require(3, null, "MediaFile");
                } else {
                    skip(p);
                }
            }
        }
    }

    private void readTrackingEvents(XmlPullParser p) throws XmlPullParserException, IOException {
        p.require(2, null, "TrackingEvents");
        while (p.next() != 3) {
            if (p.getEventType() == 2) {
                String name = p.getName();
                if (name != null && name.equals("Tracking")) {
                    String ev = p.getAttributeValue(null, "event");
                    p.require(2, null, "Tracking");
                    this.vastAd.addTrackingEvent(ev, readText(p));
                    p.require(3, null, "Tracking");
                } else {
                    skip(p);
                }
            }
        }
    }

    private CompanionAd readCompanionAds(XmlPullParser parser) throws XmlPullParserException, IOException {
        CompanionAd companionAd = null;
        while (parser.next() != 3) {
            if (parser.getEventType() == 2) {
                String name = parser.getName();
                if (name.equals("Companion")) {
                    String width = parser.getAttributeValue(namespace, "width");
                    String height = parser.getAttributeValue(namespace, "height");
                    companionAd = new CompanionAd();
                    companionAd.setWidth(Integer.parseInt(width));
                    companionAd.setHeight(Integer.parseInt(height));
                    while (parser.next() != 3) {
                        if (parser.getEventType() == 2) {
                            String innername = parser.getName();
                            if (innername.equals("StaticResource")) {
                                companionAd.setStaticResource(readText(parser));
                            } else if (innername.equals("HTMLResource")) {
                                companionAd.setHTMLResource(readText(parser));
                            } else if (innername.equals("CompanionClickThrough")) {
                                companionAd.setCompanionClickThrough(readText(parser));
                            } else if (innername.equals("CompanionClickTracking")) {
                                companionAd.getEvents().add(readText(parser));
                            } else if (innername.equals("TrackingEvents")) {
                                while (parser.next() != 3) {
                                    if (parser.getEventType() == 2) {
                                        String trackingname = parser.getName();
                                        if (trackingname.equals("Tracking")) {
                                            String trackingUri = readText(parser);
                                            companionAd.getEvents().add(trackingUri);
                                        } else {
                                            skip(parser);
                                        }
                                    }
                                }
                            } else {
                                skip(parser);
                            }
                        }
                    }
                    this.vastAd.setCompanionAd(companionAd);
                } else {
                    skip(parser);
                }
            }
        }
        return companionAd;
    }

    private void skip(XmlPullParser parser) throws XmlPullParserException, IOException {
        if (parser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int depth = 1;
        while (depth != 0) {
            switch (parser.next()) {
                case 2:
                    depth++;
                    break;
                case 3:
                    depth--;
                    break;
            }
        }
    }

    private String clearString(String value) {
        return value.trim().replace(LineSeparator.Macintosh, "").replace("\n", "");
    }
}
