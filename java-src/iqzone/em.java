package iqzone;

import android.text.TextUtils;
import com.mopub.mobileads.VastResourceXmlManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: VastXmlManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class em {
    private static final Logger a = null;
    private static Pattern b;
    private static Pattern c;
    private Document d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/em;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/em;-><clinit>()V");
            safedk_em_clinit_1dd93b99deff14e22a26424eb250da0d();
            startTimeStats.stopMeasure("Liqzone/em;-><clinit>()V");
        }
    }

    static void safedk_em_clinit_1dd93b99deff14e22a26424eb250da0d() {
        a = LoggerFactory.getLogger(em.class);
        b = Pattern.compile("((\\d{1,2})|(100))%");
        c = Pattern.compile("\\d{2}:\\d{2}:\\d{2}(.\\d{3})?");
    }

    /* JADX INFO: compiled from: VastXmlManager.java */
    class a {
        private final Node b;

        a(Node companionNode) throws IllegalArgumentException {
            if (companionNode == null) {
                throw new IllegalArgumentException("Companion node cannot be null");
            }
            this.b = companionNode;
        }

        Integer a() {
            return en.b(this.b, "width");
        }

        Integer b() {
            return en.b(this.b, "height");
        }

        String c() {
            Node node = en.a(this.b, "StaticResource");
            return en.c(node, VastResourceXmlManager.CREATIVE_TYPE);
        }

        String d() {
            Node node = en.a(this.b, "StaticResource");
            return en.a(node);
        }

        String e() {
            Node node = en.a(this.b, com.my.target.bj.fV);
            return en.a(node);
        }

        List<String> f() {
            List<String> companionAdClickTrackers = new ArrayList<>();
            Node node = en.a(this.b, com.my.target.bj.fO);
            if (node != null) {
                List<Node> trackerNodes = en.b(node, com.my.target.bj.fP, "event", (List<String>) Arrays.asList("creativeView"));
                for (Node trackerNode : trackerNodes) {
                    if (trackerNode.getFirstChild() != null) {
                        companionAdClickTrackers.add(trackerNode.getFirstChild().getNodeValue().trim());
                    }
                }
            }
            return companionAdClickTrackers;
        }
    }

    /* JADX INFO: compiled from: VastXmlManager.java */
    class b {
        private final Node b;

        b(Node mediaNode) throws IllegalArgumentException {
            if (mediaNode == null) {
                throw new IllegalArgumentException("Media node cannot be null");
            }
            this.b = mediaNode;
        }

        Integer a() {
            return en.b(this.b, "width");
        }

        Integer b() {
            return en.b(this.b, "height");
        }

        String c() {
            return en.c(this.b, "type");
        }

        String d() {
            return en.a(this.b);
        }
    }

    public void a(String xmlString) throws ParserConfigurationException, SAXException, IOException {
        String documentString = "<MPMoVideoXMLDocRoot>" + xmlString.replaceFirst("<\\?.*\\?>", "") + "</MPMoVideoXMLDocRoot>";
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setCoalescing(true);
        DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
        this.d = documentBuilder.parse(new InputSource(new StringReader(documentString)));
    }

    String a() {
        List<String> uriWrapper = en.a(this.d, com.my.target.bj.fF);
        a.debug("redirecturltag|  uriWrapper.size = " + uriWrapper.size());
        for (String s : uriWrapper) {
            a.debug("redirecturltag|  uriWrapper string = " + s);
        }
        if (uriWrapper.size() > 0) {
            return uriWrapper.get(0);
        }
        return null;
    }

    List<String> b() {
        List<String> impressionTrackers = en.a(this.d, com.my.target.bj.fJ);
        impressionTrackers.addAll(en.a(this.d, "MP_TRACKING_URL"));
        return impressionTrackers;
    }

    List<eh> c() {
        List<eh> percentTrackers = new ArrayList<>();
        a(percentTrackers, b("firstQuartile"), 0.25f);
        a(percentTrackers, b("midpoint"), 0.5f);
        a(percentTrackers, b("thirdQuartile"), 0.75f);
        List<Node> progressNodes = en.b(this.d, com.my.target.bj.fP, "event", "progress");
        for (Node progressNode : progressNodes) {
            String offsetString = en.c(progressNode, "offset").trim();
            if (c(offsetString)) {
                String trackingUrl = en.a(progressNode).trim();
                try {
                    float trackingFraction = Float.parseFloat(offsetString.replace("%", "")) / 100.0f;
                    percentTrackers.add(new eh(trackingUrl, trackingFraction));
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }
        Collections.sort(percentTrackers);
        return percentTrackers;
    }

    List<ef> d() {
        a.debug("getAbsoluteProgressTrackers 0");
        List<ef> trackers = new ArrayList<>();
        List<String> startTrackers = b("start");
        a.debug("getAbsoluteProgressTrackers 00");
        for (String url : startTrackers) {
            trackers.add(new ef(url, 2000));
        }
        a.debug("getAbsoluteProgressTrackers 000");
        List<Node> progressNodes = en.b(this.d, com.my.target.bj.fP, "event", "progress");
        for (Node progressNode : progressNodes) {
            a.debug("getAbsoluteProgressTrackers 1");
            String offSetString = en.c(progressNode, "offset").trim();
            a.debug("getAbsoluteProgressTrackers 2");
            if (d(offSetString)) {
                String trackingUrl = en.a(progressNode).trim();
                a.debug("getAbsoluteProgressTrackers 3");
                try {
                    Integer trackingMilliseconds = e(offSetString);
                    a.debug("getAbsoluteProgressTrackers 4");
                    if (trackingMilliseconds != null) {
                        a.debug("getAbsoluteProgressTrackers 5");
                        trackers.add(new ef(trackingUrl, trackingMilliseconds.intValue()));
                    }
                } catch (NumberFormatException e) {
                    a.debug("getAbsoluteProgressTrackers 6");
                    e.printStackTrace();
                }
            }
        }
        Collections.sort(trackers);
        return trackers;
    }

    List<String> e() {
        return b("complete");
    }

    List<String> f() {
        return b("close");
    }

    public String g() {
        List<String> clickUrlWrapper = en.a(this.d, com.my.target.bj.fT);
        if (clickUrlWrapper.size() > 0) {
            return clickUrlWrapper.get(0);
        }
        return null;
    }

    List<String> h() {
        return en.a(this.d, com.my.target.bj.fU);
    }

    List<b> i() {
        NodeList nodes = this.d.getElementsByTagName(com.my.target.bj.fR);
        List<b> mediaXmlManagers = new ArrayList<>(nodes.getLength());
        for (int i = 0; i < nodes.getLength(); i++) {
            mediaXmlManagers.add(new b(nodes.item(i)));
        }
        return mediaXmlManagers;
    }

    List<a> j() {
        NodeList nodes = this.d.getElementsByTagName(com.my.target.bj.gy);
        List<a> imageCompanionAdXmlManagers = new ArrayList<>(nodes.getLength());
        for (int i = 0; i < nodes.getLength(); i++) {
            imageCompanionAdXmlManagers.add(new a(nodes.item(i)));
        }
        return imageCompanionAdXmlManagers;
    }

    private List<String> b(String attributeValue) {
        return en.a(this.d, com.my.target.bj.fP, "event", attributeValue);
    }

    private boolean c(String progressValue) {
        return !TextUtils.isEmpty(progressValue) && b.matcher(progressValue).matches();
    }

    private boolean d(String progressValue) {
        return !TextUtils.isEmpty(progressValue) && c.matcher(progressValue).matches();
    }

    private Integer e(String progressValue) {
        String[] split = progressValue.split(":");
        if (split.length != 3) {
            return null;
        }
        return Integer.valueOf((Integer.parseInt(split[0]) * 60 * 60 * 1000) + (Integer.parseInt(split[1]) * 60 * 1000) + ((int) (Float.parseFloat(split[2]) * 1000.0f)));
    }

    private void a(List<eh> trackers, List<String> urls, float fraction) {
        for (String url : urls) {
            trackers.add(new eh(url, fraction));
        }
    }
}
