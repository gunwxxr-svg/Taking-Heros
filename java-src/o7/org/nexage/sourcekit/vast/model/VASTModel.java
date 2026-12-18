package o7.org.nexage.sourcekit.vast.model;

import com.my.target.bj;
import com.outfit7.funnetworks.util.Logger;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import o7.org.nexage.sourcekit.util.XmlTools;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes.dex */
public class VASTModel implements Serializable {
    private static final String TAG = Logger.createTag(VASTModel.class);
    private static final String combinedTrackingXPATH = "/VASTS/VAST/Ad/InLine/Creatives/Creative/Linear/TrackingEvents/Tracking|/VASTS/VAST/Ad/InLine/Creatives/Creative/NonLinearAds/TrackingEvents/Tracking|/VASTS/VAST/Ad/Wrapper/Creatives/Creative/Linear/TrackingEvents/Tracking|/VASTS/VAST/Ad/Wrapper/Creatives/Creative/NonLinearAds/TrackingEvents/Tracking";
    private static final String durationXPATH = "//Duration";
    private static final String errorUrlXPATH = "//Error";
    private static final String impressionXPATH = "//Impression";
    private static final String inlineLinearTrackingXPATH = "/VASTS/VAST/Ad/InLine/Creatives/Creative/Linear/TrackingEvents/Tracking";
    private static final String inlineNonLinearTrackingXPATH = "/VASTS/VAST/Ad/InLine/Creatives/Creative/NonLinearAds/TrackingEvents/Tracking";
    private static final String mediaFileXPATH = "//MediaFile";
    private static final long serialVersionUID = 4318368258447283733L;
    private static final String videoClicksXPATH = "//VideoClicks";
    private static final String wrapperLinearTrackingXPATH = "/VASTS/VAST/Ad/Wrapper/Creatives/Creative/Linear/TrackingEvents/Tracking";
    private static final String wrapperNonLinearTrackingXPATH = "/VASTS/VAST/Ad/Wrapper/Creatives/Creative/NonLinearAds/TrackingEvents/Tracking";
    private int h;
    private boolean isVpaid;
    private String pickedMediaFileURL = null;
    private transient Document vastsDocument;
    private int w;

    /* JADX INFO: loaded from: classes2.dex */
    public static class CompanionAd {
        public String clickUrl;
        public int h;
        public String htmlResource;
        public String resourceUrl;
        public Map<String, String> trackingUrls = new HashMap();
        public int w;
    }

    public VASTModel(Document vasts) {
        this.vastsDocument = vasts;
    }

    public Document getVastsDocument() {
        return this.vastsDocument;
    }

