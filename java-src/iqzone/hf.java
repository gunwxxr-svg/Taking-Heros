package iqzone;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: compiled from: LogErrorParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class hf extends DefaultHandler {
    private static final Logger a = null;
    private String b;
    private String c;
    private String d;
    private boolean e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hf;-><clinit>()V");
            safedk_hf_clinit_9a6065bc55725701ae34b5c3573b6423();
            startTimeStats.stopMeasure("Liqzone/hf;-><clinit>()V");
        }
    }

    static void safedk_hf_clinit_9a6065bc55725701ae34b5c3573b6423() {
        a = LoggerFactory.getLogger(hf.class);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
        String elementName = a(localName, qName);
        if (elementName.equals(CampaignEx.JSON_KEY_AD_R)) {
            this.b = atts.getValue("s");
            this.c = atts.getValue("i");
            if (this.b == null || this.c == null) {
                throw new SAXException("<LogErrorParser><1>, Invalid Response");
            }
            return;
        }
        if (elementName.equals("pc")) {
            this.e = true;
            this.d = atts.getValue("cf");
        }
    }

    public static String a(String localName, String qName) {
        String qTrimmed = qName != null ? qName.trim() : "";
        String localTrimmed = localName != null ? localName.trim() : "";
        if (localTrimmed.length() > 0) {
            String elementName = localTrimmed;
            return elementName;
        }
        String elementName2 = qTrimmed;
        return elementName2;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
    }

    public h a() {
        a.info("i: " + this.c);
        a.info("s: " + this.b);
        return new h(this.b, this.c);
    }

    public String b() {
        return this.d;
    }

    public boolean c() {
        return c();
    }
}
