package tv.superawesome.lib.savastparser;

import android.content.Context;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.xml.parsers.ParserConfigurationException;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAd;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAdType;
import tv.superawesome.lib.samodelspace.vastad.SAVASTEvent;
import tv.superawesome.lib.samodelspace.vastad.SAVASTMedia;
import tv.superawesome.lib.sanetwork.request.SANetwork;
import tv.superawesome.lib.sanetwork.request.SANetworkInterface;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAVASTParser {
    private Context context;
    private Executor executor;
    private JSONObject header;
    private JSONObject query;
    private int timeout;

    public SAVASTParser(Context context) {
        this.context = null;
        this.header = null;
        this.query = null;
        this.executor = Executors.newSingleThreadExecutor();
        this.timeout = 15000;
        this.context = context;
        this.query = new JSONObject();
        this.header = SAJsonParser.newObject("Content-Type", "application/json", Values.USER_AGENT, SAUtils.getUserAgent(context));
    }

    public SAVASTParser(Context context, Executor executor, int timeout) {
        this(context);
        this.executor = executor;
        this.timeout = timeout;
    }

    public void parseVAST(String url, SAVASTParserInterface listener) {
        final SAVASTParserInterface localListener = listener != null ? listener : new SAVASTParserInterface() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.1
            @Override // tv.superawesome.lib.savastparser.SAVASTParserInterface
            public void saDidParseVAST(SAVASTAd ad) {
            }
        };
        recursiveParse(url, new SAVASTAd(), new SAVASTParserInterface() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.2
            @Override // tv.superawesome.lib.savastparser.SAVASTParserInterface
            public void saDidParseVAST(SAVASTAd ad) {
                SAVASTMedia minMedia = null;
                SAVASTMedia maxMedia = null;
                SAVASTMedia medMedia = null;
                for (SAVASTMedia media : ad.media) {
                    if (minMedia == null || media.bitrate < minMedia.bitrate) {
                        minMedia = media;
                    }
                }
                for (SAVASTMedia media2 : ad.media) {
                    if (maxMedia == null || media2.bitrate > maxMedia.bitrate) {
                        maxMedia = media2;
                    }
                }
                for (SAVASTMedia media3 : ad.media) {
                    if (media3 != minMedia && media3 != maxMedia) {
                        medMedia = media3;
                    }
                }
                SAUtils.SAConnectionType connectionType = SAUtils.getNetworkConnectivity(SAVASTParser.this.context);
                switch (AnonymousClass10.$SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[connectionType.ordinal()]) {
                    case 1:
                    case 2:
                        ad.url = minMedia != null ? minMedia.url : null;
                        break;
                    case 3:
                        ad.url = medMedia != null ? medMedia.url : null;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        ad.url = maxMedia != null ? maxMedia.url : null;
                        break;
                }
                if (ad.url == null && ad.media.size() >= 1) {
                    ad.url = ad.media.get(ad.media.size() - 1).url;
                }
                localListener.saDidParseVAST(ad);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recursiveParse(String url, final SAVASTAd startAd, final SAVASTParserInterface listener) {
        SANetwork network = new SANetwork(this.executor, this.timeout);
        network.sendGET(url, this.query, this.header, new SANetworkInterface() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.3
            @Override // tv.superawesome.lib.sanetwork.request.SANetworkInterface
            public void saDidGetResponse(int status, String vast, boolean success) {
                if (!success) {
                    listener.saDidParseVAST(startAd);
                    return;
                }
                try {
                    Document document = SAXMLParser.parseXML(vast);
                    Element Ad = SAXMLParser.findFirstInstanceInSiblingsAndChildrenOf(document, bj.fG);
                    if (Ad != null) {
                        SAVASTAd ad = SAVASTParser.this.parseAdXML(Ad);
                        switch (AnonymousClass10.$SwitchMap$tv$superawesome$lib$samodelspace$vastad$SAVASTAdType[ad.type.ordinal()]) {
                            case 1:
                                listener.saDidParseVAST(startAd);
                                break;
                            case 2:
                                ad.sumAd(startAd);
                                listener.saDidParseVAST(ad);
                                break;
                            case 3:
                                ad.sumAd(startAd);
                                SAVASTParser.this.recursiveParse(ad.redirect, ad, listener);
                                break;
                        }
                    } else {
                        listener.saDidParseVAST(startAd);
                    }
                } catch (IOException e) {
                    listener.saDidParseVAST(startAd);
                } catch (NullPointerException e2) {
                    listener.saDidParseVAST(startAd);
                } catch (ParserConfigurationException e3) {
                    listener.saDidParseVAST(startAd);
                } catch (SAXException e4) {
                    listener.saDidParseVAST(startAd);
                }
            }
        });
    }

    /* JADX INFO: renamed from: tv.superawesome.lib.savastparser.SAVASTParser$10, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$samodelspace$vastad$SAVASTAdType = null;
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savastparser/SAVASTParser$10;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savastparser/SAVASTParser$10;-><clinit>()V");
                safedk_SAVASTParser$10_clinit_9d93976bc0b4a5e260db2ab01b410d33();
                startTimeStats.stopMeasure("Ltv/superawesome/lib/savastparser/SAVASTParser$10;-><clinit>()V");
            }
        }

        static void safedk_SAVASTParser$10_clinit_9d93976bc0b4a5e260db2ab01b410d33() {
            $SwitchMap$tv$superawesome$lib$samodelspace$vastad$SAVASTAdType = new int[SAVASTAdType.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$vastad$SAVASTAdType[SAVASTAdType.Invalid.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$vastad$SAVASTAdType[SAVASTAdType.InLine.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$vastad$SAVASTAdType[SAVASTAdType.Wrapper.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType = new int[SAUtils.SAConnectionType.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.cellular_unknown.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.cellular_2g.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.cellular_3g.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.unknown.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.ethernet.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.wifi.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sautils$SAUtils$SAConnectionType[SAUtils.SAConnectionType.cellular_4g.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    public SAVASTAd parseAdXML(Element adElement) {
        final SAVASTAd ad = new SAVASTAd();
        boolean isInLine = SAXMLParser.checkSiblingsAndChildrenOf(adElement, bj.fH);
        boolean isWrapper = SAXMLParser.checkSiblingsAndChildrenOf(adElement, bj.fI);
        if (isInLine) {
            ad.type = SAVASTAdType.InLine;
        }
        if (isWrapper) {
            ad.type = SAVASTAdType.Wrapper;
        }
        Element vastUri = SAXMLParser.findFirstInstanceInSiblingsAndChildrenOf(adElement, bj.fF);
        if (vastUri != null) {
            ad.redirect = vastUri.getTextContent();
        }
        SAXMLParser.searchSiblingsAndChildrenOf(adElement, "Error", new SAXMLParser.SAXMLIterator() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.4
            @Override // tv.superawesome.lib.savastparser.SAXMLParser.SAXMLIterator
            public void saDidFindXMLElement(Element e) {
                SAVASTEvent tracking = new SAVASTEvent();
                tracking.event = "vast_error";
                tracking.URL = e.getTextContent();
                ad.events.add(tracking);
            }
        });
        SAXMLParser.searchSiblingsAndChildrenOf(adElement, bj.fJ, new SAXMLParser.SAXMLIterator() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.5
            @Override // tv.superawesome.lib.savastparser.SAXMLParser.SAXMLIterator
            public void saDidFindXMLElement(Element e) {
                SAVASTEvent tracking = new SAVASTEvent();
                tracking.event = "vast_impression";
                tracking.URL = e.getTextContent();
                ad.events.add(tracking);
            }
        });
        Element creativeXML = SAXMLParser.findFirstInstanceInSiblingsAndChildrenOf(adElement, bj.fL);
        SAXMLParser.searchSiblingsAndChildrenOf(creativeXML, bj.fT, new SAXMLParser.SAXMLIterator() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.6
            @Override // tv.superawesome.lib.savastparser.SAXMLParser.SAXMLIterator
            public void saDidFindXMLElement(Element e) {
                SAVASTEvent tracking = new SAVASTEvent();
                tracking.event = ApiHelperImpl.PARAM_PRELOADED_OFFERS_CLICK_THROUGH_URL;
                tracking.URL = e.getTextContent().replace("&amp;", Constants.RequestParameters.AMPERSAND).replace("%3A", ":").replace("%2F", "/");
                ad.events.add(tracking);
            }
        });
        SAXMLParser.searchSiblingsAndChildrenOf(creativeXML, bj.fU, new SAXMLParser.SAXMLIterator() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.7
            @Override // tv.superawesome.lib.savastparser.SAXMLParser.SAXMLIterator
            public void saDidFindXMLElement(Element e) {
                SAVASTEvent tracking = new SAVASTEvent();
                tracking.event = ApiHelperImpl.PARAM_PRELOADED_OFFERS_CLICK_TRACKING_URL;
                tracking.URL = e.getTextContent();
                ad.events.add(tracking);
            }
        });
        SAXMLParser.searchSiblingsAndChildrenOf(creativeXML, bj.fP, new SAXMLParser.SAXMLIterator() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.8
            @Override // tv.superawesome.lib.savastparser.SAXMLParser.SAXMLIterator
            public void saDidFindXMLElement(Element e) {
                SAVASTEvent tracking = new SAVASTEvent();
                tracking.event = "vast_" + e.getAttribute("event");
                tracking.URL = e.getTextContent();
                ad.events.add(tracking);
            }
        });
        SAXMLParser.searchSiblingsAndChildrenOf(creativeXML, bj.fR, new SAXMLParser.SAXMLIterator() { // from class: tv.superawesome.lib.savastparser.SAVASTParser.9
            @Override // tv.superawesome.lib.savastparser.SAXMLParser.SAXMLIterator
            public void saDidFindXMLElement(Element e) {
                SAVASTMedia media = SAVASTParser.this.parseMediaXML(e);
                if ((media.type.contains("mp4") || media.type.contains(".mp4")) && media.isValid()) {
                    ad.media.add(media);
                }
            }
        });
        return ad;
    }

    public SAVASTMedia parseMediaXML(Element element) {
        SAVASTMedia media = new SAVASTMedia();
        if (element != null) {
            media.url = element.getTextContent().replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "");
            media.type = element.getAttribute("type");
            String bitrate = element.getAttribute("bitrate");
            if (bitrate != null) {
                try {
                    media.bitrate = Integer.parseInt(bitrate);
                } catch (Exception e) {
                }
            }
            String width = element.getAttribute("width");
            if (width != null) {
                try {
                    media.width = Integer.parseInt(width);
                } catch (Exception e2) {
                }
            }
            String height = element.getAttribute("height");
            if (height != null) {
                try {
                    media.height = Integer.parseInt(height);
                } catch (Exception e3) {
                }
            }
        }
        return media;
    }
}
