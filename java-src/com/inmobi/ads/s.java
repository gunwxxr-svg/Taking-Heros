package com.inmobi.ads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: IasVastHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class s {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/s;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/s;-><clinit>()V");
            safedk_s_clinit_a4013173155b6860263f6395639554b9();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/s;-><clinit>()V");
        }
    }

    s() {
    }

    static void safedk_s_clinit_a4013173155b6860263f6395639554b9() {
        a = s.class.getSimpleName();
    }

    static void a(Document document, bt btVar) {
        List<Node> listA = bq.a(document, "AVID");
        if (listA != null) {
            Iterator<Node> it = listA.iterator();
            while (it.hasNext()) {
                a(it.next(), btVar);
            }
        }
    }

    private static void a(Node node, bt btVar) {
        while (node.hasChildNodes()) {
            switch (node.getNodeName()) {
                case "AVID":
                    node = bq.a(node, "AdVerifications");
                    if (node != null) {
                        break;
                    } else {
                        return;
                    }
                    break;
                case "AdVerifications":
                    if (node.hasChildNodes()) {
                        NodeList childNodes = node.getChildNodes();
                        int length = childNodes.getLength();
                        for (int i = 0; i < length; i++) {
                            a(childNodes.item(i), btVar);
                        }
                        return;
                    }
                    return;
                case "Verification":
                    node = bq.a(node, "JavaScriptResource");
                    if (node != null) {
                        break;
                    } else {
                        return;
                    }
                    break;
                case "JavaScriptResource":
                    String strA = bq.a(node);
                    if (strA != null) {
                        btVar.a(new NativeTracker(strA, 0, NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS, null));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
