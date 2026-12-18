package com.inmobi.ads;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import mf.javax.xml.transform.OutputKeys;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: MoatVastHelper.java */
/* JADX INFO: loaded from: classes.dex */
class ac {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ac;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ac;-><clinit>()V");
            safedk_ac_clinit_38ad0473502a5e58c676577374dd5e10();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ac;-><clinit>()V");
        }
    }

    ac() {
    }

    static void safedk_ac_clinit_38ad0473502a5e58c676577374dd5e10() {
        a = ac.class.getSimpleName();
    }

    static void a(Document document, bt btVar) {
        List<Node> listA = bq.a(document, "Verification");
        if (listA != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<Node> it = listA.iterator();
            while (it.hasNext()) {
                Element element = (Element) it.next();
                NodeList childNodes = element.getChildNodes();
                if ("Moat".equals(element.getAttribute("vendor")) && childNodes.getLength() > 0) {
                    for (int i = 0; i < childNodes.getLength(); i++) {
                        Node nodeItem = childNodes.item(i);
                        if ("ViewableImpression".equals(nodeItem.getNodeName())) {
                            String strA = a(nodeItem);
                            if (!TextUtils.isEmpty(strA)) {
                                sb.append(strA).append(";");
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.INTERNAL, a, "Found Moat Verification tag in VAST with value : " + strA);
                            }
                        }
                    }
                }
            }
            if (sb.length() != 0) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.INTERNAL, a, "Moat VastIDs in VAST : " + sb.toString());
                btVar.a(new NativeTracker(sb.toString(), 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_MOAT, null));
            }
        }
    }

    private static String a(Node node) {
        StringWriter stringWriter = new StringWriter();
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformerNewTransformer.transform(new DOMSource(node), new StreamResult(stringWriter));
        } catch (TransformerException e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.INTERNAL, a, "Exception while converting Moat node to string : " + e.getMessage());
        }
        return stringWriter.toString();
    }
}
