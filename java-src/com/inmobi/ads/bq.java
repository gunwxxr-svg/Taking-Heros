package com.inmobi.ads;

import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.webkit.URLUtil;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mopub.mobileads.VastResourceXmlManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tonyodev.fetch.FetchConst;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: compiled from: VastHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class bq {
    private static final String a = null;
    private static final Map<String, NativeTracker.TrackerEventType> d = null;
    private b.j b;
    private final String c = "Progressive";
    private int e = 0;
    private bt f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bq;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bq;-><clinit>()V");
            safedk_bq_clinit_80d653619c1df80613f89a2c6f1cb6c3();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bq;-><clinit>()V");
        }
    }

    static void safedk_bq_clinit_80d653619c1df80613f89a2c6f1cb6c3() {
        a = bq.class.getSimpleName();
        HashMap map = new HashMap();
        d = map;
        map.put("Error", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR);
        d.put(com.my.target.bj.fJ, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER);
        d.put(com.my.target.bj.fU, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK);
        d.put("creativeView", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW);
        d.put("start", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PLAY);
        d.put("firstQuartile", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q1);
        d.put("midpoint", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q2);
        d.put("thirdQuartile", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q3);
        d.put("complete", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_Q4);
        d.put("mute", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_MUTE);
        d.put("unmute", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_UNMUTE);
        d.put("pause", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PAUSE);
        d.put("resume", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RESUME);
        d.put("fullscreen", NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_FULLSCREEN);
        d.put(com.my.target.bj.gm, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_EXIT_FULLSCREEN);
    }

    public bq(b.j jVar) {
        this.b = jVar;
        this.f = new bt(this.b);
    }

    private static com.inmobi.commons.core.network.d b(String str) {
        com.inmobi.commons.core.network.c cVar = new com.inmobi.commons.core.network.c(Values.GET, str);
        cVar.t = false;
        cVar.r = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.inmobi.commons.core.network.d dVarA = new com.inmobi.commons.core.network.e(cVar).a();
        try {
            com.inmobi.signals.o.a().a(cVar.e());
            com.inmobi.signals.o.a().b(dVarA.c());
            com.inmobi.signals.o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Exception e) {
            new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return dVarA;
    }

    private static int c(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return 0;
        }
    }

    static Node a(Node node, String str) {
        List<Node> listB = b(node, str);
        if (listB.size() <= 0) {
            return null;
        }
        return listB.get(0);
    }

    private static List<Node> b(Node node, String str) {
        ArrayList arrayList = new ArrayList();
        if (node == null || str == null) {
            return arrayList;
        }
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 1 && str.equals(nodeItem.getNodeName())) {
                arrayList.add(nodeItem);
            }
        }
        return arrayList;
    }

    private static String c(Node node, String str) {
        return a(a(node, str));
    }

    private static Node a(List<Node> list, String str) {
        Node nodeA = null;
        if (list != null) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= list.size() || (nodeA = a(list.get(i2), str)) != null) {
                    break;
                }
                i = i2 + 1;
            }
        }
        return nodeA;
    }

    static List<Node> a(Document document, String str) {
        if (document == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        NodeList elementsByTagName = document.getElementsByTagName(str);
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            arrayList.add(elementsByTagName.item(i));
        }
        if (elementsByTagName.getLength() == 0) {
            return null;
        }
        return arrayList;
    }

    static String a(Node node) {
        String textContent;
        if (node == null) {
            return null;
        }
        try {
            textContent = node.getTextContent();
        } catch (DOMException e) {
            new StringBuilder("Error getting node value; ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            textContent = null;
        }
        if (textContent != null) {
            return textContent.trim();
        }
        return null;
    }

    private bt d(String str) {
        if (str == null || str.isEmpty()) {
            a(com.safedk.android.internal.c.a);
            return this.f;
        }
        com.inmobi.commons.core.network.d dVarB = b(str);
        if (dVarB.a()) {
            a(301);
        } else {
            a(dVarB.b());
        }
        return this.f;
    }

    @Nullable
    public final bt a(String str) {
        if (str == null || str.isEmpty()) {
            a(303);
            return this.f;
        }
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str)));
            Node nodeA = a((Node) document, com.my.target.bj.fE);
            if (nodeA == null) {
                a(101);
                return this.f;
            }
            Node nodeA2 = a(nodeA, com.my.target.bj.fG);
            if (nodeA2 == null) {
                a(303);
                return this.f;
            }
            Node nodeA3 = a(nodeA2, com.my.target.bj.fI);
            if (nodeA3 != null) {
                this.e++;
                if (this.e > this.b.a) {
                    a(IronSourceConstants.OFFERWALL_AVAILABLE);
                    return this.f;
                }
                if (!b(nodeA3)) {
                    a(101);
                    return this.f;
                }
                List<Node> listA = a(document, com.my.target.bj.fO);
                if (listA != null) {
                    a(b(listA.get(0), com.my.target.bj.fP));
                }
                s.a(document, this.f);
                ac.a(document, this.f);
                a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK, a(document, com.my.target.bj.fU));
                String strC = c(nodeA3, com.my.target.bj.fF);
                if (strC == null) {
                    a(101);
                    return this.f;
                }
                d(strC);
            } else {
                Node nodeA4 = a(nodeA2, com.my.target.bj.fH);
                if (nodeA4 == null) {
                    a(101);
                    return this.f;
                }
                if (!b(nodeA4)) {
                    a(101);
                    return this.f;
                }
                Node nodeA5 = a(nodeA4, com.my.target.bj.fK);
                if (nodeA5 == null) {
                    a(101);
                    return this.f;
                }
                List<Node> listB = b(nodeA5, com.my.target.bj.fL);
                if (listB.isEmpty()) {
                    a(101);
                    return this.f;
                }
                Node nodeA6 = a(listB, com.my.target.bj.fM);
                if (nodeA6 == null) {
                    a(FetchConst.NETWORK_WIFI);
                    return this.f;
                }
                List<Node> listB2 = b(nodeA6, com.my.target.bj.fN);
                if (listB2.isEmpty()) {
                    a(101);
                    return this.f;
                }
                String strA = a(listB2.get(0));
                if (strA == null || strA.isEmpty() || !strA.matches("\\d*:[0-5][0-9]:[0-5][0-9](:[0-9][0-9][0-9])?")) {
                    a(101);
                    return this.f;
                }
                this.f.b = strA;
                Node nodeA7 = a(nodeA6, com.my.target.bj.fQ);
                if (nodeA7 == null) {
                    a(101);
                    return this.f;
                }
                Node nodeA8 = a(nodeA6, com.my.target.bj.fS);
                this.f.c = c(nodeA8, com.my.target.bj.fT);
                a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK, b(nodeA8, com.my.target.bj.fU));
                a(b(a(nodeA6, com.my.target.bj.fO), com.my.target.bj.fP));
                s.a(document, this.f);
                ac.a(document, this.f);
                List<Node> listB3 = b(nodeA7, com.my.target.bj.fR);
                if (listB3.isEmpty()) {
                    a(401);
                    return this.f;
                }
                b.c cVar = this.b.d;
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= listB3.size()) {
                        break;
                    }
                    Element element = (Element) listB3.get(i2);
                    String strA2 = a(element);
                    if (strA2 != null && !strA2.trim().isEmpty()) {
                        String attribute = element.getAttribute("delivery");
                        String attribute2 = element.getAttribute("type");
                        int iC = c(element.getAttribute("bitrate"));
                        if ((!cVar.a || iC > 0) && attribute != null && attribute.trim().equalsIgnoreCase("Progressive")) {
                            ArrayList<String> arrayList = this.b.e;
                            if (attribute2 != null) {
                                int i3 = 0;
                                while (true) {
                                    int i4 = i3;
                                    if (i4 >= arrayList.size()) {
                                        break;
                                    }
                                    if (!attribute2.equalsIgnoreCase(arrayList.get(i4))) {
                                        i3 = i4 + 1;
                                    } else {
                                        this.f.a.add(new br(strA2, attribute, attribute2, iC));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    i = i2 + 1;
                }
                if (this.f.a.isEmpty()) {
                    a(403);
                }
                List<Node> listB4 = b(nodeA5, com.my.target.bj.fL);
                if (listB4.isEmpty()) {
                    a(101);
                    return this.f;
                }
                Node nodeA9 = a(listB4, com.my.target.bj.gx);
                if (nodeA9 == null) {
                    return this.f;
                }
                List<Node> listA2 = a(document, "CompanionAdTracking");
                HashMap map = new HashMap();
                if (listA2 != null) {
                    Iterator<Node> it = listA2.iterator();
                    while (it.hasNext()) {
                        Node nodeA10 = a(it.next(), com.my.target.bj.fO);
                        NamedNodeMap attributes = nodeA10.getAttributes();
                        Node namedItem = (attributes == null || attributes.getLength() <= 0) ? null : attributes.getNamedItem("id");
                        if (namedItem != null) {
                            String nodeValue = namedItem.getNodeValue();
                            for (Node node : b(nodeA10, com.my.target.bj.fP)) {
                                if ("closeEndCard".equals(((Element) node).getAttribute("event"))) {
                                    String strA3 = a(node);
                                    if (!URLUtil.isValidUrl(strA3)) {
                                        new StringBuilder("Malformed URL: ").append(strA3).append("; Discarding this tracker");
                                    } else {
                                        map.put(nodeValue, new NativeTracker(strA3, 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_END_CARD_CLOSE, null));
                                    }
                                }
                            }
                        }
                    }
                }
                List<Node> listB5 = b(nodeA9, com.my.target.bj.gy);
                boolean z = false;
                for (int i5 = 0; i5 < listB5.size(); i5++) {
                    Element element2 = (Element) listB5.get(i5);
                    int iC2 = c(element2.getAttribute("width"));
                    int iC3 = c(element2.getAttribute("height"));
                    if (iC2 != 0 && iC3 != 0) {
                        String strC2 = c(element2, com.my.target.bj.fV);
                        if (!URLUtil.isValidUrl(strC2)) {
                            strC2 = null;
                        }
                        String attribute3 = element2.hasAttribute("id") ? element2.getAttribute("id") : null;
                        bp bpVar = new bp(iC2, iC3, strC2, attribute3);
                        Node nodeA11 = a(element2, "StaticResource");
                        if (nodeA11 != null) {
                            String strA4 = a(nodeA11);
                            String attribute4 = ((Element) nodeA11).getAttribute(VastResourceXmlManager.CREATIVE_TYPE);
                            if (attribute4 != null && !attribute4.trim().isEmpty()) {
                                if (e(attribute4)) {
                                    bpVar.a(new bp.a(1, strA4));
                                } else {
                                    z = true;
                                }
                            }
                        }
                        Node nodeA12 = a(element2, "HTMLResource");
                        if (nodeA12 != null) {
                            bpVar.a(new bp.a(2, a(nodeA12)));
                        }
                        Node nodeA13 = a(element2, "IFrameResource");
                        if (nodeA13 != null) {
                            bpVar.a(new bp.a(3, a(nodeA13)));
                        }
                        List<bp.a> list = bpVar.c;
                        if (list != null && list.size() != 0) {
                            a(b(element2, com.my.target.bj.fW), bpVar);
                            for (Node node2 : b(a(element2, com.my.target.bj.fO), com.my.target.bj.fP)) {
                                String attribute5 = ((Element) node2).getAttribute("event");
                                if (d.containsKey(attribute5)) {
                                    String strA5 = a(node2);
                                    if (!URLUtil.isValidUrl(strA5)) {
                                        new StringBuilder("Malformed URL: ").append(strA5).append("; Discarding this tracker");
                                    } else {
                                        bpVar.a(new NativeTracker(strA5, 0, d.get(attribute5), null));
                                    }
                                }
                            }
                            if (attribute3 != null && map.containsKey(attribute3)) {
                                bpVar.a((NativeTracker) map.get(attribute3));
                            }
                            this.f.e.add(bpVar);
                        }
                    }
                    z = z;
                }
                int size = this.f.e.size();
                if (size == 0 && z) {
                    a(IronSourceError.BANNER_NO_ADS_TO_SHOW2);
                } else if (listB5.size() > 0 && size == 0) {
                    a(600);
                }
            }
            return this.f;
        } catch (IOException | ParserConfigurationException | DOMException | SAXException e) {
            a(100);
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return this.f;
        }
    }

    private static boolean e(String str) {
        int size = bp.f.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(bp.f.get(i))) {
                return true;
            }
        }
        return false;
    }

    private static void a(List<Node> list, bp bpVar) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                Node node = list.get(i);
                if (1 == node.getNodeType()) {
                    String strA = a(node);
                    if (!URLUtil.isValidUrl(strA)) {
                        new StringBuilder("Malformed URL: ").append(strA).append("; Discarding this tracker");
                    } else {
                        bpVar.a(new NativeTracker(strA, 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK, null));
                    }
                }
            }
        }
    }

    private boolean b(Node node) {
        if (node == null) {
            return false;
        }
        a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR, b(node, "Error"));
        List<Node> listB = b(node, com.my.target.bj.fJ);
        if (listB.isEmpty()) {
            return false;
        }
        return a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER, listB);
    }

    private void a(List<Node> list) {
        if (list != null && list.size() != 0) {
            for (Node node : list) {
                String attribute = ((Element) node).getAttribute("event");
                if (d.containsKey(attribute)) {
                    a(d.get(attribute), node);
                }
            }
        }
    }

    private boolean a(NativeTracker.TrackerEventType trackerEventType, List<Node> list) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                Node node = list.get(i);
                if (node.getNodeType() == 1 && !a(trackerEventType, node)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean a(NativeTracker.TrackerEventType trackerEventType, Node node) {
        String strA = a(node);
        if (!URLUtil.isValidUrl(strA)) {
            new StringBuilder("Malformed URL ").append(strA).append(" Discarding this tracker");
            return trackerEventType != NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER;
        }
        this.f.a(new NativeTracker(strA, 0, trackerEventType, null));
        return true;
    }

    private void a(int i) {
        this.f.f = i;
        for (NativeTracker nativeTracker : this.f.d) {
            if (nativeTracker.b == NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_ERROR) {
                com.inmobi.rendering.a.c cVarA = com.inmobi.rendering.a.c.a();
                String str = nativeTracker.a;
                HashMap map = new HashMap();
                map.put("[ERRORCODE]", String.valueOf(i));
                cVarA.a(com.inmobi.commons.core.utilities.d.a(str, map), nativeTracker.c);
            }
        }
    }
}