    public HashMap<TRACKING_EVENTS_TYPE, List<String>> getTrackingUrls() {
        Logger.debug(TAG, "getTrackingUrls");
        HashMap<TRACKING_EVENTS_TYPE, List<String>> trackings = new HashMap<>();
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate(combinedTrackingXPATH, this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null) {
                for (int i = 0; i < nodes.getLength(); i++) {
                    Node node = nodes.item(i);
                    NamedNodeMap attributes = node.getAttributes();
                    String eventName = attributes.getNamedItem("event").getNodeValue();
                    try {
                        TRACKING_EVENTS_TYPE key = TRACKING_EVENTS_TYPE.valueOf(eventName);
                        String trackingURL = XmlTools.getElementValue(node);
                        if (trackings.containsKey(key)) {
                            trackings.get(key).add(trackingURL);
                        } else {
                            List<String> tracking = new ArrayList<>();
                            tracking.add(trackingURL);
                            trackings.put(key, tracking);
                        }
                    } catch (IllegalArgumentException e) {
                        Logger.warning(TAG, "Event:%s is not valid. Skipping it", (Object) eventName);
                    }
                }
                return trackings;
            }
            return trackings;
        } catch (Exception e2) {
            Logger.error(TAG, e2.getMessage(), (Throwable) e2);
            return null;
        }
    }

    public List<VASTMediaFile> getMediaFiles() {
        Logger.debug(TAG, "getMediaFiles");
        ArrayList<VASTMediaFile> mediaFiles = new ArrayList<>();
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate(mediaFileXPATH, this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null) {
                for (int i = 0; i < nodes.getLength(); i++) {
                    VASTMediaFile mediaFile = new VASTMediaFile();
                    Node node = nodes.item(i);
                    NamedNodeMap attributes = node.getAttributes();
                    Node attributeNode = attributes.getNamedItem(bj.apiFramework);
                    mediaFile.setApiFramework(attributeNode == null ? null : attributeNode.getNodeValue());
                    Node attributeNode2 = attributes.getNamedItem("bitrate");
                    try {
                        mediaFile.setBitrate(attributeNode2 == null ? null : new BigInteger(attributeNode2.getNodeValue()));
                    } catch (Exception e) {
                    }
                    Node attributeNode3 = attributes.getNamedItem("delivery");
                    mediaFile.setDelivery(attributeNode3 == null ? null : attributeNode3.getNodeValue());
                    Node attributeNode4 = attributes.getNamedItem("height");
                    mediaFile.setHeight(attributeNode4 == null ? null : new BigInteger(attributeNode4.getNodeValue()));
                    Node attributeNode5 = attributes.getNamedItem("id");
                    mediaFile.setId(attributeNode5 == null ? null : attributeNode5.getNodeValue());
                    Node attributeNode6 = attributes.getNamedItem("maintainAspectRatio");
                    mediaFile.setMaintainAspectRatio(attributeNode6 == null ? null : Boolean.valueOf(attributeNode6.getNodeValue()));
                    Node attributeNode7 = attributes.getNamedItem("scalable");
                    mediaFile.setScalable(attributeNode7 == null ? null : Boolean.valueOf(attributeNode7.getNodeValue()));
                    Node attributeNode8 = attributes.getNamedItem("type");
                    mediaFile.setType(attributeNode8 == null ? null : attributeNode8.getNodeValue());
                    Node attributeNode9 = attributes.getNamedItem("width");
                    mediaFile.setWidth(attributeNode9 == null ? null : new BigInteger(attributeNode9.getNodeValue()));
                    String mediaURL = XmlTools.getElementValue(node);
                    mediaFile.setValue(mediaURL);
                    mediaFiles.add(mediaFile);
                }
                return mediaFiles;
            }
            return mediaFiles;
        } catch (Exception e2) {
            Logger.error(TAG, e2.getMessage(), (Throwable) e2);
            return null;
        }
    }

    public String getDuration() {
        Logger.debug(TAG, "getDuration");
        String duration = null;
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate(durationXPATH, this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null) {
                for (int i = 0; i < nodes.getLength(); i++) {
                    Node node = nodes.item(i);
                    duration = XmlTools.getElementValue(node);
                }
            }
            return duration;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    public VideoClicks getVideoClicks() {
        Logger.debug(TAG, "getVideoClicks");
        VideoClicks videoClicks = new VideoClicks();
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate(videoClicksXPATH, this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null) {
                for (int i = 0; i < nodes.getLength(); i++) {
                    Node node = nodes.item(i);
                    NodeList childNodes = node.getChildNodes();
                    for (int childIndex = 0; childIndex < childNodes.getLength(); childIndex++) {
                        Node child = childNodes.item(childIndex);
                        String nodeName = child.getNodeName();
                        if (nodeName.equalsIgnoreCase(bj.fU)) {
                            String value = XmlTools.getElementValue(child);
                            videoClicks.getClickTracking().add(value);
                        } else if (nodeName.equalsIgnoreCase(bj.fT)) {
                            String value2 = XmlTools.getElementValue(child);
                            videoClicks.setClickThrough(value2);
                        } else if (nodeName.equalsIgnoreCase("CustomClick")) {
                            String value3 = XmlTools.getElementValue(child);
                            videoClicks.getCustomClick().add(value3);
                        }
                    }
                }
                return videoClicks;
            }
            return videoClicks;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    public List<String> getImpressions() {
        Logger.debug(TAG, "getImpressions");
        List<String> list = getListFromXPath(impressionXPATH);
        return list;
    }

    public List<String> getErrorUrl() {
        Logger.debug(TAG, "getErrorUrl");
        List<String> list = getListFromXPath(errorUrlXPATH);
        return list;
    }

    private List<String> getListFromXPath(String xPath) {
        Logger.debug(TAG, "getListFromXPath");
        ArrayList<String> list = new ArrayList<>();
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate(xPath, this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null) {
                for (int i = 0; i < nodes.getLength(); i++) {
                    Node node = nodes.item(i);
                    list.add(XmlTools.getElementValue(node));
                }
                return list;
            }
            return list;
        } catch (Exception e) {
            Logger.error(TAG, e.getMessage(), (Throwable) e);
            return null;
        }
    }

    private void writeObject(ObjectOutputStream oos) throws IOException {
        Logger.debug(TAG, "writeObject: about to write");
        oos.defaultWriteObject();
        String data = XmlTools.xmlDocumentToString(this.vastsDocument);
        oos.writeObject(data);
        Logger.debug(TAG, "done writing");
    }

    private void readObject(ObjectInputStream ois) throws ClassNotFoundException, IOException {
        Logger.debug(TAG, "readObject: about to read");
        ois.defaultReadObject();
        String vastString = (String) ois.readObject();
        Logger.debug(TAG, "vastString data is:\n%s\n", (Object) vastString);
        this.vastsDocument = XmlTools.stringToDocument(vastString);
        Logger.debug(TAG, "done reading");
    }

    public String getPickedMediaFileURL() {
        return this.pickedMediaFileURL;
    }

    public void setPickedMediaFileURL(String pickedMediaFileURL) {
        this.pickedMediaFileURL = pickedMediaFileURL;
    }

    public void setMediaFileGeometry(int w, int h) {
        this.w = w;
        this.h = h;
    }

    public float getRatio() {
        if (this.w <= 0 || this.h <= 0) {
            return 0.0f;
        }
        return this.w / this.h;
    }

    public List<CompanionAd> getCompanionAds() {
        NodeList trackingNodes;
        String event;
        List<CompanionAd> companionAds = new LinkedList<>();
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate("/VASTS/VAST/Ad/InLine/Creatives/Creative/CompanionAds/Companion", this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null) {
                for (int i = 0; i < nodes.getLength(); i++) {
                    CompanionAd c = new CompanionAd();
                    Node node = nodes.item(i);
                    try {
                        c.w = Integer.parseInt(node.getAttributes().getNamedItem("width").getNodeValue());
                        c.h = Integer.parseInt(node.getAttributes().getNamedItem("height").getNodeValue());
                    } catch (Exception e) {
                    }
                    NodeList childNodes = node.getChildNodes();
                    if (childNodes != null) {
                        for (int j = 0; j < childNodes.getLength(); j++) {
                            Node childNode = childNodes.item(j);
                            if (childNode.getNodeName().equals("StaticResource")) {
                                c.resourceUrl = XmlTools.getElementValue(childNode);
                            } else if (childNode.getNodeName().equals("HTMLResource")) {
                                c.htmlResource = XmlTools.getElementValue(childNode);
                            } else if (childNode.getNodeName().equals(bj.fV)) {
                                c.clickUrl = XmlTools.getElementValue(childNode);
                            } else if (childNode.getNodeName().equals(bj.fO) && (trackingNodes = childNode.getChildNodes()) != null) {
                                for (int k = 0; k < trackingNodes.getLength(); k++) {
                                    Node trackingNode = trackingNodes.item(k);
                                    if (trackingNode.getNodeName().equals(bj.fP) && (event = trackingNode.getAttributes().getNamedItem("event").getNodeValue()) != null) {
                                        c.trackingUrls.put(event, XmlTools.getElementValue(trackingNode));
                                    }
                                }
                            }
                        }
                    }
                    companionAds.add(c);
                }
            }
        } catch (Exception e2) {
            Logger.debug("==1250==", "", (Throwable) e2);
        }
        return companionAds;
    }

    public boolean isVpaid() {
        return this.isVpaid;
    }

    public void setIsVpaid(boolean isVpaid) {
        this.isVpaid = isVpaid;
    }

    public String getAdParameters() {
        XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xpath.evaluate("//AdParameters", this.vastsDocument, XPathConstants.NODESET);
            if (nodes != null && 0 < nodes.getLength()) {
                Node node = nodes.item(0);
                return XmlTools.getElementValue(node);
            }
        } catch (Exception e) {
        }
        return null;
    }
}
